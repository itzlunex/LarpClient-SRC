package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lol.lunexsolutions.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;

public final class ProfileCodec {
   private static final Pattern t = Pattern.compile(
      "^(?:license[_ -]?key|(?:access|refresh|install|session)[_ -]?token|token|password|client[_ -]?secret|authorization|auth(?:\\.json)?|hwid)$", 2
   );
   private static final Pattern E = Pattern.compile("-----BEGIN .*PRIVATE KEY-----|\\bBearer\\s+\\S+", 2);

   public static String IAsString(String arg0) {
      if (arg0 != null && arg0.matches("[A-Za-z0-9 _-]{1,32}") && !arg0.isBlank()) {
         return arg0;
      } else {
         throw new IllegalArgumentException("Profile name must be 1–32 letters, digits, spaces, _ or -");
      }
   }

   public static JsonObject rAsJsonObject(String arg0, JsonObject arg1, List<Module> arg2) {
      arg1 = aAsJsonObject(arg1);
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("name", IAsString(arg0));
      jsonobject.addProperty("description", "");
      jsonobject.add("tags", new JsonArray());
      jsonobject.addProperty("minecraftVersion", BuildMetadata.e);
      jsonobject.addProperty("version", BuildMetadata.I);
      jsonobject.add("schemaVersion", arg1.get("schema").deepCopy());
      JsonObject jsonobject1 = arg1.deepCopy();
      if (jsonobject1.has("ui")) {
         JsonObject jsonobject2 = jsonobject1.getAsJsonObject("ui");
         if (jsonobject2.has("category") && jsonobject2.get("category").getAsString().equals("MISC")) {
            jsonobject2.addProperty("category", "PLAYER");
         }

         if (jsonobject2.has("category") && Set.of("BASE_FINDING", "COSMETICS").contains(jsonobject2.get("category").getAsString())) {
            jsonobject2.addProperty("category", "RENDER");
         }
      }

      if (jsonobject1.has("ui") && jsonobject1.getAsJsonObject("ui").has("clickGui")) {
         JsonObject jsonobject3 = jsonobject1.getAsJsonObject("ui").getAsJsonObject("clickGui");
         if (jsonobject3.has("page")) {
            String s = jsonobject3.get("page").getAsString();
            if (Set.of("Settings", "Appearance", "Account", "HUD Editor", "Local", "Cloud", "Import", "Marketplace", "Experimental").contains(s)) {
               s = GuiWorkspace.PAsString(s);
            }

            jsonobject3.addProperty("page", s.equals("Settings") ? "Appearance" : s);
         }
      }

      jsonobject.add("config", jsonobject1);
      return jsonobject;
   }

   public static ProfileCodec.Type_t VAsAg_Type_t(JsonObject arg0, List<Module> arg1) {
      String s = IAsString(MAsString(arg0, "name", 32));
      String s1 = MAsString(arg0, "version", 40);
      String s2 = MAsString(arg0, "minecraftVersion", 40);

      for (String s3 : List.of(s1, s2)) {
         if (!s3.matches("[A-Za-z0-9][A-Za-z0-9._+-]{0,39}")) {
            throw new IllegalArgumentException("Invalid source version label");
         }
      }

      if (arg0.has("schemaVersion")) {
         Obf_5819aee9(arg0.get("schemaVersion"), 1.0, 2.147483647E9, true);
      }

      JsonObject jsonobject = aAsJsonObject(DAsJsonObject(arg0.get("config")));
      if (!s1.equals(BuildMetadata.I) || !s2.equals(BuildMetadata.e)) {
         ClientLog.GenericVoidOps(
            "Config",
            "Accepted profile from lunex {} / Minecraft {} for lunex {} / Minecraft {}; unavailable settings stay saved",
            s1,
            s2,
            BuildMetadata.I,
            BuildMetadata.e
         );
      }

      int i = 0;

      for (Entry entry : jsonobject.getAsJsonObject("modules").entrySet()) {
         if (((JsonElement)entry.getValue()).getAsJsonObject().has("enabled")
            && ((JsonElement)entry.getValue()).getAsJsonObject().get("enabled").getAsBoolean()) {
            i++;
         }
      }

      return new ProfileCodec.Type_t(s, s1, s2, jsonobject.getAsJsonObject("modules").size(), i, jsonobject.deepCopy());
   }

   public static void ZAsVoid(JsonObject arg0, List<Module> arg1) {
      aAsJsonObject(arg0);
   }

   public static JsonObject aAsJsonObject(JsonObject arg0) {
      return vAsJsonObject(arg0, true);
   }

   public static JsonObject FAsJsonObject(JsonObject arg0) {
      return vAsJsonObject(arg0, false);
   }

   private static JsonObject vAsJsonObject(JsonObject arg0, boolean arg1) {
      PAsVoid(arg0, arg1);
      JsonObject jsonobject = arg0.deepCopy();
      if (!jsonobject.has("modules") && !jsonobject.has("schema")) {
         JsonObject jsonobject1 = jsonobject;
         jsonobject = new JsonObject();
         jsonobject.add("modules", jsonobject1);
      }

      VAsVoid(jsonobject, "schema", "ui", "modules");
      if (!jsonobject.has("schema")) {
         jsonobject.addProperty("schema", 2);
      }

      if (!jsonobject.has("ui")) {
         jsonobject.add("ui", new JsonObject());
      }

      Obf_5819aee9(jsonobject.get("schema"), 1.0, 2.147483647E9, true);
      JsonObject jsonobject3 = DAsJsonObject(jsonobject.get("modules"));
      if (jsonobject3.size() > 200) {
         throw new IllegalArgumentException("Too many modules");
      } else {
         for (Entry entry : jsonobject3.entrySet()) {
            JsonObject jsonobject2 = DAsJsonObject((JsonElement)entry.getValue());
            VAsVoid(jsonobject2, "enabled", "keybind", "settings", "legacySettings");
            ModuleMigrationNames.RAsVoid(jsonobject2);
            if (jsonobject2.has("enabled")) {
               SAsBoolean(jsonobject2.get("enabled"));
            }

            if (jsonobject2.has("keybind")) {
               Obf_5819aee9(jsonobject2.get("keybind"), -1.0, 348.0, true);
            }

            if (jsonobject2.has("settings") && DAsJsonObject(jsonobject2.get("settings")).size() > 200) {
               throw new IllegalArgumentException("Too many settings");
            }
         }

         bAsVoid(DAsJsonObject(jsonobject.get("ui")));
         jsonobject = ModuleMigrationNames.oAsJsonObject(jsonobject);
         PAsVoid(jsonobject, arg1);
         return jsonobject;
      }
   }

   public static void yAsVoid(JsonElement arg0) {
      PAsVoid(arg0, true);
   }

   public static void PAsVoid(JsonElement arg0, boolean arg1) {
      HAsVoid(arg0, 0, new int[1], arg1);
      if (arg0.toString().getBytes(StandardCharsets.UTF_8).length > 131072) {
         throw new IllegalArgumentException("Profile exceeds 128 KiB");
      }
   }

   private static void HAsVoid(JsonElement arg0, int arg1, int[] arg2, boolean arg3) {
      if (++arg2[0] <= 20000 && arg1 <= 10) {
         if (arg0 != null && !arg0.isJsonNull()) {
            if (arg0.isJsonObject()) {
               if (arg0.getAsJsonObject().size() > 512) {
                  throw new IllegalArgumentException("Too many profile fields");
               }

               for (Entry entry : arg0.getAsJsonObject().entrySet()) {
                  String s = (String)entry.getKey();
                  if (s.isEmpty() || s.length() > 128 || s.chars().anyMatch(Character::isISOControl)) {
                     throw new IllegalArgumentException("Invalid profile field name");
                  }

                  if (Set.of("__proto__", "constructor", "prototype").contains(s) || t.matcher(s).matches()) {
                     throw new IllegalArgumentException("Remove unsafe or authentication fields before sharing");
                  }

                  HAsVoid((JsonElement)entry.getValue(), arg1 + 1, arg2, arg3);
               }
            } else if (arg0.isJsonArray()) {
               if (arg0.getAsJsonArray().size() > 512) {
                  throw new IllegalArgumentException("Too many profile entries");
               }

               for (JsonElement jsonelement : arg0.getAsJsonArray()) {
                  HAsVoid(jsonelement, arg1 + 1, arg2, arg3);
               }
            } else if (arg0.getAsJsonPrimitive().isNumber()) {
               Obf_5819aee9(arg0, -1.0E15, 1.0E15, false);
            } else if (arg0.getAsJsonPrimitive().isString()) {
               String s1 = arg0.getAsString();
               if (s1.length() > 8192 || s1.chars().anyMatch(var0x -> Character.isISOControl(var0x) && var0x != 9 && var0x != 10 && var0x != 13)) {
                  throw new IllegalArgumentException("Invalid profile text");
               }

               if (arg3 && PetAnimationController.matcher(s1).find()) {
                  throw new IllegalArgumentException(
                     "Text that looks like a credential, such as \"Bearer ...\", cannot be shared. Change it, then share again."
                  );
               }
            }
         }
      } else {
         throw new IllegalArgumentException("Profile data is too complex");
      }
   }

   private static void bAsVoid(JsonObject arg0) {
      for (String s : List.of("moduleFavorites", "favorites", "moduleFavoritesOpen")) {
         if (arg0.has(s)) {
            throw new IllegalArgumentException("Local preferences are not profile settings");
         }
      }

      for (Entry entry1 : arg0.entrySet()) {
         JsonElement jsonelement = (JsonElement)entry1.getValue();
         String s1 = (String)entry1.getKey();
         switch (s1) {
            case "category":
               MAsString(arg0, (String)entry1.getKey(), 128);
               break;
            case "accent":
            case "secondary":
               Obf_5819aee9(jsonelement, -2.147483648E9, 2.147483647E9, true);
               break;
            case "bloom":
            case "blur":
               MAsString(arg0, (String)entry1.getKey(), 128);
               break;
            case "bloomIntensity":
               Obf_5819aee9(jsonelement, 0.0, 2.0, false);
               break;
            case "bloomRadius":
               Obf_5819aee9(jsonelement, 0.5, 3.0, false);
               break;
            case "hudEditor":
               JsonObject jsonobject = DAsJsonObject(jsonelement);

               for (String s2 : List.of("x", "y")) {
                  if (jsonobject.has(s2)) {
                     Obf_5819aee9(jsonobject.get(s2), 0.0, 1.0, false);
                  }
               }

               for (String s3 : List.of("collapsed", "snapping", "grid")) {
                  if (jsonobject.has(s3)) {
                     SAsBoolean(jsonobject.get(s3));
                  }
               }
               break;
            case "clickGui":
               JsonObject jsonobject1 = DAsJsonObject(jsonelement);
               if (jsonobject1.has("page")) {
                  MAsString(jsonobject1, "page", 128);
               }

               if (jsonobject1.has("module")) {
                  MAsString(jsonobject1, "module", 128);
               }

               if (jsonobject1.has("query")) {
                  MAsString(jsonobject1, "query", 256);
               }

               for (String s4 : List.of("moduleScroll", "settingScroll")) {
                  if (jsonobject1.has(s4)) {
                     Obf_5819aee9(jsonobject1.get(s4), 0.0, 100000.0, true);
                  }
               }
               break;
            case "hud":
            case "hudStyles":
               JsonObject jsonobject2 = DAsJsonObject(jsonelement);
               if (jsonobject2.size() > 100) {
                  throw new IllegalArgumentException("Too many HUD entries");
               }

               for (Entry entry : jsonobject2.entrySet()) {
                  if (((String)entry1.getKey()).equals("hud")) {
                     if (!((JsonElement)entry.getValue()).isJsonArray() || ((JsonElement)entry.getValue()).getAsJsonArray().size() != 2) {
                        throw new IllegalArgumentException("Invalid HUD position");
                     }

                     for (JsonElement jsonelement1 : ((JsonElement)entry.getValue()).getAsJsonArray()) {
                        Obf_5819aee9(jsonelement1, 0.0, 1.0, false);
                     }
                  } else {
                     JsonObject jsonobject3 = DAsJsonObject((JsonElement)entry.getValue());
                     if (jsonobject3.has("scale")) {
                        Obf_5819aee9(jsonobject3.get("scale"), 0.5, 2.5, false);
                     }

                     if (jsonobject3.has("hidden")) {
                        SAsBoolean(jsonobject3.get("hidden"));
                     }
                  }
               }
         }
      }
   }

   public static JsonObject DAsJsonObject(JsonElement arg0) {
      if (arg0 != null && arg0.isJsonObject()) {
         return arg0.getAsJsonObject();
      } else {
         throw new IllegalArgumentException("Expected config object");
      }
   }

   public static void VAsVoid(JsonObject arg0, String... arg1) {
      Set set = Set.of(arg1);
      if (!set.containsAll(arg0.keySet())) {
         throw new IllegalArgumentException("Unsupported config fields");
      }
   }

   public static String MAsString(JsonObject arg0, String arg1, int arg2) {
      JsonElement jsonelement = arg0.get(arg1);
      if (jsonelement != null
         && jsonelement.isJsonPrimitive()
         && jsonelement.getAsJsonPrimitive().isString()
         && jsonelement.getAsString().length() <= arg2
         && !jsonelement.getAsString().chars().anyMatch(var0x -> var0x < 32 && var0x != 10 && var0x != 13 && var0x != 9)) {
         return jsonelement.getAsString().replace('§', ' ');
      } else {
         throw AuthException.rAsAh();
      }
   }

   public static void Obf_5819aee9(JsonElement arg0, double arg1, double arg3, boolean arg5) {
      if (arg0 != null && arg0.isJsonPrimitive() && arg0.getAsJsonPrimitive().isNumber()) {
         double d0 = arg0.getAsDouble();
         if (!Double.isFinite(d0) || d0 < arg1 || d0 > arg3 || arg5 && d0 != Math.rint(d0)) {
            throw new IllegalArgumentException("Number outside supported range");
         }
      } else {
         throw new IllegalArgumentException("Expected number");
      }
   }

   public static boolean SAsBoolean(JsonElement arg0) {
      if (arg0 != null && arg0.isJsonPrimitive() && arg0.getAsJsonPrimitive().isBoolean()) {
         return arg0.getAsBoolean();
      } else {
         throw new IllegalArgumentException("Expected boolean");
      }
   }

   public static String VAsString(JsonElement arg0, String... arg1) {
      if (arg0 != null && arg0.isJsonPrimitive() && arg0.getAsJsonPrimitive().isString() && List.of(arg1).contains(arg0.getAsString())) {
         return arg0.getAsString();
      } else {
         throw new IllegalArgumentException("Unsupported value");
      }
   }

   public record Type_t(String name, String version, String minecraftVersion, int modules, int enabled, JsonObject config) {
   }
}

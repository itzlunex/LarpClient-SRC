package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lol.lunexsolutions.module.Category;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class GuiWorkspace {
   public static long m;
   public static String I = "RENDER";
   public static final GuiWorkspace.Type_e n = new GuiWorkspace.Type_e("Modules", "", "", 0, 0);
   public static GuiWorkspace.Type_e y = n;
   public static GuiWorkspace.Type_a c = new GuiWorkspace.Type_a(new GuiWorkspace.Type_g(1.0, 0.05), false, true, false);
   public static final Map<String, GuiWorkspace.Type_z> v = new LinkedHashMap<>();
   public static final Map<String, GuiWorkspace.Type_g> B = new LinkedHashMap<>();

   public static String PAsString(String arg0) {
      String s = switch (arg0) {
         case "Modules", "Configs", "Settings" -> arg0;
         case "Appearance", "Account", "HUD Editor" -> "Settings";
         case "Local", "Cloud", "Import", "Marketplace", "Experimental" -> "Configs";
         default -> "Modules";
      };
      if (!s.equals(arg0)) {
         ClientLog.GenericVoidOps("GUI", "Restored obsolete destination {} as {}", arg0, s);
      }

      return s;
   }

   public static JsonObject bAsJsonObject() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("category", I);
      jsonobject.add("clickGui", y.save());
      jsonobject.addProperty("accent", AutoCloseableResource.w);
      jsonobject.addProperty("secondary", AutoCloseableResource.Q);
      jsonobject.addProperty("bloom", BloomQuality.U.name());
      jsonobject.addProperty("blur", BloomQuality.v.name());
      jsonobject.addProperty("bloomIntensity", BloomQuality.h);
      jsonobject.addProperty("bloomRadius", BloomQuality.X);
      JsonObject jsonobject1 = new JsonObject();
      PetGeometryBuilder.forEach((var1xx, var2x) -> {
         JsonArray jsonarray = new JsonArray();
         jsonarray.add(var2x.x());
         jsonarray.add(var2x.y());
         jsonobject1.add(var1xx, jsonarray);
      });
      jsonobject.add("hud", jsonobject1);
      JsonObject jsonobject2 = new JsonObject();
      FontPreset.forEach((var1x, var2xx) -> {
         JsonObject jsonobject4 = new JsonObject();
         jsonobject4.addProperty("scale", var2xx.scale());
         jsonobject4.addProperty("hidden", var2xx.hidden());
         jsonobject2.add(var1x, jsonobject4);
      });
      jsonobject.add("hudStyles", jsonobject2);
      JsonObject jsonobject3 = new JsonObject();
      jsonobject3.addProperty("x", c.panel().x());
      jsonobject3.addProperty("y", c.panel().y());
      jsonobject3.addProperty("collapsed", c.collapsed());
      jsonobject3.addProperty("snapping", c.snapping());
      jsonobject3.addProperty("grid", c.grid());
      jsonobject.add("hudEditor", jsonobject3);
      return jsonobject;
   }

   private static float EntityDistanceCalc(JsonElement arg0, float arg1, float arg2) {
      float f = arg0.getAsFloat();
      if (!Float.isFinite(f)) {
         throw new IllegalArgumentException("Nonfinite post setting");
      } else {
         return Math.clamp(f, arg1, arg2);
      }
   }

   public static void Obf_863015af(JsonObject arg0) {
      m++;
      FontPreset.clear();
      PetGeometryBuilder.clear();
      c = new GuiWorkspace.Type_a(new GuiWorkspace.Type_g(1.0, 0.05), false, true, false);
      y = n;

      for (Entry entry : arg0.entrySet()) {
         try {
            JsonElement jsonelement = (JsonElement)entry.getValue();
            String s = (String)entry.getKey();
            switch (s) {
               case "category":
                  I = jsonelement.getAsString().equals("COSMETICS")
                     ? "COSMETICS"
                     : (
                        jsonelement.getAsString().equals("BASE_FINDING")
                           ? "BASE_FINDING"
                           : (
                              jsonelement.getAsString().equals("MISC")
                                 ? "MISC"
                                 : (jsonelement.getAsString().equals("WORLD") ? "RENDER" : Category.valueOf(jsonelement.getAsString()).name())
                           )
                     );
                  break;
               case "clickGui":
                  y = GuiWorkspace.Type_e.load(jsonelement.getAsJsonObject());
                  break;
               case "accent":
                  AutoCloseableResource.w = jsonelement.getAsInt();
                  break;
               case "secondary":
                  AutoCloseableResource.Q = jsonelement.getAsInt();
                  break;
               case "bloom":
                  BloomQuality.U = BloomQuality.Type_w.valueOf(jsonelement.getAsString());
                  break;
               case "bloomIntensity":
                  BloomQuality.h = EntityDistanceCalc(jsonelement, 0.0F, 2.0F);
                  break;
               case "bloomRadius":
                  BloomQuality.X = EntityDistanceCalc(jsonelement, 0.5F, 3.0F);
                  break;
               case "blur":
                  BloomQuality.v = BloomQuality.Type_w.valueOf(jsonelement.getAsString());
                  break;
               case "hudEditor":
                  JsonObject jsonobject = jsonelement.getAsJsonObject();
                  c = new GuiWorkspace.Type_a(
                     new GuiWorkspace.Type_g(
                        jsonobject.has("x") ? jsonobject.get("x").getAsDouble() : 1.0, jsonobject.has("y") ? jsonobject.get("y").getAsDouble() : 0.05
                     ),
                     jsonobject.has("collapsed") && jsonobject.get("collapsed").getAsBoolean(),
                     !jsonobject.has("snapping") || jsonobject.get("snapping").getAsBoolean(),
                     jsonobject.has("grid") && jsonobject.get("grid").getAsBoolean()
                  );
                  break;
               case "hudStyles":
                  for (Entry entry2 : jsonelement.getAsJsonObject().entrySet()) {
                     try {
                        JsonObject jsonobject1 = ((JsonElement)entry2.getValue()).getAsJsonObject();
                        FontPreset.put(
                           (String)entry2.getKey(),
                           new GuiWorkspace.Type_z(
                              jsonobject1.has("scale") ? jsonobject1.get("scale").getAsDouble() : 1.0,
                              jsonobject1.has("hidden") && jsonobject1.get("hidden").getAsBoolean()
                           )
                        );
                     } catch (RuntimeException runtimeexception1) {
                        ClientLog.oAsVoid("Config", "Invalid HUD style {} ignored", entry2.getKey());
                     }
                  }
                  break;
               case "hud":
                  for (Entry entry1 : jsonelement.getAsJsonObject().entrySet()) {
                     try {
                        JsonArray jsonarray = ((JsonElement)entry1.getValue()).getAsJsonArray();
                        PetGeometryBuilder.put((String)entry1.getKey(), new GuiWorkspace.Type_g(jsonarray.get(0).getAsDouble(), jsonarray.get(1).getAsDouble()));
                     } catch (RuntimeException runtimeexception) {
                        ClientLog.oAsVoid("Config", "Invalid HUD position {} ignored: {}", entry1.getKey(), runtimeexception.toString());
                     }
                  }
                  break;
               default:
                  ClientLog.oAsVoid("Config", "Unknown UI setting {} ignored", entry.getKey());
            }
         } catch (RuntimeException runtimeexception2) {
            ClientLog.oAsVoid("Config", "Invalid UI setting {} ignored: {}", entry.getKey(), runtimeexception2.toString());
         }
      }
   }

   public record Type_a(GuiWorkspace.Type_g panel, boolean collapsed, boolean snapping, boolean grid) {
   }

   public record Type_e(String page, String module, String query, int moduleScroll, int settingScroll) {
      public Type_e(String page, String module, String query, int moduleScroll, int settingScroll) {
         if (!Set.of("Modules", "Configs", "Settings").contains(page)) {
            throw new IllegalArgumentException("Unknown ClickGUI page");
         } else if (module != null && query != null && module.length() <= 128 && query.length() <= 256) {
            if (module.equals("Trails") || module.equals("BreadCrumbs")) {
               module = "Player Trail";
            }

            moduleScroll = Math.clamp((long)moduleScroll, 0, 100000);
            settingScroll = Math.clamp((long)settingScroll, 0, 100000);
            this.page = page;
            this.module = module;
            this.query = query;
            this.moduleScroll = moduleScroll;
            this.settingScroll = settingScroll;
         } else {
            throw new IllegalArgumentException("Invalid ClickGUI selection/search");
         }
      }

      public JsonObject save() {
         JsonObject jsonobject = new JsonObject();
         jsonobject.addProperty("page", this.page);
         jsonobject.addProperty("module", this.module);
         jsonobject.addProperty("query", this.query);
         jsonobject.addProperty("moduleScroll", this.moduleScroll);
         jsonobject.addProperty("settingScroll", this.settingScroll);
         return jsonobject;
      }

      public static GuiWorkspace.Type_e load(JsonObject arg0) {
         return new GuiWorkspace.Type_e(
            GuiWorkspace.PAsString(arg0.has("page") ? arg0.get("page").getAsString() : "Modules"),
            arg0.has("module") ? arg0.get("module").getAsString() : "",
            arg0.has("query") ? arg0.get("query").getAsString() : "",
            arg0.has("moduleScroll") ? arg0.get("moduleScroll").getAsInt() : 0,
            arg0.has("settingScroll") ? arg0.get("settingScroll").getAsInt() : 0
         );
      }
   }

   public record Type_g(double x, double y) {
      public Type_g(double x, double y) {
         if (Double.isFinite(x) && Double.isFinite(y)) {
            x = Math.clamp(x, 0.0, 1.0);
            y = Math.clamp(y, 0.0, 1.0);
            this.x = x;
            this.y = y;
         } else {
            throw new IllegalArgumentException("Nonfinite HUD position");
         }
      }
   }

   public record Type_z(double scale, boolean hidden) {
      public Type_z(double scale, boolean hidden) {
         if (!Double.isFinite(scale)) {
            throw new IllegalArgumentException("Nonfinite HUD scale");
         } else {
            scale = Math.clamp(scale, 0.5, 2.5);
            this.scale = scale;
            this.hidden = hidden;
         }
      }
   }
}

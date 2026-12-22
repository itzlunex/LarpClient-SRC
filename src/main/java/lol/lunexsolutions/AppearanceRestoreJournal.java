package lol.lunexsolutions;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lol.lunexsolutions.module.ChinaHat;
import lol.lunexsolutions.module.CustomSky;
import lol.lunexsolutions.module.HitFX;
import lol.lunexsolutions.module.JumpFX;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.Setting;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;

public final class AppearanceRestoreJournal {
   private static final Gson n = new Gson();
   private boolean d;
   private boolean K;
   private String S = "";
   private JsonObject A;

   public boolean uAsBoolean() {
      return this.d && this.K;
   }

   public void HAsVoid(String arg1, String arg2) {
      if (this.d && this.S.equals(arg1)) {
         this.S = ProfileCodec.IAsString(arg2);
      }
   }

   public JsonObject kAsJsonObject() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("active", this.d);
      if (this.d && this.A != null) {
         jsonobject.addProperty("profile", this.S);
         jsonobject.add("previous", this.A.deepCopy());
      }

      return jsonobject;
   }

   public static AppearanceRestoreJournal sAsX5(JsonObject arg0) {
      AppearanceRestoreJournal appearancerestorejournal = new AppearanceRestoreJournal();

      try {
         if (!ProfileCodec.SAsBoolean(arg0.get("active"))) {
            return appearancerestorejournal;
         }

         String s = ProfileCodec.IAsString(ProfileCodec.MAsString(arg0, "profile", 128));
         JsonObject jsonobject = arg0.getAsJsonObject("previous");
         if (jsonobject == null || jsonobject.size() != 4) {
            throw new IllegalArgumentException("Incomplete restore journal");
         }

         appearancerestorejournal.d = true;
         appearancerestorejournal.S = s;
         appearancerestorejournal.A = jsonobject.deepCopy();
      } catch (RuntimeException runtimeexception) {
         ClientLog.oAsVoid("Israel mode", "Invalid local restore journal ignored; profile values retained: {}", runtimeexception.toString());
      }

      return appearancerestorejournal;
   }

   private static <T extends Module> T vAsModule(List<Module> arg0, Class<T> arg1) {
      return arg0.stream()
         .filter(arg1::isInstance)
         .map(arg1::cast)
         .findFirst()
         .orElseThrow(() -> new IllegalStateException("Missing cosmetic: " + arg1.getSimpleName()));
   }

   private static List<AppearanceRestoreJournal.Type_q> nAsList(List<Module> arg0) {
      CustomSky customsky = vAsModule(arg0, CustomSky.class);
      ChinaHat chinahat = vAsModule(arg0, ChinaHat.class);
      JumpFX jumpfx = vAsModule(arg0, JumpFX.class);
      HitFX hitfx = vAsModule(arg0, HitFX.class);
      return List.of(
         new AppearanceRestoreJournal.Type_q(customsky, Map.of(customsky.YAsModeSetting(), "Israel Flag")),
         new AppearanceRestoreJournal.Type_q(chinahat, Map.of(chinahat.XAsSetting(), "Kippah", chinahat.WAsSetting(), true)),
         new AppearanceRestoreJournal.Type_q(jumpfx, Map.of(jumpfx.FAsSetting(), "Star of David")),
         new AppearanceRestoreJournal.Type_q(hitfx, Map.of(hitfx.rAsSetting(), "Cash", hitfx.tAsSetting(), true))
      );
   }

   private static JsonObject KAsJsonObject(List<AppearanceRestoreJournal.Type_q> arg0) {
      JsonObject jsonobject = new JsonObject();

      for (AppearanceRestoreJournal.Type_q appearancerestorejournal$type_q : arg0) {
         JsonObject jsonobject1 = new JsonObject();
         jsonobject1.addProperty("enabled", appearancerestorejournal$type_q.module.isEnabled());
         JsonObject jsonobject2 = new JsonObject();
         appearancerestorejournal$type_q.values.keySet().forEach(var1x -> jsonobject2.add(var1x.getName(), Aura.toJsonTree(var1x.getValue())));
         jsonobject1.add("settings", jsonobject2);
         jsonobject.add(appearancerestorejournal$type_q.module.getName(), jsonobject1);
      }

      return jsonobject;
   }

   private static List<AppearanceRestoreJournal.Type_q> EAsList(List<AppearanceRestoreJournal.Type_q> arg0, JsonObject arg1) {
      if (arg1 != null && arg1.size() == arg0.size()) {
         ArrayList arraylist = new ArrayList();

         for (AppearanceRestoreJournal.Type_q appearancerestorejournal$type_q : arg0) {
            JsonObject jsonobject = arg1.getAsJsonObject(appearancerestorejournal$type_q.module.getName());
            ProfileCodec.SAsBoolean(jsonobject.get("enabled"));
            JsonObject jsonobject1 = jsonobject.getAsJsonObject("settings");
            if (jsonobject1.size() != appearancerestorejournal$type_q.values.size()) {
               throw new IllegalArgumentException("Unexpected restore settings");
            }

            LinkedHashMap linkedhashmap = new LinkedHashMap();

            for (Setting setting : appearancerestorejournal$type_q.values.keySet()) {
               linkedhashmap.put(setting, SettingValueCodec.jAsObject(setting, jsonobject1.get(setting.getName()), true));
            }

            arraylist.add(new AppearanceRestoreJournal.Type_q(appearancerestorejournal$type_q.module, linkedhashmap));
         }

         return arraylist;
      } else {
         throw new IllegalArgumentException("Invalid restore journal");
      }
   }

   private static void LAsVoid(List<AppearanceRestoreJournal.Type_q> arg0, JsonObject arg1) {
      for (AppearanceRestoreJournal.Type_q appearancerestorejournal$type_q : arg0) {
         appearancerestorejournal$type_q.values.forEach((var0x, var1x) -> {
            if (!Objects.equals(var0x.getValue(), var1x)) {
               ((Setting<? super Object>)var0x).setValue(var1x);
            }
         });
         int i = arg1 != null && !ProfileCodec.SAsBoolean(arg1.getAsJsonObject(appearancerestorejournal$type_q.module.getName()).get("enabled")) ? 0 : 1;
         appearancerestorejournal$type_q.module.setEnabled(i != 0);
         if ((appearancerestorejournal$type_q.module.isEnabled() ? 1 : 0) != i) {
            throw new IllegalStateException("Cosmetic activation failed: " + appearancerestorejournal$type_q.module.getName());
         }
      }
   }

   public boolean lAsBoolean(boolean arg1, List<Module> arg2, String arg3, BooleanSupplier arg4) {
      if (arg1 == this.uAsBoolean()) {
         return true;
      } else {
         try {
            List list = nAsList(arg2);
            if (arg1) {
               this.A = KAsJsonObject(list);
               this.S = ProfileCodec.IAsString(arg3);
               this.d = true;
               if (!arg4.getAsBoolean()) {
                  this.d = false;
                  this.A = null;
                  return false;
               }

               this.K = true;

               try {
                  LAsVoid(list, null);
               } catch (RuntimeException runtimeexception3) {
                  try {
                     LAsVoid(EAsList(list, this.A), this.A);
                     this.d = this.K = false;
                  } catch (RuntimeException runtimeexception1) {
                     runtimeexception3.addSuppressed(runtimeexception1);
                  }

                  arg4.getAsBoolean();
                  throw runtimeexception3;
               }
            } else {
               List list1 = EAsList(list, this.A);
               this.d = false;
               if (!arg4.getAsBoolean()) {
                  this.d = true;
                  return false;
               }

               try {
                  LAsVoid(list1, this.A);
                  this.K = false;
                  this.A = null;
                  this.S = "";
               } catch (RuntimeException runtimeexception2) {
                  this.d = true;

                  try {
                     LAsVoid(list, null);
                  } catch (RuntimeException runtimeexception) {
                     runtimeexception2.addSuppressed(runtimeexception);
                  }

                  arg4.getAsBoolean();
                  throw runtimeexception2;
               }
            }

            ClientLog.GenericVoidOps("Israel mode", arg1 ? "Enabled four cosmetics; previous choices saved locally" : "Disabled; previous cosmetic choices restored");
            return true;
         } catch (RuntimeException runtimeexception4) {
            ClientLog.lAsVoid("Israel mode", "Could not change cosmetic preset; restore journal retained where needed", runtimeexception4);
            return false;
         }
      }
   }

   public boolean yAsBoolean(List<Module> arg1, String arg2, BooleanSupplier arg3) {
      if (this.d && !this.K) {
         try {
            if (!this.S.equals(arg2)) {
               throw new IllegalArgumentException("Active profile changed outside the client");
            } else {
               List list = nAsList(arg1);
               List list1 = EAsList(list, this.A);

               try {
                  LAsVoid(list, null);
                  this.K = true;
               } catch (RuntimeException runtimeexception1) {
                  try {
                     LAsVoid(list1, this.A);
                  } catch (RuntimeException runtimeexception) {
                     runtimeexception1.addSuppressed(runtimeexception);
                     this.K = true;
                     ClientLog.lAsVoid("Israel mode", "Preset recovery failed; local restore journal retained for Off retry", runtimeexception1);
                     return false;
                  }

                  throw runtimeexception1;
               }

               ClientLog.GenericVoidOps("Israel mode", "Resumed local cosmetic preset for {}", this.S);
               return true;
            }
         } catch (RuntimeException runtimeexception2) {
            this.d = this.K = false;
            this.A = null;
            this.S = "";
            arg3.getAsBoolean();
            ClientLog.lAsVoid("Israel mode", "Could not resume preset; loaded profile retained", runtimeexception2);
            return false;
         }
      } else {
         return true;
      }
   }

   public void yAsVoid(List<Module> arg1, BooleanSupplier arg2) {
      if (this.uAsBoolean() && !this.lAsBoolean(false, arg1, this.S, arg2)) {
         throw new IllegalStateException("Israel mode restore/save failed; configuration load cancelled");
      }
   }

   public void HAsVoid(Module arg1, JsonObject arg2) {
      if (this.uAsBoolean() && this.A != null && this.A.has(arg1.getName())) {
         JsonObject jsonobject = this.A.getAsJsonObject(arg1.getName());
         arg2.add("enabled", jsonobject.get("enabled").deepCopy());
         JsonObject jsonobject1 = arg2.getAsJsonObject("settings");
         jsonobject.getAsJsonObject("settings")
            .entrySet()
            .forEach(var1x -> jsonobject1.add((String)var1x.getKey(), ((JsonElement)var1x.getValue()).deepCopy()));
      }
   }

   private record Type_q(Module module, Map<Setting<?>, Object> values) {
   }
}

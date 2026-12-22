package lol.lunexsolutions;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lol.lunexsolutions.module.AmbientParticles;
import lol.lunexsolutions.module.CustomSky;
import lol.lunexsolutions.module.HitFX;
import lol.lunexsolutions.module.JumpFX;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.PlayerTrail;
import lol.lunexsolutions.module.SelfVisuals;
import lol.lunexsolutions.module.Setting;
import lol.lunexsolutions.module.TargetAura;
import lol.lunexsolutions.module.WorldColor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.stream.Collectors;

public final class ActiveProfileJournal {
   private static final Gson N = new Gson();
   private boolean o;
   private boolean J;
   private String A = "";
   private JsonObject n;
   private int t = 3;

   public boolean RAsBoolean() {
      return this.o && this.J;
   }

   public void JDoubleOps(String arg1, String arg2) {
      if (this.o && this.A.equals(arg1)) {
         this.A = ProfileCodec.IAsString(arg2);
      }
   }

   public JsonObject XAsJsonObject() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("active", this.o);
      jsonobject.addProperty("version", this.t);
      if (this.o && this.n != null) {
         jsonobject.addProperty("profile", this.A);
         jsonobject.add("previous", this.n.deepCopy());
      }

      return jsonobject;
   }

   public static ActiveProfileJournal FAsAs(JsonObject arg0) {
      ActiveProfileJournal activeprofilejournal = new ActiveProfileJournal();

      try {
         if (!ProfileCodec.SAsBoolean(arg0.get("active"))) {
            return activeprofilejournal;
         }

         String s = ProfileCodec.IAsString(ProfileCodec.MAsString(arg0, "profile", 128));
         JsonObject jsonobject = arg0.getAsJsonObject("previous");
         if (arg0.has("version")) {
            ProfileCodec.Obf_5819aee9(arg0.get("version"), 1.0, 3.0, true);
         }

         int i = arg0.has("version") ? arg0.get("version").getAsInt() : 1;
         if (jsonobject == null || jsonobject.size() != (i == 1 ? 6 : 8)) {
            throw new IllegalArgumentException("Incomplete restore journal");
         }

         activeprofilejournal.t = i;
         activeprofilejournal.o = true;
         activeprofilejournal.A = s;
         activeprofilejournal.n = jsonobject.deepCopy();
      } catch (RuntimeException runtimeexception) {
         ClientLog.oAsVoid("lunex Preset", "Invalid local restore journal ignored; profile values retained: {}", runtimeexception.toString());
      }

      return activeprofilejournal;
   }

   private static <T extends Module> T sAsModule(List<Module> arg0, Class<T> arg1) {
      return arg0.stream()
         .filter(arg1::isInstance)
         .map(arg1::cast)
         .findFirst()
         .orElseThrow(() -> new IllegalStateException("Missing cosmetic: " + arg1.getSimpleName()));
   }

   private static ActiveProfileJournal.Type_p eAsAs_Type_p(List<Module> arg0, Class<? extends Module> arg1, Object... arg2) {
      Module module = sAsModule(arg0, arg1);
      LinkedHashMap linkedhashmap = new LinkedHashMap();

      for (int i = 0; i < arg2.length; i += 2) {
         String s = (String)arg2[i];
         Setting setting = module.getSettings()
            .stream()
            .filter(var1x -> var1x.getName().equals(s))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Missing preset field: " + module.getName() + "/" + s));
         Object object = SettingValueCodec.jAsObject(setting, Aura.toJsonTree(arg2[i + 1]), true);
         linkedhashmap.put(setting, object);
      }

      return new ActiveProfileJournal.Type_p(module, linkedhashmap);
   }

   private static List<ActiveProfileJournal.Type_p> iAsList(List<Module> arg0) {
      return List.of(
         eAsAs_Type_p(
            arg0,
            CustomSky.class,
            "Sky Style",
            "Nebula",
            "Nebula Brightness",
            0.75,
            "Nebula Saturation",
            0.85,
            "Nebula Intensity",
            0.65,
            "Nebula Motion",
            "Flow",
            "Nebula Animation Speed",
            1.0,
            "Nebula Flow Strength",
            0.35,
            "Nebula Scale",
            1.0,
            "Nebula Color",
            -1,
            "Nebula Rotation Speed",
            0.02,
            "Match Fog",
            true,
            "Clouds",
            false
         ),
         eAsAs_Type_p(
            arg0,
            SelfVisuals.class,
            "Style",
            "Outline",
            "Model Opacity",
            0.85,
            "Outline",
            true,
            "Outline Color",
            -988929,
            "Outline Thickness",
            1.5,
            "Outline Opacity",
            0.8,
            "Outline Bloom",
            true,
            "Model Bloom",
            false,
            "Third Person",
            true
         ),
         eAsAs_Type_p(
            arg0,
            PlayerTrail.class,
            "Style",
            "Glow",
            "Player",
            true,
            "Width",
            0.09,
            "Lifetime",
            0.8,
            "Bloom",
            true,
            "Smoothing",
            true,
            "Color",
            -2043905,
            "Gradient",
            -7909428,
            "Trail Particles",
            true
         ),
         eAsAs_Type_p(
            arg0,
            TargetAura.class,
            "Style",
            "Halo",
            "Speed",
            0.45,
            "Width",
            0.035,
            "Particles Per Second",
            12.0,
            "Bloom",
            true,
            "Theme Colors",
            false,
            "Color",
            -1780481,
            "Gradient",
            -7054365
         ),
         eAsAs_Type_p(
            arg0,
            HitFX.class,
            "Preset",
            "Energy",
            "Particles",
            true,
            "Hit Rings",
            true,
            "Amount",
            14.0,
            "Size",
            0.07,
            "Lifetime",
            0.6,
            "Bloom",
            true,
            "Color",
            -2571009,
            "Gradient",
            -7977523,
            "Ring Size",
            0.7,
            "Ring Fade",
            0.55
         ),
         eAsAs_Type_p(
            arg0,
            JumpFX.class,
            "Mode",
            "Terrain",
            "Color Theme",
            "Custom",
            "Color",
            -3758859,
            "Maximum Radius",
            3.0,
            "Pulse Duration",
            0.9,
            "Opacity",
            0.7,
            "Glow Intensity",
            0.55
         ),
         eAsAs_Type_p(
            arg0,
            WorldColor.class,
            "Ambient Color",
            -5342721,
            "Ambient Strength",
            0.65,
            "Tint",
            -1517057,
            "Shadow Tint",
            -3363084,
            "Highlight Tint",
            -923393,
            "Saturation",
            0.85,
            "Contrast",
            1.0,
            "Exposure",
            0.05,
            "Gamma",
            1.0,
            "Vignette",
            0.08
         ),
         eAsAs_Type_p(
            arg0,
            AmbientParticles.class,
            "Style",
            "Both",
            "Radius",
            12.0,
            "Height",
            10.0,
            "Density",
            160.0,
            "Lifetime",
            5.0,
            "Speed",
            1.5,
            "Size",
            0.05,
            "Comet Count",
            12.0,
            "Vertical Travel",
            3.0,
            "Sideways Travel",
            2.5,
            "Motion Period",
            5.0,
            "Maximum Particles",
            1536.0,
            "Trail Length",
            0.8,
            "Trail Width",
            0.025,
            "Color",
            -1517057,
            "Tail Color",
            -6794006,
            "Opacity",
            0.7,
            "Bloom",
            true
         )
      );
   }

   private static JsonObject jAsJsonObject(List<ActiveProfileJournal.Type_p> arg0) {
      JsonObject jsonobject = new JsonObject();

      for (ActiveProfileJournal.Type_p activeprofilejournal$type_p : arg0) {
         JsonObject jsonobject1 = new JsonObject();
         jsonobject1.addProperty("enabled", activeprofilejournal$type_p.module.isEnabled());
         JsonObject jsonobject2 = new JsonObject();
         activeprofilejournal$type_p.values.keySet().forEach(var1x -> jsonobject2.add(var1x.getName(), Aura.toJsonTree(var1x.getValue())));
         jsonobject1.add("settings", jsonobject2);
         jsonobject.add(activeprofilejournal$type_p.module.getName(), jsonobject1);
      }

      return jsonobject;
   }

   private static List<ActiveProfileJournal.Type_p> qAsList(List<ActiveProfileJournal.Type_p> arg0, JsonObject arg1) {
      if (arg1 != null && arg1.size() == arg0.size()) {
         ArrayList arraylist = new ArrayList();

         for (ActiveProfileJournal.Type_p activeprofilejournal$type_p : arg0) {
            JsonObject jsonobject = arg1.getAsJsonObject(activeprofilejournal$type_p.module.getName());
            ProfileCodec.SAsBoolean(jsonobject.get("enabled"));
            JsonObject jsonobject1 = jsonobject.getAsJsonObject("settings");
            if (jsonobject1.size() != activeprofilejournal$type_p.values.size()) {
               throw new IllegalArgumentException("Unexpected restore settings");
            }

            LinkedHashMap linkedhashmap = new LinkedHashMap();

            for (Setting setting : activeprofilejournal$type_p.values.keySet()) {
               linkedhashmap.put(setting, SettingValueCodec.jAsObject(setting, jsonobject1.get(setting.getName()), true));
            }

            arraylist.add(new ActiveProfileJournal.Type_p(activeprofilejournal$type_p.module, linkedhashmap));
         }

         return arraylist;
      } else {
         throw new IllegalArgumentException("Invalid restore journal");
      }
   }

   private static void hAsVoid(List<ActiveProfileJournal.Type_p> arg0, JsonObject arg1) {
      for (ActiveProfileJournal.Type_p activeprofilejournal$type_p : arg0) {
         activeprofilejournal$type_p.values.forEach((var0x, var1x) -> {
            if (!Objects.equals(var0x.getValue(), var1x)) {
               ((Setting<? super Object>)var0x).setValue(var1x);
            }
         });
         int i = arg1 != null && !ProfileCodec.SAsBoolean(arg1.getAsJsonObject(activeprofilejournal$type_p.module.getName()).get("enabled")) ? 0 : 1;
         activeprofilejournal$type_p.module.setEnabled(i != 0);
         if ((activeprofilejournal$type_p.module.isEnabled() ? 1 : 0) != i) {
            throw new IllegalStateException("Cosmetic activation failed: " + activeprofilejournal$type_p.module.getName());
         }
      }
   }

   private static void uAsVoid(BooleanSupplier arg0, RuntimeException arg1) {
      try {
         if (!arg0.getAsBoolean()) {
            ClientLog.oAsVoid("lunex Preset", "Recovery preference save failed; in-memory state retained for retry");
         }
      } catch (RuntimeException runtimeexception) {
         arg1.addSuppressed(runtimeexception);
      }
   }

   public boolean WAsBoolean(boolean arg1, List<Module> arg2, String arg3, BooleanSupplier arg4) {
      if (arg1 == this.RAsBoolean()) {
         return true;
      } else {
         try {
            List list = iAsList(arg2);
            if (arg1) {
               this.t = 3;
               this.n = jAsJsonObject(list);
               this.A = ProfileCodec.IAsString(arg3);
               this.o = true;

               try {
                  if (!arg4.getAsBoolean()) {
                     this.o = false;
                     this.n = null;
                     this.A = "";
                     return false;
                  }
               } catch (RuntimeException runtimeexception4) {
                  this.o = false;
                  this.n = null;
                  this.A = "";
                  throw runtimeexception4;
               }

               this.J = true;

               try {
                  hAsVoid(list, null);
               } catch (RuntimeException runtimeexception3) {
                  try {
                     hAsVoid(qAsList(list, this.n), this.n);
                     this.o = this.J = false;
                  } catch (RuntimeException runtimeexception1) {
                     runtimeexception3.addSuppressed(runtimeexception1);
                  }

                  uAsVoid(arg4, runtimeexception3);
                  throw runtimeexception3;
               }
            } else {
               List list1 = qAsList(list, this.n);
               this.o = false;

               try {
                  if (!arg4.getAsBoolean()) {
                     this.o = true;
                     return false;
                  }
               } catch (RuntimeException runtimeexception5) {
                  this.o = true;
                  throw runtimeexception5;
               }

               try {
                  hAsVoid(list1, this.n);
                  this.J = false;
                  this.n = null;
                  this.A = "";
               } catch (RuntimeException runtimeexception2) {
                  this.o = true;

                  try {
                     hAsVoid(list, null);
                  } catch (RuntimeException runtimeexception) {
                     runtimeexception2.addSuppressed(runtimeexception);
                  }

                  uAsVoid(arg4, runtimeexception2);
                  throw runtimeexception2;
               }
            }

            ClientLog.GenericVoidOps("lunex Preset", arg1 ? "Enabled eight cosmetics; previous choices saved locally" : "Disabled; previous cosmetic choices restored");
            return true;
         } catch (RuntimeException runtimeexception6) {
            ClientLog.lAsVoid("lunex Preset", "Could not change cosmetic preset; restore journal retained where needed", runtimeexception6);
            return false;
         }
      }
   }

   public boolean DAsBoolean(List<Module> arg1, String arg2, BooleanSupplier arg3) {
      if (this.o && !this.J) {
         try {
            if (!this.A.equals(arg2)) {
               throw new IllegalArgumentException("Active profile changed outside the client");
            } else {
               List list = iAsList(arg1);
               if (this.t < 3 && !this.RAsBoolean(list, arg3)) {
                  return false;
               } else {
                  List list1 = qAsList(list, this.n);

                  try {
                     hAsVoid(list, null);
                     this.J = true;
                  } catch (RuntimeException runtimeexception1) {
                     try {
                        hAsVoid(list1, this.n);
                     } catch (RuntimeException runtimeexception) {
                        runtimeexception1.addSuppressed(runtimeexception);
                        this.J = true;
                        ClientLog.lAsVoid("lunex Preset", "Preset recovery failed; local restore journal retained for Off retry", runtimeexception1);
                        return false;
                     }

                     throw runtimeexception1;
                  }

                  ClientLog.GenericVoidOps("lunex Preset", "Resumed local cosmetic preset for {}", this.A);
                  return true;
               }
            }
         } catch (RuntimeException runtimeexception2) {
            this.o = this.J = false;
            this.n = null;
            this.A = "";
            uAsVoid(arg3, runtimeexception2);
            ClientLog.lAsVoid("lunex Preset", "Could not resume preset; loaded profile retained", runtimeexception2);
            return false;
         }
      } else {
         return true;
      }
   }

   private boolean RAsBoolean(List<ActiveProfileJournal.Type_p> arg1, BooleanSupplier arg2) {
      JsonObject jsonobject = jAsJsonObject(arg1);
      Set set = Set.of("Sky Style", "Nebula Brightness", "Nebula Saturation", "Nebula Intensity");
      Set set1 = Set.of("Vertical Travel", "Sideways Travel", "Motion Period", "Maximum Particles");
      int i = 0;

      for (ActiveProfileJournal.Type_p activeprofilejournal$type_p : arg1) {
         if (this.t != 1 || !(activeprofilejournal$type_p.module instanceof WorldColor) && !(activeprofilejournal$type_p.module instanceof AmbientParticles)) {
            JsonObject jsonobject1 = this.n.getAsJsonObject(activeprofilejournal$type_p.module.getName());
            ProfileCodec.SAsBoolean(jsonobject1.get("enabled"));
            JsonObject jsonobject2 = jsonobject1.getAsJsonObject("settings");
            Set set2 = this.t == 1 && activeprofilejournal$type_p.module instanceof CustomSky
               ? set
               : activeprofilejournal$type_p.values
                  .keySet()
                  .stream()
                  .map(Setting::getName)
                  .filter(var2x -> !(activeprofilejournal$type_p.module instanceof AmbientParticles) || !set1.contains(var2x))
                  .collect(Collectors.toSet());
            if (!jsonobject2.keySet().equals(set2)) {
               throw new IllegalArgumentException("Invalid legacy restore fields");
            }

            JsonObject jsonobject3 = jsonobject.getAsJsonObject(activeprofilejournal$type_p.module.getName());
            jsonobject3.add("enabled", jsonobject1.get("enabled").deepCopy());

            for (Setting setting : activeprofilejournal$type_p.values.keySet()) {
               if (jsonobject2.has(setting.getName())) {
                  SettingValueCodec.jAsObject(setting, jsonobject2.get(setting.getName()), true);
                  jsonobject3.getAsJsonObject("settings").add(setting.getName(), jsonobject2.get(setting.getName()).deepCopy());
               }
            }

            i++;
         }
      }

      if (i != this.n.size()) {
         throw new IllegalArgumentException("Invalid legacy restore modules");
      } else {
         JsonObject jsonobject4 = this.n;
         int j = this.t;
         this.n = jsonobject;
         this.t = 3;

         try {
            if (arg2.getAsBoolean()) {
               return true;
            }
         } catch (RuntimeException runtimeexception) {
            ClientLog.oAsVoid("lunex Preset", "Preset journal upgrade save failed; loaded profile retained: {}", runtimeexception.toString());
         }

         this.n = jsonobject4;
         this.t = j;
         return false;
      }
   }

   public void uAsVoid(List<Module> arg1, BooleanSupplier arg2) {
      if (this.RAsBoolean() && !this.WAsBoolean(false, arg1, this.A, arg2)) {
         throw new IllegalStateException("lunex Preset restore/save failed; configuration load cancelled");
      }
   }

   public void aAsVoid(Module arg1, JsonObject arg2) {
      if (this.RAsBoolean() && this.n != null && this.n.has(arg1.getName())) {
         JsonObject jsonobject = this.n.getAsJsonObject(arg1.getName());
         arg2.add("enabled", jsonobject.get("enabled").deepCopy());
         JsonObject jsonobject1 = arg2.getAsJsonObject("settings");
         jsonobject.getAsJsonObject("settings")
            .entrySet()
            .forEach(var1x -> jsonobject1.add((String)var1x.getKey(), ((JsonElement)var1x.getValue()).deepCopy()));
      }
   }

   private record Type_p(Module module, Map<Setting<?>, Object> values) {
   }
}

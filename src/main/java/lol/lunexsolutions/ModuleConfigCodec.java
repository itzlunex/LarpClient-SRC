package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import lol.lunexsolutions.module.AimAssist;
import lol.lunexsolutions.module.Animations;
import lol.lunexsolutions.module.AutoClicker;
import lol.lunexsolutions.module.AutoSell;
import lol.lunexsolutions.module.CustomCrosshair;
import lol.lunexsolutions.module.FakePay;
import lol.lunexsolutions.module.Jesus;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.PlayerModel;
import lol.lunexsolutions.module.Setting;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public record ModuleConfigCodec(boolean enabled, int keybind, Map<Setting<?>, Object> settings, JsonObject archive) {
   public static ModuleConfigCodec decode(Module arg0, JsonObject arg1) {
      if (arg0 instanceof AimAssist) {
         arg1 = ModuleMigrationNames.RAsJsonObject(arg1);
      }

      if (arg0 instanceof PlayerModel) {
         arg1 = ModuleMigrationNames.ZAsJsonObject(arg1);
      }

      if (arg0 instanceof Jesus) {
         arg1 = ModuleMigrationNames.nAsJsonObject(arg1);
      }

      ModuleMigrationNames.RAsVoid(arg1);
      boolean flag = arg1.has("enabled") ? ProfileCodec.SAsBoolean(arg1.get("enabled")) : arg0.isEnabled();
      int i = arg0.getKeyBind();
      if (arg1.has("keybind")) {
         JsonElement jsonelement = arg1.get("keybind");
         if (!jsonelement.isJsonPrimitive()) {
            throw new IllegalArgumentException("Invalid module keybind");
         }

         double d0 = jsonelement.getAsDouble();
         if (!Double.isFinite(d0) || d0 != Math.rint(d0) || d0 < -1.0 || d0 > 348.0) {
            throw new IllegalArgumentException("Invalid module keybind");
         }

         i = (int)d0;
      }

      JsonObject jsonobject = arg1.has("settings") ? arg1.getAsJsonObject("settings").deepCopy() : new JsonObject();
      if (arg0 instanceof AutoClicker) {
         AutoClicker.DAsVoid(jsonobject);
      }

      if (arg0 instanceof FakePay) {
         FakePay.hAsVoid(jsonobject);
      }

      if (arg0 instanceof CustomCrosshair) {
         CustomCrosshair.aAsVoid(jsonobject);
      }

      if (arg0 instanceof Animations) {
         Animations.QAsVoid(jsonobject);
      }

      if (arg0 instanceof AutoSell) {
         SelectionSettings.EAsVoid(jsonobject);
      }

      LinkedHashMap linkedhashmap = new LinkedHashMap();

      for (Entry entry : jsonobject.entrySet()) {
         Setting setting = arg0.getSettings().stream().filter(var1x -> var1x.getName().equals(entry.getKey())).findFirst().orElse(null);
         if (setting == null) {
            ClientLog.oAsVoid("Config", "Unknown setting {}.{} ignored", arg0.getName(), entry.getKey());
         } else {
            try {
               linkedhashmap.put(setting, SettingValueCodec.jAsObject(setting, (JsonElement)entry.getValue(), true));
            } catch (RuntimeException runtimeexception) {
               ClientLog.oAsVoid("Config", "Invalid {}.{}; keeping prior/default value: {}", arg0.getName(), setting.getName(), runtimeexception.toString());
            }
         }
      }

      JsonObject jsonobject1 = arg1.has("legacySettings") ? arg1.getAsJsonObject("legacySettings").deepCopy() : null;
      return new ModuleConfigCodec(flag, i, Collections.unmodifiableMap(linkedhashmap), jsonobject1);
   }

   public void apply(Module arg1) {
      boolean flag = arg1.isEnabled();
      int i = arg1.getKeyBind();
      LinkedHashMap linkedhashmap = new LinkedHashMap();

      for (Setting setting : arg1.getSettings()) {
         linkedhashmap.put(setting, setting.getValue());
      }

      try {
         if (flag) {
            arg1.disable();
         }

         arg1.setKeyBind(this.keybind);
         ((Map<Setting<?>, Object>)this.settings).forEach((arg0, var1x) -> ((Setting<Object>)arg0).setValue(var1x));
         arg1.setEnabled(this.enabled);
      } catch (RuntimeException runtimeexception1) {
         RuntimeException runtimeexception2 = runtimeexception1;
         arg1.setKeyBind(i);

         for (Object _o : linkedhashmap.entrySet()) {
            Object oEntry = (Object)_o;
            Entry entry = (Entry)oEntry;
            try {
               ((Setting)entry.getKey()).setValue(entry.getValue());
            } catch (RuntimeException runtimeexception) {
               runtimeexception2.addSuppressed(runtimeexception);
            }
         }

         arg1.setEnabled(flag);
         throw runtimeexception2;
      }
   }
}

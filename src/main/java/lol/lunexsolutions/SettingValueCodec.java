package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.KeybindSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import lol.lunexsolutions.module.TextSetting;

public final class SettingValueCodec {
   public static Object jAsObject(Setting<?> arg0, JsonElement arg1, boolean arg2) {
      if (arg1 != null && arg1.isJsonPrimitive()) {
         JsonPrimitive jsonprimitive = arg1.getAsJsonPrimitive();
         if (arg0 instanceof BooleanSetting) {
            if (!jsonprimitive.isBoolean()) {
               throw new IllegalArgumentException("Expected boolean");
            } else {
               return jsonprimitive.getAsBoolean();
            }
         } else if (arg0 instanceof TextSetting) {
            if (!jsonprimitive.isString()) {
               throw new IllegalArgumentException("Expected text");
            } else {
               return TextSetting.oAsString(jsonprimitive.getAsString());
            }
         } else if (arg0 instanceof ModeSetting modesetting) {
            if (jsonprimitive.isString() && modesetting.acceptsValue(jsonprimitive.getAsString())) {
               return jsonprimitive.getAsString();
            } else {
               throw new IllegalArgumentException("Unsupported mode");
            }
         } else if (arg2 && !jsonprimitive.isNumber()) {
            throw new IllegalArgumentException("Expected number");
         } else {
            double d0 = jsonprimitive.getAsDouble();
            if (!Double.isFinite(d0)) {
               throw new IllegalArgumentException("Nonfinite setting");
            } else if (arg0 instanceof NumberSetting numbersetting) {
               if (arg2 && (d0 < numbersetting.getMin() || d0 > numbersetting.getMax())) {
                  throw new IllegalArgumentException("Setting outside range");
               } else {
                  return d0;
               }
            } else if (!arg2 || d0 == Math.rint(d0) && !(d0 < -2.147483648E9) && !(d0 > 2.147483647E9)) {
               int i = jsonprimitive.getAsInt();
               if (arg0 instanceof KeybindSetting && (i < -1 || i > 348)) {
                  throw new IllegalArgumentException("Invalid keybind");
               } else {
                  return i;
               }
            } else {
               throw new IllegalArgumentException("Expected integer");
            }
         }
      } else {
         throw new IllegalArgumentException("Expected setting primitive");
      }
   }

   public static void lAsVoid(Setting arg0, JsonElement arg1) {
      arg0.setValue(jAsObject(arg0, arg1, false));
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.KeybindNames;

public final class KeybindSetting extends Setting<Integer> {
   public KeybindSetting(String arg1, String arg2, int arg3) {
      super(arg1, arg2, arg3);
   }

   public void lAsVoid(Integer arg1) {
      if (arg1 >= -1 && arg1 <= 348) {
         super.setValue(arg1);
      } else {
         throw new IllegalArgumentException("Invalid key code");
      }
   }

   @Override
   public String getValueAsString() {
      if (KeybindNames.KAsBoolean(this.getValue())) {
         return KeybindNames.pAsString(this.getValue());
      } else {
         return this.getValue() < 0 ? "Unbound" : "Key " + this.getValue();
      }
   }
}

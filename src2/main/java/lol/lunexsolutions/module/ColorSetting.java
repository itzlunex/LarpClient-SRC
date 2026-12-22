package lol.lunexsolutions.module;

public final class ColorSetting extends Setting<Integer> {
   public ColorSetting(String arg1, String arg2, int arg3) {
      super(arg1, arg2, arg3);
   }

   @Override
   public String getValueAsString() {
      return String.format("#%08X", this.getValue());
   }
}

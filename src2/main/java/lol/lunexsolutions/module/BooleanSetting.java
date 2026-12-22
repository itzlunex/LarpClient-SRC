package lol.lunexsolutions.module;

public class BooleanSetting extends Setting<Boolean> {
   public BooleanSetting(String arg1, String arg2, boolean arg3) {
      super(arg1, arg2, arg3);
   }

   public void toggle() {
      this.setValue(!this.getValue());
   }

   @Override
   public String getValueAsString() {
      return this.getValue() ? "ON" : "OFF";
   }
}

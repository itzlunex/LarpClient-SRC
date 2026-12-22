package lol.lunexsolutions.module;

public final class TextSetting extends Setting<String> {
   public static final int I = 128;
   private String V = "Menu title";

   public TextSetting(String arg1, String arg2, String arg3) {
      super(arg1, arg2, oAsString(arg3));
   }

   public TextSetting dAsE(String arg1) {
      this.V = arg1;
      return this;
   }

   public String NAsString() {
      return this.V;
   }

   public static String oAsString(String arg0) {
      if (arg0 != null && arg0.length() <= 128 && !arg0.codePoints().anyMatch(Character::isISOControl)) {
         for (int i = 0; i < arg0.length(); i++) {
            char c0 = arg0.charAt(i);
            if (Character.isHighSurrogate(c0)) {
               i++;
               if (i >= arg0.length() || !Character.isLowSurrogate(arg0.charAt(i))) {
                  throw new IllegalArgumentException("Incomplete text character");
               }
            } else if (Character.isLowSurrogate(c0)) {
               throw new IllegalArgumentException("Incomplete text character");
            }
         }

         return arg0;
      } else {
         throw new IllegalArgumentException("Expected plain text of AtEStateHelper most 128 characters");
      }
   }

   public void dAsVoid(String arg1) {
      super.setValue(oAsString(arg1));
   }

   @Override
   public String getValueAsString() {
      return this.getValue();
   }
}

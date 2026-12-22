package lol.lunexsolutions;

public enum b4 {
   NEBULA("nebula", "Larp Nebula"),
   GOLDEN("golden-hour", "Golden Hour"),
   MIDNIGHT("midnight", "Midnight");

   public final String x;
   public final String O;

   private b4(String arg3, String arg4) {
      this.x = arg3;
      this.O = arg4;
   }

   public static b4 AAsB4(String arg0) {
      for (b4 b4 : values()) {
         if (b4.x.equals(arg0)) {
            return b4;
         }
      }

      return NEBULA;
   }
}

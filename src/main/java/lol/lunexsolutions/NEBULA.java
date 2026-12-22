package lol.lunexsolutions;

public enum NEBULA {
   NEBULA("nebula", "lunex Nebula"),
   GOLDEN("golden-hour", "Golden Hour"),
   MIDNIGHT("midnight", "Midnight");

   public final String x;
   public final String O;

   private NEBULA(String arg3, String arg4) {
      this.x = arg3;
      this.O = arg4;
   }

   public static NEBULA AAsB4(String arg0) {
      for (NEBULA NEBULA : values()) {
         if (NEBULA.x.equals(arg0)) {
            return NEBULA;
         }
      }

      return NEBULA;
   }
}

package com.larpclient;

public enum SkyPreset {
   NEBULA("nebula", "Larp Nebula"),
   GOLDEN("golden-hour", "Golden Hour"),
   MIDNIGHT("midnight", "Midnight");

   public final String x;
   public final String O;

   private SkyPreset(String arg3, String arg4) {
      this.x = arg3;
      this.O = arg4;
   }

   public static SkyPreset AAsB4(String arg0) {
      for (SkyPreset b4 : values()) {
         if (b4.x.equals(arg0)) {
            return b4;
         }
      }

      return NEBULA;
   }
}

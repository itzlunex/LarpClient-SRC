package com.larpclient;

public record TickSchedulerHelper(int background, int title, int subtitle, int accent, boolean light) {
   private static double luminance(int arg0) {
      double d0 = 0.0;

      for (int i = 0; i < 3; i++) {
         double d1 = (arg0 >>> 16 - i * 8 & 0xFF) / 255.0;
         d0 += (d1 <= 0.04045 ? d1 / 12.92 : Math.pow((d1 + 0.055) / 1.055, 2.4)) * (i == 0 ? 0.2126 : (i == 1 ? 0.7152 : 0.0722));
      }

      return d0;
   }

   public static double contrast(int arg0, int arg1) {
      double d0 = luminance(arg0);
      double d1 = luminance(arg1);
      return (Math.max(d0, d1) + 0.05) / (Math.min(d0, d1) + 0.05);
   }

   public static int controlInk(int arg0) {
      return contrast(-1, arg0) > contrast(-15132391, arg0) ? -1 : -15132391;
   }

   public static TickSchedulerHelper atAsMi(double arg0, double arg2, int arg4) {
      int i = ColorMath.xAsInt(ShaderOverlayStyle.M, ShaderOverlayStyle.h, Math.clamp(arg2, 0.0, 1.0)) | 0xFF000000;
      return new TickSchedulerHelper(i, ShaderOverlayStyle.u, ShaderOverlayStyle.e, readableAccent(arg4, i), controlInk(i) == -15132391);
   }

   public static int readableAccent(int arg0, int arg1) {
      int i = arg0 | 0xFF000000;
      if (contrast(i, arg1) >= 3.0) {
         return i;
      } else {
         for (int j = 1; j <= 20; j++) {
            int k = ColorMath.xAsInt(i, ShaderOverlayStyle.u, j / 20.0);
            if (contrast(k, arg1) >= 3.0) {
               return k;
            }
         }

         return ShaderOverlayStyle.u;
      }
   }
}

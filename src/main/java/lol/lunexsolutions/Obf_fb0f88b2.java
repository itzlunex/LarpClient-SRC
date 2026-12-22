package lol.lunexsolutions;

import java.awt.Color;

public final class Obf_fb0f88b2 {
   public static int Obf_fb0f88b2(int arg0, double arg1) {
      return arg0 & 16777215 | (int)(Math.clamp(arg1, 0.0, 1.0) * 255.0) << 24;
   }

   public static int pAsInt(int arg0, double arg1) {
      return Obf_fb0f88b2(arg0, (arg0 >>> 24) / 255.0 * arg1);
   }

   public static int xAsInt(int arg0, int arg1, double arg2) {
      arg2 = Math.clamp(arg2, 0.0, 1.0);
      int i = 0;

      for (int j = 0; j <= 24; j += 8) {
         i |= (int)((arg0 >>> j & 0xFF) * (1.0 - arg2) + (arg1 >>> j & 0xFF) * arg2) << j;
      }

      return i;
   }

   public static int sAsInt(float arg0, float arg1, float arg2) {
      return Color.HSBtoRGB(arg0, arg1, arg2);
   }
}

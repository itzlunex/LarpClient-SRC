package com.larpclient;

public final class KeybindHudHelper {
   public static final int B = 5;
   public static final int s = 20;
   public static final int g = 18;
   public static final double x = 0.421875;
   private static final int[][] e = new int[18][4];

   private KeybindHudHelper() {
   }

   public static int LAsInt(int arg0, int arg1) {
      return e[arg0][arg1];
   }

   public static boolean HAsBoolean(int arg0) {
      return arg0 >= 16 || arg0 % 4 >= 2;
   }

   public static double IAsDouble(int arg0, int arg1) {
      if (HAsBoolean(arg0)) {
         return 0.0014204545454545455;
      } else {
         int i = LAsInt(arg0, arg1) / 4;
         return arg0 % 4 == 0 ? (8.5 + i * 511.0 / 4.0) / 1056.0 : (536.5 + (4 - i) * 511.0 / 4.0) / 1056.0;
      }
   }

   public static double wAsDouble(int arg0, int arg1) {
      return HAsBoolean(arg0) ? 0.005859375 : (LAsInt(arg0, arg1) % 2 == 1 ? 20.5 : 235.5) / 256.0;
   }

   public static int UAsInt(double[] arg0, int arg1, int arg2) {
      int i = LAsInt(arg1, 0) * 3;
      int j = LAsInt(arg1, 1) * 3;
      int k = LAsInt(arg1, 2) * 3;
      double d0 = arg0[j] - arg0[i];
      double d1 = arg0[j + 1] - arg0[i + 1];
      double d2 = arg0[j + 2] - arg0[i + 2];
      double d3 = arg0[k] - arg0[i];
      double d4 = arg0[k + 1] - arg0[i + 1];
      double d5 = arg0[k + 2] - arg0[i + 2];
      double d6 = d1 * d5 - d2 * d4;
      double d7 = d2 * d3 - d0 * d5;
      double d8 = d0 * d4 - d1 * d3;
      double d9 = Math.sqrt(d6 * d6 + d7 * d7 + d8 * d8);
      double d10 = Math.max(0.0, (-d6 * 0.3 + d7 * 0.8 + d8 * 0.5) / (d9 * Math.sqrt(0.98)));
      int l = ColorMath.xAsInt(arg2, arg2 & 0xFF000000, 1.0 - (HAsBoolean(arg1) ? 0.6 + 0.2 * d10 : 0.72 + 0.28 * d10));
      return arg2 & 0xFF000000 | l & 16777215;
   }

   public static void PAsVoid(double[] arg0, double arg1, double[] arg3) {
      for (int i = 0; i < 5; i++) {
         double d0 = (i * 0.5 - 1.0) * arg1;

         for (int j = 0; j < 4; j++) {
            int k = (i * 4 + j) * 3;
            arg0[k] = d0;
            arg0[k + 1] = (j % 2 == 0 ? -1 : 1) * arg1 * 0.421875;
            arg0[k + 2] = arg3[i] + (j < 2 ? 1 : -1) * arg1 * 0.004;
         }
      }
   }

   public static void cAsVoid(double[] arg0, double arg1, double arg3, double arg5, double arg7, double arg9) {
      double d0 = Math.cos(arg3);
      double d1 = Math.sin(arg3);
      double d2 = Math.cos(arg5);
      double d3 = Math.sin(arg5);
      double d4 = Math.cos(arg7);
      double d5 = Math.sin(arg7);

      for (int i = 0; i < 5; i++) {
         double d6 = (i * 0.5 - 1.0) * arg1;
         double d7 = Math.sin(i * 3.141592653589793 / 4.0 + arg9) * arg1 * 0.1;

         for (int j = 0; j < 4; j++) {
            double d8 = (j % 2 == 0 ? -1 : 1) * arg1 * 0.421875;
            double d9 = d7 + (j < 2 ? 1 : -1) * arg1 * 0.004;
            double d10 = d4 * d6 - d5 * d8;
            double d11 = d5 * d6 + d4 * d8;
            double d12 = d2 * d11 - d3 * d9;
            double d13 = d3 * d11 + d2 * d9;
            int k = (i * 4 + j) * 3;
            arg0[k] = d0 * d10 + d1 * d13;
            arg0[k + 1] = d12;
            arg0[k + 2] = -d1 * d10 + d0 * d13;
         }
      }
   }

   static {
      for (int i = 0; i < 4; i++) {
         int j = i * 4;
         int k = j + 4;
         e[i * 4] = new int[]{j, k, k + 1, j + 1};
         e[i * 4 + 1] = new int[]{j + 3, k + 3, k + 2, j + 2};
         e[i * 4 + 2] = new int[]{j + 1, k + 1, k + 3, j + 3};
         e[i * 4 + 3] = new int[]{j + 2, k + 2, k, j};
      }

      e[16] = new int[]{0, 1, 3, 2};
      e[17] = new int[]{18, 19, 17, 16};
   }
}

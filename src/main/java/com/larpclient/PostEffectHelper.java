package com.larpclient;

public final class PostEffectHelper {
   public static final int G = 7;
   public static final int s = 9;
   public static final int f = 504;
   public static final double v = 0.20625;
   public static final double Z = -1.0;
   public static final double e = 8.5;
   public static final double i = 0.0;
   static final double o = 0.0125;
   public static final double A = 0.2375;
   public static final double Q = -0.38;
   static final double c = 0.006;
   static final double q = 0.0375;
   private static final double U = 0.035;
   private static final double D = 0.9;
   private static final double X = 2.0;

   private PostEffectHelper() {
   }

   public static float[] mAsFloatArray(boolean arg0, double arg1, double arg3, double arg5, double arg7, double arg9, double arg11) {
      double d0 = arg0 ? 1.0 : -1.0;
      double[] adouble = hAsDoubleArray2(arg1, d0 * arg3, d0 * arg5);
      double d1 = -1.0 * d0 / 16.0;
      double d2 = 0.53125;
      double d3 = 0.0;
      double d4 = 12.566370614359172 * arg11;
      double d5 = Math.clamp(arg7, 0.0, 1.0);
      double d6 = 0.39999999999999997;
      double d7 = 0.0375 * (1.0 + 0.15 * Math.sin(d4 + 1.3));
      float[] afloat = new float[4536];
      double[] adouble1 = new double[60];
      double[] adouble2 = new double[5];
      double[] adouble3 = new double[5];
      int i = 0;

      for (int j = 0; j < 7; j++) {
         double d8 = -0.38 + arg7 * j / 6.0 + 0.035 * d5 * Math.sin(d4 - j * 0.9);
         double d9 = Math.cos(d8);
         double d10 = Math.sin(d8);
         double d11 = -d0 * d10;
         double d12 = 0.0;
         double d13 = -d9;
         double d14 = d13;
         double d15 = 0.0;
         double d16 = -d11;

         for (int k = 0; k < 5; k++) {
            double d17 = Math.max(0.0, yAsDouble(k) / d6);
            adouble2[k] = 0.2375 - j * 0.006 - d7 * d17 * d17;
            adouble3[k] = yAsDouble(k) > 0.0 ? -2.0 * d7 * d17 / d6 : 0.0;
         }

         KeybindHudHelper.PAsVoid(adouble1, 0.20625, adouble2);

         for (int k1 = 0; k1 < 18; k1++) {
            boolean flag = KeybindHudHelper.HAsBoolean(k1);
            double d18 = 0.0;
            double d19 = 0.0;
            double d20 = 0.0;
            if (flag) {
               int l = KeybindHudHelper.LAsInt(k1, 0) * 3;
               int i1 = KeybindHudHelper.LAsInt(k1, 1) * 3;
               int j1 = KeybindHudHelper.LAsInt(k1, 2) * 3;
               double d21 = adouble1[i1] - adouble1[l];
               double d22 = adouble1[i1 + 1] - adouble1[l + 1];
               double d23 = adouble1[i1 + 2] - adouble1[l + 2];
               double d24 = adouble1[j1] - adouble1[l];
               double d25 = adouble1[j1 + 1] - adouble1[l + 1];
               double d26 = adouble1[j1 + 2] - adouble1[l + 2];
               double d27 = d22 * d26 - d23 * d25;
               double d28 = d23 * d24 - d21 * d26;
               double d29 = d21 * d25 - d22 * d24;
               d18 = d11 * d27 + d14 * d28;
               d19 = d12 * d27 + d15 * d28 + d29;
               d20 = d13 * d27 + d16 * d28;
            }

            for (int l1 = 0; l1 < 4; l1++) {
               int i2 = KeybindHudHelper.LAsInt(k1, l1);
               int j2 = i2 / 4;
               double d35 = adouble1[i2 * 3] + 0.20625 - 0.0125;
               double d36 = adouble1[i2 * 3 + 1];
               double d37 = adouble1[i2 * 3 + 2];
               double d38 = d11 * d35 + d14 * d36;
               double d39 = d12 * d35 + d15 * d36 + d37;
               double d40 = d13 * d35 + d16 * d36;
               afloat[i] = (float)(d1 + (adouble[0] * d38 + adouble[1] * d39 + adouble[2] * d40) * arg9);
               afloat[i + 1] = (float)(d2 + (adouble[3] * d38 + adouble[4] * d39 + adouble[5] * d40) * arg9);
               afloat[i + 2] = (float)(d3 + (adouble[6] * d38 + adouble[7] * d39 + adouble[8] * d40) * arg9);
               afloat[i + 3] = (float)KeybindHudHelper.IAsDouble(k1, l1);
               afloat[i + 4] = (float)KeybindHudHelper.wAsDouble(k1, l1);
               double d41 = d18;
               double d42 = d19;
               double d43 = d20;
               if (!flag) {
                  double d30 = k1 % 4 == 0 ? 1.0 : -1.0;
                  d41 = -d30 * adouble3[j2] * d11;
                  d42 = d30 * (1.0 - adouble3[j2] * d12);
                  d43 = -d30 * adouble3[j2] * d13;
               }

               double d44 = adouble[0] * d41 + adouble[1] * d42 + adouble[2] * d43;
               double d31 = adouble[3] * d41 + adouble[4] * d42 + adouble[5] * d43;
               double d32 = adouble[6] * d41 + adouble[7] * d42 + adouble[8] * d43;
               double d33 = Math.sqrt(d44 * d44 + d31 * d31 + d32 * d32);
               if (d33 < 1.0E-12) {
                  d44 = 0.0;
                  d31 = 1.0;
                  d32 = 0.0;
                  d33 = 1.0;
               }

               afloat[i + 5] = (float)(d44 / d33);
               afloat[i + 6] = (float)(d31 / d33);
               afloat[i + 7] = (float)(d32 / d33);
               double d34 = Math.clamp(d35 / d6, 0.0, 1.0);
               afloat[i + 8] = (float)((flag ? 0.9 : 0.8 + 0.2 * d34) * (1.0 - 0.03 * j));
               i += 9;
            }
         }
      }

      return afloat;
   }

   private static double yAsDouble(int arg0) {
      return (arg0 * 0.5 - 1.0) * 0.20625 + 0.20625 - 0.0125;
   }

   static double[] hAsDoubleArray2(double arg0, double arg2, double arg4) {
      double d0 = Math.cos(arg0);
      double d1 = Math.sin(arg0);
      double d2 = Math.cos(arg2);
      double d3 = Math.sin(arg2);
      double d4 = Math.cos(arg4);
      double d5 = Math.sin(arg4);
      return new double[]{
         d4 * d2, d4 * d3 * d1 - d5 * d0, d4 * d3 * d0 + d5 * d1, d5 * d2, d5 * d3 * d1 + d4 * d0, d5 * d3 * d0 - d4 * d1, -d3, d2 * d1, d2 * d0
      };
   }
}

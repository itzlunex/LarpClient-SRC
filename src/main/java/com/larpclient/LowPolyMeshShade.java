package com.larpclient;

public final class LowPolyMeshShade {
   public static final int P = 6;
   private static final double[] C = new double[]{0.0, 1.15, 0.0, 0.0, -0.8, 0.0, -0.5, 0.0, 0.0, 0.0, 0.0, -0.32, 0.6, 0.1, 0.0, 0.0, 0.0, 0.4};
   private static final int[][] i = new int[][]{{0, 3, 2}, {0, 4, 3}, {0, 5, 4}, {0, 2, 5}, {1, 2, 3}, {1, 3, 4}, {1, 4, 5}, {1, 5, 2}};

   public static int uAsInt() {
      return i.length;
   }

   public static int CAsInt(int arg0, int arg1) {
      return i[arg0][arg1 == 3 ? 2 : arg1];
   }

   public static double TAsDouble(double arg0, double arg2, double arg4) {
      double d0 = Math.cos(arg2);
      double d1 = Math.sin(arg2);
      double d2 = Math.cos(arg4);
      double d3 = Math.sin(arg4);
      double d4 = 0.0;

      for (int i = 0; i < C.length; i += 3) {
         d4 = Math.min(d4, (C[i] * d3 + C[i + 1] * d2) * d0 - C[i + 2] * d1);
      }

      return -d4 * arg0;
   }

   public static void XAsVoid(double[] arg0, double arg1, double arg3, double arg5, double arg7) {
      double d0 = Math.cos(arg3);
      double d1 = Math.sin(arg3);
      double d2 = Math.cos(arg5);
      double d3 = Math.sin(arg5);
      double d4 = Math.cos(arg7);
      double d5 = Math.sin(arg7);

      for (int i = 0; i < C.length; i += 3) {
         double d6 = C[i] * d4 - C[i + 1] * d5;
         double d7 = C[i] * d5 + C[i + 1] * d4;
         double d8 = d7 * d3 + C[i + 2] * d2;
         d7 = d7 * d2 - C[i + 2] * d3;
         arg0[i] = (d6 * d0 + d8 * d1) * arg1;
         arg0[i + 1] = d7 * arg1;
         arg0[i + 2] = (-d6 * d1 + d8 * d0) * arg1;
      }
   }

   public static int lAsInt(double[] arg0, int arg1, int arg2) {
      int i = LowPolyMeshShade.i[arg1][0] * 3;
      int j = LowPolyMeshShade.i[arg1][1] * 3;
      int k = LowPolyMeshShade.i[arg1][2] * 3;
      double d0 = arg0[j] - arg0[i];
      double d1 = arg0[j + 1] - arg0[i + 1];
      double d2 = arg0[j + 2] - arg0[i + 2];
      double d3 = arg0[k] - arg0[i];
      double d4 = arg0[k + 1] - arg0[i + 1];
      double d5 = arg0[k + 2] - arg0[i + 2];
      double d6 = d1 * d5 - d2 * d4;
      double d7 = d2 * d3 - d0 * d5;
      double d8 = d0 * d4 - d1 * d3;
      double d9 = 0.68 + 0.32 * Math.max(0.0, (d6 * 0.3 + d7 * 0.8 + d8 * 0.52) / Math.max(1.0E-12, Math.sqrt(d6 * d6 + d7 * d7 + d8 * d8)));
      int l = arg2 & 0xFF000000;

      for (int i1 = 0; i1 <= 16; i1 += 8) {
         l |= (int)((arg2 >>> i1 & 0xFF) * d9) << i1;
      }

      return l;
   }

   private LowPolyMeshShade() {
   }
}

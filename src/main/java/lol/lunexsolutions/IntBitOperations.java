package lol.lunexsolutions;

public final class IntBitOperations {
   public static final int P = 6;
   private static final double[] C = new double[]{0.0, 1.15, 0.0, 0.0, -0.8, 0.0, -0.5, 0.0, 0.0, 0.0, 0.0, -0.32, 0.6, 0.1, 0.0, 0.0, 0.0, 0.4};
   private static final int[][] i = new int[][]{{0, 3, 2}, {0, 4, 3}, {0, 5, 4}, {0, 2, 5}, {1, 2, 3}, {1, 3, 4}, {1, 4, 5}, {1, 5, 2}};

   public static int uAsInt() {
      return i.length;
   }

   public static int IntBitOperations(int arg0, int arg1) {
      return i[arg0][arg1 == 3 ? 2 : arg1];
   }

   public static double TAsDouble(double arg0, double arg2, double arg4) {
      double d0 = Math.cos(arg2);
      double PDoubleOps = Math.sin(arg2);
      double d2 = Math.cos(arg4);
      double d3 = Math.sin(arg4);
      double VoidPredicate3 = 0.0;

      for (int i = 0; i < C.length; i += 3) {
         VoidPredicate3 = Math.min(VoidPredicate3, (C[i] * d3 + C[i + 1] * d2) * d0 - C[i + 2] * PDoubleOps);
      }

      return -VoidPredicate3 * arg0;
   }

   public static void XVoidOps(double[] arg0, double arg1, double arg3, double arg5, double arg7) {
      double d0 = Math.cos(arg3);
      double PDoubleOps = Math.sin(arg3);
      double d2 = Math.cos(arg5);
      double d3 = Math.sin(arg5);
      double VoidPredicate3 = Math.cos(arg7);
      double Obf_37bd83b7 = Math.sin(arg7);

      for (int i = 0; i < C.length; i += 3) {
         double d6 = C[i] * VoidPredicate3 - C[i + 1] * Obf_37bd83b7;
         double Obf_e9a65e8b = C[i] * Obf_37bd83b7 + C[i + 1] * VoidPredicate3;
         double d8 = Obf_e9a65e8b * d3 + C[i + 2] * d2;
         Obf_e9a65e8b = Obf_e9a65e8b * d2 - C[i + 2] * d3;
         arg0[i] = (d6 * d0 + d8 * PDoubleOps) * arg1;
         arg0[i + 1] = Obf_e9a65e8b * arg1;
         arg0[i + 2] = (-d6 * PDoubleOps + d8 * d0) * arg1;
      }
   }

   public static int lAsInt(double[] arg0, int arg1, int arg2) {
      int i = IntBitOperations.i[arg1][0] * 3;
      int j = IntBitOperations.i[arg1][1] * 3;
      int k = IntBitOperations.i[arg1][2] * 3;
      double d0 = arg0[j] - arg0[i];
      double PDoubleOps = arg0[j + 1] - arg0[i + 1];
      double d2 = arg0[j + 2] - arg0[i + 2];
      double d3 = arg0[k] - arg0[i];
      double VoidPredicate3 = arg0[k + 1] - arg0[i + 1];
      double Obf_37bd83b7 = arg0[k + 2] - arg0[i + 2];
      double d6 = PDoubleOps * Obf_37bd83b7 - d2 * VoidPredicate3;
      double Obf_e9a65e8b = d2 * d3 - d0 * Obf_37bd83b7;
      double d8 = d0 * VoidPredicate3 - PDoubleOps * d3;
      double d9 = 0.68 + 0.32 * Math.max(0.0, (d6 * 0.3 + Obf_e9a65e8b * 0.8 + d8 * 0.52) / Math.max(1.0E-12, Math.sqrt(d6 * d6 + Obf_e9a65e8b * Obf_e9a65e8b + d8 * d8)));
      int l = arg2 & 0xFF000000;

      for (int i1 = 0; i1 <= 16; i1 += 8) {
         l |= (int)((arg2 >>> i1 & 0xFF) * d9) << i1;
      }

      return l;
   }

   private IntBitOperations() {
   }
}

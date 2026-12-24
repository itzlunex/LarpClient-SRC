package com.larpclient;

public final class NebulaStarParticle {
   public static final int e = 6;
   public static final int G = 96;
   public static final int m = 18;
   public static final int c = 4;
   private static final double[] q = new double[]{0.0, 0.67, 0.9, 0.975, 1.0};
   private static final double[] i = new double[]{0.0, 0.08, 0.5, 1.0, 0.35};
   public static final int h = -16185079;
   private final RenderMatrixHelper N = new RenderMatrixHelper();
   private double d;

   public void nAsVoid(long arg1, boolean arg3, double arg4) {
      double d0 = this.N.RAsDouble();
      this.N.yAsVoid(arg1, arg3 && arg4 > 0.0);
      this.d = this.d + (this.N.RAsDouble() - d0) * Math.clamp(arg4, 0.0, 1.0);
   }

   public double DAsDouble() {
      return this.d;
   }

   public static double VAsDouble(int arg0, int arg1) {
      return Math.max(0.0, Math.min(arg0 * 0.34, (arg0 - RootMenuLayout.calculate(arg0, arg1).menuWidth()) / 2.0 - 18.0));
   }

   public static double sAsDouble(double arg0, double arg2, int arg4, boolean arg5) {
      double d0 = arg5 ? 1.8 : 0.0;
      double d1 = 0.7 + 0.15 * Math.sin(arg0 * 4.5 + arg2 * 0.075 + d0) + 0.08 * Math.sin(arg0 * 8.2 - arg2 * 0.045 + d0 * 0.6 + arg4 * 0.19);
      return d1 * (1.0 - arg4 * 0.133);
   }

   public static int hAsInt(double arg0, int arg2, boolean arg3) {
      return eAsInt(arg0, arg2, arg3, 1.0);
   }

   public static double xAsDouble(int arg0) {
      return q[arg0];
   }

   public static int eAsInt(double arg0, int arg2, boolean arg3, double arg4) {
      double d0 = 0.5 + 0.5 * Math.cos(arg0 * 3.8 + (arg3 ? 1.5 : -0.6));
      double d1 = 0.0;

      for (int idx = 1; idx < q.length; idx++) {
         if (arg4 <= q[idx]) {
            double d2 = Math.clamp((arg4 - q[idx - 1]) / (q[idx] - q[idx - 1]), 0.0, 1.0);
            d1 = i[idx - 1] + (i[idx] - i[idx - 1]) * d2;
            break;
         }
      }

      double d4 = 8.0 + arg2 * 0.65 + d0 * 2.0;
      double d3 = 17.0 + arg2 * 2.4 + d0 * (9.0 + arg2 * 0.6);
      int j = (int)Math.round(d4 + (d3 - d4) * d1);
      return 0xFF000000 | j << 16 | j << 8 | j;
   }

   public NebulaStarParticle.Type_h zAsB_Type_h(int arg1, int arg2, int arg3) {
      return LAsB_Type_h(arg1, arg2, arg3, this.d);
   }

   public static NebulaStarParticle.Type_h LAsB_Type_h(int arg0, int arg1, int arg2, double arg3) {
      int i = arg0 % 2 != 0 ? 1 : 0;
      double d0 = 0.25 + wAsDouble(arg0, 3) * 0.75;
      double d1 = 8.0 + d0 * 15.0;
      double d2 = VAsDouble(arg1, arg2);
      double d3 = d1 * 0.72;
      if (d2 < d3 * 2.0 + 6.0) {
         return new NebulaStarParticle.Type_h(0.0, 0.0, d1, 0.0, 0.0);
      } else {
         double d4 = RenderMatrixHelper.FAsDouble((arg0 / 2 + wAsDouble(arg0, 7) * 0.45) / 9.0 + arg3 * (0.008 + d0 * 0.009));
         double d5 = -d3 + d4 * (arg2 + d3 * 2.0);
         double d6 = 0.12 + wAsDouble(arg0, 11) * 0.68;
         double d7 = Math.sin(arg3 * 0.13 + arg0 * 1.7) * d2 * 0.035;
         double d8 = Math.clamp(d2 * d6 + d7, d3 + 2.0, d2 - d3 - 2.0);
         if (i != 0) {
            d8 = arg1 - d8;
         }

         double d9 = Math.clamp(d4 * 12.0, 0.0, 1.0) * Math.clamp((1.0 - d4) * 12.0, 0.0, 1.0);
         double d10 = (arg0 % 3 == 0 ? -1 : 1) * (0.1 + wAsDouble(arg0, 17) * 0.12);
         return new NebulaStarParticle.Type_h(d8, d5, d1, wAsDouble(arg0, 19) * 3.141592653589793 * 2.0 + arg3 * d10, (0.09 + d0 * 0.17) * d9);
      }
   }

   private static double wAsDouble(int arg0, int arg1) {
      long i = (arg0 + 1L) * 1103515245L + arg1 * 12345L;
      i = (i ^ i >>> 16) * 73244475L;
      return (i & 16777215L) / 1.6777216E7;
   }

   public record Type_h(double x, double y, double size, double rotation, double alpha) {
   }
}

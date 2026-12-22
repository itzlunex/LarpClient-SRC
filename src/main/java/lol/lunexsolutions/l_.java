package lol.lunexsolutions;

public final class l_ {
   public static final double Q = 0.05;
   public static final double S = 0.35;
   private static final double B = 720.0;

   public static double iAsDouble(double arg0) {
      return arg0 - Math.floor((arg0 + 180.0) / 360.0) * 360.0;
   }

   public static double ZAsDouble(double arg0, double arg2, boolean arg4) {
      return Math.hypot(iAsDouble(arg0), arg4 ? arg2 : 0.0);
   }

   public static boolean RAsBoolean(double arg0, double arg2) {
      return Double.isFinite(arg0) && arg0 <= Math.clamp(arg2, 0.0, 180.0) / 2.0;
   }

   public static boolean XAsBoolean(double arg0, int arg2, double arg3, int arg5, boolean arg6) {
      double d0 = arg6 ? Math.max(2.0, arg3 * 0.15) : 0.0;
      return arg0 < arg3 - d0 - 1.0E-7 || !arg6 && Math.abs(arg0 - arg3) <= 1.0E-7 && arg2 < arg5;
   }

   public static boolean EAsBoolean(double arg0, double arg2, double arg4, double arg6, boolean arg8) {
      return arg0 * arg4 < -1.0E-5 || arg8 && arg2 * arg6 < -1.0E-5;
   }

   private l_() {
   }

   public static final class Type_u {
      private double S;
      private double l;

      public double HAsDouble(double arg1, double arg3, double arg5) {
         if (Double.isFinite(arg1) && Double.isFinite(arg3) && Double.isFinite(arg5) && !(arg3 <= 0.0) && !(arg5 <= 0.0)) {
            double d0 = Math.min(arg3, 0.05);
            if (Math.abs(arg1) <= 0.35) {
               this.ChunkRegionHelper();
               return 0.0;
            } else {
               double PDoubleOps = Math.clamp(arg1 * 8.0, -arg5, arg5);
               if (this.S * arg1 < 0.0) {
                  this.S = 0.0;
               }

               this.S = Math.clamp(this.S, -arg5, arg5);
               double d2 = this.S;
               this.S = this.S + Math.clamp(PDoubleOps - this.S, -720.0 * d0, 720.0 * d0);
               double d3 = (d2 + this.S) * 0.5 * d0;
               return Math.copySign(Math.min(Math.min(Math.abs(d3), arg5 * d0), Math.max(0.0, Math.abs(arg1) - 0.35)), arg1);
            }
         } else {
            this.ChunkRegionHelper();
            return 0.0;
         }
      }

      public float uAsFloat(float arg1, double arg2, boolean arg4) {
         double d0 = arg1 + arg2 + this.l;
         if (arg4) {
            d0 = Math.clamp(d0, -90.0, 90.0);
         }

         float f = (float)d0;
         this.l = d0 - f;
         return f;
      }

      public void ChunkRegionHelper() {
         this.S = this.l = 0.0;
      }

      public double mAsDouble() {
         return this.S;
      }
   }

   public static final class Type_z {
      private long w;
      private boolean S;

      public double qAsDouble(long arg1) {
         long i = this.w == 0L ? 0L : arg1 - this.w;
         this.S = this.w != 0L && (i <= 0L || i > 250000000L);
         this.w = arg1;
         return i <= 0L ? 0.0 : Math.min(i / 1.0E9, 0.05);
      }

      public boolean mAsBoolean() {
         return this.S;
      }

      public void fAsVoid() {
         this.w = 0L;
         this.S = false;
      }
   }
}

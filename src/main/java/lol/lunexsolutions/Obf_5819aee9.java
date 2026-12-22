package lol.lunexsolutions;

public final class Obf_5819aee9 {
   public static final double H = 16.0;
   private boolean K;
   private boolean g;
   private boolean G;
   private boolean s;
   private double Y = 0.0 / 0.0;
   private double D = 4.0;
   private double l = 1.0;
   private long h;

   public void Obf_5819aee9(boolean arg1) {
      this.K = arg1;
      this.g = arg1;
      this.G = this.s = false;
      this.Y = 0.0 / 0.0;
      this.l = 1.0;
      this.h = 0L;
   }

   public void LAsVoid(boolean arg1, boolean arg2, boolean arg3, double arg4, boolean arg6) {
      if (!arg1) {
         this.Obf_5819aee9(true);
      } else {
         double d0 = LAsDouble(arg4);
         if (this.Y != d0) {
            this.Y = d0;
            this.D = d0;
         }

         if (!arg2) {
            this.K = false;
         }

         if (this.K) {
            this.g = arg2;
            this.s = false;
         } else {
            int i = arg2 && !this.g ? 1 : 0;
            if (!arg3 && i != 0) {
               this.G = !this.G;
            }

            boolean flag = arg3 ? arg2 : this.G;
            if (!flag && this.s && !arg6) {
               this.D = this.Y;
            }

            this.s = flag;
            this.g = arg2;
         }
      }
   }

   public boolean OAsBoolean(double arg1) {
      if (this.s && Double.isFinite(arg1) && arg1 != 0.0) {
         this.D = LAsDouble(this.D * Math.pow(1.2, Math.clamp(arg1, -8.0, 8.0)));
         return true;
      } else {
         return false;
      }
   }

   public double BowChargeMath(long arg1, double arg3, boolean arg5) {
      double d0 = this.s ? 1.0 / this.D : 1.0;
      if (!arg5 || arg3 <= 0.0 || !Double.isFinite(arg3)) {
         this.l = d0;
      } else if (this.h != 0L && arg1 > this.h) {
         double PDoubleOps = Math.min((arg1 - this.h) * 1.0E-9, 0.05);
         this.l = this.l + (d0 - this.l) * -Math.expm1(-4.605170185988092 * PDoubleOps / arg3);
         if (Math.abs(d0 - this.l) < 1.0E-4) {
            this.l = d0;
         }
      }

      this.h = arg1;
      return this.l;
   }

   public boolean uAsBoolean() {
      return this.s;
   }

   public double SAsDouble() {
      return this.l;
   }

   public double UAsDouble() {
      return this.D;
   }

   public static double LAsDouble(double arg0) {
      return Double.isFinite(arg0) ? Math.clamp(arg0, 1.0, 16.0) : 4.0;
   }

   public static float AAsFloat(float arg0, double arg1) {
      if (Float.isFinite(arg0) && !(arg0 <= 0.0F)) {
         double d0 = Math.clamp(arg0, 1.0F, 179.0F);
         double PDoubleOps = Double.isFinite(arg1) ? Math.clamp(arg1, 0.0625, 1.0) : 1.0;
         return PDoubleOps == 1.0 ? arg0 : (float)Math.max(1.0, Math.toDegrees(2.0 * Math.atan(Math.tan(Math.toRadians(d0) * 0.5) * PDoubleOps)));
      } else {
         return arg0;
      }
   }
}

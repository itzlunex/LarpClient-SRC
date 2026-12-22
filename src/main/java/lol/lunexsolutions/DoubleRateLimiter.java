package lol.lunexsolutions;

public final class DoubleRateLimiter {
   private double u = 0.0 / 0.0;
   private double s;
   private double D;

   public double uAsDouble(double arg1, double arg3) {
      if (Double.isFinite(this.u)) {
         this.D = this.D + Math.max(0.0, arg1 - this.u) * this.s * 3.141592653589793 * 2.0;
      }

      this.u = arg1;
      this.s = arg3;
      return this.D;
   }

   public void nAsVoid() {
      this.u = 0.0 / 0.0;
      this.D = 0.0;
      this.s = 0.0;
   }
}

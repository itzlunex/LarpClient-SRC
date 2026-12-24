package com.larpclient;

public final class RenderPipelineHelper {
   private double S;
   private double Q;
   private long d;

   public void SAsVoid(double arg1, double arg3, long arg5, boolean arg7) {
      if (!arg7) {
         this.S = this.Q = 0.0;
         this.d = arg5;
      } else {
         double d0 = this.d != 0L && arg5 > this.d && arg5 - this.d <= 500000000L ? (arg5 - this.d) / 1.0E9 : 0.0;
         this.d = arg5;
         double d1 = 1.0 - Math.exp(-Math.min(0.1, d0) / 0.16);
         this.S = this.S + (TAsDouble(arg1) - this.S) * d1;
         this.Q = this.Q + (TAsDouble(arg3) - this.Q) * d1;
      }
   }

   private static double TAsDouble(double arg0) {
      return Double.isFinite(arg0) ? Math.clamp(arg0, -1.0, 1.0) : 0.0;
   }

   public double VAsDouble() {
      return this.S;
   }

   public double mAsDouble() {
      return this.Q;
   }
}

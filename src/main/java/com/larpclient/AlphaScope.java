package com.larpclient;

public final class AlphaScope implements AutoCloseable {
   private static final ThreadLocal<Double> t = ThreadLocal.withInitial(() -> 1.0);
   private final double U = t.get();
   private boolean s;

   private AlphaScope(double arg1) {
      t.set(this.U * Math.clamp(arg1, 0.0, 1.0));
   }

   public static AlphaScope nAsQg(double arg0) {
      return new AlphaScope(arg0);
   }

   public static int iAsInt(int arg0) {
      return ColorMath.pAsInt(arg0, t.get());
   }

   @Override
   public void close() {
      if (!this.s) {
         t.set(this.U);
         this.s = true;
      }
   }
}

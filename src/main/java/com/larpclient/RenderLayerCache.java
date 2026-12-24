package com.larpclient;

public final class RenderLayerCache {
   private long O;

   public boolean dAsBoolean(long arg1) {
      return arg1 >= this.O;
   }

   public void YAsVoid() {
      this.O = 0L;
   }

   public void CAsVoid(long arg1, double arg3, double arg5, double arg7) {
      this.O = arg1 + xAsLong(arg3, arg5, arg7);
   }

   public static long xAsLong(double arg0, double arg2, double arg4) {
      double d0 = Math.clamp(arg2, 1.0, 20.0);
      double d1 = Math.clamp(arg0, 1.0, d0);
      double d2 = d1 + (d0 - d1) * Math.clamp(arg4, 0.0, 1.0);
      return (long)Math.ceil(1.0E9 / d2);
   }
}

package com.larpclient;

public final class ClickGuiHelper {
   public static final int e = 4;

   private static double CAsDouble(double arg0, double arg2) {
      return arg0 != 0.0 && arg2 != 0.0 && Math.signum(arg0) == Math.signum(arg2) ? 2.0 * arg0 * arg2 / (arg0 + arg2) : 0.0;
   }

   public static double SAsDouble(double arg0, double arg2, double arg4, double arg6, double arg8) {
      arg8 = Math.clamp(arg8, 0.0, 1.0);
      double d0 = arg4 - arg2;
      double d1 = CAsDouble(arg2 - arg0, d0);
      double d2 = CAsDouble(d0, arg6 - arg4);
      double d3 = arg8 * arg8;
      double d4 = d3 * arg8;
      double d5 = (2.0 * d4 - 3.0 * d3 + 1.0) * arg2 + (d4 - 2.0 * d3 + arg8) * d1 + (-2.0 * d4 + 3.0 * d3) * arg4 + (d4 - d3) * d2;
      return Math.clamp(d5, Math.min(arg2, arg4), Math.max(arg2, arg4));
   }

   private ClickGuiHelper() {
   }
}

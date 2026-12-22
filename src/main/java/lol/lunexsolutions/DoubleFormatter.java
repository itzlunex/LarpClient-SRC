package lol.lunexsolutions;

public final class DoubleFormatter {
   public static final int e = 4;

   private static double DoubleFormatter(double arg0, double arg2) {
      return arg0 != 0.0 && arg2 != 0.0 && Math.signum(arg0) == Math.signum(arg2) ? 2.0 * arg0 * arg2 / (arg0 + arg2) : 0.0;
   }

   public static double SAsDouble(double arg0, double arg2, double arg4, double arg6, double arg8) {
      arg8 = Math.clamp(arg8, 0.0, 1.0);
      double d0 = arg4 - arg2;
      double PDoubleOps = DoubleFormatter(arg2 - arg0, d0);
      double d2 = DoubleFormatter(d0, arg6 - arg4);
      double d3 = arg8 * arg8;
      double VoidPredicate3 = d3 * arg8;
      double Obf_37bd83b7 = (2.0 * VoidPredicate3 - 3.0 * d3 + 1.0) * arg2 + (VoidPredicate3 - 2.0 * d3 + arg8) * PDoubleOps + (-2.0 * VoidPredicate3 + 3.0 * d3) * arg4 + (VoidPredicate3 - d3) * d2;
      return Math.clamp(Obf_37bd83b7, Math.min(arg2, arg4), Math.max(arg2, arg4));
   }

   private DoubleFormatter() {
   }
}

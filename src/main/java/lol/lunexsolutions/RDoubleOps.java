package lol.lunexsolutions;

public final class RDoubleOps {
   public static double RDoubleOps(double arg0) {
      arg0 = Math.clamp(arg0, 0.0, 1.0);
      return arg0 * arg0 * (3.0 - 2.0 * arg0);
   }

   private RDoubleOps() {
   }

   public static enum Type_r {
      LINEAR,
      SMOOTH,
      FADE_IN_OUT,
      HOLD_FADE,
      QUICK_FADE;

      public double fAsDouble(double arg1) {
         arg1 = Math.clamp(arg1, 0.0, 1.0);

         return switch (this) {
            case LINEAR -> 1.0 - arg1;
            case SMOOTH -> RDoubleOps.RDoubleOps(Math.min(arg1 / 0.08, 1.0)) * RDoubleOps.RDoubleOps(1.0 - arg1);
            case FADE_IN_OUT -> RDoubleOps.RDoubleOps(Math.min(arg1 / 0.15, 1.0)) * RDoubleOps.RDoubleOps(Math.min((1.0 - arg1) / 0.55, 1.0));
            case HOLD_FADE -> RDoubleOps.RDoubleOps(Math.min(arg1 / 0.06, 1.0)) * RDoubleOps.RDoubleOps(Math.min((1.0 - arg1) / 0.3, 1.0));
            case QUICK_FADE -> RDoubleOps.RDoubleOps(Math.min(arg1 / 0.04, 1.0)) * Math.pow(1.0 - arg1, 3.0);
         };
      }
   }

   public static enum Type_z {
      CONSTANT,
      SHRINK,
      GROW,
      POP,
      PULSE;

      public double vAsDouble(double arg1) {
         arg1 = Math.clamp(arg1, 0.0, 1.0);

         return switch (this) {
            case CONSTANT -> 1.0;
            case SHRINK -> 1.0 - arg1;
            case GROW -> 0.15 + 0.85 * RDoubleOps.RDoubleOps(arg1);
            case POP -> (arg1 < 0.16 ? 1.18 * RDoubleOps.RDoubleOps(arg1 / 0.16) : 1.0 + 0.18 * Math.exp(-(arg1 - 0.16) * 15.0)) * Math.min(1.0, (1.0 - arg1) / 0.25);
            case PULSE -> (0.8 + 0.2 * Math.sin(arg1 * 3.141592653589793 * 6.0)) * Math.min(1.0, arg1 / 0.08);
         };
      }
   }
}

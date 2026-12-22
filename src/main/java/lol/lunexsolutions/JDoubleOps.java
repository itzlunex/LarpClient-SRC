package lol.lunexsolutions;

public final class JDoubleOps {
   private static long F;
   private static double u;
   private static double Y;
   private static float a;

   public static void JDoubleOps() {
      F++;
   }

   public static void qAsVoid(float arg0) {
      a = Math.clamp(arg0, 0.0F, 1.0F);
      double d0 = ((float)F + a) * 0.05;
      Y = Math.clamp(d0 - u, 0.0, 0.1);
      u = d0;
   }

   public static double RDoubleOps() {
      return u;
   }

   public static double YAsDouble() {
      return Y;
   }

   public static float LAsFloat() {
      return a;
   }

   public static double dAsDouble() {
      return F * 0.05;
   }

   private JDoubleOps() {
   }
}

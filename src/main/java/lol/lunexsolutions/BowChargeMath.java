package lol.lunexsolutions;

import java.util.List;
import java.util.Optional;
import net.minecraft.class_1753;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class BowChargeMath {
   public static final double C = 4.0;
   public static final double m = 1.0;
   public static final double Q = 0.1;

   public static double BowChargeMath(int arg0) {
      return class_1753.method_7722(Math.max(0, arg0)) * 3.0F;
   }

   public static double HAsDouble(double arg0, double arg2) {
      return Double.isFinite(arg0) && Double.isFinite(arg2) ? 4.0 + 1.0 * Math.clamp(arg2, 0.0, 1.0) * 1.5 * Math.min(Math.max(0.0, arg0), 5.0) : 4.0;
   }

   public static double[] tAsDoubleArray2(double arg0) {
      return new double[]{HAsDouble(arg0, 0.0), HAsDouble(arg0, 0.5), HAsDouble(arg0, 1.0)};
   }

   public static double jAsDouble(float[] arg0) {
      return (arg0[0] + 4.0F * arg0[1] + arg0[2]) / 6.0F;
   }

   public static boolean IAsBoolean(class_243 arg0, class_243 arg1, class_238 arg2, List<class_238> arg3) {
      if (arg2.method_1006(arg0)) {
         return false;
      } else {
         Optional optional = arg2.method_992(arg0, arg1);
         if (optional.isEmpty()) {
            return false;
         } else {
            double d0 = arg0.method_1025((class_243)optional.get());

            for (class_238 class_238 : arg3) {
               if (class_238.method_1006(arg0)) {
                  return false;
               }

               Optional optional1 = class_238.method_992(arg0, arg1);
               if (optional1.isPresent() && arg0.method_1025((class_243)optional1.get()) <= d0) {
                  return false;
               }
            }

            return true;
         }
      }
   }

   private BowChargeMath() {
   }
}

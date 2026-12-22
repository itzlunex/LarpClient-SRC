package lol.lunexsolutions;

import java.util.Optional;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class BoxOptionalMath {
   public static Optional<class_243> iAsOptional(class_243 arg0, class_243 arg1, class_238 arg2, double arg3) {
      if (Double.isFinite(arg3) && !(arg3 < 0.0)) {
         return arg2.method_1006(arg0) ? Optional.of(arg0) : arg2.method_992(arg0, arg0.method_1019(arg1.method_1029().method_1021(arg3)));
      } else {
         return Optional.empty();
      }
   }

   public static double lAsDouble(class_243 arg0, class_238 arg1) {
      return arg0.method_1022(
         new class_243(
            Math.clamp(arg0.field_1352, arg1.field_1323, arg1.field_1320),
            Math.clamp(arg0.field_1351, arg1.field_1322, arg1.field_1325),
            Math.clamp(arg0.field_1350, arg1.field_1321, arg1.field_1324)
         )
      );
   }

   public static boolean EAsBoolean(class_243 arg0, class_243 arg1, class_238 arg2) {
      double d0 = arg0.method_1025(arg1);
      if (arg2.method_1006(arg0)) {
         return d0 > 1.0E-7;
      } else {
         Optional optional = arg2.method_992(arg0, arg1);
         return optional.isPresent() && arg0.method_1025((class_243)optional.get()) + 1.0E-7 < d0;
      }
   }

   private BoxOptionalMath() {
   }
}

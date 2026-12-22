package lol.lunexsolutions;

import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class PetSpriteBatch {
   public static double NAsDouble(double arg0) {
      double d0 = Math.clamp(arg0 - 0.5, 0.0, 1.0);
      return d0 * d0 * (3.0 - 2.0 * d0);
   }

   public static float[] qAsFloatArray(class_238 arg0, class_243 arg1, class_243 arg2, float arg3, float arg4) {
      if (arg0.method_1006(arg1)) {
         return new float[]{arg3, arg4};
      } else {
         float[] afloat = PlayerStateCheck.QAsFloatArray(arg1, arg2);
         if (Math.hypot(arg2.field_1352 - arg1.field_1352, arg2.field_1350 - arg1.field_1350) < 1.0E-6) {
            afloat[0] = arg3;
         }

         return afloat;
      }
   }

   public static float[] yAsFloatArray(class_238 arg0, class_243 arg1, class_243 arg2, class_238 arg3, class_243 arg4, float arg5, float arg6, double arg7) {
      float[] afloat = qAsFloatArray(arg0, arg1, arg2, arg5, arg6);
      if (arg0.method_1006(arg1)) {
         return afloat;
      } else {
         float f = arg5;
         float f1 = arg6;
         if (arg3 != null
            && arg4 != null
            && !arg3.method_1006(arg4)
            && arg1.method_1025(arg4) <= 1.0
            && arg0.method_1005().method_1025(arg3.method_1005()) <= 1.0) {
            class_243 class_243 = gAsVec3d(arg3, sAsVec3d(arg0, arg2));
            float[] afloat1 = PlayerStateCheck.QAsFloatArray(arg4, class_243);
            float f2 = class_3532.method_15393(afloat[0] - afloat1[0]);
            float f3 = afloat[1] - afloat1[1];
            if (Math.abs(f2) <= 60.0F && Math.abs(f3) <= 60.0F) {
               f = arg5 + f2;
               f1 = arg6 + f3;
            }
         }

         return PlayerStateCheck.kAsFloatArray(f, f1, afloat[0], afloat[1], arg7);
      }
   }

   public static class_243 vAsVec3d(class_238 arg0, class_243 arg1) {
      double d0 = Math.min(0.001, Math.min(arg0.method_17939(), Math.min(arg0.method_17940(), arg0.method_17941())) / 4.0);
      return new class_243(
         Math.clamp(arg1.field_1352, arg0.field_1323 + d0, arg0.field_1320 - d0),
         Math.clamp(arg1.field_1351, arg0.field_1322 + d0, arg0.field_1325 - d0),
         Math.clamp(arg1.field_1350, arg0.field_1321 + d0, arg0.field_1324 - d0)
      );
   }

   public static class_243 sAsVec3d(class_238 arg0, class_243 arg1) {
      return new class_243(
         (arg1.field_1352 - arg0.field_1323) / Math.max(0.001, arg0.method_17939()),
         (arg1.field_1351 - arg0.field_1322) / Math.max(0.001, arg0.method_17940()),
         (arg1.field_1350 - arg0.field_1321) / Math.max(0.001, arg0.method_17941())
      );
   }

   public static class_243 gAsVec3d(class_238 arg0, class_243 arg1) {
      return vAsVec3d(
         arg0,
         new class_243(
            arg0.field_1323 + arg1.field_1352 * arg0.method_17939(),
            arg0.field_1322 + arg1.field_1351 * arg0.method_17940(),
            arg0.field_1321 + arg1.field_1350 * arg0.method_17941()
         )
      );
   }

   public static Optional<class_243> bAsOptional(class_238 arg0, class_243 arg1, class_243 arg2, class_243 arg3, Predicate<class_243> arg4) {
      class_243 class_243 = vAsVec3d(arg0, arg2);
      if (arg4.test(class_243)) {
         return Optional.of(class_243);
      } else {
         if (arg3 != null) {
            class_243 = gAsVec3d(arg0, arg3);
            if (arg4.test(class_243)) {
               return Optional.of(class_243);
            }
         }

         class_243 = vAsVec3d(arg0, arg1);
         if (arg4.test(class_243)) {
            return Optional.of(class_243);
         } else {
            for (double d0 : new double[]{0.5, 0.9, 0.1}) {
               for (double[] adouble : new double[][]{{0.5, 0.5}, {0.1, 0.1}, {0.1, 0.9}, {0.9, 0.1}, {0.9, 0.9}}) {
                  class_243 = gAsVec3d(arg0, new class_243(adouble[0], d0, adouble[1]));
                  if (arg4.test(class_243)) {
                     return Optional.of(class_243);
                  }
               }
            }

            return Optional.empty();
         }
      }
   }

   public static class_243 MovementInputVec(class_238 arg0, class_243 arg1, class_243 arg2, double arg3, Predicate<class_243> arg5) {
      class_243 class_243 = new class_243(arg2.field_1352, 0.0, arg2.field_1350).method_1021(arg3);
      if (class_243.method_1027() > 0.25) {
         class_243 = class_243.method_1029().method_1021(0.5);
      }

      class_243 class_243x = vAsVec3d(arg0, arg1.method_1019(class_243));
      return arg5.test(class_243x) ? class_243x : arg1;
   }

   private PetSpriteBatch() {
   }
}

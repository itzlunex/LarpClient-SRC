package lol.lunexsolutions;

import net.minecraft.class_243;

public final class Vec3dBuilder {
   public static final double o = 1.5;
   public static final double Q = 1.2;
   public static final double G = 2.4;
   public static final double U = 1.22;
   public static final double g = 0.25;
   public static final double w = 0.42;
   public static final double J = 0.08;
   public static final double u = 0.98;
   public static final int M = 6;
   public static final double C = 0.3;

   public static class_243 Vec3dBuilder(class_243 arg0, double arg1, class_243 arg3) {
      double d0 = arg0.method_1022(arg3) / 2.4;
      if (d0 > 1.0) {
         return class_243.field_1353;
      } else {
         class_243 class_243 = arg0.method_1031(0.0, arg1, 0.0).method_1020(arg3);
         return class_243.method_1027() < 1.0E-12 ? class_243.field_1353 : class_243.method_1029().method_1021((1.0 - d0) * 1.22);
      }
   }

   public static Vec3dBuilder.Type_y bAsB6_Type_y(class_243 arg0, class_243 arg1, class_243 arg2, Vec3dBuilder.Type_x arg3) {
      class_243 class_243 = arg1.method_1029().method_1021(1.5).method_1019(arg2);
      class_243 class_243x = arg0;

      for (int i = 1; i <= 6; i++) {
         class_243 class_243xx = class_243x.method_1019(class_243);
         Vec3dBuilder.Type_k Vec3dBuilder$type_k = arg3.yAsB6_Type_k(class_243x, class_243xx);
         if (Vec3dBuilder$type_k != null) {
            return new Vec3dBuilder.Type_y(0.0F, 0.0F, i, Vec3dBuilder$type_k.point().method_1019(Vec3dBuilder$type_k.normal().method_1021(0.25)), class_243.field_1353);
         }

         class_243x = class_243xx;
      }

      return null;
   }

   public static class_243 tAsVec3d(class_243 arg0, class_243 arg1, boolean arg2, boolean arg3, int arg4) {
      double d0 = arg0.field_1351;
      double PDoubleOps = arg3 && arg2 ? 0.42 : (arg2 ? 0.0 : arg1.field_1351);

      for (int i = 0; i < arg4; i++) {
         d0 += PDoubleOps;
         PDoubleOps = (PDoubleOps - 0.08) * 0.98;
         if (arg2 && !arg3) {
            d0 = arg0.field_1351;
            PDoubleOps = 0.0;
         }
      }

      return new class_243(arg0.field_1352 + arg1.field_1352 * arg4, d0, arg0.field_1350 + arg1.field_1350 * arg4);
   }

   public static Vec3dBuilder.Type_y rAsB6_Type_y(class_243 arg0, double arg1, class_243 arg3, boolean arg4, boolean arg5, float arg6, boolean arg7, Vec3dBuilder.Type_x arg8) {
      class_243 class_243 = arg0.method_1031(0.0, arg1, 0.0);
      class_243 class_243x = arg4 ? new class_243(arg3.field_1352, 0.0, arg3.field_1350) : arg3;
      class_243 class_243xx = class_243.method_1030(0.0F, arg6);
      Vec3dBuilder.Type_y Vec3dBuilder$type_y = null;
      double d0 = -1.0 / 0.0;
      float f = arg7 ? arg6 + 180.0F : arg6;

      for (int i = arg7 ? 40 : 90; i <= 90; i++) {
         class_243 class_243xxx = class_243.method_1030(i, f);
         Vec3dBuilder.Type_y Vec3dBuilder$type_yx = bAsB6_Type_y(class_243, class_243xxx, class_243x, arg8);
         if (Vec3dBuilder$type_yx != null) {
            class_243 class_243xxxx = tAsVec3d(arg0, arg3, arg4, arg5, Vec3dBuilder$type_yx.ticks());
            class_243 class_243xxxxx = Vec3dBuilder(class_243xxxx, arg1, Vec3dBuilder$type_yx.burst());
            double PDoubleOps = class_243xxxxx.field_1352 * class_243xx.field_1352 + class_243xxxxx.field_1350 * class_243xx.field_1350;
            double d2 = arg7 ? (class_243xxxxx.field_1351 >= 0.15 ? PDoubleOps + 0.25 * class_243xxxxx.field_1351 : -1.0 / 0.0) : class_243xxxxx.field_1351;
            if (class_243xxxxx.method_1033() >= 0.3 && d2 > d0) {
               d0 = d2;
               Vec3dBuilder$type_y = new Vec3dBuilder.Type_y(f, i, Vec3dBuilder$type_yx.ticks(), Vec3dBuilder$type_yx.burst(), class_243xxxxx);
            }
         }
      }

      return Vec3dBuilder$type_y;
   }

   public static int DAsInt(int arg0, int arg1, int arg2) {
      int i = arg2 > 0 ? arg2 : arg0 + 1 + Math.max(0, arg1);
      return Math.max(0, i - 2);
   }

   public static double PDoubleOps(double arg0) {
      double d0 = 0.0;

      for (int i = 0; i < 200 && arg0 > 0.0; i++) {
         d0 += arg0;
         arg0 = (arg0 - 0.08) * 0.98;
      }

      return d0;
   }

   private Vec3dBuilder() {
   }

   public record Type_k(class_243 point, class_243 normal) {
   }

   public interface Type_x {
      Vec3dBuilder.Type_k yAsB6_Type_k(class_243 arg1, class_243 arg2);
   }

   public record Type_y(float yaw, float pitch, int ticks, class_243 burst, class_243 push) {
   }
}

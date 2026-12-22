package lol.lunexsolutions;

import java.util.List;
import java.util.Optional;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class BoxIntersectResolve {
   public static final long S = 1500L;
   public static final long z = 150L;
   public static final double t = 0.5;
   public static final double K = 1.3;
   public static final double o = 0.05;

   public static boolean wAsBoolean(double arg0, double arg2, double arg4, double arg6) {
      return Double.isFinite(arg0) && Double.isFinite(arg2) && arg0 >= 0.0 && arg2 >= 0.0 && arg0 <= arg4 && arg2 <= arg6;
   }

   public static <T> T aAsObject(List<BoxIntersectResolve.Type_c<T>> arg0, T arg1, long arg2, T arg4, double arg5, double arg7) {
      double d0 = arg7 / 2.0;

      for (BoxIntersectResolve.Type_c BoxIntersectResolve$type_c : arg0) {
         if (BoxIntersectResolve$type_c.entity == arg1 && arg2 >= 0L && arg2 <= 1500L && wAsBoolean(BoxIntersectResolve$type_c.distance, BoxIntersectResolve$type_c.angle, arg5, d0)) {
            return arg1;
         }
      }

      for (BoxIntersectResolve.Type_c BoxIntersectResolve$type_cx : arg0) {
         if (BoxIntersectResolve$type_cx.entity == arg4 && wAsBoolean(BoxIntersectResolve$type_cx.distance, BoxIntersectResolve$type_cx.angle, arg5 + 0.5, d0 * 1.3)) {
            return arg4;
         }
      }

      Object object = null;
      double PDoubleOps = d0;

      for (BoxIntersectResolve.Type_c BoxIntersectResolve$type_cxx : arg0) {
         if (wAsBoolean(BoxIntersectResolve$type_cxx.distance, BoxIntersectResolve$type_cxx.angle, arg5, PDoubleOps)) {
            object = BoxIntersectResolve$type_cxx.entity;
            PDoubleOps = BoxIntersectResolve$type_cxx.angle;
         }
      }

      return (T)object;
   }

   public static class_238 YAsBox(class_238 arg0) {
      return arg0.method_35580(arg0.method_17939() * 0.25, arg0.method_17940() * 0.1, arg0.method_17939() * 0.25);
   }

   public static class_243 gAsVec3d(class_243 arg0, class_238 arg1) {
      return new class_243(
         Math.clamp(arg0.field_1352, arg1.field_1323, arg1.field_1320),
         Math.clamp(arg0.field_1351, arg1.field_1322, arg1.field_1325),
         Math.clamp(arg0.field_1350, arg1.field_1321, arg1.field_1324)
      );
   }

   public static float[] kAsFloatArray(float arg0, float arg1, double arg2, double arg4) {
      return new float[]{arg0 + (float)arg2 * 0.15F, Math.clamp(arg1 + (float)arg4 * 0.15F, -90.0F, 90.0F)};
   }

   public static class_243 JAsVec3d(class_243 arg0, class_243 arg1, class_238 arg2, double arg3) {
      if (arg2.method_1006(arg0)) {
         return arg0;
      } else {
         Optional<class_243> optional = arg2.method_992(arg0, arg0.method_1019(arg1.method_1021(arg3 + 1.0)));
         return optional.orElseGet(() -> gAsVec3d(arg0.method_1019(arg1.method_1021(arg0.method_1022(arg2.method_1005()))), arg2));
      }
   }

   public static float[] AAsFloatArray(class_243 arg0, class_243 arg1, class_238 arg2, double arg3) {
      if (!arg2.method_1006(arg0) && !arg2.method_992(arg0, arg0.method_1019(arg1.method_1021(arg3 + 1.0))).isPresent()) {
         class_243 class_243 = JAsVec3d(arg0, arg1, arg2, arg3).method_1020(arg0);
         return new float[]{
            (float)l_.iAsDouble(Math.toDegrees(Math.atan2(class_243.field_1350, class_243.field_1352)) - 90.0),
            (float)Math.clamp(-Math.toDegrees(Math.atan2(class_243.field_1351, Math.hypot(class_243.field_1352, class_243.field_1350))), -90.0, 90.0)
         };
      } else {
         return null;
      }
   }

   public static double oAsDouble(float arg0, float arg1, float[] arg2) {
      return arg2 == null ? 0.0 : Math.hypot(l_.iAsDouble(arg2[0] - arg0), arg2[1] - arg1);
   }

   public static double KAsDouble(double arg0, boolean arg2, boolean arg3) {
      double d0 = arg0 * 0.6000000238418579 + 0.20000000298023224;
      return d0 * d0 * d0 * (arg2 && arg3 ? 1 : 8);
   }

   private BoxIntersectResolve() {
   }

   public record Type_c<T>(T entity, double distance, double angle) {
   }

   public record Type_h(double yaw, double pitch) {
      public static final BoxIntersectResolve.Type_h STILL = new BoxIntersectResolve.Type_h(0.0, 0.0);
   }

   public static final class Type_p {
      private double G;
      private double s;
      private double y;
      private double j;
      private long p;
      private long k;
      private long h;
      private boolean T;

      public BoxIntersectResolve.Type_h iAsW7_Type_h(
         double arg1, double arg3, double arg5, double arg7, boolean arg9, boolean arg10, double arg11, double arg13, double arg15, double arg17, long arg19
      ) {
         if (Double.isFinite(arg1)
            && Double.isFinite(arg3)
            && Double.isFinite(arg11)
            && !(arg11 < 0.0)
            && Double.isFinite(arg17)
            && !(arg17 <= 0.0)
            && Double.isFinite(arg5)
            && Double.isFinite(arg7)
            && Double.isFinite(arg13)
            && !(arg13 <= 0.0)
            && Double.isFinite(arg15)
            && !(arg15 <= 0.0)) {
            if (arg1 != 0.0 || arg3 != 0.0) {
               this.p = arg19;
               this.T = true;
            }

            if (arg1 != 0.0) {
               this.y = Math.signum(arg1);
               this.k = arg19;
            } else if (this.y != 0.0 && (arg19 < this.k || arg19 - this.k > 150L)) {
               this.y = 0.0;
               this.G = 0.0;
            }

            if (arg3 != 0.0) {
               this.j = Math.signum(arg3);
               this.h = arg19;
            } else if (this.j != 0.0 && (arg19 < this.h || arg19 - this.h > 150L)) {
               this.j = 0.0;
               this.s = 0.0;
            }

            if (arg9 && this.T && arg19 >= this.p && arg19 - this.p <= 150L) {
               double d0 = Math.min(arg11, 0.05);
               double PDoubleOps = arg13 * arg15 * d0;
               double d2 = -Math.expm1(-12.0 * d0);
               double d3 = (float)arg17 * 0.15F;
               double VoidPredicate3 = l_.iAsDouble(arg5);
               if (this.y * VoidPredicate3 < 0.0) {
                  VoidPredicate3 = 0.0;
               }

               double Obf_37bd83b7 = arg10 && this.j * arg7 >= 0.0 ? arg7 : 0.0;
               if (VoidPredicate3 == 0.0 || this.G * VoidPredicate3 < 0.0) {
                  this.G = 0.0;
               }

               if (Obf_37bd83b7 == 0.0 || this.s * Obf_37bd83b7 < 0.0) {
                  this.s = 0.0;
               }

               this.G = this.G + Math.clamp(VoidPredicate3 * d2, -PDoubleOps, PDoubleOps) / d3;
               this.s = this.s + Math.clamp(Obf_37bd83b7 * d2 * 0.6, -PDoubleOps, PDoubleOps) / d3;
               long i = (long)this.G;
               long j = (long)this.s;
               this.G -= i;
               this.s -= j;
               return new BoxIntersectResolve.Type_h(i * arg17, j * arg17);
            } else {
               this.sAsVoid();
               this.y = this.j = 0.0;
               return BoxIntersectResolve.Type_h.STILL;
            }
         } else {
            this.QuaternionDoubleMath();
            return BoxIntersectResolve.Type_h.STILL;
         }
      }

      public void sAsVoid() {
         this.G = this.s = 0.0;
      }

      public void QuaternionDoubleMath() {
         this.sAsVoid();
         this.y = this.j = 0.0;
         this.p = 0L;
         this.k = this.h = 0L;
         this.T = false;
      }

      public double NAsDouble() {
         return this.G;
      }

      public double yAsDouble() {
         return this.s;
      }

      public boolean qAsBoolean(long arg1) {
         return this.T && arg1 >= this.p && arg1 - this.p <= 150L;
      }

      public boolean DAsBoolean(double arg1, double arg3, boolean arg5) {
         int i = arg1 != 0.0 ? 1 : 0;
         int j = arg5 && arg3 != 0.0 ? 1 : 0;
         return (i != 0 || j != 0) && (i == 0 || !(this.y * arg1 >= 0.0)) && (j == 0 || !(this.j * arg3 >= 0.0));
      }
   }
}

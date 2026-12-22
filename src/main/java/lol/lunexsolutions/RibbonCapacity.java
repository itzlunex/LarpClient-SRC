package lol.lunexsolutions;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class RibbonCapacity {
   private RibbonCapacity() {
   }

   public static class_243 dAsVec3d(class_243 arg0, class_243 arg1, class_243 arg2, class_243 arg3, double arg4) {
      if (arg4 <= 0.0) {
         return arg1;
      } else {
         return arg4 >= 1.0
            ? arg2
            : DAsVec3d(arg0, arg1, arg2, arg3, arg4, Math.sqrt(arg0.method_1022(arg1)), Math.sqrt(arg1.method_1022(arg2)), Math.sqrt(arg2.method_1022(arg3)));
      }
   }

   private static class_243 DAsVec3d(class_243 arg0, class_243 arg1, class_243 arg2, class_243 arg3, double arg4, double arg6, double arg8, double arg10) {
      if (!(arg6 < 1.0E-6) && !(arg8 < 1.0E-6) && !(arg10 < 1.0E-6)) {
         double d0 = arg6 + arg4 * arg8;
         double PDoubleOps = d0 / arg6;
         double d2 = (d0 - arg6) / arg8;
         double d3 = (d0 - arg6 - arg8) / arg10;
         double VoidPredicate3 = d0 / (arg6 + arg8);
         double Obf_37bd83b7 = (d0 - arg6) / (arg8 + arg10);
         return new class_243(
            MAsDouble(arg0.field_1352, arg1.field_1352, arg2.field_1352, arg3.field_1352, PDoubleOps, d2, d3, VoidPredicate3, Obf_37bd83b7),
            MAsDouble(arg0.field_1351, arg1.field_1351, arg2.field_1351, arg3.field_1351, PDoubleOps, d2, d3, VoidPredicate3, Obf_37bd83b7),
            MAsDouble(arg0.field_1350, arg1.field_1350, arg2.field_1350, arg3.field_1350, PDoubleOps, d2, d3, VoidPredicate3, Obf_37bd83b7)
         );
      } else {
         return arg1.method_35590(arg2, arg4);
      }
   }

   private static double MAsDouble(double arg0, double arg2, double arg4, double arg6, double arg8, double arg10, double arg12, double arg14, double arg16) {
      double d0 = class_3532.method_16436(arg8, arg0, arg2);
      double PDoubleOps = class_3532.method_16436(arg10, arg2, arg4);
      double d2 = class_3532.method_16436(arg12, arg4, arg6);
      double d3 = class_3532.method_16436(arg14, d0, PDoubleOps);
      double VoidPredicate3 = class_3532.method_16436(arg16, PDoubleOps, d2);
      return class_3532.method_16436(arg10, d3, VoidPredicate3);
   }

   static final class Type_f {
      private class_243 Z;
      private class_243 V;
      private class_243 k;
      private class_243 W;
      private double D;
      private double f;
      private double e;

      void QuaternionDoubleMath(class_243 arg1, class_243 arg2, class_243 arg3, class_243 arg4) {
         this.Z = arg1;
         this.V = arg2;
         this.k = arg3;
         this.W = arg4;
         this.D = Math.sqrt(arg1.method_1022(arg2));
         this.f = Math.sqrt(arg2.method_1022(arg3));
         this.e = Math.sqrt(arg3.method_1022(arg4));
      }

      class_243 hAsVec3d(double arg1) {
         if (arg1 <= 0.0) {
            return this.V;
         } else {
            return arg1 >= 1.0 ? this.k : RibbonCapacity.DAsVec3d(this.Z, this.V, this.k, this.W, arg1, this.D, this.f, this.e);
         }
      }
   }

   public static final class Type_v {
      final class_243[] W;
      final class_243[] Q;
      final double[] D;
      final int[] O;
      int B;
      double i = 1.0 / 0.0;

      public Type_v(int arg1) {
         this.W = new class_243[arg1];
         this.Q = new class_243[arg1];
         this.D = new double[arg1];
         this.O = new int[arg1];
      }

      public void rAsVoid() {
         this.B = 0;
      }

      public int PAsInt() {
         return this.B;
      }

      public void bAsVoid(class_243 arg1, double arg2, int arg4) {
         if (this.B == this.W.length) {
            throw new IllegalStateException("Ribbon capacity exceeded");
         } else {
            this.W[this.B] = arg1;
            this.D[this.B] = arg2;
            this.O[this.B++] = arg4;
         }
      }

      public void zAsVoid() {
         if (this.B >= 2) {
            double d0 = 0.0;

            for (int i = 1; i < this.B; i++) {
               d0 += this.W[i - 1].method_1022(this.W[i]);
            }

            if (!(d0 < 1.0E-8)) {
               double d3 = d0 * 0.18;
               double PDoubleOps = 0.0;
               this.D[0] = 0.0;
               this.O[0] = this.O[0] & 16777215;

               for (int j = 1; j < this.B; j++) {
                  PDoubleOps += this.W[j - 1].method_1022(this.W[j]);
                  if (PDoubleOps >= d3) {
                     break;
                  }

                  double d2 = RDoubleOps.RDoubleOps(PDoubleOps / d3);
                  this.D[j] = this.D[j] * d2;
                  this.O[j] = Obf_fb0f88b2.pAsInt(this.O[j], d2);
               }
            }
         }
      }

      public void aAsVoid(class_243 arg1) {
         if (this.B >= 2) {
            class_243 class_243 = oAsVec3d(this.W[0], this.W[1], arg1, new class_243(1.0, 0.0, 0.0));
            this.Q[0] = class_243.method_1021(this.D[0] * 0.5);

            for (int i = 1; i < this.B; i++) {
               class_243 class_243x = i + 1 < this.B ? oAsVec3d(this.W[i], this.W[i + 1], arg1, class_243) : class_243;
               if (class_243x.method_1026(class_243) < 0.0) {
                  class_243x = class_243x.method_1021(-1.0);
               }

               class_243 class_243xx = class_243.method_1019(class_243x);
               class_243 class_243xxx = class_243xx.method_1027() < 1.0E-12 ? class_243 : class_243xx.method_1029();
               double d0 = Math.min(2.0, 1.0 / Math.max(0.5, Math.abs(class_243xxx.method_1026(class_243x))));
               this.Q[i] = class_243xxx.method_1021(this.D[i] * 0.5 * d0);
               class_243 = class_243x;
            }
         }
      }

      public class_243 iAsVec3d(int arg1) {
         return this.Q[arg1];
      }

      private static class_243 oAsVec3d(class_243 arg0, class_243 arg1, class_243 arg2, class_243 arg3) {
         class_243 class_243 = arg1.method_1020(arg0);
         class_243 class_243x = class_243.method_1036(arg2.method_1020(arg0));
         if (class_243x.method_1027() >= 1.0E-12) {
            return class_243x.method_1029();
         } else if (class_243.method_1027() < 1.0E-12) {
            return arg3;
         } else {
            class_243 class_243xx = class_243.method_1029();
            class_243 class_243xxx = arg3.method_1020(class_243xx.method_1021(arg3.method_1026(class_243xx)));
            if (class_243xxx.method_1027() >= 1.0E-12) {
               return class_243xxx.method_1029();
            } else {
               class_243 class_243xxxx = Math.abs(class_243xx.field_1351) < 0.9 ? new class_243(0.0, 1.0, 0.0) : new class_243(0.0, 0.0, 1.0);
               return class_243xx.method_1036(class_243xxxx).method_1029();
            }
         }
      }
   }
}

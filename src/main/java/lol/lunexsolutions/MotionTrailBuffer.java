package lol.lunexsolutions;

import java.util.Arrays;
import net.minecraft.class_243;

public final class MotionTrailBuffer {
   public static final int b = 3;
   public static final int d = 256;
   private static final double g = 0.008333333333333333;
   private final class_243[][] m = new class_243[3][256];
   private final double[] k = new double[256];
   private final class_243[] Z = new class_243[3];
   private int I;
   private int U;
   private double N = 0.0 / 0.0;
   private double O;
   private double w;
   private double J;
   private double P;

   public void aAsVoid() {
      this.I = this.U = 0;
      this.N = 0.0 / 0.0;
      this.w = 0.0;
      Arrays.fill(this.Z, null);

      for (class_243[] aclass_243 : this.m) {
         Arrays.fill(aclass_243, null);
      }
   }

   public void VAsVoid(double arg1, double arg3, double arg5, double arg7) {
      if (!Double.isNaN(this.N) && (arg1 < this.N || arg1 - this.N > 1.0)) {
         this.aAsVoid();
      }

      if (Double.isNaN(this.N)) {
         this.N = this.O = arg1;
         this.P = arg1;
         this.J = arg5;
         this.pAsVoid(arg1, this.w, arg5);
      }

      double d0 = arg1 - this.N;
      double PDoubleOps = this.w + d0 * arg3 * 3.141592653589793 * 2.0;

      while (this.O + 0.008333333333333333 <= arg1) {
         this.O += 0.008333333333333333;
         double d2 = d0 > 0.0 ? Math.clamp((this.O - this.N) / d0, 0.0, 1.0) : 1.0;
         this.pAsVoid(this.O, this.w + (PDoubleOps - this.w) * d2, this.J + (arg5 - this.J) * d2);
      }

      this.w = PDoubleOps;

      for (int i = 0; i < 3; i++) {
         this.Z[i] = KAsVec3d(this.w, arg5, i);
      }

      this.N = arg1;

      for (this.J = arg5; this.U > 0 && arg1 - this.k[this.I] > arg7; this.U--) {
         this.I = (this.I + 1) % 256;
      }
   }

   private void pAsVoid(double arg1, double arg3, double arg5) {
      if (this.U == 256) {
         this.I = (this.I + 1) % 256;
         this.U--;
      }

      int i = (this.I + this.U++) % 256;
      this.k[i] = arg1;

      for (int j = 0; j < 3; j++) {
         this.m[j][i] = KAsVec3d(arg3, arg5, j);
      }
   }

   private static class_243 KAsVec3d(double arg0, double arg2, int arg4) {
      double d0 = arg4 * 3.141592653589793 * 2.0 / 3.0;
      double PDoubleOps = arg0 + d0;
      return new class_243(Math.cos(PDoubleOps) * arg2, 0.5 + 0.5 * Math.sin(arg0 * 0.65 + d0), Math.sin(PDoubleOps) * arg2);
   }

   public int rAsInt() {
      return this.U;
   }

   public double yAsDouble(double arg1) {
      return Double.isNaN(this.N) ? 0.0 : RDoubleOps.RDoubleOps((arg1 - this.P) / 0.15);
   }

   public class_243 gAsVec3d(int arg1) {
      return this.Z[arg1];
   }

   public class_243 bAsVec3d(int arg1, int arg2) {
      return this.m[arg1][(this.I + arg2) % 256];
   }

   public double wAsDouble(int arg1) {
      return this.k[(this.I + arg1) % 256];
   }

   public static double BowChargeMath(double arg0, double arg2) {
      return Math.min(arg0, arg2 / 8.0);
   }

   public static class_243 dAsVec3d(class_243 arg0, class_243 arg1, double arg2, double arg4) {
      double d0 = arg4 * 3.2;
      return arg1.method_1031(arg0.field_1352, d0 + arg0.field_1351 * Math.max(0.0, arg2 - d0 * 2.0), arg0.field_1350);
   }
}

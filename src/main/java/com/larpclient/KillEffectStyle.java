package com.larpclient;

import net.minecraft.class_243;
import org.joml.Quaternionfc;

public final class KillEffectStyle {
   public static final int f = 6;
   public static final double j = 1.25;
   public static final double w = 4.6;
   public static final double P = 0.9375;
   public static final double[][] A = new double[][]{{0.0, -4.0, 0.0}, {0.0, 6.0, 0.0}, {-6.0, 6.0, 0.0}, {6.0, 6.0, 0.0}, {-1.9, 18.0, 0.0}, {1.9, 18.0, 0.0}};
   private final class_243[] t = new class_243[6];
   private final class_243[] Z = new class_243[6];
   private final class_243[] h = new class_243[6];
   private final double[] c = new double[6];
   private final double[] x = new double[6];
   private final boolean[] m = new boolean[6];
   public final KillEffectStyle.Type_f C;
   public final class_243 X;
   public final double M;
   public final double U;
   public final long B;
   public final boolean k;
   private double N;
   private boolean e;

   public KillEffectStyle(KillEffectStyle.Type_f arg1, class_243 arg2, double arg3, double arg5, long arg7) {
      this(arg1, arg2, arg3, arg5, arg7, false);
   }

   public KillEffectStyle(KillEffectStyle.Type_f arg1, class_243 arg2, double arg3, double arg5, long arg7, boolean arg9) {
      this.C = arg1;
      this.X = arg2;
      this.M = arg3;
      this.U = arg5;
      this.B = arg7;
      this.k = arg9;
      this.N = arg5;
   }

   public static double mAsDouble(double arg0) {
      return NoiseOscillator.RAsDouble(arg0);
   }

   public static double GAsDouble(double arg0, double arg2, double arg4) {
      return !(arg0 < arg2) && !(arg0 >= arg4) ? mAsDouble((arg0 - arg2) / 0.09) * mAsDouble((arg4 - arg0) / 0.22) : 0.0;
   }

   public class_243 JAsVec3d(int arg1) {
      double d0 = mAsDouble(arg1, this.k) / 16.0 * 0.9375;
      return new class_243(d0 * Math.cos(this.M), (24.0 - A[arg1][1]) / 16.0 * 0.9375, d0 * Math.sin(this.M));
   }

   public static double mAsDouble(int arg0, boolean arg1) {
      return arg1 && (arg0 == 2 || arg0 == 3) ? A[arg0][0] + (arg0 == 2 ? 0.5 : -0.5) : A[arg0][0];
   }

   public static double jAsDouble(int arg0) {
      return arg0 == 0 ? 0.46 : (arg0 == 1 ? 0.47 : 0.42);
   }

   public void bAsVoid(double arg1, ShaderUniformHelper.Type_a arg3) {
      double d0 = this.N - this.U;
      double d1 = arg1 - this.U;
      this.N = arg1;
      if (this.C == KillEffectStyle.Type_f.EXECUTION && !(d1 < 1.25) && !(arg1 < this.U)) {
         if (!this.e) {
            this.e = true;

            for (int i = 0; i < 6; i++) {
               this.t[i] = this.Z[i] = this.X.method_1019(this.JAsVec3d(i)).method_1031(0.0, 1.7, 0.0);
               double d2 = i * 3.141592653589793 * 2.0 / 6.0 + this.rAsDouble(i) * 0.6;
               this.h[i] = new class_243(
                  Math.cos(d2) * (1.1 + this.rAsDouble(i + 8)), 0.65 + this.rAsDouble(i + 15), Math.sin(d2) * (1.1 + this.rAsDouble(i + 8))
               );
            }

            d0 = 1.25;
         }

         double d5 = Math.clamp(d1 - Math.max(d0, 1.25), 0.0, 0.05);

         for (int j = 0; j < 6; j++) {
            this.Z[j] = this.t[j];
            this.x[j] = this.c[j];
            if (!this.m[j] && d5 != 0.0) {
               this.h[j] = this.h[j].method_1031(0.0, -8.8 * d5, 0.0);
               class_243 class_243 = this.t[j].method_1019(this.h[j].method_1021(d5));
               double d3 = jAsDouble(j);
               class_243 class_243x = new class_243(0.0, -d3, 0.0);
               ShaderUniformHelper.Type_l lq$type_l = arg3 == null ? null : arg3.HAsLq_Type_l(this.t[j].method_1019(class_243x), class_243.method_1019(class_243x));
               class_243 class_243xx = class_243.method_1020(this.t[j]);

               for (int k = 0; k < 2 && arg3 != null; k++) {
                  double d4 = k == 0 ? class_243xx.field_1352 : class_243xx.field_1350;
                  if (!(Math.abs(d4) < 1.0E-8)) {
                     class_243 class_243xxx = k == 0 ? new class_243(Math.copySign(d3, d4), 0.0, 0.0) : new class_243(0.0, 0.0, Math.copySign(d3, d4));
                     class_243 class_243xxxx = this.t[j].method_1019(class_243xxx);
                     ShaderUniformHelper.Type_l lq$type_lx = arg3.HAsLq_Type_l(class_243xxxx, class_243.method_1019(class_243xxx));
                     if (lq$type_lx != null
                        && (
                           lq$type_l == null
                              || class_243xxxx.method_1025(lq$type_lx.point()) < this.t[j].method_1019(class_243x).method_1025(lq$type_l.point())
                        )) {
                        lq$type_l = lq$type_lx;
                        class_243x = class_243xxx;
                     }
                  }
               }

               if (lq$type_l != null) {
                  this.t[j] = lq$type_l.point()
                     .method_1020(class_243x)
                     .method_1019(lq$type_l.normal().method_1021(d3 + 0.025 + class_243x.method_1026(lq$type_l.normal())));
                  if (lq$type_l.normal().field_1351 > 0.5) {
                     this.m[j] = true;
                     this.h[j] = class_243.field_1353;
                     this.t[j] = new class_243(this.t[j].field_1352, lq$type_l.point().field_1351 + (j == 0 ? 0.27 : 0.15), this.t[j].field_1350);
                  } else {
                     this.h[j] = new class_243(0.0, this.h[j].field_1351 * 0.85, 0.0);
                  }
               } else {
                  this.t[j] = class_243;
               }

               if (!this.m[j]) {
                  this.c[j] = this.c[j] + d5 * (2.8 + this.rAsDouble(j + 22) * 2.0);
               }
            }
         }
      }
   }

   public KillEffectStyle.Type_x QAsAz_Type_x(int arg1, double arg2, double arg4) {
      return this.JAsAz_Type_x(arg1, arg2, arg4, CameraProjectionHelper.a);
   }

   public KillEffectStyle.Type_x JAsAz_Type_x(int arg1, double arg2, double arg4, CameraProjectionHelper.Type_z arg6) {
      if (this.C == KillEffectStyle.Type_f.STAR_OF_DAVID) {
         return CameraProjectionHelper.zAsAz_Type_x(this, arg1, arg2, arg6);
      } else if (this.C == KillEffectStyle.Type_f.TUNG_TUNG) {
         return FontMetricsHelper.AAsAz_Type_x(this, arg1, arg2);
      } else if (this.C == KillEffectStyle.Type_f.TUNG_TUNG_FLOSS) {
         return BipedWalkPose.lAsAz_Type_x(this, arg1, arg2);
      } else {
         class_243 class_243 = this.JAsVec3d(arg1);
         double d0 = mAsDouble((4.6 - arg2) / 0.75);
         if (this.C == KillEffectStyle.Type_f.EXECUTION) {
            if (!(arg2 < 1.25) && this.e) {
               double d7 = this.x[arg1] + (this.c[arg1] - this.x[arg1]) * Math.clamp(arg4, 0.0, 1.0);
               return new KillEffectStyle.Type_x(
                  this.Z[arg1].method_35590(this.t[arg1], Math.clamp(arg4, 0.0, 1.0)),
                  this.m[arg1] ? 1.5707963267948966 : d7 * 0.75 + (arg1 < 2 ? -0.07 : 0.0),
                  this.m[arg1] ? 0.0 : d7 * 0.45,
                  this.m[arg1] ? d7 * 0.45 : d7 + (arg1 == 2 ? -0.32 : (arg1 == 3 ? 0.32 : 0.0)),
                  1.0,
                  d0,
                  0.0,
                  this.m[arg1]
               );
            } else {
               double d6 = 1.7 * mAsDouble(arg2 / 0.85);
               double d8 = mAsDouble(arg2 / 0.8);
               return new KillEffectStyle.Type_x(
                  this.X.method_1019(class_243).method_1031(0.0, d6, 0.0),
                  arg1 < 2 ? -0.07 * d8 : 0.0,
                  0.0,
                  arg1 == 2 ? -0.32 * d8 : (arg1 == 3 ? 0.32 * d8 : 0.0),
                  1.0,
                  d0,
                  0.0,
                  false
               );
            }
         } else if (this.C == KillEffectStyle.Type_f.SINGULARITY) {
            double d5 = mAsDouble((arg2 - 0.45) / 1.45);
            double d2 = d5 * 8.5;
            class_243 class_243x = class_243.method_1023(0.0, 1.05, 0.0).method_1021(1.0 - d5);
            double d3 = Math.cos(d2);
            double d4 = Math.sin(d2);
            class_243 class_243xx = new class_243(
               class_243x.field_1352 * d3 - class_243x.field_1350 * d4, class_243x.field_1351, class_243x.field_1352 * d4 + class_243x.field_1350 * d3
            );
            return new KillEffectStyle.Type_x(
               this.X.method_1031(0.0, 1.05 + 0.35 * Math.sin(d5 * 3.141592653589793), 0.0).method_1019(class_243xx),
               d5 * 2.0,
               d2,
               d5 * 1.2,
               Math.max(0.0, 1.0 - d5),
               1.0 - d5,
               0.0,
               false
            );
         } else {
            double d1 = mAsDouble((arg2 - 0.35 - (1.8 - class_243.field_1351) * 0.3) / 1.2);
            return new KillEffectStyle.Type_x(
               this.X.method_1019(class_243).method_1031(Math.sin(arg2 * 2.0 + arg1) * d1 * 0.04, d1 * 0.38, 0.0),
               d1 * 0.1,
               0.0,
               0.0,
               1.0,
               1.0 - d1 * 0.2,
               d1,
               false
            );
         }
      }
   }

   public double TAsDouble() {
      return this.C == KillEffectStyle.Type_f.TUNG_TUNG_FLOSS ? 7.5 : 4.6;
   }

   public boolean uAsBoolean(double arg1) {
      return arg1 - this.U >= this.TAsDouble();
   }

   public boolean dAsBoolean(int arg1) {
      return this.m[arg1];
   }

   public double rAsDouble(int arg1) {
      long i = this.B + arg1 * -7046029254386353131L;
      i = (i ^ i >>> 30) * -4658895280553007687L;
      i = (i ^ i >>> 27) * -7723592293110705685L;
      return (float)((i ^ i >>> 31) >>> 11) * 1.110223E-16F;
   }

   public static enum Type_f {
      EXECUTION,
      SINGULARITY,
      SOUL_PYRE,
      STAR_OF_DAVID,
      TUNG_TUNG,
      TUNG_TUNG_FLOSS;
   }

   public record Type_x(
      class_243 position,
      double rx,
      double ry,
      double rz,
      double scale,
      double alpha,
      double dissolve,
      boolean landed,
      Quaternionfc orientation,
      class_243 stretch
   ) {
      public Type_x(class_243 arg1, double arg2, double arg4, double arg6, double arg8, double arg10, double arg12, boolean arg14) {
         this(arg1, arg2, arg4, arg6, arg8, arg10, arg12, arg14, null, null);
      }
   }
}

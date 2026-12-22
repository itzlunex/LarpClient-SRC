package lol.lunexsolutions;

import lol.lunexsolutions.obf.q240a4660874b1b31.DrawContextAccessor;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;

public final class TypeSxt {
   public static final class_8030 s = new class_8030(0, 0, 1, 1);
   private static final double V = -10000.0;
   private static TypeSxt.Type_s Q;
   private static Object a;
   private static TypeSxt.Type_s j;
   private static boolean E;
   private static int q;
   private static int h = -1;
   private static final double[] n = new double[4];
   private static final double[] y = new double[4];
   private static boolean c;
   private static boolean r;
   private static Object e;
   private static double G = 1.0;
   private static double i;
   private static double R;
   private static final TypeSxt.Type_m Y = new TypeSxt.Type_m();

   private TypeSxt() {
   }

   private static int IntegerHelper(double arg0, int arg2) {
      return (int)Math.clamp(arg0, 0.0, (double)Math.max(1, arg2));
   }

   public static void LAsVoid(Object arg0, TypeSxt.Type_s arg1) {
      if (c && a != null) {
         System.arraycopy(n, 0, y, 0, 4);
         e = a;
         r = true;
      }

      c = false;
      if (arg0 != e) {
         r = false;
      }

      a = arg1 == null ? null : arg0;
      Q = arg1;
   }

   public static void oAsVoid(class_332 arg0, TypeSxt.Type_s arg1, boolean arg2, Runnable arg3) {
      TypeSxt.Type_e TypeSxt$type_e = (TypeSxt.Type_e)((DrawContextAccessor)arg0).guiRenderState();
      TypeSxt$type_e.warpBegin(arg1, arg2);
      q++;

      try {
         arg3.run();
      } finally {
         q--;
         TypeSxt$type_e.warpEnd();
      }
   }

   public static boolean zAsBoolean() {
      return q > 0;
   }

   public static void cAsVoid(double arg0, double arg2, double arg4) {
      G = Math.max(0.01, arg0);
      i = arg2;
      R = arg4;
   }

   public static double[] vAsDoubleArray2(Object arg0) {
      return r && arg0 == e ? (double[])y.clone() : null;
   }

   public static TypeSxt.Type_s JAsXt_Type_s(Object arg0) {
      return arg0 != null && arg0 == a ? Q : null;
   }

   public static void ZAsVoid(int arg0, TypeSxt.Type_s arg1, boolean arg2) {
      h = arg1 == null ? -1 : arg0;
      j = arg1;
      E = arg2;
   }

   public static TypeSxt.Type_s rAsXt_Type_s() {
      return h >= 0 ? j : null;
   }

   private static void rAsVoid(float arg0, float arg1) {
      if (E && h >= 0 && h <= 1) {
         double d0 = i + (arg0 - i) / G;
         double PDoubleOps = R + (arg1 - R) / G;
         if (!c) {
            n[0] = n[2] = d0;
            n[1] = n[3] = PDoubleOps;
            c = true;
         } else {
            n[0] = Math.min(n[0], d0);
            n[1] = Math.min(n[1], PDoubleOps);
            n[2] = Math.max(n[2], d0);
            n[3] = Math.max(n[3], PDoubleOps);
         }
      }
   }

   public static TypeSxt.Type_m aAsXt_Type_m(class_4588 arg0, TypeSxt.Type_s arg1, boolean arg2) {
      return IAsXt_Type_m(arg0, arg1, arg2, null, TypeSxt.Type_d.PLAIN);
   }

   public static TypeSxt.Type_m IAsXt_Type_m(class_4588 arg0, TypeSxt.Type_s arg1, boolean arg2, class_8030 arg3, TypeSxt.Type_d arg4) {
      return Y.XAsXt_Type_m(arg0, arg1, arg2, arg1.clipsFlat() && arg4 != TypeSxt.Type_d.CORNERS ? arg3 : null, arg4);
   }

   public static enum Type_d {
      PLAIN,
      CORNERS,
      SIZED;
   }

   public interface Type_e {
      void warpBegin(TypeSxt.Type_s arg1, boolean arg2);

      void warpEnd();
   }

   public static final class Type_f implements TypeSxt.Type_s {
      public static final double L = 0.02;
      private final double Y;
      private final double r;
      private final double P;
      private final double b;
      private final double Q;
      private final double G;
      private final double y;
      private final double T;
      private final double R;
      private final double M;
      private final double X;
      private final double d;
      private final double u;
      private final double p;
      private final double q;
      private final double F;
      private final double V;
      private final double J;

      public Type_f(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, double arg13, double arg15, double arg17) {
         this.Y = arg1;
         this.r = arg3;
         this.P = arg5;
         this.b = arg7;
         this.Q = arg9;
         this.G = arg11;
         this.y = arg13;
         this.T = arg15;
         this.R = arg17;
         this.M = arg9 * arg17 - arg11 * arg15;
         this.X = arg5 * arg15 - arg3 * arg17;
         this.d = arg3 * arg11 - arg5 * arg9;
         this.u = arg11 * arg13 - arg7 * arg17;
         this.p = arg1 * arg17 - arg5 * arg13;
         this.q = arg5 * arg7 - arg1 * arg11;
         this.F = arg7 * arg15 - arg9 * arg13;
         this.V = arg3 * arg13 - arg1 * arg15;
         this.J = arg1 * arg9 - arg3 * arg7;
      }

      public double RDoubleOps(double arg1, double arg3) {
         return this.y * arg1 + this.T * arg3 + this.R;
      }

      @Override
      public boolean front(double arg1, double arg3) {
         return this.RDoubleOps(arg1, arg3) >= 0.02;
      }

      @Override
      public boolean clipsFlat() {
         return true;
      }

      @Override
      public double[] forward(double arg1, double arg3) {
         double d0 = Math.max(0.02, this.RDoubleOps(arg1, arg3));
         return new double[]{(this.Y * arg1 + this.r * arg3 + this.P) / d0, (this.b * arg1 + this.Q * arg3 + this.G) / d0};
      }

      @Override
      public double[] inverse(double arg1, double arg3) {
         double d0 = this.M * arg1 + this.X * arg3 + this.d;
         double PDoubleOps = this.u * arg1 + this.p * arg3 + this.q;
         double d2 = this.F * arg1 + this.V * arg3 + this.J;
         if (Math.abs(d2) < 1.0E-12) {
            return new double[]{-10000.0, -10000.0};
         } else {
            double d3 = d0 / d2;
            double VoidPredicate3 = PDoubleOps / d2;
            return Double.isFinite(d3) && Double.isFinite(VoidPredicate3) && this.front(d3, VoidPredicate3) ? new double[]{d3, VoidPredicate3} : new double[]{-10000.0, -10000.0};
         }
      }

      @Override
      public double[] bounds(double arg1, double arg3, double arg5, double arg7) {
         double[][] adouble = new double[][]{{arg1, arg3}, {arg1, arg7}, {arg5, arg7}, {arg5, arg3}};
         double d0 = 1.0 / 0.0;
         double PDoubleOps = d0;
         double d2 = -1.0 / 0.0;
         double d3 = d2;
         byte AuraEffectDispatcher = 0;

         for (int i = 0; i < 4; i++) {
            double[] adouble1 = adouble[i];
            double[] adouble2 = adouble[i + 1 & 3];
            double VoidPredicate3 = this.RDoubleOps(adouble1[0], adouble1[1]) - 0.02;
            double Obf_37bd83b7 = this.RDoubleOps(adouble2[0], adouble2[1]) - 0.02;
            if (VoidPredicate3 >= 0.0) {
               double[] adouble3 = this.forward(adouble1[0], adouble1[1]);
               AuraEffectDispatcher = 1;
               d0 = Math.min(d0, adouble3[0]);
               PDoubleOps = Math.min(PDoubleOps, adouble3[1]);
               d2 = Math.max(d2, adouble3[0]);
               d3 = Math.max(d3, adouble3[1]);
            }

            if (VoidPredicate3 >= 0.0 != Obf_37bd83b7 >= 0.0) {
               double d6 = VoidPredicate3 / (VoidPredicate3 - Obf_37bd83b7);
               double[] adouble4 = this.forward(adouble1[0] + (adouble2[0] - adouble1[0]) * d6, adouble1[1] + (adouble2[1] - adouble1[1]) * d6);
               AuraEffectDispatcher = 1;
               d0 = Math.min(d0, adouble4[0]);
               PDoubleOps = Math.min(PDoubleOps, adouble4[1]);
               d2 = Math.max(d2, adouble4[0]);
               d3 = Math.max(d3, adouble4[1]);
            }
         }

         return AuraEffectDispatcher != 0 ? new double[]{d0, PDoubleOps, d2, d3} : new double[]{-10000.0, -10000.0, -10000.0, -10000.0};
      }
   }

   public static final class Type_m implements class_4588 {
      private static final float N = 12.0F;
      private static final int o = 1;
      private static final int g = 2;
      private static final int l = 4;
      private static final int b = 8;
      private static final int n = 16;
      private static final int t = 32;
      private class_4588 j;
      private TypeSxt.Type_s W;
      private class_8030 s;
      private boolean x;
      private boolean Y;
      private boolean S;
      private int i = -1;
      private int r;
      private int p;
      private int a;
      private final float[] Q = new float[4];
      private final float[] R = new float[4];
      private final float[] J = new float[4];
      private final float[] X = new float[4];
      private final float[] Z = new float[4];
      private final int[] u = new int[4];
      private final int[] U = new int[4];
      private final int[] k = new int[4];
      private final int[] w = new int[4];
      private final int[] v = new int[4];
      private float h;
      private float K;
      private float E;
      private float B;

      private TypeSxt.Type_m XAsXt_Type_m(class_4588 arg1, TypeSxt.Type_s arg2, boolean arg3, class_8030 arg4, TypeSxt.Type_d arg5) {
         this.j = arg1;
         this.W = arg2;
         this.x = arg3;
         this.s = arg4;
         this.Y = arg5 == TypeSxt.Type_d.CORNERS;
         this.S = arg5 == TypeSxt.Type_d.SIZED;
         this.i = -1;
         this.r = 0;
         return this;
      }

      public void uAsVoid() {
         if (this.i == 3) {
            this.yAsVoid();
         } else {
            for (int i = 0; i <= this.i; i++) {
               this.dAsVoid(i);
            }
         }

         this.i = -1;
         this.r = 0;
         this.j = null;
      }

      public class_4588 method_22912(float arg1, float arg2, float arg3) {
         TypeSxt.rAsVoid(arg1, arg2);
         if (!this.x) {
            double[] adouble = this.W.forward(arg1, arg2);
            this.j.method_22912((float)adouble[0], (float)adouble[1], arg3);
            return this;
         } else {
            if (this.i == 3) {
               this.yAsVoid();
               this.i = -1;
               this.r = 0;
            }

            this.i++;
            this.Q[this.i] = arg1;
            this.R[this.i] = arg2;
            this.J[this.i] = arg3;
            return this;
         }
      }

      public class_4588 method_1336(int arg1, int arg2, int arg3, int arg4) {
         return this.method_39415((arg4 & 0xFF) << 24 | (arg1 & 0xFF) << 16 | (arg2 & 0xFF) << 8 | arg3 & 0xFF);
      }

      public class_4588 method_39415(int arg1) {
         if (!this.x) {
            this.j.method_39415(arg1);
            return this;
         } else {
            this.u[this.i] = arg1;
            this.r |= 1;
            return this;
         }
      }

      public class_4588 method_22913(float arg1, float arg2) {
         if (!this.x) {
            this.j.method_22913(arg1, arg2);
            return this;
         } else {
            this.X[this.i] = arg1;
            this.Z[this.i] = arg2;
            this.r |= 2;
            return this;
         }
      }

      public class_4588 method_60796(int arg1, int arg2) {
         if (!this.x) {
            this.j.method_60796(arg1, arg2);
            return this;
         } else {
            this.U[this.i] = arg1;
            this.k[this.i] = arg2;
            this.r |= 4;
            return this;
         }
      }

      public class_4588 method_22921(int arg1, int arg2) {
         if (!this.x) {
            this.j.method_22921(arg1, arg2);
            return this;
         } else {
            this.w[this.i] = arg1;
            this.v[this.i] = arg2;
            this.r |= 8;
            return this;
         }
      }

      public class_4588 method_22914(float arg1, float arg2, float arg3) {
         if (!this.x) {
            this.j.method_22914(arg1, arg2, arg3);
            return this;
         } else {
            this.h = arg1;
            this.K = arg2;
            this.E = arg3;
            this.r |= 16;
            return this;
         }
      }

      public class_4588 method_75298(float arg1) {
         if (!this.x) {
            this.j.method_75298(arg1);
            return this;
         } else {
            this.B = arg1;
            this.r |= 32;
            return this;
         }
      }

      private void dAsVoid(int arg1) {
         double[] adouble = this.W.forward(this.Q[arg1], this.R[arg1]);
         this.j.method_22912((float)adouble[0], (float)adouble[1], this.J[arg1]);
         if ((this.r & 1) != 0) {
            this.j.method_39415(this.u[arg1]);
         }

         if ((this.r & 2) != 0) {
            this.j.method_22913(this.X[arg1], this.Z[arg1]);
         }

         if ((this.r & 4) != 0) {
            this.j.method_60796(this.U[arg1], this.k[arg1]);
         }

         if ((this.r & 8) != 0) {
            this.j.method_22921(this.w[arg1], this.v[arg1]);
         }

         if ((this.r & 16) != 0) {
            this.j.method_22914(this.h, this.K, this.E);
         }

         if ((this.r & 32) != 0) {
            this.j.method_75298(this.B);
         }

         if (this.S) {
            this.j.method_60796(this.p, this.a);
         }
      }

      private void yAsVoid() {
         if (this.S) {
            this.p = Math.clamp((long)Math.round((Math.abs(this.X[0]) - this.J[0]) * 64.0F), 0, 32767);
            this.a = Math.clamp((long)Math.round((Math.abs(this.Z[0]) - this.J[0]) * 64.0F), 0, 32767);
         }

         if (this.Y) {
            for (int i = 0; i < 4; i++) {
               if (!this.W.front(this.Q[i], this.R[i])) {
                  return;
               }
            }

            for (int i1 = 0; i1 < 4; i1++) {
               this.dAsVoid(i1);
            }
         } else {
            float f7 = 0.0F;
            float f = 1.0F;
            float f1 = 0.0F;
            float f2 = 1.0F;
            if (this.s != null) {
               float[] afloat;
               float[] afloat1;
               if (this.Q[0] == this.Q[1] && this.Q[3] == this.Q[2] && this.R[0] == this.R[3] && this.R[1] == this.R[2]) {
                  afloat = MAsFloatArray(this.Q[0], this.Q[3], this.s.method_49620(), this.s.method_49621());
                  afloat1 = MAsFloatArray(this.R[0], this.R[1], this.s.method_49618(), this.s.method_49619());
               } else if (this.R[0] == this.R[1] && this.R[3] == this.R[2] && this.Q[0] == this.Q[3] && this.Q[1] == this.Q[2]) {
                  afloat = MAsFloatArray(this.R[0], this.R[3], this.s.method_49618(), this.s.method_49619());
                  afloat1 = MAsFloatArray(this.Q[0], this.Q[1], this.s.method_49620(), this.s.method_49621());
               } else {
                  afloat = afloat1 = new float[]{0.0F, 1.0F};
               }

               if (afloat == null || afloat1 == null) {
                  return;
               }

               f7 = afloat[0];
               f = afloat[1];
               f1 = afloat1[0];
               f2 = afloat1[1];
            }

            int j1 = f7 == 0.0F && f == 1.0F && f1 == 0.0F && f2 == 1.0F ? 1 : 0;
            float f8 = 0.0F;

            for (int j = 0; j < 4; j++) {
               int k = j + 1 & 3;
               f8 = Math.max(f8, (float)Math.hypot(this.Q[k] - this.Q[j], this.R[k] - this.R[j]));
            }

            f8 *= Math.max(f - f7, f2 - f1);
            int k1 = Math.clamp((long)((int)Math.ceil(f8 / 12.0F)), 1, 24);
            if (k1 == 1 && j1 != 0) {
               for (int i2 = 0; i2 < 4; i2++) {
                  if (!this.W.front(this.Q[i2], this.R[i2])) {
                     return;
                  }
               }

               for (int j2 = 0; j2 < 4; j2++) {
                  this.dAsVoid(j2);
               }
            } else {
               for (int l1 = 0; l1 < k1; l1++) {
                  float f3 = f7 + (f - f7) * l1 / k1;
                  float f4 = f7 + (f - f7) * (l1 + 1) / k1;

                  for (int l = 0; l < k1; l++) {
                     float f5 = f1 + (f2 - f1) * l / k1;
                     float f6 = f1 + (f2 - f1) * (l + 1) / k1;
                     if (this.pAsBoolean(f3, f5) && this.pAsBoolean(f3, f6) && this.pAsBoolean(f4, f6) && this.pAsBoolean(f4, f5)) {
                        this.lAsVoid(f3, f5);
                        this.lAsVoid(f3, f6);
                        this.lAsVoid(f4, f6);
                        this.lAsVoid(f4, f5);
                     }
                  }
               }
            }
         }
      }

      private static float[] MAsFloatArray(float arg0, float arg1, int arg2, int arg3) {
         if (arg0 != arg1) {
            float f = (arg2 - arg0) / (arg1 - arg0);
            float f1 = (arg3 - arg0) / (arg1 - arg0);
            float f2 = Math.max(0.0F, Math.min(f, f1));
            float f3 = Math.min(1.0F, Math.max(f, f1));
            return f3 > f2 ? new float[]{f2, f3} : null;
         } else {
            return arg0 >= arg2 && arg0 <= arg3 ? new float[]{0.0F, 1.0F} : null;
         }
      }

      private boolean pAsBoolean(float arg1, float arg2) {
         float f = (1.0F - arg1) * (1.0F - arg2);
         float f1 = (1.0F - arg1) * arg2;
         float f2 = arg1 * arg2;
         float f3 = arg1 * (1.0F - arg2);
         return this.W.front(VAsFloat(this.Q, f, f1, f2, f3), VAsFloat(this.R, f, f1, f2, f3));
      }

      private void lAsVoid(float arg1, float arg2) {
         float f = (1.0F - arg1) * (1.0F - arg2);
         float f1 = (1.0F - arg1) * arg2;
         float f2 = arg1 * arg2;
         float f3 = arg1 * (1.0F - arg2);
         double[] adouble = this.W.forward(VAsFloat(this.Q, f, f1, f2, f3), VAsFloat(this.R, f, f1, f2, f3));
         this.j.method_22912((float)adouble[0], (float)adouble[1], VAsFloat(this.J, f, f1, f2, f3));
         if ((this.r & 1) != 0) {
            this.j.method_39415(this.pAsInt(f, f1, f2, f3));
         }

         if ((this.r & 2) != 0) {
            this.j.method_22913(VAsFloat(this.X, f, f1, f2, f3), VAsFloat(this.Z, f, f1, f2, f3));
         }

         if ((this.r & 4) != 0) {
            this.j.method_60796(Math.round(xAsFloat(this.U, f, f1, f2, f3)), Math.round(xAsFloat(this.k, f, f1, f2, f3)));
         }

         if ((this.r & 8) != 0) {
            this.j.method_22921(Math.round(xAsFloat(this.w, f, f1, f2, f3)), Math.round(xAsFloat(this.v, f, f1, f2, f3)));
         }

         if ((this.r & 16) != 0) {
            this.j.method_22914(this.h, this.K, this.E);
         }

         if ((this.r & 32) != 0) {
            this.j.method_75298(this.B);
         }

         if (this.S) {
            this.j.method_60796(this.p, this.a);
         }
      }

      private static float VAsFloat(float[] arg0, float arg1, float arg2, float arg3, float arg4) {
         return arg0[0] * arg1 + arg0[1] * arg2 + arg0[2] * arg3 + arg0[3] * arg4;
      }

      private static float xAsFloat(int[] arg0, float arg1, float arg2, float arg3, float arg4) {
         return arg0[0] * arg1 + arg0[1] * arg2 + arg0[2] * arg3 + arg0[3] * arg4;
      }

      private int pAsInt(float arg1, float arg2, float arg3, float arg4) {
         int i = 0;

         for (int j = 0; j < 32; j += 8) {
            float f = (this.u[0] >>> j & 0xFF) * arg1 + (this.u[1] >>> j & 0xFF) * arg2 + (this.u[2] >>> j & 0xFF) * arg3 + (this.u[3] >>> j & 0xFF) * arg4;
            i |= Math.clamp((long)Math.round(f), 0, 255) << j;
         }

         return i;
      }
   }

   public record Type_n(double pivotX, double pivotY, double targetX, double targetY, double scale, double sin, double cos, double focal) implements TypeSxt.Type_s {
      public static TypeSxt.Type_n ofAsXt_Type_n(double arg0, double arg2, double arg4, double arg6, double arg8, double arg10, double arg12) {
         return new TypeSxt.Type_n(arg0, arg2, arg4, arg6, arg8, Math.sin(arg10), Math.cos(arg10), arg12);
      }

      @Override
      public double[] forward(double arg1, double arg3) {
         double d0 = (arg1 - this.pivotX) * this.scale;
         double PDoubleOps = (arg3 - this.pivotY) * this.scale;
         double d2 = this.focal / Math.max(this.focal * 0.2, this.focal + d0 * this.sin);
         return new double[]{this.targetX + d0 * this.cos * d2, this.targetY + PDoubleOps * d2};
      }

      @Override
      public double[] inverse(double arg1, double arg3) {
         double d0 = arg1 - this.targetX;
         double PDoubleOps = arg3 - this.targetY;
         double d2 = this.focal * this.cos - d0 * this.sin;
         if (d2 <= this.focal * 0.001) {
            return new double[]{-10000.0, -10000.0};
         } else {
            double d3 = d0 * this.focal / d2;
            double VoidPredicate3 = this.focal / Math.max(this.focal * 0.2, this.focal + d3 * this.sin);
            return new double[]{this.pivotX + d3 / this.scale, this.pivotY + PDoubleOps / VoidPredicate3 / this.scale};
         }
      }

      @Override
      public double[] bounds(double arg1, double arg3, double arg5, double arg7) {
         double[] adouble = this.forward(arg1, arg3);
         double[] adouble1 = this.forward(arg1, arg7);
         double[] adouble2 = this.forward(arg5, arg7);
         double[] adouble3 = this.forward(arg5, arg3);
         return new double[]{
            Math.min(Math.min(adouble[0], adouble1[0]), Math.min(adouble2[0], adouble3[0])),
            Math.min(Math.min(adouble[1], adouble1[1]), Math.min(adouble2[1], adouble3[1])),
            Math.max(Math.max(adouble[0], adouble1[0]), Math.max(adouble2[0], adouble3[0])),
            Math.max(Math.max(adouble[1], adouble1[1]), Math.max(adouble2[1], adouble3[1]))
         };
      }
   }

   public interface Type_s {
      double[] forward(double arg1, double arg3);

      double[] inverse(double arg1, double arg3);

      double[] bounds(double arg1, double arg3, double arg5, double arg7);

      default boolean front(double arg1, double arg3) {
         return true;
      }

      default boolean clipsFlat() {
         return false;
      }

      default class_8030 mAsScreenRect(class_8030 arg1, int arg2, int arg3) {
         if (arg1 == null) {
            return null;
         } else {
            double[] adouble = this.bounds(arg1.method_49620(), arg1.method_49618(), arg1.method_49621(), arg1.method_49619());
            int i = TypeSxt.IntegerHelper(Math.floor(adouble[0]), arg2);
            int j = TypeSxt.IntegerHelper(Math.floor(adouble[1]), arg3);
            int k = TypeSxt.IntegerHelper(Math.ceil(adouble[2]), arg2);
            int l = TypeSxt.IntegerHelper(Math.ceil(adouble[3]), arg3);
            return k > i && l > j ? new class_8030(i, j, k - i, l - j) : TypeSxt.s;
         }
      }
   }
}

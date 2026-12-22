package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.util.SplittableRandom;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import org.joml.Matrix4f;

public final class ChinaHatFireRenderer {
   public static final int U = 288;
   static final double a = 120.0;
   static final double x = 90.0;
   public static final float Q = 0.24F;
   static final double s = 0.6;
   static final double R = 0.25;
   static final double L = 0.36;
   static final double F = 0.16;
   static final double k = 0.85;
   static final double H = 0.95;
   static final double r = 0.3;
   static final double n = 1.9;
   static final double g = 2.5;
   static final double C = 0.19;
   static final double S = 0.11;
   static final double I = 0.09;
   static final double d = 0.05;
   static final double y = 0.09;
   public static final double P = 1.8;
   public static final double T = 1.4;
   static final double t = 0.5;
   private final double[] X = new double[288];
   private final double[] e = new double[288];
   private final double[] V = new double[288];
   private final double[] c = new double[288];
   private final double[] D = new double[288];
   private final double[] z = new double[288];
   private final float[] Y = new float[288];
   private final float[] B = new float[288];
   private final float[] N = new float[288];
   private final float[] h = new float[288];
   private final float[] m = new float[288];
   private final float[] W = new float[288];
   private final boolean[] Z = new boolean[288];
   private final SplittableRandom v;
   private int J;
   private double E = 0.0 / 0.0;
   private double O;
   private double A;
   private double i;
   private double K;
   private double o;
   private double b;
   private double p;
   private double u;
   public final Matrix4f M = new Matrix4f();
   public long q = -1L;

   public ChinaHatFireRenderer(long arg1) {
      this.v = new SplittableRandom(arg1);
   }

   public int aAsInt() {
      return this.J;
   }

   public void gAsVoid() {
      this.J = 0;
      this.E = 0.0 / 0.0;
      this.O = this.A = this.b = this.p = this.u = 0.0;
   }

   public static double NAsDouble(double arg0, double arg2) {
      double d0 = 0.7224999999999999;
      double PDoubleOps = 1.15;
      return (PDoubleOps * d0 + 0.95 * d0 * d0) * arg2 * arg0 + 0.1368 * arg0;
   }

   public void IAsVoid(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, double arg13, double arg15, double arg17) {
      double d0 = arg1 - this.E;
      double PDoubleOps = (arg3 - this.i) * (arg3 - this.i) + (arg5 - this.K) * (arg5 - this.K) + (arg7 - this.o) * (arg7 - this.o);
      if (!(d0 >= 0.0) || d0 > 0.25 || PDoubleOps > 4.0) {
         this.gAsVoid();
         this.E = arg1;
         this.i = arg3;
         this.K = arg5;
         this.o = arg7;
      } else if (d0 != 0.0) {
         float f = (float)d0;
         double d2 = 1.0 - Math.exp(-d0 * 12.0);
         this.b = this.b + ((arg3 - this.i) / d0 - this.b) * d2;
         this.p = this.p + ((arg5 - this.K) / d0 - this.p) * d2;
         this.u = this.u + ((arg7 - this.o) / d0 - this.u) * d2;
         double d3 = Math.exp(-2.5 * d0);
         int i = 0;

         while (i < this.J) {
            this.Y[i] = this.Y[i] + f;
            if (this.Y[i] >= this.B[i]) {
               this.kAsVoid(i);
            } else {
               double VoidPredicate3 = (this.Z[i] ? 2.5 : 1.9) * arg17 * arg15 * d0;
               double Obf_37bd83b7 = this.c[i] * arg9 + this.D[i] * arg11 + this.z[i] * arg13 + VoidPredicate3;
               this.c[i] = (this.c[i] - arg9 * (Obf_37bd83b7 - VoidPredicate3)) * d3 + arg9 * Obf_37bd83b7;
               this.D[i] = (this.D[i] - arg11 * (Obf_37bd83b7 - VoidPredicate3)) * d3 + arg11 * Obf_37bd83b7;
               this.z[i] = (this.z[i] - arg13 * (Obf_37bd83b7 - VoidPredicate3)) * d3 + arg13 * Obf_37bd83b7;
               this.X[i] = this.X[i] + this.c[i] * d0;
               this.e[i] = this.e[i] + this.D[i] * d0;
               this.V[i] = this.V[i] + this.z[i] * d0;
               this.h[i] = this.h[i] + this.m[i] * f;
               i++;
            }
         }

         double d20 = Math.abs(arg11) < 0.9 ? 0.0 : 1.0;
         double d21 = Math.abs(arg11) < 0.9 ? 1.0 : 0.0;
         double d6 = d21 * arg13 - 0.0 * arg11;
         double Obf_e9a65e8b = 0.0 * arg9 - d20 * arg13;
         double d8 = d20 * arg11 - d21 * arg9;
         double d9 = Math.sqrt(d6 * d6 + Obf_e9a65e8b * Obf_e9a65e8b + d8 * d8);
         d6 /= d9;
         Obf_e9a65e8b /= d9;
         d8 /= d9;
         double d10 = arg11 * d8 - arg13 * Obf_e9a65e8b;
         double d11 = arg13 * d6 - arg9 * d8;
         double d12 = arg9 * Obf_e9a65e8b - arg11 * d6;
         this.O += 120.0 * d0;
         this.A += 90.0 * d0;

         while (this.O >= 1.0 || this.A >= 1.0) {
            int j = this.A >= this.O ? 1 : 0;
            if (j != 0) {
               this.A--;
            } else {
               this.O--;
            }

            if (this.J != 288) {
               double d13 = this.v.nextDouble();
               double d14 = (j != 0 ? 0.05 : 0.09) * arg15 * Math.sqrt(this.v.nextDouble());
               double d15 = this.v.nextDouble() * 3.141592653589793 * 2.0;
               double d16 = Math.cos(d15);
               double d17 = Math.sin(d15);
               double d18 = ((j != 0 ? 0.95 : 0.85) + this.v.nextDouble() * 0.3) * arg17 * arg15;
               double d19 = 0.09 * arg15 * this.v.nextDouble();
               int k = this.J++;
               this.Z[k] = j != 0;
               this.X[k] = this.i + (arg3 - this.i) * d13 + (d6 * d16 + d10 * d17) * d14;
               this.e[k] = this.K + (arg5 - this.K) * d13 + (Obf_e9a65e8b * d16 + d11 * d17) * d14;
               this.V[k] = this.o + (arg7 - this.o) * d13 + (d8 * d16 + d12 * d17) * d14;
               this.c[k] = arg9 * d18 + (d6 * d16 + d10 * d17) * d19 + this.b * 0.5;
               this.D[k] = arg11 * d18 + (Obf_e9a65e8b * d16 + d11 * d17) * d19 + this.p * 0.5;
               this.z[k] = arg13 * d18 + (d8 * d16 + d12 * d17) * d19 + this.u * 0.5;
               this.B[k] = (float)(j != 0 ? 0.36 + this.v.nextDouble() * 0.16 : 0.6 + this.v.nextDouble() * 0.25);
               this.Y[k] = (float)((1.0 - d13) * d0);
               this.N[k] = (float)((j != 0 ? 0.11 : 0.19) * arg15 * (0.8 + this.v.nextDouble() * 0.4));
               this.h[k] = (float)((this.v.nextDouble() - 0.5) * 0.5);
               this.m[k] = (float)((this.v.nextDouble() - 0.5) * 1.2);
               this.W[k] = (float)this.v.nextDouble();
            }
         }

         this.E = arg1;
         this.i = arg3;
         this.K = arg5;
         this.o = arg7;
      }
   }

   private void kAsVoid(int arg1) {
      int i = --this.J;
      this.X[arg1] = this.X[i];
      this.e[arg1] = this.e[i];
      this.V[arg1] = this.V[i];
      this.c[arg1] = this.c[i];
      this.D[arg1] = this.D[i];
      this.z[arg1] = this.z[i];
      this.Y[arg1] = this.Y[i];
      this.B[arg1] = this.B[i];
      this.N[arg1] = this.N[i];
      this.h[arg1] = this.h[i];
      this.m[arg1] = this.m[i];
      this.W[arg1] = this.W[i];
      this.Z[arg1] = this.Z[i];
   }

   public void RAsVoid(ChinaHatFireRenderer.Type_v arg1, int arg2, int arg3, double arg4) {
      int i = Obf_fb0f88b2.xAsInt(arg2, -13631488, 0.3);
      int j = Obf_fb0f88b2.xAsInt(arg3, -1, 0.35);

      for (int k = 0; k < 2; k++) {
         for (int l = 0; l < this.J; l++) {
            if (this.Z[l] == (k == 1)) {
               double d0 = Math.clamp(this.Y[l] / this.B[l], 0.0F, 1.0F);
               double PDoubleOps;
               double d2;
               int i1;
               if (this.Z[l]) {
                  PDoubleOps = 1.0 - 0.55 * d0;
                  d2 = FAsDouble(d0, 0.18) * (1.0 - d0) * 0.9;
                  i1 = Obf_fb0f88b2.xAsInt(j, arg3, d0);
               } else {
                  PDoubleOps = d0 < 0.15 ? 0.55 + 0.45 * d0 / 0.15 : 1.0 - 0.6 * (d0 - 0.15) / 0.85;
                  d2 = FAsDouble(d0, 0.22) * (1.0 - d0) * 0.62;
                  i1 = d0 < 0.4 ? Obf_fb0f88b2.xAsInt(arg3, arg2, d0 / 0.4) : Obf_fb0f88b2.xAsInt(arg2, i, (d0 - 0.4) / 0.6);
               }

               int j1 = (int)Math.round(Math.clamp(d2 * arg4, 0.0, 1.0) * 255.0);
               if (j1 != 0) {
                  arg1.GenericVoidOps(this.X[l], this.e[l], this.V[l], this.N[l] * PDoubleOps, this.Z[l] ? 1.4 : 1.8, this.h[l], j1 << 24 | i1 & 16777215);
               }
            }
         }
      }
   }

   static double FAsDouble(double arg0, double arg2) {
      double d0 = Math.clamp(arg0 / arg2, 0.0, 1.0);
      return d0 * d0 * (3.0 - 2.0 * d0);
   }

   public static class_1921 UAsRenderLayer() {
      if (ChinaHatFireRenderer.Type_b.z != BloomQuality.J) {
         WorldLabelLayout.DAsVoid(ChinaHatFireRenderer.Type_b.V);
         ChinaHatFireRenderer.Type_b.z = BloomQuality.J;
      }

      return ChinaHatFireRenderer.Type_b.Q;
   }

   private static final class Type_b {
      static final RenderPipeline V = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
         .withLocation(class_2960.method_60655("lunexsolutions", "china_hat_fire"))
         .withFragmentShader(class_2960.method_60655("lunexsolutions", "particle/sprite"))
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withCull(false)
         .build();
      static final class_1921 Q = class_1921.method_75940(
         "lunex_china_hat_fire",
         class_12247.method_75927(V).method_75934("Sampler0", class_2960.method_60655("lunexsolutions", "textures/particles/flame.png")).method_75938()
      );
      private static long z = -1L;
   }

   @FunctionalInterface
   public interface Type_v {
      void GenericVoidOps(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, int arg13);
   }
}

package com.larpclient;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4604;

public final class TrailParticleHelper {
   private final ParticleEmitterEngine e = new ParticleEmitterEngine();
   private final RibbonTrailEngine m = new RibbonTrailEngine();
   private final Random k = new Random();
   private final class_243[] C = new class_243[32];
   private final class_243[] r = new class_243[32];
   private final class_243[] X = new class_243[32];
   private final class_243[] J = new class_243[32];
   private final double[] M = new double[32];
   private final double[] p = new double[32];
   private final double[] i = new double[32];
   private final int[] n = new int[32];
   private final TrailParticleHelper.Type_u[] O = new TrailParticleHelper.Type_u[32];
   private int L;
   private boolean T;
   private final BlendMode K = new BlendMode();
   private class_243 B;
   private TrailParticleHelper.Type_d u;
   private double P;
   private int a;

   public TrailParticleHelper() {
      this.e.B = 1536;
      this.m.x = true;
      this.K.O = 1536;
      this.K.K = 4;
      this.K.a = this.K.D = this.K.b = 0.0;
      this.K.t = NoiseOscillator.Type_r.FADE_IN_OUT;
      this.K.o = NoiseOscillator.Type_z.PULSE;
   }

   public void eAsVoid() {
      this.e.JAsVoid();
      this.m.FAsVoid();
      Arrays.fill(this.C, null);
      Arrays.fill(this.r, null);
      Arrays.fill(this.X, null);
      Arrays.fill(this.J, null);
      Arrays.fill(this.M, 0.0);
      Arrays.fill(this.p, 0.0);
      Arrays.fill(this.i, 0.0);
      Arrays.fill(this.n, 0);
      Arrays.fill(this.O, null);
      this.L = 0;
      this.T = false;
      this.P = 0.0;
      this.a = 0;
      this.B = null;
      this.u = null;
   }

   private class_243 PAsVec3d(class_243 arg1, TrailParticleHelper.Type_d arg2) {
      return iAsVec3d(arg1, arg2.radius, arg2.height, this.k);
   }

   public static class_243 iAsVec3d(class_243 arg0, double arg1, double arg3, Random arg5) {
      double d0 = arg5.nextDouble() * 3.141592653589793 * 2.0;
      double d1 = Math.sqrt(0.04 + arg5.nextDouble() * 0.96) * arg1;
      return arg0.method_1031(Math.cos(d0) * d1, (arg5.nextDouble() - 0.5) * arg3, Math.sin(d0) * d1);
   }

   public void GAsVoid(class_243 arg1, TrailParticleHelper.Type_d arg2) {
      if (this.B != null
         && (
            arg1.method_1025(this.B) > 4096.0
               || this.u.sparkles != arg2.sparkles
               || this.u.comets != arg2.comets
               || this.u.radius != arg2.radius
               || this.u.height != arg2.height
               || this.u.cometCount != arg2.cometCount
               || this.u.maximum != arg2.maximum
               || this.u.verticalTravel != arg2.verticalTravel
               || this.u.sidewaysTravel != arg2.sidewaysTravel
               || this.u.motionPeriod != arg2.motionPeriod
         )) {
         this.eAsVoid();
      }

      int i = this.B == null ? 1 : 0;
      this.B = arg1;
      this.u = arg2;
      this.a++;
      int j = arg2.comets ? Math.clamp((long)arg2.cometCount, 0, this.C.length) : 0;
      this.e.B = Math.clamp((long)arg2.maximum, 128, 2048) - j;
      this.e.IAsVoid(arg2.speed);
      this.m.DAsVoid();
      this.K.I = ColorMath.XAsInt(arg2.color, arg2.opacity);
      this.K.A = ColorMath.XAsInt(arg2.tailColor, arg2.opacity * 0.35);
      this.K.i = arg2.bloom;
      this.K.d = arg2.radius * 2.0 + arg2.height + 8.0;
      if (arg2.sparkles) {
         int k = this.e.B - j * 3;
         this.K.O = 2048;
         this.P = this.P + arg2.rate * 0.05;
         int l = (int)this.P + (i != 0 ? (int)Math.min((double)k, arg2.rate * arg2.lifetime * 0.825) : 0);
         this.P = this.P - (int)this.P;
         this.K.x = arg2.lifetime * 0.65;
         this.K.v = arg2.lifetime;
         this.K.g = arg2.size * 0.6;
         this.K.R = arg2.size;
         this.K.t = NoiseOscillator.Type_r.FADE_IN_OUT;
         this.K.o = NoiseOscillator.Type_z.PULSE;
         this.K.w = this.K.L = 0.0;
         this.K.C = arg2.verticalTravel * 0.5;
         this.K.r = arg2.sidewaysTravel * 0.5;
         this.K.S = arg2.motionPeriod;
         this.K.M = 1;
         int i1 = Math.max(0, k - this.e.UAsInt());

         for (int j1 = 0; j1 < Math.min(i1, l); j1++) {
            this.K.q = (this.a + j1) % 3 == 0 ? ParticleEmitterEngine.Type_a.Star : ParticleEmitterEngine.Type_a.Glow;
            this.e.pAsVoid(this.PAsVec3d(arg1, arg2), this.K);
         }
      }

      for (int k1 = 0; k1 < this.C.length; k1++) {
         if (k1 >= j) {
            this.C[k1] = this.X[k1] = this.J[k1] = null;
            this.m.tAsVoid(k1);
         } else {
            if (this.C[k1] != null
               && !(Math.hypot(this.X[k1].field_1352 - arg1.field_1352, this.X[k1].field_1350 - arg1.field_1350) > arg2.radius * 1.4)
               && !(Math.abs(this.X[k1].field_1351 - arg1.field_1351) > arg2.height * 0.7)
               && !(this.M[k1] > 12.0)) {
               this.J[k1] = this.C[k1];
            } else {
               this.m.tAsVoid(k1);
               this.X[k1] = this.PAsVec3d(arg1, arg2);
               double d0 = this.k.nextDouble() * 3.141592653589793 * 2.0;
               this.r[k1] = new class_243(Math.cos(d0), (this.k.nextDouble() - 0.5) * 0.4, Math.sin(d0));
               this.M[k1] = 0.0;
               this.n[k1] = 0;
               this.J[k1] = null;
               this.p[k1] = this.k.nextDouble() * 3.141592653589793 * 2.0;
            }

            this.n[k1]++;
            if (arg2.speed > 0.0) {
               this.M[k1] = this.M[k1] + 0.05;
            }

            this.p[k1] = this.p[k1] + 0.05 * arg2.speed * 3.141592653589793 * 2.0 / arg2.motionPeriod;
            this.X[k1] = this.X[k1].method_1019(this.r[k1].method_1021(arg2.speed * 0.01));
            double d1 = this.p[k1];
            this.C[k1] = this.X[k1]
               .method_1031(
                  Math.sin(d1 * 0.83) * arg2.sidewaysTravel * 0.5, Math.sin(d1) * arg2.verticalTravel * 0.5, Math.cos(d1 * 0.67) * arg2.sidewaysTravel * 0.5
               );
            double d2 = this.i[k1] = UAsDouble(this.n[k1] * 0.05, this.M[k1], this.X[k1], arg1, arg2);
            RibbonTrailEngine.Type_f ribbontrailengine$type_f = new RibbonTrailEngine.Type_f(
               arg2.trailLength,
               arg2.trailWidth,
               ColorMath.XAsInt(arg2.color, arg2.opacity * d2),
               ColorMath.XAsInt(arg2.tailColor, arg2.opacity * 0.3 * d2),
               arg2.bloom,
               true,
               BlendMode.Type_g.ADDITIVE,
               RibbonTrailEngine.Type_b.HEAD_HEAVY,
               NoiseOscillator.Type_r.LINEAR
            );
            this.m.CAsVoid(k1, this.C[k1], ribbontrailengine$type_f);
            this.K.q = ParticleEmitterEngine.Type_a.Glow;
            this.K.O = 2048;
            this.K.M = 1;
            this.K.x = this.K.v = 0.15;
            this.K.g = this.K.R = arg2.size * 1.6;
            this.K.t = NoiseOscillator.Type_r.LINEAR;
            this.K.o = NoiseOscillator.Type_z.SHRINK;
            this.K.I = ColorMath.XAsInt(arg2.color, arg2.opacity * d2);
            this.K.A = ColorMath.XAsInt(arg2.tailColor, arg2.opacity * 0.35 * d2);
            this.K.w = this.K.L = 0.0;
            this.K.C = this.K.r = 0.0;
            this.e.pAsVoid(this.C[k1], this.K);
         }
      }
   }

   public void BAsVoid(class_243 arg1, float arg2, class_4604 arg3) {
      this.e.fAsVoid(arg1, arg2, arg3);
      this.m.TAsVoid(arg1, arg2);
      this.L = 0;
      this.T = false;
      if (this.u != null) {
         double d0 = this.u.radius * 2.0 + this.u.height + 8.0;

         for (int i = 0; i < this.C.length; i++) {
            if (this.C[i] != null) {
               class_243 class_243 = this.J[i] == null ? this.C[i] : this.J[i].method_35590(this.C[i], arg2);
               if (!(class_243.method_1025(arg1) > d0 * d0)) {
                  double d1 = this.u.size * 0.65;
                  if (arg3 == null
                     || arg3.method_23093(
                        new class_238(
                           class_243.field_1352 - d1,
                           class_243.field_1351 - d1,
                           class_243.field_1350 - d1,
                           class_243.field_1352 + d1,
                           class_243.field_1351 + d1,
                           class_243.field_1350 + d1
                        )
                     )) {
                     int j = ColorMath.XAsInt(this.u.color, this.u.opacity * this.i[i]);
                     j = ColorMath.xAsInt(j, j & 0xFF000000 | 16777215, 0.7);
                     if (j >>> 24 != 0) {
                        this.O[this.L++] = new TrailParticleHelper.Type_u(class_243, d1, j);
                     }
                  }
               }
            }
         }

         this.T = this.L > 0 && this.u.bloom;
      }
   }

   public boolean qAsBoolean() {
      return this.e.yAsBoolean() || this.m.lAsBoolean() || this.T;
   }

   public boolean vAsBoolean() {
      return this.e.oAsBoolean();
   }

   public int gAsInt() {
      return this.e.UAsInt() + this.cAsInt();
   }

   public int cAsInt() {
      int i = 0;

      for (class_243 class_243 : this.C) {
         if (class_243 != null) {
            i++;
         }
      }

      return i;
   }

   public int aAsInt() {
      return this.m.rAsInt();
   }

   public class_243 ZAsVec3d(int arg1) {
      return this.C[arg1];
   }

   public class_243 lAsVec3d(int arg1) {
      return this.O[arg1].position;
   }

   public int vAsInt() {
      return this.L;
   }

   public double qAsDouble(int arg1) {
      return this.i[arg1];
   }

   public void AAsVoid(EffectGeometryRenderer arg1, class_243 arg2, float arg3, boolean arg4) {
      this.e.MAsVoid(arg1, arg2, arg3, arg4);
      this.m.RAsVoid(arg1, arg3, arg4);
      if (!arg4 || this.T) {
         arg1.blend(BlendMode.Type_g.ADDITIVE);

         for (int i = 0; i < this.L; i++) {
            TrailParticleHelper.Type_u b9$type_u = this.O[i];
            arg1.cAsVoid(
               b9$type_u.position.field_1352,
               b9$type_u.position.field_1351,
               b9$type_u.position.field_1350,
               b9$type_u.size,
               0.0,
               b9$type_u.color,
               ParticleEmitterEngine.Type_a.Circle,
               0.0,
               0.0,
               0.0
            );
         }

         arg1.blend(BlendMode.Type_g.ALPHA);
      }
   }

   private static double UAsDouble(double arg0, double arg2, class_243 arg4, class_243 arg5, TrailParticleHelper.Type_d arg6) {
      double d0 = Math.hypot(arg4.field_1352 - arg5.field_1352, arg4.field_1350 - arg5.field_1350);
      double d1 = Math.abs(arg4.field_1351 - arg5.field_1351);
      return NoiseOscillator.RAsDouble(arg0 / 0.15)
         * NoiseOscillator.RAsDouble((12.0 - arg2) / 0.35)
         * NoiseOscillator.RAsDouble((arg6.radius * 1.4 - d0) / (arg6.radius * 0.15))
         * NoiseOscillator.RAsDouble((arg6.height * 0.7 - d1) / (arg6.height * 0.1));
   }

   public record Type_d(
      boolean sparkles,
      boolean comets,
      double radius,
      double height,
      double rate,
      double lifetime,
      double speed,
      double size,
      int cometCount,
      double trailLength,
      double trailWidth,
      int color,
      int tailColor,
      double opacity,
      boolean bloom,
      double verticalTravel,
      double sidewaysTravel,
      double motionPeriod,
      int maximum
   ) {
   }

   private record Type_u(class_243 position, double size, int color) {
   }
}

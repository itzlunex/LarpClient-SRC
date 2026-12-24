package com.larpclient;

import net.minecraft.class_12075;
import net.minecraft.class_243;

public final class WorldGeometryHelper {
   public static final int V = 128;
   private final ParticleEmitterEngine k = new ParticleEmitterEngine();
   private final BlendMode W = new BlendMode();

   public WorldGeometryHelper() {
      this.k.B = 128;
      this.W.O = 2048;
   }

   public void VAsVoid(class_243 arg1, class_243 arg2, CinematicQuality arg3) {
      this.k.B = Math.min(128, ScreenInputHelper.jAsInt(128));
      this.W.M = arg3 == CinematicQuality.SUBTLE ? 3 : 5;
      this.W.q = ParticleEmitterEngine.Type_a.Streak;
      this.W.j = BlendMode.Type_g.ALPHA;
      this.W.t = NoiseOscillator.Type_r.SMOOTH;
      this.W.o = NoiseOscillator.Type_z.SHRINK;
      this.W.I = ColorMath.XAsInt(-7026494, 0.75 * arg3.n);
      this.W.A = ColorMath.XAsInt(-15260879, 0.05);
      this.W.x = arg3.l * 0.7;
      this.W.v = arg3.l;
      this.W.g = 0.025;
      this.W.R = 0.055;
      this.W.w = 0.45;
      this.W.Q = 0.6;
      this.W.b = 0.3;
      this.W.a = 0.1;
      this.W.D = 1.5;
      this.W.L = 0.08;
      this.W.Z = arg2.field_1352 * 0.25;
      this.W.e = arg2.field_1351 * 0.15;
      this.W.P = arg2.field_1350 * 0.25;
      this.W.C = 0.0;
      this.W.r = 0.04;
      this.W.S = 1.0;
      this.W.d = 40.0;
      this.W.i = arg3.dAsBoolean();
      this.k.pAsVoid(arg1, this.W);
      this.W.M = 2;
      this.W.q = ParticleEmitterEngine.Type_a.Spark;
      this.W.I = ColorMath.XAsInt(-3046331, 0.7 * arg3.n);
      this.W.A = ColorMath.XAsInt(-6540233, 0.1);
      this.W.g = 0.018;
      this.W.R = 0.03;
      this.W.x = 0.14;
      this.W.v = 0.24;
      this.W.w = 0.65;
      this.k.pAsVoid(arg1, this.W);
      this.W.M = 1;
      this.W.q = ParticleEmitterEngine.Type_a.Ring;
      this.W.I = ColorMath.XAsInt(-7026494, 0.2 * arg3.n);
      this.W.A = ColorMath.XAsInt(-7026494, 0.0);
      this.W.x = this.W.v = arg3.l * 0.8;
      this.W.g = this.W.R = 0.08;
      this.W.p = 0.32;
      this.W.n = 0.012;
      this.W.y = arg2.method_1027() < 1.0E-8 ? new class_243(0.0, 1.0, 0.0) : arg2;
      this.W.w = this.W.b = this.W.a = this.W.Z = this.W.e = this.W.P = 0.0;
      this.W.L = this.W.r = 0.0;
      this.W.i = false;
      this.k.pAsVoid(arg1, this.W);
   }

   public void EAsVoid() {
      int i = ScreenInputHelper.jAsInt(128);
      if (this.k.UAsInt() > i) {
         this.k.JAsVoid();
      }

      this.k.B = i;
      this.k.IAsVoid(1.0);
   }

   public void RAsVoid(float arg1, class_12075 arg2) {
      this.k.fAsVoid(arg2.field_63078, arg1, RenderContext.BAsFrustum());
   }

   public void oAsVoid(EffectGeometryRenderer arg1, boolean arg2) {
      this.k.MAsVoid(arg1, class_243.field_1353, 0.0F, arg2);
   }

   public boolean SAsBoolean() {
      return this.k.yAsBoolean();
   }

   public boolean gAsBoolean() {
      return this.k.oAsBoolean();
   }

   public int HAsInt() {
      return this.k.UAsInt();
   }

   public void yAsVoid() {
      this.k.JAsVoid();
   }
}

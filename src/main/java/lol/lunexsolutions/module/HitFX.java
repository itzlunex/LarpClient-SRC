package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ParticleEmitterEngine;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.WorldColorPostEffect;
import lol.lunexsolutions.RDoubleOps;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.BlockRaycastHelper;
import lol.lunexsolutions.ParticleEmitterConfig;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_746;

public final class HitFX extends Module {
   private static HitFX g;
   private final ModeSetting P = this.addSetting(
      new ModeSetting(
         "Preset", "Choose a complete impact style; its behavior is explained below", "Clean", "Clean", "Energy", "Spark", "Petal", "Heavy", "Cash", "Bloom"
      )
   );
   private final BooleanSetting T = this.addSetting(new BooleanSetting("Screen Impact", "Brief subtle exposure and edge pulse", false));
   private final NumberSetting f = this.addSetting(new NumberSetting("Ring Thickness", "Shockwave width", 0.045, 0.01, 0.2, 0.005));
   private class_243 o = class_243.field_1353;
   private final ParticleEmitterConfig X = new ParticleEmitterConfig();
   private final ModeSetting H = this.addSetting(
      new ModeSetting(
         "Particle Type",
         "Accent shape for Clean; the other presets choose their own shapes",
         "Star",
         "Spark",
         "Glow",
         "Circle",
         "Star",
         "Triangle",
         "Streak",
         "Textured"
      )
   );
   private final NumberSetting Z = this.addSetting(
      new NumberSetting("Amount", "Burst density: higher values emit more particles in every layer", 18.0, 1.0, 100.0, 1.0)
   );
   private final NumberSetting t = this.addSetting(new NumberSetting("Size", "World-space particle size", 0.08, 0.02, 0.3, 0.01));
   private final NumberSetting B = this.addSetting(new NumberSetting("Lifetime", "Seconds", 0.8, 0.2, 4.0, 0.1));
   private final NumberSetting C = this.addSetting(
      new NumberSetting("Maximum", "HitFX particle limit; raise only if repeated bursts reach the limit", 1000.0, 100.0, 2000.0, 100.0)
   );
   private final NumberSetting w = this.addSetting(new NumberSetting("Distance", "Render distance", 64.0, 8.0, 128.0, 8.0));
   private final BooleanSetting s = this.addSetting(new BooleanSetting("Theme Colors", "Use the current theme palette", true));
   private final ColorSetting G = this.addSetting(new ColorSetting("Color", "Start color", AutoCloseableResource.w));
   private final ColorSetting E = this.addSetting(new ColorSetting("Gradient", "End color", AutoCloseableResource.Q));
   private final BooleanSetting A = this.addSetting(new BooleanSetting("Bloom", "Submit glow mask", true));
   private final BooleanSetting N = this.addSetting(new BooleanSetting("Particles", "Emit particles", true));
   private final BooleanSetting R = this.addSetting(new BooleanSetting("Hit Rings", "Expanding surface or airborne impact rings", true));
   private final NumberSetting M = this.addSetting(new NumberSetting("Ring Size", "Final radius", 0.8, 0.2, 2.0, 0.1));
   private final NumberSetting U = this.addSetting(new NumberSetting("Ring Speed", "Expansion multiplier", 1.0, 0.5, 3.0, 0.1));
   private final BooleanSetting d = this.addSetting(new BooleanSetting("Entity Hit Color", "Tint hurt entity models", false));
   private final BooleanSetting O = this.addSetting(new BooleanSetting("Hit Trails", "Additional streaks on impact", true));
   private final NumberSetting a = this.addSetting(new NumberSetting("Ring Fade", "Ring lifetime in seconds", 0.7, 0.2, 3.0, 0.1));
   private final NumberSetting q = this.addSetting(fAsNumberSetting("Bloom Count", "Soft sprites per impact", 15.0, 3.0, 30.0, 1.0));
   private final NumberSetting y = this.addSetting(fAsNumberSetting("Bloom Size", "Full sprite width in blocks", 0.25, 0.05, 0.5, 0.01));
   private final NumberSetting z = this.addSetting(fAsNumberSetting("Bloom Lifetime", "Seconds before the sprites expire", 1.5, 0.5, 3.0, 0.1));
   private final NumberSetting x = this.addSetting(fAsNumberSetting("Bloom Spread", "Initial travel in blocks per tick", 0.08, 0.02, 0.15, 0.01));
   private final NumberSetting L = this.addSetting(fAsNumberSetting("Bloom Gravity", "Downward acceleration per tick", 0.015, 0.005, 0.03, 0.001));
   private final NumberSetting I = this.addSetting(fAsNumberSetting("Bloom Fade Speed", "Higher values fade faster", 1.0, 0.3, 2.0, 0.1));
   private final BooleanSetting m = this.addSetting(new BooleanSetting("Bloom Color Animation", "Cycle each sprite through rainbow colors", false));
   private Object e;
   private Object v;
   private int l = -1;

   public boolean vAsBoolean() {
      return this.isOperational() && this.d.getValue();
   }

   public int lAsInt() {
      return this.s.getValue() ? AutoCloseableResource.w : this.G.getValue();
   }

   private int uAsInt() {
      return this.s.getValue() ? AutoCloseableResource.Q : this.E.getValue();
   }

   private static NumberSetting fAsNumberSetting(String arg0, String arg1, double arg2, double arg4, double arg6, double arg8) {
      return new NumberSetting(arg0, arg1, arg2, arg4, arg6, arg8) {
         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, arg8 >= 1.0 ? "%.0f" : (arg8 >= 0.1 ? "%.1f" : (arg8 >= 0.01 ? "%.2f" : "%.3f")), this.getValue());
         }
      };
   }

   public HitFX() {
      super("HitFX", "Add particles and rings to hits", Category.VISUALS, -1);
      g = this;

      for (Setting setting : new Setting[]{this.M, this.U, this.a, this.f}) {
         setting.visibleWhen(() -> this.R.getValue());
      }

      this.H.visibleWhen(() -> this.N.getValue() && this.P.pAsBoolean("Clean"));

      for (Setting setting1 : new Setting[]{this.Z, this.t, this.B, this.O}) {
         setting1.visibleWhen(() -> this.N.getValue() && !this.P.pAsBoolean("Bloom"));
      }

      for (Setting setting2 : new Setting[]{this.q, this.y, this.z, this.x, this.L, this.I, this.m}) {
         setting2.visibleWhen(() -> this.N.getValue() && this.P.pAsBoolean("Bloom"));
      }

      this.G.visibleWhen(() -> !this.s.getValue());
      this.E.visibleWhen(() -> !this.s.getValue() && (this.R.getValue() || this.N.getValue() && !this.P.pAsBoolean("Bloom")));
      this.m.visibleWhen(() -> !this.s.getValue() && this.N.getValue() && this.P.pAsBoolean("Bloom"));
      this.s.onChanged(arg0 -> ClientLog.GenericVoidOps("HitFX", "Theme colors: {}", arg0));
      this.P.onChanged(arg0 -> ClientLog.GenericVoidOps("HitFX", "Preset changed: {}", arg0));
   }

   public Setting<?> tAsSetting() {
      return this.N;
   }

   public static HitFX tAsHitFX() {
      return g;
   }

   public Setting<?> rAsSetting() {
      return this.P;
   }

   public List<Setting<?>> AAsList() {
      return List.of(this.P, this.N, this.H, this.Z, this.t, this.B, this.O, this.q, this.y, this.z);
   }

   public List<Setting<?>> RAsList() {
      return List.of(this.R, this.M, this.U);
   }

   public List<Setting<?>> tAsList() {
      return List.of(this.s, this.G, this.E, this.A, this.m);
   }

   public List<Setting<?>> eAsList() {
      return List.of(this.f, this.a, this.x, this.L, this.I, this.T, this.d, this.C, this.w);
   }

   public String xAsString() {
      String sx = this.P.getValue();

      return switch (sx) {
         case "Bloom" -> "Bloom: soft glowing sprites with tumbling drift, gravity and a smooth fade. Choose a fixed color or animated rainbow.";
         case "Energy" -> "Energy: bright energy flares, drifting light and a delayed second ring.";
         case "Spark" -> "Spark: a dense spray of narrow sparks and streaks that slow and fade around the hit.";
         case "Petal" -> "Petal: a cloud of gently turning petals with light sparks and a soft glow.";
         case "Cash" -> "Cash: tumbling $100 bills with printed fronts and backs, curved paper and a gentle falling flutter.";
         case "Heavy" -> "Heavy: chunky tumbling shards, stronger outward motion and a delayed second ring.";
         default -> "Clean: a full, balanced burst of colorful accents with light sparks. Particle Type changes its accent shape.";
      };
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.e = this.v = null;
         this.l = -1;
         ClientLog.GenericVoidOps(
            "HitFX", "Impact style={}; contact-local bursts, surface/airborne rings and tumbling Heavy shards; particle counts retained", this.P.getValue()
         );
      }
   }

   @Override
   public void onTick() {
      if (true) {
         if (this.isInGame() && ((this.P.pAsBoolean("Bloom")) != 0 ? 1 : 0) != 0) {
            class_746 class_746 = this.getPlayer();
            if (this.e != class_746 || this.v != getMc().field_1687) {
               this.e = class_746;
               this.v = getMc().field_1687;
               this.l = -1;
            }

            if (((class_746.field_6235) != (10) ? 1 : 0) == 0
               && ((class_746.field_6012) == (this.l) ? 1 : 0) == 0) {
               this.l = class_746.field_6012;
               this.dAsVoid(class_746);
            }
         } else {
            this.e = this.v = null;
            this.l = -1;
         }
      }
   }

   public void dAsVoid(class_1309 arg1) {
      if (this.isEnabled() && true && !Halloween.bAsBoolean()) {
         class_746 class_746 = this.getPlayer();
         class_243 class_243 = class_746 != null && class_746 != arg1 ? class_746.method_33571() : arg1.method_5829().method_1005();
         class_243 class_243x = class_746 != null && class_746 != arg1 ? class_746.method_5828(1.0F) : new class_243(0.0, 0.0, 1.0);
         lol.lunexsolutions.PetMeshLoader k = lol.lunexsolutions.PetMeshLoader.sample(
            arg1.method_5829(), class_243, class_243x, (arg0, var1x) -> BlockRaycastHelper.AAsLq_Type_l(getMc().field_1687, arg0, var1x)
         );
         this.RenderKStage(SharedRenderEffects.B, arg1.method_73189(), arg1.method_17681(), arg1.method_17682(), k);
      }
   }

   public void HAsVoid(ParticleEmitterEngine arg1, class_243 arg2, double arg3, double arg5, class_243 arg7) {
      if (this.isEnabled() && true) {
         this.RenderKStage(
            arg1,
            arg2,
            arg3,
            arg5,
            new lol.lunexsolutions.PetMeshLoader(arg2.method_1031(0.0, arg5 * 0.5, 0.0), arg7, arg2.method_1031(0.0, 0.035, 0.0), new class_243(0.0, 1.0, 0.0))
         );
      }
   }

   public void RenderKStage(ParticleEmitterEngine arg1, class_243 arg2, double arg3, double arg5, lol.lunexsolutions.PetMeshLoader arg7) {
      if (this.isEnabled() && true) {
         this.o = arg7.normal();
         this.X.O = this.C.getValue().intValue();
         this.X.d = this.w.getValue();
         class_243 class_243 = arg7.point();
         this.X.K = 1;
         this.X.B = ParticleEmitterConfig.Type_o.BOX;
         this.X.z = this.X.c = Math.max(0.08, arg3 * 0.45);
         this.X.s = Math.min(0.4, arg5 * 0.22);
         this.X.I = this.lAsInt();
         this.X.A = this.uAsInt();
         this.X.i = this.A.getValue();
         this.X.N = 0.0;
         this.X.E = ParticleEmitterConfig.Type_s.NONE;
         this.X.h = arg7.groundY();
         this.X.y = arg7.ringNormal();
         this.X.G = this.X.Y = false;
         this.X.l = 1.0;
         this.X.T = 0.0 / 0.0;
         double d0 = this.Z.getValue() / 18.0;
         double PDoubleOps = this.t.getValue() / 0.08;
         double d2 = this.B.getValue() / 0.8;
         boolean flag = this.P.pAsBoolean("Heavy");
         boolean flag1 = this.P.pAsBoolean("Petal");
         boolean flag2 = this.P.pAsBoolean("Energy");
         boolean flag3 = this.P.pAsBoolean("Spark");
         this.X.H = flag2 ? ParticleEmitterConfig.Type_i.HITFX : ParticleEmitterConfig.Type_i.ParticleEmitterConfig;
         if (this.N.getValue() && this.P.pAsBoolean("Bloom")) {
            this.X.H = ParticleEmitterConfig.Type_i.BLOOM;
            this.X.B = ParticleEmitterConfig.Type_o.POINT;
            this.X.q = ParticleEmitterEngine.Type_a.Glow;
            this.X.M = this.q.getValue().intValue();
            this.X.g = this.X.R = this.y.getValue() * 0.5;
            this.X.x = this.X.v = this.z.getValue();
            this.X.I = this.X.A = this.lAsInt();
            this.X.i = this.A.getValue();
            this.X.j = ParticleEmitterConfig.Type_g.ADDITIVE;
            this.X.w = this.x.getValue() * 20.0;
            this.X.Q = 1.0;
            this.X.b = 0.0;
            this.X.a = this.L.getValue() * 400.0;
            this.X.D = -Math.log(0.98) * 20.0;
            this.X.Z = this.X.e = this.X.P = 0.0;
            this.X.L = this.X.f = this.X.J = 0.0;
            this.X.G = true;
            this.X.Y = !this.s.getValue() && this.m.getValue();
            this.X.t = RDoubleOps.Type_r.LINEAR;
            this.X.l = this.I.getValue();
            this.X.o = RDoubleOps.Type_z.CONSTANT;
            this.X.T = Math.toRadians(20.0);
            this.X.V = Math.toRadians(80.0);
            arg1.pAsVoid(arg2.method_1031(0.0, arg5 * 0.5 + 0.1, 0.0), this.X);
         } else if (this.N.getValue() && this.P.pAsBoolean("Cash")) {
            this.tAsVoid(
               arg1, class_243, ParticleEmitterEngine.Type_a.Cash, 18.0 * d0, 0.17 * PDoubleOps, 0.25 * PDoubleOps, 0.9 * d2, 1.5 * d2, 1.25, 1.15, 0.22, ParticleEmitterConfig.Type_g.ALPHA
            );
         } else if (this.N.getValue()) {
            this.tAsVoid(
               arg1,
               class_243,
               ParticleEmitterEngine.Type_a.Glow,
               (flag2 ? 10 : (!flag3 && !flag1 ? 6 : 4)) * d0,
               0.065 * PDoubleOps,
               0.13 * PDoubleOps,
               0.3 * d2,
               0.6 * d2,
               0.35,
               0.05,
               0.35,
               ParticleEmitterConfig.Type_g.ADDITIVE
            );
            this.tAsVoid(
               arg1,
               class_243,
               ParticleEmitterEngine.Type_a.Spark,
               (flag1 ? 6 : (flag3 ? 36 : (flag ? 18 : (flag2 ? 12 : 8)))) * d0,
               0.018 * PDoubleOps,
               0.04 * PDoubleOps,
               0.28 * d2,
               0.55 * d2,
               flag ? 4.2 : 3.2,
               0.8,
               0.08,
               ParticleEmitterConfig.Type_g.ADDITIVE
            );
            this.tAsVoid(
               arg1,
               class_243,
               flag1
                  ? ParticleEmitterEngine.Type_a.Petal
                  : (
                     flag
                        ? ParticleEmitterEngine.Type_a.Shard
                        : (
                           flag2
                              ? ParticleEmitterEngine.Type_a.Diamond
                              : (flag3 ? ParticleEmitterEngine.Type_a.Streak : ParticleEmitterEngine.Type_a.valueOf(this.H.getValue()))
                        )
                  ),
               (flag1 ? 52 : (flag ? 38 : (flag2 ? 34 : (flag3 ? 14 : 36)))) * d0,
               (flag3 ? 0.025 : (flag ? 0.07 : 0.045)) * PDoubleOps,
               (flag3 ? 0.065 : (flag ? 0.14 : 0.09)) * PDoubleOps,
               (flag3 ? 0.35 : 0.65) * d2,
               (flag3 ? 0.7 : 1.2) * d2,
               flag1 ? 0.65 : (flag ? 1.8 : 1.1),
               flag1 ? 0.15 : (flag ? 1.5 : 0.45),
               flag1 ? 0.35 : (flag2 ? 0.4 : 0.1),
               ParticleEmitterConfig.Type_g.ALPHA
            );
         }

         if (this.N.getValue() && this.O.getValue() && !this.P.pAsBoolean("Bloom")) {
            this.tAsVoid(
               arg1, class_243, ParticleEmitterEngine.Type_a.Streak, 6.0 * d0, 0.025 * PDoubleOps, 0.055 * PDoubleOps, 0.25 * d2, 0.5 * d2, 3.0, 0.1, 0.0, ParticleEmitterConfig.Type_g.ADDITIVE
            );
         }

         if (this.R.getValue()) {
            this.X.G = this.X.Y = false;
            this.X.E = ParticleEmitterConfig.Type_s.NONE;
            this.X.N = 0.0;
            this.X.l = 1.0;
            this.X.T = 0.0 / 0.0;
            this.X.H = flag2 ? ParticleEmitterConfig.Type_i.HITFX : ParticleEmitterConfig.Type_i.ParticleEmitterConfig;
            this.X.I = this.lAsInt();
            this.X.A = this.uAsInt();
            this.X.i = this.A.getValue();
            this.X.B = ParticleEmitterConfig.Type_o.POINT;
            this.X.q = ParticleEmitterEngine.Type_a.Ring;
            this.X.M = 1;
            this.X.x = this.X.v = this.a.getValue();
            this.X.p = this.M.getValue() * this.U.getValue();
            this.X.n = this.f.getValue();
            this.X.j = ParticleEmitterConfig.Type_g.ADDITIVE;
            this.X.t = RDoubleOps.Type_r.QUICK_FADE;
            arg1.pAsVoid(arg7.ring(), this.X);
            if (flag || flag2) {
               this.X.N = 0.075;
               this.X.p *= 1.25;
               arg1.pAsVoid(arg7.ring().method_1019(arg7.ringNormal().method_1021(0.005)), this.X);
            }
         }

         if (this.T.getValue()) {
            WorldColorPostEffect.EmptyActionMarker(this.lAsInt());
         }
      }
   }

   private void tAsVoid(
      ParticleEmitterEngine arg1,
      class_243 arg2,
      ParticleEmitterEngine.Type_a arg3,
      double arg4,
      double arg6,
      double arg8,
      double arg10,
      double arg12,
      double arg14,
      double arg16,
      double arg18,
      ParticleEmitterConfig.Type_g arg20
   ) {
      int i = arg3 != ParticleEmitterEngine.Type_a.Spark && arg3 != ParticleEmitterEngine.Type_a.Streak ? 0 : 1;
      int j = arg3 == ParticleEmitterEngine.Type_a.Glow ? 1 : 0;
      this.X.E = arg3 == ParticleEmitterEngine.Type_a.Shard ? ParticleEmitterConfig.Type_s.BOUNCE : ParticleEmitterConfig.Type_s.NONE;
      this.X.N = j == 0 && i == 0 ? 0.025 : 0.0;
      this.X.B = j != 0 ? ParticleEmitterConfig.Type_o.BOX : ParticleEmitterConfig.Type_o.SPHERE;
      this.X.b = arg3 == ParticleEmitterEngine.Type_a.Cash ? 0.65 : (arg3 == ParticleEmitterEngine.Type_a.Petal ? 0.35 : 0.15);
      this.X.I = i != 0 ? Obf_fb0f88b2.xAsInt(this.lAsInt(), -1, 0.65) : Obf_fb0f88b2.Obf_fb0f88b2(this.lAsInt(), j != 0 ? 0.52 : 0.92);
      this.X.A = Obf_fb0f88b2.Obf_fb0f88b2(this.uAsInt(), j != 0 ? 0.16 : 0.65);
      if (arg3 == ParticleEmitterEngine.Type_a.Cash) {
         this.X.I = this.X.A = -1;
      }

      this.X.i = this.A.getValue() && arg20 == ParticleEmitterConfig.Type_g.ADDITIVE;
      this.X.Q = i != 0 ? 0.65 : 1.0;
      double d0 = arg3 != ParticleEmitterEngine.Type_a.Spark && arg3 != ParticleEmitterEngine.Type_a.Streak ? 0.0 : arg14 * 0.95;
      this.X.Z = this.o.field_1352 * d0;
      this.X.e = this.o.field_1351 * d0;
      this.X.P = this.o.field_1350 * d0;
      this.X.q = arg3;
      this.X.M = (int)Math.round(arg4);
      this.X.g = arg6;
      this.X.R = arg8;
      this.X.x = arg10;
      this.X.v = arg12;
      this.X.w = i != 0 ? arg14 * 0.3 : arg14;
      this.X.a = arg16;
      this.X.L = arg18;
      this.X.j = arg20;
      this.X.D = i != 0 ? 2.4 : (arg3 == ParticleEmitterEngine.Type_a.Petal ? 0.8 : 1.4);
      this.X.V = arg3 == ParticleEmitterEngine.Type_a.Cash
         ? 3.2
         : (arg3 == ParticleEmitterEngine.Type_a.Petal ? 2.1 : (arg3 == ParticleEmitterEngine.Type_a.Shard ? 5.0 : 3.0));
      this.X.t = j != 0 ? RDoubleOps.Type_r.QUICK_FADE : RDoubleOps.Type_r.HOLD_FADE;
      this.X.o = j != 0 ? RDoubleOps.Type_z.POP : (i != 0 ? RDoubleOps.Type_z.SHRINK : RDoubleOps.Type_z.CONSTANT);
      arg1.pAsVoid(arg2, this.X);
   }

   @Override
   public void onDisable() {
      this.e = this.v = null;
      this.l = -1;
      SharedRenderEffects.B.zAsVoid(1);
   }
}

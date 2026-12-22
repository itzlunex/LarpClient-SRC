package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.BodyTrailEngine;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ParticleEmitterEngine;
import lol.lunexsolutions.RibbonTrailEngine;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.ay;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.bg;
import lol.lunexsolutions.ok;
import lol.lunexsolutions.x4;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1676;
import net.minecraft.class_243;

public final class PlayerTrail extends Module {
   private static final int C = 3;
   private final ModeSetting R = this.addSetting(
      new ModeSetting("Style", "Movement effect", "Ribbon", "Ribbon", "Glow", "Comet", "Ghost Echo", "Helix", "Stardust")
   );
   private final ModeSetting Z = this.addSetting(
      new ModeSetting("Alpha Curve", "Trail lifetime fade", "LINEAR", "LINEAR", "SMOOTH", "FADE_IN_OUT", "HOLD_FADE", "QUICK_FADE")
   );
   private final ModeSetting E = this.addSetting(
      new ModeSetting("Width Curve", "Strand taper", "TAPER_TAIL", "CONSTANT", "TAPER_TAIL", "TAPER_BOTH", "HEAD_HEAVY")
   );
   private final NumberSetting P = this.addSetting(new NumberSetting("Snapshot Interval", "Seconds between frozen poses", 1.2, 0.1, 4.0, 0.1));
   private final NumberSetting V = this.addSetting(new NumberSetting("Ghost Lifetime", "Seconds until fully faded", 2.4, 0.3, 8.0, 0.1));
   private final NumberSetting u = this.addSetting(new NumberSetting("Maximum Ghosts", "Hard snapshot limit", 6.0, 1.0, 12.0, 1.0));
   private final NumberSetting U = this.addSetting(new NumberSetting("Ghost Opacity", "Starting opacity", 0.45, 0.05, 0.9, 0.05));
   private final ModeSetting Y = this.addSetting(
      new ModeSetting("Ghost Style", "Snapshot material", "Original", "Original", "Theme Tint", "Custom Tint", "Hologram", "Silhouette")
   );
   private final ModeSetting k = this.addSetting(new ModeSetting("Ghost Fade", "Lifetime opacity", "Smooth", "Smooth", "Linear"));
   private final BooleanSetting p = this.addSetting(new BooleanSetting("Player", "Trail behind yourself", true));
   private final BooleanSetting s = this.addSetting(new BooleanSetting("Entities", "Nearby living entities", false));
   private final BooleanSetting f = this.addSetting(new BooleanSetting("Projectiles", "Arrows and projectiles", true));
   private final BooleanSetting z = this.addSetting(new BooleanSetting("Full Body", "Span the whole body instead of a low band at the feet", true));
   private final NumberSetting J = this.addSetting(new NumberSetting("Width", "Strand thickness", 0.12, 0.02, 0.6, 0.01));
   private final NumberSetting D = this.addSetting(new NumberSetting("Lifetime", "Seconds", 1.2, 0.2, 5.0, 0.1));
   private final BooleanSetting c = this.addSetting(new BooleanSetting("Bloom", "Submit glow mask", true));
   private final BooleanSetting g = this.addSetting(new BooleanSetting("Smoothing", "Smooth trail curves", true));
   private final ColorSetting n = this.addSetting(new ColorSetting("Color", "Head color", bd.w));
   private final ColorSetting N = this.addSetting(new ColorSetting("Gradient", "Tail color", bd.Q));
   private final BooleanSetting S = this.addSetting(new BooleanSetting("Trail Particles", "Style particles shed from the whole body while moving", true));
   private final NumberSetting d = this.addSetting(new NumberSetting("Particle Density", "Particles per block travelled", 1.0, 0.25, 3.0, 0.05));
   private final x4 T = new x4();

   public PlayerTrail() {
      super("Player Trail", "Leave fading trails and player copies", Category.VISUALS, -1);

      for (Setting setting : new Setting[]{this.P, this.V, this.u, this.U, this.Y, this.k}) {
         setting.visibleWhen(() -> this.R.pAsBoolean("Ghost Echo"));
      }

      for (Setting setting1 : new Setting[]{this.Z, this.p, this.s, this.f, this.z, this.J, this.D, this.g, this.N}) {
         setting1.visibleWhen(() -> !this.R.pAsBoolean("Ghost Echo"));
      }

      this.d.visibleWhen(this.S::getValue);
      this.n
         .visibleWhen(
            () -> !this.R.pAsBoolean("Ghost Echo") || this.Y.pAsBoolean("Custom Tint") || this.Y.pAsBoolean("Hologram") || this.Y.pAsBoolean("Silhouette")
         );
      this.E.visibleWhen(() -> !this.R.pAsBoolean("Ghost Echo") && !this.R.pAsBoolean("Comet") && !this.R.pAsBoolean("Stardust"));
      this.R.onChanged(arg0 -> {
         SharedRenderEffects.B.zAsVoid(3);
         SharedRenderEffects.p.FAsVoid();
         SharedRenderEffects.Z.WAsVoid();
         SharedRenderEffects.H.rAsVoid();
         ClientLog.GAsVoid("Trails", "Style changed: {}", arg0);
      });
   }

   public List<Setting<?>> qAsList() {
      return List.of(this.R, this.p, this.s, this.f, this.z, this.Y);
   }

   public List<Setting<?>> fAsList() {
      return List.of(this.J, this.n, this.N, this.c, this.U);
   }

   public List<Setting<?>> jAsList() {
      return List.of(this.D, this.Z, this.E, this.g, this.S, this.d, this.P, this.V, this.k);
   }

   public List<Setting<?>> hAsList() {
      return List.of(this.u);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(13) != 525893230) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid(
            "Trails", "Style: {}; full body: {}; particles: {} at density {}", this.R.getValue(), this.z.getValue(), this.S.getValue(), this.d.getValue()
         );
         ClientLog.GAsVoid("GhostEcho", "Snapshot interval: {}s; lifetime: {}s; limit: {}", this.P.getValue(), this.V.getValue(), this.u.getValue());
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(14) == 853635986 && this.isInGame()) {
         if (RecoveredRuntimeOperations.m4(this.R.pAsBoolean("Ghost Echo"), 0, 343483269) == 0) {
            ok ok = SharedRenderEffects.H;
            ok.n = this.P.getValue();
            ok.R = this.V.getValue();
            ok.t = this.u.getValue().intValue();
            ok.m = this.U.getValue();
            ok.p = this.Y.getValue();
            ok.h = this.k.getValue();
            ok.E = this.c.getValue();
            ok.Y = this.n.getValue();
            ok.pAsVoid();
            if (RecoveredRuntimeOperations.m4(this.S.getValue(), 0, 997940476) == 0) {
               this.MAsVoid(mc.field_1724, mc.field_1724.method_17682(), 1.0);
            }
         } else {
            RibbonTrailEngine.Type_b ribbontrailengine$type_b = RecoveredRuntimeOperations.m4(this.R.pAsBoolean("Comet"), 0, 24418325) == 0
               ? RibbonTrailEngine.Type_b.HEAD_HEAVY
               : (this.R.pAsBoolean("Stardust") ? RibbonTrailEngine.Type_b.TAPER_TAIL : RibbonTrailEngine.Type_b.valueOf(this.E.getValue()));
            BodyTrailEngine bodytrailengine = SharedRenderEffects.Z;
            bodytrailengine.l = this.EAsOu_Type_i();
            bodytrailengine.b = ay.Type_r.valueOf(this.Z.getValue());
            bodytrailengine.R = ribbontrailengine$type_b;
            bodytrailengine.x = this.J.getValue();
            bodytrailengine.U = this.D.getValue();
            bodytrailengine.v = this.c.getValue();
            bodytrailengine.O = this.g.getValue();
            bodytrailengine.w = this.n.getValue();
            bodytrailengine.c = this.N.getValue();
            RibbonTrailEngine ribbontrailengine = SharedRenderEffects.p;
            ribbontrailengine.u = bodytrailengine.b;
            ribbontrailengine.x = !this.R.pAsBoolean("Ribbon");
            ribbontrailengine.N = ribbontrailengine$type_b;
            ribbontrailengine.d = RecoveredRuntimeOperations.m4(this.R.pAsBoolean("Ribbon"), 0, 1844773146) == 0 ? x4.Type_g.ALPHA : x4.Type_g.ADDITIVE;
            ribbontrailengine.c = this.J.getValue();
            ribbontrailengine.i = this.D.getValue();
            ribbontrailengine.A = this.c.getValue();
            ribbontrailengine.h = this.g.getValue();
            ribbontrailengine.g = this.n.getValue();
            ribbontrailengine.z = this.N.getValue();
            if (this.p.getValue()) {
               this.HAsVoid(mc.field_1724, 1.0);
            }

            int i = 0;
            int j = 0;

            for (class_1297 class_1297 : mc.field_1687.method_18112()) {
               if (class_1297 != mc.field_1724 && !(class_1297.method_5858(mc.field_1724) > 2304.0)) {
                  if (this.s.getValue() && class_1297 instanceof class_1309 && i < 15) {
                     this.HAsVoid(class_1297, 0.35);
                     i++;
                  } else if (this.f.getValue() && class_1297 instanceof class_1676) {
                     ribbontrailengine.gAsVoid(class_1297.method_5628(), class_1297.method_73189().method_1031(0.0, 0.15, 0.0));
                     if (++j >= 31) {
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private BodyTrailEngine.Type_i EAsOu_Type_i() {
      String sx = this.R.getValue();

      return switch (sx) {
         case "Glow" -> BodyTrailEngine.Type_i.AURA;
         case "Comet" -> BodyTrailEngine.Type_i.COMET;
         case "Helix" -> BodyTrailEngine.Type_i.HELIX;
         case "Stardust" -> BodyTrailEngine.Type_i.STARDUST;
         default -> BodyTrailEngine.Type_i.SILK;
      };
   }

   private void HAsVoid(class_1297 arg1, double arg2) {
      double d0 = this.z.getValue() ? arg1.method_17682() : 0.3;
      SharedRenderEffects.Z.nAsVoid(arg1.method_5628(), arg1.method_73189(), d0, arg1.method_17681());
      if (this.S.getValue()) {
         this.MAsVoid(arg1, d0, arg2);
      }
   }

   private void MAsVoid(class_1297 arg1, double arg2, double arg4) {
      class_243 class_243 = arg1.method_73189();
      class_243 class_243x = new class_243(arg1.field_6014, arg1.field_6036, arg1.field_5969);
      double d0 = class_243.method_1022(class_243x);
      if (d0 > 4.0) {
         class_243x = class_243;
         d0 = 0.0;
      }

      ThreadLocalRandom threadlocalrandom = ThreadLocalRandom.current();
      String arg25 = this.R.getValue();

      double d1 = switch (arg25) {
         case "Glow" -> 8.0;
         case "Comet" -> 9.0;
         case "Helix" -> 6.0;
         case "Stardust" -> 12.0;
         default -> 4.0;
      };
      double d5 = this.R.pAsBoolean("Stardust") ? 0.12 : 0.0;
      double d2 = (d1 * d0 + d5) * this.d.getValue() * arg4;
      int i = (int)d2 + (threadlocalrandom.nextDouble() < d2 - (int)d2 ? 1 : 0);
      if (i != 0) {
         x4 x4 = this.T;
         this.eAsVoid(x4, arg2);
         x4.z = x4.c = arg1.method_17681() * 1.15;
         double d3 = this.R.pAsBoolean("Comet") ? 7.0 : (this.R.pAsBoolean("Stardust") ? 1.2 : 3.0);
         x4.Z = (class_243x.field_1352 - class_243.field_1352) * d3;
         x4.P = (class_243x.field_1350 - class_243.field_1350) * d3;
         double d4 = this.R.pAsBoolean("Comet") ? 0.55 : 0.5;

         for (int j = 0; j < Math.min(i, 24); j++) {
            x4.q = this.YAsBm_Type_a(threadlocalrandom.nextDouble());
            class_243 class_243xx = class_243x.method_35590(class_243, threadlocalrandom.nextDouble()).method_1031(0.0, arg2 * d4, 0.0);
            SharedRenderEffects.B.pAsVoid(class_243xx, x4);
         }
      }
   }

   private void eAsVoid(x4 arg1, double arg2) {
      int i = this.n.getValue();
      int j = this.N.getValue();
      arg1.K = 3;
      arg1.M = 1;
      arg1.B = x4.Type_o.CYLINDER;
      arg1.s = arg2;
      arg1.j = x4.Type_g.ADDITIVE;
      arg1.i = this.c.getValue();
      arg1.O = (int)Math.round(140.0 + 260.0 * this.d.getValue());
      arg1.I = bg.pAsInt(i, 0.9);
      arg1.A = bg.pAsInt(j, 0.25);
      arg1.J = 0.0;
      arg1.Q = 1.0;
      arg1.e = 0.0;
      arg1.f = 0.0;
      arg1.V = 3.0;
      String sx = this.R.getValue();
      switch (sx) {
         case "Glow":
            arg1.g = 0.025;
            arg1.R = 0.06;
            arg1.x = 0.45;
            arg1.v = 0.95;
            arg1.w = 0.18;
            arg1.b = 0.45;
            arg1.a = -0.35;
            arg1.D = 1.6;
            arg1.L = 0.4;
            arg1.t = ay.Type_r.FADE_IN_OUT;
            arg1.o = ay.Type_z.SHRINK;
            break;
         case "Comet":
            arg1.s = arg2 * 0.5;
            arg1.g = 0.018;
            arg1.R = 0.038;
            arg1.x = 0.25;
            arg1.v = 0.55;
            arg1.w = 0.9;
            arg1.b = 0.2;
            arg1.a = 0.7;
            arg1.D = 1.8;
            arg1.L = 0.1;
            arg1.t = ay.Type_r.QUICK_FADE;
            arg1.o = ay.Type_z.SHRINK;
            arg1.A = bg.pAsInt(bg.xAsInt(i, j, 0.6), 0.3);
            break;
         case "Helix":
            arg1.g = 0.02;
            arg1.R = 0.045;
            arg1.x = 0.5;
            arg1.v = 0.9;
            arg1.w = 0.45;
            arg1.b = 0.05;
            arg1.a = -0.05;
            arg1.D = 1.4;
            arg1.L = 0.15;
            arg1.J = 3.2;
            arg1.Q = 1.2;
            arg1.t = ay.Type_r.FADE_IN_OUT;
            arg1.o = ay.Type_z.POP;
            break;
         case "Stardust":
            arg1.g = 0.016;
            arg1.R = 0.05;
            arg1.x = 0.8;
            arg1.v = 1.7;
            arg1.w = 0.06;
            arg1.b = 0.02;
            arg1.a = -0.03;
            arg1.D = 2.5;
            arg1.L = 0.15;
            arg1.V = 1.2;
            arg1.t = ay.Type_r.HOLD_FADE;
            arg1.o = ay.Type_z.PULSE;
            arg1.I = bg.pAsInt(bg.xAsInt(i, -1, 0.35), 0.95);
            arg1.A = bg.pAsInt(j, 0.35);
            break;
         default:
            arg1.g = 0.02;
            arg1.R = 0.045;
            arg1.x = 0.55;
            arg1.v = 1.0;
            arg1.w = 0.06;
            arg1.b = 0.08;
            arg1.a = -0.04;
            arg1.D = 2.0;
            arg1.L = 0.25;
            arg1.t = ay.Type_r.FADE_IN_OUT;
            arg1.o = ay.Type_z.SHRINK;
      }
   }

   private ParticleEmitterEngine.Type_a YAsBm_Type_a(double arg1) {
      String sx = this.R.getValue();

      return switch (sx) {
         case "Glow" -> arg1 < 0.72 ? ParticleEmitterEngine.Type_a.Glow : ParticleEmitterEngine.Type_a.Spark;
         case "Comet" -> arg1 < 0.6
            ? ParticleEmitterEngine.Type_a.Streak
            : (arg1 < 0.85 ? ParticleEmitterEngine.Type_a.Spark : ParticleEmitterEngine.Type_a.Star);
         case "Helix" -> arg1 < 0.5 ? ParticleEmitterEngine.Type_a.Diamond : ParticleEmitterEngine.Type_a.Glow;
         case "Stardust" -> arg1 < 0.5
            ? ParticleEmitterEngine.Type_a.Star
            : (arg1 < 0.75 ? ParticleEmitterEngine.Type_a.Diamond : ParticleEmitterEngine.Type_a.Glow);
         case "Ghost Echo" -> arg1 < 0.6 ? ParticleEmitterEngine.Type_a.Diamond : ParticleEmitterEngine.Type_a.Glow;
         default -> arg1 < 0.7 ? ParticleEmitterEngine.Type_a.Circle : ParticleEmitterEngine.Type_a.Glow;
      };
   }

   @Override
   public void onDisable() {
      SharedRenderEffects.B.zAsVoid(3);
      SharedRenderEffects.p.FAsVoid();
      SharedRenderEffects.Z.WAsVoid();
      SharedRenderEffects.H.rAsVoid();
   }
}

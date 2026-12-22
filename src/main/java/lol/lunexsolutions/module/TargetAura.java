package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ControlCategory;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.ParticleEmitterEngine;
import lol.lunexsolutions.RibbonCapacity;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.RDoubleOps;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.JDoubleOps;
import lol.lunexsolutions.Obf_258fd3b6;
import lol.lunexsolutions.DoubleRateLimiter;
import lol.lunexsolutions.ParticleEmitterConfig;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;

public final class TargetAura extends Module {
   private static TargetAura A;
   private final ModeSetting R = this.addSetting(
      new ModeSetting("Style", "Composed target effect", "Orbit", "Orbit", "Helix", "Energy", "Halo", "Atom", "Vortex", "Scanner", "Star of David")
   );
   private final ModeSetting G = this.addSetting(new ModeSetting("Source", "Read-only target source", "Auto", "Auto", "Aura", "Combat", "Crosshair") {
      @Override
      public void setValue(String arg1) {
         super.setValue(TargetAura.RAsString(arg1));
      }

      @Override
      public boolean acceptsValue(String arg1) {
         return super.acceptsValue(TargetAura.RAsString(arg1));
      }
   });
   private final NumberSetting s = this.addSetting(new NumberSetting("Speed", "Cycles per second", 0.65, 0.1, 3.0, 0.05));
   private final NumberSetting J = this.addSetting(new NumberSetting("Width", "Trail width", 0.045, 0.01, 0.15, 0.005));
   private final NumberSetting Y = this.addSetting(new NumberSetting("Particles Per Second", "Persistent aura emission", 18.0, 0.0, 60.0, 1.0));
   private final BooleanSetting c = this.addSetting(new BooleanSetting("Bloom", "Explicit glow pass", true));
   private final BooleanSetting w = this.addSetting(new BooleanSetting("Theme Colors", "Follow current theme", true));
   private final ColorSetting z = this.addSetting(new ColorSetting("Color", "Primary color", AutoCloseableResource.w));
   private final ColorSetting E = this.addSetting(new ColorSetting("Gradient", "Secondary color", AutoCloseableResource.Q));
   private final ParticleEmitterConfig g = new ParticleEmitterConfig();
   private double H;
   private int q;
   private final DoubleRateLimiter K = new DoubleRateLimiter();
   private final RibbonCapacity.Type_v[] e = new RibbonCapacity.Type_v[18];
   private double y;
   private final ArrayList<TargetAura.Type_t> F;
   private final ArrayList<TargetAura.Type_z> j;
   private boolean C;
   private boolean T;
   private Object i;
   private int f;
   private class_243 p;

   private static String RAsString(String arg0) {
      return "KillAura".equalsIgnoreCase(arg0) ? "Aura" : arg0;
   }

   public TargetAura() {
      super("TargetAura", "Show glowing effects around your target", Category.VISUALS, -1);

      for (int i = 0; i < this.e.length; i++) {
         this.e[i] = new RibbonCapacity.Type_v(65);
      }

      this.y = 0.0 / 0.0;
      this.F = new ArrayList<>(10);
      this.j = new ArrayList<>(8);
      this.f = -1;
      A = this;
      this.z.visibleWhen(() -> !this.w.getValue());
      this.E.visibleWhen(() -> !this.w.getValue());
      this.R.onChanged(arg0 -> ClientLog.GenericVoidOps("TargetAura", "Style changed: {}", arg0));
   }

   public static TargetAura mAsTargetAura() {
      return A;
   }

   public List<Setting<?>> fAsList() {
      return List.of(this.R, this.G, this.s, this.J, this.Y, this.c);
   }

   public List<Setting<?>> aAsList() {
      return List.of(this.w, this.z, this.E);
   }

   public boolean VAsBoolean() {
      return this.isEnabled() && true ? this.C && this.T : false;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.GenericVoidOps(
            "TargetAura",
            "Expanded body-height aura: style={}, width={}, particle rate={}/s; readable base with bloom off",
            this.R.getValue(),
            this.J.getValue(),
            this.Y.getValue()
         );
      }
   }

   @Override
   public void onTick() {
      if (true) {
         class_1309 class_1309 = ControlCategory.CAsLivingEntity(this.G.getValue());
         if (class_1309 == null) {
            this.H = 0.0;
         } else {
            this.ChunkRegionHelper(class_1309, class_1309.method_73189());
            this.H = this.H + this.Y.getValue() * 0.05;
            int i = (int)this.H;
            this.H -= i;
            if (((i) != 0 ? 1 : 0) != 0) {
               ParticleEmitterConfig ParticleEmitterConfig = this.dAsX4(i, class_1309.method_17681(), class_1309.method_17682());
               SharedRenderEffects.B.pAsVoid(class_1309.method_73189().method_1031(0.0, this.kAsDouble(class_1309.method_17682()), 0.0), ParticleEmitterConfig);
            }
         }
      }
   }

   private double kAsDouble(double arg1) {
      if (this.R.pAsBoolean("Halo")) {
         return arg1 + 0.22;
      } else {
         return this.R.pAsBoolean("Star of David") && Double.isFinite(this.y) ? this.y : arg1 * 0.65;
      }
   }

   public ParticleEmitterConfig dAsX4(int arg1, double arg2, double arg4) {
      this.g.K = 2;
      this.g.M = arg1;
      this.g.B = ParticleEmitterConfig.Type_o.CYLINDER;
      boolean flag = this.R.pAsBoolean("Star of David");
      this.g.z = this.g.c = (arg2 * 0.75 + 0.35) * (flag ? 2.6 : 2.0);
      this.g.s = arg4 * (this.R.pAsBoolean("Halo") ? 0.08 : (flag ? 0.1 : 0.8));
      this.g.I = this.w.getValue() ? AutoCloseableResource.w : this.z.getValue();
      this.g.A = this.w.getValue() ? AutoCloseableResource.Q : this.E.getValue();
      this.g.x = 0.85;
      this.g.v = 1.4;
      this.g.g = 0.055;
      this.g.R = 0.13;
      this.g.O = 128;
      this.g.a = -0.05;
      this.g.w = 0.1;
      this.g.b = 0.12;
      this.g.L = 0.3;
      this.g.J = 1.5;
      this.g.i = this.c.getValue();
      this.g.q = ParticleEmitterEngine.Type_a.Glow;
      this.g.j = ParticleEmitterConfig.Type_g.ADDITIVE;
      this.g.Q = 1.0;
      if (flag) {
         this.g.J = 0.6;
         this.g.L = 0.18;
      }

      if (!this.R.pAsBoolean("Halo")) {
         this.g.I = Obf_fb0f88b2.pAsInt(this.g.I, 0.85);
         this.g.A = Obf_fb0f88b2.pAsInt(this.g.A, 0.65);
         this.g.R = 0.11;
         if (++this.q % 9 == 0) {
            this.g.q = ParticleEmitterEngine.Type_a.Spark;
            this.g.g = 0.025;
            this.g.R = 0.045;
            this.g.x = 0.18;
            this.g.v = 0.35;
            this.g.w = 0.75;
            this.g.Q = 0.35;
            this.g.L = 0.08;
            this.g.I = Obf_fb0f88b2.xAsInt(this.g.I, this.g.I & 0xFF000000 | 16777215, 0.35);
         }
      }

      return this.g;
   }

   public void LAsVoid(float arg1) {
      if (this.isEnabled() && true) {
         this.C = false;
         this.y = 0.0 / 0.0;
         this.F.clear();
         this.j.clear();

         for (RibbonCapacity.Type_v ribboncapacity$type_v : this.e) {
            ribboncapacity$type_v.rAsVoid();
         }

         if (this.isRuntimeActive()) {
            class_1309 class_1309 = ControlCategory.CAsLivingEntity(this.G.getValue());
            double Obf_37bd83b7 = this.K.uAsDouble(JDoubleOps.RDoubleOps(), this.s.getValue());
            if (class_1309 == null) {
               this.p = null;
               this.f = -1;
            } else {
               class_243 class_243 = class_1309.method_30950(arg1);
               this.ChunkRegionHelper(class_1309, class_243);
               this.C = true;
               this.T = this.c.getValue();
               double d0 = class_1309.method_17681() * 0.75 + 0.35;
               double PDoubleOps = class_1309.method_17682();
               int i = this.w.getValue() ? AutoCloseableResource.w : this.z.getValue();
               int j = this.w.getValue() ? AutoCloseableResource.Q : this.E.getValue();
               if (!this.R.pAsBoolean("Orbit") && !this.R.pAsBoolean("Helix")) {
                  if (this.R.pAsBoolean("Energy")) {
                     this.uAsVoid(this.e[0], class_243, d0, PDoubleOps * 0.48, PDoubleOps, Obf_37bd83b7, i, j);
                     this.uAsVoid(this.e[1], class_243, d0 * 0.92, PDoubleOps * 0.88, PDoubleOps, -Obf_37bd83b7 * 0.83 + 2.1, j, i);
                     this.DAsVoid(aAsVec3d(class_243, d0, PDoubleOps * 0.48, PDoubleOps, Obf_37bd83b7, JDoubleOps.RDoubleOps(), 1.0), this.J.getValue() * 2.1, i);
                     this.DAsVoid(aAsVec3d(class_243, d0 * 0.92, PDoubleOps * 0.88, PDoubleOps, -Obf_37bd83b7 * 0.83 + 2.1, JDoubleOps.RDoubleOps(), 1.0), this.J.getValue() * 2.1, j);
                     this.ChunkRegionHelper(class_243.method_1031(0.0, 0.055, 0.0), d0 * 1.1, this.J.getValue() * 2.5, Obf_fb0f88b2.pAsInt(i, 0.6));
                  } else if (this.R.pAsBoolean("Atom")) {
                     this.PlayerActionHandler(class_243, d0, PDoubleOps, Obf_37bd83b7, i, j);
                  } else if (this.R.pAsBoolean("Vortex")) {
                     this.PAsVoid(class_243, d0, PDoubleOps, Obf_37bd83b7, i, j);
                  } else if (this.R.pAsBoolean("Scanner")) {
                     this.GenericVoidOps(class_243, d0, PDoubleOps, Obf_37bd83b7, i, j);
                  } else if (this.R.pAsBoolean("Star of David")) {
                     this.bAsVoid(class_243, d0, PDoubleOps, Obf_37bd83b7, i, j);
                  } else {
                     class_243 class_243x = class_243.method_1031(0.0, PDoubleOps + 0.22 + Math.sin(Obf_37bd83b7 * 0.6) * 0.045, 0.0);
                     this.ChunkRegionHelper(class_243x, d0 * 1.05, this.J.getValue() * 3.0, Obf_fb0f88b2.pAsInt(i, 0.95));
                     this.ChunkRegionHelper(class_243x, d0 * 1.05, this.J.getValue() * 6.0, Obf_fb0f88b2.pAsInt(j, 0.25));
                     this.uAsVoid(this.e[0], class_243, d0 * 1.05, class_243x.field_1351 - class_243.field_1351, PDoubleOps * 0.08, Obf_37bd83b7 * 0.65, i, j);
                     this.DAsVoid(
                        aAsVec3d(class_243, d0 * 1.05, class_243x.field_1351 - class_243.field_1351, PDoubleOps * 0.08, Obf_37bd83b7 * 0.65, JDoubleOps.RDoubleOps(), 1.0),
                        this.J.getValue() * 1.8,
                        i
                     );
                     this.ChunkRegionHelper(class_243.method_1031(0.0, 0.055, 0.0), d0 * 1.05, this.J.getValue() * 2.0, Obf_fb0f88b2.pAsInt(j, 0.55));
                  }
               } else {
                  boolean flag = this.R.pAsBoolean("Helix");

                  for (int k = 0; k < 2; k++) {
                     RibbonCapacity.Type_v ribboncapacity$type_v1 = this.e[k];

                     for (int l = 0; l <= 64; l++) {
                        double d2 = l / 64.0;
                        class_243 class_243x = mAsVec3d(class_243, d0, PDoubleOps, Obf_37bd83b7, k, d2, flag);
                        double d3 = flag ? Math.sin(3.141592653589793 * d2) : bAsDouble(d2);
                        double VoidPredicate3 = this.J.getValue() * d3 * 3.4;
                        int i1 = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(j, i, d2), 0.92 * (flag ? Math.sin(3.141592653589793 * d2) : Math.pow(d2, 0.65)));
                        ribboncapacity$type_v1.bAsVoid(class_243x, VoidPredicate3, i1);
                     }

                     double d6 = flag ? 0.5 + 0.44 * Math.sin(Obf_37bd83b7 * 0.33 + k * 3.141592653589793) : 1.0;
                     this.DAsVoid(mAsVec3d(class_243, d0, PDoubleOps, Obf_37bd83b7, k, d6, flag), this.J.getValue() * (flag ? 1.6 : 2.1), Obf_fb0f88b2.xAsInt(j, i, d6));
                  }

                  this.ChunkRegionHelper(class_243.method_1031(0.0, 0.055, 0.0), d0 * 1.05, this.J.getValue() * 2.0, Obf_fb0f88b2.pAsInt(j, 0.55));
               }

               class_243 class_243x = class_310.method_1551().field_1773.method_19418().method_71156();

               for (RibbonCapacity.Type_v ribboncapacity$type_v2 : this.e) {
                  ribboncapacity$type_v2.aAsVoid(class_243x);
               }
            }
         }
      }
   }

   private void ChunkRegionHelper(class_1309 arg1, class_243 arg2) {
      class_1937 class_1937 = arg1.method_73183();
      if (this.i != class_1937 || this.f != arg1.method_5628() || this.p != null && this.p.method_1025(arg2) > 64.0) {
         this.H = 0.0;
         SharedRenderEffects.B.zAsVoid(2);
      }

      this.i = class_1937;
      this.f = arg1.method_5628();
      this.p = arg2;
   }

   private void ChunkRegionHelper(class_243 arg1, double arg2, double arg4, int arg6) {
      this.F.add(new TargetAura.Type_t(arg1, arg2, arg4, arg6));
   }

   private void DAsVoid(class_243 arg1, double arg2, int arg4) {
      this.j.add(new TargetAura.Type_z(arg1, arg2, Obf_fb0f88b2.xAsInt(arg4, arg4 & 0xFF000000 | 16777215, 0.55)));
   }

   public static class_243 mAsVec3d(class_243 arg0, double arg1, double arg3, double arg5, int arg7, double arg8, boolean arg10) {
      double d0 = arg5 + arg7 * 3.141592653589793 + (arg10 ? arg8 * 3.141592653589793 * 4.0 : -(1.0 - arg8) * 3.141592653589793 * 1.85);
      double PDoubleOps = Math.sin(d0 * 2.3 + arg5 * 0.23 + arg7);
      double d2 = arg1 * (1.0 + 0.045 * PDoubleOps);
      double d3 = arg10 ? arg3 * (0.06 + 0.97 * arg8) : 0.54 * arg3 + Math.sin(d0 * 1.2) * arg3 * 0.34;
      d3 += Math.sin(d0 * 1.7 - arg5 * 0.31) * arg3 * 0.025;
      return arg0.method_1031(Math.cos(d0) * d2, d3, Math.sin(d0) * d2);
   }

   private void PlayerActionHandler(class_243 arg1, double arg2, double arg4, double arg6, int arg8, int arg9) {
      class_243 class_243 = arg1.method_1031(0.0, arg4 * 0.55, 0.0);
      double d0 = arg2 * 1.15;
      double PDoubleOps = this.J.getValue();

      for (int i = 0; i < 3; i++) {
         double d2 = arg6 * 0.18 + i * 3.141592653589793 * 2.0 / 3.0;
         double d3 = arg6 * (1.0 + i * 0.17) + i * 2.1;
         int j = Obf_fb0f88b2.xAsInt(arg8, arg9, i / 2.0);

         for (int k = 0; k <= 48; k++) {
            this.e[i].bAsVoid(YAsVec3d(class_243, d0, arg4, d2, k / 48.0 * 3.141592653589793 * 2.0), PDoubleOps * 1.3, Obf_fb0f88b2.pAsInt(j, 0.24));
         }

         for (int l = 0; l <= 32; l++) {
            double VoidPredicate3 = l / 32.0;
            this.e[i + 3]
               .bAsVoid(
                  YAsVec3d(class_243, d0, arg4, d2, d3 - (1.0 - VoidPredicate3) * 3.141592653589793 * 1.1),
                  PDoubleOps * bAsDouble(VoidPredicate3) * 3.2,
                  Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg9, arg8, VoidPredicate3), 0.95 * Math.pow(VoidPredicate3, 0.65))
               );
         }

         this.DAsVoid(YAsVec3d(class_243, d0, arg4, d2, d3), PDoubleOps * 2.0, j);
      }

      this.ChunkRegionHelper(arg1.method_1031(0.0, 0.055, 0.0), arg2 * 1.05, PDoubleOps * 2.0, Obf_fb0f88b2.pAsInt(arg9, 0.5));
   }

   public static class_243 YAsVec3d(class_243 arg0, double arg1, double arg3, double arg5, double arg7) {
      double d0 = Math.toRadians(56.0);
      double PDoubleOps = Math.min(arg1 * Math.sin(d0), arg3 * 0.42);
      double d2 = Math.cos(arg7);
      double d3 = Math.sin(arg7);
      double VoidPredicate3 = arg1 * Math.cos(d0) * d3;
      return arg0.method_1031(Math.cos(arg5) * arg1 * d2 - Math.sin(arg5) * VoidPredicate3, PDoubleOps * d3, Math.sin(arg5) * arg1 * d2 + Math.cos(arg5) * VoidPredicate3);
   }

   private void PAsVoid(class_243 arg1, double arg2, double arg4, double arg6, int arg8, int arg9) {
      double d0 = this.J.getValue();

      for (int i = 0; i < 3; i++) {
         double PDoubleOps = pAsDouble(arg6 * 0.12 + i / 3.0);

         for (int j = 0; j <= 64; j++) {
            double d2 = j / 64.0;
            double d3 = tAsDouble(d2);
            double VoidPredicate3 = Math.exp(-vAsDouble((d2 - PDoubleOps) / 0.09));
            this.e[i]
               .bAsVoid(
                  lAsVec3d(arg1, arg2, arg4, arg6, i, d2),
                  d0 * (1.6 + 1.6 * d2) * (1.0 + 0.7 * VoidPredicate3) * d3,
                  Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg8, arg9, d2), (0.38 + 0.57 * VoidPredicate3) * d3)
               );
         }

         this.DAsVoid(lAsVec3d(arg1, arg2, arg4, arg6, i, PDoubleOps), d0 * 1.9 * tAsDouble(PDoubleOps), Obf_fb0f88b2.xAsInt(arg8, arg9, PDoubleOps));
      }

      this.ChunkRegionHelper(arg1.method_1031(0.0, 0.055, 0.0), arg2 * 0.8, d0 * 2.0, Obf_fb0f88b2.pAsInt(arg8, 0.55));
      this.ChunkRegionHelper(arg1.method_1031(0.0, arg4 * 1.1, 0.0), arg2 * 1.36, d0 * 1.6, Obf_fb0f88b2.pAsInt(arg9, 0.32));
   }

   public static class_243 lAsVec3d(class_243 arg0, double arg1, double arg3, double arg5, int arg7, double arg8) {
      double d0 = arg5 * 0.9 + arg7 * 3.141592653589793 * 2.0 / 3.0 - arg8 * 3.141592653589793 * 2.3;
      double PDoubleOps = arg1 * (0.72 + 0.62 * Math.pow(arg8, 1.3));
      return arg0.method_1031(Math.cos(d0) * PDoubleOps, arg3 * (0.02 + 1.08 * arg8), Math.sin(d0) * PDoubleOps);
   }

   private static double tAsDouble(double arg0) {
      return Math.pow(Math.sin(3.141592653589793 * Math.clamp(arg0, 0.0, 1.0)), 0.6);
   }

   private void GenericVoidOps(class_243 arg1, double arg2, double arg4, double arg6, int arg8, int arg9) {
      double d0 = this.J.getValue();
      double PDoubleOps = arg6 * 0.45;
      double d2 = fAsDouble(arg4, PDoubleOps);
      double d3 = Math.sin(PDoubleOps);
      double VoidPredicate3 = Math.abs(d3) * arg4 * 0.32;
      double Obf_37bd83b7 = Math.min(1.0, VoidPredicate3 * 8.0);
      this.ChunkRegionHelper(arg1.method_1031(0.0, d2, 0.0), arg2 * 1.02, d0 * 2.6, Obf_fb0f88b2.pAsInt(arg8, 0.95));
      this.ChunkRegionHelper(arg1.method_1031(0.0, d2, 0.0), arg2 * 1.02, d0 * 7.0, Obf_fb0f88b2.pAsInt(arg9, 0.28));

      for (int i = 1; i <= 6 && Obf_37bd83b7 > 0.02; i++) {
         double d6 = i / 6.0;
         this.ChunkRegionHelper(
            arg1.method_1031(0.0, d2 - Math.signum(d3) * VoidPredicate3 * d6, 0.0),
            arg2 * (1.02 - 0.04 * d6),
            d0 * 1.6,
            Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg8, arg9, d6), 0.55 * Math.pow(1.0 - d6, 1.4) * Obf_37bd83b7)
         );
      }

      for (int j = 0; j < 2; j++) {
         double Obf_e9a65e8b = arg6 * 1.1 + j * 3.141592653589793;
         this.DAsVoid(arg1.method_1031(Math.cos(Obf_e9a65e8b) * arg2 * 1.02, d2, Math.sin(Obf_e9a65e8b) * arg2 * 1.02), d0 * 1.8, j == 0 ? arg8 : arg9);
      }
   }

   public static double fAsDouble(double arg0, double arg2) {
      return 0.04 + (0.5 - 0.5 * Math.cos(arg2)) * (arg0 + 0.06);
   }

   private void bAsVoid(class_243 arg1, double arg2, double arg4, double arg6, int arg8, int arg9) {
      double d0 = this.J.getValue();
      double PDoubleOps = arg6 * 0.45;
      double d2 = Math.sin(PDoubleOps);
      double d3 = arg2 * 1.3 * (1.0 + 0.025 * Math.sin(arg6 * 0.5));
      double VoidPredicate3 = arg6 * 0.1;
      double Obf_37bd83b7 = fAsDouble(arg4, PDoubleOps);
      double d6 = Math.abs(d2) * arg4 * 0.32;
      double Obf_e9a65e8b = Math.min(1.0, d6 * 8.0);
      this.y = Obf_37bd83b7;
      class_243 class_243 = arg1.method_1031(0.0, Obf_37bd83b7, 0.0);
      this.pAsVoid(class_243, d3, VoidPredicate3, arg6, arg8, arg9, 1.0, 1.0, 0, true);

      for (int i = 1; i <= 2 && Obf_e9a65e8b > 0.02; i++) {
         double d8 = i / 2.0;
         this.pAsVoid(
            arg1.method_1031(0.0, Obf_37bd83b7 - Math.signum(d2) * d6 * d8, 0.0),
            d3 * (1.0 - 0.04 * d8),
            VoidPredicate3,
            arg6,
            arg8,
            arg9,
            (i == 1 ? 0.42 : 0.16) * Obf_e9a65e8b,
            0.7,
            i * 6,
            false
         );
      }

      this.ChunkRegionHelper(class_243, d3 * 1.12, d0 * 2.4, Obf_fb0f88b2.pAsInt(arg8, 0.85));
      this.ChunkRegionHelper(class_243, d3 * 1.24, d0 * 1.2, Obf_fb0f88b2.pAsInt(arg9, 0.45));

      for (int j = 1; j <= 4 && Obf_e9a65e8b > 0.02; j++) {
         double d9 = j / 4.0;
         this.ChunkRegionHelper(
            arg1.method_1031(0.0, Obf_37bd83b7 - Math.signum(d2) * d6 * d9, 0.0),
            d3 * 1.12 * (1.0 - 0.04 * d9),
            d0 * 1.4,
            Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg8, arg9, d9), 0.4 * Math.pow(1.0 - d9, 1.4) * Obf_e9a65e8b)
         );
      }
   }

   private void pAsVoid(class_243 arg1, double arg2, double arg4, double arg6, int arg8, int arg9, double arg10, double arg12, int arg14, boolean arg15) {
      double d0 = this.J.getValue();

      for (int i = 0; i < 2; i++) {
         int j = i == 0 ? arg8 : arg9;
         double PDoubleOps = pAsDouble(arg6 * 0.09 * (i == 0 ? 1 : -1) + i * 0.5);

         for (int k = 0; k < 3; k++) {
            class_243 class_243 = pAsVec3d(arg1, arg2, arg4, i + k * 2);
            class_243 class_243x = pAsVec3d(arg1, arg2, arg4, i + k * 2 + 2);

            for (int l = 0; l <= 16; l++) {
               double d2 = l / 16.0;
               double d3 = (k + d2) / 3.0 - PDoubleOps;
               double VoidPredicate3 = Math.exp(-vAsDouble(d3 - Math.rint(d3)) / 0.006);
               this.e[arg14 + i * 3 + k]
                  .bAsVoid(class_243.method_35590(class_243x, d2), d0 * (2.6 + 1.6 * VoidPredicate3) * arg12, Obf_fb0f88b2.pAsInt(j, (0.72 + 0.28 * VoidPredicate3) * arg10));
            }
         }

         if (arg15) {
            int j1 = (int)(PDoubleOps * 3.0);
            this.DAsVoid(pAsVec3d(arg1, arg2, arg4, i + j1 * 2).method_35590(pAsVec3d(arg1, arg2, arg4, i + j1 * 2 + 2), PDoubleOps * 3.0 - j1), d0 * 2.3, j);
         }
      }

      if (arg15) {
         for (int i1 = 0; i1 < 6; i1++) {
            this.DAsVoid(pAsVec3d(arg1, arg2, arg4, i1), d0 * 1.5, i1 % 2 == 0 ? arg8 : arg9);
         }
      }
   }

   public static class_243 pAsVec3d(class_243 arg0, double arg1, double arg3, int arg5) {
      double d0 = arg3 + Math.floorMod(arg5, 6) * 3.141592653589793 / 3.0;
      return arg0.method_1031(Math.cos(d0) * arg1, 0.0, Math.sin(d0) * arg1);
   }

   private static double pAsDouble(double arg0) {
      return arg0 - Math.floor(arg0);
   }

   private static double vAsDouble(double arg0) {
      return arg0 * arg0;
   }

   private static double bAsDouble(double arg0) {
      return (0.12 + 0.88 * Math.pow(arg0, 0.8)) * RDoubleOps.RDoubleOps(arg0 / 0.08);
   }

   private static class_243 aAsVec3d(class_243 arg0, double arg1, double arg3, double arg5, double arg7, double arg9, double arg11) {
      double d0 = arg7 - (1.0 - arg11) * 2.4;
      double PDoubleOps = Math.sin(d0 * 2.1 + arg9 * 0.7);
      double d2 = arg1 * (1.0 + PDoubleOps * 0.045);
      return arg0.method_1031(Math.cos(d0) * d2, arg3 + arg5 * 0.045 * Math.sin(d0 * 1.6), Math.sin(d0) * d2);
   }

   public void XVoidOps(EffectGeometryRenderer arg1, float arg2, boolean arg3) {
      if (this.isEnabled() && true && this.C && (!arg3 || this.T)) {
         long i = Obf_258fd3b6.RAsLong();
         arg1.blend(ParticleEmitterConfig.Type_g.ADDITIVE);

         for (RibbonCapacity.Type_v ribboncapacity$type_v : this.e) {
            arg1.hAsVoid(ribboncapacity$type_v, true);
         }

         for (TargetAura.Type_t targetaura$type_t : this.F) {
            arg1.oAsVoid(targetaura$type_t.center(), targetaura$type_t.radius(), targetaura$type_t.width(), targetaura$type_t.color());
         }

         for (TargetAura.Type_z targetaura$type_z : this.j) {
            class_243 class_243 = targetaura$type_z.center();
            arg1.QuaternionDoubleMath(
               class_243.field_1352,
               class_243.field_1351,
               class_243.field_1350,
               targetaura$type_z.size() * (arg3 ? 1.8 : 2.6),
               0.0,
               Obf_fb0f88b2.pAsInt(targetaura$type_z.color(), arg3 ? 0.35 : 0.18)
            );
            if (!arg3) {
               arg1.QuaternionDoubleMath(class_243.field_1352, class_243.field_1351, class_243.field_1350, targetaura$type_z.size(), 0.0, targetaura$type_z.color());
            }
         }

         arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
         Obf_258fd3b6.aAsVoid("TargetAura", i);
      }
   }

   private void uAsVoid(RibbonCapacity.Type_v arg1, class_243 arg2, double arg3, double arg5, double arg7, double arg9, int arg11, int arg12) {
      for (int i = 0; i <= 32; i++) {
         double d0 = i / 32.0;
         class_243 class_243 = aAsVec3d(arg2, arg3, arg5, arg7, arg9, JDoubleOps.RDoubleOps(), d0);
         double PDoubleOps = this.J.getValue() * bAsDouble(d0) * 3.4;
         int j = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg12, arg11, d0), Math.pow(d0, 0.65));
         arg1.bAsVoid(class_243, PDoubleOps, j);
      }
   }

   @Override
   public void onDisable() {
      this.H = 0.0;
      this.q = 0;
      this.C = false;
      this.y = 0.0 / 0.0;
      this.p = null;
      this.i = null;
      this.f = -1;
      this.F.clear();
      this.j.clear();

      for (RibbonCapacity.Type_v ribboncapacity$type_v : this.e) {
         ribboncapacity$type_v.rAsVoid();
      }

      this.K.nAsVoid();
      SharedRenderEffects.B.zAsVoid(2);
   }

   private record Type_t(class_243 center, double radius, double width, int color) {
   }

   private record Type_z(class_243 center, double size, int color) {
   }
}

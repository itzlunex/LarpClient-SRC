package lol.lunexsolutions;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4604;

public final class CelestialEffectEngine {
   public static final int f = 256;
   public static final int K = 32;
   public static final int V = 12;
   public static final int D = 1024;
   public static final int v = 4;
   private static final double p = 0.05;
   private final Random U;
   private final ParticleEmitterEngine M = new ParticleEmitterEngine();
   private final ParticleEmitterConfig o = new ParticleEmitterConfig();
   private final CelestialEffectEngine.Type_r[] X = new CelestialEffectEngine.Type_r[256];
   private final CelestialEffectEngine.Type_c[] r = new CelestialEffectEngine.Type_c[256];
   private int L;
   private int b;
   private int G;
   private int F;
   private int I;
   private int g;
   private double Q;
   private double x;
   private double T;
   private class_243 N;
   private class_243 O = class_243.field_1353;
   private CelestialEffectEngine.Type_i C;
   private boolean l;
   private float B;

   public CelestialEffectEngine() {
      this(new Random());
   }

   public CelestialEffectEngine(Random arg1) {
      this.U = arg1;
      this.M.B = 1024;
      this.o.O = 2048;
      this.o.K = 7;

      for (int i = 0; i < this.X.length; i++) {
         this.X[i] = new CelestialEffectEngine.Type_r();
         this.r[i] = new CelestialEffectEngine.Type_c();
      }
   }

   public void ZAsVoid() {
      for (CelestialEffectEngine.Type_r celestialeffectengine$type_r : this.X) {
         Arrays.fill(celestialeffectengine$type_r.o, null);
         celestialeffectengine$type_r.m = celestialeffectengine$type_r.S = celestialeffectengine$type_r.E = null;
         celestialeffectengine$type_r.D = null;
      }

      for (CelestialEffectEngine.Type_c celestialeffectengine$type_c : this.r) {
         Arrays.fill(celestialeffectengine$type_c.u, null);
         celestialeffectengine$type_c.i = 0;
      }

      this.M.JDoubleOps();
      this.L = this.b = this.G = this.F = this.I = this.g = 0;
      this.Q = this.x = this.T = 0.0;
      this.N = null;
      this.C = null;
      this.l = false;
   }

   public void mAsVoid(class_243 arg1, CelestialEffectEngine.Type_i arg2, boolean arg3, BlockRaycastHelper.Type_a arg4) {
      if (this.C != null && (this.C.style != arg2.style || this.N.method_1025(arg1) > 4096.0)) {
         this.ZAsVoid();
      }

      if (this.C != null && (this.C.speed != arg2.speed || this.C.impacts != arg2.impacts)) {
         for (int i = 0; i < this.L; i++) {
            this.X[i].D = null;
            this.X[i].d = 0.0;
         }
      }

      this.N = arg1;
      this.C = arg2;
      this.F = 0;
      this.T = this.x;
      this.x = this.x + Math.clamp((arg3 ? 1 : 0) - this.x, -0.075, 0.075);
      this.M.IAsVoid(arg2.speed);
      if (arg2.impacts && arg4 != null && arg2.speed > 0.0) {
         int l = 0;

         while (l++ < this.L && this.F < 4 && this.L > 0) {
            if (this.G >= this.L) {
               this.G = 0;
            }

            CelestialEffectEngine.Type_r celestialeffectengine$type_r = this.X[this.G++];
            if (celestialeffectengine$type_r.k
               && celestialeffectengine$type_r.D == null
               && !(celestialeffectengine$type_r.d > celestialeffectengine$type_r.H + 0.15)) {
               double d0 = celestialeffectengine$type_r.E.method_1033() * arg2.speed;
               double PDoubleOps = Math.min(celestialeffectengine$type_r.A, celestialeffectengine$type_r.H + 7.5 / Math.max(0.01, d0));
               class_243 class_243 = celestialeffectengine$type_r.m;
               class_243 class_243x = celestialeffectengine$type_r.m
                  .method_1019(celestialeffectengine$type_r.E.method_1021((PDoubleOps - celestialeffectengine$type_r.H) * arg2.speed));
               this.F++;
               celestialeffectengine$type_r.D = arg4.HAsLq_Type_l(class_243, class_243x);
               celestialeffectengine$type_r.d = PDoubleOps;
               if (celestialeffectengine$type_r.D != null) {
                  celestialeffectengine$type_r.t = celestialeffectengine$type_r.H + class_243.method_1022(celestialeffectengine$type_r.D.point()) / d0;
               }
            }
         }
      }

      int i1 = 0;

      while (i1 < this.L) {
         CelestialEffectEngine.Type_r celestialeffectengine$type_r1 = this.X[i1];
         celestialeffectengine$type_r1.S = celestialeffectengine$type_r1.m;
         celestialeffectengine$type_r1.H += 0.05;
         celestialeffectengine$type_r1.m = celestialeffectengine$type_r1.m.method_1019(celestialeffectengine$type_r1.E.method_1021(0.05 * arg2.speed));
         if (celestialeffectengine$type_r1.D != null && celestialeffectengine$type_r1.H >= celestialeffectengine$type_r1.t) {
            this.mAsVoid(celestialeffectengine$type_r1.D, celestialeffectengine$type_r1.r);
            this.sAsVoid(i1);
         } else {
            if (arg2.style == CelestialEffectEngine.Type_z.METEOR_SHOWER
               && !celestialeffectengine$type_r1.I
               && celestialeffectengine$type_r1.H >= celestialeffectengine$type_r1.A * 0.62) {
               celestialeffectengine$type_r1.I = true;
               if (celestialeffectengine$type_r1.e > 0.65) {
                  this.Obf_863015af(celestialeffectengine$type_r1);
                  celestialeffectengine$type_r1.A = Math.min(celestialeffectengine$type_r1.A, celestialeffectengine$type_r1.H + 0.28);
               }
            }

            if (!(celestialeffectengine$type_r1.H >= celestialeffectengine$type_r1.A)
               && !(celestialeffectengine$type_r1.m.method_1025(this.N) > Math.pow(arg2.distance * 1.3, 2.0))) {
               if (arg2.style == CelestialEffectEngine.Type_z.METEOR_SHOWER) {
                  System.arraycopy(celestialeffectengine$type_r1.o, 0, celestialeffectengine$type_r1.o, 1, 11);
                  celestialeffectengine$type_r1.o[0] = celestialeffectengine$type_r1.S;
                  celestialeffectengine$type_r1.P = Math.min(12, celestialeffectengine$type_r1.P + 1);
               }

               i1++;
            } else {
               this.sAsVoid(i1);
            }
         }
      }

      i1 = arg2.style == CelestialEffectEngine.Type_z.METEOR_SHOWER ? Math.min(32, Math.max(1, arg2.maximum * 32 / 256)) : Math.min(arg2.maximum, 256);
      double d2 = arg2.density
         * (arg2.style == CelestialEffectEngine.Type_z.METEOR_SHOWER ? 2.5 : (arg2.style == CelestialEffectEngine.Type_z.STARDUST ? 42.0 : 62.0));
      this.Q = Math.min(8.0, this.Q + d2 * 0.05 * this.x);
      int j = (int)this.Q;
      this.Q -= j;
      if (arg2.style == CelestialEffectEngine.Type_z.STARDUST) {
         int j1 = Math.min(928, Math.max(32, arg2.maximum * 3));

         for (int k = 0; k < j && this.M.UAsInt() < j1; k++) {
            this.ItemStackHelper();
         }
      } else {
         for (int k1 = 0; k1 < j && this.L < i1; k1++) {
            this.UAsVoid();
         }
      }

      Obf_258fd3b6.ItemStackHelper("Celestial active flights", this.L);
      Obf_258fd3b6.ItemStackHelper("Celestial sprites", this.M.UAsInt());
      Obf_258fd3b6.ItemStackHelper("Celestial terrain queries", this.F);
   }

   private void sAsVoid(int arg1) {
      CelestialEffectEngine.Type_r celestialeffectengine$type_r = this.X[arg1];
      this.X[arg1] = this.X[--this.L];
      this.X[this.L] = celestialeffectengine$type_r;
      celestialeffectengine$type_r.D = null;
      Arrays.fill(celestialeffectengine$type_r.o, null);
      celestialeffectengine$type_r.P = 0;
   }

   private void UAsVoid() {
      CelestialEffectEngine.Type_r celestialeffectengine$type_r = this.X[this.L++];
      int i = this.C.style == CelestialEffectEngine.Type_z.METEOR_SHOWER ? 1 : 0;
      celestialeffectengine$type_r.k = this.C.impacts && this.U.nextDouble() < (i != 0 ? 0.23 : 0.16);
      double d0 = 0.65 + (this.U.nextDouble() - 0.5) * (i != 0 ? 0.17 : 0.08);
      double PDoubleOps = this.C.wind;
      celestialeffectengine$type_r.E = i != 0
         ? new class_243(Math.cos(d0) * (18.0 + this.U.nextDouble() * 7.0), -8.0 - this.U.nextDouble() * 4.0, Math.sin(d0) * (18.0 + this.U.nextDouble() * 7.0))
            .method_1031(PDoubleOps, 0.0, PDoubleOps * 0.4)
         : new class_243(PDoubleOps * 0.75, -10.0 - this.U.nextDouble() * 5.0, PDoubleOps * 0.3);
      class_243 class_243 = this.N;
      double d2;
      if (i != 0) {
         class_243 = this.N
            .method_1031(
               -celestialeffectengine$type_r.E.field_1352 * 0.65,
               celestialeffectengine$type_r.k ? 8.0 : Math.min(32.0, this.C.radius * 0.7),
               -celestialeffectengine$type_r.E.field_1350 * 0.65
            );
         d2 = celestialeffectengine$type_r.k ? 8.0 : 18.0;
      } else {
         class_243 = this.N.method_1031(0.0, 9.0, 0.0);
         d2 = 16.0;
      }

      celestialeffectengine$type_r.m = celestialeffectengine$type_r.S = AmbientParticles.iAsVec3d(
         class_243, celestialeffectengine$type_r.k ? Math.min(12.0, this.C.radius) : this.C.radius, d2, this.U
      );
      celestialeffectengine$type_r.H = 0.0;
      celestialeffectengine$type_r.A = i != 0 ? 1.6 + this.U.nextDouble() * 1.8 : 2.3 + this.U.nextDouble() * 1.3;
      celestialeffectengine$type_r.r = this.C.size * (i != 0 ? 0.055 : 0.014) * (0.65 + this.U.nextDouble() * 0.7);
      celestialeffectengine$type_r.e = this.U.nextDouble();
      celestialeffectengine$type_r.I = false;
      celestialeffectengine$type_r.D = null;
      celestialeffectengine$type_r.d = 0.0;
      celestialeffectengine$type_r.t = 1.0 / 0.0;
      celestialeffectengine$type_r.P = 0;
   }

   private void uAsVoid() {
      this.o.M = 1;
      this.o.I = this.C.primary;
      this.o.A = Obf_fb0f88b2.pAsInt(this.C.secondary, 0.55);
      this.o.i = this.C.bloom;
      this.o.d = this.C.distance;
      this.o.Z = this.o.e = this.o.P = this.o.w = this.o.b = 0.0;
      this.o.a = this.o.D = this.o.L = this.o.J = this.o.V = 0.0;
      this.o.C = this.o.r = 0.0;
      this.o.t = RDoubleOps.Type_r.FADE_IN_OUT;
      this.o.o = RDoubleOps.Type_z.PULSE;
      this.o.q = ParticleEmitterEngine.Type_a.Glow;
   }

   private void ItemStackHelper() {
      this.uAsVoid();
      this.o.q = this.U.nextDouble() < 0.2 ? ParticleEmitterEngine.Type_a.Star : ParticleEmitterEngine.Type_a.Glow;
      this.o.x = 3.0;
      this.o.v = 6.0;
      this.o.g = this.C.size * 0.022;
      this.o.R = this.C.size * 0.07;
      this.o.Z = this.C.wind * 0.12;
      this.o.P = this.C.wind * 0.05;
      this.o.C = 0.35 + this.U.nextDouble() * 0.5;
      this.o.r = 0.4 + this.U.nextDouble();
      this.o.S = 4.0 + this.U.nextDouble() * 4.0;
      this.o.I = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(this.C.primary, this.C.secondary, this.U.nextDouble()), 0.4 + this.U.nextDouble() * 0.5);
      int i = this.U.nextDouble() < 0.22 ? 1 : 0;
      this.M
         .pAsVoid(
            AmbientParticles.iAsVec3d(this.N, i != 0 ? Math.min(3.0, this.C.radius * 0.16) : this.C.radius, i != 0 ? 4.0 : Math.min(20.0, this.C.radius), this.U), this.o
         );
   }

   private void Obf_863015af(CelestialEffectEngine.Type_r arg1) {
      this.uAsVoid();
      this.o.q = ParticleEmitterEngine.Type_a.Spark;
      this.o.M = 3;
      this.o.x = 0.25;
      this.o.v = 0.55;
      this.o.g = arg1.r * 0.65;
      this.o.R = arg1.r;
      this.o.w = 1.4;
      this.o.a = 2.0;
      this.o.D = 0.4;
      this.o.Z = arg1.E.field_1352 * 0.65;
      this.o.e = arg1.E.field_1351 * 0.65;
      this.o.P = arg1.E.field_1350 * 0.65;
      this.o.t = RDoubleOps.Type_r.LINEAR;
      this.o.o = RDoubleOps.Type_z.SHRINK;
      this.M.pAsVoid(arg1.m, this.o);
      this.g++;
   }

   private void mAsVoid(BlockRaycastHelper.Type_l arg1, double arg2) {
      this.uAsVoid();
      this.o.q = ParticleEmitterEngine.Type_a.Ring;
      this.o.y = arg1.normal();
      this.o.x = this.o.v = 0.42;
      this.o.p = Math.clamp(arg2 * 7.0, 0.12, 0.45);
      this.o.n = 0.015;
      this.o.t = RDoubleOps.Type_r.HOLD_FADE;
      this.o.o = RDoubleOps.Type_z.CONSTANT;
      this.o.I = Obf_fb0f88b2.pAsInt(this.C.primary, 0.5);
      this.o.A = Obf_fb0f88b2.pAsInt(this.C.secondary, 0.1);
      class_243 class_243 = arg1.point().method_1019(arg1.normal().method_1021(0.012));
      this.M.pAsVoid(class_243, this.o);
      this.o.q = ParticleEmitterEngine.Type_a.Glow;
      this.o.M = 2;
      this.o.x = 0.18;
      this.o.v = 0.32;
      this.o.g = 0.025;
      this.o.R = 0.045;
      this.o.p = 1.0;
      this.o.e = 0.2;
      this.o.w = 0.35;
      this.o.o = RDoubleOps.Type_z.SHRINK;
      this.M.pAsVoid(class_243, this.o);
      this.I++;
   }

   public void aAsVoid(class_243 arg1, float arg2, class_4604 arg3) {
      long i = Obf_258fd3b6.RAsLong();
      this.O = arg1;
      this.B = Math.clamp(arg2, 0.0F, 1.0F);
      this.b = 0;
      this.l = false;
      this.M.fAsVoid(arg1, this.B, arg3);
      if (this.C != null) {
         double d0 = this.T + (this.x - this.T) * this.B;

         for (int j = 0; j < this.L; j++) {
            CelestialEffectEngine.Type_r celestialeffectengine$type_r = this.X[j];
            class_243 class_243 = celestialeffectengine$type_r.S.method_35590(celestialeffectengine$type_r.m, this.B);
            double PDoubleOps = Math.max(0.0, celestialeffectengine$type_r.H - 0.05 + this.B * 0.05);
            double d2 = class_243.method_1022(arg1);
            double d3 = nAsDouble(PDoubleOps, celestialeffectengine$type_r.A) * RDoubleOps.RDoubleOps((this.C.distance - d2) / Math.max(2.0, this.C.distance * 0.18)) * d0;
            if (!(d3 < 0.005)) {
               int k = this.C.style == CelestialEffectEngine.Type_z.METEOR_SHOWER ? 1 : 0;
               class_243 class_243x = k != 0 && celestialeffectengine$type_r.P > 0
                  ? celestialeffectengine$type_r.o[celestialeffectengine$type_r.P - 1]
                  : class_243.method_1020(celestialeffectengine$type_r.E.method_1021(0.045 + celestialeffectengine$type_r.e * 0.025));
               double VoidPredicate3 = Math.max(0.1, celestialeffectengine$type_r.r * 3.0);
               if (arg3 == null || arg3.method_23093(new class_238(class_243, class_243x).method_1014(VoidPredicate3))) {
                  CelestialEffectEngine.Type_c celestialeffectengine$type_c = this.r[this.b++];
                  celestialeffectengine$type_c.y = celestialeffectengine$type_r.r;
                  celestialeffectengine$type_c.Q = k != 0;
                  celestialeffectengine$type_c.G = Obf_fb0f88b2.pAsInt(
                     Obf_fb0f88b2.xAsInt(this.C.primary, this.C.primary & 0xFF000000 | 16777215, k != 0 ? 0.55 : 0.18), d3 * (k != 0 ? 0.95 : 0.6)
                  );
                  celestialeffectengine$type_c.J = Obf_fb0f88b2.pAsInt(this.C.secondary, d3 * (k != 0 ? 0.6 : 0.3));
                  if (celestialeffectengine$type_c.G >>> 24 == 0 && celestialeffectengine$type_c.J >>> 24 == 0) {
                     this.b--;
                  } else {
                     celestialeffectengine$type_c.u[0] = class_243;
                     celestialeffectengine$type_c.i = 1;
                     if (k != 0) {
                        for (int l = 0; l < celestialeffectengine$type_r.P; l++) {
                           celestialeffectengine$type_c.u[celestialeffectengine$type_c.i++] = celestialeffectengine$type_r.o[l];
                        }
                     } else {
                        celestialeffectengine$type_c.u[celestialeffectengine$type_c.i++] = class_243x;
                     }
                  }
               }
            }
         }

         this.l = this.C.bloom && (this.b > 0 || this.M.yAsBoolean());
         Obf_258fd3b6.ItemStackHelper("Celestial prepared flights", this.b);
         Obf_258fd3b6.ItemStackHelper("Celestial ribbon segments", this.KAsInt());
         Obf_258fd3b6.ItemStackHelper("Celestial culled flights", this.L - this.b);
         Obf_258fd3b6.aAsVoid("Celestial prepare", i);
      }
   }

   public static double nAsDouble(double arg0, double arg2) {
      return RDoubleOps.RDoubleOps(arg0 / 0.22) * RDoubleOps.RDoubleOps((arg2 - arg0) / 0.45);
   }

   public boolean lAsBoolean() {
      return this.l;
   }

   public boolean aAsBoolean() {
      return this.M.oAsBoolean();
   }

   public void EAsVoid(EffectGeometryRenderer arg1, boolean arg2) {
      if (!arg2 || this.l) {
         this.M.ChunkRegionHelper(arg1, this.O, this.B, arg2);
         arg1.blend(ParticleEmitterConfig.Type_g.ADDITIVE);

         for (int i = 0; i < this.b; i++) {
            CelestialEffectEngine.Type_c celestialeffectengine$type_c = this.r[i];

            for (int j = 1; j < celestialeffectengine$type_c.i; j++) {
               class_243 class_243 = celestialeffectengine$type_c.u[j - 1];
               class_243 class_243x = celestialeffectengine$type_c.u[j];
               double d0 = 1.0 - (j - 1.0) / (celestialeffectengine$type_c.i - 1);
               double PDoubleOps = 1.0 - (double)j / (celestialeffectengine$type_c.i - 1);
               double d2 = celestialeffectengine$type_c.y * (celestialeffectengine$type_c.Q ? 0.08 + 0.92 * d0 : 1.0);
               double d3 = celestialeffectengine$type_c.y * (celestialeffectengine$type_c.Q ? 0.08 + 0.92 * PDoubleOps : 0.2);
               int k = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(celestialeffectengine$type_c.J, celestialeffectengine$type_c.G, d0), d0);
               int l = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(celestialeffectengine$type_c.J, celestialeffectengine$type_c.G, PDoubleOps), PDoubleOps);
               arg1.ZAsVoid(
                  class_243.field_1352,
                  class_243.field_1351,
                  class_243.field_1350,
                  class_243x.field_1352,
                  class_243x.field_1351,
                  class_243x.field_1350,
                  d2 * 3.0,
                  d3 * 3.0,
                  Obf_fb0f88b2.pAsInt(k, 0.15),
                  Obf_fb0f88b2.pAsInt(l, 0.15)
               );
               arg1.ZAsVoid(
                  class_243.field_1352,
                  class_243.field_1351,
                  class_243.field_1350,
                  class_243x.field_1352,
                  class_243x.field_1351,
                  class_243x.field_1350,
                  d2,
                  d3,
                  k,
                  l
               );
               if (celestialeffectengine$type_c.Q) {
                  arg1.ZAsVoid(
                     class_243.field_1352,
                     class_243.field_1351,
                     class_243.field_1350,
                     class_243x.field_1352,
                     class_243x.field_1351,
                     class_243x.field_1350,
                     d2 * 0.26,
                     d3 * 0.26,
                     Obf_fb0f88b2.xAsInt(k, k & 0xFF000000 | 16777215, 0.75),
                     Obf_fb0f88b2.xAsInt(l, l & 0xFF000000 | 16777215, 0.75)
                  );
               }
            }

            if (celestialeffectengine$type_c.Q) {
               class_243 class_243 = celestialeffectengine$type_c.u[0];
               arg1.cAsVoid(
                  class_243.field_1352,
                  class_243.field_1351,
                  class_243.field_1350,
                  celestialeffectengine$type_c.y * 1.5,
                  0.0,
                  celestialeffectengine$type_c.G,
                  ParticleEmitterEngine.Type_a.Glow,
                  0.0,
                  0.0,
                  0.0
               );
            }
         }

         arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
      }
   }

   public int LAsInt() {
      return this.L;
   }

   public int ZAsInt() {
      return this.M.UAsInt();
   }

   public int VAsInt() {
      int i = 0;

      for (int j = 0; j < this.L; j++) {
         i += this.X[j].P;
      }

      return i;
   }

   public int oAsInt() {
      return this.b;
   }

   public int KAsInt() {
      int i = 0;

      for (int j = 0; j < this.b; j++) {
         i += Math.max(0, this.r[j].i - 1);
      }

      return i;
   }

   public int kAsInt() {
      return this.F;
   }

   public int rAsInt() {
      return this.I;
   }

   public int OAsInt() {
      return this.g;
   }

   public class_243 uAsVec3d(int arg1) {
      return this.X[arg1].m;
   }

   public class_243 wAsVec3d(int arg1) {
      return this.X[arg1].E;
   }

   private static final class Type_c {
      final class_243[] u = new class_243[13];
      int i;
      int G;
      int J;
      double y;
      boolean Q;
   }

   public record Type_i(
      CelestialEffectEngine.Type_z style,
      double density,
      double radius,
      double speed,
      double size,
      double wind,
      double distance,
      int primary,
      int secondary,
      boolean bloom,
      boolean impacts,
      int maximum
   ) {
   }

   private static final class Type_r {
      class_243 m;
      class_243 S;
      class_243 E;
      final class_243[] o = new class_243[12];
      int P;
      double H;
      double A;
      double r;
      double e;
      double d;
      double t;
      boolean k;
      boolean I;
      BlockRaycastHelper.Type_l D;
   }

   public static enum Type_z {
      METEOR_SHOWER,
      STARDUST,
      ASTRAL_RAIN;
   }
}

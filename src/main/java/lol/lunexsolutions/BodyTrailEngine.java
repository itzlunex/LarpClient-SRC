package lol.lunexsolutions;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.class_243;

public final class BodyTrailEngine {
   static final int m = 128;
   static final int a = 16;
   static final int y = 8;
   static final int n = 3;
   static final int u = 382;
   private final Map<Integer, BodyTrailEngine.Type_l> Z = new LinkedHashMap<>();
   private long S;
   private boolean J;
   private ParticleEmitterConfig.Type_g s = ParticleEmitterConfig.Type_g.ADDITIVE;
   public BodyTrailEngine.Type_i l = BodyTrailEngine.Type_i.AURA;
   public RibbonTrailEngine.Type_b R = RibbonTrailEngine.Type_b.TAPER_TAIL;
   public RDoubleOps.Type_r b = RDoubleOps.Type_r.LINEAR;
   public double U = 1.2;
   public double x = 0.12;
   public boolean v = true;
   public boolean O = true;
   public int w;
   public int c;

   public BodyTrailEngine() {
      this.w = AutoCloseableResource.w;
      this.c = AutoCloseableResource.Q;
      ClientLog.GenericVoidOps("Trails", "Body trail engine initialized: {} sources, {} points per source", 16, 128);
   }

   public boolean gAsBoolean() {
      return this.Z.isEmpty();
   }

   public int VAsInt() {
      return this.Z.size();
   }

   public int mAsInt() {
      return this.Z.values().stream().mapToInt(arg0 -> arg0.O).sum();
   }

   public boolean QAsBoolean() {
      return this.J;
   }

   public void WAsVoid() {
      this.Z.clear();
      this.S = 0L;
      this.J = false;
   }

   public void bAsVoid() {
      this.S++;
      this.Z.values().removeIf(arg1 -> {
         while (arg1.O > 0 && this.S - arg1.s[arg1.Q] > this.U * 20.0) {
            arg1.Q = (arg1.Q + 1) % 128;
            arg1.O--;
         }

         return arg1.O == 0;
      });
   }

   public void nAsVoid(int arg1, class_243 arg2, double arg3, double arg5) {
      if (Double.isFinite(arg2.field_1352)
         && Double.isFinite(arg2.field_1351)
         && Double.isFinite(arg2.field_1350)
         && Double.isFinite(arg3)
         && Double.isFinite(arg5)) {
         arg3 = Math.clamp(arg3, 0.1, 6.0);
         arg5 = Math.clamp(arg5, 0.1, 4.0);
         BodyTrailEngine.Type_l bodytrailengine$type_l = this.Z.get(arg1);
         if (bodytrailengine$type_l == null) {
            if (this.Z.size() >= 16) {
               return;
            }

            bodytrailengine$type_l = new BodyTrailEngine.Type_l();
            this.Z.put(arg1, bodytrailengine$type_l);
         }

         double d0 = bodytrailengine$type_l.x;
         if (bodytrailengine$type_l.O > 0) {
            int i = (bodytrailengine$type_l.Q + bodytrailengine$type_l.O - 1) % 128;
            double PDoubleOps = bodytrailengine$type_l.e[i].method_1025(arg2);
            if (PDoubleOps > 64.0) {
               bodytrailengine$type_l.Q = bodytrailengine$type_l.O = 0;
            } else {
               if (PDoubleOps < 4.0E-4 && Math.abs(bodytrailengine$type_l.b[i] - arg3) < 0.02) {
                  return;
               }

               d0 += Math.sqrt(PDoubleOps);
            }
         }

         if (bodytrailengine$type_l.O == 128) {
            bodytrailengine$type_l.Q = (bodytrailengine$type_l.Q + 1) % 128;
            bodytrailengine$type_l.O--;
         }

         int j = (bodytrailengine$type_l.Q + bodytrailengine$type_l.O++) % 128;
         bodytrailengine$type_l.e[j] = arg2;
         bodytrailengine$type_l.b[j] = arg3;
         bodytrailengine$type_l.R[j] = arg5;
         bodytrailengine$type_l.T[j] = bodytrailengine$type_l.x = d0;
         bodytrailengine$type_l.s[j] = this.S;
      }
   }

   public void ZAsVoid(class_243 arg1, float arg2) {
      this.J = false;
      this.s = this.l == BodyTrailEngine.Type_i.SILK ? ParticleEmitterConfig.Type_g.ALPHA : ParticleEmitterConfig.Type_g.ADDITIVE;
      double d0 = JDoubleOps.RDoubleOps();

      for (BodyTrailEngine.Type_l bodytrailengine$type_l : this.Z.values()) {
         bodytrailengine$type_l.W = false;
         bodytrailengine$type_l.o = bodytrailengine$type_l.G = 0;
         this.qAsVoid(bodytrailengine$type_l, arg2);
         if (bodytrailengine$type_l.p >= 2) {
            switch (this.l) {
               case SILK:
                  this.cAsVoid(bodytrailengine$type_l, arg1, d0);
                  break;
               case AURA:
                  this.qAsVoid(bodytrailengine$type_l, arg1, d0);
                  break;
               case COMET:
                  this.VAsVoid(bodytrailengine$type_l, arg1, d0);
                  break;
               case HELIX:
                  this.GenericVoidOps(bodytrailengine$type_l, arg1, d0);
                  break;
               case STARDUST:
                  this.QuaternionDoubleMath(bodytrailengine$type_l, arg1, d0);
            }

            for (int i = 0; i < bodytrailengine$type_l.o; i++) {
               RibbonCapacity.Type_v ribboncapacity$type_v = bodytrailengine$type_l.g[i];
               if (this.R != RibbonTrailEngine.Type_b.CONSTANT) {
                  ribboncapacity$type_v.zAsVoid();
               }

               ribboncapacity$type_v.aAsVoid(arg1);
               bodytrailengine$type_l.M[i] = LAsBoolean(ribboncapacity$type_v, arg1);
               bodytrailengine$type_l.W = bodytrailengine$type_l.W | bodytrailengine$type_l.M[i];
            }

            if (this.v && bodytrailengine$type_l.W) {
               this.J = true;
            }
         }
      }
   }

   public void EAsVoid(EffectGeometryRenderer arg1, boolean arg2) {
      if (!arg2 || this.v) {
         long i = Obf_258fd3b6.RAsLong();
         arg1.blend(this.s);

         for (BodyTrailEngine.Type_l bodytrailengine$type_l : this.Z.values()) {
            if (bodytrailengine$type_l.W) {
               for (int j = 0; j < bodytrailengine$type_l.o; j++) {
                  if (bodytrailengine$type_l.M[j]) {
                     if (bodytrailengine$type_l.F[j] >= 0.0) {
                        arg1.ChunkRegionHelper(bodytrailengine$type_l.g[j], bodytrailengine$type_l.F[j]);
                     } else {
                        arg1.hAsVoid(bodytrailengine$type_l.g[j], bodytrailengine$type_l.Y[j]);
                     }
                  }
               }
            }
         }

         arg1.blend(ParticleEmitterConfig.Type_g.ADDITIVE);

         for (BodyTrailEngine.Type_l bodytrailengine$type_l1 : this.Z.values()) {
            if (bodytrailengine$type_l1.W) {
               for (int l = 0; l < bodytrailengine$type_l1.G; l++) {
                  class_243 class_243 = bodytrailengine$type_l1.I[l];
                  int k = bodytrailengine$type_l1.V[l];
                  double d0 = bodytrailengine$type_l1.m[l];
                  arg1.cAsVoid(
                     class_243.field_1352,
                     class_243.field_1351,
                     class_243.field_1350,
                     d0,
                     0.0,
                     Obf_fb0f88b2.pAsInt(k, 0.32),
                     ParticleEmitterEngine.Type_a.Glow,
                     0.0,
                     0.0,
                     0.0
                  );
                  arg1.cAsVoid(
                     class_243.field_1352,
                     class_243.field_1351,
                     class_243.field_1350,
                     d0 * 0.32,
                     0.0,
                     Obf_fb0f88b2.xAsInt(k, k & 0xFF000000 | 16777215, 0.7),
                     ParticleEmitterEngine.Type_a.Glow,
                     0.0,
                     0.0,
                     0.0
                  );
               }
            }
         }

         arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
         Obf_258fd3b6.aAsVoid("Body Trails", i);
      }
   }

   private void qAsVoid(BodyTrailEngine.Type_l arg1, float arg2) {
      arg1.p = 0;
      if (arg1.O != 0) {
         int i = this.O ? 3 : 1;

         for (int j = 1; j < arg1.O; j++) {
            int k = (arg1.Q + j - 1) % 128;
            int l = (arg1.Q + j) % 128;
            class_243 class_243 = arg1.e[k];
            class_243 class_243x = arg1.e[l];
            double d0 = arg1.b[l];
            double PDoubleOps = arg1.R[l];
            double d2 = arg1.T[l];
            if (j == arg1.O - 1 && arg1.s[l] == this.S) {
               class_243x = class_243.method_35590(class_243x, arg2);
               d0 = arg1.b[k] + (d0 - arg1.b[k]) * arg2;
               PDoubleOps = arg1.R[k] + (PDoubleOps - arg1.R[k]) * arg2;
               d2 = arg1.T[k] + (d2 - arg1.T[k]) * arg2;
            }

            double d3 = this.YAsDouble(arg1.s[k], arg2);
            double VoidPredicate3 = this.YAsDouble(arg1.s[l], arg2);
            if (j == 1) {
               this.ChunkRegionHelper(arg1, class_243, arg1.b[k], arg1.R[k], d3, arg1.T[k]);
            }

            if (i > 1) {
               class_243 class_243xx = j > 1 ? arg1.e[(arg1.Q + j - 2) % 128] : class_243.method_1019(class_243.method_1020(class_243x));
               class_243 class_243xxx = j < arg1.O - 1 ? arg1.e[(arg1.Q + j + 1) % 128] : class_243x.method_1019(class_243x.method_1020(class_243));
               arg1.S.QuaternionDoubleMath(class_243xx, class_243, class_243x, class_243xxx);
            }

            for (int j1 = 1; j1 <= i; j1++) {
               double d6 = (double)j1 / i;
               this.ChunkRegionHelper(
                  arg1,
                  i == 1 ? class_243x : arg1.S.hAsVec3d(d6),
                  arg1.b[k] + (d0 - arg1.b[k]) * d6,
                  arg1.R[k] + (PDoubleOps - arg1.R[k]) * d6,
                  d3 + (VoidPredicate3 - d3) * d6,
                  arg1.T[k] + (d2 - arg1.T[k]) * d6
               );
            }
         }

         class_243 class_243xx = null;

         for (int i1 = 0; i1 < arg1.p; i1++) {
            class_243 class_243xxx = arg1.D[Math.min(i1 + 1, arg1.p - 1)].method_1020(arg1.D[Math.max(i1 - 1, 0)]);
            double Obf_37bd83b7 = Math.sqrt(class_243xxx.field_1352 * class_243xxx.field_1352 + class_243xxx.field_1350 * class_243xxx.field_1350);
            class_243 class_243xxxx = Obf_37bd83b7 < 1.0E-6
               ? (class_243xx != null ? class_243xx : new class_243(1.0, 0.0, 0.0))
               : new class_243(-class_243xxx.field_1350 / Obf_37bd83b7, 0.0, class_243xxx.field_1352 / Obf_37bd83b7);
            if (class_243xx != null && class_243xxxx.method_1026(class_243xx) < 0.0) {
               class_243xxxx = class_243xxxx.method_1021(-1.0);
            }

            class_243xx = class_243xxxx;
            arg1.N[i1] = class_243xxxx;
         }
      }
   }

   private void ChunkRegionHelper(BodyTrailEngine.Type_l arg1, class_243 arg2, double arg3, double arg5, double arg7, double arg9) {
      int i = arg1.p++;
      arg1.D[i] = arg2;
      arg1.r[i] = arg3;
      arg1.l[i] = arg5;
      arg1.J[i] = arg7;
      arg1.n[i] = arg9;
   }

   private double YAsDouble(long arg1, float arg3) {
      return Math.clamp(1.0 - ((float)this.S + arg3 - (float)arg1) / (this.U * 20.0), 0.0, 1.0);
   }

   private void cAsVoid(BodyTrailEngine.Type_l arg1, class_243 arg2, double arg3) {
      this.ZAsVoid(arg1, arg2, 4, 0.1, 0.0, 0.0, arg3, false);
      double[] adouble = new double[]{0.16, 0.52, 0.88};

      for (int i = 0; i < adouble.length; i++) {
         RibbonCapacity.Type_v ribboncapacity$type_v = this.nAsRn_Type_v(arg1, 0.55, false);

         for (int j = 0; j < arg1.p; j++) {
            double d0 = arg1.J[j];
            double PDoubleOps = arg1.r[j];
            double d2 = arg1.n[j];
            double d3 = 1.0 - d0;
            double VoidPredicate3 = PDoubleOps * adouble[i] + Math.sin(d2 * 2.4 + i * 2.1 - arg3 * 1.6) * 0.09 * PDoubleOps * d3;
            double Obf_37bd83b7 = Math.cos(d2 * 1.8 + i * 1.7 - arg3 * 1.2) * 0.16 * d3;
            int k = Obf_fb0f88b2.xAsInt(this.aAsInt(d0), Obf_fb0f88b2.xAsInt(this.w, this.c, 0.5), i * 0.18);
            this.kAsVoid(ribboncapacity$type_v, arg1, j, VoidPredicate3, Obf_37bd83b7, this.x * 1.15 * this.SAsDouble(d0), k, 0.9 * this.b.fAsDouble(1.0 - d0), arg2);
         }
      }
   }

   private void qAsVoid(BodyTrailEngine.Type_l arg1, class_243 arg2, double arg3) {
      this.ZAsVoid(arg1, arg2, 6, 0.24, 3.2, 5.0, arg3, true);

      for (int i = 0; i < 2; i++) {
         RibbonCapacity.Type_v ribboncapacity$type_v = this.nAsRn_Type_v(arg1, -1.0, true);

         for (int j = 0; j < arg1.p; j++) {
            double d0 = arg1.J[j];
            double PDoubleOps = arg1.r[j];
            double d2 = Math.min(1.0, this.SAsDouble(d0));
            double d3 = i == 0 ? PDoubleOps * 0.97 : PDoubleOps * 0.04;
            double VoidPredicate3 = PDoubleOps * 0.5;
            double Obf_37bd83b7 = VoidPredicate3 + (d3 - VoidPredicate3) * (0.25 + 0.75 * d2);
            this.kAsVoid(ribboncapacity$type_v, arg1, j, Obf_37bd83b7, 0.0, this.x * 0.55 * this.SAsDouble(d0), this.aAsInt(d0), this.b.fAsDouble(1.0 - d0), arg2);
         }
      }
   }

   private void VAsVoid(BodyTrailEngine.Type_l arg1, class_243 arg2, double arg3) {
      double[] adouble = new double[]{-1.0, 0.0, 1.0};

      for (double d0 : adouble) {
         RibbonCapacity.Type_v ribboncapacity$type_v = this.nAsRn_Type_v(arg1, 0.0, false);

         for (int i = 0; i < arg1.p; i++) {
            double PDoubleOps = arg1.J[i];
            double d2 = arg1.r[i];
            double d3 = PDoubleOps * PDoubleOps;
            this.kAsVoid(
               ribboncapacity$type_v, arg1, i, d2 * (0.55 + d0 * 0.32 * d3), 0.0, d2 * 0.42 * d3, this.aAsInt(PDoubleOps), 0.13 * this.b.fAsDouble(1.0 - PDoubleOps), arg2
            );
         }
      }

      for (int j = 0; j < 2; j++) {
         RibbonCapacity.Type_v ribboncapacity$type_v2 = this.nAsRn_Type_v(arg1, -1.0, true);

         for (int i1 = 0; i1 < arg1.p; i1++) {
            double Obf_37bd83b7 = arg1.J[i1];
            double d6 = arg1.r[i1];
            double Obf_e9a65e8b = arg1.n[i1];
            double d8 = 1.0 - Obf_37bd83b7;
            double d9 = Obf_e9a65e8b * 3.0 + j * 3.141592653589793 - arg3 * 3.0;
            this.kAsVoid(
               ribboncapacity$type_v2,
               arg1,
               i1,
               d6 * 0.55 + Math.cos(d9) * 0.22 * d6 * d8,
               Math.sin(d9) * 0.3 * d8,
               this.x * 0.4 * this.SAsDouble(Obf_37bd83b7),
               Obf_fb0f88b2.xAsInt(this.aAsInt(Obf_37bd83b7), this.c, 0.3),
               0.8 * this.b.fAsDouble(1.0 - Obf_37bd83b7),
               arg2
            );
         }
      }

      RibbonCapacity.Type_v ribboncapacity$type_v1 = this.nAsRn_Type_v(arg1, -1.0, true);

      for (int k = 0; k < arg1.p; k++) {
         double VoidPredicate3 = arg1.J[k];
         this.kAsVoid(
            ribboncapacity$type_v1,
            arg1,
            k,
            arg1.r[k] * 0.55,
            0.0,
            this.x * 2.2 * this.SAsDouble(VoidPredicate3),
            this.aAsInt(VoidPredicate3),
            (0.4 + 0.6 * VoidPredicate3) * this.b.fAsDouble(1.0 - VoidPredicate3),
            arg2
         );
      }

      int l = arg1.p - 1;
      this.rAsVoid(arg1, arg1.D[l].method_1031(0.0, arg1.r[l] * 0.55, 0.0), this.w, arg1.r[l] * 0.3, arg2);
   }

   private void GenericVoidOps(BodyTrailEngine.Type_l arg1, class_243 arg2, double arg3) {
      RibbonCapacity.Type_v ribboncapacity$type_v = this.nAsRn_Type_v(arg1, 0.0, false);

      for (int i = 0; i < arg1.p; i++) {
         double d0 = arg1.J[i];
         this.kAsVoid(
            ribboncapacity$type_v,
            arg1,
            i,
            arg1.r[i] * 0.5,
            0.0,
            arg1.r[i] * 0.3 * Math.min(1.0, this.SAsDouble(d0) + 0.2),
            this.aAsInt(d0),
            0.12 * this.b.fAsDouble(1.0 - d0),
            arg2
         );
      }

      for (int l = 0; l < 2; l++) {
         RibbonCapacity.Type_v ribboncapacity$type_v1 = this.nAsRn_Type_v(arg1, -1.0, true);
         class_243 class_243 = null;

         for (int j = 0; j < arg1.p; j++) {
            double PDoubleOps = arg1.J[j];
            double d2 = arg1.r[j];
            double d3 = arg1.n[j];
            double VoidPredicate3 = 0.6 + 0.4 * PDoubleOps;
            double Obf_37bd83b7 = d3 * 2.4 + l * 3.141592653589793 - arg3 * 2.4;
            double d6 = 0.46 * d2 * VoidPredicate3;
            double Obf_e9a65e8b = Math.max(arg1.l[j] * 0.8, 0.45) * VoidPredicate3;
            int k = l == 0 ? this.aAsInt(PDoubleOps) : Obf_fb0f88b2.xAsInt(this.w, this.c, PDoubleOps);
            this.kAsVoid(
               ribboncapacity$type_v1,
               arg1,
               j,
               d2 * 0.5 + Math.cos(Obf_37bd83b7) * d6,
               Math.sin(Obf_37bd83b7) * Obf_e9a65e8b,
               this.x * 0.75 * this.SAsDouble(PDoubleOps),
               k,
               this.b.fAsDouble(1.0 - PDoubleOps),
               arg2
            );
            class_243 = ribboncapacity$type_v1.W[ribboncapacity$type_v1.B - 1];
         }

         if (class_243 != null) {
            this.rAsVoid(arg1, class_243, l == 0 ? this.w : this.c, 0.16, arg2);
         }
      }
   }

   private void QuaternionDoubleMath(BodyTrailEngine.Type_l arg1, class_243 arg2, double arg3) {
      this.ZAsVoid(arg1, arg2, 4, 0.07, 7.0, 3.0, arg3, true);
   }

   private void ZAsVoid(BodyTrailEngine.Type_l arg1, class_243 arg2, int arg3, double arg4, double arg6, double arg8, double arg10, boolean arg12) {
      for (int i = 0; i < arg3; i++) {
         RibbonCapacity.Type_v ribboncapacity$type_v = this.nAsRn_Type_v(arg1, 0.0, false);
         double d0 = (i + 0.5) / arg3;
         double PDoubleOps = Math.abs(d0 * 2.0 - 1.0);
         double d2 = arg12 ? 0.55 + 0.45 * PDoubleOps * PDoubleOps : 1.0;

         for (int j = 0; j < arg1.p; j++) {
            double d3 = arg1.J[j];
            double VoidPredicate3 = arg1.r[j];
            double Obf_37bd83b7 = arg1.n[j];
            double d6 = 0.3 + 0.7 * Math.min(1.0, this.SAsDouble(d3));
            double Obf_e9a65e8b = VoidPredicate3 * 0.5 + (d0 - 0.5) * VoidPredicate3 * d6;
            double d8 = arg6 == 0.0 ? 1.0 : 0.7 + 0.3 * Math.sin(Obf_37bd83b7 * arg6 - arg10 * arg8 + i * 0.9);
            this.kAsVoid(ribboncapacity$type_v, arg1, j, Obf_e9a65e8b, 0.0, 2.0 * VoidPredicate3 / arg3 * d6, this.aAsInt(d3), arg4 * d2 * d8 * this.b.fAsDouble(1.0 - d3), arg2);
         }
      }
   }

   private RibbonCapacity.Type_v nAsRn_Type_v(BodyTrailEngine.Type_l arg1, double arg2, boolean arg4) {
      int i = arg1.o++;
      if (arg1.g[i] == null) {
         arg1.g[i] = new RibbonCapacity.Type_v(382);
      }

      RibbonCapacity.Type_v ribboncapacity$type_v = arg1.g[i];
      ribboncapacity$type_v.rAsVoid();
      ribboncapacity$type_v.i = 4096.0;
      arg1.F[i] = arg2;
      arg1.Y[i] = arg4;
      return ribboncapacity$type_v;
   }

   private void kAsVoid(
      RibbonCapacity.Type_v arg1, BodyTrailEngine.Type_l arg2, int arg3, double arg4, double arg6, double arg8, int arg10, double arg11, class_243 arg13
   ) {
      class_243 class_243 = arg2.N[arg3];
      class_243 class_243x = arg2.D[arg3];
      class_243 class_243xx = new class_243(
         class_243x.field_1352 + class_243.field_1352 * arg6, class_243x.field_1351 + arg4, class_243x.field_1350 + class_243.field_1350 * arg6
      );
      arg1.bAsVoid(class_243xx, Math.max(0.0, arg8), Obf_fb0f88b2.pAsInt(arg10, Math.clamp(arg11, 0.0, 1.0) * sAsDouble(class_243xx, arg13)));
   }

   private void rAsVoid(BodyTrailEngine.Type_l arg1, class_243 arg2, int arg3, double arg4, class_243 arg6) {
      double d0 = sAsDouble(arg2, arg6);
      if (!(d0 <= 0.0) && arg1.G < arg1.I.length) {
         int i = arg1.G++;
         arg1.I[i] = arg2;
         arg1.V[i] = Obf_fb0f88b2.pAsInt(arg3, d0);
         arg1.m[i] = arg4;
      }
   }

   static double sAsDouble(class_243 arg0, class_243 arg1) {
      return RDoubleOps.RDoubleOps((arg0.method_1022(arg1) - 0.6) / 1.4);
   }

   private int aAsInt(double arg1) {
      return Obf_fb0f88b2.xAsInt(this.c, this.w, arg1);
   }

   private double SAsDouble(double arg1) {
      return switch (this.R) {
         case CONSTANT -> 1.0;
         case TAPER_TAIL -> arg1 * arg1;
         case TAPER_BOTH -> Math.sin(3.141592653589793 * arg1);
         case HEAD_HEAVY -> Math.pow(arg1, 3.0) * 1.4;
      };
   }

   private static boolean LAsBoolean(RibbonCapacity.Type_v arg0, class_243 arg1) {
      for (int i = 1; i < arg0.B; i++) {
         if (arg0.W[i - 1].method_1025(arg1) <= arg0.i
            && arg0.W[i - 1].method_1025(arg0.W[i]) >= 1.0E-10
            && (arg0.D[i - 1] > 0.0 || arg0.D[i] > 0.0)
            && (arg0.O[i - 1] >>> 24 > 0 || arg0.O[i] >>> 24 > 0)) {
            return true;
         }
      }

      return false;
   }

   RibbonCapacity.Type_v pAsRn_Type_v(int arg1, int arg2) {
      BodyTrailEngine.Type_l bodytrailengine$type_l = this.Z.get(arg1);
      return bodytrailengine$type_l != null && arg2 < bodytrailengine$type_l.o ? bodytrailengine$type_l.g[arg2] : null;
   }

   int rAsInt(int arg1) {
      BodyTrailEngine.Type_l bodytrailengine$type_l = this.Z.get(arg1);
      return bodytrailengine$type_l == null ? 0 : bodytrailengine$type_l.o;
   }

   public static enum Type_i {
      SILK,
      AURA,
      COMET,
      HELIX,
      STARDUST;
   }

   private static final class Type_l {
      final class_243[] e = new class_243[128];
      final double[] b = new double[128];
      final double[] R = new double[128];
      final double[] T = new double[128];
      final long[] s = new long[128];
      int Q;
      int O;
      double x;
      final class_243[] D = new class_243[382];
      final class_243[] N = new class_243[382];
      final double[] r = new double[382];
      final double[] l = new double[382];
      final double[] J = new double[382];
      final double[] n = new double[382];
      int p;
      final RibbonCapacity.Type_f S = new RibbonCapacity.Type_f();
      final RibbonCapacity.Type_v[] g = new RibbonCapacity.Type_v[8];
      final double[] F = new double[8];
      final boolean[] Y = new boolean[8];
      final boolean[] M = new boolean[8];
      int o;
      final class_243[] I = new class_243[2];
      final int[] V = new int[2];
      final double[] m = new double[2];
      int G;
      boolean W;
   }
}

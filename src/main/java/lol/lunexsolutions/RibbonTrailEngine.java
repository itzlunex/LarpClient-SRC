package lol.lunexsolutions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.class_243;

public final class RibbonTrailEngine {
   private static final int I = 128;
   private static final int y = 32;
   private final Map<Integer, RibbonTrailEngine.Type_y> D = new LinkedHashMap<>();
   private long M;
   public RibbonTrailEngine.Type_b N = RibbonTrailEngine.Type_b.TAPER_TAIL;
   public RDoubleOps.Type_r u = RDoubleOps.Type_r.LINEAR;
   public ParticleEmitterConfig.Type_g d = ParticleEmitterConfig.Type_g.ALPHA;
   public double i = 1.2;
   public double c = 0.12;
   public boolean A = true;
   public boolean h = true;
   public boolean x;
   private boolean G;
   public int g = AutoCloseableResource.w;
   public int z = AutoCloseableResource.Q;

   public RibbonTrailEngine() {
      ClientLog.GenericVoidOps("Trails", "Ribbon engine initialized: 32 sources, 128 points per source");
   }

   public boolean CAsBoolean() {
      for (RibbonTrailEngine.Type_y ribbontrailengine$type_y : this.D.values()) {
         if (ribbontrailengine$type_y.w == null ? this.A : ribbontrailengine$type_y.w.glow()) {
            return true;
         }
      }

      return false;
   }

   public boolean lAsBoolean() {
      return this.G;
   }

   public boolean uAsBoolean() {
      return this.D.isEmpty();
   }

   public int KAsInt() {
      return this.D.size();
   }

   public int rAsInt() {
      return this.D.values().stream().mapToInt(arg0 -> arg0.V).sum();
   }

   public void ItemStackHelper() {
      this.D.clear();
      this.M = 0L;
      this.G = false;
   }

   public void tAsVoid(int arg1) {
      this.D.remove(arg1);
   }

   public void DAsVoid() {
      this.M++;
      this.D.values().removeIf(arg1 -> {
         while (arg1.V > 0 && this.M - arg1.v[arg1.E] > (arg1.w == null ? this.i : arg1.w.lifetime()) * 20.0) {
            arg1.E = (arg1.E + 1) % 128;
            arg1.V--;
         }

         return arg1.V == 0;
      });
   }

   public void gAsVoid(int arg1, class_243 arg2) {
      RibbonTrailEngine.Type_y ribbontrailengine$type_y = this.D.get(arg1);
      if (ribbontrailengine$type_y == null) {
         if (this.D.size() >= 32) {
            return;
         }

         ribbontrailengine$type_y = new RibbonTrailEngine.Type_y();
         this.D.put(arg1, ribbontrailengine$type_y);
      }

      if (ribbontrailengine$type_y.V > 0) {
         class_243 class_243 = ribbontrailengine$type_y.F[(ribbontrailengine$type_y.E + ribbontrailengine$type_y.V - 1) % 128];
         double d0 = class_243.method_1025(arg2);
         if (d0 > 64.0) {
            ribbontrailengine$type_y.E = ribbontrailengine$type_y.V = 0;
         } else if (d0 < 4.0E-4) {
            return;
         }
      }

      if (ribbontrailengine$type_y.V == 128) {
         ribbontrailengine$type_y.E = (ribbontrailengine$type_y.E + 1) % 128;
         ribbontrailengine$type_y.V--;
      }

      int i = (ribbontrailengine$type_y.E + ribbontrailengine$type_y.V++) % 128;
      ribbontrailengine$type_y.F[i] = arg2;
      ribbontrailengine$type_y.v[i] = this.M;
   }

   public void EmptyActionMarker(int arg1, class_243 arg2, RibbonTrailEngine.Type_f arg3) {
      this.gAsVoid(arg1, arg2);
      RibbonTrailEngine.Type_y ribbontrailengine$type_y = this.D.get(arg1);
      if (ribbontrailengine$type_y != null) {
         ribbontrailengine$type_y.w = arg3;
      }
   }

   public void Obf_863015af(class_243 arg1, float arg2) {
      this.G = false;
      double d0 = JDoubleOps.RDoubleOps();

      for (RibbonTrailEngine.Type_y ribbontrailengine$type_y : this.D.values()) {
         ribbontrailengine$type_y.P.rAsVoid();
         ribbontrailengine$type_y.P.i = 4096.0;
         RibbonTrailEngine.Type_f ribbontrailengine$type_f = ribbontrailengine$type_y.w;
         double PDoubleOps = ribbontrailengine$type_f == null ? this.i : ribbontrailengine$type_f.lifetime();
         double d2 = ribbontrailengine$type_f == null ? this.c : ribbontrailengine$type_f.width();
         int i = ribbontrailengine$type_f == null ? this.g : ribbontrailengine$type_f.from();
         int j = ribbontrailengine$type_f == null ? this.z : ribbontrailengine$type_f.to();
         boolean flag = ribbontrailengine$type_f == null ? this.h : ribbontrailengine$type_f.smoothing();
         RibbonTrailEngine.Type_b ribbontrailengine$type_b = ribbontrailengine$type_f == null ? this.N : ribbontrailengine$type_f.widthCurve();
         RDoubleOps.Type_r RDoubleOps$type_r = ribbontrailengine$type_f == null ? this.u : ribbontrailengine$type_f.alphaCurve();
         ribbontrailengine$type_y.o = ribbontrailengine$type_f == null ? this.d : ribbontrailengine$type_f.blend();
         ribbontrailengine$type_y.f = ribbontrailengine$type_f == null ? this.A : ribbontrailengine$type_f.glow();
         ribbontrailengine$type_y.h = this.x;

         for (int k = 1; k < ribbontrailengine$type_y.V; k++) {
            int l = (ribbontrailengine$type_y.E + k - 1) % 128;
            int i1 = (ribbontrailengine$type_y.E + k) % 128;
            class_243 class_243 = ribbontrailengine$type_y.F[l];
            class_243 class_243x = ribbontrailengine$type_y.F[i1];
            if (k == ribbontrailengine$type_y.V - 1 && ribbontrailengine$type_y.v[i1] == this.M) {
               class_243x = class_243.method_35590(class_243x, arg2);
            }

            double d3 = Math.clamp(1.0 - ((float)this.M + arg2 - (float)ribbontrailengine$type_y.v[l]) / (PDoubleOps * 20.0), 0.0, 1.0);
            double VoidPredicate3 = Math.clamp(1.0 - ((float)this.M + arg2 - (float)ribbontrailengine$type_y.v[i1]) / (PDoubleOps * 20.0), 0.0, 1.0);
            if (k == 1) {
               this.gAsVoid(ribbontrailengine$type_y.P, class_243, d3, i, j, RDoubleOps$type_r, ribbontrailengine$type_b, d2, d0);
            }

            int j1 = flag ? 4 : 1;
            if (j1 > 1) {
               class_243 class_243xx = k > 1
                  ? ribbontrailengine$type_y.F[(ribbontrailengine$type_y.E + k - 2) % 128]
                  : class_243.method_1019(class_243.method_1020(class_243x));
               class_243 class_243xxx = k < ribbontrailengine$type_y.V - 1
                  ? ribbontrailengine$type_y.F[(ribbontrailengine$type_y.E + k + 1) % 128]
                  : class_243x.method_1019(class_243x.method_1020(class_243));
               ribbontrailengine$type_y.I.QuaternionDoubleMath(class_243xx, class_243, class_243x, class_243xxx);
            }

            for (int k1 = 1; k1 <= j1; k1++) {
               double Obf_37bd83b7 = (double)k1 / j1;
               class_243 class_243xx = j1 == 1 ? class_243x : ribbontrailengine$type_y.I.hAsVec3d(Obf_37bd83b7);
               this.gAsVoid(ribbontrailengine$type_y.P, class_243xx, d3 + (VoidPredicate3 - d3) * Obf_37bd83b7, i, j, RDoubleOps$type_r, ribbontrailengine$type_b, d2, d0);
            }
         }

         if (ribbontrailengine$type_b != RibbonTrailEngine.Type_b.CONSTANT) {
            ribbontrailengine$type_y.P.zAsVoid();
         }

         ribbontrailengine$type_y.P.aAsVoid(arg1);
         ribbontrailengine$type_y.x = kAsBoolean(ribbontrailengine$type_y.P, arg1);
         if (ribbontrailengine$type_y.f && ribbontrailengine$type_y.x) {
            this.G = true;
         }
      }
   }

   private static boolean kAsBoolean(RibbonCapacity.Type_v arg0, class_243 arg1) {
      for (int i = 1; i < arg0.B; i++) {
         if (arg0.W[i - 1].method_1025(arg1) <= 4096.0
            && arg0.W[i - 1].method_1025(arg0.W[i]) >= 1.0E-10
            && (arg0.D[i - 1] > 0.0 || arg0.D[i] > 0.0)
            && (arg0.O[i - 1] >>> 24 > 0 || arg0.O[i] >>> 24 > 0)) {
            return true;
         }
      }

      return false;
   }

   private void gAsVoid(
      RibbonCapacity.Type_v arg1, class_243 arg2, double arg3, int arg5, int arg6, RDoubleOps.Type_r arg7, RibbonTrailEngine.Type_b arg8, double arg9, double arg11
   ) {
      int i = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg6, arg5, arg3), arg7.fAsDouble(1.0 - arg3));
      double d0 = arg9 * this.cAsDouble(arg3, arg8);
      if (this.x) {
         d0 *= (1.0 + 0.075 * Math.sin(arg2.field_1352 * 7.0 + arg2.field_1351 * 3.0 + arg2.field_1350 * 5.0 - arg11 * 1.7)) * (1.0 + 0.3 * arg3);
         i = Obf_fb0f88b2.pAsInt(i, arg3 * arg3);
      }

      arg1.bAsVoid(arg2, d0, i);
   }

   public void RAsVoid(EffectGeometryRenderer arg1, float arg2, boolean arg3) {
      long i = Obf_258fd3b6.RAsLong();

      for (RibbonTrailEngine.Type_y ribbontrailengine$type_y : this.D.values()) {
         if (ribbontrailengine$type_y.x && (!arg3 || ribbontrailengine$type_y.f)) {
            arg1.blend(ribbontrailengine$type_y.o);
            arg1.hAsVoid(ribbontrailengine$type_y.P, ribbontrailengine$type_y.h);
         }
      }

      arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
      Obf_258fd3b6.aAsVoid("Trails", i);
   }

   private double cAsDouble(double arg1, RibbonTrailEngine.Type_b arg3) {
      return switch (arg3) {
         case CONSTANT -> 1.0;
         case TAPER_TAIL -> arg1 * arg1;
         case TAPER_BOTH -> Math.sin(3.141592653589793 * arg1);
         case HEAD_HEAVY -> Math.pow(arg1, 3.0) * 1.4;
      };
   }

   public static enum Type_b {
      CONSTANT,
      TAPER_TAIL,
      TAPER_BOTH,
      HEAD_HEAVY;
   }

   public record Type_f(
      double lifetime,
      double width,
      int from,
      int to,
      boolean glow,
      boolean smoothing,
      ParticleEmitterConfig.Type_g blend,
      RibbonTrailEngine.Type_b widthCurve,
      RDoubleOps.Type_r alphaCurve
   ) {
      public Type_f(
         double lifetime,
         double width,
         int from,
         int to,
         boolean glow,
         boolean smoothing,
         ParticleEmitterConfig.Type_g blend,
         RibbonTrailEngine.Type_b widthCurve,
         RDoubleOps.Type_r alphaCurve
      ) {
         if (Double.isFinite(lifetime) && !(lifetime <= 0.0) && Double.isFinite(width) && !(width <= 0.0)) {
            Objects.requireNonNull(blend);
            Objects.requireNonNull(widthCurve);
            Objects.requireNonNull(alphaCurve);
            this.lifetime = lifetime;
            this.width = width;
            this.from = from;
            this.to = to;
            this.glow = glow;
            this.smoothing = smoothing;
            this.blend = blend;
            this.widthCurve = widthCurve;
            this.alphaCurve = alphaCurve;
         } else {
            throw new IllegalArgumentException("Trail lifetime and width must be finite and positive");
         }
      }
   }

   private static final class Type_y {
      final class_243[] F = new class_243[128];
      final long[] v = new long[128];
      int E;
      int V;
      RibbonTrailEngine.Type_f w;
      final RibbonCapacity.Type_v P = new RibbonCapacity.Type_v(512);
      final RibbonCapacity.Type_f I = new RibbonCapacity.Type_f();
      ParticleEmitterConfig.Type_g o;
      boolean f;
      boolean h;
      boolean x;
   }
}

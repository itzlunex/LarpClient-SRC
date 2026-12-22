package lol.lunexsolutions;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4604;

public final class ParticleEmitterEngine {
   private static final int Z = 2048;
   private final ParticleEmitterEngine.Type_y[] v = new ParticleEmitterEngine.Type_y[2048];
   private final Random K = new Random();
   private Int2IntOpenHashMap E;
   private int N;
   private int l;
   private int w;
   private int q;
   private final ParticleEmitterEngine.Type_m[] Q = new ParticleEmitterEngine.Type_m[2048];
   private final ParticleEmitterEngine.Type_m[] X = new ParticleEmitterEngine.Type_m[2048];
   private boolean T;
   private static final Comparator<ParticleEmitterEngine.Type_m> S = Comparator.<ParticleEmitterEngine.Type_m>comparingDouble(arg0 -> arg0.A).reversed();
   public int B = 2048;
   public double c = 64.0;

   public ParticleEmitterEngine() {
      for (int i = 0; i < 2048; i++) {
         this.v[i] = new ParticleEmitterEngine.Type_y();
         this.Q[i] = new ParticleEmitterEngine.Type_m();
      }

      ClientLog.GenericVoidOps("Particles", "Emitter engine initialized; capacity={}", 2048);
   }

   public int UAsInt() {
      return this.N;
   }

   public void JDoubleOps() {
      this.N = 0;
      if (this.E != null) {
         this.E.clear();
      }

      this.l = 0;
      this.w = this.q = 0;
      this.T = false;
   }

   public void zAsVoid(int arg1) {
      for (int i = this.N - 1; i >= 0; i--) {
         if (this.v[i].z == arg1) {
            this.iAsVoid(i);
         }
      }
   }

   private void iAsVoid(int arg1) {
      ParticleEmitterEngine.Type_y particleemitterengine$type_y = this.v[arg1];
      if (this.E != null) {
         int i = this.E.get(particleemitterengine$type_y.z) - 1;
         if (i == 0) {
            this.E.remove(particleemitterengine$type_y.z);
         } else {
            this.E.put(particleemitterengine$type_y.z, i);
         }
      }

      if (particleemitterengine$type_y.J) {
         this.l--;
      }

      this.v[arg1] = this.v[--this.N];
      this.v[this.N] = particleemitterengine$type_y;
   }

   public boolean xAsBoolean() {
      return this.l > 0;
   }

   private double DoubleFormatter(double arg1, double arg3) {
      return arg1 + this.K.nextDouble() * (arg3 - arg1);
   }

   public void pAsVoid(class_243 arg1, ParticleEmitterConfig arg2) {
      int i = Math.clamp((long)this.B, 0, 2048);
      int j = arg2.O < 2048 ? this.iAsInt(arg2.K) : 0;
      int k = Math.clamp((long)arg2.O, 0, 2048);
      int l = arg2.G ? this.iAsInt(arg2.K) : 0;
      double d0 = Math.cos(arg2.J * 0.05);
      double PDoubleOps = Math.sin(arg2.J * 0.05);

      for (int i1 = 0; i1 < Math.clamp((long)arg2.M, 0, 2048) && this.N < i && j++ < k; i1++) {
         ParticleEmitterEngine.Type_y particleemitterengine$type_y = this.v[this.N++];
         particleemitterengine$type_y.O = l++;
         double d2 = this.DoubleFormatter(0.0, 6.283185307179586);
         double d3 = Math.sqrt(this.K.nextDouble());
         double VoidPredicate3 = this.DoubleFormatter(-0.5, 0.5);
         double Obf_37bd83b7 = 0.0;
         double d6 = 0.0;
         switch (arg2.B) {
            case BOX:
               Obf_37bd83b7 = this.DoubleFormatter(-0.5, 0.5);
               d6 = this.DoubleFormatter(-0.5, 0.5);
               break;
            case SPHERE:
               double Obf_e9a65e8b = this.DoubleFormatter(-1.0, 1.0);
               double d8 = Math.cbrt(this.K.nextDouble()) * 0.5;
               double d9 = Math.sqrt(1.0 - Obf_e9a65e8b * Obf_e9a65e8b) * d8;
               Obf_37bd83b7 = Math.cos(d2) * d9;
               d6 = Math.sin(d2) * d9;
               VoidPredicate3 = Obf_e9a65e8b * d8;
               break;
            case CYLINDER:
               Obf_37bd83b7 = Math.cos(d2) * d3 * 0.5;
               d6 = Math.sin(d2) * d3 * 0.5;
               break;
            case RING:
               Obf_37bd83b7 = Math.cos(d2) * 0.5;
               d6 = Math.sin(d2) * 0.5;
               VoidPredicate3 = 0.0;
               break;
            case POINT:
               VoidPredicate3 = 0.0;
         }

         particleemitterengine$type_y.Z = particleemitterengine$type_y.Q = arg1.field_1352 + Obf_37bd83b7 * arg2.z;
         particleemitterengine$type_y.w = particleemitterengine$type_y.r = arg1.field_1351 + VoidPredicate3 * arg2.s;
         particleemitterengine$type_y.x = particleemitterengine$type_y.W = arg1.field_1350 + d6 * arg2.c;
         particleemitterengine$type_y.Y = this.DoubleFormatter(-1.0, 1.0) * arg2.w * arg2.Q + arg2.f + arg2.Z;
         particleemitterengine$type_y.A = this.DoubleFormatter(-1.0, 1.0) * arg2.w * arg2.Q + arg2.P;
         particleemitterengine$type_y.q = this.DoubleFormatter(arg2.G ? -1.0 : -0.4, 1.0) * arg2.w + arg2.b + arg2.e;
         particleemitterengine$type_y.u = -Math.max(0.0, arg2.N);
         particleemitterengine$type_y.T = Math.max(0.05, this.DoubleFormatter(arg2.x, arg2.v));
         particleemitterengine$type_y.j = Math.max(0.001, this.DoubleFormatter(arg2.g, arg2.R));
         if (arg2.E != ParticleEmitterConfig.Type_s.NONE && Double.isFinite(arg2.h)) {
            particleemitterengine$type_y.w = particleemitterengine$type_y.r = Math.max(
               particleemitterengine$type_y.w, arg2.h + particleemitterengine$type_y.j * 1.2 + 0.002
            );
         }

         particleemitterengine$type_y.p = d2;
         particleemitterengine$type_y.B = this.DoubleFormatter(Double.isFinite(arg2.T) ? arg2.T : -arg2.V, arg2.V);
         particleemitterengine$type_y.C = arg2.G;
         particleemitterengine$type_y.K = arg2.Y;
         particleemitterengine$type_y.N = arg2.l;
         particleemitterengine$type_y.Pr = this.DoubleFormatter(0.0, 6.283185307179586);
         particleemitterengine$type_y.h = particleemitterengine$type_y.Pr;
         particleemitterengine$type_y.a = arg2.C;
         particleemitterengine$type_y.M = arg2.r;
         particleemitterengine$type_y.e = 6.283185307179586 / Math.max(0.05, arg2.S);
         particleemitterengine$type_y.V = particleemitterengine$type_y.c = particleemitterengine$type_y.E = 0.0;
         if (particleemitterengine$type_y.a != 0.0 || particleemitterengine$type_y.M != 0.0) {
            particleemitterengine$type_y.V = Math.sin(particleemitterengine$type_y.h * 0.83) * particleemitterengine$type_y.M;
            particleemitterengine$type_y.c = Math.sin(particleemitterengine$type_y.h) * particleemitterengine$type_y.a;
            particleemitterengine$type_y.E = Math.cos(particleemitterengine$type_y.h * 0.67) * particleemitterengine$type_y.M;
            particleemitterengine$type_y.Z = particleemitterengine$type_y.Q = particleemitterengine$type_y.Q + particleemitterengine$type_y.V;
            particleemitterengine$type_y.w = particleemitterengine$type_y.r = particleemitterengine$type_y.r + particleemitterengine$type_y.c;
            particleemitterengine$type_y.x = particleemitterengine$type_y.W = particleemitterengine$type_y.W + particleemitterengine$type_y.E;
         }

         particleemitterengine$type_y.S = arg2.a;
         particleemitterengine$type_y.X = Math.exp(-Math.max(0.0, arg2.D) * 0.05);
         particleemitterengine$type_y.t = arg2.L;
         particleemitterengine$type_y.o = arg2.J;
         particleemitterengine$type_y.G = d0;
         particleemitterengine$type_y.s = PDoubleOps;
         particleemitterengine$type_y.H = arg2.t;
         particleemitterengine$type_y.m = arg2.o;
         particleemitterengine$type_y.y = arg2.j;
         particleemitterengine$type_y.b = arg2.q == ParticleEmitterEngine.Type_a.Cash ? arg2.I : Obf_fb0f88b2.xAsInt(arg2.I, arg2.A, this.K.nextDouble() * 0.35);
         particleemitterengine$type_y.d = arg2.A;
         particleemitterengine$type_y.J = arg2.i;
         if (particleemitterengine$type_y.J) {
            this.l++;
         }

         particleemitterengine$type_y.l = arg2.q;
         particleemitterengine$type_y.P = arg2.E;
         particleemitterengine$type_y.n = false;
         particleemitterengine$type_y.i = arg2.y.field_1352;
         particleemitterengine$type_y.U = arg2.y.field_1351;
         particleemitterengine$type_y.R = arg2.y.field_1350;
         particleemitterengine$type_y.I = particleemitterengine$type_y.f = particleemitterengine$type_y.L = particleemitterengine$type_y.F = 0.0;
         if (particleemitterengine$type_y.l == ParticleEmitterEngine.Type_a.Cash || particleemitterengine$type_y.l == ParticleEmitterEngine.Type_a.Shard) {
            particleemitterengine$type_y.I = this.DoubleFormatter(0.0, 6.283185307179586);
            particleemitterengine$type_y.f = this.DoubleFormatter(0.0, 6.283185307179586);
            particleemitterengine$type_y.L = this.DoubleFormatter(-2.4, 2.4);
            particleemitterengine$type_y.F = this.DoubleFormatter(-1.8, 1.8);
         }

         particleemitterengine$type_y.g = arg2.H;
         particleemitterengine$type_y.v = arg2.p;
         particleemitterengine$type_y.k = arg2.n;
         particleemitterengine$type_y.z = arg2.K;
         if (this.E != null) {
            this.E.addTo(particleemitterengine$type_y.z, 1);
         }

         particleemitterengine$type_y.D = Double.isFinite(arg2.d) ? Math.max(0.0, arg2.d) : Math.max(0.0, this.c);
      }
   }

   public void tAsVoid(class_243 arg1, ParticleEmitterEngine.Type_a arg2, int arg3, double arg4, double arg6, int arg8, int arg9, boolean arg10, double arg11) {
      ParticleEmitterConfig ParticleEmitterConfig = new ParticleEmitterConfig();
      ParticleEmitterConfig.q = arg2;
      ParticleEmitterConfig.M = arg3;
      ParticleEmitterConfig.g = ParticleEmitterConfig.R = arg4;
      ParticleEmitterConfig.x = ParticleEmitterConfig.v = arg6;
      ParticleEmitterConfig.I = arg8;
      ParticleEmitterConfig.A = arg9;
      ParticleEmitterConfig.i = arg10;
      ParticleEmitterConfig.p = arg4 * arg11;
      this.pAsVoid(arg1, ParticleEmitterConfig);
   }

   public void NAsVoid() {
      this.IAsVoid(1.0);
   }

   public void IAsVoid(double arg1) {
      this.eAsVoid(arg1, null);
   }

   public void eAsVoid(double arg1, BlockRaycastHelper.Type_a arg3) {
      if (Double.isFinite(arg1) && !(arg1 < 0.0)) {
         int i = 0;

         while (i < this.N) {
            ParticleEmitterEngine.Type_y particleemitterengine$type_y = this.v[i];
            particleemitterengine$type_y.u += 0.05;
            if (particleemitterengine$type_y.u >= particleemitterengine$type_y.T) {
               this.iAsVoid(i);
            } else {
               particleemitterengine$type_y.Q = particleemitterengine$type_y.Z;
               particleemitterengine$type_y.r = particleemitterengine$type_y.w;
               particleemitterengine$type_y.W = particleemitterengine$type_y.x;
               if (particleemitterengine$type_y.u >= 0.0
                  && particleemitterengine$type_y.l != ParticleEmitterEngine.Type_a.Ring
                  && !particleemitterengine$type_y.n) {
                  if (particleemitterengine$type_y.C) {
                     particleemitterengine$type_y.Z = particleemitterengine$type_y.Z + particleemitterengine$type_y.Y * 0.05 * arg1;
                     particleemitterengine$type_y.w = particleemitterengine$type_y.w + particleemitterengine$type_y.q * 0.05 * arg1;
                     particleemitterengine$type_y.x = particleemitterengine$type_y.x + particleemitterengine$type_y.A * 0.05 * arg1;
                     particleemitterengine$type_y.Y = particleemitterengine$type_y.Y * particleemitterengine$type_y.X;
                     particleemitterengine$type_y.A = particleemitterengine$type_y.A * particleemitterengine$type_y.X;
                     particleemitterengine$type_y.q = (particleemitterengine$type_y.q - particleemitterengine$type_y.S * 0.05) * particleemitterengine$type_y.X;
                     i++;
                     continue;
                  }

                  double d0 = particleemitterengine$type_y.Pr + particleemitterengine$type_y.u * 3.0;
                  double PDoubleOps = particleemitterengine$type_y.Y;
                  double d2 = particleemitterengine$type_y.A;
                  particleemitterengine$type_y.Y = (PDoubleOps * particleemitterengine$type_y.G - d2 * particleemitterengine$type_y.s) * particleemitterengine$type_y.X;
                  particleemitterengine$type_y.A = (PDoubleOps * particleemitterengine$type_y.s + d2 * particleemitterengine$type_y.G) * particleemitterengine$type_y.X;
                  particleemitterengine$type_y.q = (particleemitterengine$type_y.q - particleemitterengine$type_y.S * 0.05) * particleemitterengine$type_y.X;
                  if (particleemitterengine$type_y.t != 0.0
                     || particleemitterengine$type_y.Y != 0.0
                     || particleemitterengine$type_y.q != 0.0
                     || particleemitterengine$type_y.A != 0.0) {
                     particleemitterengine$type_y.Z = particleemitterengine$type_y.Z
                        + (particleemitterengine$type_y.Y + Math.sin(d0) * particleemitterengine$type_y.t) * 0.05 * arg1;
                     particleemitterengine$type_y.w = particleemitterengine$type_y.w
                        + (particleemitterengine$type_y.q + Math.cos(d0 * 1.3) * particleemitterengine$type_y.t * 0.4) * 0.05 * arg1;
                     particleemitterengine$type_y.x = particleemitterengine$type_y.x
                        + (particleemitterengine$type_y.A + Math.cos(d0 * 0.83) * particleemitterengine$type_y.t) * 0.05 * arg1;
                  }

                  if (particleemitterengine$type_y.a != 0.0 || particleemitterengine$type_y.M != 0.0) {
                     WAsVoid(particleemitterengine$type_y, arg1);
                  }

                  if (arg3 != null && particleemitterengine$type_y.P != ParticleEmitterConfig.Type_s.NONE) {
                     tAsVoid(particleemitterengine$type_y, arg3);
                  }
               }

               i++;
            }
         }
      } else {
         throw new IllegalArgumentException("Invalid motion speed");
      }
   }

   private static void tAsVoid(ParticleEmitterEngine.Type_y arg0, BlockRaycastHelper.Type_a arg1) {
      class_243 class_243 = new class_243(arg0.Q, arg0.r, arg0.W);
      class_243 class_243x = new class_243(arg0.Z, arg0.w, arg0.x);
      if (!(class_243.method_1025(class_243x) < 1.0E-12)) {
         double d0 = arg0.l == ParticleEmitterEngine.Type_a.Shard ? arg0.j * 1.2 : 0.015;
         Obf_258fd3b6.ItemStackHelper("Particle surface queries", 1L);
         BlockRaycastHelper.Type_l BlockRaycastHelper$type_l = arg1.HAsLq_Type_l(class_243.method_1031(0.0, -d0, 0.0), class_243x.method_1031(0.0, -d0, 0.0));
         if (BlockRaycastHelper$type_l != null) {
            class_243 class_243xx = BlockRaycastHelper$type_l.normal();
            arg0.Z = BlockRaycastHelper$type_l.point().field_1352 + class_243xx.field_1352 * 0.002;
            arg0.w = BlockRaycastHelper$type_l.point().field_1351 + d0 + class_243xx.field_1351 * 0.002;
            arg0.x = BlockRaycastHelper$type_l.point().field_1350 + class_243xx.field_1350 * 0.002;
            double PDoubleOps = arg0.Y * class_243xx.field_1352 + arg0.q * class_243xx.field_1351 + arg0.A * class_243xx.field_1350;
            if (!(PDoubleOps >= 0.0)) {
               int i = class_243xx.field_1351 > 0.5 && (arg0.P == ParticleEmitterConfig.Type_s.SETTLE || -PDoubleOps < 0.55) ? 1 : 0;
               if (i != 0) {
                  arg0.n = true;
                  arg0.Y = arg0.q = arg0.A = 0.0;
                  arg0.p = arg0.p + arg0.u * arg0.B;
                  arg0.I = arg0.I + arg0.u * arg0.L;
                  arg0.f = arg0.f + arg0.u * arg0.F;
                  arg0.B = arg0.L = arg0.F = 0.0;
                  if (arg0.l == ParticleEmitterEngine.Type_a.Shard) {
                     arg0.w = BlockRaycastHelper$type_l.point().field_1351 + IntBitOperations.TAsDouble(arg0.j, arg0.I, arg0.f) + 0.002;
                  }
               } else {
                  double d2 = arg0.P == ParticleEmitterConfig.Type_s.BOUNCE ? 0.38 : 0.08;
                  arg0.Y = (arg0.Y - (1.0 + d2) * PDoubleOps * class_243xx.field_1352) * 0.72;
                  arg0.q = (arg0.q - (1.0 + d2) * PDoubleOps * class_243xx.field_1351) * 0.72;
                  arg0.A = (arg0.A - (1.0 + d2) * PDoubleOps * class_243xx.field_1350) * 0.72;
               }
            }
         }
      }
   }

   private static void WAsVoid(ParticleEmitterEngine.Type_y arg0, double arg1) {
      arg0.h = arg0.h + 0.05 * arg1 * arg0.e;
      double d0 = Math.sin(arg0.h * 0.83) * arg0.M;
      double PDoubleOps = Math.sin(arg0.h) * arg0.a;
      double d2 = Math.cos(arg0.h * 0.67) * arg0.M;
      arg0.Z = arg0.Z + (d0 - arg0.V);
      arg0.w = arg0.w + (PDoubleOps - arg0.c);
      arg0.x = arg0.x + (d2 - arg0.E);
      arg0.V = d0;
      arg0.c = PDoubleOps;
      arg0.E = d2;
   }

   public int iAsInt(int arg1) {
      if (this.E == null) {
         this.qAsVoid();
      }

      return this.E.get(arg1);
   }

   private void qAsVoid() {
      this.E = new Int2IntOpenHashMap();

      for (int i = 0; i < this.N; i++) {
         this.E.addTo(this.v[i].z, 1);
      }
   }

   public boolean yAsBoolean() {
      return this.q > 0;
   }

   public boolean oAsBoolean() {
      return this.T;
   }

   public int ZAsInt() {
      return this.w;
   }

   public static int cAsInt(double arg0, int arg2) {
      long i = ((long)(arg0 * 1000.0) / 12L + arg2 * 14L) % 360L;
      return Obf_fb0f88b2.sAsInt((float)i / 360.0F, 0.7F, 1.0F);
   }

   public void fAsVoid(class_243 arg1, float arg2, class_4604 arg3) {
      this.nAsVoid(arg1, arg2, arg3, 1.0, 1.0);
   }

   public void nAsVoid(class_243 arg1, float arg2, class_4604 arg3, double arg4, double arg6) {
      long i = Obf_258fd3b6.RAsLong();
      this.w = this.q = 0;
      this.T = false;
      if (arg6 <= 0.0) {
         Obf_258fd3b6.aAsVoid("Particles prepare", i);
      } else {
         byte AuraEffectDispatcher = 0;

         for (int j = 0; j < this.N; j++) {
            ParticleEmitterEngine.Type_y particleemitterengine$type_y = this.v[j];
            double d0 = particleemitterengine$type_y.u + arg2 * 0.05;
            if (!(d0 < 0.0)) {
               double PDoubleOps = particleemitterengine$type_y.Q + (particleemitterengine$type_y.Z - particleemitterengine$type_y.Q) * arg2;
               double d2 = particleemitterengine$type_y.r + (particleemitterengine$type_y.w - particleemitterengine$type_y.r) * arg2;
               double d3 = particleemitterengine$type_y.W + (particleemitterengine$type_y.x - particleemitterengine$type_y.W) * arg2;
               double VoidPredicate3 = PDoubleOps - arg1.field_1352;
               double Obf_37bd83b7 = d2 - arg1.field_1351;
               double d6 = d3 - arg1.field_1350;
               if (!(VoidPredicate3 * VoidPredicate3 + Obf_37bd83b7 * Obf_37bd83b7 + d6 * d6 > particleemitterengine$type_y.D * particleemitterengine$type_y.D)) {
                  double Obf_e9a65e8b = Math.clamp(d0 / particleemitterengine$type_y.T, 0.0, 1.0);
                  double d8 = particleemitterengine$type_y.j * particleemitterengine$type_y.m.vAsDouble(Obf_e9a65e8b);
                  int k = particleemitterengine$type_y.K
                     ? cAsInt(JDoubleOps.RDoubleOps(), particleemitterengine$type_y.O)
                     : Obf_fb0f88b2.xAsInt(particleemitterengine$type_y.b, particleemitterengine$type_y.d, Obf_e9a65e8b);
                  double d9 = particleemitterengine$type_y.N == 1.0
                     ? particleemitterengine$type_y.H.fAsDouble(Obf_e9a65e8b)
                     : Math.pow(particleemitterengine$type_y.H.fAsDouble(Obf_e9a65e8b), particleemitterengine$type_y.N);
                  if (arg6 < 1.0) {
                     d9 *= arg6;
                  }

                  if (arg4 < 1.0) {
                     double d10 = particleemitterengine$type_y.D * particleemitterengine$type_y.D;
                     d9 *= RDoubleOps.RDoubleOps((d10 - VoidPredicate3 * VoidPredicate3 - Obf_37bd83b7 * Obf_37bd83b7 - d6 * d6) / Math.max(0.001, d10 * (1.0 - arg4 * arg4)));
                  }

                  int l = particleemitterengine$type_y.C ? k & 16777215 | Math.clamp(Math.round((k >>> 24) * d9), 0, 255) << 24 : Obf_fb0f88b2.pAsInt(k, d9);
                  if (l >>> 24 != 0) {
                     double d11 = particleemitterengine$type_y.l == ParticleEmitterEngine.Type_a.Ring
                        ? particleemitterengine$type_y.v * (1.0 - Math.pow(1.0 - Obf_e9a65e8b, 3.0))
                        : d8;
                     double d12 = particleemitterengine$type_y.l == ParticleEmitterEngine.Type_a.Ring
                        ? d11 + Math.abs(particleemitterengine$type_y.k)
                        : Math.abs(d8) * 5.0;
                     if (arg3 == null || arg3.method_23093(new class_238(PDoubleOps - d12, d2 - d12, d3 - d12, PDoubleOps + d12, d2 + d12, d3 + d12))) {
                        ParticleEmitterEngine.Type_m particleemitterengine$type_m = this.Q[this.w];
                        particleemitterengine$type_m.D = PDoubleOps;
                        particleemitterengine$type_m.Z = d2;
                        particleemitterengine$type_m.c = d3;
                        particleemitterengine$type_m.X = d8;
                        particleemitterengine$type_m.S = d11;
                        particleemitterengine$type_m.F = particleemitterengine$type_y.p + d0 * particleemitterengine$type_y.B;
                        particleemitterengine$type_m.h = particleemitterengine$type_y.I + d0 * particleemitterengine$type_y.L;
                        particleemitterengine$type_m.E = particleemitterengine$type_y.f + d0 * particleemitterengine$type_y.F;
                        particleemitterengine$type_m.a = particleemitterengine$type_y.Pr + d0 * 4.0;
                        particleemitterengine$type_m.n = particleemitterengine$type_y.Y;
                        particleemitterengine$type_m.m = particleemitterengine$type_y.q;
                        particleemitterengine$type_m.z = particleemitterengine$type_y.A;
                        particleemitterengine$type_m.s = particleemitterengine$type_y.k;
                        particleemitterengine$type_m.r = particleemitterengine$type_y.i;
                        particleemitterengine$type_m.B = particleemitterengine$type_y.U;
                        particleemitterengine$type_m.g = particleemitterengine$type_y.R;
                        particleemitterengine$type_m.d = l;
                        particleemitterengine$type_m.b = particleemitterengine$type_y.J;
                        particleemitterengine$type_m.e = particleemitterengine$type_y.l;
                        particleemitterengine$type_m.w = particleemitterengine$type_y.y;
                        particleemitterengine$type_m.o = particleemitterengine$type_y.g;
                        particleemitterengine$type_m.Y = particleemitterengine$type_y.l == ParticleEmitterEngine.Type_a.Smoke
                           || particleemitterengine$type_y.l == ParticleEmitterEngine.Type_a.Glow;
                        particleemitterengine$type_m.A = VoidPredicate3 * VoidPredicate3 + Obf_37bd83b7 * Obf_37bd83b7 + d6 * d6;
                        AuraEffectDispatcher = (byte)(AuraEffectDispatcher | (particleemitterengine$type_m.w != ParticleEmitterConfig.Type_g.ADDITIVE ? 1 : 0));
                        this.X[this.w++] = particleemitterengine$type_m;
                        if (particleemitterengine$type_m.b) {
                           this.q++;
                        }

                        this.T = this.T | particleemitterengine$type_m.Y;
                     }
                  }
               }
            }
         }

         if (AuraEffectDispatcher != 0) {
            Arrays.sort(this.X, 0, this.w, S);
         }

         Obf_258fd3b6.ItemStackHelper("Particles prepared", this.w);
         Obf_258fd3b6.aAsVoid("Particles prepare", i);
      }
   }

   public void ChunkRegionHelper(EffectGeometryRenderer arg1, class_243 arg2, float arg3, boolean arg4) {
      long i = Obf_258fd3b6.RAsLong();
      ParticleEmitterEngine.Type_m particleemitterengine$type_m = null;

      for (int j = 0; j < this.w; j++) {
         ParticleEmitterEngine.Type_m particleemitterengine$type_m1 = this.X[j];
         if (!arg4 || particleemitterengine$type_m1.b) {
            if (particleemitterengine$type_m != null
               && (particleemitterengine$type_m1.w != ParticleEmitterConfig.Type_g.ADDITIVE || particleemitterengine$type_m.w != ParticleEmitterConfig.Type_g.ADDITIVE)
               && !jAsBoolean(particleemitterengine$type_m, particleemitterengine$type_m1)) {
               arg1.EmptyActionMarker();
            }

            arg1.blend(particleemitterengine$type_m1.w);
            arg1.QAsVoid(particleemitterengine$type_m1.Y);
            if (particleemitterengine$type_m1.e == ParticleEmitterEngine.Type_a.Ring) {
               arg1.TextStyleHelper(
                  particleemitterengine$type_m1.D,
                  particleemitterengine$type_m1.Z,
                  particleemitterengine$type_m1.c,
                  particleemitterengine$type_m1.S,
                  particleemitterengine$type_m1.s,
                  particleemitterengine$type_m1.d,
                  particleemitterengine$type_m1.r,
                  particleemitterengine$type_m1.B,
                  particleemitterengine$type_m1.g
               );
            } else if (particleemitterengine$type_m1.e == ParticleEmitterEngine.Type_a.Cash) {
               arg1.gAsVoid(
                  particleemitterengine$type_m1.D,
                  particleemitterengine$type_m1.Z,
                  particleemitterengine$type_m1.c,
                  particleemitterengine$type_m1.X,
                  particleemitterengine$type_m1.F,
                  particleemitterengine$type_m1.h,
                  particleemitterengine$type_m1.E,
                  particleemitterengine$type_m1.a,
                  particleemitterengine$type_m1.d
               );
            } else if (particleemitterengine$type_m1.e == ParticleEmitterEngine.Type_a.Shard) {
               arg1.IAsVoid(
                  particleemitterengine$type_m1.D,
                  particleemitterengine$type_m1.Z,
                  particleemitterengine$type_m1.c,
                  particleemitterengine$type_m1.X,
                  particleemitterengine$type_m1.F,
                  particleemitterengine$type_m1.h,
                  particleemitterengine$type_m1.E,
                  particleemitterengine$type_m1.d
               );
            } else {
               arg1.hAsVoid(
                  particleemitterengine$type_m1.D,
                  particleemitterengine$type_m1.Z,
                  particleemitterengine$type_m1.c,
                  particleemitterengine$type_m1.X,
                  particleemitterengine$type_m1.F,
                  particleemitterengine$type_m1.d,
                  particleemitterengine$type_m1.e,
                  particleemitterengine$type_m1.n,
                  particleemitterengine$type_m1.m,
                  particleemitterengine$type_m1.z,
                  particleemitterengine$type_m1.o
               );
            }

            particleemitterengine$type_m = particleemitterengine$type_m1;
         }
      }

      arg1.QAsVoid(false);
      arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
      Obf_258fd3b6.aAsVoid("Particles", i);
   }

   private static boolean jAsBoolean(ParticleEmitterEngine.Type_m arg0, ParticleEmitterEngine.Type_m arg1) {
      return arg0.w == arg1.w
         && arg0.Y == arg1.Y
         && arg0.o == arg1.o
         && arg0.e == ParticleEmitterEngine.Type_a.Cash == (arg1.e == ParticleEmitterEngine.Type_a.Cash)
         && arg0.e == ParticleEmitterEngine.Type_a.Shard == (arg1.e == ParticleEmitterEngine.Type_a.Shard)
         && arg0.e == ParticleEmitterEngine.Type_a.Ring == (arg1.e == ParticleEmitterEngine.Type_a.Ring);
   }

   public static enum Type_a {
      Spark,
      Glow,
      Circle,
      Star,
      Triangle,
      Streak,
      Textured,
      Ring,
      Diamond,
      Shard,
      Petal,
      Smoke,
      Cash;
   }

   private static final class Type_m {
      double D;
      double Z;
      double c;
      double X;
      double S;
      double s;
      double F;
      double h;
      double E;
      double a;
      double n;
      double m;
      double z;
      double A;
      double r;
      double B;
      double g;
      int d;
      boolean b;
      boolean Y;
      ParticleEmitterEngine.Type_a e;
      ParticleEmitterConfig.Type_i o;
      ParticleEmitterConfig.Type_g w;
   }

   private static final class Type_y {
      double Z;
      double w;
      double x;
      double Q;
      double r;
      double W;
      double Y;
      double q;
      double A;
      double u;
      double T;
      double j;
      double p;
      double B;
      double Pr;
      double I;
      double f;
      double L;
      double F;
      double S;
      double X;
      double t;
      double o;
      double G;
      double s;
      double v;
      double k;
      double D;
      double a;
      double M;
      double h;
      double e;
      double V;
      double c;
      double E;
      double i;
      double U;
      double R;
      ParticleEmitterConfig.Type_s P;
      boolean n;
      int b;
      int d;
      int z;
      int O;
      boolean J;
      boolean C;
      boolean K;
      double N;
      ParticleEmitterEngine.Type_a l;
      ParticleEmitterConfig.Type_i g;
      RDoubleOps.Type_r H;
      RDoubleOps.Type_z m;
      ParticleEmitterConfig.Type_g y;
   }
}

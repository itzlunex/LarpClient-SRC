package lol.lunexsolutions;

import java.util.HashMap;
import java.util.Random;
import java.util.Map.Entry;
import net.minecraft.class_1921;
import net.minecraft.class_243;

public final class SnowOptions {
   public static final int l = 3200;
   public static final int S = 8192;
   public static final int h = 128;
   private final double[] M = new double[3200];
   private final double[] F = new double[3200];
   private final double[] q = new double[3200];
   private final double[] O = new double[3200];
   private final double[] A = new double[3200];
   private final double[] J = new double[3200];
   private final double[] u = new double[3200];
   private final double[] G = new double[3200];
   private final double[] i = new double[3200];
   private final double[] b = new double[3200];
   private final double[] c = new double[3200];
   private final double[] a = new double[3200];
   private final double[] P = new double[3200];
   private final int[] o = new int[3200];
   private final HashMap<Long, SnowOptions.Type_r> V = new HashMap<>();
   private final Random X = new Random(1397641047L);
   private class_243 n;
   private SnowOptions.Type_k T;
   private int D;
   private int C;
   private int g;
   private long B;
   private final double[] K = new double[3200];

   public void yAsVoid() {
      this.n = null;
      this.T = null;
      this.D = this.C = this.g = 0;
      this.B = 0L;
      this.V.clear();
      this.X.setSeed(1397641047L);
   }

   public int dAsInt() {
      return this.D;
   }

   public int cAsInt() {
      return this.C;
   }

   public int jAsInt() {
      return this.V.size();
   }

   public static long ZAsLong(int arg0, int arg1) {
      return (long)arg0 << 32 ^ arg1 & 4294967295L;
   }

   private void RenderKStage(int arg1, class_243 arg2, boolean arg3) {
      double d0 = this.X.nextDouble() * 3.141592653589793 * 2.0;
      double PDoubleOps = Math.sqrt(this.X.nextDouble()) * this.T.radius();
      this.M[arg1] = arg2.field_1352 + Math.cos(d0) * PDoubleOps;
      this.q[arg1] = arg2.field_1350 + Math.sin(d0) * PDoubleOps;
      this.F[arg1] = arg2.field_1351 + (arg3 ? this.X.nextDouble() * 24.0 - 6.0 : 16.0 + this.X.nextDouble() * 2.0);
      this.u[arg1] = this.X.nextDouble() * 3.141592653589793 * 2.0;
      this.G[arg1] = 0.8 + this.X.nextDouble() * 1.6;
      this.i[arg1] = 0.018 + Math.pow(this.X.nextDouble(), 3.0) * 0.065;
      this.O[arg1] = this.M[arg1];
      this.A[arg1] = this.F[arg1];
      this.J[arg1] = this.q[arg1];
   }

   public void ZAsVoid(class_243 arg1, SnowOptions.Type_k arg2, SnowOptions.Type_n arg3) {
      if (this.n == null || arg1.method_1025(this.n) > arg2.radius() * arg2.radius() || this.T == null || this.T.radius() != arg2.radius()) {
         this.yAsVoid();
      }

      this.T = arg2;
      this.n = arg1;
      this.B++;
      this.C = 0;
      int i = this.T.count();
      int j = this.D;
      this.D = i;

      for (int k = j; k < this.D; k++) {
         this.RenderKStage(k, arg1, true);
      }

      double d3 = this.B * 0.05;
      double d0 = 0.65 + 0.35 * Math.sin(d3 * 0.43);

      for (int l = 0; l < this.D; l++) {
         this.O[l] = this.M[l];
         this.A[l] = this.F[l];
         this.J[l] = this.q[l];
         this.M[l] = this.M[l] + 0.05 * (this.T.wind() * 2.8 * d0 + Math.sin(d3 * 1.4 + this.u[l]) * 0.22);
         this.q[l] = this.q[l] + 0.05 * (this.T.wind() * 0.9 * d0 + Math.cos(d3 * 0.9 + this.u[l]) * 0.16);
         this.F[l] = this.F[l] - this.G[l] * 0.05;
         SnowOptions.Type_r snowoptions$type_r = this.V.get(ZAsLong((int)Math.floor(this.M[l]), (int)Math.floor(this.q[l])));
         double PDoubleOps = this.M[l] - arg1.field_1352;
         double d2 = this.q[l] - arg1.field_1350;
         if (PDoubleOps * PDoubleOps + d2 * d2 > this.T.radius() * this.T.radius()
            || this.F[l] < arg1.field_1351 - 6.0
            || this.F[l] > arg1.field_1351 + 20.0
            || snowoptions$type_r != null && this.F[l] <= snowoptions$type_r.roof.height() + 0.16) {
            this.RenderKStage(l, arg1, false);
         }
      }

      if (this.V.size() >= 8192) {
         this.V.entrySet().removeIf(var1x -> this.B - var1x.getValue().tick() > 20L);
      }

      int j1 = 0;
      int k1 = 0;

      while (this.D > 0 && k1++ < this.D && j1 < 128) {
         int l1 = this.g++ % this.D;
         long i1 = ZAsLong((int)Math.floor(this.M[l1]), (int)Math.floor(this.q[l1]));
         SnowOptions.Type_r snowoptions$type_r1 = this.V.get(i1);
         if ((snowoptions$type_r1 == null || this.B - snowoptions$type_r1.tick() > 20L) && this.V.size() < 8192) {
            this.V.put(i1, new SnowOptions.Type_r(arg3.pAsQp_Type_t((int)Math.floor(this.M[l1]), (int)Math.floor(this.q[l1])), this.B));
            j1++;
         }
      }

      if (this.B % 20L == 0L) {
         this.V.entrySet().removeIf(var1x -> this.B - var1x.getValue().tick() > 40L);
      }

      if (this.g > 320000) {
         this.g = this.g % Math.max(1, this.D);
      }
   }

   public void WAsVoid(class_243 arg1, float arg2) {
      this.C = 0;
      if (this.n != null && this.T != null && !(arg1.method_1025(this.n) > this.T.radius() * this.T.radius())) {
         double d0 = Math.clamp(arg2, 0.0F, 1.0F);
         double PDoubleOps = (this.B - 1L + d0) * 0.05;

         for (int i = 0; i < this.D; i++) {
            double d2 = this.O[i] + (this.M[i] - this.O[i]) * d0;
            double d3 = this.A[i] + (this.F[i] - this.A[i]) * d0;
            double VoidPredicate3 = this.J[i] + (this.q[i] - this.J[i]) * d0;
            SnowOptions.Type_r snowoptions$type_r = this.V.get(ZAsLong((int)Math.floor(d2), (int)Math.floor(VoidPredicate3)));
            if (snowoptions$type_r != null && this.B - snowoptions$type_r.tick() <= 20L && !(d3 <= snowoptions$type_r.roof.height() + 0.16)) {
               double Obf_37bd83b7 = Math.sqrt(
                  (d2 - arg1.field_1352) * (d2 - arg1.field_1352)
                     + (d3 - arg1.field_1351) * (d3 - arg1.field_1351)
                     + (VoidPredicate3 - arg1.field_1350) * (VoidPredicate3 - arg1.field_1350)
               );
               double d6 = Math.clamp((this.T.radius() - Obf_37bd83b7) / (this.T.radius() * 0.2), 0.0, 1.0) * Math.clamp((Obf_37bd83b7 - 0.35) / 0.9, 0.0, 1.0);
               d6 *= Math.clamp((d3 - snowoptions$type_r.roof.height() - 0.16) / 0.4, 0.0, 1.0);
               int j = (int)Math.round(210.0 * d6);
               if (j > 1) {
                  double Obf_e9a65e8b = 0.22 + 0.78 * Math.clamp(snowoptions$type_r.roof.light(), 0.0, 1.0);
                  int k = (int)(232.0 * Obf_e9a65e8b);
                  int l = (int)(241.0 * Obf_e9a65e8b);
                  int i1 = (int)(255.0 * Obf_e9a65e8b);
                  this.o[this.C] = j << 24 | k << 16 | l << 8 | i1;
                  this.b[this.C] = d2;
                  this.c[this.C] = d3;
                  this.a[this.C] = VoidPredicate3;
                  this.P[this.C] = this.u[i] + PDoubleOps * (0.35 + 0.15 * this.G[i]);
                  this.K[this.C] = this.i[i];
                  this.C++;
               }
            }
         }
      }
   }

   public void lAsVoid(EffectGeometryRenderer arg1) {
      if (this.C != 0) {
         class_1921 class_1921 = SnowflakeRenderer.VAsRenderLayer();

         for (int i = 0; i < this.C; i++) {
            arg1.NAsVoid(class_1921, this.b[i], this.c[i], this.a[i], this.K[i], this.P[i], this.o[i]);
         }

         Obf_258fd3b6.ItemStackHelper("Snow flakes", this.C);
      }
   }

   public class_243 PAsVec3d(int arg1) {
      if (arg1 >= 0 && arg1 < this.C) {
         return new class_243(this.b[arg1], this.c[arg1], this.a[arg1]);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public record Type_k(double radius, double density, double wind, int limit) {
      public Type_k(double radius, double density, double wind, int limit) {
         if (Double.isFinite(radius) && Double.isFinite(density) && Double.isFinite(wind)) {
            radius = Math.clamp(radius, 12.0, 40.0);
            density = Math.clamp(density, 0.0, 1.0);
            wind = Math.clamp(wind, 0.0, 1.0);
            limit = Math.clamp((long)limit, 0, 3200);
            this.radius = radius;
            this.density = density;
            this.wind = wind;
            this.limit = limit;
         } else {
            throw new IllegalArgumentException("Non-finite snow options");
         }
      }

      public int count() {
         return (int)Math.round(this.limit * this.density);
      }
   }

   @FunctionalInterface
   public interface Type_n {
      SnowOptions.Type_t pAsQp_Type_t(int arg1, int arg2);
   }

   private record Type_r(SnowOptions.Type_t roof, long tick) {
   }

   public record Type_t(double height, double light) {
      public static final SnowOptions.Type_t UNAVAILABLE = new SnowOptions.Type_t(1.0 / 0.0, 0.0);
   }
}

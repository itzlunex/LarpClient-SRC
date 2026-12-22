package lol.lunexsolutions;

import net.minecraft.class_243;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class PetParticleEmitter {
   public static final double H = 3.6;
   public static final double X = 0.78;
   public static final double A = 1.62;
   public static final double G = 2.16;
   public static final double Y = 1.12;
   public static final double r = 6.640000000000001;
   public static final double m = 7.5;
   public static final double f = 0.42;
   public static final double y = 0.84;
   private static final double o = 0.028;
   private static final double l = -0.062;
   private static final double N = -0.105;
   private static final class_243 z = new class_243(0.028, -0.105, -0.062);
   private static final class_243[] I = new class_243[]{new class_243(-0.031, 0.08, -0.067), new class_243(0.088, 0.08, -0.067)};
   private static final class_243[] S = new class_243[]{new class_243(-0.038, 0.002, -0.068), new class_243(0.096, 0.002, -0.068)};
   private static final class_243[] x = new class_243[]{new class_243(-0.027, -0.077, -0.05), new class_243(0.077, -0.077, -0.05)};
   private static final class_243[] i = new class_243[]{new class_243(0.001, -0.105, -0.062), new class_243(0.055, -0.105, -0.062)};
   private static final class_243[] k = new class_243[]{new class_243(-0.001, -0.194, -0.067), new class_243(0.057, -0.194, -0.067)};
   private static final class_243[] B = new class_243[]{new class_243(-0.003, -0.28, -0.068), new class_243(0.057, -0.28, -0.068)};
   private static final double[] F = new double[]{1.0, 1.0, 1.0, -1.0, -1.0, -1.0, 1.0};
   private static final double[] U = new double[]{0.0, 1.0, 0.0, 0.0, 1.0, 0.0, 0.0};
   private static final class_243 K = new class_243(0.0, 0.0, 1.0);
   private static final class_243 T = new class_243(0.0, 0.0, -1.0);
   private final SahurMeshReader.Type_u E;
   private final int[] v;
   private final float[] Q;
   private final double c;
   private final Matrix4f W = new Matrix4f();
   private final Matrix4f t = new Matrix4f();
   private final PetParticleEmitter.Type_x[] w = new PetParticleEmitter.Type_x[]{new PetParticleEmitter.Type_x(), new PetParticleEmitter.Type_x()};
   private final PetParticleEmitter.Type_x[] V = new PetParticleEmitter.Type_x[]{new PetParticleEmitter.Type_x(), new PetParticleEmitter.Type_x()};
   private final Vector3f R = new Vector3f();
   private final Vector3f n = new Vector3f();

   public PetParticleEmitter(SahurMeshReader.Type_u arg1) {
      SahurArticulation.Type_b sahurarticulation$type_b = SahurArticulation.mAsAu_Type_b(arg1);
      this.E = sahurarticulation$type_b.mesh();
      this.v = sahurarticulation$type_b.joints();
      this.Q = (float[])this.E.vertices().clone();
      this.c = 3.6 / arg1.height();
   }

   private static double sAsDouble(double arg0) {
      return KillFX.mAsDouble(arg0);
   }

   private static double xAsDouble(double arg0, double arg2, double arg4) {
      return arg0 + (arg2 - arg0) * arg4;
   }

   public static PetParticleEmitter.Type_v xAsD_Type_v(double arg0) {
      double d0 = Math.max(0.0, arg0);
      double PDoubleOps = Math.clamp((d0 - 0.78) / 0.8400000000000001, 0.0, 1.0);
      double d2 = sAsDouble(PDoubleOps);
      double d3 = 4.0 * PDoubleOps * (1.0 - PDoubleOps);
      double VoidPredicate3 = d0 < 0.78 ? sAsDouble((d0 - 0.32) / 0.34) : 0.0;
      double Obf_37bd83b7 = 1.0 - sAsDouble((d0 - 0.78) / 0.14);
      double d6 = sAsDouble((d0 - 1.62) / 0.085) * (1.0 - sAsDouble((d0 - 1.62 - 0.085) / 0.31));
      double Obf_e9a65e8b = sAsDouble((d0 - 2.16) / 0.22) * (1.0 - sAsDouble((d0 - 6.640000000000001) / 0.3));
      double d8 = Math.max(0.0, d0 - 2.16) / 1.12;
      double d9 = (d8 - Math.floor(d8)) * 6.0;
      int i = (int)d9;
      double d10 = sAsDouble(d9 - i);
      double d11 = xAsDouble(F[i], F[i + 1], d10);
      double d12 = xAsDouble(U[i], U[i + 1], d10);
      double d13 = -d11 * 0.018 * Obf_e9a65e8b;
      double d14 = 0.008
         + 0.043 * VoidPredicate3
         + 0.043 * (d0 >= 0.78 && d0 < 1.62 ? Obf_37bd83b7 : 0.0)
         + 0.05 * d6
         + 0.007 * Obf_e9a65e8b * (0.5 + 0.5 * Math.cos(d8 * 3.141592653589793 * 4.0));
      double d15 = 0.18 * VoidPredicate3 + (d0 >= 0.78 && d0 < 1.62 ? 0.18 * Obf_37bd83b7 - 0.09 * d3 : 0.0) + 0.15 * d6;
      double d16 = d0 >= 0.78 && d0 < 1.62 ? 0.05 * d3 : 0.0;
      class_243[] aclass_243 = new class_243[2];

      for (int j = 0; j < 2; j++) {
         double d17 = j == 0 ? -1.0 : 1.0;
         double d18 = (1.0 + d17 * d11) * 0.5;
         class_243 class_243 = new class_243(0.028 + d11 * 0.102 + d17 * 0.017, -0.02, xAsDouble(0.025, -0.173, d12 * d18));
         double d19 = d0 >= 0.78 && d0 < 1.62 ? d3 : 0.0;
         double d20 = d0 < 0.78 ? VoidPredicate3 : (d0 < 1.62 ? Obf_37bd83b7 : 0.0);
         class_243 class_243x = x[j].method_1031(d17 * 0.028 * d19, 0.105 * d19, -0.055 * d20 + 0.095 * d19);
         aclass_243[j] = class_243x.method_35590(class_243, Obf_e9a65e8b);
      }

      return new PetParticleEmitter.Type_v(
         new class_243(0.0, 0.42 * d2 + 1.75 * d3, xAsDouble(-1.48, 0.84, d2)), d14, d13, d15, -d11 * 0.045 * Obf_e9a65e8b, d16, aclass_243[0], aclass_243[1], Obf_e9a65e8b
      );
   }

   private static class_243 IAsVec3d(Matrix4f arg0, class_243 arg1) {
      Vector3f vector3f = arg0.transformPosition(new Vector3f((float)arg1.field_1352, (float)arg1.field_1351, (float)arg1.field_1350));
      return new class_243(vector3f.x, vector3f.y, vector3f.z);
   }

   public PetParticleEmitter.Type_g NAsD_Type_g(KillFX arg1, double arg2, class_243 arg4) {
      PetParticleEmitter.Type_v PetParticleEmitter$type_v = xAsD_Type_v(arg2);
      this.W
         .identity()
         .translate((float)(z.field_1352 + PetParticleEmitter$type_v.hipShift), (float)(z.field_1351 - PetParticleEmitter$type_v.compression), (float)z.field_1350)
         .rotateY((float)(PetParticleEmitter$type_v.roll * 2.2))
         .rotateX((float)PetParticleEmitter$type_v.lean)
         .rotateZ((float)PetParticleEmitter$type_v.roll)
         .translate((float)(-z.field_1352), (float)(-z.field_1351), (float)(-z.field_1350));
      this.t
         .set(this.W)
         .translate(0.028F, 0.135F, -0.062F)
         .rotateY((float)(-PetParticleEmitter$type_v.roll * 1.5))
         .rotateZ((float)(-PetParticleEmitter$type_v.roll * 0.7))
         .rotateX((float)(-PetParticleEmitter$type_v.lean * 0.55))
         .translate(-0.028F, -0.135F, 0.062F);

      for (int idx = 0; idx < 2; idx++) {
         this.w[idx].yAsVoid(I[idx], S[idx], x[idx], IAsVec3d(this.W, I[idx]), idx == 0 ? PetParticleEmitter$type_v.rightHand : PetParticleEmitter$type_v.leftHand, T);
         class_243 class_243 = B[idx].method_1031(idx == 0 ? 0.011 : -0.011, PetParticleEmitter$type_v.tuck, -0.007 + PetParticleEmitter$type_v.tuck * 0.42);
         this.V[idx].yAsVoid(i[idx], k[idx], B[idx], IAsVec3d(this.W, i[idx]), class_243, K);
      }

      float[] afloat = this.E.vertices();

      for (int i1 = 0; i1 < this.v.length; i1++) {
         int j = i1 * 5;
         int k = this.v[i1];
         float f = afloat[j];
         float f1 = afloat[j + 1];
         float f2 = afloat[j + 2];
         this.R.set(f, f1, f2);
         this.n.set(this.R);
         if (k == 0) {
            this.W.transformPosition(this.R);
            this.t.transformPosition(this.n);
            this.R.lerp(this.n, (float)sAsDouble((f1 - 0.105) / 0.07));
         } else {
            int l = k >= 3 ? 1 : 0;
            PetParticleEmitter.Type_x PetParticleEmitter$type_x = (l != 0 ? this.V : this.w)[(k - 1) % 2];
            PetParticleEmitter$type_x.j.transformPosition(this.R);
            PetParticleEmitter$type_x.T.transformPosition(this.n);
            this.R.lerp(this.n, (float)sAsDouble(((l != 0 ? -0.194 : 0.002) + 0.013 - f1) / 0.026));
            if (l != 0) {
               this.n.set(f, f1, f2);
               PetParticleEmitter$type_x.y.transformPosition(this.n);
               this.R.lerp(this.n, (float)sAsDouble((-0.257 - f1) / 0.018));
            }
         }

         this.Q[j] = this.R.x;
         this.Q[j + 1] = this.R.y;
         this.Q[j + 2] = this.R.z;
      }

      double d0 = Math.cos(arg1.M);
      double PDoubleOps = Math.sin(arg1.M);
      class_243 class_243 = arg1.X
         .method_1031(
            PetParticleEmitter$type_v.root.field_1352 * d0 - PetParticleEmitter$type_v.root.field_1350 * PDoubleOps,
            PetParticleEmitter$type_v.root.field_1351,
            PetParticleEmitter$type_v.root.field_1352 * PDoubleOps + PetParticleEmitter$type_v.root.field_1350 * d0
         );
      Matrix4f matrix4f = new Matrix4f()
         .translation(
            (float)(class_243.field_1352 - arg4.field_1352), (float)(class_243.field_1351 - arg4.field_1351), (float)(class_243.field_1350 - arg4.field_1350)
         )
         .rotateY((float)(-arg1.M))
         .scale((float)this.c)
         .translate(-0.028F, -this.E.minimumY(), 0.062F);
      double d2 = sAsDouble(arg2 / 0.3) * sAsDouble((7.5 - arg2) / 0.65);
      return new PetParticleEmitter.Type_g(
         this.Q,
         this.E.colors(),
         matrix4f,
         d2,
         class_243,
         sAsVec3d(matrix4f, this.w[0].o, arg4),
         sAsVec3d(matrix4f, this.w[1].o, arg4),
         sAsVec3d(matrix4f, this.V[0].o, arg4),
         sAsVec3d(matrix4f, this.V[1].o, arg4)
      );
   }

   private static class_243 sAsVec3d(Matrix4f arg0, class_243 arg1, class_243 arg2) {
      return IAsVec3d(arg0, arg1).method_1019(arg2);
   }

   public static Az.Type_x lAsAz_Type_x(KillFX arg0, int arg1, double arg2) {
      double d0 = sAsDouble((arg2 - 0.22) / 0.48);
      double PDoubleOps = d0 * 3.141592653589793 / 2.0;
      double d2 = KillFX.mAsDouble(arg1, arg0.k) / 16.0 * 0.9375;
      double d3 = (24.0 - Az.A[arg1][1]) / 16.0 * 0.9375;
      double VoidPredicate3 = d3 * Math.sin(PDoubleOps);
      double Obf_37bd83b7 = Math.cos(arg0.M);
      double d6 = Math.sin(arg0.M);
      class_243 class_243 = arg0.X.method_1031(d2 * Obf_37bd83b7 - VoidPredicate3 * d6, d3 * Math.cos(PDoubleOps) + 0.27 * d0, d2 * d6 + VoidPredicate3 * Obf_37bd83b7);
      double Obf_e9a65e8b = sAsDouble((arg2 - 6.790000000000001) / 0.65);
      double d8 = sAsDouble((7.5 - arg2) / 0.65);
      return new Az.Type_x(class_243, -PDoubleOps, 0.0, 0.0, 1.0, d8, Obf_e9a65e8b, d0 >= 1.0);
   }

   public record Type_g(
      float[] vertices,
      int[] colors,
      Matrix4f transform,
      double opacity,
      class_243 feet,
      class_243 rightHand,
      class_243 leftHand,
      class_243 rightFoot,
      class_243 leftFoot
   ) {
   }

   public record Type_v(
      class_243 root, double compression, double hipShift, double lean, double roll, double tuck, class_243 rightHand, class_243 leftHand, double dance
   ) {
   }

   private static final class Type_x {
      final Matrix4f j = new Matrix4f();
      final Matrix4f T = new Matrix4f();
      final Matrix4f y = new Matrix4f();
      class_243 o = class_243.field_1353;

      void yAsVoid(class_243 arg1, class_243 arg2, class_243 arg3, class_243 arg4, class_243 arg5, class_243 arg6) {
         double d0 = arg1.method_1022(arg2);
         double PDoubleOps = arg2.method_1022(arg3);
         class_243 class_243 = arg5.method_1020(arg4);
         double d2 = Math.clamp(class_243.method_1033(), 0.001, d0 + PDoubleOps - 1.0E-5);
         class_243 class_243x = class_243.method_1027() < 1.0E-12 ? new class_243(0.0, -1.0, 0.0) : class_243.method_1029();
         this.o = arg4.method_1019(class_243x.method_1021(d2));
         class_243 class_243xx = arg6.method_1020(class_243x.method_1021(arg6.method_1026(class_243x)));
         if (class_243xx.method_1027() < 1.0E-10) {
            class_243xx = new class_243(1.0, 0.0, 0.0).method_1036(class_243x);
         }

         class_243xx = class_243xx.method_1029();
         double d3 = (d0 * d0 - PDoubleOps * PDoubleOps + d2 * d2) / (2.0 * d2);
         class_243 class_243xxx = arg4.method_1019(class_243x.method_1021(d3))
            .method_1019(class_243xx.method_1021(Math.sqrt(Math.max(0.0, d0 * d0 - d3 * d3))));
         JDoubleOps(this.j, arg1, arg2, arg4, class_243xxx);
         JDoubleOps(this.T, arg2, arg3, class_243xxx, this.o);
         this.y
            .translation(
               (float)(this.o.field_1352 - arg3.field_1352), (float)(this.o.field_1351 - arg3.field_1351), (float)(this.o.field_1350 - arg3.field_1350)
            );
      }

      private static void JDoubleOps(Matrix4f arg0, class_243 arg1, class_243 arg2, class_243 arg3, class_243 arg4) {
         Vector3f vector3f = new Vector3f(
               (float)(arg2.field_1352 - arg1.field_1352), (float)(arg2.field_1351 - arg1.field_1351), (float)(arg2.field_1350 - arg1.field_1350)
            )
            .normalize();
         Vector3f vector3f1 = new Vector3f(
               (float)(arg4.field_1352 - arg3.field_1352), (float)(arg4.field_1351 - arg3.field_1351), (float)(arg4.field_1350 - arg3.field_1350)
            )
            .normalize();
         arg0.translation((float)arg3.field_1352, (float)arg3.field_1351, (float)arg3.field_1350)
            .rotate(new Quaternionf().rotationTo(vector3f, vector3f1))
            .translate((float)(-arg1.field_1352), (float)(-arg1.field_1351), (float)(-arg1.field_1350));
      }
   }
}

package com.larpclient;

import net.minecraft.class_243;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class FontMetricsHelper {
   public static final double e = 3.6;
   public static final double L = 1.56;
   public static final double f = 1.28;
   public static final double z = 1.12;
   public static final class_243 w = new class_243(-0.031, 0.08, -0.067);
   public static final class_243 I = new class_243(-0.02649, -0.064244, -0.046604);
   public static final class_243 F = new class_243(-0.088521, -0.283297, 0.098837);
   private static final double U = -0.105;
   private static final double P = 1.65;
   private final SahurMeshReader.Type_u Q;
   private final float[] R;
   private final float[] n;
   private final float[] l;
   private final double S;
   private final double d;
   private final class_243 T;
   private final Matrix4f B = new Matrix4f();
   private final Matrix4f q = new Matrix4f();
   private final Vector3f C = new Vector3f();

   public FontMetricsHelper(SahurMeshReader.Type_u arg1) {
      SahurArticulation.Type_o sahurarticulation$type_o = SahurArticulation.rAsAu_Type_o(arg1);
      this.Q = sahurarticulation$type_o.mesh();
      this.R = (float[])this.Q.vertices().clone();
      this.n = new float[this.Q.colors().length];
      this.l = new float[this.n.length];
      this.S = 3.6 / arg1.height();

      for (int i = 0; i < this.n.length; i++) {
         double d0 = this.R[i * 5 + 1];
         this.n[i] = sahurarticulation$type_o.arm()[i] ? 1.0F : 0.0F;
         this.l[i] = (float)Math.max((double)this.n[i], KillEffectStyle.mAsDouble((d0 + 0.17) / 0.1));
      }

      double d3 = -1.5;
      double d1 = 0.0;

      for (int j = 0; j < 40; j++) {
         double d2 = (d3 + d1) * 0.5;
         if (this.hAsDouble(d2) > 1.65) {
            d3 = d2;
         } else {
            d1 = d2;
         }
      }

      this.d = (d3 + d1) * 0.5;
      class_243 class_243 = this.rAsVec3d(F, 1.56);
      this.T = new class_243(-class_243.field_1352 * this.S, 0.0, -class_243.field_1350 * this.S);
   }

   private double hAsDouble(double arg1) {
      this.SAsVoid(arg1, xAsDouble(1.56), 0.0);
      this.C.set((float)F.field_1352, (float)F.field_1351, (float)F.field_1350);
      this.B.transformPosition(this.C);
      this.q.transformPosition(this.C);
      return (this.C.y - this.Q.minimumY()) * this.S;
   }

   private void SAsVoid(double arg1, double arg3, double arg5) {
      this.B
         .identity()
         .translate((float)w.field_1352, (float)w.field_1351, (float)w.field_1350)
         .rotateY((float)arg5)
         .rotateX((float)arg1)
         .translate((float)(-w.field_1352), (float)(-w.field_1351), (float)(-w.field_1350));
      this.q.identity().translate(0.0F, -0.105F, 0.0F).rotateX((float)arg3).translate(0.0F, 0.105F, 0.0F);
   }

   public double HAsDouble(double arg1) {
      if (arg1 < 1.28) {
         return -2.65 * KillEffectStyle.mAsDouble((arg1 - 0.36) / 0.7600000000000001);
      } else if (arg1 < 1.56) {
         double d0 = Math.clamp((arg1 - 1.28) / 0.28, 0.0, 1.0);
         return -2.65 + (this.d + 2.65) * d0 * d0;
      } else if (arg1 < 1.6800000000000002) {
         return this.d + 0.13 * KillEffectStyle.mAsDouble((arg1 - 1.56) / 0.12);
      } else {
         return arg1 < 2.12
            ? this.d + 0.13 - 0.27 * KillEffectStyle.mAsDouble((arg1 - 1.56 - 0.12) / 0.44000000000000006)
            : (this.d - 0.14) * (1.0 - KillEffectStyle.mAsDouble((arg1 - 2.35) / 0.8));
      }
   }

   private static double LAsDouble(double arg0) {
      return 0.7 * Math.sin(3.141592653589793 * KillEffectStyle.mAsDouble((arg0 - 0.36) / 0.7600000000000001));
   }

   public static double xAsDouble(double arg0) {
      double d0 = -0.055 * KillEffectStyle.mAsDouble((arg0 - 0.36) / 0.7600000000000001);
      if (arg0 < 1.28) {
         return d0;
      } else if (arg0 < 1.56) {
         return -0.055 + 0.235 * KillEffectStyle.mAsDouble((arg0 - 1.28) / 0.28);
      } else {
         return arg0 < 2.12 ? 0.18 - 0.12 * KillEffectStyle.mAsDouble((arg0 - 1.56) / 0.56) : 0.06 * (1.0 - KillEffectStyle.mAsDouble((arg0 - 2.35) / 0.8));
      }
   }

   private class_243 rAsVec3d(class_243 arg1, double arg2) {
      this.SAsVoid(this.HAsDouble(arg2), xAsDouble(arg2), LAsDouble(arg2));
      this.C.set((float)arg1.field_1352, (float)arg1.field_1351, (float)arg1.field_1350);
      this.B.transformPosition(this.C);
      this.q.transformPosition(this.C);
      return new class_243(this.C.x, this.C.y, this.C.z);
   }

   private class_243 gAsVec3d(KillEffectStyle arg1, class_243 arg2) {
      class_243 class_243 = arg2.method_1031(0.0, -this.Q.minimumY(), 0.0).method_1021(this.S).method_1019(this.T);
      double d0 = Math.cos(arg1.M);
      double d1 = Math.sin(arg1.M);
      return arg1.X
         .method_1031(class_243.field_1352 * d0 - class_243.field_1350 * d1, class_243.field_1351, class_243.field_1352 * d1 + class_243.field_1350 * d0);
   }

   public class_243 OAsVec3d(KillEffectStyle arg1, double arg2) {
      return this.gAsVec3d(arg1, this.rAsVec3d(F, arg2));
   }

   public class_243 bAsVec3d(KillEffectStyle arg1, double arg2) {
      return this.gAsVec3d(arg1, this.rAsVec3d(I, arg2));
   }

   public FontMetricsHelper.Type_z oAsDj_Type_z(KillEffectStyle arg1, double arg2, class_243 arg4) {
      this.SAsVoid(this.HAsDouble(arg2), xAsDouble(arg2), LAsDouble(arg2));
      float[] afloat = this.Q.vertices();

      for (int i = 0; i < this.n.length; i++) {
         int j = i * 5;
         float f = afloat[j];
         float f1 = afloat[j + 1];
         float f2 = afloat[j + 2];
         this.C.set(f, f1, f2);
         this.B.transformPosition(this.C);
         float f3 = this.n[i];
         float f4 = this.l[i];
         float f5 = f + (this.C.x - f) * f3;
         float f6 = f1 + (this.C.y - f1) * f3;
         float f7 = f2 + (this.C.z - f2) * f3;
         this.C.set(f5, f6, f7);
         this.q.transformPosition(this.C);
         this.R[j] = f5 + (this.C.x - f5) * f4;
         this.R[j + 1] = f6 + (this.C.y - f6) * f4;
         this.R[j + 2] = f7 + (this.C.z - f7) * f4;
      }

      double d0 = Math.cos(arg1.M);
      double d1 = Math.sin(arg1.M);
      class_243 class_243 = arg1.X.method_1031(this.T.field_1352 * d0 - this.T.field_1350 * d1, 0.0, this.T.field_1352 * d1 + this.T.field_1350 * d0);
      Matrix4f matrix4f = new Matrix4f()
         .translation(
            (float)(class_243.field_1352 - arg4.field_1352), (float)(class_243.field_1351 - arg4.field_1351), (float)(class_243.field_1350 - arg4.field_1350)
         )
         .rotateY((float)(-arg1.M))
         .scale((float)this.S)
         .translate(0.0F, -this.Q.minimumY(), 0.0F);
      class_243[] aclass_243 = new class_243[14];

      for (int k = 0; k < aclass_243.length; k++) {
         aclass_243[k] = this.OAsVec3d(arg1, Math.max(1.28, arg2 - 0.13 + k * 0.13 / (aclass_243.length - 1)));
      }

      double d2 = KillEffectStyle.mAsDouble(arg2 / 0.42) * KillEffectStyle.mAsDouble((4.6 - arg2) / 1.15);
      return new FontMetricsHelper.Type_z(this.R, this.Q.colors(), matrix4f, d2, class_243, this.bAsVec3d(arg1, arg2), this.OAsVec3d(arg1, arg2), aclass_243);
   }

   public static KillEffectStyle.Type_x AAsAz_Type_x(KillEffectStyle arg0, int arg1, double arg2) {
      double d0 = KillEffectStyle.mAsDouble((arg2 - 1.56) / 0.28);
      double d1 = d0 * 3.141592653589793 / 2.0;
      double d2 = KillEffectStyle.mAsDouble(arg1, arg0.k) / 16.0 * 0.9375;
      double d3 = (24.0 - KillEffectStyle.A[arg1][1]) / 16.0 * 0.9375;
      double d4 = d3 * Math.sin(d1);
      double d5 = Math.cos(arg0.M);
      double d6 = Math.sin(arg0.M);
      class_243 class_243 = arg0.X.method_1031(d2 * d5 - d4 * d6, d3 * Math.cos(d1) + 0.27 * d0, d2 * d6 + d4 * d5);
      double d7 = KillEffectStyle.mAsDouble((3.65 - arg2) / 0.9);
      double d8 = KillEffectStyle.mAsDouble((arg2 - 2.6) / 1.05);
      return new KillEffectStyle.Type_x(class_243, -d1, 0.0, 0.0, 1.0, d7, d8, d0 >= 1.0);
   }

   public record Type_z(float[] vertices, int[] colors, Matrix4f transform, double opacity, class_243 feet, class_243 grip, class_243 tip, class_243[] trail) {
   }
}

package com.larpclient;

import org.joml.Matrix4d;
import org.joml.Matrix4fc;
import org.joml.Vector3d;

public final class RadarHudHelper {
   public static final double z = 70.0;

   private RadarHudHelper() {
   }

   public static RadarHudHelper.Type_v LAsOv_Type_v(double arg0, double arg2, double arg4, double arg6, double arg8, double arg10) {
      double d0 = Math.clamp(arg8, -70.0, 70.0);
      double[] adouble = new RadarHudHelper.Type_v(0.0, 0.0, 0.0, arg6, d0).forward();
      return new RadarHudHelper.Type_v(arg0 + adouble[0] * arg10, arg2 + adouble[1] * arg10, arg4 + adouble[2] * arg10, arg6, d0);
   }

   public static RadarHudHelper.Type_v WAsOv_Type_v(double arg0, double arg2, double arg4, double arg6, double arg8, double arg10) {
      double d0 = arg0 - arg6;
      double d1 = arg2 - arg8;
      double d2 = arg4 - arg10;
      double d3 = Math.toDegrees(Math.atan2(-d0, d2));
      double d4 = Math.toDegrees(Math.atan2(-d1, Math.hypot(d0, d2)));
      return new RadarHudHelper.Type_v(arg0, arg2, arg4, d3, Math.clamp(d4, -70.0, 70.0));
   }

   public static RadarHudHelper.Type_v UAsOv_Type_v(double arg0, double arg2, double arg4, double[] arg6, double arg7, double arg9, double arg11) {
      double d0 = arg0 + arg6[0] * arg7;
      double d1 = arg2 + arg6[1] * arg7;
      double d2 = arg4 + arg6[2] * arg7;
      RadarHudHelper.Type_v ov$type_v = WAsOv_Type_v(d0, d1, d2, arg0, arg2, arg4);

      for (int i = 0; i < 5; i++) {
         double[] adouble = ov$type_v.point(arg9, arg11);
         ov$type_v = WAsOv_Type_v(d0 - (adouble[0] - ov$type_v.x), d1 - (adouble[1] - ov$type_v.y), d2 - (adouble[2] - ov$type_v.z), arg0, arg2, arg4);
      }

      double[] adouble1 = ov$type_v.point(arg9, arg11);
      return new RadarHudHelper.Type_v(d0 - (adouble1[0] - ov$type_v.x), d1 - (adouble1[1] - ov$type_v.y), d2 - (adouble1[2] - ov$type_v.z), ov$type_v.yaw, ov$type_v.pitch);
   }

   public static TextureBindHelper.Type_f AAsXt_Type_f(
      RadarHudHelper.Type_v arg0, double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, Matrix4fc arg13, double arg14, double arg16
   ) {
      double[] adouble = arg0.right();
      double[] adouble1 = arg0.upAsDoubleArray2();
      double d0 = adouble[0] * arg1;
      double d1 = adouble[1] * arg1;
      double d2 = adouble[2] * arg1;
      double d3 = -adouble1[0] * arg1;
      double d4 = -adouble1[1] * arg1;
      double d5 = -adouble1[2] * arg1;
      double d6 = arg0.x - arg7 - d0 * arg3 - d3 * arg5;
      double d7 = arg0.y - arg9 - d1 * arg3 - d4 * arg5;
      double d8 = arg0.z - arg11 - d2 * arg3 - d5 * arg5;
      double[] adouble2 = gAsDoubleArray2(arg13, d0, d1, d2, 0.0);
      double[] adouble3 = gAsDoubleArray2(arg13, d3, d4, d5, 0.0);
      double[] adouble4 = gAsDoubleArray2(arg13, d6, d7, d8, 1.0);
      double d9 = arg14 / 2.0;
      double d10 = arg16 / 2.0;
      return new TextureBindHelper.Type_f(
         d9 * (adouble2[0] + adouble2[2]),
         d9 * (adouble3[0] + adouble3[2]),
         d9 * (adouble4[0] + adouble4[2]),
         d10 * (adouble2[2] - adouble2[1]),
         d10 * (adouble3[2] - adouble3[1]),
         d10 * (adouble4[2] - adouble4[1]),
         adouble2[2],
         adouble3[2],
         adouble4[2]
      );
   }

   private static double[] gAsDoubleArray2(Matrix4fc arg0, double arg1, double arg3, double arg5, double arg7) {
      return new double[]{
         arg0.m00() * arg1 + arg0.m10() * arg3 + arg0.m20() * arg5 + arg0.m30() * arg7,
         arg0.m01() * arg1 + arg0.m11() * arg3 + arg0.m21() * arg5 + arg0.m31() * arg7,
         arg0.m03() * arg1 + arg0.m13() * arg3 + arg0.m23() * arg5 + arg0.m33() * arg7
      };
   }

   public static double[] rAsDoubleArray2(Matrix4fc arg0, double arg1, double arg3, double arg5, double arg7) {
      Matrix4d matrix4d = new Matrix4d(arg0);
      if (Math.abs(matrix4d.determinant()) < 1.0E-18) {
         return null;
      } else {
         matrix4d.invert();
         Vector3d vector3d = matrix4d.transformProject(arg1 / arg5 * 2.0 - 1.0, 1.0 - arg3 / arg7 * 2.0, 0.5, new Vector3d());
         double d0 = vector3d.length();
         return d0 > 1.0E-9 && Double.isFinite(d0) ? new double[]{vector3d.x / d0, vector3d.y / d0, vector3d.z / d0} : null;
      }
   }

   public record Type_v(double x, double y, double z, double yaw, double pitch) {
      public double[] forward() {
         double d0 = Math.toRadians(this.yaw);
         double d1 = Math.toRadians(this.pitch);
         return new double[]{-Math.sin(d0) * Math.cos(d1), -Math.sin(d1), Math.cos(d0) * Math.cos(d1)};
      }

      public double[] right() {
         double d0 = Math.toRadians(this.yaw);
         return new double[]{-Math.cos(d0), 0.0, -Math.sin(d0)};
      }

      public double[] upAsDoubleArray2() {
         double[] adouble = this.right();
         double[] adouble1 = this.forward();
         return new double[]{
            adouble[1] * adouble1[2] - adouble[2] * adouble1[1],
            adouble[2] * adouble1[0] - adouble[0] * adouble1[2],
            adouble[0] * adouble1[1] - adouble[1] * adouble1[0]
         };
      }

      public double[] point(double arg1, double arg3) {
         double[] adouble = this.right();
         double[] adouble1 = this.upAsDoubleArray2();
         return new double[]{
            this.x + adouble[0] * arg1 + adouble1[0] * arg3, this.y + adouble[1] * arg1 + adouble1[1] * arg3, this.z + adouble[2] * arg1 + adouble1[2] * arg3
         };
      }

      public boolean faces(double arg1, double arg3, double arg5) {
         double[] adouble = this.forward();
         return adouble[0] * (this.x - arg1) + adouble[1] * (this.y - arg3) + adouble[2] * (this.z - arg5) > 0.0;
      }

      public double distance(double arg1, double arg3, double arg5) {
         return Math.sqrt((this.x - arg1) * (this.x - arg1) + (this.y - arg3) * (this.y - arg3) + (this.z - arg5) * (this.z - arg5));
      }
   }
}

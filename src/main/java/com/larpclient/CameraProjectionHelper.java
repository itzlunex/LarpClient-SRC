package com.larpclient;

import net.minecraft.class_243;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class CameraProjectionHelper {
   public static final double w = 1.7;
   public static final double F = 0.85;
   public static final double f = 1.85;
   public static final double X = 1.02;
   public static final CameraProjectionHelper.Type_z a = new CameraProjectionHelper.Type_z(new class_243(1.0, 0.0, 0.0), new class_243(0.0, 1.0, 0.0), new class_243(0.0, 0.0, 1.0));

   public static double AAsDouble(double arg0) {
      return KillEffectStyle.mAsDouble((arg0 - 0.85) / 1.0);
   }

   public static class_243 IAsVec3d(KillEffectStyle arg0, double arg1) {
      double d0 = Math.sin(Math.max(0.0, arg1 - 1.85) * 2.4) * 0.045;
      return arg0.X.method_1031(0.0, 2.75 + d0, 0.0);
   }

   public static CameraProjectionHelper.Type_z iAsAa_Type_z(class_243 arg0, class_243 arg1, class_243 arg2, class_243 arg3) {
      class_243 class_243 = arg1.method_1020(arg0);
      if (class_243.method_1027() < 1.0E-10) {
         class_243 = arg2.method_1036(arg3);
      }

      if (class_243.method_1027() < 1.0E-10) {
         class_243 = a.normal;
      }

      class_243 = class_243.method_1029();
      class_243 class_243x = arg2.method_1020(class_243.method_1021(arg2.method_1026(class_243)));
      if (class_243x.method_1027() < 1.0E-10) {
         class_243x = arg3.method_1036(class_243);
      }

      if (class_243x.method_1027() < 1.0E-10) {
         class_243 class_243xx = Math.abs(class_243.field_1351) < 0.9 ? new class_243(0.0, 1.0, 0.0) : new class_243(0.0, 0.0, 1.0);
         class_243x = class_243xx.method_1036(class_243);
      }

      class_243x = class_243x.method_1029();
      return new CameraProjectionHelper.Type_z(class_243x, class_243.method_1036(class_243x).method_1029(), class_243);
   }

   public static CameraProjectionHelper.Type_j nAsAa_Type_j(KillEffectStyle arg0, double arg1, CameraProjectionHelper.Type_z arg3, int arg4) {
      LyricLineEntry.Type_w lc$type_w = GuiScrollState.d.get(arg4);
      class_243 class_243 = IAsVec3d(arg0, arg1).method_1019(arg3.normal.method_1021(arg4 < 3 ? 0.035 : -0.035));
      return new CameraProjectionHelper.Type_j(wAsVec3d(class_243, arg3, lc$type_w.from()), wAsVec3d(class_243, arg3, lc$type_w.to()));
   }

   private static class_243 wAsVec3d(class_243 arg0, CameraProjectionHelper.Type_z arg1, class_243 arg2) {
      return arg0.method_1019(arg1.right.method_1021(arg2.field_1352 * 1.02)).method_1019(arg1.up.method_1021(-arg2.field_1350 * 1.02));
   }

   private static Quaternionf UAsQuaternionf(CameraProjectionHelper.Type_z arg0) {
      class_243 class_243 = arg0.right.method_1021(-1.0);
      class_243 class_243x = arg0.up;
      class_243 class_243xx = arg0.normal.method_1021(-1.0);
      return new Quaternionf()
         .setFromNormalized(
            new Matrix3f()
               .setColumn(0, new Vector3f((float)class_243.field_1352, (float)class_243.field_1351, (float)class_243.field_1350))
               .setColumn(1, new Vector3f((float)class_243x.field_1352, (float)class_243x.field_1351, (float)class_243x.field_1350))
               .setColumn(2, new Vector3f((float)class_243xx.field_1352, (float)class_243xx.field_1351, (float)class_243xx.field_1350))
         );
   }

   public static KillEffectStyle.Type_x zAsAz_Type_x(KillEffectStyle arg0, int arg1, double arg2, CameraProjectionHelper.Type_z arg4) {
      double d0 = AAsDouble(arg2);
      double d1 = 1.7 * KillEffectStyle.mAsDouble(arg2 / 0.85);
      double d2 = KillEffectStyle.mAsDouble(arg1, arg0.k) / 16.0 * 0.9375;
      double d3 = (24.0 - KillEffectStyle.A[arg1][1]) / 16.0 * 0.9375;
      class_243 class_243 = arg0.X.method_1031(0.0, 1.05 + d1, 0.0).method_1019(arg4.right.method_1021(d2)).method_1019(arg4.up.method_1021(d3 - 1.05));
      CameraProjectionHelper.Type_j aa$type_j = nAsAa_Type_j(arg0, arg2, arg4, arg1);
      double d4 = arg1 < 2 ? 0.5 : (arg0.k && (arg1 == 2 || arg1 == 3) ? 0.1875 : 0.25);
      double d5 = arg1 == 0 ? 0.5 : 0.75;
      double d6 = arg1 == 0 ? 0.5 : 0.25;
      double d7 = arg1 == 1 ? 0.22 : 0.18;
      class_243 class_243x = new class_243(d7 / (d4 * 0.9375), aa$type_j.length() / (d5 * 0.9375), 0.14 / (d6 * 0.9375));
      LyricLineEntry.Type_w lc$type_w = GuiScrollState.d.get(arg1);
      class_243 class_243xx = lc$type_w.to().method_1020(lc$type_w.from()).method_1029();
      double d8 = Math.atan2(-class_243xx.field_1352, class_243xx.field_1350);
      Quaternionf quaternionf = UAsQuaternionf(arg4).rotateZ((float)(d8 * d0));
      class_243 class_243xxx = class_243.method_35590(aa$type_j.center(), d0)
         .method_1019(arg4.normal.method_1021(Math.sin(d0 * 3.141592653589793) * 0.18 * (arg1 < 3 ? 1 : -1)));
      double d9 = KillEffectStyle.mAsDouble((4.6 - arg2) / 0.75);
      return new KillEffectStyle.Type_x(class_243xxx, 0.0, 0.0, 0.0, 1.0, d9, 0.0, false, quaternionf, new class_243(1.0, 1.0, 1.0).method_35590(class_243x, d0));
   }

   private CameraProjectionHelper() {
   }

   public record Type_j(class_243 from, class_243 to) {
      public class_243 center() {
         return this.from.method_35590(this.to, 0.5);
      }

      public class_243 tangent() {
         return this.to.method_1020(this.from).method_1029();
      }

      public double length() {
         return this.from.method_1022(this.to);
      }
   }

   public record Type_z(class_243 right, class_243 up, class_243 normal) {
   }
}

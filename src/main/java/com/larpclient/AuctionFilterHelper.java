package com.larpclient;

import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_7833;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class AuctionFilterHelper {
   private static final Vector3f x = new Vector3f(0.0F, -0.375F, 0.21F);

   public static void yAsVoid(class_4587 arg0, int arg1, float arg2, float arg3) {
      float f = Float.isFinite(arg2) ? Math.clamp(arg2, 0.0F, 1.0F) : 0.0F;
      float f1 = Float.isFinite(arg3) ? Math.clamp(arg3, 0.0F, 1.0F) : 0.0F;
      arg0.method_46416(arg1 * 0.56F, -0.52F - f1 * 0.6F, -0.72F);
      float f2 = class_3532.method_15355(f);
      arg0.method_46416(
         arg1 * -0.4F * class_3532.method_15374(f2 * 3.1415927F),
         0.2F * class_3532.method_15374(f2 * 6.2831855F),
         -0.2F * class_3532.method_15374(f * 3.1415927F)
      );
      float f3 = class_3532.method_15374(f * f * 3.1415927F);
      float f4 = class_3532.method_15374(f2 * 3.1415927F);
      arg0.method_22907(class_7833.field_40716.rotationDegrees(arg1 * (45.0F + f3 * -20.0F)));
      arg0.method_22907(class_7833.field_40718.rotationDegrees(arg1 * f4 * -20.0F));
      arg0.method_22907(class_7833.field_40714.rotationDegrees(f4 * -80.0F));
      arg0.method_22907(class_7833.field_40716.rotationDegrees(arg1 * -45));
   }

   public static CapeWaveSample BAsWa(int arg0, float arg1, float arg2) {
      class_4587 class_4587 = new class_4587();
      yAsVoid(class_4587, arg0, arg1, arg2);
      class_4587.method_46416(arg0 * -0.25F, 0.35F, -0.18F);
      Quaternionf quaternionf = new Quaternionf().rotationXYZ((float)Math.toRadians(-50.0), 0.0F, (float)Math.toRadians(25.0));
      class_4587.method_22907(new Quaternionf(quaternionf.x, arg0 * quaternionf.y, arg0 * quaternionf.z, quaternionf.w));
      class_4587 class_4587x = new class_4587();
      class_4587x.method_34425(class_4587.method_23760().method_23761());
      class_4587x.method_22905(0.72F, 0.72F, 0.72F);
      class_4587x.method_22907(class_7833.field_40718.rotation(arg0 * 0.1F));
      return new CapeWaveSample(new Matrix4f(class_4587x.method_23760().method_23761()), new Matrix4f(class_4587.method_23760().method_23761()));
   }

   public static CapeWaveSample lAsWa(int arg0, float arg1, float arg2, float arg3) {
      Matrix4f matrix4f = BAsWa(arg0, arg1, arg2).arm();
      class_4587 class_4587 = new class_4587();
      yAsVoid(class_4587, arg0, arg1, arg2);
      class_4587.method_46416(arg0 * -0.25F, 0.35F, -0.18F);
      Quaternionf quaternionf = new Quaternionf().rotationXYZ((float)Math.toRadians(15.0), (float)Math.toRadians(-20.0), (float)Math.toRadians(15.0));
      class_4587.method_22907(new Quaternionf(quaternionf.x, arg0 * quaternionf.y, arg0 * quaternionf.z, quaternionf.w));
      class_4587.method_22905(0.72F * arg3, 0.72F * arg3, 0.72F * arg3);
      return new CapeWaveSample(new Matrix4f(class_4587.method_23760().method_23761()), new Matrix4f(matrix4f));
   }

   public static float eAsFloat(float arg0) {
      float f = Float.isFinite(arg0) ? Math.clamp(arg0, 0.0F, 1.0F) : 0.0F;
      float f1 = cAsFloat(Math.clamp(f / 0.22F, 0.0F, 1.0F));
      float f2 = cAsFloat(Math.clamp((1.0F - f) / 0.22F, 0.0F, 1.0F));
      return f1 * f2;
   }

   public static CapeWaveSample YAsWa(CapeWaveSample arg0, int arg1, float arg2, float arg3) {
      float f = Float.isFinite(arg3) ? Math.clamp(arg3, 0.0F, 1.0F) : 0.0F;
      if (f <= 0.0F) {
         return arg0;
      } else {
         float f1 = Float.isFinite(arg2) ? Math.clamp(arg2, 0.0F, 1.0F) : 0.0F;
         Matrix4f matrix4f = arg0.weapon();
         Vector3f vector3f = matrix4f.transformPosition(new Vector3f(x));
         Matrix3f matrix3f = HAsMatrix3f(
            matrix4f.transformDirection(new Vector3f(0.0F, 0.0F, 1.0F)), matrix4f.transformDirection(new Vector3f(0.0F, -1.0F, 0.0F))
         );
         Vector3f vector3f1 = new Vector3f(arg1 * 0.09F, -0.18F, -0.5F);
         Vector3f vector3f2 = new Vector3f(arg1 * 0.72F, -0.5F, 0.48F);
         Matrix3f matrix3f1 = HAsMatrix3f(new Vector3f(vector3f1).negate().add(0.0F, 0.1F, 0.0F), vector3f2);
         Quaternionf quaternionf = new Quaternionf().setFromNormalized(matrix3f1.mul(matrix3f.transpose(new Matrix3f()), new Matrix3f()));
         Quaternionf quaternionf1 = new Quaternionf().slerp(quaternionf, f);
         float f2 = Math.clamp((f1 - 0.22F) / 0.56F, 0.0F, 1.0F);
         float f3 = (float)Math.toRadians(11.0) * (float)Math.sin(f2 * 3.141592653589793 * 2.0);
         Vector3f vector3f3 = quaternionf1.transform(matrix4f.transformDirection(new Vector3f(0.0F, -1.0F, 0.0F)).normalize());
         quaternionf1.premul(new Quaternionf().rotationAxis(arg1 * f3 * f, vector3f3));
         float f4 = 0.012F * (float)Math.sin(f2 * 3.141592653589793) * f;
         Vector3f vector3f4 = new Vector3f(vector3f).lerp(vector3f1, f).add(0.0F, f4, 0.0F);
         Matrix4f matrix4f1 = new Matrix4f().translation(vector3f4).rotate(quaternionf1).translate(-vector3f.x, -vector3f.y, -vector3f.z);
         return new CapeWaveSample(new Matrix4f(matrix4f1).mul(arg0.weapon()), new Matrix4f(matrix4f1).mul(arg0.arm()));
      }
   }

   private static Matrix3f HAsMatrix3f(Vector3f arg0, Vector3f arg1) {
      Vector3f vector3f = new Vector3f(arg0).normalize();
      Vector3f vector3f1 = new Vector3f(arg1).sub(new Vector3f(vector3f).mul(vector3f.dot(arg1))).normalize();
      return new Matrix3f(vector3f, vector3f1, new Vector3f(vector3f).cross(vector3f1));
   }

   private static float cAsFloat(float arg0) {
      return arg0 * arg0 * arg0 * (arg0 * (arg0 * 6.0F - 15.0F) + 10.0F);
   }

   public static void jAsVoid(class_4587 arg0, float arg1) {
      arg0.method_46416(0.0F, -0.375F, 0.165F);
      arg0.method_22905(arg1, arg1, arg1);
      arg0.method_46416(0.0F, 0.375F, -0.165F);
   }

   private AuctionFilterHelper() {
   }
}

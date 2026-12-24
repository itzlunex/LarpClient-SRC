package com.larpclient;

import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public record CapeWaveSample(Matrix4f weapon, Matrix4f arm) {
   public static CapeWaveSample sample(KnifeMesh arg0, KnifeType arg1, int arg2, float arg3, int arg4, float arg5) {
      class_4587 class_4587 = new class_4587();
      arg0.root().transform(class_4587, arg2, arg3, arg4);
      float f = arg0.scale() * arg5;
      class_4587.method_46416(arg4 * arg1.Q * arg0.scale(), arg1.a * arg0.scale(), arg1.d * arg0.scale());
      class_4587.method_22905(f, f, f);
      class_4587.method_46416(-arg4 * arg1.Q, -arg1.a, -arg1.d);
      class_4587 class_4587x = new class_4587();
      arg0.arm().transform(class_4587x, arg2, arg3, arg4);
      if (arg0.armFit() != null) {
         arg0.armFit().translate(class_4587x, arg2, arg3, arg4);
      }

      Quaternionf quaternionf = GuiBlurHelper.LAsQuaternionf(arg0);
      Vector3f vector3f = GuiBlurHelper.EAsVector3f(arg0, arg1, quaternionf, arg5);
      class_4587x.method_22907(new Quaternionf(quaternionf.x, arg4 * quaternionf.y, arg4 * quaternionf.z, quaternionf.w));
      class_4587x.method_46416(arg4 * vector3f.x, vector3f.y, vector3f.z);
      return new CapeWaveSample(new Matrix4f(class_4587.method_23760().method_23761()), new Matrix4f(class_4587x.method_23760().method_23761()));
   }
}

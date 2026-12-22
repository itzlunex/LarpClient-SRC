package lol.lunexsolutions;

import net.minecraft.class_4587;
import net.minecraft.class_7833;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class Switch2 {
   public static final float U = 0.72F;
   public static final float N = (float)Math.toRadians(70.0);
   public static final float C = 0.8F;

   public static float mAsFloat(KnifeType arg0) {
      return switch (arg0) {
         case BAYONET, STILETTO, BUTTERFLY -> 7.5F;
         default -> 8.0F;
      };
   }

   public static float SAsFloat(KnifeType arg0) {
      return 0.0F;
   }

   public static Quaternionf LAsQuaternionf(KnifeMesh arg0) {
      float[] afloat = arg0.root().idle()[0];
      float[] afloat1 = arg0.arm().idle()[0];
      Quaternionf quaternionf = new Quaternionf(afloat1[3], afloat1[4], afloat1[5], afloat1[6]);
      Quaternionf quaternionf1 = new Quaternionf().rotateZ(0.1F);
      Vector3f vector3f = new Quaternionf(afloat[3], afloat[4], afloat[5], afloat[6]).transform(new Vector3f(0.0F, 1.0F, 0.0F));
      Vector3f vector3f1 = quaternionf.transform(quaternionf1.transform(new Vector3f(0.0F, 1.0F, 0.0F)));
      Vector3f vector3f2 = quaternionf.transform(quaternionf1.transform(new Vector3f(0.0F, 0.0F, -1.0F)));
      Vector3f vector3f3 = new Vector3f(vector3f1).cross(vector3f);
      Vector3f vector3f4 = new Vector3f(vector3f1);
      if (vector3f3.lengthSquared() > 1.0E-8F) {
         new Quaternionf().fromAxisAngleRad(vector3f3.normalize(), (float)Math.acos(Math.clamp(vector3f1.dot(vector3f), -1.0F, 1.0F)) - N).transform(vector3f4);
      }

      Vector3f vector3f5 = sAsVector3f(vector3f, new Vector3f(vector3f4).lerp(sAsVector3f(vector3f, new Vector3f(0.0F, 1.0F, 0.0F)), 0.8F));
      Quaternionf quaternionf2 = new Quaternionf().rotationTo(vector3f1, vector3f5);
      quaternionf2.transform(vector3f1);
      quaternionf2.transform(vector3f2);
      Vector3f vector3f6 = new Vector3f(vector3f).fma(-vector3f.dot(vector3f1), vector3f1).normalize();
      Quaternionf quaternionf3 = new Quaternionf()
         .fromAxisAngleRad(vector3f1, (float)Math.atan2(new Vector3f(vector3f2).cross(vector3f6).dot(vector3f1), vector3f2.dot(vector3f6)));
      return new Quaternionf(quaternionf).conjugate().mul(quaternionf3).mul(quaternionf2).mul(quaternionf).normalize();
   }

   private static Vector3f sAsVector3f(Vector3f arg0, Vector3f arg1) {
      Vector3f vector3f = new Vector3f(arg1).fma(-arg1.dot(arg0), arg0).normalize();
      return vector3f.mul((float)Math.sin(N)).fma((float)Math.cos(N), arg0);
   }

   public static float rAsFloat(KnifeType arg0) {
      return switch (arg0) {
         case BAYONET -> -0.03F;
         case STILETTO -> -0.07F;
         case BUTTERFLY -> -0.09F;
         default -> 0.0F;
      };
   }

   public static Vector3f EAsVector3f(KnifeMesh arg0, KnifeType arg1, Quaternionf arg2, float arg3) {
      float[] afloat = arg0.root().idle()[0];
      float[] afloat1 = arg0.arm().idle()[0];
      Vector3f vector3f = new Quaternionf(afloat[3], afloat[4], afloat[5], afloat[6]).transform(new Vector3f(0.0F, rAsFloat(arg1) * arg0.scale() * arg3, 0.0F));
      return new Quaternionf(afloat1[3], afloat1[4], afloat1[5], afloat1[6]).mul(arg2).conjugate().transform(vector3f);
   }

   public static void JDoubleOps(class_4587 arg0, KnifeType arg1, int arg2, boolean arg3) {
      double d0 = arg3 ? -0.5 : -1.0;
      double PDoubleOps = mAsFloat(arg1);
      arg0.method_22904(
         arg2 * (5.0 - d0 * Math.cos(0.1) + PDoubleOps * Math.sin(0.1)) / 16.0, -(2.0 + d0 * Math.sin(0.1) + PDoubleOps * Math.cos(0.1)) / 16.0, -SAsFloat(arg1) / 16.0F
      );
   }

   public static Matrix4f TAsMatrix4f(Matrix4f arg0, KnifeType arg1, int arg2, boolean arg3) {
      class_4587 class_4587 = new class_4587();
      class_4587.method_34425(arg0);
      class_4587.method_22905(0.72F, 0.72F, 0.72F);
      JDoubleOps(class_4587, arg1, arg2, arg3);
      class_4587.method_46416(arg2 * -5 / 16.0F, 0.125F, 0.0F);
      class_4587.method_22907(class_7833.field_40718.rotation(arg2 * 0.1F));
      return new Matrix4f(class_4587.method_23760().method_23761());
   }

   private Switch2() {
   }
}

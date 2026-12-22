package lol.lunexsolutions;

import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class MatrixStackHelper {
   public static Matrix4f cAsMatrix4f(Matrix4f arg0, SahurMeshReader.Type_u arg1, float arg2, float arg3, float arg4, float arg5, float arg6, boolean arg7) {
      float f = 1.8F / arg1.height() * arg6;
      return arg0.identity().translate(arg2, arg3, arg4).rotateY(-arg5).scale(f, f * (arg7 ? 0.8333334F : 1.0F), f).translate(0.0F, -arg1.minimumY(), 0.0F);
   }

   public static Vector3f gAsVector3f(boolean arg0) {
      return arg0 ? new Vector3f(-0.035F, -0.1025F, -0.03F) : new Vector3f(0.066F, -0.105F, -0.053F);
   }

   public static Vector3f BAsVector3f(SahurMeshReader.Type_u arg0, Vector3f arg1, float arg2, boolean arg3) {
      float f = 1.8F / arg0.height() * arg2;
      return new Vector3f(arg1.x * f, (arg1.y - arg0.minimumY()) * f * (arg3 ? 0.8333334F : 1.0F), arg1.z * f);
   }

   public static Vector3f YAsVector3f(SahurMeshReader.Type_u arg0, boolean arg1, float arg2, boolean arg3) {
      return BAsVector3f(arg0, gAsVector3f(arg1), arg2, arg3);
   }

   public static void QAsVoid(class_4587 arg0, SahurMeshReader.Type_u arg1, boolean arg2, float arg3, boolean arg4, float arg5) {
      JDoubleOps(arg0, arg1, arg2, gAsVector3f(arg2), arg3, arg4, arg5);
   }

   public static void JDoubleOps(class_4587 arg0, SahurMeshReader.Type_u arg1, boolean arg2, Vector3f arg3, float arg4, boolean arg5, float arg6) {
      Vector3f vector3f = BAsVector3f(arg1, arg3, arg4, arg5);
      float f = arg6 * 0.9375F;
      arg0.method_22904(vector3f.x / f, 1.501 - (vector3f.y + (arg5 ? arg6 * 0.125F : 0.0F)) / f, -vector3f.z / f);
      arg0.method_46416((arg2 ? 1 : -1) / 16.0F, -0.625F, 0.125F);
   }

   private MatrixStackHelper() {
   }
}

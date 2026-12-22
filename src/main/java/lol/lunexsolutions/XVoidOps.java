package lol.lunexsolutions;

import net.minecraft.class_4184;
import net.minecraft.class_4604;
import net.minecraft.class_5636;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public final class XVoidOps {
   private static final Matrix4f H = new Matrix4f();
   private static final Matrix4f v = new Matrix4f();
   private static final Vector4f w = new Vector4f();
   private static class_5636 x = class_5636.field_27888;
   private static boolean W;
   private static float z;
   private static float E;
   private static class_4604 y;

   public static void XVoidOps(float arg0) {
      z = arg0;
   }

   public static void HAsVoid(float arg0) {
      E = arg0;
   }

   public static float EntityDistanceCalc() {
      return E;
   }

   public static void bAsVoid(class_4604 arg0) {
      y = arg0;
   }

   public static class_4604 BAsFrustum() {
      return y;
   }

   public static void wAsVoid(class_4184 arg0, Matrix4fc arg1, Matrix4fc arg2, Vector4fc arg3) {
      H.set(arg1);
      FontPreset.set(arg2);
      StartupPresentation.set(arg3);
      x = arg0.method_19334();
      W = true;
   }

   public static boolean QAsBoolean() {
      return W;
   }

   public static Matrix4fc VAsMatrix4fc() {
      return H;
   }

   public static Matrix4fc CAsMatrix4fc() {
      return v;
   }

   public static Matrix4f pAsMatrix4f(Matrix4f arg0) {
      return arg0.set(v).mul(H);
   }

   public static Vector4fc VAsVector4fc() {
      return w;
   }

   public static class_5636 bAsCameraSubmersionType() {
      return x;
   }

   public static float pAsFloat() {
      return z;
   }

   private XVoidOps() {
   }
}

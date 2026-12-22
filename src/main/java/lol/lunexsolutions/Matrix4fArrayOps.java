package lol.lunexsolutions;

import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class Matrix4fArrayOps {
   public static final double P = 0.08;
   private KnifeMesh Y;
   private int F;
   private int W;
   private float Q;
   private double p = 0.0 / 0.0;
   private double U = -1.0 / 0.0;
   private Matrix4f[] V;
   private Matrix4f[] j;

   public void aAsVoid() {
      this.Y = null;
      this.V = this.j = null;
      this.p = 0.0 / 0.0;
      this.U = -1.0 / 0.0;
   }

   public Matrix4f[] yAsMatrix4fArray(KnifeMesh arg1, KnifeType arg2, GenericBjState.Type_i arg3, int arg4, float arg5, double arg6) {
      int i = this.Y == arg1
            && this.F == arg4
            && this.Q == arg5
            && Double.isFinite(arg6)
            && Double.isFinite(this.p)
            && !(arg6 < this.p)
            && !(arg6 - this.p > 0.5)
         ? 0
         : 1;
      if (i != 0) {
         this.aAsVoid();
         this.Y = arg1;
         this.F = arg4;
         this.Q = arg5;
         this.V = xAsMatrix4fArray(arg1.parts().size() + 2);
         this.j = xAsMatrix4fArray(this.V.length);
      } else if (arg3.q || arg6 - this.U < 0.08 && arg3.J != this.W) {
         for (int j = 0; j < this.V.length; j++) {
            this.j[j].set(this.V[j]);
         }

         this.U = arg6;
      }

      Wa Wa = lol.lunexsolutions.Wa.sample(arg1, arg2, arg3.J, arg3.L, arg4, arg5);
      this.V[0].set(Wa.weapon());
      this.V[1].set(Wa.arm());
      class_4587 class_4587 = new class_4587();

      for (int k = 0; k < arg1.parts().size(); k++) {
         class_4587.method_22903();
         arg1.parts().get(k).transform(class_4587, arg3.J, arg3.L, arg4);
         this.V[k + 2].set(class_4587.method_23760().method_23761());
         class_4587.method_22909();
      }

      float f = (float)Math.clamp((arg6 - this.U) / 0.08, 0.0, 1.0);
      if (f < 1.0F) {
         f = 1.0F - (1.0F - f) * (1.0F - f);
         Matrix4f matrix4f = new Matrix4f(this.V[0]).invert().mul(this.V[1]);
         Matrix4f matrix4f1 = new Matrix4f(this.j[0]).invert().mul(this.j[1]);
         PlayerActionHandler(matrix4f1, matrix4f, f);
         PlayerActionHandler(this.j[0], this.V[0], f);
         this.V[1].set(this.V[0]).mul(matrix4f);

         for (int l = 2; l < this.V.length; l++) {
            PlayerActionHandler(this.j[l], this.V[l], f);
         }
      }

      this.p = arg6;
      this.W = arg3.J;
      return this.V;
   }

   private static Matrix4f[] xAsMatrix4fArray(int arg0) {
      Matrix4f[] amatrix4f = new Matrix4f[arg0];

      for (int i = 0; i < arg0; i++) {
         amatrix4f[i] = new Matrix4f();
      }

      return amatrix4f;
   }

   private static void PlayerActionHandler(Matrix4f arg0, Matrix4f arg1, float arg2) {
      Vector3f vector3f = arg0.getTranslation(new Vector3f()).lerp(arg1.getTranslation(new Vector3f()), arg2);
      Quaternionf quaternionf = arg0.getUnnormalizedRotation(new Quaternionf())
         .normalize()
         .slerp(arg1.getUnnormalizedRotation(new Quaternionf()).normalize(), arg2);
      Vector3f vector3f1 = arg0.getScale(new Vector3f()).lerp(arg1.getScale(new Vector3f()), arg2);
      arg1.translationRotateScale(vector3f, quaternionf, vector3f1);
   }
}

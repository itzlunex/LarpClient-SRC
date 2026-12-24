package lol.lunexsolutions.module;

import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class RotationAngles {
   public float n;
   public float m;

   public RotationAngles(float arg1, float arg2) {
      this.n = arg1;
      this.m = arg2;
   }

   public RotationAngles mAsL6() {
      return new RotationAngles(this.n, this.m);
   }

   public float mAsFloat(RotationAngles arg1) {
      return Math.abs(class_3532.method_15393(this.n - arg1.n)) + Math.abs(class_3532.method_15393(this.m - arg1.m));
   }

   public class_243 rAsVec3d() {
      return lk.MAsVec3d(this.n, this.m);
   }

   @Override
   public String toString() {
      return "Rotation(yaw=" + this.n + ", pitch=" + this.m + ")";
   }
}

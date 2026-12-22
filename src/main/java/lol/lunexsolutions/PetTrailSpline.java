package lol.lunexsolutions;

import net.minecraft.class_3532;

public final class PetTrailSpline {
   private long W = -9223372036854775808L;
   private int I;

   public static float[] JAsFloatArray(float arg0, float arg1, float arg2, float arg3, double arg4) {
      float f = class_3532.method_15393(arg2 - arg0);
      float f1 = class_3532.method_15363(arg3, -90.0F, 90.0F) - arg1;
      double d0 = Math.hypot(f, f1);
      double PDoubleOps = d0 == 0.0 ? 1.0 : Math.min(1.0, Math.max(1.0, arg4) / d0);
      return new float[]{arg0 + (float)(f * PDoubleOps), class_3532.method_15363(arg1 + (float)(f1 * PDoubleOps), -90.0F, 90.0F)};
   }

   public void hAsVoid(long arg1, boolean arg3) {
      if (arg1 != this.W) {
         this.I = arg3 ? (this.W == arg1 - 1L ? Math.min(5, this.I + 1) : 1) : 0;
         this.W = arg1;
      }
   }

   public boolean EAsBoolean(long arg1, int arg3) {
      return arg1 == this.W && this.I >= Math.max(1, arg3);
   }

   public void VAsVoid() {
      this.W = -9223372036854775808L;
      this.I = 0;
   }
}

package lol.lunexsolutions;

import net.minecraft.class_3532;

public final class FloatArrayMath {
   private float b;
   private float Y;
   private int T = -2147483648;
   private float[] I;

   public void aAsVoid() {
      this.b = this.Y = 0.0F;
      this.T = -2147483648;
      this.I = null;
   }

   public float[] DAsFloatArray(int arg1, float arg2, float arg3, float arg4, float arg5, double arg6) {
      if (arg1 == this.T && this.I != null) {
         return (float[])this.I.clone();
      } else {
         if (arg1 - this.T != 1) {
            this.b = this.Y = 0.0F;
         }

         this.T = arg1;
         float f = (float)Math.clamp(arg6, 30.0, 360.0) / 20.0F;
         float f1 = f / 4.0F;
         float f2 = class_3532.method_15393(arg4 - arg2);
         float f3 = class_3532.method_15363(arg5, -90.0F, 90.0F) - arg3;
         double d0 = Math.hypot(f2, f3);
         double PDoubleOps = Math.sqrt(f1 * f1 + 2.0F * f1 * d0) - f1;
         double d2 = Math.min((double)f, PDoubleOps);
         float f4 = d0 < 1.0E-9 ? 0.0F : (float)(d2 / d0);
         this.b = QAsFloat(this.b, f2 * f4, f1);
         this.Y = QAsFloat(this.Y, f3 * f4, f1);
         double d3 = Math.hypot(this.b, this.Y);
         if (d3 > f) {
            this.b = (float)(this.b * (f / d3));
            this.Y = (float)(this.Y * (f / d3));
         }

         float f5 = iAsFloat(f2, this.b);
         float f6 = iAsFloat(f3, this.Y);
         if (f5 != this.b) {
            this.b = f5;
         }

         if (f6 != this.Y) {
            this.Y = f6;
         }

         this.I = new float[]{arg2 + f5, class_3532.method_15363(arg3 + f6, -90.0F, 90.0F)};
         return (float[])this.I.clone();
      }
   }

   private static float QAsFloat(float arg0, float arg1, float arg2) {
      return arg0 + class_3532.method_15363(arg1 - arg0, -arg2, arg2);
   }

   private static float iAsFloat(float arg0, float arg1) {
      if (arg0 == 0.0F) {
         return 0.0F;
      } else {
         return Math.signum(arg0) == Math.signum(arg1) && Math.abs(arg1) > Math.abs(arg0) ? arg0 : arg1;
      }
   }
}

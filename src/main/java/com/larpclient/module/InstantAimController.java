package com.larpclient.module;

import net.minecraft.class_3532;

public final class InstantAimController {
   private float F;
   private float B;
   private float G = 0.0F / 0.0F;

   public RotationAngles MAsL6(RotationAngles arg1, RotationAngles arg2) {
      if (arg1 != null && arg2 != null) {
         float f = RotationMath.aAsFloat(arg1.n, arg2.n) - arg1.n;
         float f1 = arg2.m - arg1.m;
         float f2 = RotationMath.TAsFloat();
         if (Float.isFinite(f2) && !(f2 <= 1.0E-5F)) {
            if (!Float.isFinite(this.G) || Math.abs(this.G - f2) > 1.0E-5F) {
               this.F = 0.0F;
               this.B = 0.0F;
               this.G = f2;
            }

            float f3 = this.VAsFloat(f, f2);
            float f4 = this.AAsFloat(f1, f2);
            float f5 = arg1.m + f4;
            float f6 = class_3532.method_15363(f5, -90.0F, 90.0F);
            if (f6 != f5) {
               this.B = 0.0F;
            }

            return new RotationAngles(arg1.n + f3, f6);
         } else {
            this.vAsVoid();
            return new RotationAngles(arg1.n + qAsFloat(f), class_3532.method_15363(arg1.m + qAsFloat(f1), -90.0F, 90.0F));
         }
      } else {
         return arg2 != null ? arg2 : arg1;
      }
   }

   private float VAsFloat(float arg1, float arg2) {
      if (!Float.isFinite(arg1)) {
         this.F = 0.0F;
         return 0.0F;
      } else {
         float f = arg1 + this.F;
         float f1 = Math.round(f / arg2) * arg2;
         this.F = f - f1;
         return f1;
      }
   }

   private float AAsFloat(float arg1, float arg2) {
      if (!Float.isFinite(arg1)) {
         this.B = 0.0F;
         return 0.0F;
      } else {
         float f = arg1 + this.B;
         float f1 = Math.round(f / arg2) * arg2;
         this.B = f - f1;
         return f1;
      }
   }

   private static float qAsFloat(float arg0) {
      return Float.isFinite(arg0) ? arg0 : 0.0F;
   }

   public void vAsVoid() {
      this.F = 0.0F;
      this.B = 0.0F;
      this.G = 0.0F / 0.0F;
   }
}

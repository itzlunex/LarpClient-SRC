package com.larpclient.module;

import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public final class CrystalCalcHelper implements HitChanceHelper {
   private final SecureRandom E = new SecureRandom();
   private float j = 0.0F;
   private float R = 0.0F;

   @Override
   public RotationAngles rotate(RotationAngles arg1, RotationAngles arg2, class_1309 arg3, boolean arg4, boolean arg5) {
      if (arg1 != null && arg2 != null) {
         float f = RotationMath.WAsFloat(arg1.n, arg2.n);
         float f1 = arg2.m - arg1.m;
         float f2 = (float)Math.hypot(f, f1);
         float f3;
         if (!arg5) {
            f3 = this.AAsFloat(45.0F, 65.0F);
         } else if (arg4) {
            f3 = this.AAsFloat(35.0F, 50.0F);
         } else {
            f3 = this.AAsFloat(28.0F, 42.0F);
         }

         this.j = class_3532.method_16439(0.35F, this.j, f3);
         this.R = class_3532.method_16439(0.3F, this.R, f3 * 0.75F);
         float f4 = class_3532.method_15363(f, -this.j, this.j);
         float f5 = class_3532.method_15363(f1, -this.R, this.R);
         if (f2 < 8.0F) {
            float f6 = Math.max(0.45F, f2 / 8.0F);
            f4 *= f6;
            f5 *= f6;
         }

         return new RotationAngles(arg1.n + f4, class_3532.method_15363(arg1.m + f5, -90.0F, 90.0F));
      } else {
         return arg1 != null ? arg1 : arg2;
      }
   }

   private float AAsFloat(float arg1, float arg2) {
      return arg1 + this.E.nextFloat() * (arg2 - arg1);
   }

   @Override
   public void reset() {
      this.j = 0.0F;
      this.R = 0.0F;
   }
}

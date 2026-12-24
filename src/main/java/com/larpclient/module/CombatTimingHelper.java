package com.larpclient.module;

import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public final class CombatTimingHelper implements HitChanceHelper {
   private final SecureRandom X = new SecureRandom();
   private float D;
   private float u;
   private float p = 0.0F;
   private float T = 0.0F;

   @Override
   public RotationAngles rotate(RotationAngles arg1, RotationAngles arg2, class_1309 arg3, boolean arg4, boolean arg5) {
      if (arg1 != null && arg2 != null) {
         this.D += 0.065F;
         this.u += 0.045F;
         float f = (float)(Math.sin(this.D) * 0.800000011920929 + Math.cos(this.D * 0.5) * 0.4000000059604645);
         float f1 = (float)(Math.cos(this.u) * 0.5);
         float f2 = RotationMath.aAsFloat(arg1.n, arg2.n + f);
         float f3 = class_3532.method_15363(arg2.m + f1, -90.0F, 90.0F);
         float f4 = f2 - arg1.n;
         float f5 = f3 - arg1.m;
         float f6 = (float)Math.hypot(f4, f5);
         float f7 = arg5 ? this.GAsFloat(40.0F, 60.0F) : this.GAsFloat(55.0F, 85.0F);
         float f8 = arg5 ? this.GAsFloat(25.0F, 40.0F) : this.GAsFloat(35.0F, 55.0F);
         this.p = class_3532.method_16439(0.3F, this.p, f7);
         this.T = class_3532.method_16439(0.3F, this.T, f8);
         float f9 = class_3532.method_15363(f4, -this.p, this.p);
         float f10 = class_3532.method_15363(f5, -this.T, this.T);
         if (f6 < 6.0F) {
            float f11 = Math.max(0.4F, f6 / 6.0F);
            f9 *= f11;
            f10 *= f11;
         }

         return new RotationAngles(arg1.n + f9, class_3532.method_15363(arg1.m + f10, -90.0F, 90.0F));
      } else {
         return arg1 != null ? arg1 : arg2;
      }
   }

   private float GAsFloat(float arg1, float arg2) {
      return arg1 + this.X.nextFloat() * (arg2 - arg1);
   }

   @Override
   public void reset() {
      this.D = this.u = this.p = this.T = 0.0F;
   }
}

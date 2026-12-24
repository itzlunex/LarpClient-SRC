package com.larpclient.module;

import java.security.SecureRandom;
import net.minecraft.class_1309;
import net.minecraft.class_3532;

public final class RayCastHelper implements HitChanceHelper {
   private final SecureRandom q = new SecureRandom();
   private int l;
   private int V;
   private float d;
   private float I;

   @Override
   public RotationAngles rotate(RotationAngles arg1, RotationAngles arg2, class_1309 arg3, boolean arg4, boolean arg5) {
      this.l++;
      this.V++;
      float f = RotationMath.WAsFloat(arg1.n, arg2.n);
      float f1 = arg2.m - arg1.m;
      if (this.l % 5 == 0) {
         float f2 = arg5 ? this.zAsFloat(-1.0F, 1.0F) : this.zAsFloat(-3.0F, 3.0F);
         float f3 = arg5 ? this.zAsFloat(-0.5F, 0.5F) : this.zAsFloat(-1.5F, 1.5F);
         if (Math.abs(f) < 8.0F && Math.abs(f1) < 6.0F) {
            f2 *= 0.2F;
            f3 *= 0.2F;
         }

         float f4 = this.V > 20 ? 0.45F : 0.25F;
         this.d = class_3532.method_16439(f4, this.d, f2);
         this.I = class_3532.method_16439(f4, this.I, f3);
      }

      float f6 = arg4 ? this.zAsFloat(80.0F, 130.0F) : this.zAsFloat(50.0F, 80.0F);
      float f7 = arg4 ? this.zAsFloat(50.0F, 80.0F) : this.zAsFloat(30.0F, 50.0F);
      float f8 = class_3532.method_15363(f + this.d, -f6, f6);
      float f5 = class_3532.method_15363(f1 + this.I, -f7, f7);
      return new RotationAngles(arg1.n + f8, class_3532.method_15363(arg1.m + f5, -90.0F, 90.0F));
   }

   private float zAsFloat(float arg1, float arg2) {
      return arg1 + this.q.nextFloat() * (arg2 - arg1);
   }

   @Override
   public void reset() {
      this.l = 0;
      this.V = 0;
      this.d = 0.0F;
      this.I = 0.0F;
   }

   @Override
   public void targetChanged(class_1309 arg1) {
      this.V = 0;
   }
}

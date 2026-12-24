package com.larpclient.module;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3532;

public final class TargetFilter implements HitChanceHelper {
   private final Random U = new Random();
   private final float[] M = new float[30];
   private int u;
   private int T;
   private int n;

   public TargetFilter() {
      this.reset();
   }

   @Override
   public RotationAngles rotate(RotationAngles arg1, RotationAngles arg2, class_1309 arg3, boolean arg4, boolean arg5) {
      if (arg1 != null && arg2 != null) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         System.arraycopy(this.M, 0, this.M, 1, 29);
         this.M[0] = arg2.m;
         this.u++;
         if (arg4) {
            this.n = 2;
         } else if (this.n > 0) {
            this.n--;
         }

         float f = (class_310.field_1724 != null ? class_310.field_1724.field_6012 : 0) + class_310.method_61966().method_60637(false);
         float f1 = (float)(Math.sin(f * 0.4000000008323731) * 3.0 + Math.sin(f * 0.9500002390239708 + 1.4000004888461306) * 2.0);
         float f2 = (float)(Math.cos(f * 0.5F + 0.7000001555309916) * 0.5 + Math.cos(f * 0.7800000620494261 + 3.10000031689524) * 1.5);
         int i = class_3532.method_15340(10 - this.u, 0, 29);
         float f3 = this.M[i] + f2 * 1.5F;
         float f4 = this.UAsFloat(arg1.m, f3, this.UAsFloat(0.1F, 0.5F));
         float f5 = this.UAsFloat(arg1.n, arg2.n + f1, this.UAsFloat(0.1F, 0.4F));
         if (arg4 || this.n > 0) {
            if (!arg5) {
               f5 = arg2.n;
               f4 = arg2.m;
            }

            f1 = class_3532.method_15363(f1, -0.05F, 0.05F);
            f2 = class_3532.method_15363(f2, -0.05F, 0.05F);
         }

         if (this.u <= 4 && this.T % 2 == 0 && class_310.field_1724 != null && !arg4) {
            f5 = Aura.FAsFloat();
         }

         if (arg4) {
            this.T++;
            this.u = 0;
         }

         return new RotationAngles(f5 + f1, class_3532.method_15363(f4 + f2, -90.0F, 90.0F));
      } else {
         return arg1 != null ? arg1 : arg2;
      }
   }

   private float UAsFloat(float arg1, float arg2, float arg3) {
      float f = class_3532.method_15363(arg3, 0.0F, 1.0F);
      float f1 = RotationMath.WAsFloat(arg1, arg2);
      if (Math.abs(f1) < 0.5F) {
         return arg2;
      } else {
         float f2 = RotationMath.tAsFloat(arg1, arg1 + f1 * f);
         return Math.abs(RotationMath.WAsFloat(f2, arg2)) < 0.5F ? arg2 : f2;
      }
   }

   private float UAsFloat(float arg1, float arg2) {
      return arg1 + this.U.nextFloat() * (arg2 - arg1);
   }

   @Override
   public int ticksToReach(RotationAngles arg1, RotationAngles arg2) {
      if (arg1 != null && arg2 != null) {
         float f = Math.abs(RotationMath.WAsFloat(arg1.n, arg2.n));
         float f1 = Math.abs(arg2.m - arg1.m);
         return class_3532.method_15340((int)Math.ceil(Math.max(f / 45.0F, f1 / 25.0F)), 0, 8);
      } else {
         return 0;
      }
   }

   @Override
   public float yawSpeed() {
      return 45.0F;
   }

   @Override
   public float pitchSpeed() {
      return 25.0F;
   }

   @Override
   public void reset() {
      Arrays.fill(this.M, MAsBoolean() ? Aura.KAsFloat() : 0.0F);
      this.u = 0;
      this.T = 0;
      this.n = 0;
   }

   private static boolean MAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310 != null && class_310.field_1724 != null;
   }

   @Override
   public void targetChanged(class_1309 arg1) {
      Arrays.fill(this.M, MAsBoolean() ? Aura.KAsFloat() : 0.0F);
      this.u = 0;
   }
}

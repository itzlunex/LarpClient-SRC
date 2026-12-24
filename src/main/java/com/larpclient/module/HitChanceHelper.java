package com.larpclient.module;

import net.minecraft.class_1309;
import net.minecraft.class_3532;

public interface HitChanceHelper {
   RotationAngles rotate(RotationAngles arg1, RotationAngles arg2, class_1309 arg3, boolean arg4, boolean arg5);

   default int ticksToReach(RotationAngles arg1, RotationAngles arg2) {
      if (arg1 != null && arg2 != null) {
         float f = Math.abs(RotationMath.WAsFloat(arg1.n, arg2.n));
         float f1 = Math.abs(arg2.m - arg1.m);
         float f2 = Math.max(1.0F, this.yawSpeed());
         float f3 = Math.max(1.0F, this.pitchSpeed());
         return class_3532.method_15340((int)Math.ceil(Math.max(f / f2, f1 / f3)), 0, 8);
      } else {
         return 0;
      }
   }

   default float yawSpeed() {
      return 30.0F;
   }

   default float pitchSpeed() {
      return 18.0F;
   }

   default void reset() {
   }

   default void targetChanged(class_1309 arg1) {
   }
}

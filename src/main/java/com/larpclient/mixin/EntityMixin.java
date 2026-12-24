package com.larpclient.mixin;

import com.larpclient.CometSkyEffect;
import com.larpclient.module.AimAssist;
import com.larpclient.module.GrimSpeed;
import com.larpclient.module.Speed;
import com.larpclient.module.TargetStrafe;
import com.larpclient.module.WTap;
import net.minecraft.class_1297;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1297.class})
public class EntityMixin {
   @Inject(
      method = {"method_30634(DDD)V", "method_5808(DDDFF)V", "method_74862(Lnet/minecraft/class_10182;Lnet/minecraft/class_10182;Ljava/util/Set;)V"},
      at = {@At("RETURN")}
   )
   private void M(CallbackInfo arg1) {
      if (((Object)this) instanceof class_746 class_746) {
         Speed.dAsVoid(class_746);
         TargetStrafe.LAsVoid(class_746);
         GrimSpeed.PAsVoid(class_746);
         AimAssist.fAsVoid(class_746);
         WTap.RAsVoid(class_746);
         CometSkyEffect.uAsVoid();
      }
   }
}

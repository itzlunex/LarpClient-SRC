package com.larpclient.mixin;

import com.larpclient.WalkRigAccess;
import com.larpclient.EmoteRenderAccess;
import com.larpclient.EmoteRigPose;
import net.minecraft.class_10034;
import net.minecraft.class_10055;
import net.minecraft.class_572;
import net.minecraft.class_591;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_572.class})
public abstract class BipedEntityModelMixin {
   @Inject(
      method = {"method_17087(Lnet/minecraft/class_10034;)V"},
      at = {@At("TAIL")}
   )
   private void N(class_10034 arg1, CallbackInfo arg2) {
      if (arg1 instanceof EmoteRenderAccess o6) {
         float f = o6.lunex$emoteWeight();
         if (!(f <= 0.0F)) {
            EmoteRigPose.iAsVoid((class_572<?>)(Object)this, o6.lunex$emoteSample(), f);
            if (((Object)this) instanceof class_591 && arg1 instanceof class_10055 class_10055) {
               float[] afloat = EmoteRigPose.AAsFloatArray(o6.lunex$emoteSample(), f);
               if (afloat != null) {
                  ((WalkRigAccess)this).lunexApplyJoints(afloat, class_10055);
               }
            }
         }
      }
   }
}

package com.larpclient.mixin;

import com.larpclient.HandEffectRenderer;
import com.larpclient.HandChamsHelper;
import com.larpclient.HandChamsOutline;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_757;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_757.class})
public abstract class GameRendererMixin {
   @WrapOperation(
      method = {"method_3188(Lnet/minecraft/class_9779;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_3172(FZLorg/joml/Matrix4f;)V"
      )}
   )
   private void h(class_757 arg1, float arg2, boolean arg3, Matrix4f arg4, Operation<Void> arg5) {
      if (arg1.method_35765()) {
         HandEffectRenderer.KAsVoid();
         HandChamsHelper.lAsVoid();
         HandChamsOutline.eAsVoid();
      }

      boolean flag = !arg1.method_35765() && HandChamsHelper.xAsBoolean();
      boolean flag1 = !arg1.method_35765() && HandEffectRenderer.fAsBoolean();
      boolean flag2 = !arg1.method_35765() && HandChamsOutline.FAsBoolean();
      boolean flag3 = false;

      try {
         arg5.call(new Object[]{arg1, arg2, arg3, arg4});
         flag3 = true;
      } finally {
         if (flag) {
            if (flag3) {
               HandChamsHelper.kAsVoid();
            } else {
               HandChamsHelper.lAsVoid();
            }
         }

         if (flag1) {
            if (flag3) {
               HandEffectRenderer.cAsVoid();
            } else {
               HandEffectRenderer.lAsVoid();
            }
         }

         if (flag2) {
            if (flag3) {
               HandChamsOutline.qAsVoid();
            } else {
               HandChamsOutline.eAsVoid();
            }
         }
      }
   }
}

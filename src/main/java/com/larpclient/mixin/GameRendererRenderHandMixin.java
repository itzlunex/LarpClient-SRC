package com.larpclient.mixin;

import com.larpclient.FreecamCamera;
import com.larpclient.module.Freecam;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_757.class})
public abstract class GameRendererRenderHandMixin {
   @ModifyExpressionValue(
      method = {"method_3172(FZLorg/joml/Matrix4f;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_5498;method_31034()Z"
      )}
   )
   private boolean d(boolean arg1) {
      return FreecamCamera.oAsBoolean() ? Freecam.oAsBoolean() : arg1;
   }
}

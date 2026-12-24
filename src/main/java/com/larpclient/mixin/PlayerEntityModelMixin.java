package com.larpclient.mixin;

import com.larpclient.KorbloxRenderAccess;
import com.larpclient.EntityRenderHelper;
import com.larpclient.KeyInputHelper;
import net.minecraft.class_10055;
import net.minecraft.class_591;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_591.class})
public abstract class PlayerEntityModelMixin implements KeyInputHelper {
   private static final String E = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V";
   @Unique
   private boolean r;
   @Unique
   private boolean w;

   @Override
   public void lunex$markSkin() {
      this.r = true;
   }

   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      at = {@At("HEAD")}
   )
   private void f(class_10055 arg1, CallbackInfo arg2) {
      if (this.w) {
         ((class_591)(Object)this).field_3398.field_3665 = true;
         this.w = false;
      }
   }

   @Inject(
      method = {"method_62110(Lnet/minecraft/class_10055;)V"},
      at = {@At("TAIL")}
   )
   private void h(class_10055 arg1, CallbackInfo arg2) {
      KorbloxRenderAccess mc = (KorbloxRenderAccess)arg1;
      if (EntityRenderHelper.gAsBoolean((class_591)(Object)this, this.r, mc.lunex$headless(), mc.lunex$korblox())) {
         this.w = true;
      }
   }
}

package com.larpclient.mixin;

import com.larpclient.NameTagCache;
import com.larpclient.module.Capes;
import com.larpclient.module.SkinChanger;
import java.util.UUID;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_742.class})
public class AbstractClientPlayerEntityMixin {
   @Inject(
      method = {"method_52814()Lnet/minecraft/class_8685;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void h(CallbackInfoReturnable<class_8685> arg1) {
      UUID uuid = ((class_742)(Object)this).method_5667();
      class_8685 class_8685 = NameTagCache.HAsSkinTextures(uuid, (class_8685)arg1.getReturnValue());
      SkinChanger skinchanger = SkinChanger.pAsSkinChanger();
      if (skinchanger != null) {
         class_8685 = skinchanger.aAsSkinTextures(uuid, class_8685);
      }

      Capes capes = Capes.gAsCapes();
      arg1.setReturnValue(capes == null ? class_8685 : capes.LAsSkinTextures(uuid, class_8685));
   }
}

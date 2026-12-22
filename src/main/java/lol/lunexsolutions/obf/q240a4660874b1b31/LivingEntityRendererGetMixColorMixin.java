package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.HitFX;
import net.minecraft.class_10042;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_922.class})
public class LivingEntityRendererGetMixColorMixin {
   @Inject(
      method = {"method_62484(Lnet/minecraft/class_10042;)I"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void p(class_10042 arg1, CallbackInfoReturnable<Integer> arg2) {
      HitFX hitfx = HitFX.tAsHitFX();
      if (arg1.field_53460 && hitfx != null && hitfx.vAsBoolean()) {
         arg2.setReturnValue(hitfx.lAsInt());
      }
   }
}

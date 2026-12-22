package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.HitFX;
import net.minecraft.class_1297;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public class ClientPlayerEntityAddCritParticlesMixin {
   @Inject(
      method = {"method_7277(Lnet/minecraft/class_1297;)V", "method_7304(Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void g(class_1297 arg1, CallbackInfo arg2) {
      HitFX hitfx = HitFX.tAsHitFX();
      if (hitfx != null && hitfx.isOperational()) {
         arg2.cancel();
      }
   }
}

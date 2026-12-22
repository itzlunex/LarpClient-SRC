package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.module.SelfVisuals;
import net.minecraft.class_10042;
import net.minecraft.class_1921;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_922.class})
public class LivingEntityRendererGetRenderLayerMixin {
   @Inject(
      method = {"method_24302(Lnet/minecraft/class_10042;ZZZ)Lnet/minecraft/class_1921;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void t(class_10042 arg1, boolean arg2, boolean arg3, boolean arg4, CallbackInfoReturnable<class_1921> arg5) {
      if (!CosmeticSubmissionHandler.bAsBoolean() && SelfVisuals.HAsBoolean(arg1)) {
         arg5.setReturnValue(null);
      }
   }
}

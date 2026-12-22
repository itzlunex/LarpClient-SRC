package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Module3DUI;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public abstract class InGameHudRenderMixin {
   @Inject(
      method = {"method_1753(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void Q(CallbackInfo arg1) {
      if (Module3DUI.WAsBoolean()) {
         arg1.cancel();
      }
   }
}

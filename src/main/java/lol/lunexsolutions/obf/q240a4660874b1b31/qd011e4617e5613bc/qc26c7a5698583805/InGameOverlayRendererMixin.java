package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qc26c7a5698583805;

import lol.lunexsolutions.RealisticWater;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4603.class})
public abstract class InGameOverlayRendererMixin {
   @Inject(
      method = {"method_23069(Lnet/minecraft/class_310;Lnet/minecraft/class_4587;Lnet/minecraft/class_4597;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private static void B(CallbackInfo arg0) {
      if (RealisticWater.wAsBoolean()) {
         arg0.cancel();
      }
   }
}

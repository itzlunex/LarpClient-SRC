package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.p5;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_744.class})
public class InputMixin {
   @Inject(
      method = {"method_64054()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void t(CallbackInfo arg1) {
      if (p5.oAsBoolean()) {
         arg1.cancel();
      }
   }
}

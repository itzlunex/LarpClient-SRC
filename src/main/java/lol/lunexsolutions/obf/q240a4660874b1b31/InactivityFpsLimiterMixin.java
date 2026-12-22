package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Performance;
import net.minecraft.class_9919;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_9919.class})
public abstract class InactivityFpsLimiterMixin {
   @Inject(
      method = {"method_61937()I"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void K(CallbackInfoReturnable<Integer> arg1) {
      arg1.setReturnValue(Performance.QAsInt(arg1.getReturnValueI()));
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Removals;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_702.class})
public class ParticleManagerAddParticleMixin {
   @Inject(
      method = {"method_3056(Lnet/minecraft/class_2394;DDDDDD)Lnet/minecraft/class_703;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void P(class_2394 arg1, double arg2, double arg4, double arg6, double arg8, double arg10, double arg12, CallbackInfoReturnable<class_703> arg14) {
      if (arg1.method_10295() == class_2398.field_11242 && Removals.xAsBoolean("weather")) {
         arg14.setReturnValue(null);
      }
   }
}

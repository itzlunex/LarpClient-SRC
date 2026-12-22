package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Removals;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public class ClientWorldAddBlockBreakParticlesMixin {
   @Inject(
      method = {"method_31595(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void G(class_2338 arg1, class_2680 arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("breakParticles")) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_74254(Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void K(class_2338 arg1, class_2350 arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("breakParticles")) {
         arg3.cancel();
      }
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.XRay;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_2248.class})
public class BlockMixin {
   @Inject(
      method = {"method_9607(Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;Lnet/minecraft/class_2350;)Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private static void S(class_2680 arg0, class_2680 arg1, class_2350 arg2, CallbackInfoReturnable<Boolean> arg3) {
      if (XRay.aAsBoolean() && XRay.ZAsBoolean(arg0.method_26204()) && !XRay.ZAsBoolean(arg1.method_26204())) {
         arg3.setReturnValue(true);
      }
   }
}

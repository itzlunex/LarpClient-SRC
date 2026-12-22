package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qc26c7a5698583805;

import lol.lunexsolutions.VolumetricWaterEngine;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class ClientWorldMixin {
   @Inject(
      method = {"method_8413(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_2680;I)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void V(class_2338 arg1, class_2680 arg2, class_2680 arg3, int arg4, CallbackInfo arg5) {
      if (arg2 != arg3) {
         VolumetricWaterEngine.jAsVoid(arg1, arg2, arg3);
      }
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.BaseFinder;
import lol.lunexsolutions.module.HolesESP;
import lol.lunexsolutions.module.PrimeChunkFinder;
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
      method = {"method_41928(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void x(class_2338 arg1, class_2680 arg2, int arg3, CallbackInfo arg4) {
      BaseFinder.AAsVoid((class_638)(Object)this, arg1, arg2);
   }

   @Inject(
      method = {"method_41928(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void p(class_2338 arg1, class_2680 arg2, int arg3, CallbackInfo arg4) {
      PrimeChunkFinder.eAsVoid((class_638)(Object)this, arg1, arg2);
   }

   @Inject(
      method = {"method_41928(Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;I)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void Y(class_2338 arg1, class_2680 arg2, int arg3, CallbackInfo arg4) {
      HolesESP.NAsVoid((class_638)(Object)this, arg1);
   }
}

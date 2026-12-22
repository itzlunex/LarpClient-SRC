package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.CustomSky;
import net.minecraft.class_243;
import net.minecraft.class_4063;
import net.minecraft.class_761;
import net.minecraft.class_9909;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public class WorldRendererMixin {
   @Inject(
      method = {"method_62204(Lnet/minecraft/class_9909;Lnet/minecraft/class_4063;Lnet/minecraft/class_243;JFIF)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void n(class_9909 arg1, class_4063 arg2, class_243 arg3, long arg4, float arg6, int arg7, float arg8, CallbackInfo arg9) {
      if (CustomSky.yAsBoolean() && !CustomSky.NAsCustomSky().wAsBoolean()) {
         arg9.cancel();
      }
   }
}

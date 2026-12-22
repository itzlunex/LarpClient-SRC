package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.NoWeather;
import net.minecraft.class_1937;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public class WorldGetRainGradientMixin {
   @Inject(
      method = {"method_8430(F)F", "method_8478(F)F"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void N(float arg1, CallbackInfoReturnable<Float> arg2) {
      if (((Object)this) instanceof class_638 && NoWeather.iAsBoolean()) {
         arg2.setReturnValue(0.0F);
      }
   }
}

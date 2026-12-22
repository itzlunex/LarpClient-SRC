package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.SnowGround;
import lol.lunexsolutions.module.NoWeather;
import lol.lunexsolutions.module.Removals;
import net.minecraft.class_12077;
import net.minecraft.class_243;
import net.minecraft.class_4597;
import net.minecraft.class_9976;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9976.class})
public class WeatherRenderingMixin {
   @Inject(
      method = {"method_62320(Lnet/minecraft/class_4597;Lnet/minecraft/class_243;Lnet/minecraft/class_12077;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void p(class_4597 arg1, class_243 arg2, class_12077 arg3, CallbackInfo arg4) {
      if (SnowGround.FAsBoolean() || NoWeather.iAsBoolean() || Removals.xAsBoolean("weather")) {
         arg4.cancel();
      }
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Removals;
import net.minecraft.class_332;
import net.minecraft.class_337;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_337.class})
public class BossBarHudMixin {
   @Inject(
      method = {"method_1796(Lnet/minecraft/class_332;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void m(class_332 arg1, CallbackInfo arg2) {
      if (Removals.xAsBoolean("bossBar")) {
         arg2.cancel();
      }
   }
}

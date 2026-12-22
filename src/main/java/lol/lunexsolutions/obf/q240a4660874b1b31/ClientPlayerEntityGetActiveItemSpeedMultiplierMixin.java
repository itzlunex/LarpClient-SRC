package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.NoSlowdown;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_746.class})
public class ClientPlayerEntityGetActiveItemSpeedMultiplierMixin {
   @Inject(
      method = {"method_75410()F"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void C(CallbackInfoReturnable<Float> arg1) {
      NoSlowdown noslowdown = NoSlowdown.yAsNoSlowdown();
      if (noslowdown != null && noslowdown.MAsBoolean()) {
         arg1.setReturnValue(1.0F);
      }
   }
}

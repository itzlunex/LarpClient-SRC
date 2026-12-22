package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Removals;
import net.minecraft.class_1297;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1297.class})
public class EntityIsGlowingMixin {
   @Inject(
      method = {"method_5851()Z"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void S(CallbackInfoReturnable<Boolean> arg1) {
      if (((class_1297)(Object)this).method_73183().method_8608() && Removals.xAsBoolean("glowing")) {
         arg1.setReturnValue(false);
      }
   }
}

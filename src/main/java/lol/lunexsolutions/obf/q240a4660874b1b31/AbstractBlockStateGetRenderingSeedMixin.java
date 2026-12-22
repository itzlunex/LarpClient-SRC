package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.NoBlockRotation;
import net.minecraft.class_2338;
import net.minecraft.class_4970.class_4971;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4971.class})
public abstract class AbstractBlockStateGetRenderingSeedMixin {
   @Inject(
      method = {"method_26190(Lnet/minecraft/class_2338;)J"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void c(class_2338 arg1, CallbackInfoReturnable<Long> arg2) {
      if (NoBlockRotation.EAsBoolean()) {
         arg2.setReturnValue(42L);
      }
   }
}

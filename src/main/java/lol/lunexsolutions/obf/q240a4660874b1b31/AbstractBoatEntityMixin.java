package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.BoatFly;
import net.minecraft.class_10255;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_10255.class})
public abstract class AbstractBoatEntityMixin {
   @Shadow
   private float field_54456;

   @Inject(
      method = {"method_64482()V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void y(CallbackInfo arg1) {
      if (BoatFly.SAsBoolean((class_10255)(Object)this)) {
         this.field_54456 = 0.0F;
         arg1.cancel();
      }
   }
}

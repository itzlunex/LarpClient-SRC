package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.RodSwap;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class MouseOnMouseScrollMixin {
   @Inject(
      method = {"method_1598(JDD)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1661;method_61496(I)V"
      )}
   )
   private void W(long arg1, double arg3, double arg5, CallbackInfo arg7) {
      RodSwap.bAsVoid();
   }
}

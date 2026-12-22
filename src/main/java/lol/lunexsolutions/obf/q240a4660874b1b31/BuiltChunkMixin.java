package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.GUIAnimation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   targets = {"net/minecraft/class_846$class_851"}
)
public class BuiltChunkMixin {
   @Shadow
   private long field_64231;

   @Inject(
      method = {"method_76298"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void l(long arg1, CallbackInfoReturnable<Float> arg3) {
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      if (guianimation != null && guianimation.ZAsBoolean()) {
         arg3.setReturnValue((float)guianimation.yAsDouble((double)(arg1 - this.field_64231) / guianimation.LAsLong()));
      }
   }
}

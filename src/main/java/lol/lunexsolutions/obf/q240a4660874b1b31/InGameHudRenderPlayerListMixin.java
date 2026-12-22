package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.GUIAnimation;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_329.class})
public class InGameHudRenderPlayerListMixin {
   @ModifyExpressionValue(
      method = {"method_55804(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_304;method_1434()Z"
      )}
   )
   private boolean C(boolean arg1) {
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      return guianimation != null && guianimation.pAsBoolean() ? arg1 || guianimation.aAsFloat() > 0.001 : arg1;
   }
}

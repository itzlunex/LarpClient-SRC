package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.module.SelfVisuals;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_4587;
import net.minecraft.class_972;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_972.class})
public class CapeFeatureRendererMixin {
   @Inject(
      method = {"method_4177(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10055;FF)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void T(class_4587 arg1, class_11659 arg2, int arg3, class_10055 arg4, float arg5, float arg6, CallbackInfo arg7) {
      if (!CosmeticSubmissionHandler.bAsBoolean() && SelfVisuals.HAsBoolean(arg4) && SelfVisuals.zAsSelfVisuals().KAsBoolean()) {
         arg7.cancel();
      }
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.module.SelfVisuals;
import net.minecraft.class_1007;
import net.minecraft.class_1058;
import net.minecraft.class_11659;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_1007.class})
public class PlayerEntityRendererRenderArmMixin {
   @Redirect(
      method = {"method_23205(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_2960;Lnet/minecraft/class_630;Z)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11659;method_73491(Lnet/minecraft/class_630;Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;IILnet/minecraft/class_1058;)V"
      )}
   )
   private void h(class_11659 arg1, class_630 arg2, class_4587 arg3, class_1921 arg4, int arg5, int arg6, class_1058 arg7) {
      try {
         if (CosmeticSubmissionHandler.TAsBoolean(arg2, arg3, arg1, arg4, arg5, arg6, arg7)) {
            return;
         }
      } catch (RuntimeException runtimeexception) {
         ClientLog.hAsVoid("SelfVisuals", "First-person arm stage=material shader=model/material failed; restoring vanilla arms", runtimeexception);
         SelfVisuals selfvisuals = SelfVisuals.zAsSelfVisuals();
         if (selfvisuals != null) {
            selfvisuals.disable();
         }
      }

      arg1.method_73491(arg2, arg3, arg4, arg5, arg6, arg7);
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.GUIAnimation;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_332;
import net.minecraft.class_355;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_355.class})
public class PlayerListHudRenderMixin {
   @Unique
   private boolean w;

   @Inject(
      method = {"method_1919(Lnet/minecraft/class_332;ILnet/minecraft/class_269;Lnet/minecraft/class_266;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void k(class_332 arg1, int arg2, class_269 arg3, class_266 arg4, CallbackInfo arg5) {
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      this.w = guianimation != null && guianimation.pAsBoolean();
      if (this.w) {
         arg1.method_51448().pushMatrix();
         arg1.method_51448().translate(0.0F, -arg1.method_51443() * (1.0F - guianimation.aAsFloat()));
      }
   }

   @Inject(
      method = {"method_1919(Lnet/minecraft/class_332;ILnet/minecraft/class_269;Lnet/minecraft/class_266;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void n(class_332 arg1, int arg2, class_269 arg3, class_266 arg4, CallbackInfo arg5) {
      if (this.w) {
         arg1.method_51448().popMatrix();
         this.w = false;
      }
   }
}

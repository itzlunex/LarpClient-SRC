package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Module3DUI;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public abstract class GameRendererUpdateCameraMixin {
   @Inject(
      method = {"method_76295(Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void F(CallbackInfo arg1) {
      Module3DUI.xAsVoid();
   }
}

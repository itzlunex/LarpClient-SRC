package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.TextDrawing;
import net.minecraft.class_378;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_378.class})
public class FontManagerMixin {
   @Inject(
      method = {"method_51614(Lnet/minecraft/class_378$class_8536;Lnet/minecraft/class_3695;)V", "method_57024(Lnet/minecraft/class_315;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void s(CallbackInfo arg1) {
      TextDrawing.XVoidOps();
   }
}

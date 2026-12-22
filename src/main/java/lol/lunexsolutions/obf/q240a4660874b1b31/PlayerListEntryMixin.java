package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.SkinNameChanger;
import net.minecraft.class_640;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_640.class})
public class PlayerListEntryMixin {
   @Inject(
      method = {"method_52810()Lnet/minecraft/class_8685;"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void a(CallbackInfoReturnable<class_8685> arg1) {
      arg1.setReturnValue(SkinNameChanger.HAsSkinTextures(((class_640)(Object)this).method_2966().id(), (class_8685)arg1.getReturnValue()));
   }
}

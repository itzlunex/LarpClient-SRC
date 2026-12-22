package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.AimAssist;
import lol.lunexsolutions.module.WTap;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1657.class})
public class PlayerEntityAttackMixin {
   @Inject(
      method = {"method_7324(Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void q(class_1297 arg1, CallbackInfo arg2) {
      WTap.jAsVoid((class_1657)(Object)this, arg1);
   }

   @Inject(
      method = {"method_7324(Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1657;method_75124()V"
      )},
      require = 1,
      allow = 1
   )
   private void k(class_1297 arg1, CallbackInfo arg2) {
      WTap.cAsVoid((class_1657)(Object)this, arg1);
      AimAssist.dAsVoid((class_1657)(Object)this, arg1);
   }

   @Inject(
      method = {"method_7324(Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void X(class_1297 arg1, CallbackInfo arg2) {
      WTap.EAsVoid((class_1657)(Object)this, arg1);
   }
}

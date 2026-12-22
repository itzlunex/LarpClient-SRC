package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qf250714c26c9596d;

import lol.lunexsolutions.RestoreWalkRig;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public class PlayerEntityRendererMixin {
   @Inject(
      method = {"method_23205(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_2960;Lnet/minecraft/class_630;Z)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void G(class_4587 arg1, class_11659 arg2, int arg3, class_2960 arg4, class_630 arg5, boolean arg6, CallbackInfo arg7) {
      ((RestoreWalkRig)((class_1007)(Object)this).method_4038()).restoreWalkRig();
   }
}

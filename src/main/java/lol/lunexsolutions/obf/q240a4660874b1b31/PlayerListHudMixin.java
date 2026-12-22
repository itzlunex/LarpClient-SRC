package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.DisplayAliasManager;
import lol.lunexsolutions.module.FakePay;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_2561;
import net.minecraft.class_355;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_355.class})
public class PlayerListHudMixin {
   @ModifyExpressionValue(
      method = {"method_1919(Lnet/minecraft/class_332;ILnet/minecraft/class_269;Lnet/minecraft/class_266;)V"},
      AtEStateHelper = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_355;field_2154:Lnet/minecraft/class_2561;"
      )}
   )
   private class_2561 O(class_2561 arg1) {
      return FakePay.wAsText(arg1);
   }

   @Inject(
      method = {"method_1918(Lnet/minecraft/class_640;)Lnet/minecraft/class_2561;"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void I(class_640 arg1, CallbackInfoReturnable<class_2561> arg2) {
      arg2.setReturnValue(DisplayAliasManager.pAsText(arg1.method_2966().id(), arg1.method_2966().name(), (class_2561)arg2.getReturnValue()));
   }
}

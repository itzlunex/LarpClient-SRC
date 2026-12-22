package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Scaffold;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_1657.class})
public abstract class PlayerEntityAdjustMovementForSneakingMixin {
   @Shadow
   protected abstract boolean method_21825();

   @Redirect(
      method = {"method_18796(Lnet/minecraft/class_243;Lnet/minecraft/class_1313;)Lnet/minecraft/class_243;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1657;method_21825()Z"
      )}
   )
   private boolean a(class_1657 arg1) {
      return this.method_21825() || Scaffold.yAsBoolean(arg1);
   }
}

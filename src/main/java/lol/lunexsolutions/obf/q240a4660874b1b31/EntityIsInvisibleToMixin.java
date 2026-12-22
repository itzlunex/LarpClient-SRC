package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.module.Freecam;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1297.class})
public abstract class EntityIsInvisibleToMixin {
   @Inject(
      method = {"method_5756(Lnet/minecraft/class_1657;)Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void r(class_1657 arg1, CallbackInfoReturnable<Boolean> arg2) {
      if (AuraCombatState.oAsBoolean() && Freecam.bAsBoolean() && ((Object)this) == class_310.method_1551().field_1724 && arg1 == ((Object)this)) {
         arg2.setReturnValue(false);
      }
   }
}

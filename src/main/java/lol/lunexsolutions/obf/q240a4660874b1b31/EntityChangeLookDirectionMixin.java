package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.AuraCombatState;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1297.class})
public class EntityChangeLookDirectionMixin {
   @Inject(
      method = {"method_5872(DD)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void N(double arg1, double arg3, CallbackInfo arg5) {
      class_1297 class_1297 = (class_1297)(Object)this;
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.NONE && class_1297 == class_310.field_1724) {
         AuraCombatState.kAsVoid(arg1, arg3);
         arg5.cancel();
      }
   }
}

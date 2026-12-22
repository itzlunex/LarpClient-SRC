package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.ShieldBreaker;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {class_636.class},
   priority = 900
)
public abstract class ClientPlayerInteractionManagerAttackEntityMixin6 {
   @Inject(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_636;method_2911()V"
      )},
      require = 1,
      allow = 1
   )
   private void Y(class_1657 arg1, class_1297 arg2, CallbackInfo arg3) {
      if (arg1 == class_310.method_1551().field_1724 && arg1 instanceof class_746 class_746) {
         ShieldBreaker.uAsVoid(class_746, arg2);
      }
   }
}

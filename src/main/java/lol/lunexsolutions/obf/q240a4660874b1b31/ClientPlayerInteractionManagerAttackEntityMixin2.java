package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.PlayerActionHandler;
import lol.lunexsolutions.module.Mace;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_636.class})
public abstract class ClientPlayerInteractionManagerAttackEntityMixin2 {
   @Inject(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_636;method_2911()V"
      )},
      require = 1,
      allow = 1
   )
   private void R(class_1657 arg1, class_1297 arg2, CallbackInfo arg3) {
      Mace mace = Mace.yAsMace();
      if (arg1 == class_310.method_1551().field_1724
         && arg1 instanceof class_746 class_746
         && mace != null
         && mace.isRuntimeActive()
         && !PlayerActionHandler.BAsBoolean(class_746)) {
         mace.LAsVoid(class_746, arg2);
      }
   }

   @Inject(
      method = {"method_2918(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V"},
      AtEStateHelper = {@At("TAIL")},
      require = 1,
      allow = 1
   )
   private void z(class_1657 arg1, class_1297 arg2, CallbackInfo arg3) {
      Mace mace = Mace.yAsMace();
      if (arg1 == class_310.method_1551().field_1724 && arg1 instanceof class_746 class_746 && mace != null && mace.isRuntimeActive()) {
         mace.wAsVoid(class_746, arg2);
      }
   }
}

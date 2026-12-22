package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Jesus;
import net.minecraft.class_1941;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3727;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_3727.class})
public class EntityShapeContextMixin {
   @Inject(
      method = {"method_62878(Lnet/minecraft/class_2680;Lnet/minecraft/class_1941;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void W(class_2680 arg1, class_1941 arg2, class_2338 arg3, CallbackInfoReturnable<class_265> arg4) {
      arg4.setReturnValue(Jesus.hAsVoxelShape(arg1, arg2, arg3, (class_3727)(Object)this, (class_265)arg4.getReturnValue()));
   }
}

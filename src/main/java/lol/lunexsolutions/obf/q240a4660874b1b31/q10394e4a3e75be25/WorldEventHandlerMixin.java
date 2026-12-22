package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_9959;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_9959.class})
public abstract class WorldEventHandlerMixin {
   @WrapOperation(
      method = {"method_62194(ILnet/minecraft/class_2338;I)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2248;method_9531(I)Lnet/minecraft/class_2680;",
         ordinal = 0
      )}
   )
   private class_2680 o(int arg1, Operation<class_2680> arg2, int arg3, class_2338 arg4, int arg5) {
      return FakeSpawnerController.ZAsMa().AAsBlockState(arg4, (class_2680)arg2.call(new Object[]{arg1}));
   }
}

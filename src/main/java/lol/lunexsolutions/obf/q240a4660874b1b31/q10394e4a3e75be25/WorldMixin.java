package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public abstract class WorldMixin {
   @Inject(
      method = {"method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void q(class_2338 arg1, CallbackInfoReturnable<class_2586> arg2) {
      if (((Object)this) instanceof class_638 class_638) {
         class_2636 class_2636 = FakeSpawnerController.ZAsMa().KAsMobSpawnerBlockEntity(class_638, arg1);
         if (class_2636 != null) {
            arg2.setReturnValue(class_2636);
         }
      }
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25.q72c797094c618004.q60fa02d054d41a68;

import lol.lunexsolutions.FakeSpawnerController;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/world/LevelSlice"},
   remap = false
)
public abstract class LevelSliceMixin {
   @Inject(
      target = {@Desc(
         args = {int.class, int.class, int.class},
         ret = class_2680.class,
         value = "getBlockState"
      )},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true,
      remap = false
   )
   private void Q(int arg1, int arg2, int arg3, CallbackInfoReturnable<class_2680> arg4) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      long i = class_2338.method_10064(arg1, arg2, arg3);
      arg4.setReturnValue(fakespawnercontroller.YAsBlockState(i, fakespawnercontroller.cAsBlockState(i, (class_2680)arg4.getReturnValue())));
   }
}

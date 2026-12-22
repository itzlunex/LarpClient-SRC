package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_2680;
import net.minecraft.class_853;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_853.class})
public abstract class ChunkRendererRegionMixin {
   @Shadow
   @Final
   private class_1937 field_4490;

   @Inject(
      method = {"method_8320(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void y(class_2338 arg1, CallbackInfoReturnable<class_2680> arg2) {
      arg2.setReturnValue(
         FakeSpawnerController.ZAsMa().mAsBlockState(arg1, FakeSpawnerController.ZAsMa().AAsBlockState(arg1, (class_2680)arg2.getReturnValue()))
      );
   }

   @Inject(
      method = {"method_8321(Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void K(class_2338 arg1, CallbackInfoReturnable<class_2586> arg2) {
      class_2636 class_2636 = FakeSpawnerController.ZAsMa().KAsMobSpawnerBlockEntity(this.field_4490, arg1);
      if (class_2636 != null) {
         arg2.setReturnValue(class_2636);
      }
   }
}

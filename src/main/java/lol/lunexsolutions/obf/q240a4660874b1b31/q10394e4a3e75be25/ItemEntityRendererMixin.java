package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import lol.lunexsolutions.ItemEntityPickup;
import net.minecraft.class_10039;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_916;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_916.class})
public abstract class ItemEntityRendererMixin {
   @Redirect(
      method = {"method_62470(Lnet/minecraft/class_1542;Lnet/minecraft/class_10039;F)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1542;method_6983()Lnet/minecraft/class_1799;"
      )}
   )
   private class_1799 L(class_1542 arg1) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      ItemEntityPickup.tAsVoid(arg1);
      if (!fakespawnercontroller.XAsBoolean()) {
         return arg1.method_6983();
      } else {
         return fakespawnercontroller.FAsBoolean(arg1) ? class_1799.field_8037 : fakespawnercontroller.XAsItemStack(arg1.method_6983());
      }
   }

   @Inject(
      method = {"method_62470(Lnet/minecraft/class_1542;Lnet/minecraft/class_10039;F)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void c(class_1542 arg1, class_10039 arg2, float arg3, CallbackInfo arg4) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (fakespawnercontroller.XAsBoolean() && fakespawnercontroller.hAsBoolean(arg1)) {
         arg2.field_53333 = true;
         arg2.field_55310.method_65605();
         arg2.field_55311 = 0;
      }
   }
}

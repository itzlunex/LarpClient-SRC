package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_759.class})
public abstract class HeldItemRendererMixin {
   @Shadow
   private class_1799 field_4047;
   @Shadow
   private class_1799 field_4048;

   @Inject(
      method = {"method_3215(Lnet/minecraft/class_1268;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void J(class_1268 arg1, CallbackInfo arg2) {
      if (FakeSpawnerController.ZAsMa().GAsBoolean(arg1)) {
         class_746 class_746 = class_310.method_1551().field_1724;
         if (arg1 == class_1268.field_5808) {
            this.field_4047 = class_746.method_6047();
         } else {
            this.field_4048 = class_746.method_6079();
         }

         arg2.cancel();
      }
   }

   @Inject(
      method = {"method_3220()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void w(CallbackInfo arg1) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      class_746 class_746 = class_310.method_1551().field_1724;
      if (fakespawnercontroller.GAsBoolean(class_1268.field_5808)) {
         this.field_4047 = class_746.method_6047();
      }

      if (fakespawnercontroller.GAsBoolean(class_1268.field_5810)) {
         this.field_4048 = class_746.method_6079();
      }
   }
}

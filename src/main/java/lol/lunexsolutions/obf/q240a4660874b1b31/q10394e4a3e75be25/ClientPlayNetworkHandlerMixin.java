package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import net.minecraft.class_2818;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_6603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public abstract class ClientPlayNetworkHandlerMixin {
   @Shadow
   private class_638 field_3699;

   @Inject(
      method = {"method_38539(IILnet/minecraft/class_6603;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void k(int arg1, int arg2, class_6603 arg3, CallbackInfo arg4) {
      FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
      if (this.field_3699 != null && fakespawnercontroller.XAsBoolean()) {
         class_2818 class_2818 = this.field_3699.method_8497(arg1, arg2);
         fakespawnercontroller.DAsVoid(class_2818, class_2818.method_12214().keySet());
      }
   }
}

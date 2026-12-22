package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.AutoTotem;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public class ClientPlayerEntityMixin {
   @Inject(
      method = {"method_6007()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_1577()Lnet/minecraft/class_1156;"
      )}
   )
   private void F(CallbackInfo arg1) {
      class_746 class_746 = (class_746)(Object)this;
      if (AutoTotem.TAsBoolean(class_746)) {
         class_746.field_3913.field_54155 = class_10185.field_54098;
         class_746.field_3913.field_55868 = class_241.field_1340;
      }
   }
}

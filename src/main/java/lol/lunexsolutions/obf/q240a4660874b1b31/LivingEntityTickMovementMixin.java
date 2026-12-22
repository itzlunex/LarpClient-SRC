package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.NoJumpDelay;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1309.class})
public class LivingEntityTickMovementMixin {
   @Shadow
   private int field_6228;

   @Inject(
      method = {"method_6007()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void F(CallbackInfo arg1) {
      this.field_6228 = Math.min(this.field_6228, NoJumpDelay.vAsInt((class_1309)(Object)this, this.field_6228));
   }

   @ModifyConstant(
      method = {"method_6007()V"},
      constant = {@Constant(
         intValue = 10
      )},
      require = 1,
      allow = 1
   )
   private int C(int arg1) {
      return NoJumpDelay.vAsInt((class_1309)(Object)this, arg1);
   }
}

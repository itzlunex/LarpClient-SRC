package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.NoSlowdown;
import net.minecraft.class_1297;
import net.minecraft.class_2246;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1297.class})
public abstract class EntitySlowMovementMixin {
   @Inject(
      method = {"method_5844(Lnet/minecraft/class_2680;Lnet/minecraft/class_243;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void y(class_2680 arg1, class_243 arg2, CallbackInfo arg3) {
      NoSlowdown noslowdown = NoSlowdown.yAsNoSlowdown();
      if (((Object)this) == class_310.method_1551().field_1724 && noslowdown != null && noslowdown.YAsBoolean() && arg1.method_27852(class_2246.field_10343)) {
         ((class_1297)(Object)this).method_38785();
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_23326()F"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void p(CallbackInfoReturnable<Float> arg1) {
      NoSlowdown noslowdown = NoSlowdown.yAsNoSlowdown();
      class_1297 class_1297 = (class_1297)(Object)this;
      if (class_1297 == class_310.method_1551().field_1724 && noslowdown != null && noslowdown.OAsBoolean()) {
         class_2680 class_2680 = class_1297.method_73183().method_8320(class_1297.method_24515());
         class_2680 class_2680x = class_1297.method_73183().method_8320(class_1297.method_23314());
         if (class_2680.method_27852(class_2246.field_10114)
            || class_2680.method_26204().method_23349() == 1.0F && class_2680x.method_27852(class_2246.field_10114)) {
            arg1.setReturnValue(1.0F);
         }
      }
   }
}

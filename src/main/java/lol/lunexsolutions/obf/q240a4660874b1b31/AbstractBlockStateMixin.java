package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.XRay;
import net.minecraft.class_2464;
import net.minecraft.class_4970.class_4971;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_4971.class})
public class AbstractBlockStateMixin {
   @Inject(
      method = {"method_26216()Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void I(CallbackInfoReturnable<Boolean> arg1) {
      if (XRay.aAsBoolean()) {
         class_4971 class_4971 = (class_4971)(Object)this;
         if (!XRay.ZAsBoolean(class_4971.method_26204())) {
            arg1.setReturnValue(false);
         }
      }
   }

   @Inject(
      method = {"method_26225()Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void d(CallbackInfoReturnable<Boolean> arg1) {
      if (XRay.aAsBoolean()) {
         class_4971 class_4971 = (class_4971)(Object)this;
         if (!XRay.ZAsBoolean(class_4971.method_26204())) {
            arg1.setReturnValue(false);
         }
      }
   }

   @Inject(
      method = {"method_26217()Lnet/minecraft/class_2464;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void f(CallbackInfoReturnable<class_2464> arg1) {
      if (XRay.aAsBoolean()) {
         class_4971 class_4971 = (class_4971)(Object)this;
         if (!XRay.ZAsBoolean(class_4971.method_26204())) {
            arg1.setReturnValue(class_2464.field_11455);
         }
      }
   }
}

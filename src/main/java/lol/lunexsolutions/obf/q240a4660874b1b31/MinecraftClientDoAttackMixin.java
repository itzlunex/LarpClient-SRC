package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.b_;
import lol.lunexsolutions.module.AutoClicker;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_304;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public abstract class MinecraftClientDoAttackMixin {
   @Inject(
      method = {"method_1536()Z"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void N(CallbackInfoReturnable<Boolean> arg1) {
      AutoClicker autoclicker = AutoClicker.GAsAutoClicker();
      if (autoclicker != null && autoclicker.NAsBoolean() && !autoclicker.gAsBoolean() && !b_.EAsBoolean()) {
         arg1.setReturnValue(false);
      }
   }

   @Inject(
      method = {"method_1583()V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void t(CallbackInfo arg1) {
      AutoClicker autoclicker = AutoClicker.GAsAutoClicker();
      if (autoclicker != null && autoclicker.jAsBoolean() && !autoclicker.gAsBoolean() && !b_.EAsBoolean()) {
         arg1.cancel();
      }
   }

   @WrapMethod(
      method = {"method_1590(Z)V"}
   )
   private void W(boolean arg1, Operation<Void> arg2) {
      AutoClicker autoclicker = AutoClicker.GAsAutoClicker();
      if (autoclicker == null) {
         arg2.call(new Object[]{arg1});
      } else {
         autoclicker.IAsVoid(var1x -> arg2.call(new Object[]{var1x}), arg1);
      }
   }

   @WrapOperation(
      method = {"method_1508()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_304;method_1434()Z"
      )}
   )
   private boolean M(class_304 arg1, Operation<Boolean> arg2) {
      AutoClicker autoclicker = AutoClicker.GAsAutoClicker();
      return (Boolean)arg2.call(new Object[]{arg1}) || arg1 == class_310.method_1551().field_1690.field_1904 && autoclicker != null && autoclicker.RAsBoolean();
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qaababca405fa7e9a;

import lol.lunexsolutions.AutoTunnel;
import lol.lunexsolutions.MiningProgress;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_310;
import net.minecraft.class_4071;
import net.minecraft.class_437;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_310.class})
public abstract class MinecraftClientMixin {
   @WrapOperation(
      method = {"method_1523(Z)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_437;method_25421()Z"
      )}
   )
   private boolean s(class_437 arg1, Operation<Boolean> arg2) {
      return (Boolean)arg2.call(new Object[]{arg1}) && !AutoTunnel.IAsBoolean();
   }

   @WrapOperation(
      method = {"method_1523(Z)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4071;method_18640()Z"
      )}
   )
   private boolean p(class_4071 arg1, Operation<Boolean> arg2) {
      return (Boolean)arg2.call(new Object[]{arg1}) && !AutoTunnel.IAsBoolean();
   }

   @WrapOperation(
      method = {"method_1590(Z)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_636;method_2925()V"
      )}
   )
   private void S(class_636 arg1, Operation<Void> arg2) {
      if (!MiningProgress.ZAsBoolean()) {
         arg2.call(new Object[]{arg1});
      }
   }
}

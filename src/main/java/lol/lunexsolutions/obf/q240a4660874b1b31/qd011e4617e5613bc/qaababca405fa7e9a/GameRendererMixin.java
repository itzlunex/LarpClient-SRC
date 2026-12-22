package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qaababca405fa7e9a;

import lol.lunexsolutions.AutoTunnel;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_310;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_757.class})
public abstract class GameRendererMixin {
   @WrapOperation(
      method = {"method_3192(Lnet/minecraft/class_9779;Z)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_310;method_20539(Z)V"
      )}
   )
   private void m(class_310 arg1, boolean arg2, Operation<Void> arg3) {
      if (!AutoTunnel.IAsBoolean()) {
         arg3.call(new Object[]{arg1, arg2});
      }
   }
}

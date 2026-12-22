package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.FakePay;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_2561;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_329.class})
public class InGameHudRenderOverlayMessageMixin {
   @ModifyExpressionValue(
      method = {"method_55800(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/class_329;field_2018:Lnet/minecraft/class_2561;"
      )}
   )
   private class_2561 w(class_2561 arg1) {
      return FakePay.hAsText(arg1, true);
   }
}

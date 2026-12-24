package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ot;
import lol.lunexsolutions.p5;
import lol.lunexsolutions.module.Freecam;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_743.class})
public abstract class KeyboardInputMixin extends class_744 {
   @Inject(
      method = {"method_3129()V"},
      at = {@At("TAIL")}
   )
   private void m(CallbackInfo arg1) {
      if (p5.oAsBoolean()) {
         this.field_54155 = Freecam.yAsPlayerInput(this.field_54155);
         this.field_55868 = ot.UAsVec2f(this.field_54155);
      }
   }
}

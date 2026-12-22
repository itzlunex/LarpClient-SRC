package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.MovementInputVec;
import lol.lunexsolutions.AuraCombatState;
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
      AtEStateHelper = {@At("TAIL")}
   )
   private void m(CallbackInfo arg1) {
      if (AuraCombatState.oAsBoolean()) {
         this.field_54155 = Freecam.yAsPlayerInput(this.field_54155);
         this.field_55868 = MovementInputVec.UAsVec2f(this.field_54155);
      }
   }
}

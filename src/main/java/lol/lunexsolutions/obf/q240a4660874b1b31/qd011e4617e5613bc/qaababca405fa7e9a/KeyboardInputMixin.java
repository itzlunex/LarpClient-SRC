package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qaababca405fa7e9a;

import lol.lunexsolutions.AutoTunnel;
import lol.lunexsolutions.PetMatrixStack;
import net.minecraft.class_10185;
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
   private void H(CallbackInfo arg1) {
      class_10185 class_10185 = AutoTunnel.LAsPlayerInput();
      if (class_10185 != null) {
         this.field_54155 = class_10185;
         this.field_55868 = x.sAsVec2f(class_10185);
      }
   }
}

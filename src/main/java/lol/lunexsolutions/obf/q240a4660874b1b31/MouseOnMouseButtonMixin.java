package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.module.WorldMenu;
import net.minecraft.class_11910;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_312.class})
public abstract class MouseOnMouseButtonMixin {
   @Inject(
      method = {"method_1601(JLnet/minecraft/class_11910;I)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void l(long arg1, class_11910 arg3, int arg4, CallbackInfo arg5) {
      if (arg1 == class_310.method_1551().method_22683().method_4490()) {
         LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
         if (lunexsolutions != null && arg4 == 1) {
            lunexsolutions.vAsVoid(arg3.comp_4801());
         }

         if (WorldMenu.zAsBoolean(arg3, arg4)) {
            arg5.cancel();
         }
      }
   }
}

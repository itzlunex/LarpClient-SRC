package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.module.WorldMenu;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public abstract class KeyboardMixin {
   @Inject(
      method = {"method_1466(JILnet/minecraft/class_11908;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void O(long arg1, int arg3, class_11908 arg4, CallbackInfo arg5) {
      if (arg1 == class_310.method_1551().method_22683().method_4490()) {
         LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
         if (lunexsolutions != null && arg3 == 1) {
            lunexsolutions.PlayerActionHandler(arg4.comp_4795());
         }

         if (WorldMenu.JAsBoolean(arg3, arg4)) {
            arg5.cancel();
         }
      }
   }

   @Inject(
      method = {"method_1457(JLnet/minecraft/class_11905;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void e(long arg1, class_11905 arg3, CallbackInfo arg4) {
      if (arg1 == class_310.method_1551().method_22683().method_4490() && WorldMenu.AAsBoolean(arg3)) {
         arg4.cancel();
      }
   }
}

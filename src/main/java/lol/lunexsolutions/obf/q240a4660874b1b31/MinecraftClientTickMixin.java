package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.module.Mace;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.RodSwap;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_310.class})
public abstract class MinecraftClientTickMixin {
   @Inject(
      method = {"method_1574()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_329;method_39191(Z)V"
      )}
   )
   private void u(CallbackInfo arg1) {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      if (lunexsolutions != null && lunexsolutions.mAsF() != null) {
         lunexsolutions.mAsF().PlayerActionHandler();
         RodSwap rodswap = lunexsolutions.mAsF().EAsModule(RodSwap.class);
         if (rodswap != null && rodswap.isRuntimeActive()) {
            C(rodswap, rodswap::EmptyActionMarker);
         }

         Mace mace = Mace.yAsMace();
         if (mace != null && mace.isRuntimeActive()) {
            C(mace, Mace::eAsVoid);
         }
      }
   }

   @Unique
   private static void C(Module arg0, Runnable arg1) {
      try {
         arg1.run();
      } catch (RuntimeException runtimeexception) {
         ClientLog.lAsVoid("Combat", "Pre-input tick failed; releasing " + arg0.getName(), runtimeexception);
         arg0.disable();
      }
   }
}

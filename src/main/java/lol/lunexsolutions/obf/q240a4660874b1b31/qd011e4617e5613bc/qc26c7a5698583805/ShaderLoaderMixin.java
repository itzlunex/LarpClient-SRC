package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qc26c7a5698583805;

import lol.lunexsolutions.SodiumTerrainMaterialBridge;
import net.minecraft.class_2960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/gl/shader/ShaderLoader"},
   remap = false
)
public abstract class ShaderLoaderMixin {
   @Inject(
      method = {"getShaderSource"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true,
      require = 0,
      remap = false
   )
   private static void G(class_2960 arg0, CallbackInfoReturnable<String> arg1) {
      String s = (String)arg1.getReturnValue();
      String s1 = SodiumTerrainMaterialBridge.mAsString(arg0, s);
      if (s1 != s) {
         arg1.setReturnValue(s1);
      }
   }
}

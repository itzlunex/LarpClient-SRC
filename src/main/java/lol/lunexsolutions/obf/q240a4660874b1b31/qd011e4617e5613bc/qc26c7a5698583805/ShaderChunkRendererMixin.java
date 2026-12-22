package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qc26c7a5698583805;

import lol.lunexsolutions.SodiumTerrainMaterialBridge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/render/chunk/ShaderChunkRenderer"},
   remap = false
)
public abstract class ShaderChunkRendererMixin {
   @Inject(
      method = {"compileProgram"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true,
      require = 0,
      remap = false
   )
   private void P(@Coerce Object arg1, CallbackInfoReturnable<Object> arg2) {
      Object object = SodiumTerrainMaterialBridge.JAsObject(this, arg1);
      if (object != null) {
         arg2.setReturnValue(object);
      }
   }

   @Inject(
      method = {"delete"},
      AtEStateHelper = {@At("TAIL")},
      require = 0,
      remap = false
   )
   private void d(CallbackInfo arg1) {
      SodiumTerrainMaterialBridge.fAsVoid(this);
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.rj;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"com/misterpemodder/shulkerboxtooltip/impl/renderer/BasePreviewRenderer"}
)
public abstract class BasePreviewRendererMixin {
   @Inject(
      method = {"drawInnerTooltip"},
      at = {@At("HEAD")},
      require = 0
   )
   private void l(CallbackInfo arg1) {
      rj.NAsVoid(true);
   }

   @Inject(
      method = {"drawInnerTooltip"},
      at = {@At("RETURN")},
      require = 0
   )
   private void x(CallbackInfo arg1) {
      rj.NAsVoid(false);
   }
}

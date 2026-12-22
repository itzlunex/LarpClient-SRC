package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.XRay;
import net.minecraft.class_1087;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer"},
   remap = false
)
public abstract class BlockRendererMixin {
   @Unique
   private boolean m;

   @Inject(
      method = {"renderModel"},
      AtEStateHelper = {@At("HEAD")},
      require = 0,
      remap = false
   )
   private void w(class_1087 arg1, class_2680 arg2, class_2338 arg3, class_2338 arg4, CallbackInfo arg5) {
      this.m = XRay.aAsBoolean() && XRay.ZAsBoolean(arg2.method_26204());
   }

   @ModifyArg(
      method = {"renderModel"},
      require = 0,
      remap = false,
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer;prepareAoInfo(Z)V"
      )}
   )
   private boolean L(boolean arg1) {
      return arg1 && !this.m;
   }

   @ModifyArg(
      method = {"processQuad"},
      index = 2,
      require = 0,
      remap = false,
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/compile/pipeline/BlockRenderer;shadeQuad(Lnet/caffeinemc/mods/sodium/client/render/model/MutableQuadViewImpl;Lnet/caffeinemc/mods/sodium/client/model/light/LightMode;ZLnet/caffeinemc/mods/sodium/client/render/model/SodiumShadeMode;)V"
      )}
   )
   private boolean e(boolean arg1) {
      return arg1 || this.m;
   }
}

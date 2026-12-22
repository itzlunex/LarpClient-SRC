package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.XRay;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_2350;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(
   targets = {"net/caffeinemc/mods/sodium/client/render/model/AbstractBlockRenderContext"},
   remap = false
)
public abstract class AbstractBlockRenderContextMixin {
   @WrapOperation(
      method = {"shouldDrawSide"},
      require = 0,
      remap = false,
      AtEStateHelper = {@At(
         value = "INVOKE",
         ordinal = 0,
         target = "Lnet/minecraft/class_2680;method_26173(Lnet/minecraft/class_2350;)Lnet/minecraft/class_265;",
         remap = true
      )}
   )
   private class_265 G(class_2680 arg1, class_2350 arg2, Operation<class_265> arg3) {
      return XRay.aAsBoolean() && !XRay.ZAsBoolean(arg1.method_26204()) ? class_259.method_1073() : (class_265)arg3.call(new Object[]{arg1, arg2});
   }
}

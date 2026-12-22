package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qc26c7a5698583805;

import lol.lunexsolutions.WetReflectionEffect;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import net.minecraft.class_11532;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_11532.class})
public abstract class SectionRenderStateMixin {
   @Redirect(
      method = {"method_72170(Lnet/minecraft/class_11531;Lnet/minecraft/class_12137;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"
      )}
   )
   private void j(RenderPass arg1, RenderPipeline arg2) {
      RenderPipeline renderpipeline = WetReflectionEffect.tAsRenderPipeline(arg2);
      arg1.setPipeline(renderpipeline);
      WetReflectionEffect.EAsVoid(arg1, renderpipeline);
   }
}

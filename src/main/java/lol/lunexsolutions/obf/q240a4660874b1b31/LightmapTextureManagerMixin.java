package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.LightmapTintEffect;
import lol.lunexsolutions.module.WorldColor;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_765.class})
public abstract class LightmapTextureManagerMixin {
   @Shadow
   private boolean field_4135;
   @Unique
   private int m = -1;
   @Unique
   private float Y;
   @Unique
   private Object v;

   @Inject(
      method = {"method_3313(F)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void H(float arg1, CallbackInfo arg2) {
      WorldColor worldcolor = WorldColor.FAsWorldColor();
      boolean flag = worldcolor != null && worldcolor.isRuntimeActive();
      int i = flag ? worldcolor.p.getValue() : -1;
      float f = flag ? worldcolor.R.getValue().floatValue() : 0.0F;
      class_638 class_638 = class_310.method_1551().field_1687;
      if (class_638 != this.v || i != this.m || f != this.Y) {
         this.field_4135 = true;
         this.v = class_638;
         this.m = i;
         this.Y = f;
      }
   }

   @WrapOperation(
      method = {"method_3313(F)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"
      )}
   )
   private void E(RenderPass arg1, RenderPipeline arg2, Operation<Void> arg3) {
      RenderPipeline renderpipeline = LightmapTintEffect.HAsRenderPipeline(arg2, this.m, this.Y);
      arg3.call(new Object[]{arg1, renderpipeline});
      LightmapTintEffect.LAsVoid(arg1, renderpipeline);
   }
}

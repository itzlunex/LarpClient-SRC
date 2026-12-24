package com.larpclient.mixin;

import com.larpclient.RoundedShapePipeline;
import com.larpclient.TextureBindHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_1041;
import net.minecraft.class_11228;
import net.minecraft.class_11244;
import net.minecraft.class_310;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_11228.class})
public abstract class GuiRendererMixin {
   @WrapOperation(
      method = {"method_71287(Lnet/minecraft/class_11244;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11244;comp_4055()Lcom/mojang/blaze3d/pipeline/RenderPipeline;"
      )}
   )
   private RenderPipeline i(class_11244 arg1, Operation<RenderPipeline> arg2) {
      RenderPipeline renderpipeline = (RenderPipeline)arg2.call(new Object[]{arg1});
      if (TextureBindHelper.rAsXt_Type_s() == null) {
         return renderpipeline;
      } else {
         RenderPipeline renderpipeline1 = RoundedShapePipeline.RAsRenderPipeline(renderpipeline);
         return renderpipeline1 != null ? renderpipeline1 : renderpipeline;
      }
   }

   @WrapOperation(
      method = {"method_71287(Lnet/minecraft/class_11244;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11244;method_70917(Lnet/minecraft/class_4588;)V"
      )}
   )
   private void N(class_11244 arg1, class_4588 arg2, Operation<Void> arg3) {
      TextureBindHelper.Type_s xt$type_s = TextureBindHelper.rAsXt_Type_s();
      if (xt$type_s == null) {
         arg3.call(new Object[]{arg1, arg2});
      } else {
         RenderPipeline renderpipeline = arg1.comp_4055();
         TextureBindHelper.Type_d xt$type_d = !RoundedShapePipeline.PAsBoolean(renderpipeline)
            ? TextureBindHelper.Type_d.PLAIN
            : (RoundedShapePipeline.RAsRenderPipeline(renderpipeline) != null ? TextureBindHelper.Type_d.SIZED : TextureBindHelper.Type_d.CORNERS);
         TextureBindHelper.Type_m xt$type_m = TextureBindHelper.IAsXt_Type_m(arg2, xt$type_s, renderpipeline.getVertexFormatMode() == class_5596.field_27382, arg1.comp_4069(), xt$type_d);

         try {
            arg3.call(new Object[]{arg1, xt$type_m});
         } finally {
            xt$type_m.uAsVoid();
         }
      }
   }

   @WrapOperation(
      method = {"method_71287(Lnet/minecraft/class_11244;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11244;comp_4069()Lnet/minecraft/class_8030;"
      )}
   )
   private class_8030 I(class_11244 arg1, Operation<class_8030> arg2) {
      TextureBindHelper.Type_s xt$type_s = TextureBindHelper.rAsXt_Type_s();
      class_8030 class_8030 = (class_8030)arg2.call(new Object[]{arg1});
      if (xt$type_s != null && class_8030 != null) {
         class_1041 class_1041 = class_310.method_1551().method_22683();
         return xt$type_s.mAsScreenRect(class_8030, class_1041.method_4486(), class_1041.method_4502());
      } else {
         return class_8030;
      }
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.RoundedShapePipeline;
import lol.lunexsolutions.TypeSxt;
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
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11244;comp_4055()Lcom/mojang/blaze3d/pipeline/RenderPipeline;"
      )}
   )
   private RenderPipeline i(class_11244 arg1, Operation<RenderPipeline> arg2) {
      RenderPipeline renderpipeline = (RenderPipeline)arg2.call(new Object[]{arg1});
      if (TypeSxt.rAsXt_Type_s() == null) {
         return renderpipeline;
      } else {
         RenderPipeline renderpipeline1 = RoundedShapePipeline.RAsRenderPipeline(renderpipeline);
         return renderpipeline1 != null ? renderpipeline1 : renderpipeline;
      }
   }

   @WrapOperation(
      method = {"method_71287(Lnet/minecraft/class_11244;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11244;method_70917(Lnet/minecraft/class_4588;)V"
      )}
   )
   private void N(class_11244 arg1, class_4588 arg2, Operation<Void> arg3) {
      TypeSxt.Type_s TypeSxt$type_s = TypeSxt.rAsXt_Type_s();
      if (TypeSxt$type_s == null) {
         arg3.call(new Object[]{arg1, arg2});
      } else {
         RenderPipeline renderpipeline = arg1.comp_4055();
         TypeSxt.Type_d TypeSxt$type_d = !RoundedShapePipeline.PAsBoolean(renderpipeline)
            ? TypeSxt.Type_d.PLAIN
            : (RoundedShapePipeline.RAsRenderPipeline(renderpipeline) != null ? TypeSxt.Type_d.SIZED : TypeSxt.Type_d.CORNERS);
         TypeSxt.Type_m TypeSxt$type_m = TypeSxt.IAsXt_Type_m(arg2, TypeSxt$type_s, renderpipeline.getVertexFormatMode() == class_5596.field_27382, arg1.comp_4069(), TypeSxt$type_d);

         try {
            arg3.call(new Object[]{arg1, TypeSxt$type_m});
         } finally {
            TypeSxt$type_m.uAsVoid();
         }
      }
   }

   @WrapOperation(
      method = {"method_71287(Lnet/minecraft/class_11244;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11244;comp_4069()Lnet/minecraft/class_8030;"
      )}
   )
   private class_8030 I(class_11244 arg1, Operation<class_8030> arg2) {
      TypeSxt.Type_s TypeSxt$type_s = TypeSxt.rAsXt_Type_s();
      class_8030 class_8030 = (class_8030)arg2.call(new Object[]{arg1});
      if (TypeSxt$type_s != null && class_8030 != null) {
         class_1041 class_1041 = class_310.method_1551().method_22683();
         return TypeSxt$type_s.mAsScreenRect(class_8030, class_1041.method_4486(), class_1041.method_4502());
      } else {
         return class_8030;
      }
   }
}

package lol.lunexsolutions;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.class_11219;
import net.minecraft.class_12137;
import net.minecraft.class_12246;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_276;
import net.minecraft.class_12247.class_12337;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.joml.Vector4f;

public record ImmediateMaterialState(
   RenderPipeline pipeline, class_12246 outputTarget, GpuBufferSlice dynamicTransforms, class_11219 scissorState, List<ImmediateMaterialState.Type_l> textures
) {
   public static ImmediateMaterialState prepare(class_1921 arg0) {
      class_12247 class_12247 = arg0.field_64013;
      Matrix4fStack matrix4fstack = RenderSystem.getModelViewStack();
      Consumer consumer = class_12247.field_63996.method_75918();
      if (consumer != null) {
         matrix4fstack.pushMatrix();
         consumer.accept(matrix4fstack);
      }

      ImmediateMaterialState immediatematerialstate;
      try {
         GpuBufferSlice gpubufferslice = RenderSystem.getDynamicUniforms()
            .method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), class_12247.field_63988.method_76030());
         List list = class_12247.method_75926()
            .entrySet()
            .stream()
            .map(
               var0x -> new ImmediateMaterialState.Type_l(
                  (String)var0x.getKey(), ((class_12337)var0x.getValue()).comp_5226(), ((class_12337)var0x.getValue()).comp_5227()
               )
            )
            .toList();
         class_11219 class_11219 = RenderSystem.getScissorStateForRenderTypeDraws();
         class_11219 class_11219x = new class_11219();
         if (class_11219.method_72091()) {
            class_11219x.method_70814(class_11219.method_72092(), class_11219.method_72093(), class_11219.method_72094(), class_11219.method_72095());
         }

         immediatematerialstate = new ImmediateMaterialState(arg0.method_73243(), class_12247.field_63989, gpubufferslice, class_11219x, list);
      } finally {
         if (consumer != null) {
            matrix4fstack.popMatrix();
         }
      }

      return immediatematerialstate;
   }

   public void drawFromBuffer(AutoCloseableBk.Type_c arg1) {
      class_276 class_276 = this.outputTarget.method_75921();
      GpuTextureView gputextureview = RenderSystem.outputColorTextureOverride != null ? RenderSystem.outputColorTextureOverride : class_276.method_71639();
      GpuTextureView gputextureview1 = !class_276.field_1478
         ? null
         : (RenderSystem.outputDepthTextureOverride != null ? RenderSystem.outputDepthTextureOverride : class_276.method_71640());
      RenderPass renderpass = RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(
            () -> "lunex immediate material " + this.pipeline.getLocation(), gputextureview, OptionalInt.empty(), gputextureview1, OptionalDouble.empty()
         );

      try {
         renderpass.setPipeline(this.pipeline);
         if (this.scissorState.method_72091()) {
            renderpass.enableScissor(
               this.scissorState.method_72092(), this.scissorState.method_72093(), this.scissorState.method_72094(), this.scissorState.method_72095()
            );
         }

         RenderSystem.bindDefaultUniforms(renderpass);
         renderpass.setUniform("DynamicTransforms", this.dynamicTransforms);

         for (ImmediateMaterialState.Type_l immediatematerialstate$type_l : this.textures) {
            renderpass.bindTexture(immediatematerialstate$type_l.name(), immediatematerialstate$type_l.textureView(), immediatematerialstate$type_l.sampler());
         }

         renderpass.setVertexBuffer(0, arg1.vertexBuffer());
         renderpass.setIndexBuffer(arg1.indexBuffer(), arg1.indexType());
         renderpass.drawIndexed(arg1.baseVertex(), arg1.firstIndex(), arg1.indexCount(), 1);
      } catch (Throwable throwable1) {
         if (renderpass != null) {
            try {
               renderpass.close();
            } catch (Throwable throwable) {
               throwable1.addSuppressed(throwable);
            }
         }

         throw throwable1;
      }

      if (renderpass != null) {
         renderpass.close();
      }
   }

   public record Type_l(String name, GpuTextureView textureView, class_12137 sampler) {
   }
}

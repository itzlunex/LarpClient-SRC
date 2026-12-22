package lol.lunexsolutions;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_11219;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import org.lwjgl.system.MemoryStack;

public final class JumpRingRenderer {
   private static final class_1921[][] E = new class_1921[7][2];
   private static GpuBuffer x;
   private static int e = -1;
   private static int i;
   private static float V;

   public static void Obf_863015af(int arg0) {
      i = arg0;
      V = (float)(System.nanoTime() / 1.0E9 % 3600.0);
   }

   public static class_1921 YAsRenderLayer(int arg0, boolean arg1) {
      if (e != BloomQuality.J) {
         HAsVoid();
         e = BloomQuality.J;

         for (class_1921[] aclass_1921 : E) {
            Arrays.fill(aclass_1921, null);
         }
      }

      int i = arg1 ? 1 : 0;
      if (E[arg0][i] == null) {
         class_2960 class_2960 = net.minecraft.class_2960.method_60655("lunexsolutions", "jump/jumpring");
         Builder builder = RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
            .withLocation(class_2960.method_60655("lunexsolutions", "jump_" + arg0 + "_" + i))
            .withVertexShader(class_2960)
            .withFragmentShader(class_2960)
            .withVertexFormat(class_290.field_1580, class_5596.field_27382)
            .withShaderDefine("CLARITY_JUMP")
            .withShaderDefine("JUMP_STYLE", arg0)
            .withUniform("JumpParameters", class_10789.field_60031)
            .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
            .withCull(false);
         if (arg1) {
            builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false);
         } else {
            builder.withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false);
         }

         RenderPipeline renderpipeline = builder.build();
         WorldLabelLayout.DAsVoid(renderpipeline);
         E[arg0][i] = class_1921.method_75940("lunex_jump_" + arg0 + "_" + i, class_12247.method_75927(renderpipeline).method_75937().method_75938());
      }

      return E[arg0][i];
   }

   public static boolean QAsBoolean(ImmediateMaterialState arg0, AutoCloseableBk.Type_c arg1) {
      if (!arg0.pipeline().getShaderDefines().comp_3104().contains("CLARITY_JUMP")) {
         return false;
      } else {
         CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
         if (x == null) {
            x = RenderSystem.getDevice().createBuffer(() -> "lunex jump parameters", 136, 16L);
         }

         MemoryStack memorystack = MemoryStack.stackPush();

         try {
            ByteBuffer bytebuffer = memorystack.malloc(16);
            bytebuffer.putFloat((i >> 16 & 0xFF) / 255.0F).putFloat((i >> 8 & 0xFF) / 255.0F).putFloat((i & 0xFF) / 255.0F).putFloat(V).flip();
            commandencoder.writeToBuffer(x.slice(), bytebuffer);
         } catch (Throwable throwable2) {
            if (memorystack != null) {
               try {
                  memorystack.close();
               } catch (Throwable throwable1) {
                  throwable2.addSuppressed(throwable1);
               }
            }

            throw throwable2;
         }

         if (memorystack != null) {
            memorystack.close();
         }

         class_276 class_276 = arg0.outputTarget().method_75921();
         GpuTextureView gputextureview = RenderSystem.outputColorTextureOverride != null ? RenderSystem.outputColorTextureOverride : class_276.method_71639();
         GpuTextureView gputextureview1 = RenderSystem.outputDepthTextureOverride != null ? RenderSystem.outputDepthTextureOverride : class_276.method_71640();
         RenderPass renderpass = commandencoder.createRenderPass(
            () -> "lunex jump circles", gputextureview, OptionalInt.empty(), gputextureview1, OptionalDouble.empty()
         );

         try {
            renderpass.setPipeline(arg0.pipeline());
            class_11219 class_11219 = arg0.scissorState();
            if (class_11219.method_72091()) {
               renderpass.enableScissor(class_11219.method_72092(), class_11219.method_72093(), class_11219.method_72094(), class_11219.method_72095());
            }

            RenderSystem.bindDefaultUniforms(renderpass);
            renderpass.setUniform("DynamicTransforms", arg0.dynamicTransforms());
            renderpass.setUniform("JumpParameters", x.slice());
            renderpass.setVertexBuffer(0, arg1.vertexBuffer());
            renderpass.setIndexBuffer(arg1.indexBuffer(), arg1.indexType());
            renderpass.drawIndexed(arg1.baseVertex(), arg1.firstIndex(), arg1.indexCount(), 1);
         } catch (Throwable throwable3) {
            if (renderpass != null) {
               try {
                  renderpass.close();
               } catch (Throwable throwable) {
                  throwable3.addSuppressed(throwable);
               }
            }

            throw throwable3;
         }

         if (renderpass != null) {
            renderpass.close();
         }

         return true;
      }
   }

   public static void HAsVoid() {
      if (x != null) {
         x.close();
         x = null;
      }
   }

   private JumpRingRenderer() {
   }
}

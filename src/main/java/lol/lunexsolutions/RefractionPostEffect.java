package lol.lunexsolutions;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.OptionalInt;
import java.util.Set;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.lwjgl.system.MemoryStack;

public final class RefractionPostEffect {
   private static final BloomFramebuffers O = new BloomFramebuffers(BloomFramebuffers.Type_d.RGBA16_FLOAT);
   private static final Set<String> F = new HashSet<>();
   private static final RenderPipeline B = RenderPipeline.builder(new Snippet[0])
      .withLocation(oAsIdentifier("localized_refraction"))
      .withVertexShader(oAsIdentifier("post/fullscreen"))
      .withFragmentShader(oAsIdentifier("post/refraction"))
      .withSampler("Source")
      .withSampler("Mask")
      .withSampler("SceneDepth")
      .withUniform("Refraction", class_10789.field_60031)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static GpuBuffer M;
   private static int V = -1;
   private static boolean j;
   private static boolean N;
   private static int d;

   public static void HAsVoid() {
      if (V != BloomQuality.J) {
         V = BloomQuality.J;
         F.clear();
         N = false;

         try {
            EAsVoid();
         } catch (RuntimeException runtimeexception) {
            N = true;
            ClientLog.lAsVoid("Refraction", "Generation cleanup failed; base materials retained until resource reload", runtimeexception);
         }
      }

      j = false;
      d = 0;
   }

   public static boolean HAsBoolean(String arg0, Runnable arg1, double arg2) {
      if (!N && d < 2 && BooleanIntCounter.kAsBoolean() && !(arg2 <= 0.0) && !F.contains(arg0)) {
         GpuTextureView gputextureview = RenderSystem.outputColorTextureOverride;
         GpuTextureView gputextureview1 = RenderSystem.outputDepthTextureOverride;
         long i = Obf_258fd3b6.RAsLong();

         boolean flag;
         try {
            GpuTextureView gputextureview2 = SceneRenderResources.gAsGpuTextureView();
            GpuTextureView gputextureview3 = SceneRenderResources.yAsGpuTextureView();
            if (gputextureview2 == null || gputextureview3 == null) {
               return false;
            }

            if (M == null) {
               WorldLabelLayout.DAsVoid(B);
               M = RenderSystem.getDevice().createBuffer(() -> "lunex refraction parameters", 136, 16L);
               ClientLog.GenericVoidOps("Refraction", "Localized depth-aware pipeline ready; shared scene samples and mask");
            }

            class_276 class_276 = class_310.method_1551().method_1522();
            O.ItemStackHelper(class_276.field_1482, class_276.field_1481, 1, BloomFramebuffers.Type_b.LOCAL_MASK);
            j = true;
            CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
            commandencoder.clearColorTexture(O.u.method_30277(), 0);
            RenderSystem.outputColorTextureOverride = O.u.method_71639();
            RenderSystem.outputDepthTextureOverride = gputextureview3;
            arg1.run();
            RenderSystem.outputColorTextureOverride = gputextureview;
            RenderSystem.outputDepthTextureOverride = gputextureview1;
            MemoryStack memorystack = MemoryStack.stackPush();

            try {
               ByteBuffer bytebuffer = memorystack.malloc(16);
               bytebuffer.putFloat((float)Math.clamp(arg2, 0.0, 24.0) / class_276.field_1482)
                  .putFloat((float)Math.clamp(arg2, 0.0, 24.0) / class_276.field_1481)
                  .putFloat(0.0F)
                  .putFloat(0.0F)
                  .flip();
               commandencoder.writeToBuffer(PetShadowBaker.slice(), bytebuffer);
            } catch (Throwable throwable3) {
               if (memorystack != null) {
                  try {
                     memorystack.close();
                  } catch (Throwable throwable1) {
                     throwable3.addSuppressed(throwable1);
                  }
               }

               throw throwable3;
            }

            if (memorystack != null) {
               memorystack.close();
            }

            RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex localized refraction " + arg0, class_276.method_71639(), OptionalInt.empty());

            try {
               renderpass.setPipeline(B);
               renderpass.setUniform("Refraction", PetShadowBaker.slice());
               class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
               renderpass.bindTexture("Source", gputextureview2, class_12137);
               renderpass.bindTexture("Mask", O.u.method_71639(), class_12137);
               renderpass.bindTexture("SceneDepth", gputextureview3, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               renderpass.draw(0, 3);
            } catch (Throwable throwable2) {
               if (renderpass != null) {
                  try {
                     renderpass.close();
                  } catch (Throwable throwable) {
                     throwable2.addSuppressed(throwable);
                  }
               }

               throw throwable2;
            }

            if (renderpass != null) {
               renderpass.close();
            }

            d++;
            SceneRenderResources.cAsVoid();
            Obf_258fd3b6.ItemStackHelper("Localized refraction composites", 1L);
            flag = true;
         } catch (RuntimeException runtimeexception) {
            F.add(arg0);
            ClientLog.lAsVoid("Refraction", "Owner=" + arg0 + "; mask/composite failed, base material retained until resource reload", runtimeexception);
            return false;
         } finally {
            RenderSystem.outputColorTextureOverride = gputextureview;
            RenderSystem.outputDepthTextureOverride = gputextureview1;
            Obf_258fd3b6.aAsVoid(arg0 + " refraction CPU", i);
         }

         return flag;
      } else {
         return false;
      }
   }

   public static void aAsVoid() {
      if (!j) {
         EAsVoid();
      }

      Obf_258fd3b6.Obf_5819aee9("Refraction mask bytes (estimate)", O.hAsLong());
      Obf_258fd3b6.Obf_5819aee9("Refraction quarantined owners", F.size());
   }

   public static void EAsVoid() {
      try {
         O.close();
      } finally {
         GpuBuffer gpubuffer = M;
         M = null;
         if (gpubuffer != null) {
            gpubuffer.close();
         }
      }
   }

   private static class_2960 oAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   private RefractionPostEffect() {
   }
}

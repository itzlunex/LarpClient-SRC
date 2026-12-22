package lol.lunexsolutions;

import lol.lunexsolutions.module.SelfVisuals;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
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
import java.util.OptionalInt;
import net.minecraft.class_10017;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import org.lwjgl.system.MemoryStack;

public final class EntityHaloEffect {
   private static final BloomFramebuffers F = new BloomFramebuffers();
   private static final RenderPipeline B = RenderPipeline.builder(new Snippet[0])
      .withLocation(YAsIdentifier("entity_halo"))
      .withVertexShader(YAsIdentifier("post/fullscreen"))
      .withFragmentShader(YAsIdentifier("post/entity_halo"))
      .withSampler("Source")
      .withSampler("Mask")
      .withUniform("Halo", class_10789.field_60031)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withCull(false)
      .build();
   private static EffectDrawBuffers J;
   private static GpuBuffer P;
   private static int U = -1;
   private static boolean z;

   public static void tAsVoid(class_4587 arg0, class_10017 arg1) {
      SelfVisuals selfvisuals = SelfVisuals.zAsSelfVisuals();
      int i = selfvisuals != null && selfvisuals.tAsBoolean() && selfvisuals.MAsBoolean() && selfvisuals.t.getValue() && arg1 != null ? 1 : 0;
      if (i != 0) {
         if (U != BloomQuality.J) {
            aAsVoid();
            z = false;
            U = BloomQuality.J;
         }

         if (!z) {
            GpuTextureView gputextureview = RenderSystem.outputColorTextureOverride;
            GpuTextureView gputextureview1 = RenderSystem.outputDepthTextureOverride;

            try {
               if (J == null) {
                  J = new EffectDrawBuffers();
               }

               if (P == null) {
                  WorldLabelLayout.DAsVoid(B);
                  P = RenderSystem.getDevice().createBuffer(() -> "lunex entity halo parameters", 136, 32L);
                  ClientLog.GenericVoidOps("SelfVisuals", "Outline pass initialized; full-resolution silhouette edges");
               }

               class_310 class_310 = net.minecraft.class_310.method_1551();
               class_276 class_276 = class_310.method_1522();
               F.ItemStackHelper(
                  class_276.field_1482,
                  class_276.field_1481,
                  2,
                  selfvisuals.k.getValue() ? BloomFramebuffers.Type_b.MASK_AND_BLUR : BloomFramebuffers.Type_b.MASK
               );
               if (i != 0) {
                  long j = Obf_258fd3b6.RAsLong();
                  WAsVoid();
                  CosmeticSubmissionHandler.AAsVoid(arg1, arg0, J, CosmeticSubmissionHandler.Type_n.MASK, -1, 1.0, true);
                  PetMaterialCache.EmptyActionMarker();
                  fAsVoid(gputextureview, gputextureview1);
                  Obf_258fd3b6.aAsVoid("SelfVisuals outline mask", j);
                  j = Obf_258fd3b6.RAsLong();
                  pAsVoid(
                     selfvisuals.o.getValue(),
                     selfvisuals.b.getValue().floatValue(),
                     selfvisuals.C.getValue().floatValue(),
                     selfvisuals.k.getValue() ? 0.2F : 0.0F
                  );
                  Obf_258fd3b6.aAsVoid("SelfVisuals outline composite", j);
               }
            } catch (RuntimeException runtimeexception) {
               z = true;
               ClientLog.lAsVoid(
                  "SelfVisuals",
                  "EntityMaskRenderer stage=mask/composite framebuffer=entity mask shader=post/entity_halo; disabled until reload",
                  runtimeexception
               );
               aAsVoid();
            } finally {
               fAsVoid(gputextureview, gputextureview1);
               if (J != null) {
                  PetMaterialCache.hAsVoid();
               }
            }
         }
      }
   }

   private static void fAsVoid(GpuTextureView arg0, GpuTextureView arg1) {
      RenderSystem.outputColorTextureOverride = arg0;
      RenderSystem.outputDepthTextureOverride = arg1;
   }

   private static void WAsVoid() {
      CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
      commandencoder.clearColorTexture(F.u.method_30277(), 0);
      F.u.method_29329(class_310.method_1551().method_1522());
      RenderSystem.outputColorTextureOverride = F.u.method_71639();
      RenderSystem.outputDepthTextureOverride = F.u.method_71640();
   }

   private static void pAsVoid(int arg0, float arg1, float arg2, float arg3) {
      if (arg3 > 0.0F) {
         BloomQuality.aAsVoid(WorldLabelLayout.c, F.u, F.f);
         BloomQuality.aAsVoid(WorldLabelLayout.B, F.f, F.y);
      }

      class_276 class_276 = class_310.method_1551().method_1522();
      CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
      MemoryStack memorystack = MemoryStack.stackPush();

      try {
         ByteBuffer bytebuffer = memorystack.malloc(32);
         bytebuffer.putFloat((arg0 >> 16 & 0xFF) / 255.0F).putFloat((arg0 >> 8 & 0xFF) / 255.0F).putFloat((arg0 & 0xFF) / 255.0F).putFloat(arg2);
         bytebuffer.putFloat(arg1).putFloat(arg3).putFloat(1.0F / class_276.field_1482).putFloat(1.0F / class_276.field_1481);
         bytebuffer.flip();
         commandencoder.writeToBuffer(P.slice(), bytebuffer);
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

      RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex entity outline and halo", class_276.method_71639(), OptionalInt.empty());

      try {
         renderpass.setPipeline(B);
         renderpass.setUniform("Halo", P.slice());
         class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         renderpass.bindTexture("Source", (arg3 > 0.0F ? F.y : F.u).method_71639(), class_12137);
         renderpass.bindTexture("Mask", F.u.method_71639(), class_12137);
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
   }

   public static void aAsVoid() {
      F.close();
      if (P != null) {
         P.close();
         P = null;
      }

      if (J != null) {
         PetMaterialCache.close();
         J = null;
      }
   }

   private static class_2960 YAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }
}

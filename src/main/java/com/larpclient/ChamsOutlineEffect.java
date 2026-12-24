package com.larpclient;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.class_10017;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_6367;
import org.lwjgl.system.MemoryStack;

public final class ChamsOutlineEffect implements AutoCloseable {
   private static final int d = 0;
   private static final double F = 1.0;
   private static final RenderPipeline o = mAsRenderPipeline("chams_edge", false);
   private static final RenderPipeline k = qAsRenderPipeline();
   private static final RenderPipeline N = mAsRenderPipeline("chams_blur", false);
   private static final RenderPipeline C = mAsRenderPipeline("chams_composite", true);
   private static final RenderPipeline g = RenderPipeline.builder(new Snippet[0])
      .withLocation(rAsIdentifier("chams_hand_mask"))
      .withVertexShader(rAsIdentifier("post/fullscreen"))
      .withFragmentShader(rAsIdentifier("post/chams_hand_mask"))
      .withSampler("Before")
      .withSampler("After")
      .withSampler("HandDepth")
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private final String i;
   private final BloomFramebuffers r = new BloomFramebuffers();
   private class_6367 X;
   private GpuBuffer H;
   private EffectDrawBuffers S;
   private int a = -1;
   private boolean p;
   private boolean Z;
   private boolean W;
   private boolean q;
   private boolean T;
   private boolean V;

   public ChamsOutlineEffect(String arg1) {
      this.i = arg1;
   }

   private static RenderPipeline qAsRenderPipeline() {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(rAsIdentifier("chams_entity_mask"))
         .withVertexShader(rAsIdentifier("post/fullscreen"))
         .withFragmentShader(rAsIdentifier("post/chams_entity_mask"))
         .withSampler("Source")
         .withSampler("ModelDepth")
         .withSampler("SceneDepth")
         .withUniform("ChamsParameters", class_10789.field_60031)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withoutBlend()
         .withCull(false)
         .build();
   }

   private static RenderPipeline mAsRenderPipeline(String arg0, boolean arg1) {
      Builder builder = RenderPipeline.builder(new Snippet[0]).withSampler("Source").withUniform("ChamsParameters", class_10789.field_60031);
      if (arg1) {
         builder.withSampler("Glow");
      }

      if (arg1) {
         builder.withBlend(BlendFunction.TRANSLUCENT);
      } else {
         builder.withoutBlend();
      }

      return builder.withLocation(rAsIdentifier(arg0))
         .withVertexShader(rAsIdentifier("post/fullscreen"))
         .withFragmentShader(rAsIdentifier("post/" + arg0))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
   }

   private boolean jAsBoolean() {
      int i = RenderSystem.outputColorTextureOverride == null && RenderSystem.outputDepthTextureOverride == null ? 1 : 0;
      if (i == 0 && !this.Z) {
         this.Z = true;
         ClientLog.oAsVoid(this.i, "Gradient capture skipped while another renderer owns the output attachments");
      }

      return i != 0;
   }

   private boolean wAsBoolean() {
      if (this.a != BloomQuality.J) {
         this.close();
         this.a = BloomQuality.J;
         this.p = false;
      }

      if (!this.p && this.jAsBoolean()) {
         try {
            class_276 class_276 = class_310.method_1551().method_1522();
            if (this.X != null && (this.X.field_1482 != class_276.field_1482 || this.X.field_1481 != class_276.field_1481)) {
               this.close();
            }

            if (this.X == null) {
               WorldLabelLayout.DAsVoid(o);
               WorldLabelLayout.DAsVoid(k);
               WorldLabelLayout.DAsVoid(N);
               WorldLabelLayout.DAsVoid(C);
               this.r.FAsVoid(class_276.field_1482, class_276.field_1481, 1, BloomFramebuffers.Type_b.MASK_AND_BLUR);
               this.X = new class_6367("Larp " + this.i + " gradient", class_276.field_1482, class_276.field_1481, false);
               this.H = RenderSystem.getDevice().createBuffer(() -> "Larp " + this.i + " gradient parameters", 136, 80L);
               ClientLog.GAsVoid(this.i, "Gradient pass initialized {}x{}; four full-resolution targets", class_276.field_1482, class_276.field_1481);
            }

            return true;
         } catch (RuntimeException runtimeexception) {
            this.fAsVoid("allocate/check", runtimeexception);
            return false;
         }
      } else {
         return false;
      }
   }

   public void GAsVoid(List<ChamsOutlineEffect.Type_a> arg1, class_4587 arg2, OutlineRenderParams.Type_e arg3, boolean arg4) {
      if (arg1.isEmpty()) {
         this.close();
      } else if (this.wAsBoolean()) {
         GpuTextureView gputextureview = RenderSystem.outputColorTextureOverride;
         GpuTextureView gputextureview1 = RenderSystem.outputDepthTextureOverride;

         try {
            this.T = true;
            this.V = arg4;
            if (SceneRenderResources.yAsGpuTextureView() == null) {
               throw new IllegalStateException("scene-depth capture unavailable");
            }

            if (this.S == null) {
               this.S = new EffectDrawBuffers();
            }

            CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
            commandencoder.clearColorTexture(this.r.u.method_30277(), 0);
            commandencoder.clearDepthTexture(this.r.u.method_30278(), 1.0);
            RenderSystem.outputColorTextureOverride = this.r.u.method_71639();
            RenderSystem.outputDepthTextureOverride = this.r.u.method_71640();

            try {
               for (ChamsOutlineEffect.Type_a chamsoutlineeffect$type_a : arg1) {
                  CosmeticSubmissionHandler.xAsVoid(
                     chamsoutlineeffect$type_a.state,
                     arg2,
                     this.S,
                     CosmeticSubmissionHandler.Type_n.CHAMS_SURFACE,
                     chamsoutlineeffect$type_a.color,
                     1.0,
                     false,
                     false
                  );
               }

               this.S.CAsVoid();
            } finally {
               RenderSystem.outputColorTextureOverride = gputextureview;
               RenderSystem.outputDepthTextureOverride = gputextureview1;
            }

            this.wAsVoid(arg3);
         } catch (RuntimeException runtimeexception) {
            this.fAsVoid("entity mask/composite", runtimeexception);
         } finally {
            RenderSystem.outputColorTextureOverride = gputextureview;
            RenderSystem.outputDepthTextureOverride = gputextureview1;
            if (this.S != null) {
               this.S.hAsVoid();
            }

            this.T = false;
         }
      }
   }

   public boolean HAsBoolean() {
      this.W = false;
      if (!this.wAsBoolean()) {
         return false;
      } else {
         try {
            if (!this.q) {
               WorldLabelLayout.DAsVoid(g);
               this.q = true;
            }

            BloomQuality.aAsVoid(WorldLabelLayout.u, class_310.method_1551().method_1522(), this.X);
            this.W = true;
            return true;
         } catch (RuntimeException runtimeexception) {
            this.fAsVoid("hand scene capture", runtimeexception);
            return false;
         }
      }
   }

   public void oAsVoid(OutlineRenderParams.Type_e arg1) {
      class_276 class_276 = this.kAsFramebuffer();
      if (class_276 != null) {
         try {
            this.wAsVoid(arg1);
         } catch (RuntimeException runtimeexception) {
            this.fAsVoid("hand mask/composite", runtimeexception);
         }
      }
   }

   public void tAsVoid(List<ChamsOutlineEffect.Type_k> arg1) {
      class_276 class_276 = this.kAsFramebuffer();
      if (class_276 != null) {
         long i = RenderProfiler.RAsLong();

         try {
            for (ChamsOutlineEffect.Type_k chamsoutlineeffect$type_k : arg1) {
               this.DAsVoid(o, this.r.u, this.X, chamsoutlineeffect$type_k.frame(), 0.0F, 0.0F, chamsoutlineeffect$type_k);
               this.DAsVoid(C, this.X, class_276, chamsoutlineeffect$type_k.frame(), 0.0F, 0.0F, chamsoutlineeffect$type_k);
            }

            SceneRenderResources.cAsVoid();
         } catch (RuntimeException runtimeexception) {
            this.fAsVoid("hand region composite", runtimeexception);
         } finally {
            RenderProfiler.aAsVoid(this.i + " gradient post", i);
         }
      }
   }

   private class_276 kAsFramebuffer() {
      if (!this.W) {
         return null;
      } else {
         this.W = false;
         if (!this.jAsBoolean()) {
            this.close();
            return null;
         } else {
            try {
               class_276 class_276 = class_310.method_1551().method_1522();
               if (class_276.field_1482 == this.X.field_1482 && class_276.field_1481 == this.X.field_1481) {
                  CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
                  RenderPass renderpass = commandencoder.createRenderPass(() -> "Larp " + this.i + " silhouette", this.r.u.method_71639(), OptionalInt.empty());

                  try {
                     renderpass.setPipeline(g);
                     class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
                     renderpass.bindTexture("Before", this.X.method_71639(), class_12137);
                     renderpass.bindTexture("After", class_276.method_71639(), class_12137);
                     renderpass.bindTexture("HandDepth", class_276.method_71640(), RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                     renderpass.draw(0, 3);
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

                  return class_276;
               } else {
                  this.close();
                  return null;
               }
            } catch (RuntimeException runtimeexception) {
               this.fAsVoid("hand mask", runtimeexception);
               return null;
            }
         }
      }
   }

   private void wAsVoid(OutlineRenderParams.Type_e arg1) {
      long i = RenderProfiler.RAsLong();

      try {
         if (this.T) {
            this.oAsVoid(k, this.r.u, this.r.f, arg1, 0.0F, 0.0F);
         }

         this.oAsVoid(o, this.T ? this.r.f : this.r.u, this.X, arg1, 0.0F, 0.0F);
         if (arg1.glowing()) {
            this.oAsVoid(N, this.X, this.r.f, arg1, 1.0F, 0.0F);
            this.oAsVoid(N, this.r.f, this.r.y, arg1, 0.0F, 1.0F);
         }

         this.oAsVoid(C, this.X, class_310.method_1551().method_1522(), arg1, 0.0F, 0.0F);
         SceneRenderResources.cAsVoid();
      } finally {
         RenderProfiler.aAsVoid(this.i + " gradient post", i);
      }
   }

   private void oAsVoid(RenderPipeline arg1, class_276 arg2, class_276 arg3, OutlineRenderParams.Type_e arg4, float arg5, float arg6) {
      this.DAsVoid(arg1, arg2, arg3, arg4, arg5, arg6, null);
   }

   private void DAsVoid(RenderPipeline arg1, class_276 arg2, class_276 arg3, OutlineRenderParams.Type_e arg4, float arg5, float arg6, ChamsOutlineEffect.Type_k arg7) {
      CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
      MemoryStack memorystack = MemoryStack.stackPush();

      try {
         ByteBuffer bytebuffer = memorystack.malloc(80);
         bytebuffer.putFloat(arg4.lineWidth()).putFloat(arg4.scale()).putFloat(arg4.fill()).putFloat(arg4.outline());
         bytebuffer.putFloat(arg4.entityColor() ? 1.0F : 0.0F)
            .putFloat(arg4.phase())
            .putFloat(arg4.radius())
            .putFloat(arg4.glowing() ? arg4.intensity() : 0.0F);
         wAsVoid(bytebuffer, arg4.color1());
         wAsVoid(bytebuffer, arg4.color2());
         bytebuffer.putFloat(arg5).putFloat(arg6).putFloat(this.V ? 1.0F : 0.0F).putFloat(0.0F).flip();
         commandencoder.writeToBuffer(this.H.slice(), bytebuffer);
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

      RenderPass renderpass = commandencoder.createRenderPass(() -> "Larp " + this.i + " " + arg1.getLocation(), arg3.method_71639(), OptionalInt.empty());

      try {
         renderpass.setPipeline(arg1);
         if (arg7 != null) {
            int i = Math.clamp((long)arg7.x(), 0, arg3.field_1482);
            int j = Math.clamp((long)arg7.y(), 0, arg3.field_1481);
            int k = Math.clamp((long)(arg7.x() + arg7.width()), i, arg3.field_1482);
            int l = Math.clamp((long)(arg7.y() + arg7.height()), j, arg3.field_1481);
            renderpass.enableScissor(i, arg3.field_1481 - l, k - i, l - j);
         }

         renderpass.setUniform("ChamsParameters", this.H.slice());
         class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         renderpass.bindTexture("Source", arg2.method_71639(), class_12137);
         if (arg1 == k) {
            class_12137 class_12137x = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            renderpass.bindTexture("Source", arg2.method_71639(), class_12137x);
            renderpass.bindTexture("ModelDepth", this.r.u.method_71640(), class_12137x);
            renderpass.bindTexture("SceneDepth", SceneRenderResources.yAsGpuTextureView(), class_12137x);
         }

         if (arg1 == C) {
            renderpass.bindTexture("Glow", (arg4.glowing() ? this.r.y : this.X).method_71639(), class_12137);
         }

         renderpass.draw(0, 3);
         RenderProfiler.FAsVoid(this.i + " fullscreen draws", 1L);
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
   }

   private static void wAsVoid(ByteBuffer arg0, int arg1) {
      arg0.putFloat((arg1 >> 16 & 0xFF) / 255.0F).putFloat((arg1 >> 8 & 0xFF) / 255.0F).putFloat((arg1 & 0xFF) / 255.0F).putFloat((arg1 >>> 24) / 255.0F);
   }

   private void fAsVoid(String arg1, RuntimeException arg2) {
      this.p = true;
      this.close();
      ClientLog.lAsVoid(this.i, "stage=" + arg1 + "; gradient pass disabled until resource reload; ordinary models retained", arg2);
   }

   @Override
   public void close() {
      this.W = false;
      this.q = false;
      class_6367 class_6367 = this.X;
      this.X = null;
      GpuBuffer gpubuffer = this.H;
      this.H = null;
      EffectDrawBuffers effectdrawbuffers = this.S;
      this.S = null;
      RuntimeException runtimeexception = null;

      for (Runnable runnable : new Runnable[]{this.r::close, () -> {
         if (class_6367 != null) {
            class_6367.method_1238();
         }
      }, () -> {
         if (gpubuffer != null) {
            gpubuffer.close();
         }
      }, () -> {
         if (effectdrawbuffers != null) {
            effectdrawbuffers.close();
         }
      }}) {
         try {
            runnable.run();
         } catch (RuntimeException runtimeexception1) {
            if (runtimeexception == null) {
               runtimeexception = runtimeexception1;
            } else {
               runtimeexception.addSuppressed(runtimeexception1);
            }
         }
      }

      if (runtimeexception != null) {
         ClientLog.lAsVoid(this.i, "stage=cleanup; all gradient resource releases attempted", runtimeexception);
      }
   }

   private static class_2960 rAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   public record Type_a(class_10017 state, int color) {
   }

   public record Type_k(int x, int y, int width, int height, OutlineRenderParams.Type_e frame) {
   }
}

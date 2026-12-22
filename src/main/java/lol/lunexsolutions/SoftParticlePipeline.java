package lol.lunexsolutions;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_11219;
import net.minecraft.class_276;
import org.lwjgl.system.MemoryStack;

public final class SoftParticlePipeline {
   private static GpuBuffer a;
   private static int r = -1;
   public static boolean S = true;
   private static boolean n;
   private static boolean Q;
   private static boolean G;

   public static void WAsVoid(Builder arg0) {
      arg0.withShaderDefine("SOFT_PARTICLE").withSampler("SceneDepth").withUniform("ParticleDepth", class_10789.field_60031);
   }

   public static boolean UAsBoolean() {
      return n;
   }

   public static void Obf_863015af(boolean arg0) {
      n = false;

      try {
         if (r != BloomQuality.J) {
            yAsVoid();
            G = false;
            Q = false;
            r = BloomQuality.J;
         }

         if (!S) {
            yAsVoid();
            return;
         }

         if (!arg0) {
            yAsVoid();
            return;
         }

         if (Q) {
            return;
         }

         if (!G) {
            EffectGeometryRenderer.aAsVoid();
            G = true;
         }

         if (SceneRenderResources.yAsGpuTextureView() == null) {
            return;
         }

         if (a == null) {
            a = RenderSystem.getDevice().createBuffer(() -> "lunex particle depth parameters", 136, 16L);
         }

         CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
         byte AuraEffectDispatcher = 0;
         MemoryStack memorystack = MemoryStack.stackPush();

         try {
            ByteBuffer bytebuffer = memorystack.malloc(16);
            bytebuffer.putFloat(AuraEffectDispatcher != 0 ? 1.0F : 2.0F).putFloat(AuraEffectDispatcher != 0 ? 0.0F : -1.0F).putFloat(0.16F).putFloat(0.0F).flip();
            commandencoder.writeToBuffer(ModuleArmorHud.slice(), bytebuffer);
         } catch (Throwable throwable1) {
            if (memorystack != null) {
               try {
                  memorystack.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }
            }

            throw throwable1;
         }

         if (memorystack != null) {
            memorystack.close();
         }

         n = true;
         Obf_258fd3b6.Obf_5819aee9("Soft particle depth consumers", 1L);
      } catch (RuntimeException runtimeexception1) {
         Q = true;

         try {
            yAsVoid();
         } catch (RuntimeException runtimeexception) {
            runtimeexception1.addSuppressed(runtimeexception);
         }

         ClientLog.lAsVoid("Particles", "Soft depth unavailable; ordinary sprites retained until resource reload", runtimeexception1);
      }
   }

   static boolean FAsBoolean(ImmediateMaterialState arg0, AutoCloseableBk.Type_c arg1) {
      if (!arg0.pipeline().getShaderDefines().comp_3104().contains("SOFT_PARTICLE")) {
         return false;
      } else if (!n) {
         EffectGeometryRenderer.aAsPw(arg0).drawFromBuffer(arg1);
         return true;
      } else {
         GpuTextureView gputextureview = SceneRenderResources.yAsGpuTextureView();
         if (gputextureview == null) {
            EffectGeometryRenderer.aAsPw(arg0).drawFromBuffer(arg1);
            return true;
         } else {
            class_276 class_276 = arg0.outputTarget().method_75921();
            GpuTextureView gputextureview1 = RenderSystem.outputColorTextureOverride != null
               ? RenderSystem.outputColorTextureOverride
               : class_276.method_71639();
            GpuTextureView gputextureview2 = RenderSystem.outputDepthTextureOverride != null
               ? RenderSystem.outputDepthTextureOverride
               : class_276.method_71640();
            if (gputextureview == gputextureview2) {
               EffectGeometryRenderer.aAsPw(arg0).drawFromBuffer(arg1);
               return true;
            } else {
               try {
                  RenderPass renderpass = RenderSystem.getDevice()
                     .createCommandEncoder()
                     .createRenderPass(() -> "lunex soft particles", gputextureview1, OptionalInt.empty(), gputextureview2, OptionalDouble.empty());

                  try {
                     renderpass.setPipeline(arg0.pipeline());
                     class_11219 class_11219 = arg0.scissorState();
                     if (class_11219.method_72091()) {
                        renderpass.enableScissor(class_11219.method_72092(), class_11219.method_72093(), class_11219.method_72094(), class_11219.method_72095());
                     }

                     RenderSystem.bindDefaultUniforms(renderpass);
                     renderpass.setUniform("DynamicTransforms", arg0.dynamicTransforms());
                     renderpass.setUniform("ParticleDepth", ModuleArmorHud.slice());
                     renderpass.bindTexture("SceneDepth", gputextureview, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));

                     for (ImmediateMaterialState.Type_l immediatematerialstate$type_l : arg0.textures()) {
                        renderpass.bindTexture(
                           immediatematerialstate$type_l.name(), immediatematerialstate$type_l.textureView(), immediatematerialstate$type_l.sampler()
                        );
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
               } catch (RuntimeException runtimeexception1) {
                  Q = true;

                  try {
                     yAsVoid();
                  } catch (RuntimeException runtimeexception) {
                     runtimeexception1.addSuppressed(runtimeexception);
                  }

                  ClientLog.lAsVoid("Particles", "Soft particle draw failed; ordinary sprites retained until resource reload", runtimeexception1);
               }

               return true;
            }
         }
      }
   }

   public static void yAsVoid() {
      n = false;
      if (a != null) {
         AutoCloseable[] aautocloseable = new AutoCloseable[]{a};
         a = null;
         RuntimeException runtimeexception = null;

         for (AutoCloseable autocloseable : aautocloseable) {
            if (autocloseable != null) {
               try {
                  autocloseable.close();
               } catch (Exception exception) {
                  RuntimeException runtimeexception1 = (RuntimeException)(exception instanceof RuntimeException runtimeexception2
                     ? runtimeexception2
                     : new IllegalStateException(exception));
                  if (runtimeexception == null) {
                     runtimeexception = runtimeexception1;
                  } else {
                     runtimeexception.addSuppressed(runtimeexception1);
                  }
               }
            }
         }

         if (runtimeexception != null) {
            throw runtimeexception;
         }
      }
   }

   private SoftParticlePipeline() {
   }
}

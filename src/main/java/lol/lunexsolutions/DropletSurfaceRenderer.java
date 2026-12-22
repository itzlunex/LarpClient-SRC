package lol.lunexsolutions;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_11658;
import net.minecraft.class_12075;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;

public final class DropletSurfaceRenderer {
   private static final int u = 512;
   private static final int k = 8240;
   private static final RenderPipeline L = RenderPipeline.builder(new Snippet[0])
      .withLocation(SAsIdentifier("pipeline/temple/droplet_surface"))
      .withVertexShader(SAsIdentifier("temple/droplet_surface"))
      .withFragmentShader(SAsIdentifier("temple/droplet_surface"))
      .withUniform("LunexMaterial", class_10789.field_60031)
      .withUniform("DropletBatch", class_10789.field_60031)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withCull(false)
      .build();
   private static final RenderPipeline h = RenderPipeline.builder(new Snippet[0])
      .withLocation(SAsIdentifier("pipeline/temple/droplet_composite"))
      .withVertexShader(SAsIdentifier("post/fullscreen"))
      .withFragmentShader(SAsIdentifier("temple/droplet_composite"))
      .withUniform("LunexMaterial", class_10789.field_60031)
      .withSampler("SceneColor")
      .withSampler("SceneDepth")
      .withSampler("DropletMask")
      .withSampler("DropletDepth")
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static class_6367 T;
   private static GpuBuffer p;

   public static void tAsVoid() {
      if (VolumetricWaterEngine.jAsInt() != 0 && WetReflectionEffect.gAsBoolean()) {
         class_11658 class_11658 = WetReflectionEffect.iAsWorldRenderState();
         if (class_11658 != null) {
            class_276 class_276 = class_310.method_1551().method_1522();
            if (T == null || T.field_1482 != class_276.field_1482 || T.field_1481 != class_276.field_1481) {
               EAsVoid();
               T = new class_6367("lunex volumetric water surface", class_276.field_1482, class_276.field_1481, true);
            }

            if (p == null) {
               WorldLabelLayout.DAsVoid(L);
               WorldLabelLayout.DAsVoid(h);
               p = RenderSystem.getDevice().createBuffer(() -> "lunex volumetric droplet batch", 136, 8240L);
               ClientLog.GenericVoidOps("TerrainMaterials", "Volumetric surface ready; {} droplets maximum, {} per draw", 4096, 512);
            }

            WetReflectionEffect.ItemStackHelper();
            GpuDevice gpudevice = RenderSystem.getDevice();
            CommandEncoder commandencoder = gpudevice.createCommandEncoder();
            commandencoder.clearColorAndDepthTextures(T.method_30277(), 0, T.method_30278(), 1.0);
            commandencoder.copyTextureToTexture(class_276.method_30278(), T.method_30278(), 0, 0, 0, 0, 0, class_276.field_1482, class_276.field_1481);
            class_12075 class_12075 = class_11658.field_63082;
            Matrix4f matrix4f = new Matrix4f(XVoidOps.VAsMatrix4fc()).invert();
            Vector3f vector3f = matrix4f.transformDirection(new Vector3f(1.0F, 0.0F, 0.0F));
            Vector3f vector3f1 = matrix4f.transformDirection(new Vector3f(0.0F, 1.0F, 0.0F));
            float f = JDoubleOps.LAsFloat();

            for (short short1 = 0; short1 < VolumetricWaterEngine.jAsInt(); short1 = (short)(short1 + 512)) {
               int i = Math.min(512, VolumetricWaterEngine.jAsInt() - short1);
               MemoryStack memorystack = MemoryStack.stackPush();

               try {
                  ByteBuffer bytebuffer = memorystack.calloc(8240);

                  for (int j = 0; j < i; j++) {
                     int k = short1 + j;
                     bytebuffer.putFloat((float)(VolumetricWaterEngine.HAsDouble(k, f) - class_12075.field_63078.field_1352))
                        .putFloat((float)(VolumetricWaterEngine.RDoubleOps(k, f) - class_12075.field_63078.field_1351))
                        .putFloat((float)(VolumetricWaterEngine.fAsDouble(k, f) - class_12075.field_63078.field_1350))
                        .putFloat((float)VolumetricWaterEngine.fAsDouble());
                  }

                  bytebuffer.position(8192);
                  bytebuffer.putFloat(vector3f.x).putFloat(vector3f.y).putFloat(vector3f.z).putFloat(0.0F);
                  bytebuffer.putFloat(vector3f1.x).putFloat(vector3f1.y).putFloat(vector3f1.z).putFloat(0.0F);
                  bytebuffer.putFloat(class_276.field_1482).putFloat(class_276.field_1481).putFloat(0.0F).putFloat(0.0F);
                  bytebuffer.flip();
                  commandencoder.writeToBuffer(p.slice(), bytebuffer);
               } catch (Throwable throwable5) {
                  if (memorystack != null) {
                     try {
                        memorystack.close();
                     } catch (Throwable throwable2) {
                        throwable5.addSuppressed(throwable2);
                     }
                  }

                  throw throwable5;
               }

               if (memorystack != null) {
                  memorystack.close();
               }

               RenderPass renderpass1 = commandencoder.createRenderPass(
                  () -> "lunex volumetric surface", T.method_71639(), OptionalInt.empty(), T.method_71640(), OptionalDouble.empty()
               );

               try {
                  renderpass1.setPipeline(L);
                  renderpass1.setUniform("LunexMaterial", WetReflectionEffect.MAsGpuBuffer().slice());
                  renderpass1.setUniform("DropletBatch", p.slice());
                  renderpass1.draw(0, 6 * i);
               } catch (Throwable throwable4) {
                  if (renderpass1 != null) {
                     try {
                        renderpass1.close();
                     } catch (Throwable throwable1) {
                        throwable4.addSuppressed(throwable1);
                     }
                  }

                  throw throwable4;
               }

               if (renderpass1 != null) {
                  renderpass1.close();
               }
            }

            RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex volumetric water composite", class_276.method_71639(), OptionalInt.empty());

            try {
               renderpass.setPipeline(h);
               renderpass.setUniform("LunexMaterial", WetReflectionEffect.MAsGpuBuffer().slice());
               class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
               class_12137 class_12137x = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
               renderpass.bindTexture("SceneColor", WetReflectionEffect.SAsGpuTextureView(), class_12137);
               renderpass.bindTexture("SceneDepth", WetReflectionEffect.RAsGpuTextureView(), class_12137x);
               renderpass.bindTexture("DropletMask", T.method_71639(), class_12137x);
               renderpass.bindTexture("DropletDepth", T.method_71640(), class_12137x);
               renderpass.draw(0, 3);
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
      }
   }

   public static void EAsVoid() {
      if (T != null) {
         T.method_1238();
         T = null;
      }

      if (p != null) {
         p.close();
         p = null;
      }
   }

   private static class_2960 SAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   private DropletSurfaceRenderer() {
   }
}

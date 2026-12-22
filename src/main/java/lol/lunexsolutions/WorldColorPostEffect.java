package lol.lunexsolutions;

import lol.lunexsolutions.module.WorldColor;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.lwjgl.system.MemoryStack;

public final class WorldColorPostEffect {
   private static final RenderPipeline k = RenderPipeline.builder(new Snippet[0])
      .withLocation(ZAsIdentifier("world_color"))
      .withVertexShader(ZAsIdentifier("post/fullscreen"))
      .withFragmentShader(ZAsIdentifier("post/world_color"))
      .withSampler("Source")
      .withUniform("Grade", class_10789.field_60031)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static final BloomFramebuffers v = new BloomFramebuffers();
   private static GpuBuffer d;
   private static double I = -100.0;
   private static int q;
   private static int u = -1;
   private static boolean K;

   public static void EmptyActionMarker(int arg0) {
      I = JDoubleOps.RDoubleOps();
      q = arg0;
   }

   public static void AAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      WorldColor worldcolor = WorldColor.FAsWorldColor();
      if (class_310.field_1687 != null) {
         double d0 = Math.max(0.0, 1.0 - (JDoubleOps.RDoubleOps() - I) / 0.24);
         d0 *= d0;
         int i = worldcolor != null && worldcolor.isRuntimeActive() ? 1 : 0;
         if (i != 0 || d0 != 0.0) {
            if (u != BloomQuality.J) {
               Obf_5819aee9();
               K = false;
               u = BloomQuality.J;
            }

            if (!K) {
               long j = Obf_258fd3b6.RAsLong();

               try {
                  if (d == null) {
                     WorldLabelLayout.DAsVoid(k);
                     d = RenderSystem.getDevice().createBuffer(() -> "lunex WorldColor parameters", 136, 96L);
                     ClientLog.GenericVoidOps("Shader", "WorldColor shader loaded");
                  }

                  class_276 class_276 = class_310.method_1522();
                  FontPreset.ItemStackHelper(class_276.field_1482, class_276.field_1481, 1, BloomFramebuffers.Type_b.COLOR);
                  BloomQuality.aAsVoid(WorldLabelLayout.u, class_276, v.f);
                  CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
                  MemoryStack memorystack = MemoryStack.stackPush();

                  try {
                     ByteBuffer bytebuffer = memorystack.malloc(96);
                     bytebuffer.putFloat(i != 0 ? worldcolor.s.getValue().floatValue() : 1.0F)
                        .putFloat(i != 0 ? worldcolor.Y.getValue().floatValue() : 1.0F)
                        .putFloat(i != 0 ? worldcolor.a.getValue().floatValue() : 0.0F)
                        .putFloat(i != 0 ? worldcolor.L.getValue().floatValue() : 1.0F);
                     NAsVoid(bytebuffer, i != 0 ? worldcolor.l.getValue() : -1, i != 0 ? worldcolor.o.getValue().floatValue() : 0.0F);
                     NAsVoid(bytebuffer, i != 0 ? worldcolor.t.getValue() : -1, 0.0F);
                     NAsVoid(bytebuffer, i != 0 ? worldcolor.b.getValue() : -1, 0.0F);
                     NAsVoid(bytebuffer, q, (float)d0);
                     bytebuffer.putFloat(1.0F / class_276.field_1482).putFloat(1.0F / class_276.field_1481).putFloat(0.0F).putFloat(0.0F);
                     bytebuffer.flip();
                     commandencoder.writeToBuffer(PetParticleEmitter.slice(), bytebuffer);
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

                  RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex WorldColor grade + impact", class_276.method_71639(), OptionalInt.empty());

                  try {
                     renderpass.setPipeline(k);
                     renderpass.setUniform("Grade", PetParticleEmitter.slice());
                     renderpass.bindTexture("Source", v.f.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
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
               } catch (RuntimeException runtimeexception) {
                  K = true;
                  Obf_5819aee9();
                  ClientLog.lAsVoid(
                     "WorldColor", "WorldPostRenderer stage=grade framebuffer=scene shader=post/world_color; disabled until reload", runtimeexception
                  );
               } finally {
                  Obf_258fd3b6.aAsVoid("WorldColor", j);
               }
            }
         }
      }
   }

   private static void NAsVoid(ByteBuffer arg0, int arg1, float arg2) {
      arg0.putFloat((arg1 >> 16 & 0xFF) / 255.0F).putFloat((arg1 >> 8 & 0xFF) / 255.0F).putFloat((arg1 & 0xFF) / 255.0F).putFloat(arg2);
   }

   public static void Obf_5819aee9() {
      FontPreset.close();
      if (d != null) {
         PetParticleEmitter.close();
         d = null;
      }
   }

   public static void fAsVoid() {
      I = -100.0;
      Obf_5819aee9();
   }

   private static class_2960 ZAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }
}

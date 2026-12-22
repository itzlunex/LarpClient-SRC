package lol.lunexsolutions;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import net.minecraft.class_10789;
import net.minecraft.class_2960;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryStack;

public final class LightmapTintEffect {
   private static RenderPipeline k;
   private static RenderPipeline j;
   private static GpuBuffer A;
   private static int O = -1;
   private static int R = -1;

   private LightmapTintEffect() {
   }

   public static RenderPipeline HAsRenderPipeline(RenderPipeline arg0, int arg1, float arg2) {
      if (!(arg2 <= 0.0F) && (arg1 & 16777215) != 16777215 && R != BloomQuality.J) {
         try {
            if (O != BloomQuality.J || k == null) {
               jAsVoid();
               RenderPipeline renderpipeline = WorldLabelLayout.GAsRenderPipeline_Builder(arg0)
                  .withLocation(class_2960.method_60655("lunexsolutions", "lightmap_tint"))
                  .withFragmentShader(class_2960.method_60655("lunexsolutions", "post/lightmap_tint"))
                  .withUniform("LunexLightTint", class_10789.field_60031)
                  .build();
               WorldLabelLayout.DAsVoid(renderpipeline);
               A = RenderSystem.getDevice().createBuffer(() -> "lunex complete lightmap tint", 136, 16L);
               k = renderpipeline;
               j = arg0;
               O = BloomQuality.J;
               ClientLog.XVoidOps("WorldColor", "Native lightmap tint ready; sky, block, ambient and night vision");
            }

            Vector3fc vector3fc = nAsVector3fc(new Vector3f(1.0F), arg1, arg2);
            MemoryStack memorystack = MemoryStack.stackPush();

            try {
               ByteBuffer bytebuffer = memorystack.malloc(16);
               bytebuffer.putFloat(vector3fc.x()).putFloat(vector3fc.y()).putFloat(vector3fc.z()).putFloat(0.0F).flip();
               RenderSystem.getDevice().createCommandEncoder().writeToBuffer(ModuleArmorHud.slice(), bytebuffer);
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

            return k;
         } catch (RuntimeException runtimeexception) {
            iAsVoid("prepare", runtimeexception);
            return arg0;
         }
      } else {
         return arg0;
      }
   }

   public static void LAsVoid(RenderPass arg0, RenderPipeline arg1) {
      if (arg1 == k && A != null) {
         try {
            arg0.setUniform("LunexLightTint", ModuleArmorHud.slice());
         } catch (RuntimeException runtimeexception) {
            RenderPipeline renderpipeline = j;
            iAsVoid("uniform binding", runtimeexception);
            if (renderpipeline != null) {
               arg0.setPipeline(renderpipeline);
            }
         }
      }
   }

   private static void iAsVoid(String arg0, RuntimeException arg1) {
      R = BloomQuality.J;

      try {
         jAsVoid();
      } catch (RuntimeException runtimeexception) {
         arg1.addSuppressed(runtimeexception);
      }

      ClientLog.lAsVoid("WorldColor", "Lightmap stage=" + arg0 + "; restored native lighting, retained settings; retry after resource reload", arg1);
   }

   public static void jAsVoid() {
      j = null;
      k = null;
      GpuBuffer gpubuffer = A;
      A = null;
      if (gpubuffer != null) {
         gpubuffer.close();
      }
   }

   public static Vector3fc nAsVector3fc(Vector3fc arg0, int arg1, float arg2) {
      if (!(arg2 <= 0.0F) && (arg1 & 16777215) != 16777215) {
         float f = Math.clamp(arg2, 0.0F, 1.0F);
         float f1 = 1.0F + ((arg1 >>> 16 & 0xFF) / 255.0F - 1.0F) * f;
         float f2 = 1.0F + ((arg1 >>> 8 & 0xFF) / 255.0F - 1.0F) * f;
         float f3 = 1.0F + ((arg1 & 0xFF) / 255.0F - 1.0F) * f;
         return PAsVector3fc(arg0, f1, f2, f3);
      } else {
         return arg0;
      }
   }

   private static Vector3fc PAsVector3fc(Vector3fc arg0, float arg1, float arg2, float arg3) {
      return new Vector3f(arg0.x() * arg1, arg0.y() * arg2, arg0.z() * arg3);
   }
}

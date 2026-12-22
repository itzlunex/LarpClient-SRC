package lol.lunexsolutions;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class SkyPalette implements AutoCloseable {
   public static final int N = 160;
   private GpuBuffer R;
   private GpuBuffer T;
   private GpuBuffer m;

   public static RenderPipeline QAsRenderPipeline(String arg0, String... arg1) {
      Builder builder = RenderPipeline.builder(new Snippet[0]).withUniform("SkyPalette", class_10789.field_60031);

      for (String s : arg1) {
         builder.withSampler(s);
      }

      Builder builder1 = builder.withLocation(class_2960.method_60655("lunexsolutions", "sky/" + arg0))
         .withVertexShader(class_2960.method_60655("lunexsolutions", arg0.startsWith("lunex/") ? "lunex/fullscreen" : "sky/dome"))
         .withFragmentShader(class_2960.method_60655("lunexsolutions", arg0.startsWith("lunex/") ? arg0 : "sky/" + arg0))
         .withVertexFormat(class_290.field_1592, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend();
      if (arg0.startsWith("lunex/")) {
         builder1.withBlend(BlendFunction.TRANSLUCENT);
      }

      if (!arg0.startsWith("lunex/")) {
         builder1.withUniform("DynamicTransforms", class_10789.field_60031).withUniform("Projection", class_10789.field_60031);
      }

      return builder1.build();
   }

   private void yAsVoid(boolean arg1) {
      if (!arg1 && this.R == null) {
         ClientLog.GenericVoidOps("Sky", "Sky renderer initialized: camera-centered cube, no depth writes");
         class_9799 class_9799 = net.minecraft.class_9799.method_72201(36 * class_290.field_1592.getVertexSize());

         try {
            class_287 class_287 = new class_287(class_9799, class_5596.field_27379, class_290.field_1592);
            float[][] afloat = new float[][]{
               {-1.0F, -1.0F, -1.0F},
               {1.0F, -1.0F, -1.0F},
               {1.0F, 1.0F, -1.0F},
               {-1.0F, 1.0F, -1.0F},
               {-1.0F, -1.0F, 1.0F},
               {1.0F, -1.0F, 1.0F},
               {1.0F, 1.0F, 1.0F},
               {-1.0F, 1.0F, 1.0F}
            };
            int[][] aint = new int[][]{{0, 1, 2, 3}, {5, 4, 7, 6}, {4, 0, 3, 7}, {1, 5, 6, 2}, {3, 2, 6, 7}, {4, 5, 1, 0}};
            int[] aint1 = new int[]{0, 1, 2, 0, 2, 3};

            for (int[] aint2 : aint) {
               for (int i : aint1) {
                  float[] afloat1 = afloat[aint2[i]];
                  class_287.method_22912(afloat1[0], afloat1[1], afloat1[2]);
               }
            }

            class_9801 class_9801 = class_287.method_60800();

            try {
               this.R = RenderSystem.getDevice().createBuffer(() -> "lunex sky cube", 32, class_9801.method_60818());
            } catch (Throwable throwable2) {
               if (class_9801 != null) {
                  try {
                     class_9801.close();
                  } catch (Throwable throwable1) {
                     throwable2.addSuppressed(throwable1);
                  }
               }

               throw throwable2;
            }

            if (class_9801 != null) {
               class_9801.close();
            }
         } catch (Throwable throwable3) {
            if (class_9799 != null) {
               try {
                  class_9799.close();
               } catch (Throwable throwable) {
                  throwable3.addSuppressed(throwable);
               }
            }

            throw throwable3;
         }

         if (class_9799 != null) {
            class_9799.close();
         }
      }

      if (this.m == null) {
         this.m = RenderSystem.getDevice().createBuffer(() -> "lunex sky uniforms", 136, 160L);
      }
   }

   public void dAsVoid(Component_BL arg1, SkyShaderEffect arg2, ByteBuffer arg3) {
      boolean flag = arg2.LAsRenderPipeline().getFragmentShader().method_12832().startsWith("lunex/");
      this.yAsVoid(flag);
      if (flag && this.T == null) {
         this.RenderKStage();
      }

      CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
      commandencoder.writeToBuffer(this.m.slice(), arg3);
      GpuBufferSlice gpubufferslice = flag
         ? null
         : RenderSystem.getDynamicUniforms().method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
      RenderPass renderpass = commandencoder.createRenderPass(
         () -> "lunex world sky", arg1.L.method_71639(), OptionalInt.empty(), arg1.L.method_71640(), OptionalDouble.empty()
      );

      try {
         renderpass.setPipeline(arg2.LAsRenderPipeline());
         if (!flag) {
            RenderSystem.bindDefaultUniforms(renderpass);
            renderpass.setUniform("DynamicTransforms", gpubufferslice);
         }

         renderpass.setUniform("SkyPalette", this.m.slice());
         arg2.bindTextures(renderpass);
         renderpass.setVertexBuffer(0, flag ? this.T : this.R);
         renderpass.draw(0, flag ? 3 : 36);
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

   private void RenderKStage() {
      class_9799 class_9799 = net.minecraft.class_9799.method_72201(3 * class_290.field_1592.getVertexSize());

      try {
         class_287 class_287 = new class_287(class_9799, class_5596.field_27379, class_290.field_1592);
         class_287.method_22912(-1.0F, -1.0F, 0.0F);
         class_287.method_22912(3.0F, -1.0F, 0.0F);
         class_287.method_22912(-1.0F, 3.0F, 0.0F);
         class_9801 class_9801 = class_287.method_60800();

         try {
            this.T = RenderSystem.getDevice().createBuffer(() -> "lunex full-screen sky", 32, class_9801.method_60818());
         } catch (Throwable throwable2) {
            if (class_9801 != null) {
               try {
                  class_9801.close();
               } catch (Throwable throwable1) {
                  throwable2.addSuppressed(throwable1);
               }
            }

            throw throwable2;
         }

         if (class_9801 != null) {
            class_9801.close();
         }
      } catch (Throwable throwable3) {
         if (class_9799 != null) {
            try {
               class_9799.close();
            } catch (Throwable throwable) {
               throwable3.addSuppressed(throwable);
            }
         }

         throw throwable3;
      }

      if (class_9799 != null) {
         class_9799.close();
      }

      ClientLog.GenericVoidOps("SkyShader", "Full-screen sky triangle initialized; one fragment per pixel, camera rays independent of native sky transforms");
   }

   @Override
   public void close() {
      if (this.R != null) {
         this.R.close();
         this.R = null;
      }

      if (this.T != null) {
         this.T.close();
         this.T = null;
      }

      if (this.m != null) {
         this.m.close();
         this.m = null;
      }
   }
}

package lol.lunexsolutions;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.util.OptionalInt;
import net.minecraft.class_1041;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11241;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_6367;
import org.joml.Matrix3x2f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class GuiAuroraRenderer {
   private static final RenderPipeline i = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("lunexsolutions", "gui_aurora"))
      .withVertexShader(class_2960.method_60655("lunexsolutions", "post/fullscreen"))
      .withFragmentShader(class_2960.method_60655("lunexsolutions", "gui/aurora"))
      .withUniform("AuroraParameters", class_10789.field_60031)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   public static final int E = 112;
   private static final long j = System.nanoTime();
   private static class_6367 R;
   private static GpuBuffer l;
   private static int C = -1;
   private static boolean y;
   private static long q;

   private GuiAuroraRenderer() {
   }

   public static boolean AAsBoolean(
      class_332 arg0, int arg1, int arg2, double arg3, int arg5, int arg6, boolean arg7, boolean arg8, GuiAuroraRenderer.Type_d arg9, double arg10
   ) {
      if (arg1 > 0 && arg2 > 0 && !(arg3 <= 0.0)) {
         if (C != BloomQuality.J) {
            gAsVoid();
            C = BloomQuality.J;
            y = false;
         }

         if (y) {
            return false;
         } else {
            try {
               class_1041 class_1041 = class_310.method_1551().method_22683();
               double d0 = Math.min(1.0, 640.0 / Math.max(1, class_1041.method_4489()));
               int i = Math.max(1, (int)Math.round(class_1041.method_4489() * d0));
               int j = Math.max(1, (int)Math.round(class_1041.method_4506() * d0));
               if (R == null || R.field_1482 != i || R.field_1481 != j) {
                  gAsVoid();
                  WorldLabelLayout.DAsVoid(GuiAuroraRenderer.i);
                  R = new class_6367("lunex ClickGUI aurora", i, j, false);
                  l = RenderSystem.getDevice().createBuffer(() -> "lunex aurora parameters", 136, 112L);
                  ClientLog.XVoidOps("GUI", "Aurora backdrop target {}x{}", i, j);
               }

               long k = System.nanoTime();
               if (q == 0L || k - q >= 33000000L) {
                  float f = arg8 ? (float)((k - j) / 1.0E9 % 20000.0) : 0.0F;
                  CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
                  MemoryStack memorystack = MemoryStack.stackPush();

                  try {
                     Std140Builder std140builder = Std140Builder.onStack(memorystack, 112);

                     for (Vector4f vector4f : tAsVector4fArray(i, j, f, arg5, arg6, arg7, arg9, arg10)) {
                        std140builder.putVec4(vector4f);
                     }

                     commandencoder.writeToBuffer(JumpFX.slice(), std140builder.get());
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

                  RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex ClickGUI aurora", R.method_71639(), OptionalInt.empty());

                  try {
                     renderpass.setPipeline(GuiAuroraRenderer.i);
                     renderpass.setUniform("AuroraParameters", JumpFX.slice());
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

                  q = k;
               }

               arg0.field_59826
                  .method_70919(
                     new class_11241(
                        class_10799.field_56883,
                        class_11231.method_70900(R.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)),
                        new Matrix3x2f(arg0.method_51448()),
                        0,
                        0,
                        arg1,
                        arg2,
                        0.0F,
                        1.0F,
                        1.0F,
                        0.0F,
                        Obf_fb0f88b2.Obf_fb0f88b2(-1, arg3),
                        arg0.field_44659.method_70863()
                     )
                  );
               return true;
            } catch (RuntimeException runtimeexception) {
               y = true;
               gAsVoid();
               ClientLog.lAsVoid("GUI", arg9 + " backdrop unavailable; using the plain dim until resource reload", runtimeexception);
               return false;
            }
         }
      } else {
         return true;
      }
   }

   public static Vector4f[] QAsVector4fArray(int arg0, int arg1, float arg2, int arg3, int arg4, boolean arg5) {
      return tAsVector4fArray(arg0, arg1, arg2, arg3, arg4, arg5, GuiAuroraRenderer.Type_d.AURORA, 0.55);
   }

   public static Vector4f[] tAsVector4fArray(int arg0, int arg1, float arg2, int arg3, int arg4, boolean arg5, GuiAuroraRenderer.Type_d arg6, double arg7) {
      float f = (float)Math.clamp(arg7, 0.0, 1.0) * (arg5 ? 0.73F : 1.0F);
      int i = Obf_fb0f88b2.xAsInt(arg3, arg4, 0.5);
      int j = Obf_fb0f88b2.xAsInt(arg3, -1, 0.35);
      float f1 = (float)Math.clamp(Math.max(kAsDouble(arg3), kAsDouble(arg4)) / 0.5, 0.0, 1.0);
      float f2 = arg5 ? 0.12F + 0.14F * f1 : 0.14F + 0.18F * f1;
      return new Vector4f[]{
         new Vector4f(arg0, arg1, arg2, 0.0F),
         xAsVector4f(arg3, 0.95F),
         xAsVector4f(arg4, 0.85F),
         xAsVector4f(i, 0.7F),
         xAsVector4f(j, 0.55F),
         arg5 ? new Vector4f(0.086F, 0.086F, 0.1F, f) : new Vector4f(0.03F, 0.03F, 0.04F, f),
         new Vector4f(f2, 0.6F, arg6.ordinal(), 0.0F)
      };
   }

   static double kAsDouble(int arg0) {
      int i = arg0 >> 16 & 0xFF;
      int j = arg0 >> 8 & 0xFF;
      int k = arg0 & 0xFF;
      return (Math.max(i, Math.max(j, k)) - Math.min(i, Math.min(j, k))) / 255.0;
   }

   private static Vector4f xAsVector4f(int arg0, float arg1) {
      return new Vector4f((arg0 >> 16 & 0xFF) / 255.0F, (arg0 >> 8 & 0xFF) / 255.0F, (arg0 & 0xFF) / 255.0F, arg1);
   }

   public static void gAsVoid() {
      if (R != null) {
         R.method_1238();
         R = null;
      }

      if (l != null) {
         JumpFX.close();
         l = null;
      }

      q = 0L;
   }

   public static enum Type_d {
      AURORA,
      NEBULA,
      WAVES;
   }
}

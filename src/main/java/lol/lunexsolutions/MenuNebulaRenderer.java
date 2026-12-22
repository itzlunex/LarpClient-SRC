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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.EnumMap;
import java.util.Map;
import java.util.OptionalInt;
import java.util.Random;
import net.minecraft.class_1011;
import net.minecraft.class_1041;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11241;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_332;
import net.minecraft.class_6367;
import org.joml.Matrix3x2f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class MenuNebulaRenderer {
   private static final RenderPipeline X = RenderPipeline.builder(new Snippet[0])
      .withLocation(class_2960.method_60655("lunexsolutions", "menu_nebula"))
      .withVertexShader(class_2960.method_60655("lunexsolutions", "post/fullscreen"))
      .withFragmentShader(class_2960.method_60655("lunexsolutions", "menu/nebula"))
      .withUniform("MenuParameters", class_10789.field_60031)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static final long t = System.nanoTime();
   private static final double[][] S = new double[140][4];
   private static class_6367 l;
   private static GpuBuffer w;
   private static int g = -1;
   private static boolean E;
   private static long G;
   private static float i;
   private static float n;
   private static final Map<NEBULA, Boolean> u;
   private static int P;
   private static NEBULA J;
   private static NEBULA z;
   private static final W2 V;
   private static final SVoid4Ops r;

   private MenuNebulaRenderer() {
   }

   public static void ChunkRegionHelper(class_332 arg0, int arg1, int arg2, boolean arg3) {
      iAsVoid(arg0, arg1, arg2, arg3 ? 0.8 : 1.0, true);
   }

   private static void iAsVoid(class_332 arg0, int arg1, int arg2, double arg3, boolean arg5) {
      if (arg1 > 0 && arg2 > 0) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         double d0 = arg5 ? (System.nanoTime() - t) / 1.0E9 : 0.0;
         if (g != BloomQuality.J) {
            yAsVoid();
            g = BloomQuality.J;
            E = false;
         }

         byte AuraEffectDispatcher = 0;
         if (!E) {
            try {
               class_1041 class_1041 = class_310.method_22683();
               int wPx = class_1041.method_4489();
               int hPx = class_1041.method_4506();
               double PDoubleOps = Math.min(1.0, 900.0 / Math.max(1, wPx));
               int k = Math.max(1, (int)Math.round(wPx * PDoubleOps));
               int hScaled = Math.max(1, (int)Math.round(hPx * PDoubleOps));
               if (l == null || l.field_1482 != k || l.field_1481 != hScaled) {
                  yAsVoid();
                  WorldLabelLayout.DAsVoid(X);
                  l = new class_6367("lunex website nebula", k, hScaled, false);
                  w = RenderSystem.getDevice().createBuffer(() -> "lunex menu parameters", 136, 32L);
               }

               long i1 = System.nanoTime();
               if (G == 0L || i1 - G >= 33000000L) {
                  float f = arg5 ? (float)(class_310.field_1729.method_1603() / Math.max(1, class_1041.method_4480()) - 0.5) : 0.0F;
                  float f1 = arg5 ? (float)(0.5 - class_310.field_1729.method_1604() / Math.max(1, class_1041.method_4507())) : 0.0F;
                  if (arg5) {
                     i = i + (f - i) * 0.025F;
                     n = n + (f1 - n) * 0.025F;
                  } else {
                     n = 0.0F;
                     i = 0.0F;
                  }

                  CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
                  MemoryStack memorystack = MemoryStack.stackPush();

                  try {
                     ByteBuffer bytebuffer = Std140Builder.onStack(memorystack, 32)
                        .putVec4(new Vector4f(k, hScaled, (float)d0, 0.0F))
                        .putVec4(new Vector4f(i, n, 0.0F, 0.0F))
                        .get();
                     commandencoder.writeToBuffer(StartupPresentation.slice(), bytebuffer);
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

                  RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex menu nebula", JumpFX.method_71639(), OptionalInt.empty());

                  try {
                     renderpass.setPipeline(X);
                     renderpass.setUniform("MenuParameters", StartupPresentation.slice());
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

                  G = i1;
               }

               arg0.field_59826
                  .method_70919(
                     new class_11241(
                        class_10799.field_56883,
                        class_11231.method_70900(JumpFX.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR)),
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
                        null
                     )
                  );
               AuraEffectDispatcher = 1;
            } catch (RuntimeException runtimeexception) {
               E = true;
               yAsVoid();
               ClientLog.lAsVoid("Menu", "Nebula unavailable; using dark blue fallback until resource reload", runtimeexception);
            }
         }

         if (AuraEffectDispatcher == 0) {
            GuiTextureDrawing.mAsVoid(arg0, 0, 0, arg1, arg2, Obf_fb0f88b2.Obf_fb0f88b2(-16116958, arg3), Obf_fb0f88b2.Obf_fb0f88b2(-16118252, arg3));
         }

         double d2 = Math.max(1, class_310.method_22683().method_4495());
         int j1 = Math.min(140, Math.max(1, (int)Math.round(arg1 * arg2 * d2 * d2 / 10000.0)));

         for (int k1 = 0; k1 < j1; k1++) {
            double[] adouble = S[k1];
            double d3 = (0.2 + (1.0 + Math.sin(d0 * 0.6 + adouble[3])) * 0.18) * 0.26;
            int l1 = Math.max(1, (int)Math.round(adouble[2] * 2.0 / d2));
            GuiTextureDrawing.EmptyActionMarker(arg0, (int)(adouble[0] * arg1), (int)(adouble[1] * arg2), l1, l1, Obf_fb0f88b2.Obf_fb0f88b2(-4201985, d3 * arg3));
         }
      }
   }

   public static double KAsDouble() {
      return r.VAsDouble();
   }

   public static double yAsDouble() {
      return r.mAsDouble();
   }

   public static void eAsVoid(class_332 arg0, int arg1, int arg2, NEBULA arg3, boolean arg4, boolean arg5) {
      if (!(class_310.method_1551().field_1755 instanceof MenuAtmospherePanel)) {
         MenuLogoAssets.gAsVoid(arg0, arg1, arg2);
         if (arg4) {
            GuiTextureDrawing.EmptyActionMarker(arg0, 0, 0, arg1, arg2, -2012607472);
         }
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_1041 class_1041 = class_310.method_22683();
         r.TextStyleHelper(
            class_310.field_1729.method_1603() / Math.max(1, class_1041.method_4480()) * 2.0 - 1.0,
            class_310.field_1729.method_1604() / Math.max(1, class_1041.method_4507()) * 2.0 - 1.0,
            System.nanoTime(),
            arg5
         );
         if (J != arg3) {
            z = J;
            J = arg3;
            FontPreset.aAsVoid(z != null && arg5 ? 0.0 : 1.0);
         }

         double d0 = arg5 ? FontPreset.bAsDouble(1.0, 260) : 1.0;
         if (d0 < 0.999 && z != null) {
            ChunkRegionHelper(arg0, z, 0, 0, arg1, arg2, 1.0, arg5);
         }

         ChunkRegionHelper(arg0, arg3, 0, 0, arg1, arg2, d0, arg5);
         if (d0 >= 0.999) {
            z = null;
         }

         if (arg4) {
            GuiTextureDrawing.EmptyActionMarker(arg0, 0, 0, arg1, arg2, -2012607472);
         }
      }
   }

   public static void ChunkRegionHelper(class_332 arg0, NEBULA arg1, int arg2, int arg3, int arg4, int arg5, double arg6, boolean arg8) {
      if (arg4 > 0 && arg5 > 0 && !(arg6 <= 0.0)) {
         if (arg1 == NEBULA.NEBULA) {
            arg0.method_51448().pushMatrix();

            try {
               arg0.method_51448().translate(arg2, arg3);
               if (arg8) {
                  arg0.method_51448().translate((float)(arg4 * 0.0225 * (r.VAsDouble() - 1.0)), (float)(arg5 * 0.0225 * (r.mAsDouble() - 1.0)));
                  arg0.method_51448().scale(1.045F, 1.045F);
               }

               iAsVoid(arg0, arg4, arg5, arg6, LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Z);
            } finally {
               arg0.method_51448().popMatrix();
            }
         } else {
            if (P != BloomQuality.J) {
               P = BloomQuality.J;
               PetUniformBinder.clear();
            }

            class_2960 class_2960 = net.minecraft.class_2960.method_60655("lunexsolutions", "textures/menu/" + arg1.x + ".png");
            boolean flag = PetUniformBinder.computeIfAbsent(arg1, var2x -> {
               try {
                  class_3298 class_3298 = (class_3298)class_310.method_1551().method_1478().method_14486(class_2960).orElseThrow();

                  try (InputStream inputstream = class_3298.method_14482()) {
                     class_1011 class_1011 = net.minecraft.class_1011.method_4309(inputstream);

                     try {
                        if (class_1011.method_4307() != 1672 || class_1011.method_4323() != 941) {
                           throw new IOException("Wallpaper dimensions changed");
                        }
                     } catch (Throwable throwable1) {
                        if (class_1011 != null) {
                           try {
                              class_1011.close();
                           } catch (Throwable throwable) {
                              throwable1.addSuppressed(throwable);
                           }
                        }

                        throw throwable1;
                     }

                     if (class_1011 != null) {
                        class_1011.close();
                     }
                  }

                  return true;
               } catch (RuntimeException | IOException ioexception) {
                  ClientLog.oAsVoid("Menu", "Missing/invalid {} artwork; using nebula fallback: {}", arg1.O, ioexception.toString());
                  return false;
               }
            });
            if (!flag) {
               ChunkRegionHelper(arg0, NEBULA.NEBULA, arg2, arg3, arg4, arg5, arg6, arg8);
               return;
            } else {
               try {
                  ArtworkDimensions artworkdimensions = ArtworkDimensions.cover(
                     arg4, arg5, arg8 ? 1.045 : 1.0, arg8 ? r.VAsDouble() : 0.0, arg8 ? r.mAsDouble() : 0.0
                  );
                  arg0.method_25293(
                     class_10799.field_56883,
                     class_2960,
                     arg2,
                     arg3,
                     artworkdimensions.u(),
                     artworkdimensions.v(),
                     arg4,
                     arg5,
                     artworkdimensions.width(),
                     artworkdimensions.height(),
                     1672,
                     941,
                     Obf_fb0f88b2.Obf_fb0f88b2(-1, arg6)
                  );
               } catch (RuntimeException runtimeexception) {
                  PetUniformBinder.put(arg1, false);
                  ClientLog.lAsVoid("Menu", "Wallpaper unavailable; using nebula fallback until reload", runtimeexception);
                  ChunkRegionHelper(arg0, NEBULA.NEBULA, arg2, arg3, arg4, arg5, arg6, arg8);
               }

               return;
            }
         }
      }
   }

   public static void yAsVoid() {
      MenuLogoAssets.ZAsVoid();
      if (l != null) {
         JumpFX.method_1238();
         l = null;
      }

      if (w != null) {
         StartupPresentation.close();
         w = null;
      }

      G = 0L;
   }

   static {
      Random random = new Random(10842L);

      for (double[] adouble : S) {
         adouble[0] = random.nextDouble();
         adouble[1] = random.nextDouble();
         adouble[2] = 0.3 + random.nextDouble() * 0.8;
         adouble[3] = random.nextDouble() * 3.141592653589793 * 2.0;
      }

      u = new EnumMap<>(NEBULA.class);
      P = -1;
      V = new W2(1.0);
      r = new SVoid4Ops();
   }
}

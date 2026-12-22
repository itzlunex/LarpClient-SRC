package lol.lunexsolutions;

import lol.lunexsolutions.module.MotionBlur;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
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
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class MotionBlurEffect {
   static final float L = 0.033333335F;
   static final float x = 0.1F;
   static final float Z = 0.03F;
   static final float G = 60.0F;
   private static final RenderPipeline c = ZAsRenderPipeline("motion_blur", "motion_blur", true, true, false);
   private static final RenderPipeline a = ZAsRenderPipeline("motion_accumulate", "motion_accumulate", true, true, true);
   private static final RenderPipeline s = ZAsRenderPipeline("motion_present", "motion_present", false, false, false);
   private static final BloomFramebuffers p = new BloomFramebuffers();
   private static final BloomFramebuffers J = new BloomFramebuffers(BloomFramebuffers.Type_d.RGBA16_FLOAT);
   private static GpuBuffer O;
   private static int X = -1;
   private static int u;
   private static int j;
   private static int U;
   private static boolean o;
   private static boolean Q;
   private static boolean W;
   private static long t;
   private static float R;
   private static float w;
   private static float M;
   private static float k;

   public static void vAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      MotionBlur motionblur = MotionBlur.XAsMotionBlur();
      if (class_310.field_1687 != null && motionblur != null && motionblur.isRuntimeActive()) {
         if (X != BloomQuality.J) {
            QAsVoid();
            o = false;
            X = BloomQuality.J;
         }

         if (!o) {
            class_4184 class_4184 = class_310.field_1773.method_19418();
            long i = System.nanoTime();
            float f = W ? (float)(i - t) / 1.0E9F : 0.0F;
            float f1 = class_4184.method_19330();
            float f2 = class_4184.method_19329();
            int j = System.identityHashCode(class_310.field_1687) * 31 + System.identityHashCode(class_4184.method_19331());
            float f3 = class_3532.method_15393(f1 - R);
            float f4 = f2 - w;
            if (W && j == U && !(f <= 0.0F) && !(f > 0.25F) && !(Math.abs(f3) > 60.0F) && !(Math.abs(f4) > 60.0F)) {
               M = PAsFloat(M, f3 / f, f);
               k = PAsFloat(k, f4 / f, f);
            } else {
               k = 0.0F;
               M = 0.0F;
               Q = false;
            }

            W = true;
            U = j;
            t = i;
            R = f1;
            w = f2;
            float f5 = motionblur.h.getValue().floatValue();
            boolean flag = motionblur.n.getValue().equals("Classic");
            float f6 = f5 * 0.033333335F;
            if (flag) {
               p.close();
               Q = Q & J.f != null;
            } else {
               PetMaterialCache.close();
               Q = false;
               if (Math.max(Math.abs(M), Math.abs(k)) * f6 < 0.02F) {
                  return;
               }
            }

            long k = Obf_258fd3b6.RAsLong();
            String s = "resources";

            try {
               if (O == null) {
                  for (RenderPipeline renderpipeline : new RenderPipeline[]{c, a, MotionBlurEffect.s}) {
                     WorldLabelLayout.DAsVoid(renderpipeline);
                  }

                  O = RenderSystem.getDevice().createBuffer(() -> "lunex MotionBlur parameters", 136, 96L);
                  ClientLog.GenericVoidOps("MotionBlur", "Motion blur shaders loaded");
               }

               class_276 class_276 = class_310.method_1522();
               CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
               float f7 = (float)Math.tan(Math.toRadians(XVoidOps.pAsFloat()) / 2.0);
               MemoryStack memorystack = MemoryStack.stackPush();

               try {
                  ByteBuffer bytebuffer = memorystack.malloc(96);
                  bAsMatrix4f(f1, f2, f1 - M * f6, f2 - k * f6).get(bytebuffer);
                  bytebuffer.position(64);
                  bytebuffer.putFloat(f7 * class_276.field_1482 / Math.max(1, class_276.field_1481))
                     .putFloat(f7)
                     .putFloat(motionblur.o.getValue().floatValue() / 100.0F)
                     .putFloat(PAsInt(motionblur.G.getValue()));
                  bytebuffer.putFloat(1.0F / class_276.field_1482)
                     .putFloat(1.0F / class_276.field_1481)
                     .putFloat(Q ? LAsFloat(f, f5) : 0.0F)
                     .putFloat(Q ? 0.0F : 1.0F);
                  bytebuffer.flip();
                  commandencoder.writeToBuffer(O.slice(), bytebuffer);
               } catch (Throwable throwable7) {
                  if (memorystack != null) {
                     try {
                        memorystack.close();
                     } catch (Throwable throwable3) {
                        throwable7.addSuppressed(throwable3);
                     }
                  }

                  throw throwable7;
               }

               if (memorystack != null) {
                  memorystack.close();
               }

               class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
               class_12137 class_12137x = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
               if (flag) {
                  s = "accumulate";
                  if (class_276.field_1482 != u || class_276.field_1481 != j) {
                     Q = false;
                  }

                  PetMaterialCache.ItemStackHelper(class_276.field_1482, class_276.field_1481, 1, BloomFramebuffers.Type_b.BLUR);
                  u = class_276.field_1482;
                  j = class_276.field_1481;
                  RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex MotionBlur accumulate", J.y.method_71639(), OptionalInt.empty());

                  try {
                     renderpass.setPipeline(a);
                     renderpass.setUniform("MotionBlur", O.slice());
                     renderpass.bindTexture("Source", class_276.method_71639(), class_12137x);
                     renderpass.bindTexture("History", J.f.method_71639(), class_12137x);
                     renderpass.bindTexture("Depth", class_276.method_71640(), class_12137x);
                     renderpass.draw(0, 3);
                  } catch (Throwable throwable6) {
                     if (renderpass != null) {
                        try {
                           renderpass.close();
                        } catch (Throwable throwable2) {
                           throwable6.addSuppressed(throwable2);
                        }
                     }

                     throw throwable6;
                  }

                  if (renderpass != null) {
                     renderpass.close();
                  }

                  class_6367 class_6367 = J.y;
                  J.y = J.f;
                  J.f = class_6367;
                  Q = true;
                  s = "present";
                  RenderPass renderpass1 = commandencoder.createRenderPass(() -> "lunex MotionBlur present", class_276.method_71639(), OptionalInt.empty());

                  try {
                     renderpass1.setPipeline(MotionBlurEffect.s);
                     renderpass1.bindTexture("History", class_6367.method_71639(), class_12137x);
                     renderpass1.bindTexture("Depth", class_276.method_71640(), class_12137x);
                     renderpass1.draw(0, 3);
                  } catch (Throwable throwable5) {
                     if (renderpass1 != null) {
                        try {
                           renderpass1.close();
                        } catch (Throwable throwable1) {
                           throwable5.addSuppressed(throwable1);
                        }
                     }

                     throw throwable5;
                  }

                  if (renderpass1 != null) {
                     renderpass1.close();
                  }
               } else {
                  s = "streak";
                  p.ItemStackHelper(class_276.field_1482, class_276.field_1481, 1, BloomFramebuffers.Type_b.COLOR);
                  BloomQuality.aAsVoid(WorldLabelLayout.u, class_276, p.f);
                  RenderPass renderpass2 = commandencoder.createRenderPass(() -> "lunex MotionBlur streaks", class_276.method_71639(), OptionalInt.empty());

                  try {
                     renderpass2.setPipeline(c);
                     renderpass2.setUniform("MotionBlur", O.slice());
                     renderpass2.bindTexture("Source", p.f.method_71639(), class_12137);
                     renderpass2.bindTexture("Depth", class_276.method_71640(), class_12137x);
                     renderpass2.draw(0, 3);
                  } catch (Throwable throwable4) {
                     if (renderpass2 != null) {
                        try {
                           renderpass2.close();
                        } catch (Throwable throwable) {
                           throwable4.addSuppressed(throwable);
                        }
                     }

                     throw throwable4;
                  }

                  if (renderpass2 != null) {
                     renderpass2.close();
                  }
               }
            } catch (RuntimeException runtimeexception1) {
               o = true;

               try {
                  QAsVoid();
               } catch (RuntimeException runtimeexception) {
                  runtimeexception1.addSuppressed(runtimeexception);
               }

               ClientLog.lAsVoid(
                  "MotionBlur",
                  "MotionBlurRenderer stage=" + s + " mode=" + motionblur.n.getValue() + " framebuffer=scene; disabled until resource reload",
                  runtimeexception1
               );
            } finally {
               Obf_258fd3b6.aAsVoid("MotionBlur", k);
            }
         }
      } else {
         EmptyActionMarker();
      }
   }

   static float PAsFloat(float arg0, float arg1, float arg2) {
      return arg0 + (arg1 - arg0) * (1.0F - (float)Math.exp(-arg2 / 0.03F));
   }

   static float LAsFloat(float arg0, float arg1) {
      return (float)Math.exp(-arg0 / (arg1 * 0.1F));
   }

   static int PAsInt(String arg0) {
      return switch (arg0) {
         case "Low" -> 8;
         case "High" -> 20;
         default -> 12;
      };
   }

   static Matrix4f bAsMatrix4f(float arg0, float arg1, float arg2, float arg3) {
      return mAsMatrix4f(arg2, arg3).mul(mAsMatrix4f(arg0, arg1).transpose());
   }

   private static Matrix4f mAsMatrix4f(float arg0, float arg1) {
      return new Matrix4f().rotateX((float)Math.toRadians(arg1)).rotateY((float)Math.toRadians(arg0) + 3.1415927F);
   }

   private static void EmptyActionMarker() {
      Q = false;
      W = false;
      k = 0.0F;
      M = 0.0F;
   }

   public static void QAsVoid() {
      EmptyActionMarker();

      try {
         p.close();
         PetMaterialCache.close();
      } finally {
         if (O != null) {
            O.close();
            O = null;
         }
      }
   }

   private static RenderPipeline ZAsRenderPipeline(String arg0, String arg1, boolean arg2, boolean arg3, boolean arg4) {
      Builder builder = RenderPipeline.builder(new Snippet[0])
         .withLocation(LAsIdentifier(arg0))
         .withVertexShader(LAsIdentifier("post/fullscreen"))
         .withFragmentShader(LAsIdentifier("post/" + arg1))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false);
      if (arg2) {
         builder.withSampler("Source");
      }

      if (!arg1.equals("motion_blur")) {
         builder.withSampler("History");
      }

      builder.withSampler("Depth");
      if (arg3) {
         builder.withUniform("MotionBlur", class_10789.field_60031);
      }

      return builder.build();
   }

   private static class_2960 LAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   private MotionBlurEffect() {
   }
}

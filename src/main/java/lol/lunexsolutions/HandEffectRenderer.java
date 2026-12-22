package lol.lunexsolutions;

import lol.lunexsolutions.module.EchoHand;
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
import net.minecraft.class_6367;
import org.lwjgl.system.MemoryStack;

public final class HandEffectRenderer {
   private static final RenderPipeline f = mAsRenderPipeline("echo_hand", false);
   private static final RenderPipeline S = mAsRenderPipeline("echo_hand", true);
   private static final RenderPipeline v = mAsRenderPipeline("hand_flame", false);
   private static final RenderPipeline G = mAsRenderPipeline("hand_flame", true);
   private static class_6367 I;
   private static class_6367 d;
   private static class_6367 t;
   private static class_6367 F;
   private static GpuBuffer w;
   private static int o = -1;
   private static boolean V;
   private static boolean m;
   private static Object i;
   private static Object z;
   private static String b;
   private static double u;
   private static double W;
   private static double p;
   private static final HandEffectRenderer.Type_a E = new HandEffectRenderer.Type_a();

   private static RenderPipeline mAsRenderPipeline(String arg0, boolean arg1) {
      Builder builder = RenderPipeline.builder(new Snippet[0]);

      for (int i = 0; i < 5; i++) {
         builder.withSampler("Sampler" + i);
      }

      builder.withUniform("EchoParameters", class_10789.field_60031);
      if (arg1) {
         builder.withBlend(BlendFunction.LIGHTNING);
      }

      return builder.withLocation(eAsIdentifier("core/" + arg0 + (arg1 ? "_composite" : "_history")))
         .withVertexShader(eAsIdentifier("core/echo_hand"))
         .withFragmentShader(eAsIdentifier("core/" + arg0))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
   }

   public static boolean TAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      EchoHand echohand = EchoHand.OAsEchoHand();
      return echohand != null
         && echohand.isRuntimeActive()
         && class_310.field_1687 != null
         && class_310.field_1724 != null
         && class_310.field_1690.method_31044().method_31034()
         && !class_310.field_1690.field_1842
         && !class_310.field_1724.method_6113()
         && !class_310.field_1724.method_7325()
         && (echohand.oAsBoolean() || echohand.t.getValue())
         && (
            !echohand.oAsBoolean()
               || !echohand.D.getValue()
               || !class_310.field_1724.method_6047().method_7960()
               || !class_310.field_1724.method_6079().method_7960()
         );
   }

   public static void hAsVoid() {
      if (!TAsBoolean()) {
         RenderKStage();
      } else if (i != null && (i != class_310.method_1551().field_1687 || z != class_310.method_1551().field_1724)) {
         RenderKStage();
      }
   }

   public static boolean fAsBoolean() {
      if (o != BloomQuality.J) {
         RenderKStage();
         o = BloomQuality.J;
         V = false;
      }

      if (!TAsBoolean()) {
         RenderKStage();
         return false;
      } else if (V) {
         return false;
      } else {
         try {
            class_310 class_310 = net.minecraft.class_310.method_1551();
            EchoHand echohand = EchoHand.OAsEchoHand();
            class_276 class_276 = class_310.method_1522();
            if (RenderSystem.outputColorTextureOverride == null && RenderSystem.outputDepthTextureOverride == null) {
               int i = I != null
                     && I.field_1482 == class_276.field_1482
                     && I.field_1481 == class_276.field_1481
                     && HandEffectRenderer.i == class_310.field_1687
                     && z == class_310.field_1724
                     && echohand.L.getValue().equals(b)
                     && !(
                        FAsDouble(class_310.field_1724.method_23317(), class_310.field_1724.method_23318(), class_310.field_1724.method_23321(), u, W, p)
                           > 256.0
                     )
                  ? 0
                  : 1;
               if (i != 0) {
                  RenderKStage();
                  mAsVoid(class_276.field_1482, class_276.field_1481);
                  HandEffectRenderer.i = class_310.field_1687;
                  z = class_310.field_1724;
                  b = echohand.L.getValue();
               }

               u = class_310.field_1724.method_23317();
               W = class_310.field_1724.method_23318();
               p = class_310.field_1724.method_23321();
               if (!class_310.method_1493()) {
                  PetAnimationController.ChunkRegionHelper(
                     class_310.field_1724.method_36454(),
                     class_310.field_1724.method_36455(),
                     echohand.oAsBoolean() ? 1.0F : echohand.R.getValue().floatValue()
                  );
               }

               BloomQuality.aAsVoid(WorldLabelLayout.u, class_276, I);
               I.method_29329(class_276);
               m = true;
               return true;
            } else {
               RenderKStage();
               return false;
            }
         } catch (RuntimeException runtimeexception) {
            Obf_5819aee9("capture", runtimeexception);
            return false;
         }
      }
   }

   public static void cAsVoid() {
      if (m) {
         m = false;

         try {
            EchoHand echohand = EchoHand.OAsEchoHand();
            class_276 class_276 = class_310.method_1551().method_1522();
            BloomQuality.aAsVoid(WorldLabelLayout.u, class_276, d);
            PetParticleEmitter.method_29329(class_276);
            if (!class_310.method_1551().method_1493()) {
               GenericVoidOps(echohand.oAsBoolean() ? v : f, F, echohand, 0.0F);
               class_6367 class_6367 = t;
               t = F;
               F = class_6367;
            }

            GenericVoidOps(echohand.oAsBoolean() ? G : S, class_276, echohand, 1.0F);
         } catch (RuntimeException runtimeexception) {
            Obf_5819aee9("history/composite", runtimeexception);
         }
      }
   }

   public static void lAsVoid() {
      m = false;
      RenderKStage();
   }

   private static void mAsVoid(int arg0, int arg1) {
      try {
         WorldLabelLayout.DAsVoid(f);
         WorldLabelLayout.DAsVoid(S);
         WorldLabelLayout.DAsVoid(v);
         WorldLabelLayout.DAsVoid(G);
         I = new class_6367("lunex EchoHand before", arg0, arg1, true);
         d = new class_6367("lunex EchoHand after", arg0, arg1, true);
         t = new class_6367("lunex EchoHand history", arg0, arg1, false);
         F = new class_6367("lunex EchoHand next", arg0, arg1, false);
         w = RenderSystem.getDevice().createBuffer(() -> "lunex EchoHand material", 136, 96L);
         CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
         commandencoder.clearColorTexture(t.method_30277(), 0);
         commandencoder.clearColorTexture(F.method_30277(), 0);
         ClientLog.GenericVoidOps("EchoHand", "History initialized {}x{}; four targets, both hands/items", arg0, arg1);
      } catch (RuntimeException runtimeexception) {
         RenderKStage();
         throw runtimeexception;
      }
   }

   private static void GenericVoidOps(RenderPipeline arg0, class_276 arg1, EchoHand arg2, float arg3) {
      CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
      MemoryStack memorystack = MemoryStack.stackPush();

      try {
         ByteBuffer bytebuffer = memorystack.malloc(96);
         bytebuffer.putFloat(I.field_1482)
            .putFloat(I.field_1481)
            .putFloat((arg2.oAsBoolean() ? arg2.k : arg2.a).getValue().floatValue())
            .putFloat(arg2.K.getValue().floatValue());
         bytebuffer.putFloat(arg2.E.getValue().floatValue()).putFloat(arg2.R.getValue().floatValue()).putFloat(arg3).putFloat((float)JDoubleOps.RDoubleOps());
         bytebuffer.putFloat(E.z).putFloat(E.h).putFloat(arg2.U.getValue() ? 1.0F : 0.0F).putFloat(0.0F);
         int i = arg2.LAsInt();
         bytebuffer.putFloat((i >> 16 & 0xFF) / 255.0F).putFloat((i >> 8 & 0xFF) / 255.0F).putFloat((i & 0xFF) / 255.0F).putFloat((i >>> 24) / 255.0F);
         bytebuffer.putFloat(arg2.b.getValue().floatValue())
            .putFloat(arg2.B.getValue().floatValue())
            .putFloat(arg2.c.getValue().floatValue())
            .putFloat(arg2.r.getValue().floatValue());
         bytebuffer.putFloat(arg2.o.getValue().floatValue())
            .putFloat(arg2.y.getValue().floatValue())
            .putFloat(arg2.S.getValue().floatValue())
            .putFloat(0.0F)
            .flip();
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

      RenderPass renderpass = commandencoder.createRenderPass(() -> "lunex EchoHand history/composite", arg1.method_71639(), OptionalInt.empty());

      try {
         renderpass.setPipeline(arg0);
         renderpass.setUniform("EchoParameters", StartupPresentation.slice());
         class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         renderpass.bindTexture("Sampler0", PetParticleEmitter.method_71639(), class_12137);
         renderpass.bindTexture("Sampler1", I.method_71639(), class_12137);
         renderpass.bindTexture("Sampler2", t.method_71639(), class_12137);
         class_12137 class_12137x = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         renderpass.bindTexture("Sampler3", PetParticleEmitter.method_71640(), class_12137x);
         renderpass.bindTexture("Sampler4", I.method_71640(), class_12137x);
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

   private static void Obf_5819aee9(String arg0, RuntimeException arg1) {
      V = true;
      RenderKStage();
      ClientLog.lAsVoid("EchoHand", "stage=" + arg0 + "; history disabled until resource reload", arg1);
   }

   public static void RenderKStage() {
      class_6367[] aclass_6367 = new class_6367[]{I, d, t, F};
      F = null;
      t = null;
      d = null;
      I = null;
      GpuBuffer gpubuffer = w;
      w = null;
      m = false;
      z = null;
      i = null;
      b = null;
      PetAnimationController.DAsVoid();
      RuntimeException runtimeexception = null;

      for (class_6367 class_6367 : aclass_6367) {
         if (class_6367 != null) {
            try {
               class_6367.method_1238();
            } catch (RuntimeException runtimeexception2) {
               if (runtimeexception == null) {
                  runtimeexception = runtimeexception2;
               } else {
                  runtimeexception.addSuppressed(runtimeexception2);
               }
            }
         }
      }

      if (gpubuffer != null) {
         try {
            gpubuffer.close();
         } catch (RuntimeException runtimeexception1) {
            if (runtimeexception == null) {
               runtimeexception = runtimeexception1;
            } else {
               runtimeexception.addSuppressed(runtimeexception1);
            }
         }
      }

      if (runtimeexception != null) {
         ClientLog.lAsVoid("EchoHand", "stage=cleanup; attachments released", runtimeexception);
      }
   }

   public static double FAsDouble(double arg0, double arg2, double arg4, double arg6, double arg8, double arg10) {
      double d0 = arg0 - arg6;
      double PDoubleOps = arg2 - arg8;
      double d2 = arg4 - arg10;
      return d0 * d0 + PDoubleOps * PDoubleOps + d2 * d2;
   }

   private static class_2960 eAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   public static final class Type_a {
      public float z;
      public float h;
      private float N;
      private float U;
      private float R;
      private float H;
      private boolean q;

      public void ChunkRegionHelper(float arg1, float arg2, float arg3) {
         if (!this.q) {
            this.N = arg1;
            this.U = arg2;
            this.q = true;
         } else {
            float f = class_3532.method_15393(arg1 - this.N);
            float f1 = arg2 - this.U;
            this.N = arg1;
            this.U = arg2;
            float f2 = class_3532.method_15363(f * 0.002F * arg3, -0.065F, 0.065F);
            float f3 = class_3532.method_15363(-f1 * 0.002F * arg3, -0.065F, 0.065F);
            this.R = (this.R + (f2 - this.z) * 0.18F) * 0.74F;
            this.H = (this.H + (f3 - this.h) * 0.18F) * 0.74F;
            this.z = class_3532.method_15363((this.z + this.R) * 0.92F, -0.075F, 0.075F);
            this.h = class_3532.method_15363((this.h + this.H) * 0.92F, -0.075F, 0.075F);
         }
      }

      public void DAsVoid() {
         this.q = false;
         this.z = this.h = this.N = this.U = this.R = this.H = 0.0F;
      }
   }
}

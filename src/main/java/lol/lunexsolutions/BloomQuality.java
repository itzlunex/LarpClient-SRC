package lol.lunexsolutions;

import lol.lunexsolutions.module.Chams;
import lol.lunexsolutions.module.KillFX;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.class_276;
import net.minecraft.class_310;
import org.lwjgl.system.MemoryStack;

public final class BloomQuality {
   public static BloomQuality.Type_w U = BloomQuality.Type_w.Medium;
   public static BloomQuality.Type_w v = BloomQuality.Type_w.Medium;
   private static final BloomFramebuffers L = new BloomFramebuffers();
   private static final BloomFramebuffers z = new BloomFramebuffers();
   private static final BloomFramebuffers l = new BloomFramebuffers();
   private static final BloomFramebuffers t = new BloomFramebuffers();
   private static boolean N;
   private static boolean m;
   private static long s;
   private static long M = -1L;
   public static int J;
   private static BloomQuality.Type_w i;
   private static BloomQuality.Type_w u;
   public static float h = 0.55F;
   public static float X = 1.0F;
   private static GpuBuffer S;
   private static boolean b;
   private static final List<int[]> g = new ArrayList<>();
   private static float H = 1.0F;
   private static int q;
   private static int c = 2;

   public static int bAsInt(BloomQuality.Type_w arg0) {
      if (arg0 == BloomQuality.Type_w.Off) {
         return 0;
      } else {
         int i = arg0.m * 2 + 1;
         if (arg0.ordinal() >= BloomQuality.Type_w.Medium.ordinal()) {
            i += BloomQuality.Type_w.Medium.m * 2 + 1;
         }

         if (arg0.ordinal() >= BloomQuality.Type_w.High.ordinal()) {
            i += arg0.m * 2 + 1;
         }

         return i;
      }
   }

   static int aAsInt(BloomQuality.Type_w arg0) {
      return arg0 == BloomQuality.Type_w.Off ? 0 : (arg0.ordinal() >= BloomQuality.Type_w.High.ordinal() ? 3 : (arg0 == BloomQuality.Type_w.Medium ? 2 : 1));
   }

   static float IAsFloat(float arg0, int arg1) {
      if (arg1 >= 1 && Float.isFinite(arg0) && !(arg0 < 0.0F)) {
         return arg0 / arg1;
      } else {
         throw new IllegalArgumentException("Invalid blur footprint");
      }
   }

   public static void AAsVoid() {
      b = false;
      PetOrbitPath.clear();
      iAsVoid(2);
   }

   public static void iAsVoid(int arg0) {
      c = Math.clamp((long)arg0, 0, 4);

      H = switch (c) {
         case 1 -> 0.6F;
         default -> 1.0F;
         case 3 -> 1.4F;
         case 4 -> 1.8F;
      };
      q = c >= 3 ? 1 : 0;
   }

   public static boolean cAsBoolean() {
      return v != BloomQuality.Type_w.Off && c > 0;
   }

   public static void nAsVoid() {
      if (c > 0) {
         b = true;
      }
   }

   public static void XVoidOps(int arg0, int arg1, int arg2, int arg3) {
      if (c > 0 && PetOrbitPath.size() < 32) {
         PetOrbitPath.add(new int[]{arg0, arg1, arg2, arg3});
      }
   }

   public static void iAsVoid() {
      RoundedShapePipeline.EAsVoid();
      HudSdfAtlas.ItemStackHelper();
      if (b) {
         PlayerActionHandler();
      } else {
         for (int[] aint : g) {
            PAsVoid(aint[0], aint[1], aint[2], aint[3]);
         }
      }
   }

   public static void ItemStackHelper() {
      s++;
      if (i != U) {
         JumpFX.close();
         JumpFX.close();
         t.close();
         ClientLog.GenericVoidOps("Bloom", "Quality changed: {}", U);
         i = U;
      }

      if (u != v) {
         if (v == BloomQuality.Type_w.Off) {
            z.close();
         }

         ClientLog.XVoidOps("Blur", "Quality: {}", v);
         u = v;
      }
   }

   private static void sAsVoid() {
      if (!m) {
         for (RenderPipeline renderpipeline : new RenderPipeline[]{WorldLabelLayout.c, WorldLabelLayout.B, WorldLabelLayout.u, WorldLabelLayout.N}) {
            WorldLabelLayout.DAsVoid(renderpipeline);
         }

         m = true;
         ClientLog.GenericVoidOps("Shader", "Post pipelines initialized");
      }
   }

   public static void aAsVoid(RenderPipeline arg0, class_276 arg1, class_276 arg2) {
      QuaternionDoubleMath(arg0, arg1, arg2, 1.0F);
   }

   private static void QuaternionDoubleMath(RenderPipeline arg0, class_276 arg1, class_276 arg2, float arg3) {
      int i = arg0 != WorldLabelLayout.u ? 1 : 0;
      if (i != 0) {
         if (S == null) {
            S = RenderSystem.getDevice().createBuffer(() -> "lunex post parameters", 136, 16L);
         }

         MemoryStack memorystack = MemoryStack.stackPush();

         try {
            ByteBuffer bytebuffer = memorystack.malloc(16);
            int j = Math.max(1, aAsInt(U));
            bytebuffer.putFloat(h / j).putFloat(arg3).putFloat(IAsFloat(arg3, arg2.field_1482)).putFloat(IAsFloat(arg3, arg2.field_1481)).flip();
            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(S.slice(), bytebuffer);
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
      }

      RenderPass renderpass = RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(() -> "lunex post " + arg0.getLocation(), arg2.method_71639(), OptionalInt.empty());

      try {
         renderpass.setPipeline(arg0);
         if (i != 0) {
            renderpass.setUniform("PostParameters", S.slice());
         }

         renderpass.bindTexture("Source", arg1.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
         renderpass.draw(0, 3);
         Obf_258fd3b6.ItemStackHelper("Post fullscreen draws", 1L);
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

   public static void ZAsVoid(class_276 arg0) {
      sAsVoid();
      aAsVoid(WorldLabelLayout.u, class_310.method_1551().method_1522(), arg0);
   }

   private static void gAsVoid(class_276 arg0, BloomFramebuffers arg1, BloomQuality.Type_w arg2) {
      dAsVoid(arg0, arg1, arg2, 1.0F);
   }

   private static void dAsVoid(class_276 arg0, BloomFramebuffers arg1, BloomQuality.Type_w arg2, float arg3) {
      EAsVoid(arg0, arg1, arg2, arg3, 0);
   }

   private static void EAsVoid(class_276 arg0, BloomFramebuffers arg1, BloomQuality.Type_w arg2, float arg3, int arg4) {
      QuaternionDoubleMath(WorldLabelLayout.c, arg0, arg1.f, arg3);
      QuaternionDoubleMath(WorldLabelLayout.B, arg1.f, arg1.y, arg3);

      for (int i = 1; i < arg2.m + arg4; i++) {
         QuaternionDoubleMath(WorldLabelLayout.c, arg1.y, arg1.f, arg3);
         QuaternionDoubleMath(WorldLabelLayout.B, arg1.f, arg1.y, arg3);
      }
   }

   public static class_276 rAsFramebuffer() {
      if (!N && U != BloomQuality.Type_w.Off) {
         try {
            sAsVoid();
            class_276 class_276 = class_310.method_1551().method_1522();
            JumpFX.PAsVoid(class_276.field_1482, class_276.field_1481, U.F, true);
            L.u.method_29329(class_276);
            RenderSystem.getDevice().createCommandEncoder().clearColorTexture(L.u.method_30277(), 0);
            return L.u;
         } catch (RuntimeException runtimeexception) {
            IAsVoid("Bloom", runtimeexception);
            return null;
         }
      } else {
         return null;
      }
   }

   public static void QAsVoid() {
      if (!N && U != BloomQuality.Type_w.Off && L.u != null) {
         long i = Obf_258fd3b6.RAsLong();

         try {
            dAsVoid(L.u, L, U, X);
            class_276 class_276 = class_310.method_1551().method_1522();
            aAsVoid(WorldLabelLayout.N, L.y, class_276);
            if (PetUniformBinder.ordinal() >= BloomQuality.Type_w.Medium.ordinal()) {
               JumpFX.PAsVoid(class_276.field_1482, class_276.field_1481, Math.max(4, U.F * 2), false);
               dAsVoid(L.y, l, BloomQuality.Type_w.Medium, X);
               aAsVoid(WorldLabelLayout.N, l.y, class_276);
            }

            if (PetUniformBinder.ordinal() >= BloomQuality.Type_w.High.ordinal()) {
               t.PAsVoid(class_276.field_1482, class_276.field_1481, Math.max(8, U.F * 4), false);
               dAsVoid(l.y, t, U, X);
               aAsVoid(WorldLabelLayout.N, t.y, class_276);
            }
         } catch (RuntimeException runtimeexception) {
            IAsVoid("Bloom", runtimeexception);
         } finally {
            Obf_258fd3b6.aAsVoid("Bloom", i);
         }
      }
   }

   private static boolean EAsBoolean() {
      if (N || v == BloomQuality.Type_w.Off) {
         return false;
      } else if (M == s) {
         return true;
      } else {
         long i = Obf_258fd3b6.RAsLong();

         boolean flag;
         try {
            sAsVoid();
            class_276 class_276 = class_310.method_1551().method_1522();
            z.PAsVoid(class_276.field_1482, class_276.field_1481, v.F, false);
            EAsVoid(class_276, z, v, H, q);
            M = s;
            return true;
         } catch (RuntimeException runtimeexception) {
            IAsVoid("Blur", runtimeexception);
            flag = false;
         } finally {
            Obf_258fd3b6.aAsVoid("Blur", i);
         }

         return flag;
      }
   }

   private static void PlayerActionHandler() {
      if (EAsBoolean()) {
         try {
            aAsVoid(WorldLabelLayout.u, z.y, class_310.method_1551().method_1522());
         } catch (RuntimeException runtimeexception) {
            IAsVoid("Blur", runtimeexception);
         }
      }
   }

   private static void PAsVoid(int arg0, int arg1, int arg2, int arg3) {
      if (EAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_276 class_276 = class_310.method_1522();
         int i = class_310.method_22683().method_4495();

         try {
            RenderPass renderpass = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> "lunex HUD blur region", class_276.method_71639(), OptionalInt.empty());

            try {
               renderpass.setPipeline(WorldLabelLayout.u);
               renderpass.bindTexture("Source", z.y.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
               renderpass.enableScissor(
                  Math.max(0, arg0 * i),
                  Math.max(0, class_276.field_1481 - (arg1 + arg3) * i),
                  Math.max(0, Math.min(arg2 * i, class_276.field_1482 - arg0 * i)),
                  Math.max(0, Math.min(arg3 * i, class_276.field_1481 - arg1 * i))
               );
               renderpass.draw(0, 3);
               Obf_258fd3b6.ItemStackHelper("Post fullscreen draws", 1L);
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
         } catch (RuntimeException runtimeexception) {
            IAsVoid("Blur", runtimeexception);
         }
      }
   }

   private static void IAsVoid(String arg0, RuntimeException arg1) {
      N = true;
      ClientLog.lAsVoid(arg0, "Post-processing disabled for this session; see shader/compiler diagnostics", arg1);
      rAsVoid();
   }

   public static void rAsVoid() {
      JumpFX.close();
      JumpFX.close();
      t.close();
      z.close();
      WorldColorPostEffect.Obf_5819aee9();
      MotionBlurEffect.QAsVoid();
      EntityHaloEffect.aAsVoid();
      HandChamsGate.lAsVoid();
      Chams chams = Chams.mAsChams();
      if (chams != null) {
         chams.jAsVoid();
      }

      CosmeticSubmissionHandler.XVoidOps();
      if (S != null) {
         S.close();
         S = null;
      }

      m = false;
      M = -1L;
   }

   public static void yAsVoid() {
      J++;
      RenderPerformanceStats.nAsVoid();
      SharedRenderEffects.EAsVoid("Scene resource cleanup", SceneRenderResources::QuaternionDoubleMath);
      SharedRenderEffects.EAsVoid("Refraction cleanup", RefractionPostEffect::EAsVoid);
      RoundedShapePipeline.qAsVoid();
      HudSdfAtlas.hAsVoid();
      SoftParticlePipeline.yAsVoid();
      SharedRenderEffects.H.rAsVoid();
      KillFX killfx = KillFX.aAsKillFX();
      if (killfx != null) {
         killfx.lAsVoid();
      }

      rAsVoid();
      N = false;
      ClientLog.GenericVoidOps("Shader", "Resources reloaded; post pipelines will be checked on next use");
   }

   public static enum Type_w {
      Off(0, 0),
      Low(4, 1),
      Medium(2, 1),
      High(2, 2),
      Ultra(1, 2);

      final int F;
      final int m;

      private Type_w(int arg3, int arg4) {
         this.F = arg3;
         this.m = arg4;
      }
   }
}

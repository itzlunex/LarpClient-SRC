package lol.lunexsolutions;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_310;

public final class SceneRenderResources {
   private static final GenericVoidOps s = new GenericVoidOps();
   private static GpuTexture M;
   private static GpuTexture j;
   private static GpuTextureView D;
   private static GpuTextureView U;
   private static GpuTexture J;
   private static GpuTexture f;
   private static GpuTexture c;
   private static GpuTextureView u;
   private static boolean d;
   private static boolean B;
   private static boolean y;
   private static boolean g;
   private static boolean W;
   private static boolean V;
   private static int R = -1;

   public static void gAsVoid() {
      if (R != BloomQuality.J) {
         R = BloomQuality.J;
         V = false;
         g = false;
         y = false;

         try {
            QuaternionDoubleMath();
         } catch (RuntimeException runtimeexception) {
            V = true;
            g = true;
            y = true;
            ClientLog.lAsVoid("Scene resources", "Generation cleanup failed; geometric materials retained until resource reload", runtimeexception);
         }
      }

      s.GenericVoidOps();
      W = false;
      B = false;
      d = false;
   }

   public static void xAsVoid() {
      if (!V) {
         try {
            GpuTexture gputexture = class_310.method_1551().method_1522().method_30278();
            if (gputexture == null) {
               return;
            }

            if (!jAsBoolean(c, gputexture)) {
               XVoidOps();
               c = PAsGpuTexture("lunex depth before translucent terrain", gputexture);
               u = RenderSystem.getDevice().createTextureView(c);
            }

            xAsVoid(gputexture, c);
            W = true;
            Obf_258fd3b6.ItemStackHelper("Scene depth copies", 1L);
         } catch (RuntimeException runtimeexception1) {
            V = true;

            try {
               XVoidOps();
            } catch (RuntimeException runtimeexception) {
               runtimeexception1.addSuppressed(runtimeexception);
            }

            ClientLog.lAsVoid(
               "Scene resources", "Depth before translucent terrain failed; local glow stays hidden behind glass until resource reload", runtimeexception1
            );
         }
      }
   }

   public static GpuTextureView oAsGpuTextureView() {
      return W ? u : null;
   }

   public static void cAsVoid() {
      s.PlayerActionHandler();
   }

   public static void Obf_5819aee9() {
      s.lAsVoid();
   }

   public static GpuTextureView gAsGpuTextureView() {
      d = true;
      if (y) {
         return null;
      } else {
         try {
            GpuTexture gputexture = class_310.method_1551().method_1522().method_30277();
            if (gputexture == null) {
               return null;
            } else {
               if (!jAsBoolean(M, gputexture)) {
                  HAsVoid();
                  M = PAsGpuTexture("lunex shared scene color", gputexture);
                  D = RenderSystem.getDevice().createTextureView(M);
                  s.PlayerActionHandler();
               }

               if (gputexture != J) {
                  J = gputexture;
                  s.PlayerActionHandler();
               }

               if (!s.vAsBoolean()) {
                  xAsVoid(gputexture, M);
                  s.QuaternionDoubleMath();
                  Obf_258fd3b6.ItemStackHelper("Scene color copies", 1L);
               }

               return D;
            }
         } catch (RuntimeException runtimeexception1) {
            y = true;

            try {
               HAsVoid();
            } catch (RuntimeException runtimeexception) {
               runtimeexception1.addSuppressed(runtimeexception);
            }

            ClientLog.lAsVoid("Scene resources", "Color capture failed; geometric materials retained until resource reload", runtimeexception1);
            return null;
         }
      }
   }

   public static GpuTextureView yAsGpuTextureView() {
      B = true;
      if (g) {
         return null;
      } else {
         try {
            GpuTexture gputexture = class_310.method_1551().method_1522().method_30278();
            if (gputexture == null) {
               return null;
            } else {
               if (!jAsBoolean(j, gputexture)) {
                  AAsVoid();
                  j = PAsGpuTexture("lunex shared scene depth", gputexture);
                  U = RenderSystem.getDevice().createTextureView(j);
                  s.lAsVoid();
               }

               if (gputexture != f) {
                  f = gputexture;
                  s.lAsVoid();
               }

               if (!s.BAsBoolean()) {
                  xAsVoid(gputexture, j);
                  s.RAsVoid();
                  Obf_258fd3b6.ItemStackHelper("Scene depth copies", 1L);
               }

               return U;
            }
         } catch (RuntimeException runtimeexception1) {
            g = true;

            try {
               AAsVoid();
            } catch (RuntimeException runtimeexception) {
               runtimeexception1.addSuppressed(runtimeexception);
            }

            ClientLog.lAsVoid("Scene resources", "Depth capture failed; hard-depth geometry retained until resource reload", runtimeexception1);
            return null;
         }
      }
   }

   private static boolean jAsBoolean(GpuTexture arg0, GpuTexture arg1) {
      return arg0 != null && arg0.getWidth(0) == arg1.getWidth(0) && arg0.getHeight(0) == arg1.getHeight(0) && arg0.getFormat() == arg1.getFormat();
   }

   private static GpuTexture PAsGpuTexture(String arg0, GpuTexture arg1) {
      GpuTexture gputexture = RenderSystem.getDevice()
         .createTexture(arg0, 5 | (arg1.getFormat().hasDepthAspect() ? 8 : 0), arg1.getFormat(), arg1.getWidth(0), arg1.getHeight(0), 1, 1);
      ClientLog.XVoidOps("Scene resources", "Allocated {} {}x{}, {} bytes before alignment", arg0, arg1.getWidth(0), arg1.getHeight(0), SAsLong(gputexture));
      return gputexture;
   }

   private static void xAsVoid(GpuTexture arg0, GpuTexture arg1) {
      if (arg0 == arg1) {
         throw new IllegalStateException("Scene capture aliases output");
      } else {
         RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(arg0, arg1, 0, 0, 0, 0, 0, arg0.getWidth(0), arg0.getHeight(0));
      }
   }

   private static long SAsLong(GpuTexture arg0) {
      return arg0 == null ? 0L : (long)arg0.getWidth(0) * arg0.getHeight(0) * arg0.getFormat().pixelSize();
   }

   public static long xAsLong() {
      return SAsLong(M) + SAsLong(j) + SAsLong(c);
   }

   public static void UAsVoid() {
      try {
         if (!d) {
            HAsVoid();
         }
      } finally {
         try {
            if (!B) {
               AAsVoid();
            }
         } finally {
            if (!W) {
               XVoidOps();
            }
         }
      }

      Obf_258fd3b6.Obf_5819aee9("Scene attachment bytes (estimate)", xAsLong());
   }

   private static void HAsVoid() {
      GpuTextureView gputextureview = D;
      GpuTexture gputexture = M;
      D = null;
      M = null;
      J = null;

      try {
         if (gputextureview != null) {
            gputextureview.close();
         }
      } finally {
         if (gputexture != null) {
            gputexture.close();
         }
      }

      s.PlayerActionHandler();
   }

   private static void AAsVoid() {
      GpuTextureView gputextureview = U;
      GpuTexture gputexture = j;
      U = null;
      j = null;
      f = null;

      try {
         if (gputextureview != null) {
            gputextureview.close();
         }
      } finally {
         if (gputexture != null) {
            gputexture.close();
         }
      }

      s.lAsVoid();
   }

   private static void XVoidOps() {
      GpuTextureView gputextureview = u;
      GpuTexture gputexture = c;
      u = null;
      c = null;
      W = false;

      try {
         if (gputextureview != null) {
            gputextureview.close();
         }
      } finally {
         if (gputexture != null) {
            gputexture.close();
         }
      }
   }

   public static void QuaternionDoubleMath() {
      try {
         HAsVoid();
      } finally {
         try {
            AAsVoid();
         } finally {
            XVoidOps();
            s.zAsVoid();
         }
      }
   }

   private SceneRenderResources() {
   }
}

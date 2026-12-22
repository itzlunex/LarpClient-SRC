package lol.lunexsolutions;

import com.mojang.blaze3d.textures.GpuTexture;
import java.util.Objects;
import net.minecraft.class_6367;

public final class BloomFramebuffers implements AutoCloseable {
   public class_6367 u;
   public class_6367 f;
   public class_6367 y;
   private final BloomFramebuffers.Type_n k;
   private final BloomFramebuffers.Type_d A;
   private BloomFramebuffers.Type_k q;

   private static class_6367 FAsSimpleFramebuffer(String arg0, int arg1, int arg2, boolean arg3, BloomFramebuffers.Type_d arg4) {
      return (class_6367)(arg4 == BloomFramebuffers.Type_d.RGBA16_FLOAT ? new Clas_6367Qc(arg0, arg1, arg2, arg3) : new class_6367(arg0, arg1, arg2, arg3));
   }

   public BloomFramebuffers() {
      this(BloomFramebuffers::FAsSimpleFramebuffer);
   }

   public BloomFramebuffers(BloomFramebuffers.Type_d arg1) {
      this(BloomFramebuffers::FAsSimpleFramebuffer, arg1);
   }

   BloomFramebuffers(BloomFramebuffers.Type_n arg1) {
      this(arg1, BloomFramebuffers.Type_d.RGBA8);
   }

   private BloomFramebuffers(BloomFramebuffers.Type_n arg1, BloomFramebuffers.Type_d arg2) {
      this.k = Objects.requireNonNull(arg1);
      this.A = Objects.requireNonNull(arg2);
   }

   public void PAsVoid(int arg1, int arg2, int arg3, boolean arg4) {
      this.ItemStackHelper(arg1, arg2, arg3, arg4 ? BloomFramebuffers.Type_b.MASK_AND_BLUR : BloomFramebuffers.Type_b.BLUR);
   }

   public void ItemStackHelper(int arg1, int arg2, int arg3, BloomFramebuffers.Type_b arg4) {
      BloomFramebuffers.Type_k bloomframebuffers$type_k = new BloomFramebuffers.Type_k(arg1, arg2, arg3, arg4);
      if (!bloomframebuffers$type_k.equals(this.q)) {
         this.close();

         try {
            if (arg4.V) {
               this.u = this.k.jAsSimpleFramebuffer("lunex glow mask", arg1, arg2, arg4 != BloomFramebuffers.Type_b.LOCAL_MASK, this.A);
            }

            if (arg4.j) {
               this.f = this.k
                  .jAsSimpleFramebuffer("lunex blur ping", bloomframebuffers$type_k.scaledWidth(), bloomframebuffers$type_k.scaledHeight(), false, this.A);
            }

            if (arg4.h) {
               this.y = this.k
                  .jAsSimpleFramebuffer("lunex blur pong", bloomframebuffers$type_k.scaledWidth(), bloomframebuffers$type_k.scaledHeight(), false, this.A);
            }

            this.q = bloomframebuffers$type_k;
         } catch (RuntimeException runtimeexception1) {
            try {
               this.close();
            } catch (RuntimeException runtimeexception) {
               runtimeexception1.addSuppressed(runtimeexception);
            }

            throw runtimeexception1;
         }

         ClientLog.XVoidOps("Render", "Framebuffers recreated {}x{}, scale=1/{}, mode={}", arg1, arg2, arg3, arg4);
      }
   }

   public long hAsLong() {
      long i = 0L;

      for (class_6367 class_6367 : new class_6367[]{this.u, this.f, this.y}) {
         if (class_6367 != null) {
            for (GpuTexture gputexture : new GpuTexture[]{class_6367.method_30277(), class_6367.method_30278()}) {
               if (gputexture != null) {
                  i += (long)gputexture.getWidth(0)
                     * gputexture.getHeight(0)
                     * (class_6367 instanceof Clas_6367Qc && gputexture == class_6367.method_30277() ? 8 : gputexture.getFormat().pixelSize());
               }
            }
         }
      }

      return i;
   }

   @Override
   public void close() {
      class_6367 class_6367 = this.u;
      class_6367 class_6367x = this.f;
      class_6367 class_6367xx = this.y;
      this.u = this.f = this.y = null;
      this.q = null;
      RuntimeException runtimeexception = null;

      for (class_6367 class_6367xxx : new class_6367[]{class_6367, class_6367x, class_6367xx}) {
         if (class_6367xxx != null) {
            try {
               class_6367xxx.method_1238();
            } catch (RuntimeException runtimeexception1) {
               if (runtimeexception == null) {
                  runtimeexception = runtimeexception1;
               } else {
                  runtimeexception.addSuppressed(runtimeexception1);
               }
            }
         }
      }

      if (runtimeexception != null) {
         throw runtimeexception;
      }
   }

   public static enum Type_b {
      COLOR(false, true, false),
      MASK(true, false, false),
      LOCAL_MASK(true, false, false),
      BLUR(false, true, true),
      MASK_AND_BLUR(true, true, true);

      final boolean V;
      final boolean j;
      final boolean h;

      private Type_b(boolean arg3, boolean arg4, boolean arg5) {
         this.V = arg3;
         this.j = arg4;
         this.h = arg5;
      }
   }

   public static enum Type_d {
      RGBA8,
      RGBA16_FLOAT;
   }

   public record Type_k(int width, int height, int divisor, BloomFramebuffers.Type_b mode) {
      public Type_k(int width, int height, int divisor, BloomFramebuffers.Type_b mode) {
         if (width >= 1 && height >= 1 && divisor >= 1 && mode != null) {
            this.width = width;
            this.height = height;
            this.divisor = divisor;
            this.mode = mode;
         } else {
            throw new IllegalArgumentException("Invalid framebuffer layout");
         }
      }

      public int scaledWidth() {
         return Math.max(1, this.width / this.divisor);
      }

      public int scaledHeight() {
         return Math.max(1, this.height / this.divisor);
      }

      public long colorBytes() {
         return (this.mode.V ? (long)this.width * this.height * 4L : 0L)
            + ((this.mode.j ? 1L : 0L) + (this.mode.h ? 1L : 0L)) * this.scaledWidth() * this.scaledHeight() * 4L;
      }
   }

   @FunctionalInterface
   interface Type_n {
      class_6367 jAsSimpleFramebuffer(String arg1, int arg2, int arg3, boolean arg4, BloomFramebuffers.Type_d arg5);
   }
}

package lol.lunexsolutions.module;

import java.util.Arrays;
import net.minecraft.class_3532;

public final class ModuleQuickDrop {
   private static final float[] T = new float[20];
   private static int k;
   private static long c = -1L;

   private ModuleQuickDrop() {
   }

   public static void ChunkRegionHelper() {
      long i = System.nanoTime();
      if (c != -1L) {
         float f = (float)(i - c) / 1.0E9F;
         T[k % T.length] = class_3532.method_15363(20.0F / f, 0.0F, 20.0F);
         k++;
      }

      c = i;
   }

   public static void EAsVoid() {
      Arrays.fill(T, 0.0F);
      k = 0;
      c = -1L;
   }

   public static float HAsFloat() {
      float f = 0.0F;
      float f1 = 0.0F;

      for (float f2 : T) {
         if (f2 > 0.0F) {
            f += f2;
            f1++;
         }
      }

      return class_3532.method_15363(f / f1, 0.0F, 20.0F);
   }

   public static float aAsFloat() {
      float f = HAsFloat();
      return Float.isFinite(f) && f > 0.0F ? f : 20.0F;
   }
}

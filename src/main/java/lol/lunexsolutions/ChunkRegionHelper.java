package lol.lunexsolutions;

import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import java.util.function.LongConsumer;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_4076;
import net.minecraft.class_8603;

public final class ChunkRegionHelper {
   public static void ChunkRegionHelper(LongSet arg0, class_2338 arg1, int arg2, int arg3, int arg4, LongConsumer arg5) {
      int i = class_4076.method_18675(arg1.method_10263());
      int j = class_4076.method_18675(arg1.method_10260());
      int k = Math.clamp((long)class_4076.method_18675(arg1.method_10264()), arg3, arg4);
      LongIterator longiterator = arg0.iterator();

      while (longiterator.hasNext()) {
         long l = longiterator.nextLong();
         int i1 = class_1923.method_8325(l);
         int j1 = class_1923.method_8332(l);
         if (class_8603.method_52357(i, j, arg2, i1, j1)) {
            arg5.accept(class_4076.method_18685(i1, k, j1));
         }
      }
   }

   private ChunkRegionHelper() {
   }
}

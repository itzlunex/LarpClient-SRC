package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.LongPredicate;
import net.minecraft.class_1923;
import net.minecraft.class_2338;

public final class IntTableOps {
   public static final int i = 625;
   public static final int Q = 4096;
   private static final byte[] t = new byte[2048];
   private final LinkedHashMap<Long, byte[][]> c = new LinkedHashMap<>();
   private final LinkedHashMap<Long, IntTableOps.Type_i> w = new LinkedHashMap<>();

   public void aAsVoid() {
      this.c.clear();
      this.w.clear();
   }

   public int IntTableOps() {
      return this.c.size();
   }

   public int RAsInt() {
      return this.w.size();
   }

   public boolean hAsBoolean(long arg1) {
      return this.c.containsKey(arg1);
   }

   public void TextStyleHelper(long arg1) {
      this.c.remove(arg1);
      this.w.values().removeIf(arg2 -> class_1923.method_8331(arg2.pos().method_10263() >> 4, arg2.pos().method_10260() >> 4) == arg1);
   }

   public void PAsVoid(LongPredicate arg1) {
      this.c.keySet().removeIf(var1xx -> !arg1.test(var1xx));
      this.w.values().removeIf(var1xx -> !arg1.test(class_1923.method_8331(var1xx.pos().method_10263() >> 4, var1xx.pos().method_10260() >> 4)));
   }

   public void ChunkRegionHelper(int arg1, int arg2, int arg3, BitSet arg4, BitSet arg5, List<byte[]> arg6, boolean arg7) {
      long i = class_1923.method_8331(arg1, arg2);
      if (arg7) {
         this.TextStyleHelper(i);
      }

      byte[][] abyte = this.c.computeIfAbsent(i, arg0 -> new byte[4][]);

      while (this.c.size() > 625) {
         this.TextStyleHelper(this.c.keySet().iterator().next());
      }

      int j = 0;

      for (int k = arg4.nextSetBit(0); k >= 0; k = arg4.nextSetBit(k + 1)) {
         byte[] abyte1 = j < arg6.size() ? arg6.get(j) : null;
         j++;
         int l = arg3 + k;
         if (l >= -4 && l < 0 && abyte1 != null && abyte1.length == 2048) {
            this.qAsVoid(abyte, arg1, arg2, l, abyte1, !arg7);
         }
      }

      for (int i1 = arg5.nextSetBit(0); i1 >= 0; i1 = arg5.nextSetBit(i1 + 1)) {
         int j1 = arg3 + i1;
         if (j1 >= -4 && j1 < 0) {
            this.qAsVoid(abyte, arg1, arg2, j1, t, !arg7);
         }
      }
   }

   private void qAsVoid(byte[][] arg1, int arg2, int arg3, int arg4, byte[] arg5, boolean arg6) {
      byte[] abyte = arg1[arg4 + 4];
      if (arg6 && abyte != null && !Arrays.equals(abyte, arg5)) {
         for (int i = 0; i < 4096; i++) {
            int j = (i & 1) * 4;
            int k = abyte[i >> 1] >> j & 15;
            int l = arg5[i >> 1] >> j & 15;
            if (k != l) {
               class_2338 class_2338 = new class_2338((arg2 << 4) + (i & 15), (arg4 << 4) + (i >> 8), (arg3 << 4) + (i >> 4 & 15));
               this.w.put(class_2338.method_10063(), new IntTableOps.Type_i(class_2338, k, l));
               if (this.w.size() > 4096) {
                  this.w.remove(this.w.keySet().iterator().next());
               }
            }
         }
      }

      arg1[arg4 + 4] = arg5 == t ? t : (byte[])arg5.clone();
   }

   public List<IntTableOps.Type_i> cAsList(int arg1) {
      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.w.values().iterator();

      while (arraylist.size() < arg1 && iterator.hasNext()) {
         arraylist.add((IntTableOps.Type_i)iterator.next());
         iterator.remove();
      }

      return List.copyOf(arraylist);
   }

   public record Type_i(class_2338 pos, int before, int after) {
   }
}

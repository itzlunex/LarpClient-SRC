package lol.lunexsolutions;

import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.LongPredicate;
import net.minecraft.class_1923;

public final class PetSparkleField {
   public static final int Q = -4;
   public static final int x = 8;
   public static final int Z = 625;
   private final Map<Long, byte[][]> v = new HashMap<>();
   private final Map<Long, BitSet> W = new HashMap<>();
   private final Set<Long> N = new HashSet<>();
   private static final byte[] H = new byte[2048];

   public void Obf_5819aee9() {
      this.v.clear();
      this.W.clear();
      this.N.clear();
   }

   public void GenericVoidOps(long arg1) {
      this.v.remove(arg1);
      this.W.remove(arg1);
      this.N.remove(arg1);
   }

   public void UAsVoid(LongPredicate arg1) {
      this.v.keySet().removeIf(var1xx -> !arg1.test(var1xx));
      this.W.keySet().retainAll(this.v.keySet());
      this.N.retainAll(this.v.keySet());
   }

   public int MAsInt() {
      return this.v.size();
   }

   public Set<Long> qAsSet() {
      Set set = Set.copyOf(this.N);
      this.N.clear();
      return set;
   }

   public void vAsVoid(int arg1, int arg2, int arg3, BitSet arg4, BitSet arg5, List<byte[]> arg6) {
      long i = class_1923.method_8331(arg1, arg2);
      if (this.v.containsKey(i) || this.v.size() < 625) {
         byte[][] abyte = this.v.computeIfAbsent(i, arg0 -> new byte[13][]);
         BitSet bitset = this.W.computeIfAbsent(i, arg0 -> new BitSet());
         byte AuraEffectDispatcher = 0;
         int j = 0;

         for (int k = arg4.nextSetBit(0); k >= 0; k = arg4.nextSetBit(k + 1)) {
            byte[] abyte1 = j < arg6.size() ? arg6.get(j) : null;
            j++;
            int l = arg3 + k;
            if (l >= -4 && l <= 8 && abyte1 != null && abyte1.length == 2048) {
               int i1 = l - -4;
               bitset.set(i1, UAsBoolean(abyte1));
               if (!Arrays.equals(abyte[i1], abyte1)) {
                  abyte[i1] = (byte[])abyte1.clone();
                  AuraEffectDispatcher = 1;
               }
            }
         }

         for (int j1 = arg5.nextSetBit(0); j1 >= 0; j1 = arg5.nextSetBit(j1 + 1)) {
            int k1 = arg3 + j1;
            if (k1 >= -4 && k1 <= 8) {
               int l1 = k1 - -4;
               bitset.clear(l1);
               if (abyte[l1] == null || !Arrays.equals(abyte[l1], H)) {
                  abyte[l1] = H;
                  AuraEffectDispatcher = 1;
               }
            }
         }

         if (AuraEffectDispatcher != 0) {
            this.N.add(i);
         }
      }
   }

   private static boolean UAsBoolean(byte[] arg0) {
      for (byte AuraEffectDispatcher : arg0) {
         if (RAsBoolean(AuraEffectDispatcher & 15) || RAsBoolean((AuraEffectDispatcher & 255) >> 4)) {
            return true;
         }
      }

      return false;
   }

   private static boolean RAsBoolean(int arg0) {
      return arg0 >= 3 && arg0 <= 5;
   }

   public boolean GAsBoolean(int arg1, int arg2, int arg3) {
      BitSet bitset = this.W.get(class_1923.method_8331(arg1, arg3));
      return bitset != null && arg2 >= -4 && arg2 <= 8 && bitset.get(arg2 - -4);
   }

   public int OAsInt(int arg1, int arg2, int arg3) {
      byte[][] abyte = this.v.get(class_1923.method_8331(arg1 >> 4, arg3 >> 4));
      int i = arg2 >> 4;
      if (abyte != null && i >= -4 && i <= 8 && abyte[i - -4] != null) {
         int j = (arg2 & 15) << 8 | (arg3 & 15) << 4 | arg1 & 15;
         int k = abyte[i - -4][j >> 1] & 255;
         return k >> (j & 1) * 4 & 15;
      } else {
         return -1;
      }
   }
}

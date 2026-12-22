package lol.lunexsolutions;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.LongPredicate;
import net.minecraft.class_1923;

public final class CandidateGroup {
   public static final int M = 8192;
   private final Map<Long, CandidateGroup.Type_n[]> z = new LinkedHashMap<>();
   private final Set<Long> P = new HashSet<>();
   private final Set<Long> I = new HashSet<>();
   private final Set<Long> a = new HashSet<>();
   private int x;
   private int S;

   public void VAsVoid() {
      this.z.clear();
      this.P.clear();
      this.I.clear();
      this.a.clear();
      this.x = 0;
   }

   public void EmptyActionMarker(long arg1) {
      this.z.remove(arg1);
      this.P.remove(arg1);
      this.I.remove(arg1);
      this.a.remove(arg1);
   }

   public static boolean wAsBoolean(CandidateGroup.Type_n[] arg0, int arg1, int arg2) {
      for (int i = 1; i <= Math.min(arg1, arg0.length - 1); i++) {
         int j = (arg2 + i - 1) * 16;
         int k = j + 15;
         if (k >= -64 && j <= 184 && k < 62 && arg0[i] == CandidateGroup.Type_n.ZEROED_PRESENT) {
            return true;
         }
      }

      return false;
   }

   public boolean oAsBoolean(int arg1, int arg2, int arg3, int arg4, BitSet arg5, BitSet arg6, List<CandidateGroup.Type_n> arg7) {
      if (arg3 > 0 && arg3 <= 256) {
         if (arg3 != this.x || arg4 != this.S) {
            this.VAsVoid();
            this.x = arg3;
            this.S = arg4;
         }

         long i = class_1923.method_8331(arg1, arg2);
         int j = !this.z.containsKey(i) && this.z.size() >= 8192 ? 1 : 0;
         if (j != 0) {
            this.EmptyActionMarker(this.z.keySet().iterator().next());
         }

         CandidateGroup.Type_n[] acandidategroup$type_n = this.z.computeIfAbsent(i, var1x -> {
            CandidateGroup.Type_n[] acandidategroup$type_n1 = new CandidateGroup.Type_n[this.x + 2];
            Arrays.fill(acandidategroup$type_n1, CandidateGroup.Type_n.UNKNOWN);
            return acandidategroup$type_n1;
         });
         int k = 0;

         for (int l = 0; l < acandidategroup$type_n.length; l++) {
            if (arg5 != null && arg5.get(l)) {
               acandidategroup$type_n[l] = k < arg7.size() ? arg7.get(k) : CandidateGroup.Type_n.UNKNOWN;
               k++;
            } else if (arg6 != null && arg6.get(l)) {
               acandidategroup$type_n[l] = CandidateGroup.Type_n.EMPTY_MASK;
            }
         }

         int i1 = wAsBoolean(acandidategroup$type_n, this.x, this.S) && this.P.add(i) ? 1 : 0;
         return i1 != 0 || j != 0;
      } else {
         return false;
      }
   }

   public Set<Long> xAsSet() {
      return Set.copyOf(this.P);
   }

   public Set<Long> jAsSet() {
      return Set.copyOf(this.a);
   }

   public int mAsInt() {
      return this.z.size();
   }

   public static CandidateGroup.Type_n eAsX0_Type_n(byte[] arg0) {
      if (arg0 != null && arg0.length == 2048) {
         byte AuraEffectDispatcher = 1;
         byte b1 = 1;

         for (byte RestoreWalkRig : arg0) {
            AuraEffectDispatcher = (byte)(AuraEffectDispatcher & (RestoreWalkRig == 0 ? 1 : 0));
            b1 = (byte)(b1 & (RestoreWalkRig == -1 ? 1 : 0));
            if (AuraEffectDispatcher == 0 && b1 == 0) {
               return CandidateGroup.Type_n.NORMAL;
            }
         }

         return AuraEffectDispatcher != 0 ? CandidateGroup.Type_n.ZEROED_PRESENT : CandidateGroup.Type_n.UNIFORM_MAX;
      } else {
         return CandidateGroup.Type_n.UNKNOWN;
      }
   }

   public static List<List<Long>> bAsList(Set<Long> arg0) {
      TreeSet treeset = new TreeSet<>(arg0);
      ArrayList arraylist = new ArrayList();

      while (!treeset.isEmpty()) {
         long i = (Long)treeset.iterator().next();
         treeset.remove(i);
         ArrayDeque arraydeque = new ArrayDeque();
         arraydeque.add(i);
         ArrayList arraylist1 = new ArrayList();

         while (!arraydeque.isEmpty()) {
            long j = (Long)arraydeque.removeFirst();
            arraylist1.add(j);
            class_1923 class_1923 = new class_1923(j);

            for (int k = -2; k <= 2; k++) {
               for (int l = -2; l <= 2; l++) {
                  if (k != 0 || l != 0) {
                     long i1 = class_1923.method_8331(class_1923.field_9181 + k, class_1923.field_9180 + l);
                     if (treeset.remove(i1)) {
                        arraydeque.addLast(i1);
                     }
                  }
               }
            }
         }

         arraylist.add(List.copyOf(arraylist1));
      }

      return List.copyOf(arraylist);
   }

   public static long JAsLong(List<Long> arg0, int arg1, int arg2) {
      if (arg0.isEmpty()) {
         throw new IllegalArgumentException("Empty candidate group");
      } else {
         return arg0.stream().min(Comparator.<Long>comparingDouble(var2xx -> {
            class_1923 class_1923 = new class_1923(var2xx);
            double d0 = (double)class_1923.field_9181 - arg1;
            double PDoubleOps = (double)class_1923.field_9180 - arg2;
            return d0 * d0 + PDoubleOps * PDoubleOps;
         }).thenComparingLong(Long::longValue)).orElseThrow();
      }
   }

   public List<Long> RAsList(int arg1, int arg2, int arg3) {
      ArrayList arraylist = new ArrayList();

      for (List list : bAsList(this.P)) {
         if (list.size() >= arg1) {
            boolean flag = list.stream().anyMatch(this.I::contains);
            this.I.addAll(list);
            if (!flag) {
               long i = JAsLong(list, arg2, arg3);
               if (this.a.add(i)) {
                  arraylist.add(i);
               }
            }
         }
      }

      return List.copyOf(arraylist);
   }

   public boolean TAsBoolean(LongPredicate arg1) {
      byte AuraEffectDispatcher = 0;

      for (long i : List.copyOf(this.z.keySet())) {
         if (!arg1.test(i)) {
            this.EmptyActionMarker(i);
            AuraEffectDispatcher = 1;
         }
      }

      return AuraEffectDispatcher != 0;
   }

   public static enum Type_n {
      UNKNOWN,
      EMPTY_MASK,
      ZEROED_PRESENT,
      UNIFORM_MAX,
      NORMAL;
   }
}

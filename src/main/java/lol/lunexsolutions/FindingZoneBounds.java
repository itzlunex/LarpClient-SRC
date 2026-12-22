package lol.lunexsolutions;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.class_1923;

public final class FindingZoneBounds {
   public static List<FindingZoneBounds.Type_c> HAsList(Set<Long> arg0, int arg1) {
      if (arg1 >= 0 && arg1 <= 4 && arg0.size() <= 1024) {
         TreeSet treeset = new TreeSet<>(arg0);
         ArrayList arraylist = new ArrayList();

         while (!treeset.isEmpty()) {
            HashSet hashset = new HashSet();
            ArrayDeque arraydeque = new ArrayDeque();
            long i = (Long)treeset.first();
            treeset.remove(i);
            arraydeque.add(i);
            double d0 = 0.0;
            double PDoubleOps = 0.0;

            while (!arraydeque.isEmpty()) {
               long j = (Long)arraydeque.removeFirst();
               hashset.add(j);
               class_1923 class_1923 = new class_1923(j);
               d0 += class_1923.method_8326() + 8.0;
               PDoubleOps += class_1923.method_8328() + 8.0;

               for (int k = -arg1; k <= arg1; k++) {
                  for (int l = -arg1; l <= arg1; l++) {
                     long i1 = class_1923.method_8331(class_1923.field_9181 + k, class_1923.field_9180 + l);
                     if (treeset.remove(i1)) {
                        arraydeque.addLast(i1);
                     }
                  }
               }
            }

            arraylist.add(new FindingZoneBounds.Type_c(Set.copyOf(hashset), d0 / hashset.size(), PDoubleOps / hashset.size()));
         }

         return List.copyOf(arraylist);
      } else {
         throw new IllegalArgumentException("Invalid finding zone bounds");
      }
   }

   private FindingZoneBounds() {
   }

   public record Type_c(Set<Long> members, double x, double z) {
   }
}

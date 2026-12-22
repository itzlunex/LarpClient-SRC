package lol.lunexsolutions.update;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

final class UpdateConsentKeys {
   private static final int[] SELECTION = new int[]{32, 257, 335};
   private final Set<Integer> held = new HashSet<>();

   void begin(IntPredicate arg1) {
      this.held.clear();

      for (int i : SELECTION) {
         if (arg1.test(i)) {
            this.held.add(i);
         }
      }
   }

   boolean press(int arg1) {
      for (int i : SELECTION) {
         if (arg1 == i) {
            return this.held.add(arg1);
         }
      }

      return true;
   }

   void release(int arg1) {
      this.held.remove(arg1);
   }

   void reconcile(IntPredicate arg1) {
      this.held.removeIf(var1xx -> !arg1.test(var1xx));
   }
}

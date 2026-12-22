package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;

public final class j {
   public static final int W = 24;
   public static final int v = 6;

   public static j.Type_u LAsJ_Type_u(int arg0, List<Integer> arg1) {
      int i = Math.max(1, arg0);
      int j = 0;
      int k = 0;
      ArrayList arraylist = new ArrayList();

      for (int l : arg1) {
         int i1 = Math.clamp((long)l, 1, i);
         if (j > 0 && j + i1 > i) {
            j = 0;
            k += 30;
         }

         arraylist.add(new j.Type_m(j, k, i1));
         j += i1 + 6;
      }

      return new j.Type_u(List.copyOf(arraylist), arraylist.isEmpty() ? 0 : k + 24);
   }

   private j() {
   }

   public record Type_m(int x, int y, int width) {
   }

   public record Type_u(List<j.Type_m> cells, int height) {
   }
}

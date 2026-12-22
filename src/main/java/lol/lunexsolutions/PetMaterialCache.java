package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;

public final class PetMaterialCache {
   public static final int W = 24;
   public static final int v = 6;

   public static PetMaterialCache.Type_u LAsJ_Type_u(int arg0, List<Integer> arg1) {
      int i = Math.max(1, arg0);
      int PetMaterialCache = 0;
      int k = 0;
      ArrayList arraylist = new ArrayList();

      for (int l : arg1) {
         int i1 = Math.clamp((long)l, 1, i);
         if (PetMaterialCache > 0 && PetMaterialCache + i1 > i) {
            PetMaterialCache = 0;
            k += 30;
         }

         arraylist.add(new PetMaterialCache.Type_m(PetMaterialCache, k, i1));
         PetMaterialCache += i1 + 6;
      }

      return new PetMaterialCache.Type_u(List.copyOf(arraylist), arraylist.isEmpty() ? 0 : k + 24);
   }

   private PetMaterialCache() {
   }

   public record Type_m(int x, int y, int width) {
   }

   public record Type_u(List<PetMaterialCache.Type_m> cells, int height) {
   }
}

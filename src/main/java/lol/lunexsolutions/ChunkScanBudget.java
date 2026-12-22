package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class ChunkScanBudget<C> {
   private C c;
   private int H;
   private int Z;
   private int U;
   private int f;
   private int n;
   private List<int[]> D = List.of();

   public void lAsVoid() {
      this.c = null;
      this.U = this.f = 0;
   }

   public void WAsVoid(int arg1, int arg2) {
      if (this.c != null && this.H == arg1 && this.Z == arg2) {
         this.c = null;
      }
   }

   public void sAsVoid(ChunkScanBudget.Type_v<C> arg1, int arg2, int arg3, int arg4, int arg5) {
      if (arg4 >= 1 && arg4 <= 12 && arg5 >= 1 && arg5 <= 8) {
         if (this.n != arg4) {
            ArrayList<int[]> arraylist = new ArrayList<>();

            for (int i = -arg4; i <= arg4; i++) {
               for (int j = -arg4; j <= arg4; j++) {
                  arraylist.add(new int[]{i, j});
               }
            }

            arraylist.sort(Comparator.comparingInt(arg0 -> arg0[0] * arg0[0] + arg0[1] * arg0[1]));
            this.D = List.copyOf(arraylist);
            this.n = arg4;
            this.f = 0;
         }

         int j1 = 0;
         int k1 = 0;
         int l1 = 0;
         int k = 2 * arg4 + 1;
         int l = k * k;
         if (this.c != null) {
            j1++;
            if (Math.abs((long)this.H - arg2) > arg4 || Math.abs((long)this.Z - arg3) > arg4 || arg1.loaded(this.H, this.Z) != this.c) {
               this.c = null;
            }
         }

         while (j1 < 16 && k1 < 64 && l1 < arg5) {
            if (this.c == null) {
               int i1 = this.f++ % l;
               this.f %= l;
               this.H = arg2 + this.D.get(i1)[0];
               this.Z = arg3 + this.D.get(i1)[1];
               j1++;
               if (!arg1.due(this.H, this.Z)) {
                  continue;
               }

               this.c = arg1.loaded(this.H, this.Z);
               if (this.c == null) {
                  continue;
               }

               this.U = 0;
               arg1.begin(this.c);
            }

            if (this.U >= arg1.sections(this.c)) {
               arg1.finish(this.H, this.Z);
               this.c = null;
            } else {
               int i2 = this.U++;
               k1++;
               if (arg1.candidate(this.c, i2)) {
                  l1++;
                  arg1.scan(this.c, i2);
               }
            }
         }
      } else {
         throw new IllegalArgumentException("Invalid chunk scan budget");
      }
   }

   public interface Type_v<C> {
      C loaded(int arg1, int arg2);

      boolean due(int arg1, int arg2);

      int sections(C arg1);

      boolean candidate(C arg1, int arg2);

      void begin();

      default void begin(C arg1) {
         this.begin();
      }

      void scan(C arg1, int arg2);

      void finish(int arg1, int arg2);
   }
}

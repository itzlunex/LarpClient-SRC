package lol.lunexsolutions;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public final class ShortcutTracker<T> {
   private final boolean[] B;
   private final boolean[] C;
   private final boolean[] n;
   private final LinkedHashSet<T> p = new LinkedHashSet<>();

   public ShortcutTracker(int arg1) {
      this.B = new boolean[arg1];
      this.C = new boolean[arg1];
      this.n = new boolean[arg1];
   }

   public void EmptyActionMarker(int arg1) {
      if (arg1 > 0 && arg1 < this.n.length) {
         this.n[arg1] = true;
      }
   }

   public void qAsVoid(int arg1) {
      if (arg1 > 0 && arg1 < this.n.length) {
         this.B[arg1] = true;
         this.n[arg1] = false;
      }
   }

   public void gAsVoid() {
      Arrays.fill(this.n, false);
   }

   public void xAsVoid() {
      this.p.clear();
      Arrays.fill(this.C, false);
   }

   public void DAsVoid(T arg1) {
      if (arg1 != null) {
         this.p.add(arg1);
      }
   }

   public void AAsVoid(T arg1, int arg2, boolean arg3) {
      if (arg2 > 0 && arg2 < this.C.length) {
         this.C[arg2] = arg3;
         if (this.n[arg2] || arg3 && !this.B[arg2]) {
            this.DAsVoid(arg1);
         }
      }
   }

   public List<T> BlockPosListUtils() {
      System.arraycopy(this.C, 0, this.B, 0, this.C.length);
      this.gAsVoid();
      return List.copyOf(this.p);
   }
}

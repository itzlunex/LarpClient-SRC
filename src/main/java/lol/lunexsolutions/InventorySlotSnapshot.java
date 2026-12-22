package lol.lunexsolutions;

public final class InventorySlotSnapshot {
   private final int[] p = new int[36];
   private final boolean[] D = new boolean[36];
   private long X = -1L;
   private long d = -1L;
   private long n;
   private int[] I;

   public InventorySlotSnapshot() {
      int i = 0;

      while (i < 36) {
         this.p[i] = i++;
      }
   }

   public int[] zAsIntArray(long arg1, long arg3) {
      if (this.I != null && arg1 == this.X && arg3 == this.d) {
         return this.I;
      } else {
         boolean[] aboolean = new boolean[36];
         boolean[] aboolean1 = new boolean[36];

         for (int i = 0; i < 36; i++) {
            aboolean[i] = (arg1 & 1L << i) != 0L;
            aboolean1[i] = (arg3 & 1L << i) != 0L;
         }

         this.kAsVoid(aboolean, aboolean1);
         this.X = arg1;
         this.d = arg3;
         this.I = this.yAsIntArray(aboolean1);
         this.n++;
         return this.I;
      }
   }

   public long NAsLong() {
      return this.n;
   }

   public void RAsVoid(int[] arg1) {
      if (arg1.length != 36) {
         throw new IllegalArgumentException("Expected 36 slots");
      } else {
         System.arraycopy(arg1, 0, this.p, 0, 36);
         this.I = null;
      }
   }

   public void kAsVoid(boolean[] arg1, boolean[] arg2) {
      this.I = null;
      if (arg1.length == 36 && arg2.length == 36) {
         boolean[] aboolean = new boolean[36];

         for (int i = 0; i < 36; i++) {
            int j = this.p[i];
            if (j >= 0 && !arg2[j] && !aboolean[j]) {
               aboolean[j] = true;
            } else {
               this.p[i] = -1;
               this.D[i] = false;
            }
         }

         for (int l = 0; l < 9; l++) {
            if (this.p[l] < 0) {
               for (int j1 = 9; j1 < 36; j1++) {
                  int k = this.p[j1];
                  if (k >= 0 && arg1[k] && !this.D[j1]) {
                     this.p[l] = k;
                     this.p[j1] = -1;
                     break;
                  }
               }
            }
         }

         for (int i1 = 0; i1 < 36; i1++) {
            if (!arg2[i1] && !aboolean[i1]) {
               int k1 = this.p[i1] < 0 ? i1 : this.IntegerHelper();
               if (k1 < 0) {
                  break;
               }

               this.p[k1] = i1;
               aboolean[i1] = true;
            }
         }
      } else {
         throw new IllegalArgumentException("Expected 36 slots");
      }
   }

   private int IntegerHelper() {
      for (int i = 0; i < 36; i++) {
         if (this.p[i] < 0) {
            return i;
         }
      }

      return -1;
   }

   public int[] yAsIntArray(boolean[] arg1) {
      int[] aint = (int[])this.p.clone();

      for (int i = 0; i < 36; i++) {
         if (aint[i] >= 0 && arg1[aint[i]]) {
            aint[i] = -1;
         }
      }

      return aint;
   }

   public void RenderKStage(int arg1, int arg2) {
      if (arg1 >= 0 && arg1 < 36 && arg2 >= 0 && arg2 < 36) {
         this.I = null;
         int i = this.p[arg1];
         byte AuraEffectDispatcher = 0;

         for (int j = 0; j < 36; j++) {
            if (j != arg1 && this.p[j] == arg2) {
               this.p[j] = i;
               this.D[j] = false;
               AuraEffectDispatcher = 1;
               break;
            }
         }

         this.p[arg1] = arg2;
         this.D[arg1] = true;
         if (AuraEffectDispatcher == 0 && i >= 0 && i != arg2) {
            int k = this.IntegerHelper();
            if (k >= 0) {
               this.p[k] = i;
               this.D[k] = false;
            }
         }
      }
   }

   public void NAsVoid(int arg1, int arg2) {
      this.I = null;

      for (int i = 0; i < 36; i++) {
         if (this.p[i] == arg1) {
            this.p[i] = arg2;
         } else if (this.p[i] == arg2) {
            this.p[i] = arg1;
         }
      }
   }
}

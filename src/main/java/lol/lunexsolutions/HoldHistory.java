package lol.lunexsolutions;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public final class HoldHistory {
   private final ArrayDeque<Runnable> S = new ArrayDeque<>();
   private final int E;
   private long Q;
   private boolean I;
   private boolean p;

   public HoldHistory(int arg1) {
      if (arg1 < 1) {
         throw new IllegalArgumentException("capacity");
      } else {
         this.E = arg1;
      }
   }

   public void JDoubleOps(long arg1, long arg3) {
      if (!this.I && !this.p && this.S.isEmpty() && arg3 >= 0L) {
         this.Q = arg1 + arg3;
         this.I = true;
      } else {
         throw new IllegalStateException("Invalid hold start");
      }
   }

   public boolean aAsBoolean(Runnable arg1) {
      if (this.I && !this.p && this.S.size() < this.E) {
         this.S.addLast(Objects.requireNonNull(arg1));
         return true;
      } else {
         return false;
      }
   }

   public boolean eAsBoolean(long arg1) {
      return this.I && arg1 - this.Q >= 0L;
   }

   public boolean UAsBoolean() {
      return this.I;
   }

   public boolean VAsBoolean() {
      return this.p;
   }

   public int NAsInt() {
      return this.S.size();
   }

   public void IAsVoid(BooleanSupplier arg1) {
      if (!this.p) {
         this.I = false;
         this.p = true;

         try {
            while (!this.S.isEmpty() && arg1.getAsBoolean()) {
               this.S.removeFirst().run();
            }
         } finally {
            this.S.clear();
            this.p = false;
            this.Q = 0L;
         }
      }
   }

   public void xAsVoid() {
      this.S.clear();
      this.I = false;
      this.Q = 0L;
   }
}

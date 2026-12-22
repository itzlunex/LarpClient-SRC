package lol.lunexsolutions;

import java.util.ArrayDeque;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public final class DurationHistory {
   private final ArrayDeque<DurationHistory.Type_p> r = new ArrayDeque<>();
   private final int K;
   private boolean s;

   public DurationHistory(int arg1) {
      if (arg1 < 1) {
         throw new IllegalArgumentException("capacity");
      } else {
         this.K = arg1;
      }
   }

   public boolean sAsBoolean(long arg1, long arg3, Runnable arg5) {
      if (arg3 < 0L) {
         throw new IllegalArgumentException("duration");
      } else if (!this.s && this.r.size() < this.K) {
         this.r.addLast(new DurationHistory.Type_p(arg1 + arg3, Objects.requireNonNull(arg5)));
         return true;
      } else {
         return false;
      }
   }

   public int yAsInt() {
      return this.r.size();
   }

   public boolean YAsBoolean() {
      return this.s;
   }

   public void gAsVoid() {
      this.r.clear();
   }

   public void zAsVoid(long arg1, boolean arg3, BooleanSupplier arg4) {
      if (!this.s) {
         this.s = true;

         try {
            while (!this.r.isEmpty() && arg4.getAsBoolean() && (arg3 || arg1 - this.r.peekFirst().deadline() >= 0L)) {
               this.r.removeFirst().action().run();
            }

            if (!arg4.getAsBoolean()) {
               this.r.clear();
            }
         } catch (Error | RuntimeException runtimeexception) {
            this.r.clear();
            throw runtimeexception;
         } finally {
            this.s = false;
         }
      }
   }

   private record Type_p(long deadline, Runnable action) {
   }
}

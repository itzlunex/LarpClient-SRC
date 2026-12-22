package lol.lunexsolutions;

public final class VoidPredicate3 {
   private VoidPredicate3.Type_q O;
   private VoidPredicate3.Type_b a;
   private int H;
   private int U;
   private int g;
   private boolean n;

   public boolean iAsBoolean(VoidPredicate3.Type_q arg1) {
      return this.O == arg1;
   }

   public void qAsVoid(VoidPredicate3.Type_q arg1, VoidPredicate3.Type_b arg2, int arg3) {
      if (this.O != null && (!this.a.current() || this.a.player() != arg2.player())) {
         this.ZAsVoid();
      }

      if (arg2.allowed() && arg3 >= 0) {
         if (this.O != null && this.O != arg1) {
            if (arg1 != VoidPredicate3.Type_q.GOLDEN_APPLE) {
               return;
            }

            this.ZAsVoid();
         }

         if (this.O != arg1) {
            if (!arg2.usingItem() && !arg2.manualUse() && arg2.usable(arg3)) {
               this.O = arg1;
               this.a = arg2;
               this.H = arg2.selected();
               this.U = arg3;
               this.g = arg2.tick();
               this.n = false;
               arg2.select(this.U);
               arg2.holdUse(true);
            }
         } else if (!this.a.manualUse() && this.a.selected() == this.U && this.a.usable(this.U)) {
            if (this.a.usingItem()) {
               this.n = true;
            } else if (this.n || this.a.tick() - this.g >= 8) {
               this.ZAsVoid();
               return;
            }

            this.a.holdUse(true);
         } else {
            this.ZAsVoid();
         }
      } else {
         this.TextStyleHelper(arg1);
      }
   }

   public void TextStyleHelper(VoidPredicate3.Type_q arg1) {
      if (this.O == arg1) {
         this.ZAsVoid();
      }
   }

   public void ZAsVoid() {
      VoidPredicate3.Type_b VoidPredicate3$type_b = this.a;
      int i = this.H;
      int j = this.U;
      this.O = null;
      this.a = null;
      this.n = false;
      if (VoidPredicate3$type_b != null) {
         try {
            VoidPredicate3$type_b.releaseUse();
         } finally {
            if (VoidPredicate3$type_b.current() && !VoidPredicate3$type_b.manualUse() && VoidPredicate3$type_b.selected() == j) {
               VoidPredicate3$type_b.select(i);
            }
         }
      }
   }

   public interface Type_b {
      Object player();

      int tick();

      boolean current();

      boolean allowed();

      int selected();

      void select(int arg1);

      boolean usable(int arg1);

      boolean usingItem();

      boolean manualUse();

      void holdUse(boolean arg1);

      void releaseUse();
   }

   public static enum Type_q {
      FOOD,
      GOLDEN_APPLE;
   }
}

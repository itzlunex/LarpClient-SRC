package lol.lunexsolutions;

public final class BooleanInvertedGate {
   private int f = -1;
   private int V = -1;

   public boolean qAsBoolean() {
      return this.V >= 0;
   }

   public boolean qAsBoolean(int arg1) {
      return this.qAsBoolean() && arg1 == this.V;
   }

   public void nAsVoid(int arg1, int arg2) {
      if (arg1 >= 0 && arg1 <= 8 && arg2 >= 0 && arg2 <= 8) {
         if (!this.qAsBoolean()) {
            this.f = arg1;
         }

         this.V = arg2;
      } else {
         throw new IllegalArgumentException("Hotbar slot");
      }
   }

   public int AAsInt(int arg1, boolean arg2) {
      int i = arg2 && arg1 == this.V && this.f != this.V ? this.f : -1;
      this.lAsVoid();
      return i;
   }

   public void lAsVoid() {
      this.f = this.V = -1;
   }
}

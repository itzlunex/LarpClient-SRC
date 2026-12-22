package lol.lunexsolutions;

public final class AnimationStateTracker {
   public static final int v = 240;
   private long r = -1L;
   private double B;
   private boolean t;
   private boolean L;
   private Aq.Type_x I = Aq.Type_x.REST;

   public Aq.Type_x AAsAq_Type_x() {
      return this.I;
   }

   public double YAsDouble() {
      return this.B;
   }

   public boolean LAsBoolean() {
      return this.L;
   }

   public Aq.Type_x XAsAq_Type_x(long arg1, boolean arg3, boolean arg4) {
      if (this.L) {
         return this.I;
      } else if (!arg4) {
         this.PlayerActionHandler();
         return this.I;
      } else {
         if (arg3 && this.t && this.r >= 0L && arg1 >= this.r && arg1 - this.r <= 500000000L) {
            this.B = this.B + (arg1 - this.r) / 1000000.0;
         }

         this.r = arg1;
         this.t = arg3;
         if (this.B >= 240.0) {
            this.PlayerActionHandler();
            return this.I;
         } else {
            if (arg3) {
               double d0 = W2.Type_e.BACK_OUT.zAsDouble(this.B / 240.0);
               this.I = new Aq.Type_x(0.965 + 0.035 * d0, 7.0 * (1.0 - d0));
            }

            return this.I;
         }
      }
   }

   public void PlayerActionHandler() {
      this.L = true;
      this.B = 240.0;
      this.I = Aq.Type_x.REST;
   }
}

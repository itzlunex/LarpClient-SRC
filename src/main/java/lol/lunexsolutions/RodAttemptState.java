package lol.lunexsolutions;

public final class RodAttemptState {
   private RodAttemptState.Type_o J = RodAttemptState.Type_o.IDLE;
   private boolean A;
   private boolean S;
   private boolean e;
   private long j;
   private long V;
   private long z;
   private int H;

   public RodAttemptState.Type_o QAsAn_Type_o() {
      return this.J;
   }

   public boolean yAsBoolean() {
      return this.J != RodAttemptState.Type_o.IDLE;
   }

   public void Obf_5819aee9(long arg1) {
      this.QuaternionDoubleMath();
      this.e = true;
      this.z = arg1 + 250000000L;
   }

   public boolean fAsBoolean(long arg1) {
      if (this.e && arg1 - this.z >= 0L) {
         this.e = false;
      }

      return !this.e;
   }

   public void kAsVoid(long arg1) {
      if (!this.yAsBoolean()) {
         this.A = true;
         this.j = arg1 + 250000000L;
      }
   }

   public boolean vAsBoolean(long arg1) {
      if (this.A && arg1 - this.j >= 0L) {
         this.A = false;
      }

      return this.A;
   }

   public void lAsVoid(long arg1, long arg3, boolean arg5) {
      if (this.yAsBoolean()) {
         throw new IllegalStateException("Rod attempt already active");
      } else {
         this.A = false;
         this.S = arg5;
         this.V = arg1 + arg3;
         this.H = 0;
         this.J = RodAttemptState.Type_o.SPAWN;
      }
   }

   public RodAttemptState.Type_a bAsAn_Type_a(long arg1, boolean arg3, boolean arg4, boolean arg5, boolean arg6, boolean arg7) {
      if (!this.yAsBoolean()) {
         return RodAttemptState.Type_a.WAIT;
      } else if (arg1 - this.V < 0L && ++this.H < 60) {
         if (this.J == RodAttemptState.Type_o.SPAWN) {
            if (!arg3) {
               return RodAttemptState.Type_a.WAIT;
            }

            this.J = RodAttemptState.Type_o.FLIGHT;
         }

         if (!arg3 || arg5) {
            return RodAttemptState.Type_a.RESTORE;
         } else if (this.J == RodAttemptState.Type_o.REMOVE) {
            return RodAttemptState.Type_a.WAIT;
         } else if (!arg4) {
            return !arg6 && !arg7 ? RodAttemptState.Type_a.WAIT : RodAttemptState.Type_a.RESTORE;
         } else if (!this.S) {
            return RodAttemptState.Type_a.RESTORE;
         } else {
            this.J = RodAttemptState.Type_o.REEL;
            return RodAttemptState.Type_a.REEL;
         }
      } else {
         return RodAttemptState.Type_a.RESTORE;
      }
   }

   public void aAsVoid() {
      if (this.J != RodAttemptState.Type_o.REEL) {
         throw new IllegalStateException("No confirmed rod hook");
      } else {
         this.J = RodAttemptState.Type_o.REMOVE;
      }
   }

   public void QuaternionDoubleMath() {
      this.J = RodAttemptState.Type_o.IDLE;
      this.A = false;
      this.e = false;
      this.H = 0;
   }

   public static enum Type_a {
      WAIT,
      RESTORE,
      REEL;
   }

   public static final class Type_g {
      private int l = -1;
      private int p;

      public void Obf_5819aee9(int arg1) {
         if (arg1 == this.l) {
            this.p = 0;
         } else if (++this.p >= 10) {
            this.l = -1;
            this.p = 0;
         }
      }

      public boolean gAsBoolean(int arg1) {
         return arg1 >= 0 && arg1 != this.l;
      }

      public void tAsVoid(int arg1) {
         this.l = arg1;
         this.p = 0;
      }

      public void oAsVoid() {
         this.l = -1;
         this.p = 0;
      }
   }

   public static enum Type_o {
      IDLE,
      SPAWN,
      FLIGHT,
      REEL,
      REMOVE;
   }
}

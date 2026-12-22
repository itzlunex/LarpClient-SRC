package lol.lunexsolutions;

public final class PearlCatchAttempt {
   public static final int q = 30;
   private PearlCatchAttempt.Type_w L = PearlCatchAttempt.Type_w.IDLE;
   private boolean X;
   private long O;
   private long P;
   private long W = -1L;

   public PearlCatchAttempt.Type_w jAsWc_Type_w() {
      return this.L;
   }

   public boolean kAsBoolean() {
      return this.L != PearlCatchAttempt.Type_w.IDLE;
   }

   public boolean xAsBoolean() {
      if (this.kAsBoolean()) {
         return false;
      } else {
         this.X = true;
         return true;
      }
   }

   public boolean HAsBoolean() {
      boolean flag = this.X;
      this.X = false;
      return flag;
   }

   public void vAsVoid(long arg1) {
      if (this.W < 0L) {
         this.W = arg1;
      }
   }

   public boolean lAsBoolean() {
      return this.W >= 0L;
   }

   public boolean uAsBoolean(long arg1) {
      return this.W >= 0L && arg1 - this.W > 30L;
   }

   public void nAsVoid() {
      this.W = -1L;
   }

   public void vAsVoid(long arg1, int arg3) {
      if (this.kAsBoolean()) {
         throw new IllegalStateException("Pearl catch already active");
      } else {
         this.X = false;
         this.W = -1L;
         this.L = PearlCatchAttempt.Type_w.PEARL;
         this.O = arg1 + arg3;
      }
   }

   public void jAsVoid(long arg1, int arg3) {
      if (this.L != PearlCatchAttempt.Type_w.PEARL) {
         throw new IllegalStateException("No pearl throw pending");
      } else {
         this.L = PearlCatchAttempt.Type_w.CHARGE;
         this.P = arg1;
         this.O = arg1 + arg3;
      }
   }

   public void iAsVoid(long arg1, int arg3) {
      if (this.L != PearlCatchAttempt.Type_w.CHARGE) {
         throw new IllegalStateException("No wind charge pending");
      } else {
         this.O = arg1 + arg3;
      }
   }

   public void vAsVoid() {
      if (this.L != PearlCatchAttempt.Type_w.CHARGE) {
         throw new IllegalStateException("No wind charge pending");
      } else {
         this.L = PearlCatchAttempt.Type_w.IDLE;
      }
   }

   public long XAsLong(long arg1) {
      return this.L == PearlCatchAttempt.Type_w.CHARGE ? arg1 - this.P : -1L;
   }

   public boolean CAsBoolean(long arg1) {
      return this.kAsBoolean() && arg1 - this.O >= 0L;
   }

   public void Obf_863015af() {
      this.L = PearlCatchAttempt.Type_w.IDLE;
      this.X = false;
      this.W = -1L;
   }

   public static enum Type_w {
      IDLE,
      PEARL,
      CHARGE;
   }
}

package lol.lunexsolutions;

public final class dh {
   private final b4 N;
   private int w;

   public dh(b4 arg1) {
      this.N = arg1;
      this.w = arg1.ordinal();
   }

   public b4 VAsB4() {
      return b4.values()[this.w];
   }

   public b4 wAsB4() {
      return this.N;
   }

   public void lAsVoid(int arg1) {
      this.w = Math.clamp((long)arg1, 0, b4.values().length - 1);
   }

   public void fAsVoid(int arg1) {
      this.lAsVoid(this.w + Integer.signum(arg1));
   }

   public b4 AAsB4() {
      return this.N;
   }

   public b4 tAsB4() {
      return this.VAsB4();
   }
}

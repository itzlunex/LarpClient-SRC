package lol.lunexsolutions;

public final class AutoCloseableQg implements AutoCloseable {
   private static final ThreadLocal<Double> t = ThreadLocal.withInitial(() -> 1.0);
   private final double U = t.get();
   private boolean s;

   private AutoCloseableQg(double arg1) {
      t.set(this.U * Math.clamp(arg1, 0.0, 1.0));
   }

   public static AutoCloseableQg nAsQg(double arg0) {
      return new AutoCloseableQg(arg0);
   }

   public static int iAsInt(int arg0) {
      return Obf_fb0f88b2.pAsInt(arg0, t.get());
   }

   @Override
   public void close() {
      if (!this.s) {
         t.set(this.U);
         this.s = true;
      }
   }
}

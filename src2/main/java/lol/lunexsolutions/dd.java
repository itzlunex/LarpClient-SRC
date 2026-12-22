package lol.lunexsolutions;

import java.util.Random;

public final class dd {
   public static final int H = 160;
   private final dd.Type_r[] f = new dd.Type_r[160];
   private long N;
   private double B;

   public dd() {
      Random random = new Random(14044L);

      for (int i = 0; i < this.f.length; i++) {
         this.f[i] = new dd.Type_r(random.nextDouble(), random.nextDouble(), 0.25 + random.nextDouble() * 0.75, random.nextDouble() * 3.141592653589793 * 2.0);
      }
   }

   public void yAsVoid(long arg1, boolean arg3) {
      if (arg3 && this.N != 0L && arg1 > this.N && arg1 - this.N <= 500000000L) {
         this.B = this.B + Math.min(0.1, (arg1 - this.N) / 1.0E9);
      }

      this.N = arg1;
   }

   public double RAsDouble() {
      return this.B;
   }

   public dd.Type_r sAsDd_Type_r(int arg1) {
      return this.f[arg1];
   }

   public static double FAsDouble(double arg0) {
      return arg0 - Math.floor(arg0);
   }

   public record Type_r(double x, double y, double depth, double phase) {
   }
}

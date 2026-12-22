package lol.lunexsolutions;

public final class SVoid3Ops {
   public static final int T = 120;
   private final double[] G = new double[120];
   private int f;
   private int L;
   private double q;
   private double O;
   private double C;
   private Object K;
   private Object W;
   private boolean g;

   public void fAsVoid() {
      this.f = this.L = 0;
      this.q = 0.0;
      this.g = false;
      this.K = this.W = null;
   }

   public void TextStyleHelper() {
      this.g = false;
   }

   public void cAsVoid(Object arg1, Object arg2, double arg3, double arg5, double arg7) {
      if (arg1 != null && arg2 != null && Double.isFinite(arg3) && Double.isFinite(arg5) && Double.isFinite(arg7) && !(arg7 <= 0.0)) {
         if (this.K != arg1 || this.W != arg2) {
            this.fAsVoid();
            this.K = arg1;
            this.W = arg2;
         }

         if (!this.g) {
            this.O = arg3;
            this.C = arg5;
            this.g = true;
         } else {
            double d0 = Math.hypot(arg3 - this.O, arg5 - this.C);
            this.O = arg3;
            this.C = arg5;
            if (d0 > 16.0) {
               this.f = this.L = 0;
               this.q = 0.0;
            } else {
               double PDoubleOps = d0 * arg7;
               if (!Double.isFinite(PDoubleOps)) {
                  this.fAsVoid();
               } else {
                  if (this.L == 120) {
                     this.q = this.q - this.G[this.f];
                     this.G[this.f] = PDoubleOps;
                     this.f = (this.f + 1) % 120;
                  } else {
                     this.G[(this.f + this.L++) % 120] = PDoubleOps;
                  }

                  this.q += PDoubleOps;
               }
            }
         }
      } else {
         this.fAsVoid();
      }
   }

   public int xAsInt() {
      return this.L;
   }

   public double mAsDouble(int arg1) {
      if (arg1 >= 0 && arg1 < this.L) {
         return this.G[(this.f + arg1) % 120];
      } else {
         throw new IndexOutOfBoundsException(arg1);
      }
   }

   public double IAsDouble() {
      return this.L == 0 ? 0.0 : this.mAsDouble(this.L - 1);
   }

   public double hAsDouble() {
      return this.L == 0 ? 0.0 : Math.max(0.0, this.q / this.L);
   }
}

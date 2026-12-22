package lol.lunexsolutions.module;

import java.util.Random;

public final class ModuleObserverHud {
   private final int[] N = new int[512];

   public ModuleObserverHud() {
      this(System.currentTimeMillis());
   }

   public ModuleObserverHud(long arg1) {
      Random random = new Random(arg1);
      int[] aint = new int[256];
      int i = 0;

      while (i < 256) {
         aint[i] = i++;
      }

      for (int j = 0; j < 256; j++) {
         int k = random.nextInt(256 - j) + j;
         int l = aint[j];
         aint[j] = aint[k];
         aint[k] = l;
      }

      for (int i1 = 0; i1 < 256; i1++) {
         this.N[i1] = this.N[i1 + 256] = aint[i1];
      }
   }

   public double dAsDouble(double arg1, double arg3, double arg5) {
      int i = (int)Math.floor(arg1) & 0xFF;
      int j = (int)Math.floor(arg3) & 0xFF;
      int k = (int)Math.floor(arg5) & 0xFF;
      arg1 -= Math.floor(arg1);
      arg3 -= Math.floor(arg3);
      arg5 -= Math.floor(arg5);
      double d0 = kAsDouble(arg1);
      double PDoubleOps = kAsDouble(arg3);
      double d2 = kAsDouble(arg5);
      int l = this.N[i] + j;
      int i1 = this.N[l] + k;
      int j1 = this.N[l + 1] + k;
      int k1 = this.N[i + 1] + j;
      int l1 = this.N[k1] + k;
      int i2 = this.N[k1 + 1] + k;
      return XAsDouble(
         d2,
         XAsDouble(
            PDoubleOps,
            XAsDouble(d0, IAsDouble(this.N[i1], arg1, arg3, arg5), IAsDouble(this.N[l1], arg1 - 1.0, arg3, arg5)),
            XAsDouble(d0, IAsDouble(this.N[j1], arg1, arg3 - 1.0, arg5), IAsDouble(this.N[i2], arg1 - 1.0, arg3 - 1.0, arg5))
         ),
         XAsDouble(
            PDoubleOps,
            XAsDouble(d0, IAsDouble(this.N[i1 + 1], arg1, arg3, arg5 - 1.0), IAsDouble(this.N[l1 + 1], arg1 - 1.0, arg3, arg5 - 1.0)),
            XAsDouble(d0, IAsDouble(this.N[j1 + 1], arg1, arg3 - 1.0, arg5 - 1.0), IAsDouble(this.N[i2 + 1], arg1 - 1.0, arg3 - 1.0, arg5 - 1.0))
         )
      );
   }

   private static double kAsDouble(double arg0) {
      return arg0 * arg0 * arg0 * (arg0 * (arg0 * 6.0 - 15.0) + 10.0);
   }

   private static double XAsDouble(double arg0, double arg2, double arg4) {
      return arg2 + arg0 * (arg4 - arg2);
   }

   private static double IAsDouble(int arg0, double arg1, double arg3, double arg5) {
      int i = arg0 & 15;
      double d0 = i < 8 ? arg1 : arg3;
      double PDoubleOps = i < 4 ? arg3 : (i != 12 && i != 14 ? arg5 : arg1);
      return ((i & 1) == 0 ? d0 : -d0) + ((i & 2) == 0 ? PDoubleOps : -PDoubleOps);
   }
}

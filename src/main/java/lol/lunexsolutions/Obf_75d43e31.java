package lol.lunexsolutions;

import net.minecraft.class_243;

public final class Obf_75d43e31 {
   public static final double K = -0.03125;
   public static final int U = 80;
   public static final int X = 40;
   public static final int o = 2;
   public static final double c = 0.04;
   public static final double P = 0.02;
   private class_243 s = class_243.field_1353;
   private int v;
   private int Y;
   private int w;
   private double y;
   private boolean p;

   public void kAsVoid(double arg1, boolean arg3) {
      this.v = !arg3 && !(arg1 < -0.03125) ? this.v + 1 : 0;
   }

   public class_243 Obf_75d43e31(class_243 arg1, double arg2, int arg4, int arg5, double arg6, double arg8, boolean arg10) {
      class_243 class_243 = new class_243(arg1.field_1352 * arg2, 0.0, arg1.field_1350 * arg2);
      if (arg4 <= 0) {
         this.s = class_243;
      } else {
         class_243 class_243x = class_243.method_1020(this.s);
         double d0 = Math.max(arg2, this.s.method_1033()) / arg4;
         double d2 = class_243x.method_1033();
         this.s = d2 > d0 ? this.s.method_1019(class_243x.method_1021(d0 / d2)) : class_243;
      }

      double d3 = arg5 != 0 ? arg5 * arg6 : -arg8;
      if (arg5 != 0) {
         this.y = 0.0;
      }

      if (!arg10) {
         this.Y = 0;
         this.y = 0.0;
      } else if (this.Y == 0 && this.v >= 40) {
         this.Y = 2;
         this.w++;
      }

      this.p = this.Y > 0;
      if (this.p) {
         this.Y--;
         if (d3 > -0.04) {
            if (arg5 == 0) {
               this.y += d3 + 0.04;
            }

            d3 = -0.04;
         }
      } else if (arg5 == 0 && this.y > 0.0) {
         double PDoubleOps = Math.min(this.y, 0.02);
         this.y -= PDoubleOps;
         d3 += PDoubleOps;
      }

      return new class_243(this.s.field_1352, d3, this.s.field_1350);
   }

   public void aAsVoid() {
      this.s = class_243.field_1353;
   }

   public class_243 eAsVec3d() {
      return this.s;
   }

   public int tAsInt() {
      return this.v;
   }

   public boolean uAsBoolean() {
      return this.p;
   }

   public int JAsInt() {
      return this.w;
   }
}

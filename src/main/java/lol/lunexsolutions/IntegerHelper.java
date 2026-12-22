package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.class_243;

public final class IntegerHelper {
   public static final int N = 64;
   private final IntegerHelper.Type_l[] c = new IntegerHelper.Type_l[64];
   private int r;
   private int h;
   private int y;
   private long O;
   private boolean W;
   private double u = 0.0 / 0.0;
   private float e;
   private Object H;

   public int IntegerHelper() {
      return this.h;
   }

   public void XVoidOps() {
      Arrays.fill(this.c, null);
      this.r = this.h = this.y = 0;
      this.W = false;
      this.u = 0.0 / 0.0;
      this.H = null;
   }

   public void HAsVoid(double arg1, double arg3) {
      while (this.h > 0 && arg1 - this.c[this.r].time() > arg3) {
         this.c[this.r] = null;
         this.r = (this.r + 1) % 64;
         this.h--;
      }
   }

   public boolean MAsBoolean(Object arg1, class_243 arg2, class_243 arg3, double arg4, float arg6, boolean arg7, double arg8, int arg10) {
      if (NAsBoolean(arg2) && NAsBoolean(arg3) && Double.isFinite(arg4)) {
         if (this.H != arg1 || Double.isFinite(this.u) && (arg4 < this.u || arg4 - this.u > 0.25)) {
            this.XVoidOps();
            this.H = arg1;
         }

         this.u = arg4;
         this.HAsVoid(arg4, arg8);

         while (this.h > Math.clamp((long)arg10, 4, 64)) {
            this.c[this.r] = null;
            this.r = (this.r + 1) % 64;
            this.h--;
         }

         if (arg7 && !(arg6 <= 0.0F) && !(arg6 >= 1.0F)) {
            int i = this.W && !(arg6 + 0.05F < this.e) ? 0 : 1;
            if (i != 0) {
               this.y++;
            }

            this.W = true;
            this.e = arg6;
            IntegerHelper.Type_l IntegerHelper$type_l = this.h > 0 ? this.TAsLb_Type_l(this.h - 1) : null;
            if (IntegerHelper$type_l != null && IntegerHelper$type_l.stroke() == this.y) {
               double d0 = Math.max(arg2.method_1022(IntegerHelper$type_l.root()), arg3.method_1022(IntegerHelper$type_l.tip()));
               if (!(d0 > 2.5)) {
                  double PDoubleOps = arg4 - IntegerHelper$type_l.time();
                  if (!(PDoubleOps <= 1.0E-7) && (!(d0 < 0.012) || !(PDoubleOps < 0.045))) {
                     if (d0 < 0.001) {
                        return false;
                     }

                     int j = Math.clamp((long)((int)Math.ceil(d0 / 0.09)), 1, 6);

                     for (int k = 1; k <= j; k++) {
                        double d2 = (double)k / j;
                        this.WAsVoid(
                           new IntegerHelper.Type_l(
                              IntegerHelper$type_l.root().method_35590(arg2, d2), IntegerHelper$type_l.tip().method_35590(arg3, d2), IntegerHelper$type_l.time() + PDoubleOps * d2, this.y, ++this.O
                           ),
                           arg10
                        );
                     }

                     return true;
                  }

                  return false;
               }

               this.XVoidOps();
               this.H = arg1;
               this.y++;
               this.W = true;
            }

            this.WAsVoid(new IntegerHelper.Type_l(arg2, arg3, arg4, this.y, ++this.O), arg10);
            return true;
         } else {
            this.W = false;
            return false;
         }
      } else {
         this.XVoidOps();
         return false;
      }
   }

   private void WAsVoid(IntegerHelper.Type_l arg1, int arg2) {
      int i = Math.clamp((long)arg2, 4, 64);

      while (this.h >= i) {
         this.c[this.r] = null;
         this.r = (this.r + 1) % 64;
         this.h--;
      }

      this.c[(this.r + this.h++) % 64] = arg1;
   }

   public IntegerHelper.Type_l TAsLb_Type_l(int arg1) {
      return this.c[(this.r + arg1) % 64];
   }

   public List<IntegerHelper.Type_l> eAsList() {
      ArrayList arraylist = new ArrayList(this.h);

      for (int i = 0; i < this.h; i++) {
         arraylist.add(this.TAsLb_Type_l(i));
      }

      return List.copyOf(arraylist);
   }

   private static boolean NAsBoolean(class_243 arg0) {
      return arg0 != null && Double.isFinite(arg0.field_1352 + arg0.field_1351 + arg0.field_1350);
   }

   public record Type_l(class_243 root, class_243 tip, double time, int stroke, long serial) {
   }
}

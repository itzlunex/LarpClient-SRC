package lol.lunexsolutions;

import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class MovementInputVec {
   private class_10185 d = class_10185.field_54098;
   private int C;
   private double S = 1.0;

   public static class_243 fAsVec3d(float arg0, class_10185 arg1, double arg2, double arg4, boolean arg6) {
      double d0 = aAsFloat(arg1.comp_3159(), arg1.comp_3160());
      double PDoubleOps = aAsFloat(arg1.comp_3161(), arg1.comp_3162());
      double d2 = aAsFloat(arg1.comp_3163(), arg1.comp_3164());
      double d3 = Math.toRadians(arg0);
      double VoidPredicate3 = arg2 * (arg6 ? 0.5 : 1.0);
      return new class_243((-Math.sin(d3) * d0 + Math.cos(d3) * PDoubleOps) * VoidPredicate3, d2 * VoidPredicate3 * arg4, (Math.cos(d3) * d0 + Math.sin(d3) * PDoubleOps) * VoidPredicate3);
   }

   public void PlayerActionHandler(class_10185 arg1, boolean arg2, boolean arg3) {
      this.DAsVoid();
      this.d = arg3 ? arg1 : class_10185.field_54098;
      if (arg2) {
         this.d = tAsPlayerInput(this.d, new class_10185(false, false, false, false, false, true, false));
      }

      this.C = 40;
   }

   public void jAsVoid(class_10185 arg1, boolean arg2, boolean arg3, boolean arg4, class_241 arg5, class_243 arg6, float arg7, boolean arg8) {
      if (!arg8) {
         if (this.C <= 0) {
            return;
         }

         this.C--;
      }

      if (arg2 && arg3) {
         this.d = tAsPlayerInput(this.d, arg1);
      }

      if (arg4) {
         this.d = tAsPlayerInput(this.d, new class_10185(false, false, false, false, false, true, false));
      }

      if (arg2) {
         this.d = tAsPlayerInput(
            this.d, new class_10185(arg5.field_1342 > 0.02, arg5.field_1342 < -0.02, arg5.field_1343 > 0.02, arg5.field_1343 < -0.02, false, false, false)
         );
         if ((!arg8 || !this.d.comp_3159() && !this.d.comp_3160() && !this.d.comp_3161() && !this.d.comp_3162()) && !(arg6.method_37268() < 1.0E-8)) {
            double d0 = Math.toRadians(arg7);
            double PDoubleOps = -arg6.field_1352 * Math.sin(d0) + arg6.field_1350 * Math.cos(d0);
            double d2 = -arg6.field_1350 * Math.sin(d0) - arg6.field_1352 * Math.cos(d0);
            int i = Math.abs(PDoubleOps) >= Math.abs(d2) ? 1 : 0;
            this.d = tAsPlayerInput(
               this.d, new class_10185(i != 0 && PDoubleOps > 0.01, i != 0 && PDoubleOps < -0.01, i == 0 && d2 > 0.01, i == 0 && d2 < -0.01, false, false, false)
            );
         }
      }
   }

   public class_10185 pAsPlayerInput(class_10185 arg1, boolean arg2) {
      class_10185 class_10185 = arg2
         ? tAsPlayerInput(
            this.d, new class_10185(arg1.comp_3159(), arg1.comp_3160(), arg1.comp_3161(), arg1.comp_3162(), false, arg1.comp_3164(), arg1.comp_3165())
         )
         : this.d;
      if (arg2) {
         this.d = new class_10185(
            this.d.comp_3159() && !arg1.comp_3160(),
            this.d.comp_3160() && !arg1.comp_3159(),
            this.d.comp_3161() && !arg1.comp_3162(),
            this.d.comp_3162() && !arg1.comp_3161(),
            this.d.comp_3163(),
            this.d.comp_3164(),
            this.d.comp_3165()
         );
      }

      return class_10185;
   }

   public static class_241 UAsVec2f(class_10185 arg0) {
      return new class_241(aAsFloat(arg0.comp_3161(), arg0.comp_3162()), aAsFloat(arg0.comp_3159(), arg0.comp_3160())).method_35581();
   }

   public boolean uAsBoolean(double arg1, double arg3, boolean arg5) {
      if (Double.isFinite(arg1) && arg1 != 0.0) {
         if (arg5) {
            this.S = Math.clamp(this.S * (arg1 > 0.0 ? 1.2 : 0.8333333333333334), 0.1 / arg3, 50.0 / arg3);
         }

         return true;
      } else {
         return false;
      }
   }

   public double bAsDouble(double arg1, boolean arg3) {
      return arg3 ? Math.clamp(arg1 * this.S, 0.1, 50.0) : arg1;
   }

   public void sAsVoid() {
      this.S = 1.0;
   }

   public void EmptyActionMarker() {
      this.d = class_10185.field_54098;
      this.C = 0;
   }

   public void DAsVoid() {
      this.EmptyActionMarker();
      this.sAsVoid();
   }

   public static MovementInputVec.Type_s yAsOt_Type_s(class_243 arg0, int arg1, int arg2, int arg3, int arg4) {
      int i = class_3532.method_15357(arg0.field_1352) >> 4;
      int j = class_3532.method_15357(arg0.field_1350) >> 4;
      int k = Math.max(Math.abs(i - arg1), Math.abs(j - arg2));
      int l = Math.clamp((long)arg3, 2, 32);
      int i1 = Math.max(2, arg4);
      int j1 = Math.max(i1, Math.clamp((long)Math.max(l, k / 2 + 3), 2, 32));
      int k1 = k > l ? arg1 + (i - arg1) / 2 : i;
      int l1 = k > l ? arg2 + (j - arg2) / 2 : j;
      int i2 = j1 - i1;
      return new MovementInputVec.Type_s(Math.clamp((long)k1, arg1 - i2, arg1 + i2), Math.clamp((long)l1, arg2 - i2, arg2 + i2), j1);
   }

   private static float aAsFloat(boolean arg0, boolean arg1) {
      return (arg0 ? 1 : 0) - (arg1 ? 1 : 0);
   }

   public static class_10185 tAsPlayerInput(class_10185 arg0, class_10185 arg1) {
      return new class_10185(
         arg0.comp_3159() || arg1.comp_3159(),
         arg0.comp_3160() || arg1.comp_3160(),
         arg0.comp_3161() || arg1.comp_3161(),
         arg0.comp_3162() || arg1.comp_3162(),
         arg0.comp_3163() || arg1.comp_3163(),
         arg0.comp_3164() || arg1.comp_3164(),
         arg0.comp_3165() || arg1.comp_3165()
      );
   }

   public record Type_s(int x, int z, int radius) {
   }
}

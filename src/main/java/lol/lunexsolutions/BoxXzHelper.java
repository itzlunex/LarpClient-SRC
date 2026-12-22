package lol.lunexsolutions;

import net.minecraft.class_238;

public final class BoxXzHelper {
   private class_238 e;
   private class_238 u;
   private double r;
   private double f;
   private double J;
   private double Z;
   private double n;

   public void kAsVoid() {
      this.e = this.u = null;
      this.J = this.Z = 0.0;
   }

   public BoxXzHelper.Type_n BoxXzHelper(double arg1) {
      if (this.u == null) {
         return new BoxXzHelper.Type_n(null, 0.0);
      } else {
         double d0 = MAsDouble(this.f <= 0.0 ? 1.0 : (arg1 - this.r) / this.f);
         double PDoubleOps = MAsDouble((arg1 - this.n) / 0.1);
         return new BoxXzHelper.Type_n(
            new class_238(
               XAsDouble(this.e.field_1323, this.u.field_1323, d0),
               XAsDouble(this.e.field_1322, this.u.field_1322, d0),
               XAsDouble(this.e.field_1321, this.u.field_1321, d0),
               XAsDouble(this.e.field_1320, this.u.field_1320, d0),
               XAsDouble(this.e.field_1325, this.u.field_1325, d0),
               XAsDouble(this.e.field_1324, this.u.field_1324, d0)
            ),
            XAsDouble(this.J, this.Z, PDoubleOps)
         );
      }
   }

   public BoxXzHelper.Type_n wAsXz_Type_n(class_238 arg1, double arg2, double arg4) {
      BoxXzHelper.Type_n BoxXzHelper$type_n = this.BoxXzHelper(arg2);
      if (arg1 != null && !arg1.equals(this.u)) {
         int i = BoxXzHelper$type_n.bounds != null && !(BoxXzHelper$type_n.alpha < 0.001) && !(arg1.method_1005().method_1022(BoxXzHelper$type_n.bounds.method_1005()) > 8.0) ? 0 : 1;
         this.e = i != 0 ? arg1 : BoxXzHelper$type_n.bounds;
         this.u = arg1;
         this.r = arg2;
         this.f = Math.max(0.0, arg4);
         if (i != 0) {
            this.J = 0.0;
            this.Z = 1.0;
            this.n = arg2;
         }
      }

      double d0 = arg1 == null ? 0.0 : 1.0;
      if (d0 != this.Z) {
         this.J = BoxXzHelper$type_n.alpha;
         this.Z = d0;
         this.n = arg2;
      }

      return this.BoxXzHelper(arg2);
   }

   private static double MAsDouble(double arg0) {
      arg0 = Math.clamp(arg0, 0.0, 1.0);
      return 1.0 - Math.pow(1.0 - arg0, 3.0);
   }

   private static double XAsDouble(double arg0, double arg2, double arg4) {
      return arg0 + (arg2 - arg0) * arg4;
   }

   public record Type_n(class_238 bounds, double alpha) {
   }
}

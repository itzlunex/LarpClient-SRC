package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class BoxCastHelper {
   public static final double P = 0.25;
   public static final double N = 0.012;

   public static BoxCastHelper.Type_e BoxCastHelper(class_238 arg0, double arg1, double arg3, BoxCastHelper.Type_u arg5, boolean arg6) {
      ArrayList arraylist = new ArrayList();
      ArrayList arraylist1 = new ArrayList();
      if (arg1 > 0.0 && Double.isFinite(arg1)) {
         double d0 = Math.min(8.0, arg1 + Math.max(arg0.method_17939(), arg0.method_17941()) / 2.0 + 0.25);
         class_243 class_243 = arg0.method_1005();
         int i = (int)Math.floor((class_243.field_1352 - d0) / 0.25);
         int j = (int)Math.ceil((class_243.field_1352 + d0) / 0.25);
         int k = (int)Math.floor((class_243.field_1350 - d0) / 0.25);
         int l = (int)Math.ceil((class_243.field_1350 + d0) / 0.25);

         for (int i1 = i; i1 < j; i1++) {
            for (int j1 = k; j1 < l; j1++) {
               double PDoubleOps = i1 * 0.25;
               double d2 = j1 * 0.25;
               BoxCastHelper.Type_n BoxCastHelper$type_n = arg5.wAsNg_Type_n(PDoubleOps + 0.125, d2 + 0.125);
               if (BoxCastHelper$type_n != null) {
                  double d3 = Math.max(PDoubleOps, BoxCastHelper$type_n.minX);
                  double VoidPredicate3 = Math.min(PDoubleOps + 0.25, BoxCastHelper$type_n.maxX);
                  double Obf_37bd83b7 = Math.max(d2, BoxCastHelper$type_n.minZ);
                  double d6 = Math.min(d2 + 0.25, BoxCastHelper$type_n.maxZ);
                  if (!(d3 >= VoidPredicate3)
                     && !(Obf_37bd83b7 >= d6)
                     && iAsBoolean(arg5, d3 + 1.0E-5, Obf_37bd83b7 + 1.0E-5, BoxCastHelper$type_n.y)
                     && iAsBoolean(arg5, VoidPredicate3 - 1.0E-5, Obf_37bd83b7 + 1.0E-5, BoxCastHelper$type_n.y)
                     && iAsBoolean(arg5, VoidPredicate3 - 1.0E-5, d6 - 1.0E-5, BoxCastHelper$type_n.y)
                     && iAsBoolean(arg5, d3 + 1.0E-5, d6 - 1.0E-5, BoxCastHelper$type_n.y)) {
                     class_243 class_243x = new class_243(d3, BoxCastHelper$type_n.y + 0.012, Obf_37bd83b7);
                     class_243 class_243xx = new class_243(VoidPredicate3, BoxCastHelper$type_n.y + 0.012, Obf_37bd83b7);
                     class_243 class_243xxx = new class_243(VoidPredicate3, BoxCastHelper$type_n.y + 0.012, d6);
                     class_243 class_243xxxx = new class_243(d3, BoxCastHelper$type_n.y + 0.012, d6);
                     lAsVoid(arg0, arg1, arg3, class_243x, class_243xx, class_243xxx, arraylist, arg6 ? arraylist1 : null);
                     lAsVoid(arg0, arg1, arg3, class_243x, class_243xxx, class_243xxxx, arraylist, arg6 ? arraylist1 : null);
                     zAsVoid(arg0, arg1, arg3, arg5, class_243x, class_243xx, 0.0, -0.003, BoxCastHelper$type_n.y, arraylist);
                     zAsVoid(arg0, arg1, arg3, arg5, class_243xx, class_243xxx, 0.003, 0.0, BoxCastHelper$type_n.y, arraylist);
                     zAsVoid(arg0, arg1, arg3, arg5, class_243xxx, class_243xxxx, 0.0, 0.003, BoxCastHelper$type_n.y, arraylist);
                     zAsVoid(arg0, arg1, arg3, arg5, class_243xxxx, class_243x, -0.003, 0.0, BoxCastHelper$type_n.y, arraylist);
                  }
               }
            }
         }

         return new BoxCastHelper.Type_e(List.copyOf(arraylist), List.copyOf(arraylist1));
      } else {
         return new BoxCastHelper.Type_e(List.of(), List.of());
      }
   }

   private static boolean iAsBoolean(BoxCastHelper.Type_u arg0, double arg1, double arg3, double arg5) {
      BoxCastHelper.Type_n BoxCastHelper$type_n = arg0.wAsNg_Type_n(arg1, arg3);
      return BoxCastHelper$type_n != null && Math.abs(BoxCastHelper$type_n.y - arg5) < 0.001;
   }

   private static void zAsVoid(
      class_238 arg0, double arg1, double arg3, BoxCastHelper.Type_u arg5, class_243 arg6, class_243 arg7, double arg8, double arg10, double arg12, List<BoxCastHelper.Type_p> arg14
   ) {
      BoxCastHelper.Type_n BoxCastHelper$type_n = arg5.wAsNg_Type_n((arg6.field_1352 + arg7.field_1352) / 2.0 + arg8, (arg6.field_1350 + arg7.field_1350) / 2.0 + arg10);
      if (BoxCastHelper$type_n != null && !(arg12 - BoxCastHelper$type_n.y < 0.001) && !(arg12 - BoxCastHelper$type_n.y > 1.05)) {
         class_243 class_243 = arg6.method_1031(arg8, 0.0, arg10);
         class_243 class_243x = arg7.method_1031(arg8, 0.0, arg10);
         class_243 class_243xx = new class_243(class_243x.field_1352, BoxCastHelper$type_n.y + 0.012, class_243x.field_1350);
         class_243 class_243xxx = new class_243(class_243.field_1352, BoxCastHelper$type_n.y + 0.012, class_243.field_1350);
         lAsVoid(arg0, arg1, arg3, class_243, class_243x, class_243xx, arg14, null);
         lAsVoid(arg0, arg1, arg3, class_243, class_243xx, class_243xxx, arg14, null);
      }
   }

   public static double DoubleFormatter(class_238 arg0, class_243 arg1, double arg2, double arg4) {
      return BoxOptionalMath.lAsDouble(arg1.method_1031(0.0, arg2 - 0.012, 0.0), arg0) - arg4;
   }

   private static void lAsVoid(
      class_238 arg0, double arg1, double arg3, class_243 arg5, class_243 arg6, class_243 arg7, List<BoxCastHelper.Type_p> arg8, List<BoxCastHelper.Type_d> arg9
   ) {
      class_243[] aclass_243 = new class_243[]{arg5, arg6, arg7};
      double[] adouble = new double[]{DoubleFormatter(arg0, arg5, arg3, arg1), DoubleFormatter(arg0, arg6, arg3, arg1), DoubleFormatter(arg0, arg7, arg3, arg1)};
      if ((!(adouble[0] > 0.0) || !(adouble[1] > 0.0) || !(adouble[2] > 0.0))
         && (arg9 != null || !(adouble[0] <= 0.0) || !(adouble[1] <= 0.0) || !(adouble[2] <= 0.0))) {
         ArrayList arraylist = new ArrayList(4);
         ArrayList arraylist1 = new ArrayList(2);

         for (int i = 0; i < 3; i++) {
            int j = (i + 1) % 3;
            if (adouble[i] <= 0.0) {
               arraylist.add(aclass_243[i]);
            }

            if (adouble[i] <= 0.0 != adouble[j] <= 0.0) {
               class_243 class_243 = VAsVec3d(arg0, arg1, arg3, aclass_243[i], aclass_243[j], adouble[i] <= 0.0);
               arraylist.add(class_243);
               arraylist1.add(class_243);
            }
         }

         if (arraylist1.size() == 2 && ((class_243)arraylist1.get(0)).method_1025((class_243)arraylist1.get(1)) > 1.0E-12) {
            arg8.add(new BoxCastHelper.Type_p((class_243)arraylist1.get(0), (class_243)arraylist1.get(1)));
         }

         if (arg9 != null) {
            for (int k = 1; k + 1 < arraylist.size(); k++) {
               arg9.add(new BoxCastHelper.Type_d((class_243)arraylist.get(0), (class_243)arraylist.get(k), (class_243)arraylist.get(k + 1)));
            }
         }
      }
   }

   private static class_243 VAsVec3d(class_238 arg0, double arg1, double arg3, class_243 arg5, class_243 arg6, boolean arg7) {
      double d0 = 0.0;
      double PDoubleOps = 1.0;

      for (int i = 0; i < 12; i++) {
         double d2 = (d0 + PDoubleOps) / 2.0;
         if (DoubleFormatter(arg0, arg5.method_35590(arg6, d2), arg3, arg1) <= 0.0 == arg7) {
            d0 = d2;
         } else {
            PDoubleOps = d2;
         }
      }

      return arg5.method_35590(arg6, (d0 + PDoubleOps) / 2.0);
   }

   public static BoxCastHelper.Type_n XAsNg_Type_n(List<class_238> arg0, double arg1, double arg3, double arg5) {
      class_238 class_238 = null;

      for (class_238 class_238x : arg0) {
         if (!(arg1 < class_238x.field_1323)
            && !(arg1 >= class_238x.field_1320)
            && !(arg3 < class_238x.field_1321)
            && !(arg3 >= class_238x.field_1324)
            && !(class_238x.field_1325 < arg5 - 1.5)
            && !(class_238x.field_1325 > arg5 + 1.05)) {
            byte AuraEffectDispatcher = 0;

            for (class_238 class_238xx : arg0) {
               if (arg1 >= class_238xx.field_1323
                  && arg1 < class_238xx.field_1320
                  && arg3 >= class_238xx.field_1321
                  && arg3 < class_238xx.field_1324
                  && class_238xx.field_1322 <= class_238x.field_1325 + 0.001
                  && class_238xx.field_1325 > class_238x.field_1325 + 0.001) {
                  AuraEffectDispatcher = 1;
                  break;
               }
            }

            if (AuraEffectDispatcher == 0
               && (
                  class_238 == null
                     || Math.abs(class_238x.field_1325 - arg5) < Math.abs(class_238.field_1325 - arg5)
                     || Math.abs(class_238x.field_1325 - arg5) == Math.abs(class_238.field_1325 - arg5) && class_238x.field_1325 > class_238.field_1325
               )) {
               class_238 = class_238x;
            }
         }
      }

      return class_238 == null
         ? null
         : new BoxCastHelper.Type_n(class_238.field_1323, class_238.field_1321, class_238.field_1320, class_238.field_1324, class_238.field_1325);
   }

   private BoxCastHelper() {
   }

   public record Type_d(class_243 a, class_243 b, class_243 c) {
   }

   public record Type_e(List<BoxCastHelper.Type_p> outline, List<BoxCastHelper.Type_d> fill) {
   }

   public record Type_n(double minX, double minZ, double maxX, double maxZ, double y) {
   }

   public record Type_p(class_243 from, class_243 to) {
   }

   @FunctionalInterface
   public interface Type_u {
      BoxCastHelper.Type_n wAsNg_Type_n(double arg1, double arg3);
   }
}

package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class EntityDistanceCalc {
   public static final double M = 5.0;

   public static float EntityDistanceCalc(class_1309 arg0, class_2338 arg1, class_2338 arg2) {
      return arg0 instanceof class_1657 class_1657 && class_1657.method_31549().field_7480 ? 0.0F : pAsFloat(arg0, arg1, LAsFloat(arg0, arg1, arg2));
   }

   public static float pAsFloat(class_1309 arg0, class_2338 arg1, float arg2) {
      if (arg0 instanceof class_1657 class_1657 && class_1657.method_31549().field_7480) {
         return 0.0F;
      } else {
         double d0 = arg0.method_73189().method_1022(class_243.method_24953(arg1));
         return d0 > 10.0 ? 0.0F : StatusEffectReader.DAsFloat(arg0, StatusEffectReader.sAsFloat(d0, arg2, 5.0));
      }
   }

   public static float LAsFloat(class_1309 arg0, class_2338 arg1, class_2338 arg2) {
      class_243 class_243 = net.minecraft.class_243.method_24953(arg1);
      if (arg0.method_73189().method_1022(class_243) > 10.0) {
         return 0.0F;
      } else {
         class_1937 class_1937 = arg0.method_73183();
         return FAsFloat(
            class_243,
            arg0.method_5829(),
            arg1,
            arg2,
            (var2x, var3x) -> class_1937.method_17742(new class_3959(var2x, var3x, class_3960.field_17558, class_242.field_1348, arg0))
         );
      }
   }

   public static List<class_2338> fAsList(class_2338 arg0, class_243 arg1) {
      class_243 class_243 = arg1.method_1020(net.minecraft.class_243.method_24953(arg0));
      ArrayList arraylist = new ArrayList(26);

      for (int i = -1; i <= 1; i++) {
         for (int j = -1; j <= 1; j++) {
            for (int k = -1; k <= 1; k++) {
               if ((i != 0 || j != 0 || k != 0) && i * class_243.field_1352 + j * class_243.field_1351 + k * class_243.field_1350 > 0.0) {
                  arraylist.add(arg0.method_10069(i, j, k));
               }
            }
         }
      }

      return arraylist;
   }

   public static float FAsFloat(class_243 arg0, class_238 arg1, class_2338 arg2, class_2338 arg3, BiFunction<class_243, class_243, class_3965> arg4) {
      double d0 = 1.0 / ((arg1.field_1320 - arg1.field_1323) * 2.0 + 1.0);
      double PDoubleOps = 1.0 / ((arg1.field_1325 - arg1.field_1322) * 2.0 + 1.0);
      double d2 = 1.0 / ((arg1.field_1324 - arg1.field_1321) * 2.0 + 1.0);
      if (!(d0 < 0.0) && !(PDoubleOps < 0.0) && !(d2 < 0.0)) {
         double d3 = (1.0 - Math.floor(1.0 / d0) * d0) / 2.0;
         double VoidPredicate3 = (1.0 - Math.floor(1.0 / d2) * d2) / 2.0;
         class_238 class_238 = arg3 == null ? null : new class_238(arg3);
         int i = 0;
         int j = 0;

         for (double Obf_37bd83b7 = 0.0; Obf_37bd83b7 <= 1.0; Obf_37bd83b7 += d0) {
            for (double d6 = 0.0; d6 <= 1.0; d6 += PDoubleOps) {
               for (double Obf_e9a65e8b = 0.0; Obf_e9a65e8b <= 1.0; Obf_e9a65e8b += d2) {
                  class_243 class_243 = new class_243(
                     class_3532.method_16436(Obf_37bd83b7, arg1.field_1323, arg1.field_1320) + d3,
                     class_3532.method_16436(d6, arg1.field_1322, arg1.field_1325),
                     class_3532.method_16436(Obf_e9a65e8b, arg1.field_1321, arg1.field_1324) + VoidPredicate3
                  );
                  class_3965 class_3965 = arg4.apply(class_243, arg0);
                  int k = class_3965.method_17783() == class_240.field_1333 ? 1 : 0;
                  if ((k != 0 || class_3965.method_17777().equals(arg2))
                     && (
                        class_238 == null
                           || !class_238.method_1006(class_243) && class_238.method_992(class_243, k != 0 ? arg0 : class_3965.method_17784()).isEmpty()
                     )) {
                     i++;
                  }

                  j++;
               }
            }
         }

         return (float)i / j;
      } else {
         return 0.0F;
      }
   }

   private EntityDistanceCalc() {
   }
}

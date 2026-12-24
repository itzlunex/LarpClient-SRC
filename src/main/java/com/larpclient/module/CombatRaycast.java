package com.larpclient.module;

import java.util.Optional;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_1799;
import net.minecraft.class_1839;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class CombatRaycast {
   private CombatRaycast() {
   }

   public static double sAsDouble(class_746 arg0, class_238 arg1) {
      class_243 class_243 = arg0.method_33571();
      class_243 class_243x = new class_243(
         class_3532.method_15350(class_243.field_1352, arg1.field_1323, arg1.field_1320),
         class_3532.method_15350(class_243.field_1351, arg1.field_1322, arg1.field_1325),
         class_3532.method_15350(class_243.field_1350, arg1.field_1321, arg1.field_1324)
      );
      return class_243x.method_1020(class_243).method_1033();
   }

   public static boolean vAsBoolean(class_746 arg0) {
      return arg0 != null && arg0.method_73183() != null
         ? !arg0.method_6059(class_1294.field_5902)
            && !arg0.method_6059(class_1294.field_5919)
            && !arg0.method_5799()
            && !arg0.method_5771()
            && !arg0.method_31549().field_7479
            && !arg0.method_6128()
            && !arg0.method_6101()
            && !arg0.method_5765()
         : false;
   }

   public static boolean iAsBoolean(class_746 arg0) {
      if (!vAsBoolean(arg0)) {
         return false;
      } else {
         return lAsBoolean() ? !arg0.method_24828() : arg0.field_6017 > 0.0 && !arg0.method_24828();
      }
   }

   public static boolean BAsBoolean(class_746 arg0, class_238 arg1, float arg2, float arg3, double arg4, boolean arg6) {
      class_243 class_243 = arg0.method_33571();
      class_243 class_243x = RotationMath.MAsVec3d(arg2, arg3);
      class_243 class_243xx = class_243.method_1019(class_243x.method_1021(arg4 + 1.0));
      double d0 = arg4;
      if (!arg6) {
         class_3965 class_3965 = arg0.method_73183().method_17742(new class_3959(class_243, class_243xx, class_3960.field_17558, class_242.field_1348, arg0));
         if (class_3965.method_17783() != class_240.field_1333) {
            d0 = class_243.method_1022(class_3965.method_17784());
         }
      }

      class_243 class_243xxx = class_243.method_1019(class_243x.method_1021(d0));
      return arg1.method_992(class_243, class_243xxx).isPresent() || arg1.method_1006(class_243);
   }

   public static class_3966 hAsEntityHitResult(class_746 arg0, float arg1, float arg2, double arg3, boolean arg5) {
      if (arg0 != null && arg0.method_73183() != null && !(arg3 <= 0.0)) {
         class_243 class_243 = arg0.method_33571();
         class_243 class_243x = RotationMath.MAsVec3d(arg1, arg2);
         class_243 class_243xx = class_243.method_1019(class_243x.method_1021(arg3));
         double d0 = arg3 * arg3;
         if (!arg5) {
            class_3965 class_3965 = arg0.method_73183()
               .method_17742(new class_3959(class_243, class_243xx, class_3960.field_17558, class_242.field_1348, arg0));
            if (class_3965.method_17783() != class_240.field_1333) {
               d0 = class_243.method_1025(class_3965.method_17784());
            }
         }

         class_238 class_238 = arg0.method_5829().method_18804(class_243x.method_1021(arg3)).method_1014(1.0);
         return class_1675.method_18075(
            arg0, class_243, class_243xx, class_238, var1x -> var1x != arg0 && var1x.method_5863() && var1x.method_5805() && !var1x.method_7325(), d0
         );
      } else {
         return null;
      }
   }

   public static boolean XAsBoolean(class_243 arg0, double arg1, class_238 arg3) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 == null) {
         return false;
      } else {
         class_243 class_243 = class_746.method_33571();
         if (arg3.method_1006(class_243)) {
            return true;
         } else {
            Optional optional = arg3.method_992(class_243, class_243.method_1019(arg0.method_1021(arg1)));
            return optional.isPresent();
         }
      }
   }

   public static boolean WAsBoolean() {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 != null && class_746.method_6115()) {
         class_1799 class_1799 = class_746.method_6030();
         if (class_1799.method_7960()) {
            return false;
         } else if (class_1799.method_57826(class_9334.field_50075)) {
            return true;
         } else {
            class_1839 class_1839 = class_1799.method_7976();
            return class_1839 == class_1839.field_8950 || class_1839 == class_1839.field_8946;
         }
      } else {
         return false;
      }
   }

   public static boolean lAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null && class_310.field_1687 != null) {
         class_2338 class_2338 = class_310.field_1724.method_24515();
         if (!class_310.field_1687.method_8320(class_2338).method_27852(class_2246.field_10343)
            && !class_310.field_1687.method_8320(class_2338.method_10084()).method_27852(class_2246.field_10343)
            && !class_310.field_1687
               .method_8320(
                  class_2338.method_49637(class_310.field_1724.method_23317(), class_310.field_1724.method_23318() + 0.5, class_310.field_1724.method_23321())
               )
               .method_27852(class_2246.field_10343)
            && !class_310.field_1687
               .method_8320(
                  class_2338.method_49637(
                     class_310.field_1724.method_23317(), class_310.field_1724.method_23318() + 1.2000000476837158, class_310.field_1724.method_23321()
                  )
               )
               .method_27852(class_2246.field_10343)) {
            class_238 class_238 = class_310.field_1724.method_5829();

            for (int i = class_2338.method_10263() - 2; i <= class_2338.method_10263() + 2; i++) {
               for (int j = class_2338.method_10264() - 1; j <= class_2338.method_10264() + 4; j++) {
                  for (int k = class_2338.method_10260() - 2; k <= class_2338.method_10260() + 2; k++) {
                     class_2338 class_2338x = new class_2338(i, j, k);
                     if (class_238.method_994(new class_238(class_2338x)) && class_310.field_1687.method_8320(class_2338x).method_27852(class_2246.field_10343)
                        )
                      {
                        return true;
                     }
                  }
               }
            }

            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public static class_243 nAsVec3d(class_1297 arg0) {
      class_243 class_243 = class_310.method_1551().field_1724.method_33571();
      class_238 class_238 = arg0.method_5829();
      return new class_243(
         class_3532.method_15350(class_243.field_1352, class_238.field_1323, class_238.field_1320),
         class_3532.method_15350(class_243.field_1351, class_238.field_1322, class_238.field_1325),
         class_3532.method_15350(class_243.field_1350, class_238.field_1321, class_238.field_1324)
      );
   }
}

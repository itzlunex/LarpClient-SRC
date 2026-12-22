package lol.lunexsolutions.module;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class ModuleScoreboardHud {
   private static int e = -2147483648;
   private static class_243 F = class_243.field_1353;
   private static class_243 o = class_243.field_1353;

   private ModuleScoreboardHud() {
   }

   public static void QAsVoid() {
      e = -2147483648;
      F = class_243.field_1353;
      o = class_243.field_1353;
   }

   public static class_243 kAsVec3d(class_238 arg0) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 == null) {
         return arg0.method_1005();
      } else {
         class_243 class_243 = class_746.method_33571();
         class_243 class_243x = null;
         double d0 = 1.7976931348623157E308;

         for (double PDoubleOps = arg0.field_1323; PDoubleOps <= arg0.field_1320; PDoubleOps += 0.10000000149011612) {
            for (double d2 = arg0.field_1322; d2 <= arg0.field_1325; d2 += 0.10000000149011612) {
               for (double d3 = arg0.field_1321; d3 <= arg0.field_1324; d3 += 0.10000000149011612) {
                  class_243 class_243xx = new class_243(PDoubleOps, d2, d3);
                  double VoidPredicate3 = class_243.method_1022(class_243xx);
                  if (VoidPredicate3 < d0) {
                     d0 = VoidPredicate3;
                     class_243x = class_243xx;
                  }
               }
            }
         }

         return class_243x != null ? class_243x : arg0.method_1005();
      }
   }

   public static class_243 dAsVec3d(class_1297 arg0, class_238 arg1, double arg2) {
      if (class_310.method_1551().field_1724 == null) {
         return arg1.method_1005();
      } else {
         float f = 0.005F;
         float f1 = 0.015F;
         float f2 = 0.0015F;
         float f3 = 0.015F;
         double d0 = arg1.method_17939();
         double PDoubleOps = arg1.method_17940();
         double d2 = arg1.method_17941();
         if (e != arg0.method_5628()) {
            e = arg0.method_5628();
            F = new class_243(0.0, PDoubleOps * 0.550000011920929, 0.0);
            o = new class_243(mAsFloat(-0.02F, 0.02F), mAsFloat(-0.02F, 0.02F), mAsFloat(-0.02F, 0.02F));
         }

         F = F.method_1019(o);
         double d3 = (d0 - 0.10000000149011612) / 2.0;
         double VoidPredicate3 = (d2 - 0.10000000149011612) / 2.0;
         if (F.field_1352 >= d3) {
            o = new class_243(-mAsFloat(f, f1), o.field_1351, o.field_1350);
         } else if (F.field_1352 <= -d3) {
            o = new class_243(mAsFloat(f, f1), o.field_1351, o.field_1350);
         }

         if (F.field_1351 >= PDoubleOps * 0.75) {
            o = new class_243(o.field_1352, -mAsFloat(f2, f3), o.field_1350);
         } else if (F.field_1351 <= PDoubleOps * 0.30000001192092896) {
            o = new class_243(o.field_1352, mAsFloat(f2, f3), o.field_1350);
         }

         if (F.field_1350 >= VoidPredicate3) {
            o = new class_243(o.field_1352, o.field_1351, -mAsFloat(f, f1));
         } else if (F.field_1350 <= -VoidPredicate3) {
            o = new class_243(o.field_1352, o.field_1351, mAsFloat(f, f1));
         }

         F = F.method_1031(mAsFloat(-0.05F, 0.05F), 0.0, mAsFloat(-0.05F, 0.05F));
         F = new class_243(
            class_3532.method_15350(F.field_1352, -d3, d3),
            class_3532.method_15350(F.field_1351, PDoubleOps * 0.30000001192092896, PDoubleOps * 0.75),
            class_3532.method_15350(F.field_1350, -VoidPredicate3, VoidPredicate3)
         );
         class_243 class_243 = new class_243(arg1.method_1005().field_1352, arg1.field_1322, arg1.method_1005().field_1350);
         class_243 class_243x = class_243.method_1019(F);
         if (!y.XAsBoolean(Lk.XAsL6(class_243x).rAsVec3d(), arg2, arg1)) {
            float f4 = (float)(d0 / 2.0) * 0.8F;

            for (float f5 = -f4; f5 <= f4; f5 += 0.1F) {
               for (float f6 = -f4; f6 <= f4; f6 += 0.1F) {
                  for (float f7 = (float)(PDoubleOps * 0.8999999761581421); f7 >= PDoubleOps * 0.30000001192092896; f7 -= 0.1F) {
                     class_243 class_243xx = class_243.method_1031(f5, f7, f6);
                     if (y.XAsBoolean(Lk.XAsL6(class_243xx).rAsVec3d(), arg2, arg1)) {
                        F = new class_243(f5, f7, f6);
                        return class_243.method_1019(F);
                     }
                  }
               }
            }
         }

         return class_243x;
      }
   }

   public static class_243 aAsVec3d(class_238 arg0, class_243 arg1, double arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (arg1 != null && class_310.field_1724 != null && class_310.field_1687 != null) {
         if (EAsBoolean(arg0, arg1, arg2)) {
            return arg1;
         } else {
            class_243 class_243 = null;
            double d0 = 1.7976931348623157E308;

            for (double PDoubleOps = arg0.field_1323; PDoubleOps <= arg0.field_1320; PDoubleOps += 0.12) {
               for (double d2 = arg0.field_1322; d2 <= arg0.field_1325; d2 += 0.12) {
                  for (double d3 = arg0.field_1321; d3 <= arg0.field_1324; d3 += 0.12) {
                     class_243 class_243x = new class_243(PDoubleOps, d2, d3);
                     if (EAsBoolean(arg0, class_243x, arg2)) {
                        double VoidPredicate3 = class_243x.method_1025(arg1);
                        if (VoidPredicate3 < d0) {
                           d0 = VoidPredicate3;
                           class_243 = class_243x;
                        }
                     }
                  }
               }
            }

            return class_243 != null ? class_243 : arg1;
         }
      } else {
         return arg1;
      }
   }

   private static boolean EAsBoolean(class_238 arg0, class_243 arg1, double arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 == null) {
         return false;
      } else {
         class_243 class_243 = class_310.field_1724.method_33571();
         double d0 = class_243.method_1022(arg1);
         if (d0 > arg2) {
            return false;
         } else {
            class_243 class_243x = arg1.method_1020(class_243).method_1029();
            if (!y.XAsBoolean(class_243x, d0 + 0.2, arg0)) {
               return false;
            } else {
               class_3965 class_3965 = class_310.field_1687
                  .method_17742(new class_3959(class_243, arg1, class_3960.field_17558, class_242.field_1348, class_310.field_1724));
               return class_3965 == null
                  || class_3965.method_17783() == class_240.field_1333
                  || class_243.method_1025(class_3965.method_17784()) >= class_243.method_1025(arg1) - 1.0E-4;
            }
         }
      }
   }

   private static float mAsFloat(float arg0, float arg1) {
      return (float)(ThreadLocalRandom.current().nextDouble() * (arg1 - arg0) + arg0);
   }
}

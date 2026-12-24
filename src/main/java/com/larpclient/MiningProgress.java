package com.larpclient;

import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1268;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class MiningProgress {
   private static WorldModule y;
   private static class_2338 W;
   private static Object S;
   private static Object Y;
   private static int e = -1;
   private static int U = -1;
   private static int o;
   private static class_1799 b = class_1799.field_8037;
   private static boolean z;

   public static boolean VAsBoolean(class_2338 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1687 != null
         && class_310.field_1724 != null
         && class_310.field_1687.method_22340(arg0)
         && !class_310.field_1687.method_31606(arg0)
         && class_310.field_1687.method_8621().method_11952(arg0)) {
         class_2680 class_2680 = class_310.field_1687.method_8320(arg0);
         return !class_2680.method_26215() && class_2680.method_26227().method_15769() && class_2680.method_26214(class_310.field_1687, arg0) >= 0.0F;
      } else {
         return false;
      }
   }

   public static class_3965 PAsBlockHitResult(class_2338 arg0, double arg1) {
      return BAsBlockHitResult(null, arg0, arg1);
   }

   static class_3965 BAsBlockHitResult(WorldModule arg0, class_2338 arg1, double arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!BlockPlaceQueue.tAsBoolean(arg0)) {
         return null;
      } else {
         class_243 class_243 = class_310.field_1724.method_33571();
         double d0 = Math.min(arg2, class_310.field_1724.method_55754());
         class_265 class_265 = class_310.field_1687.method_8320(arg1).method_26218(class_310.field_1687, arg1);
         ArrayList arraylist = new ArrayList();
         if (!class_265.method_1110()) {
            arraylist.add(class_265.method_1107().method_1005().method_1031(arg1.method_10263(), arg1.method_10264(), arg1.method_10260()));
         }

         for (class_2350 class_2350 : class_2350.values()) {
            arraylist.addAll(BlockPlacementController.HAsList(arg1, class_2350));
         }

         for (Object _o : arraylist) {
            class_243 class_243x = (class_243)_o;
            class_243 class_243xx = class_243x.method_1020(class_243);
            if (!(class_243xx.method_1027() > d0 * d0)) {
               class_3965 class_3965 = class_310.field_1687
                  .method_17742(
                     new class_3959(
                        class_243,
                        class_243.method_1019(class_243xx.method_1029().method_1021(d0)),
                        class_3960.field_17559,
                        class_242.field_1348,
                        class_310.field_1724
                     )
                  );
               if (class_3965.method_17783() == class_240.field_1332 && class_3965.method_17777().equals(arg1)) {
                  return class_3965;
               }
            }
         }

         return null;
      }
   }

   static boolean NAsBoolean(class_2338 arg0, class_243 arg1, double arg2) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_243 class_243 = class_310.field_1724.method_33571();
      class_243 class_243x = arg1.method_1020(class_243);
      double d0 = Math.min(arg2, class_310.field_1724.method_55754());
      if (!(class_243x.method_1027() > d0 * d0) && !(class_243x.method_1027() < 1.0E-8)) {
         class_3965 class_3965 = class_310.field_1687
            .method_17742(
               new class_3959(
                  class_243,
                  class_243.method_1019(class_243x.method_1029().method_1021(d0)),
                  class_3960.field_17559,
                  class_242.field_1348,
                  class_310.field_1724
               )
            );
         return class_3965.method_17783() == class_240.field_1332 && class_3965.method_17777().equals(arg0);
      } else {
         return false;
      }
   }

   static class_3965 NAsBlockHitResult(class_2338 arg0, double arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_243 class_243 = class_310.field_1724.method_33571();
      class_3965 class_3965 = class_310.field_1687
         .method_17742(
            new class_3959(
               class_243,
               class_243.method_1019(class_310.field_1724.method_5720().method_1021(Math.min(arg1, class_310.field_1724.method_55754()))),
               class_3960.field_17559,
               class_242.field_1348,
               class_310.field_1724
            )
         );
      return class_3965.method_17783() == class_240.field_1332 && class_3965.method_17777().equals(arg0) ? class_3965 : null;
   }

   static boolean UAsBoolean(WorldModule arg0, class_2338 arg1, double arg2, boolean arg4, float arg5, boolean arg6, BooleanSupplier arg7) {
      if (arg0.fAsBoolean() && VAsBoolean(arg1)) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_2338 class_2338 = arg1.method_10062();
         class_638 class_638 = class_310.field_1687;
         class_746 class_746 = class_310.field_1724;
         int i = class_310.field_1724.field_6012;
         class_2680 class_2680 = class_310.field_1687.method_8320(class_2338);
         BooleanSupplier booleansupplier = () -> arg0.fAsBoolean()
            && arg7.getAsBoolean()
            && BlockPlacementController.rAsBoolean(
               class_638, class_310.field_1687, class_746, class_310.field_1724, i, class_310.field_1724 == null ? -10 : class_310.field_1724.field_6012
            )
            && VAsBoolean(class_2338)
            && class_310.field_1687.method_8320(class_2338).equals(class_2680)
            && class_310.field_1724.method_33571().method_1025(class_243.method_24953(class_2338)) <= arg2 * arg2;
         class_3965 class_3965 = arg4 ? BAsBlockHitResult(arg0, class_2338, arg2) : null;
         if (arg4 && class_3965 == null) {
            cAsVoid(arg0);
            return false;
         } else {
            if (arg4 && BlockPlaceQueue.nAsBoolean(arg0)) {
               arg0.aimAt(class_3965.method_17784(), arg5);
            }

            BlockPlaceQueue.UAsVoid(
               arg0,
               () -> {
                  if (booleansupplier.getAsBoolean()) {
                     class_3965 class_3965x = arg4 ? NAsBlockHitResult(class_2338, arg2) : null;
                     if (!arg4 || class_3965x != null) {
                        if (y != null && y != arg0) {
                           cAsVoid(y);
                        }

                        if (y != null && class_310.field_1724.method_31548().method_67532() != U) {
                           cAsVoid(arg0);
                        } else {
                           if (y == null) {
                              y = arg0;
                              S = class_310.field_1687;
                              Y = class_310.field_1724;
                              e = class_310.field_1724.method_31548().method_67532();
                           }

                           if (!class_2338.equals(W)) {
                              if (W != null) {
                                 ClientLog.XAsVoid(
                                    arg0.getName(), "Next block {}, {}, {}", class_2338.method_10263(), class_2338.method_10264(), class_2338.method_10260()
                                 );
                              }

                              W = class_2338;
                              U = arg6 ? DAsInt(class_2680) : class_310.field_1724.method_31548().method_67532();
                              b = class_310.field_1724.method_31548().method_5438(U);
                           }

                           if (arg6) {
                              class_310.field_1724.method_31548().method_61496(U);
                           }

                           o = class_310.field_1724.field_6012;
                           class_2350 class_2350 = class_3965x == null ? net.minecraft.class_2350.field_11036 : class_3965x.method_17780();
                           if (class_310.field_1761.method_2902(class_2338, class_2350)) {
                              class_310.field_1687.method_74254(class_2338, class_2350);
                              class_310.field_1724.method_6104(class_1268.field_5808);
                           }

                           arg0.SAsVoid("Mining " + class_2338.method_10263() + ", " + class_2338.method_10264() + ", " + class_2338.method_10260());
                        }
                     }
                  }
               },
               () -> booleansupplier.getAsBoolean() && (!arg4 || NAsBlockHitResult(class_2338, arg2) != null)
            );
            return true;
         }
      } else {
         cAsVoid(arg0);
         return false;
      }
   }

   private static int DAsInt(class_2680 arg0) {
      class_1661 class_1661 = class_310.method_1551().field_1724.method_31548();
      int i = class_1661.method_67532();
      float f = class_1661.method_5438(i).method_7924(arg0) + (class_1661.method_5438(i).method_7951(arg0) ? 1000 : 0);

      for (int j = 0; j < 9; j++) {
         class_1799 class_1799 = class_1661.method_5438(j);
         float f1 = class_1799.method_7924(arg0);
         if (class_1799.method_7951(arg0)) {
            f1 += 1000.0F;
         }

         if (f1 > f) {
            f = f1;
            i = j;
         }
      }

      return i;
   }

   public static boolean ZAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return !z
         && y != null
         && y.fAsBoolean()
         && class_310.field_1687 == S
         && class_310.field_1724 == Y
         && class_310.field_1724.field_6012 - o <= 1
         && VAsBoolean(W)
         && class_310.field_1724.method_31548().method_67532() == U;
   }

   public static void cAsVoid(Module arg0) {
      if (y == arg0) {
         class_310 class_310 = net.minecraft.class_310.method_1551();

         try {
            z = true;
            if (class_310.field_1687 == S && class_310.field_1724 == Y && class_310.field_1761 != null) {
               if (!class_310.field_1690.field_1886.method_1434()) {
                  class_310.field_1761.method_2925();
               }

               if (!class_310.field_1690.field_1886.method_1434()
                  && U != e
                  && class_310.field_1724.method_31548().method_67532() == U
                  && class_310.field_1724.method_31548().method_5438(U) == b) {
                  class_310.field_1724.method_31548().method_61496(e);
               }
            }
         } finally {
            z = false;
            y = null;
            W = null;
            S = null;
            Y = null;
            e = -1;
            U = -1;
            b = class_1799.field_8037;
         }
      }
   }

   private MiningProgress() {
   }
}

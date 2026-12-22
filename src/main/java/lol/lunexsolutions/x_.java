package lol.lunexsolutions;

import net.minecraft.class_2338;
import net.minecraft.class_238;

public final class x_ {
   public static final int A = 4;

   public static boolean zAsBoolean(class_2338 arg0, int arg1, x_.Type_e arg2) {
      int i = arg1 == 1 ? 1 : 0;
      int j = arg1 == 2 ? 1 : 0;
      int k = arg1 == 0 ? 1 : 3;

      for (int l = 0; l < k; l++) {
         class_2338 class_2338 = arg0.method_10069(i * l, 0, j * l);
         if (arg2.GAsX__Type_m(class_2338) != x_.Type_m.OPEN) {
            return false;
         }

         if (arg1 != 2 && (arg2.GAsX__Type_m(class_2338.method_10095()) != x_.Type_m.FULL || arg2.GAsX__Type_m(class_2338.method_10072()) != x_.Type_m.FULL)) {
            return false;
         }

         if (arg1 != 1 && (arg2.GAsX__Type_m(class_2338.method_10078()) != x_.Type_m.FULL || arg2.GAsX__Type_m(class_2338.method_10067()) != x_.Type_m.FULL)) {
            return false;
         }
      }

      return arg1 == 0
         || arg2.GAsX__Type_m(arg0.method_10069(-i, 0, -j)) == x_.Type_m.FULL && arg2.GAsX__Type_m(arg0.method_10069(i * 3, 0, j * 3)) == x_.Type_m.FULL;
   }

   public static int LAsInt(class_2338 arg0, int arg1, x_.Type_e arg2) {
      if (arg0.method_10264() <= arg1 - 3 && arg2.GAsX__Type_m(arg0) == x_.Type_m.OPEN) {
         for (int i = 0; i < 3; i++) {
            byte AuraEffectDispatcher = 1;

            for (int j = 0; j < 4; j++) {
               if (!zAsBoolean(arg0.method_10086(j), i, arg2)) {
                  AuraEffectDispatcher = 0;
                  break;
               }
            }

            if (AuraEffectDispatcher != 0) {
               return i;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static class_238 BAsBox(class_2338 arg0, int arg1) {
      return new class_238(
         arg0.method_10263(),
         arg0.method_10264(),
         arg0.method_10260(),
         arg0.method_10263() + (arg1 == 1 ? 3 : 1),
         arg0.method_10264() + 4,
         arg0.method_10260() + (arg1 == 2 ? 3 : 1)
      );
   }

   private x_() {
   }

   @FunctionalInterface
   public interface Type_e {
      x_.Type_m GAsX__Type_m(class_2338 arg1);
   }

   public static enum Type_m {
      OPEN,
      FULL,
      UNKNOWN;
   }
}

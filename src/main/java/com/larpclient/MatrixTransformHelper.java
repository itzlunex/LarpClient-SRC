package com.larpclient;

import net.minecraft.class_2338;
import net.minecraft.class_238;

public final class MatrixTransformHelper {
   public static final int A = 4;

   public static boolean zAsBoolean(class_2338 arg0, int arg1, MatrixTransformHelper.Type_e arg2) {
      int i = arg1 == 1 ? 1 : 0;
      int j = arg1 == 2 ? 1 : 0;
      int k = arg1 == 0 ? 1 : 3;

      for (int l = 0; l < k; l++) {
         class_2338 class_2338 = arg0.method_10069(i * l, 0, j * l);
         if (arg2.GAsX__Type_m(class_2338) != MatrixTransformHelper.Type_m.OPEN) {
            return false;
         }

         if (arg1 != 2 && (arg2.GAsX__Type_m(class_2338.method_10095()) != MatrixTransformHelper.Type_m.FULL || arg2.GAsX__Type_m(class_2338.method_10072()) != MatrixTransformHelper.Type_m.FULL)) {
            return false;
         }

         if (arg1 != 1 && (arg2.GAsX__Type_m(class_2338.method_10078()) != MatrixTransformHelper.Type_m.FULL || arg2.GAsX__Type_m(class_2338.method_10067()) != MatrixTransformHelper.Type_m.FULL)) {
            return false;
         }
      }

      return arg1 == 0
         || arg2.GAsX__Type_m(arg0.method_10069(-i, 0, -j)) == MatrixTransformHelper.Type_m.FULL && arg2.GAsX__Type_m(arg0.method_10069(i * 3, 0, j * 3)) == MatrixTransformHelper.Type_m.FULL;
   }

   public static int LAsInt(class_2338 arg0, int arg1, MatrixTransformHelper.Type_e arg2) {
      if (arg0.method_10264() <= arg1 - 3 && arg2.GAsX__Type_m(arg0) == MatrixTransformHelper.Type_m.OPEN) {
         for (int i = 0; i < 3; i++) {
            byte b0 = 1;

            for (int j = 0; j < 4; j++) {
               if (!zAsBoolean(arg0.method_10086(j), i, arg2)) {
                  b0 = 0;
                  break;
               }
            }

            if (b0 != 0) {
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

   private MatrixTransformHelper() {
   }

   @FunctionalInterface
   public interface Type_e {
      MatrixTransformHelper.Type_m GAsX__Type_m(class_2338 arg1);
   }

   public static enum Type_m {
      OPEN,
      FULL,
      UNKNOWN;
   }
}

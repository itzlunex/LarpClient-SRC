package com.larpclient;

import java.util.ArrayList;
import java.util.List;

public final class LightLayerValidator {
   public static boolean tAsBoolean(int arg0, int arg1) {
      return arg0 > 0 && arg0 > arg1;
   }

   public static int bAsInt(int arg0, int arg1) {
      float f = Math.clamp(arg0 / 15.0F, 0.0F, 1.0F);
      return Math.clamp((long)arg1, 0, 255) << 24 | Math.round(50.0F + 150.0F * f) << 16 | Math.round(130.0F * f) << 8 | Math.round(70.0F + 185.0F * f);
   }

   public static List<LightLayerValidator.Type_p> lAsList(byte[] arg0, int arg1, int arg2, int arg3) {
      if (arg0.length % 256 != 0) {
         throw new IllegalArgumentException("Incomplete light layers");
      } else {
         ArrayList arraylist = new ArrayList();
         int i = 0;

         while (i < arg0.length) {
            int j = arg0[i] & 15;
            int k = i;
            if (j == 0) {
               i++;
            } else {
               do {
                  i++;
               } while ((i & 15) != 0 && i < arg0.length && arg0[i] == j);

               arraylist.add(new LightLayerValidator.Type_p(arg1 * 16 + (k & 15), arg3 + (k >> 8), arg2 * 16 + (k >> 4 & 15), i - k, j));
            }
         }

         return List.copyOf(arraylist);
      }
   }

   private LightLayerValidator() {
   }

   public record Type_p(int x, int y, int z, int length, int light) {
   }
}

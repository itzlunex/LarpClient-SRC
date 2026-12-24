package com.larpclient;

import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class GuiTooltipHelper {
   private static final long K = 5000L;
   private static final long S = 2000L;
   private static final long G = 1500L;
   private static long l;
   private static long x;
   private static long g;
   private static long r;
   private static long y;
   private static class_2561 Q;

   private GuiTooltipHelper() {
   }

   public static void qAsVoid(long arg0) {
      Q = class_2561.method_43470("$ ")
         .method_27692(class_124.field_1060)
         .method_10852(class_2561.method_43470(" " + AuctionMenuText.mAsString(arg0)).method_27692(class_124.field_1068));
      long i = System.currentTimeMillis();
      long j = TickRateTracker.DAsLong();
      x = i + 2000L;
      l = i + 5000L + j;
      r = i + j;
      y = 0L;
      TickRateTracker.UAsVoid(j, () -> {
         if (Q != null && System.currentTimeMillis() < l) {
            TAsVoid();
            class_746 class_746 = class_310.method_1551().field_1724;
            if (class_746 != null) {
               ChatMessages.RAsVoid(Q, false);
            }
         }
      });
   }

   public static void IAsVoid() {
      Q = null;
      g = 0L;
      x = 0L;
      l = 0L;
   }

   public static void eAsVoid() {
      if (Q == null || System.currentTimeMillis() >= l) {
         Q = null;
      } else if (System.currentTimeMillis() >= r && System.currentTimeMillis() - y >= 1500L) {
         TAsVoid();
      }
   }

   public static void jAsVoid(long arg0) {
      g = System.currentTimeMillis() + arg0;
   }

   public static boolean KAsBoolean(class_2561 arg0, boolean arg1) {
      return Q != null && System.currentTimeMillis() < x || System.currentTimeMillis() < g;
   }

   private static void TAsVoid() {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 != null && Q != null) {
         ChatMessages.RAsVoid(Q, true);
         y = System.currentTimeMillis();
      }
   }
}

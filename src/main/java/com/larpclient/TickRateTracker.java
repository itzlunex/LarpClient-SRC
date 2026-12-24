package com.larpclient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public final class TickRateTracker {
   private static final List<TickRateTracker.Type_q> O = new ArrayList<>();

   private TickRateTracker() {
   }

   public static long DAsLong() {
      return 250L + ThreadLocalRandom.current().nextLong(500L);
   }

   public static void UAsVoid(long arg0, Runnable arg2) {
      O.add(new TickRateTracker.Type_q(System.currentTimeMillis() + Math.max(0L, arg0), arg2));
   }

   public static void eAsVoid() {
      O.clear();
   }

   public static void tAsVoid() {
      if (!O.isEmpty()) {
         long i = System.currentTimeMillis();
         ArrayList arraylist = new ArrayList();
         O.removeIf(arg3 -> {
            if (arg3.at <= i) {
               arraylist.add(arg3);
               return true;
            } else {
               return false;
            }
         });

         for (Object _o : arraylist) {
            TickRateTracker.Type_q al$type_q = (TickRateTracker.Type_q)_o;
            al$type_q.action.run();
         }
      }
   }

   private record Type_q(long at, Runnable action) {
   }
}

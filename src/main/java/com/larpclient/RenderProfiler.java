package com.larpclient;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class RenderProfiler {
   private static final Map<String, Double> Z = new LinkedHashMap<>();
   private static final Map<String, Long> n = new LinkedHashMap<>();
   private static final Map<String, Long> o = new LinkedHashMap<>();

   public static void YAsVoid(String arg0, long arg1) {
      if (Boolean.getBoolean("larp.debug")) {
         n.put(arg0, arg1);
      }
   }

   public static void FAsVoid(String arg0, long arg1) {
      if (Boolean.getBoolean("larp.debug")) {
         n.merge(arg0, arg1, Long::sum);
      }
   }

   public static void sAsVoid() {
      o.clear();
      if (Boolean.getBoolean("larp.debug")) {
         o.putAll(n);
      }

      n.clear();
   }

   public static Map<String, Long> gAsMap() {
      return Collections.unmodifiableMap(o.isEmpty() ? n : o);
   }

   public static long RAsLong() {
      return Boolean.getBoolean("larp.debug") ? System.nanoTime() : 0L;
   }

   public static void aAsVoid(String arg0, long arg1) {
      if (arg1 != 0L) {
         Z.merge(arg0, (System.nanoTime() - arg1) / 1000000.0, (var0x, var1x) -> var0x * 0.9 + var1x * 0.1);
      }
   }

   public static Map<String, Double> pAsMap() {
      return Collections.unmodifiableMap(Z);
   }
}

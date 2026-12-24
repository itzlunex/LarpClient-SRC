package com.larpclient;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.LongPredicate;

public final class WorldColorHelper {
   private final Map<Long, WorldColorHelper.Type_v> q = new HashMap<>();
   private final Map<Long, WorldColorHelper.Type_v> l = new HashMap<>();
   private final Map<Long, Long> t = new HashMap<>();
   private final LinkedHashMap<Long, Long> C = new LinkedHashMap<>();
   public static final int w = 1024;
   private static final long S = 1200L;
   private static final long H = 6000L;

   public Map<Long, WorldColorHelper.Type_v> EAsMap() {
      return Map.copyOf(this.q);
   }

   public void GAsVoid(long arg1) {
      this.t.remove(arg1);
   }

   public Map<Long, WorldColorHelper.Type_v> CAsMap() {
      return Map.copyOf(this.l);
   }

   public int lAsInt() {
      return this.l.size();
   }

   public int wAsInt() {
      return this.t.size();
   }

   public int MAsInt() {
      return this.C.size();
   }

   public boolean iAsBoolean(long arg1, long arg3, long arg5) {
      Long olong = this.t.get(arg1);
      return olong == null || arg3 - olong >= arg5;
   }

   public boolean PAsBoolean(long arg1, WorldColorHelper.Type_v arg3, boolean arg4, long arg5) {
      if (this.q.size() >= 1024 && !this.q.containsKey(arg1)) {
         return false;
      } else {
         this.t.put(arg1, arg5);
         this.q.put(arg1, arg3);
         return this.jAsBoolean(arg1, arg3, arg4, arg5);
      }
   }

   public boolean jAsBoolean(long arg1, WorldColorHelper.Type_v arg3, boolean arg4, long arg5) {
      if (!this.q.containsKey(arg1)) {
         return false;
      } else if (!arg4) {
         this.l.remove(arg1);
         return false;
      } else {
         int i = this.l.put(arg1, arg3) == null ? 1 : 0;
         Long olong = this.C.get(arg1);
         if (i != 0 && (olong == null || arg5 - olong >= 1200L)) {
            this.C.remove(arg1);
            this.C.put(arg1, arg5);

            while (this.C.size() > 1024) {
               this.C.remove(this.C.keySet().iterator().next());
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public void rAsVoid(long arg1) {
      this.l.remove(arg1);
      this.q.remove(arg1);
      this.t.remove(arg1);
   }

   public void JAsVoid(LongPredicate arg1, long arg2) {
      this.q.keySet().removeIf(var1xx -> !arg1.test(var1xx));
      this.l.keySet().removeIf(var1xx -> !arg1.test(var1xx));
      this.t.keySet().removeIf(var1xx -> !arg1.test(var1xx));
      this.C.values().removeIf(var2xx -> arg2 - var2xx >= 6000L);
   }

   public void EAsVoid() {
      this.q.clear();
      this.l.clear();
      this.t.clear();
      this.C.clear();
   }

   public record Type_g(int x, int y, int z, boolean trial, String name) {
   }

   public record Type_v(int mature, int buds, int spawners, int sampleY, PlacementSearchMode base, GrowthClueSummary sus, List<WorldColorHelper.Type_g> hits) {
      public Type_v(int mature, int buds, int spawners, int sampleY, PlacementSearchMode base, GrowthClueSummary sus, List<WorldColorHelper.Type_g> hits) {
         hits = List.copyOf(hits);
         this.mature = mature;
         this.buds = buds;
         this.spawners = spawners;
         this.sampleY = sampleY;
         this.base = base;
         this.sus = sus;
         this.hits = hits;
      }

      public Type_v(int arg1, int arg2, int arg3, int arg4, PlacementSearchMode arg5) {
         this(arg1, arg2, arg3, arg4, arg5, GrowthClueSummary.EMPTY, List.of());
      }

      public Type_v(int arg1, int arg2, int arg3, int arg4) {
         this(arg1, arg2, arg3, arg4, PlacementSearchMode.EMPTY);
      }

      public boolean matureAmethyst(int arg1, int arg2) {
         long i = (long)this.mature + this.buds;
         return this.mature >= arg1 && i > 0L && this.mature * 100L >= i * arg2;
      }

      public int maturePercent() {
         long i = (long)this.mature + this.buds;
         return i == 0L ? 0 : (int)(this.mature * 100L / i);
      }
   }
}

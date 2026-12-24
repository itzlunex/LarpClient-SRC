package com.larpclient;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Map.Entry;
import java.util.function.Predicate;

public final class VertexFormatHelper {
   public static final int v = 512;
   public static final int x = 256;
   public static final double H = 2.5;
   private final HashMap<Integer, VertexFormatHelper.Type_s> U = new HashMap<>();
   private final HashMap<Integer, VertexFormatHelper.Type_q> G = new HashMap<>();
   private final ArrayList<VertexFormatHelper.Type_e> i = new ArrayList<>();
   private final Random r;

   public VertexFormatHelper(long arg1) {
      this.r = new Random(arg1);
   }

   public void aAsVoid() {
      this.U.clear();
      this.G.clear();
      this.i.clear();
   }

   public int qAsInt() {
      return this.i.size();
   }

   public int YAsInt() {
      return this.U.size();
   }

   public void dAsVoid(int arg1) {
      this.G.remove(arg1);
   }

   public void gAsVoid(int arg1, Object arg2, float arg3, double arg4) {
      if (arg2 != null && Float.isFinite(arg3) && Double.isFinite(arg4) && (this.G.size() < 512 || this.G.containsKey(arg1))) {
         this.G.put(arg1, new VertexFormatHelper.Type_q(arg2, arg4 + 2.5));
         VertexFormatHelper.Type_s xx$type_s = this.U.get(arg1);
         if ((xx$type_s == null || xx$type_s.identity != arg2) && this.U.size() < 512) {
            this.U.put(arg1, new VertexFormatHelper.Type_s(arg2, arg3, arg4));
         }
      }
   }

   public void zAsVoid(int arg1, Object arg2, float arg3, double arg4, double arg6, double arg8, double arg10, boolean arg12, double arg13, double arg15) {
      if (arg2 != null
         && Float.isFinite(arg3)
         && Double.isFinite(arg13)
         && Double.isFinite(arg4)
         && Double.isFinite(arg6)
         && Double.isFinite(arg8)
         && Double.isFinite(arg10)
         && Double.isFinite(arg15)
         && !(arg15 <= 0.0)) {
         VertexFormatHelper.Type_s xx$type_s = this.U.get(arg1);
         if (xx$type_s != null || this.U.size() < 512) {
            this.U.put(arg1, new VertexFormatHelper.Type_s(arg2, arg3, arg13));
            if (xx$type_s != null && xx$type_s.identity == arg2) {
               float f = xx$type_s.value - arg3;
               VertexFormatHelper.Type_q xx$type_q = this.G.get(arg1);
               int i = xx$type_q != null && xx$type_q.identity == arg2 && arg13 <= xx$type_q.until ? 1 : 0;
               if (f > 0.0F && (arg12 || i != 0)) {
                  if (this.i.size() >= 256) {
                     this.i.removeFirst();
                  }

                  this.i
                     .add(
                        new VertexFormatHelper.Type_e(
                           arg2,
                           EAsString(f),
                           f,
                           arg4 + this.r.nextDouble(-0.25, 0.25),
                           arg6 + arg10 * 0.62 + this.r.nextDouble(-0.05, 0.12),
                           arg8 + this.r.nextDouble(-0.25, 0.25),
                           arg13,
                           Math.clamp(arg15, 0.3, 2.5)
                        )
                     );
               }
            } else {
               this.G.remove(arg1);
            }
         }
      }
   }

   public void BAsVoid(double arg1, Predicate<Object> arg3) {
      this.U.entrySet().removeIf(var3xx -> arg1 - var3xx.getValue().seen > 2.5 || arg3.test(var3xx.getValue().identity));
      this.G.entrySet().removeIf(var3xx -> arg1 > var3xx.getValue().until || arg3.test(var3xx.getValue().identity));
      this.i.removeIf(var3xx -> arg1 - var3xx.born >= var3xx.lifetime || arg3.test(var3xx.owner));
   }

   public List<VertexFormatHelper.Type_b> vAsList(double arg1) {
      ArrayList arraylist = new ArrayList(this.i.size());

      for (VertexFormatHelper.Type_e xx$type_e : this.i) {
         double d0 = Math.clamp((arg1 - xx$type_e.born) / xx$type_e.lifetime, 0.0, 1.0);
         if (!(d0 >= 1.0)) {
            arraylist.add(new VertexFormatHelper.Type_b(xx$type_e.text, xx$type_e.damage, xx$type_e.x, xx$type_e.y + d0 * 0.55, xx$type_e.z, 1.0 - d0, 1.0 + 0.12 * (1.0 - d0)));
         }
      }

      return List.copyOf(arraylist);
   }

   public static String EAsString(float arg0) {
      return BigDecimal.valueOf((double)arg0).setScale(1, RoundingMode.HALF_UP).toPlainString();
   }

   public static int UAsInt(float arg0) {
      return arg0 >= 5.0F ? -48060 : (arg0 >= 3.0F ? -22016 : (arg0 >= 1.0F ? -171 : -11141291));
   }

   public record Type_b(String text, float damage, double x, double y, double z, double opacity, double scale) {
   }

   private record Type_e(Object owner, String text, float damage, double x, double y, double z, double born, double lifetime) {
   }

   private record Type_q(Object identity, double until) {
   }

   private record Type_s(Object identity, float value, double seen) {
   }
}

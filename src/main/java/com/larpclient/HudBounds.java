package com.larpclient;

import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public final class HudBounds {
   public static HudBounds.Type_p XAsD7_Type_p(HudBounds.Type_p arg0, int arg1, int arg2) {
      return new HudBounds.Type_p(LAsInt(arg0.x() + arg0.width() - 4, 8, arg1), LAsInt(arg0.y() + arg0.height() - 4, 8, arg2), Math.min(8, arg1), Math.min(8, arg2));
   }

   public static int LAsInt(int arg0, int arg1, int arg2) {
      return Math.clamp((long)arg0, 0, Math.max(0, arg2 - arg1));
   }

   public static HudBounds.Type_e iAsD7_Type_e(int arg0, int arg1, int arg2, boolean arg3, boolean arg4, int arg5) {
      int i = Math.max(0, arg2 - arg1);
      int j = LAsInt(arg0, arg1, arg2);
      if (arg3) {
         int[] aint = new int[]{0, i / 2, i};
         int[] aint1 = new int[]{0, arg2 / 2, arg2};

         for (int k = 0; k < aint.length; k++) {
            if (arg5 == aint1[k] && Math.abs(arg0 - aint[k]) <= 7) {
               return new HudBounds.Type_e(aint[k], aint1[k]);
            }
         }

         int k1 = -1;
         int l = 5;

         for (int i1 = 0; i1 < aint.length; i1++) {
            int j1 = Math.abs(arg0 - aint[i1]);
            if (j1 < l) {
               k1 = i1;
               l = j1;
            }
         }

         if (k1 >= 0) {
            return new HudBounds.Type_e(aint[k1], aint1[k1]);
         }
      }

      if (arg4) {
         j = LAsInt((int)Math.round(j / 8.0) * 8, arg1, arg2);
      }

      return new HudBounds.Type_e(j, -1);
   }

   public static HudBounds.Type_p MAsD7_Type_p(HudBounds.Type_p arg0, int arg1, int arg2, int arg3, int arg4, List<HudBounds.Type_p> arg5) {
      int i = Math.min(arg1, Math.max(1, arg3 - 4));
      int j = LAsInt(arg0.x, i, arg3);
      HudBounds.Type_p[] ad7$type_p = new HudBounds.Type_p[]{
         new HudBounds.Type_p(j, arg0.y - arg2 - 3, i, arg2),
         new HudBounds.Type_p(j, arg0.y + arg0.height + 3, i, arg2),
         new HudBounds.Type_p(arg0.x + arg0.width + 3, LAsInt(arg0.y, arg2, arg4), i, arg2),
         new HudBounds.Type_p(arg0.x - i - 3, LAsInt(arg0.y, arg2, arg4), i, arg2)
      };

      for (HudBounds.Type_p d7$type_p : ad7$type_p) {
         if (d7$type_p.x >= 0
            && d7$type_p.y >= 0
            && d7$type_p.x + d7$type_p.width <= arg3
            && d7$type_p.y + d7$type_p.height <= arg4
            && !d7$type_p.intersects(arg0)
            && arg5.stream().noneMatch(d7$type_p::intersects)) {
            return d7$type_p;
         }
      }

      return null;
   }

   public static double BAsDouble(double arg0, double arg2, int arg4) {
      return arg0 * arg4 / Math.max(1.0, arg2);
   }

   public static <T> T lAsObject(List<T> arg0, Predicate<T> arg1, Function<T, HudBounds.Type_p> arg2, double arg3, double arg5) {
      for (int i = arg0.size() - 1; i >= 0; i--) {
         Object object = arg0.get(i);
         if (arg1.test((T)object) && arg2.apply((T)object).contains(arg3, arg5, 12)) {
            return (T)object;
         }
      }

      return null;
   }

   public static boolean oAsBoolean(boolean arg0, boolean arg1, boolean arg2) {
      return arg0 || arg1 || arg2;
   }

   private HudBounds() {
   }

   public record Type_d(int x, int y, int guideX, int guideY) {
   }

   public record Type_e(int position, int guide) {
   }

   public record Type_p(int x, int y, int width, int height) {
      public boolean intersects(HudBounds.Type_p arg1) {
         return this.x < arg1.x + arg1.width && this.x + this.width > arg1.x && this.y < arg1.y + arg1.height && this.y + this.height > arg1.y;
      }

      public boolean contains(double arg1, double arg3, int arg5) {
         int i = Math.max(this.width, arg5);
         int j = Math.max(this.height, arg5);
         return arg1 >= this.x - (i - this.width) / 2.0
            && arg1 < this.x + this.width + (i - this.width) / 2.0
            && arg3 >= this.y - (j - this.height) / 2.0
            && arg3 < this.y + this.height + (j - this.height) / 2.0;
      }
   }

   public record Type_q(HudBounds.Type_p bounds, double mouseX, double mouseY, double initialScale) {
      public double scale(double arg1, double arg3) {
         double d0 = Math.max(1, this.bounds.width());
         double d1 = Math.max(1, this.bounds.height());
         double d2 = 1.0 + ((arg1 - this.mouseX) * d0 + (arg3 - this.mouseY) * d1) / (d0 * d0 + d1 * d1);
         return Math.clamp(this.initialScale * d2, 0.5, 2.5);
      }
   }

   public record Type_z(double x, double y) {
      public HudBounds.Type_d move(double arg1, double arg3, HudBounds.Type_p arg5, int arg6, int arg7, boolean arg8, boolean arg9, boolean arg10, int arg11, int arg12) {
         HudBounds.Type_e d7$type_e = HudBounds.iAsD7_Type_e((int)Math.round(arg1 - this.x), arg5.width, arg6, arg8 && !arg10, arg9 && !arg10, arg11);
         HudBounds.Type_e d7$type_ex = HudBounds.iAsD7_Type_e((int)Math.round(arg3 - this.y), arg5.height, arg7, arg8 && !arg10, arg9 && !arg10, arg12);
         return new HudBounds.Type_d(d7$type_e.position, d7$type_ex.position, d7$type_e.guide, d7$type_ex.guide);
      }
   }
}

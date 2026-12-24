package com.larpclient;

import java.util.Arrays;

public final class WorldBlockHelper {
   private String N = "";
   private long[] Q = new long[0];
   private long g;

   public void zAsVoid(String arg1, long arg2, boolean arg4) {
      this.g = arg2;
      if (!arg4) {
         if (!arg1.equals(this.N)) {
            this.Q = new long[arg1.length()];
         }

         this.N = arg1;
         Arrays.fill(this.Q, -9223372036854775808L);
      } else if (!arg1.equals(this.N)) {
         int i = 0;

         while (i < this.N.length() && i < arg1.length() && this.N.codePointAt(i) == arg1.codePointAt(i)) {
            i += Character.charCount(arg1.codePointAt(i));
         }

         int j = this.N.length();

         int k;
         for (k = arg1.length(); j > i && k > i && this.N.codePointBefore(j) == arg1.codePointBefore(k); k -= Character.charCount(arg1.codePointBefore(k))) {
            j -= Character.charCount(this.N.codePointBefore(j));
         }

         long[] along = new long[arg1.length()];
         System.arraycopy(this.Q, 0, along, 0, i);
         Arrays.fill(along, i, k, arg2);
         System.arraycopy(this.Q, j, along, k, this.N.length() - j);
         this.N = arg1;
         this.Q = along;
      }
   }

   public double mAsDouble(int arg1) {
      return arg1 >= 0 && arg1 < this.Q.length && this.Q[arg1] != -9223372036854775808L ? SmoothValue.Type_e.CUBIC_OUT.zAsDouble((this.g - this.Q[arg1]) / 1.8E8) : 1.0;
   }

   public double WAsDouble(int arg1) {
      return 3.0 * (1.0 - this.mAsDouble(arg1));
   }

   public int gAsInt(int arg1, int arg2) {
      int i = arg1 >>> 24;
      if (i == 0) {
         i = 255;
      }

      return arg1 & 16777215 | (int)Math.round(i * (0.4 + 0.6 * this.mAsDouble(arg2))) << 24;
   }

   public boolean BAsBoolean() {
      for (int i = 0; i < this.Q.length; i++) {
         if (this.mAsDouble(i) < 1.0) {
            return true;
         }
      }

      return false;
   }

   public int aAsInt() {
      return this.Q.length;
   }

   public static final class Type_x {
      private int h;

      public Type_x(int arg1) {
         this.h = arg1;
      }

      public int sAsInt(int arg1) {
         int i = this.h;
         this.h = this.h + Character.charCount(arg1);
         return i;
      }
   }
}

package com.larpclient;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntPredicate;

public final class NetworkHandlerHelper {
   public static final double E = 1420.0;
   private static final double D = 150.0;
   private static final double Q = 610.0;
   private static final double j = 720.0;
   private static final double l = 600.0;
   private static final double F = 0.28;
   public static final int C = 12;
   private static final double z = 1.4;
   private final NetworkHandlerHelper.Type_c c;
   private NetworkHandlerHelper.Type_j H;
   private long R = -1L;
   private double A;
   private double v;
   private boolean O;
   private final Set<Integer> i = new HashSet<>();

   private NetworkHandlerHelper(NetworkHandlerHelper.Type_c arg1, boolean arg2) {
      this.c = arg1;
      this.H = arg2 ? NetworkHandlerHelper.Type_j.WAITING : NetworkHandlerHelper.Type_j.ACTIVE;
   }

   public NetworkHandlerHelper.Type_j aAsNc_Type_j() {
      return this.H;
   }

   public boolean LAsBoolean() {
      return this.H == NetworkHandlerHelper.Type_j.WAITING;
   }

   public boolean wAsBoolean() {
      return this.H == NetworkHandlerHelper.Type_j.ACTIVE;
   }

   public double yAsDouble() {
      return this.v;
   }

   public void xAsVoid(long arg1, boolean arg3, boolean arg4) {
      double d0 = this.R >= 0L && arg1 >= this.R && arg1 - this.R <= 500000000L ? (arg1 - this.R) / 1000000.0 : 0.0;
      this.R = arg1;
      if (arg3 && this.O) {
         if (this.LAsBoolean()) {
            this.A += d0;
         } else if (this.H == NetworkHandlerHelper.Type_j.REVEAL) {
            this.v += d0;
         } else if (this.H == NetworkHandlerHelper.Type_j.RETURN) {
            this.v -= d0 * 1.4;
         }
      }

      this.O = arg3;
      if (this.H == NetworkHandlerHelper.Type_j.REVEAL && (!arg4 || this.v >= 1420.0)) {
         this.HAsVoid();
      }

      if (this.H == NetworkHandlerHelper.Type_j.RETURN && (!arg4 || this.v <= 0.0)) {
         this.HAsVoid();
      }
   }

   public boolean RAsBoolean(boolean arg1) {
      if (this.O && this.LAsBoolean()) {
         this.c.Z = true;
         this.H = arg1 ? NetworkHandlerHelper.Type_j.REVEAL : NetworkHandlerHelper.Type_j.ACTIVE;
         this.v = 0.0;
         return true;
      } else {
         return false;
      }
   }

   public boolean BAsBoolean(boolean arg1) {
      if (this.O && this.wAsBoolean()) {
         this.H = arg1 ? NetworkHandlerHelper.Type_j.RETURN : NetworkHandlerHelper.Type_j.WAITING;
         this.v = arg1 ? 1420.0 : 0.0;
         return true;
      } else {
         return false;
      }
   }

   public void HAsVoid() {
      if (this.H == NetworkHandlerHelper.Type_j.RETURN) {
         this.H = NetworkHandlerHelper.Type_j.WAITING;
         this.v = 0.0;
      } else if (!this.LAsBoolean()) {
         this.H = NetworkHandlerHelper.Type_j.ACTIVE;
         this.v = 1420.0;
      }
   }

   public void pAsVoid() {
      this.c.Z = true;
      this.H = NetworkHandlerHelper.Type_j.ACTIVE;
      this.v = 1420.0;
   }

   public boolean LAsBoolean(int arg1) {
      return this.i.add(arg1);
   }

   public boolean ZAsBoolean(int arg1) {
      return this.i.contains(arg1);
   }

   public boolean WAsBoolean(int arg1) {
      return this.i.remove(arg1);
   }

   public void oAsVoid(IntPredicate arg1) {
      this.i.removeIf(var1xx -> !arg1.test(var1xx));
   }

   public static MenuLayout.Type_c FAsD8_Type_c(int arg0, int arg1) {
      int i = Math.min(188, arg0 - 32);
      return new MenuLayout.Type_c((arg0 - i) / 2, (int)(arg1 * 0.48) + NAsInt(arg1) / 2 + 42, i, 28);
   }

   private static int NAsInt(int arg0) {
      return (int)Math.clamp(arg0 * 0.16, 30.0, 86.0);
   }

   public NetworkHandlerHelper.Type_a TAsNc_Type_a(RootMenuLayout arg1, boolean arg2) {
      MenuLayout.Type_c menulayout$type_c = arg1.logo();
      double d0 = arg1.width() / 2.0;
      double d1 = arg1.height() * 0.48;
      double d2 = menulayout$type_c.x() + menulayout$type_c.width() / 2.0;
      double d3 = menulayout$type_c.y() + menulayout$type_c.height() / 2.0;
      double d4 = NAsInt(arg1.height());
      if (this.wAsBoolean()) {
         return new NetworkHandlerHelper.Type_a(d2, d3, menulayout$type_c.width(), 1.0, 0.0);
      } else {
         double d5 = arg2 ? Math.sin(this.A / 1800.0) * 0.025 : 0.0;
         if (this.LAsBoolean()) {
            return new NetworkHandlerHelper.Type_a(d0, d1, d4, 1.0, d5);
         } else {
            double d6 = Math.pow(Math.sin(3.141592653589793 * TAsDouble(this.v / 150.0)), 2.0);
            if (this.v < 150.0) {
               return new NetworkHandlerHelper.Type_a(d0, d1 + 5.0 * d6, d4 * (1.0 + 0.06 * d6), 1.0 - 0.15 * d6, d5 - 0.055 * d6);
            } else {
               double d7 = TAsDouble((this.v - 150.0) / 610.0);
               double d8 = CAsDouble(d7);
               double d9 = Math.sin(3.141592653589793 * d8);
               double d10 = Math.sin(6.283185307179586 * d7) * Math.pow(1.0 - d7, 2.0);
               return new NetworkHandlerHelper.Type_a(
                  d0 + (d2 - d0) * d8 + Math.min(42.0, arg1.width() * 0.06) * d9,
                  d1 + (d3 - d1) * d8 - 24.0 * d9,
                  d4 + (menulayout$type_c.width() - d4) * d8,
                  1.0 + 0.13 * d10,
                  d5 * (1.0 - d8) - 0.28 * d9 + 0.1 * d10
               );
            }
         }
      }
   }

   public NetworkHandlerHelper.Type_h WAsNc_Type_h(RootMenuLayout arg1, boolean arg2) {
      MenuLayout.Type_c menulayout$type_c = arg1.logo();
      MenuLayout.Type_c menulayout$type_c1 = arg1.title();
      NetworkHandlerHelper.Type_a nc$type_a = this.TAsNc_Type_a(arg1, arg2);
      double d0 = nc$type_a.x() + nc$type_a.size() * 0.28;
      if (this.wAsBoolean()) {
         return new NetworkHandlerHelper.Type_h(menulayout$type_c1.x(), 0.0, d0, 1.0);
      } else {
         double d1 = this.LAsBoolean() ? 0.0 : TAsDouble((this.v - 720.0) / 600.0);
         double d2 = 1.0 - Math.pow(1.0 - d1, 3.0);
         double d3 = menulayout$type_c.width() * 0.28 - menulayout$type_c1.width() - 2.0;
         double d4 = menulayout$type_c1.x() - (menulayout$type_c.x() + menulayout$type_c.width() / 2.0);
         double d5 = nc$type_a.y() - (menulayout$type_c.y() + menulayout$type_c.height() / 2.0);
         return new NetworkHandlerHelper.Type_h(nc$type_a.x() + d3 + (d4 - d3) * d2, d5, d0, iAsDouble(d1 / 0.25));
      }
   }

   public NetworkHandlerHelper.Type_q BAsNc_Type_q(boolean arg1) {
      double d0 = this.LAsBoolean() ? 1.0 : 1.0 - iAsDouble(this.v / 150.0);
      return new NetworkHandlerHelper.Type_q(0.0, 0.0, 1.0, 1.0, 0.0, d0);
   }

   public NetworkHandlerHelper.Type_q RAsNc_Type_q(boolean arg1) {
      double d0 = this.LAsBoolean() ? (arg1 ? 0.78 + 0.12 * Math.sin(this.A / 900.0) : 1.0) : 1.0 - iAsDouble(this.v / 110.0);
      return new NetworkHandlerHelper.Type_q(0.0, 0.0, 1.0, 1.0, 0.0, d0);
   }

   public NetworkHandlerHelper.Type_q mAsNc_Type_q(int arg1) {
      return this.OAsNc_Type_q(
         arg1 == 5 ? 960.0 : 700 + arg1 * 70, 440.0, arg1 < 2 ? 27.0 : 16.0, arg1 == 5 ? -10.0 : (arg1 % 2 == 0 ? -7 : 7), arg1 < 2 ? 0.78 : 0.9
      );
   }

   private NetworkHandlerHelper.Type_q OAsNc_Type_q(double arg1, double arg3, double arg5, double arg7, double arg9) {
      if (this.wAsBoolean()) {
         return NetworkHandlerHelper.Type_q.REST;
      } else {
         double d0 = this.LAsBoolean() ? 0.0 : TAsDouble((this.v - arg1) / arg3);
         double d1 = iAsDouble(d0 / 0.42);
         double d2 = jAsDouble(d0);
         double d3 = Math.sin(3.141592653589793 * d0) * (1.0 - d0);
         return new NetworkHandlerHelper.Type_q(arg7 * d3, arg5 * (1.0 - d2), arg9 + (1.0 - arg9) * d2, arg9 + (1.0 - arg9) * d2, 0.022 * arg7 / 10.0 * d3, d1);
      }
   }

   public double BAsDouble() {
      return this.wAsBoolean() ? 1.0 : (this.LAsBoolean() ? 0.12 : 0.12 + 0.88 * CAsDouble((this.v - 110.0) / 820.0));
   }

   public NetworkHandlerHelper.Type_l oAsNc_Type_l(int arg1, RootMenuLayout arg2) {
      double d0 = !this.LAsBoolean() && !this.wAsBoolean() ? TAsDouble((this.v - 180.0 - arg1 % 3 * 20) / 660.0) : 0.0;
      double d1 = arg1 % 2 == 0 ? -1.0 : 1.0;
      double d2 = -0.9 + arg1 / 2.0 * 0.29;
      double d3 = Math.min(arg2.width() * 0.43, 270.0) * (1.0 - Math.pow(1.0 - d0, 3.0));
      double d4 = arg2.width() / 2.0 + d1 * (20.0 + d3 * Math.cos(d2));
      double d5 = arg2.height() * 0.48 + d3 * 0.35 * Math.sin(d2) - 44.0 * Math.sin(3.141592653589793 * d0) + 35.0 * d0 * d0;
      return new NetworkHandlerHelper.Type_l(d4, d5, (3 + arg1 % 3 * 2) * (1.0 - 0.6 * d0), d1 * d0 * 2.3, 0.32 * iAsDouble(d0 / 0.15) * (1.0 - iAsDouble((d0 - 0.35) / 0.65)));
   }

   public static double TAsDouble(double arg0) {
      return Math.clamp(arg0, 0.0, 1.0);
   }

   private static double iAsDouble(double arg0) {
      arg0 = TAsDouble(arg0);
      return arg0 * arg0 * (3.0 - 2.0 * arg0);
   }

   private static double CAsDouble(double arg0) {
      arg0 = TAsDouble(arg0);
      return arg0 * arg0 * arg0 * (arg0 * (arg0 * 6.0 - 15.0) + 10.0);
   }

   private static double jAsDouble(double arg0) {
      arg0 = TAsDouble(arg0);
      double d0 = arg0 - 1.0;
      return 1.0 + 2.4 * d0 * d0 * d0 + 1.4 * d0 * d0;
   }

   public record Type_a(double x, double y, double size, double stretch, double rotation) {
   }

   public static final class Type_c {
      private boolean Z;

      public NetworkHandlerHelper cAsNc() {
         return new NetworkHandlerHelper(this, !this.Z);
      }
   }

   public record Type_h(double x, double lift, double clip, double alpha) {
   }

   public static enum Type_j {
      WAITING,
      REVEAL,
      RETURN,
      ACTIVE;
   }

   public record Type_l(double x, double y, double size, double rotation, double alpha) {
   }

   public record Type_q(double x, double y, double scaleX, double scaleY, double rotation, double alpha) {
      public static final NetworkHandlerHelper.Type_q REST = new NetworkHandlerHelper.Type_q(0.0, 0.0, 1.0, 1.0, 0.0, 1.0);
   }
}

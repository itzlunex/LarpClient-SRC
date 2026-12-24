package com.larpclient;

import java.util.random.RandomGenerator;

public final class EntitySwingHelper {
   private EntitySwingHelper.Type_r Z = EntitySwingHelper.Type_r.IDLE;
   private int Y;
   private int w = 1;

   public EntitySwingHelper.Type_r NAsOe_Type_r() {
      return this.Z;
   }

   public int eAsInt() {
      return this.Y;
   }

   public boolean YAsBoolean() {
      return this.Y >= this.w;
   }

   public boolean wAsBoolean() {
      return this.Y >= this.w + 20;
   }

   public void mAsVoid() {
      if (this.Y < 2147483647) {
         this.Y++;
      }
   }

   public void QAsVoid(EntitySwingHelper.Type_r arg1, int arg2) {
      this.Z = arg1;
      this.w = Math.max(0, arg2);
      this.Y = 0;
   }

   public void CAsVoid() {
      this.QAsVoid(EntitySwingHelper.Type_r.IDLE, 1);
   }

   public static int lAsInt(int arg0, int arg1, boolean arg2, RandomGenerator arg3) {
      int i = Math.min(arg0, arg1);
      int j = Math.max(arg0, arg1);
      return Math.max(0, arg2 ? arg3.nextInt(i, j + 1) + arg3.nextInt(-2, 3) : i);
   }

   public static int SAsInt(int arg0, boolean arg1, RandomGenerator arg2) {
      return Math.max(0, arg0 + (arg1 ? arg2.nextInt(-1, 2) : 0));
   }

   public static boolean mAsBoolean(int arg0, int arg1, long arg2, long arg4) {
      return arg0 != arg1 && arg2 != arg4;
   }

   public static boolean dAsBoolean(String arg0, String arg1) {
      return arg0 != null && arg1 != null && arg0.trim().equalsIgnoreCase(arg1.trim());
   }

   public static boolean vAsBoolean(String arg0) {
      return "lime_stained_glass_pane".equals(arg0) || "green_stained_glass_pane".equals(arg0);
   }

   public static boolean pAsBoolean(String arg0) {
      if (arg0 != null) {
         switch (arg0) {
            case "air":
            case "lime_stained_glass_pane":
            case "green_stained_glass_pane":
            case "red_stained_glass_pane":
            case "black_stained_glass_pane":
            case "gray_stained_glass_pane":
               break;
            default:
               return true;
         }
      }

      return false;
   }

   public static enum Type_r {
      IDLE,
      SEND_COMMAND,
      WAIT_MENU_OPEN,
      FILLING_ITEMS,
      POST_FILL_WAIT,
      CLICK_SELL,
      POST_SELL_WAIT,
      CLOSE_MENU,
      COOLDOWN,
      REOPEN_MENU;
   }

   public static final class Type_z {
      private long f;
      private int j;

      public void qAsVoid(int arg1, long arg2) {
         if (arg1 >= 1 && arg1 <= 5) {
            this.j = arg1;
            this.f = arg2;
         } else {
            throw new IllegalArgumentException("Home slot");
         }
      }

      public int BAsInt(long arg1) {
         if (this.j != 0 && arg1 - this.f >= 1000000000L) {
            int i = this.j;
            this.AAsVoid();
            return i;
         } else {
            return 0;
         }
      }

      public void AAsVoid() {
         this.j = 0;
         this.f = 0L;
      }

      public boolean TAsBoolean() {
         return this.j != 0;
      }
   }
}

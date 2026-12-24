package com.larpclient;

public final class WorldTimeHelper {
   public static WorldTimeHelper.Type_g UAsMk_Type_g(int arg0, boolean arg1, boolean arg2) {
      if (arg1 && arg0 >= 0 && arg0 <= 20) {
         return arg2 ? WorldTimeHelper.Type_g.READY : WorldTimeHelper.Type_g.WAIT;
      } else {
         return WorldTimeHelper.Type_g.CANCEL;
      }
   }

   private WorldTimeHelper() {
   }

   public static enum Type_g {
      CANCEL,
      WAIT,
      READY;
   }
}

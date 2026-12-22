package lol.lunexsolutions;

public final class mk {
   public static mk.Type_g UAsMk_Type_g(int arg0, boolean arg1, boolean arg2) {
      if (arg1 && arg0 >= 0 && arg0 <= 20) {
         return arg2 ? mk.Type_g.READY : mk.Type_g.WAIT;
      } else {
         return mk.Type_g.CANCEL;
      }
   }

   private mk() {
   }

   public static enum Type_g {
      CANCEL,
      WAIT,
      READY;
   }
}

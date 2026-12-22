package lol.lunexsolutions;

public final class Obf_fb9b64dc {
   public static Obf_fb9b64dc.Type_g Obf_fb9b64dc(int arg0, boolean arg1, boolean arg2) {
      if (arg1 && arg0 >= 0 && arg0 <= 20) {
         return arg2 ? Obf_fb9b64dc.Type_g.READY : Obf_fb9b64dc.Type_g.WAIT;
      } else {
         return Obf_fb9b64dc.Type_g.CANCEL;
      }
   }

   private Obf_fb9b64dc() {
   }

   public static enum Type_g {
      CANCEL,
      WAIT,
      READY;
   }
}

package lol.lunexsolutions;

public enum KnifeType {
   BAYONET("Bayonet", "bayonet", 1.0, 6.2, 0.85, 0.0F, 0.0F, 0.0F),
   STILETTO("Stiletto", "stiletto", 1.0, 3.933333333333333, 1.0, 0.0F, 0.0F, 0.0F),
   BUTTERFLY("Butterfly", "butterfly", 0.7666666666666667, 4.1, 1.0, -0.021F, 0.0F, 0.0F),
   WATCH("Luxury Watch", "dress_watch", 0.3, 5.2, 1.0, 0.0F, 0.0F, 0.0F),
   LEDGER("Ledger Nano S", "ledger_nano_s", 1.0, 1.0, 1.0, 0.0F, 0.0F, 0.0F);

   public final String X;
   public final String q;
   public final double F;
   public final double I;
   public final double r;
   public final float Q;
   public final float a;
   public final float d;

   private KnifeType(String arg3, String arg4, double arg5, double arg7, double arg9, float arg11, float arg12, float arg13) {
      this.X = arg3;
      this.q = arg4;
      this.F = arg5;
      this.I = arg7;
      this.r = arg9;
      this.Q = arg11;
      this.a = arg12;
      this.d = arg13;
   }

   public static KnifeType bAsBc(String arg0) {
      for (KnifeType knifetype : values()) {
         if (knifetype.X.equals(arg0)) {
            return knifetype;
         }
      }

      return BAYONET;
   }

   public boolean XAsBoolean() {
      return this == WATCH || this == LEDGER;
   }

   public boolean VAsBoolean() {
      return this != LEDGER;
   }
}

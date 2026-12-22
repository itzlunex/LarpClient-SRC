package lol.lunexsolutions;

public final class BooleanIntCounter {
   public static BloomQuality.Type_w K = BloomQuality.Type_w.Medium;

   public static int jAsInt(int arg0) {
      if (arg0 <= 0) {
         return 0;
      } else {
         double d0 = switch (K) {
            case Off, Medium -> 0.7;
            case Low -> 0.45;
            case High -> 0.9;
            case Ultra -> 1.0;
         };
         return Math.max(1, (int)Math.ceil(arg0 * d0));
      }
   }

   public static boolean kAsBoolean() {
      return K.ordinal() >= BloomQuality.Type_w.Medium.ordinal();
   }

   private BooleanIntCounter() {
   }
}

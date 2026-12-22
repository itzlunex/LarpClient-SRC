package lol.lunexsolutions;

public enum CinematicQuality {
   SUBTLE(5.0, 48, 12.0, 0.6, 0.38, 12, 0.32),
   BALANCED(8.0, 96, 16.0, 0.82, 0.55, 18, 0.44),
   CINEMATIC(10.0, 128, 18.0, 0.94, 0.65, 24, 0.5);

   public final double S;
   public final double T;
   public final double n;
   public final double s;
   public final double l;
   public final int t;
   public final int j;

   private CinematicQuality(double arg3, int arg5, double arg6, double arg8, double arg10, int arg12, double arg13) {
      this.S = arg3;
      this.t = arg5;
      this.T = arg6;
      this.n = arg8;
      this.s = arg10;
      this.j = arg12;
      this.l = arg13;
   }

   public int IntegerHelper() {
      return Math.min(this.t, BooleanIntCounter.jAsInt(this.t));
   }

   public int EAsInt() {
      return Math.max(8, BooleanIntCounter.jAsInt(this.j));
   }

   public boolean dAsBoolean() {
      return BooleanIntCounter.K != BloomQuality.Type_w.Off;
   }

   public static CinematicQuality xAsM7(String arg0) {
      return switch (arg0) {
         case "Subtle" -> SUBTLE;
         case "Cinematic" -> CINEMATIC;
         default -> BALANCED;
      };
   }
}

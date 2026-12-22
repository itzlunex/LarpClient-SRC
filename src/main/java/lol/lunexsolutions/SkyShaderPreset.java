package lol.lunexsolutions;

public final class SkyShaderPreset {
   private SkyShaderPreset() {
   }

   public static int gAsInt(String arg0, int arg1, float arg2) {
      double[] adouble = new double[]{(arg1 >> 16 & 0xFF) / 255.0, (arg1 >> 8 & 0xFF) / 255.0, (arg1 & 0xFF) / 255.0};
      double d0 = arg2 * 100.0;

      double[] adouble1 = switch (arg0) {
         case "Water" -> EAsDoubleArray2(adouble, 0.2);
         case "Caustic" -> EAsDoubleArray2(adouble, 0.25);
         case "Nebula" -> EAsDoubleArray2(adouble, 0.5 * d0 + 0.1);
         case "Aurora" -> HAsDoubleArray2(hAsDoubleArray2(0.0186, 0.028, 0.059), adouble, 0.044 * d0);
         case "Starfall" -> mAsDoubleArray2(HAsDoubleArray2(hAsDoubleArray2(0.0109, 0.0163, 0.0388), adouble, 0.0157 * d0));
         case "BlackHole" -> hAsDoubleArray2(0.006, 0.006, 0.01);
         case "Plasma" -> EAsDoubleArray2(adouble, 0.65 * d0);
         case "Voronoi" -> EAsDoubleArray2(adouble, 0.3 * d0);
         case "Core Caustic" -> YAsDoubleArray2(aAsDoubleArray2(adouble));
         case "Core Nebula" -> LAsDoubleArray2(aAsDoubleArray2(adouble));
         case "Sunset" -> QAsDoubleArray2(aAsDoubleArray2(adouble));
         case "Thunderstorm" -> UAsDoubleArray2(aAsDoubleArray2(adouble));
         default -> EAsDoubleArray2(adouble, 0.2);
      };
      return 0xFF000000 | zAsInt(adouble1[0]) << 16 | zAsInt(adouble1[1]) << 8 | zAsInt(adouble1[2]);
   }

   private static double[] YAsDoubleArray2(double[] arg0) {
      double[] adouble = ZAsDoubleArray2(arg0, hAsDoubleArray2(1.0, 1.0, 1.0), 0.55);
      return dAsDoubleArray2(HAsDoubleArray2(EAsDoubleArray2(arg0, 0.46275), adouble, 0.018), 0.55);
   }

   private static double[] LAsDoubleArray2(double[] arg0) {
      double[] adouble = HAsDoubleArray2(EAsDoubleArray2(arg0, 0.16), hAsDoubleArray2(0.004, 0.003, 0.014), 1.0);
      double[] adouble1 = ZAsDoubleArray2(adouble, EAsDoubleArray2(arg0, 0.55), 0.55);
      double[] adouble2 = ZAsDoubleArray2(arg0, hAsDoubleArray2(1.0, 0.54, 0.2), 0.42);
      double[] adouble3 = ZAsDoubleArray2(arg0, hAsDoubleArray2(0.16, 0.52, 1.0), 0.45);
      adouble1 = HAsDoubleArray2(adouble1, ZAsDoubleArray2(adouble3, adouble2, 0.5), 0.42);
      adouble1 = HAsDoubleArray2(adouble1, ZAsDoubleArray2(EAsDoubleArray2(adouble, 2.0), adouble2, 0.55), 0.35);
      return dAsDoubleArray2(adouble1, 0.45);
   }

   private static double[] UAsDoubleArray2(double[] arg0) {
      double[] adouble = hAsDoubleArray2(0.064, 0.071, 0.088);
      adouble = ZAsDoubleArray2(adouble, LAsDoubleArray2(adouble, HAsDoubleArray2(hAsDoubleArray2(0.55, 0.55, 0.55), arg0, 0.9)), 0.34);
      return hAsDoubleArray2(1.0 - Math.exp(-adouble[0] * 1.15), 1.0 - Math.exp(-adouble[1] * 1.15), 1.0 - Math.exp(-adouble[2] * 1.15));
   }

   private static double[] QAsDoubleArray2(double[] arg0) {
      double[] adouble = LAsDoubleArray2(hAsDoubleArray2(1.0, 0.62, 0.25), HAsDoubleArray2(hAsDoubleArray2(0.835, 0.835, 0.835), arg0, 0.264));
      adouble = HAsDoubleArray2(adouble, hAsDoubleArray2(1.0, 0.65, 0.25), 0.075);
      adouble = HAsDoubleArray2(adouble, hAsDoubleArray2(1.0, 0.85, 0.4), 0.068);
      adouble = HAsDoubleArray2(adouble, hAsDoubleArray2(1.0, 0.9, 0.7), 0.0175);
      adouble = HAsDoubleArray2(adouble, hAsDoubleArray2(1.0, 0.65, 0.3), 0.014);
      adouble = HAsDoubleArray2(adouble, hAsDoubleArray2(1.0, 0.72, 0.38), 0.077);
      double[] adouble1 = ZAsDoubleArray2(hAsDoubleArray2(0.45, 0.05, 0.1), hAsDoubleArray2(1.0, 0.62, 0.25), 0.6);
      adouble = ZAsDoubleArray2(adouble, HAsDoubleArray2(EAsDoubleArray2(adouble, 0.85), adouble1, 0.25), 0.55);
      return dAsDoubleArray2(adouble, 0.45);
   }

   private static double[] dAsDoubleArray2(double[] arg0, double arg1) {
      double[] adouble = new double[3];

      for (int i = 0; i < 3; i++) {
         adouble[i] = Math.pow(Math.max(0.0, arg0[i] / (1.0 + arg0[i] * arg1)), 0.92);
      }

      return adouble;
   }

   private static double[] aAsDoubleArray2(double[] arg0) {
      return hAsDoubleArray2(Math.max(arg0[0], 0.05), Math.max(arg0[1], 0.05), Math.max(arg0[2], 0.05));
   }

   private static double[] mAsDoubleArray2(double[] arg0) {
      return hAsDoubleArray2(Math.tanh(arg0[0]), Math.tanh(arg0[1]), Math.tanh(arg0[2]));
   }

   private static double[] hAsDoubleArray2(double arg0, double arg2, double arg4) {
      return new double[]{arg0, arg2, arg4};
   }

   private static double[] EAsDoubleArray2(double[] arg0, double arg1) {
      return hAsDoubleArray2(arg0[0] * arg1, arg0[1] * arg1, arg0[2] * arg1);
   }

   private static double[] LAsDoubleArray2(double[] arg0, double[] arg1) {
      return hAsDoubleArray2(arg0[0] * arg1[0], arg0[1] * arg1[1], arg0[2] * arg1[2]);
   }

   private static double[] HAsDoubleArray2(double[] arg0, double[] arg1, double arg2) {
      return hAsDoubleArray2(arg0[0] + arg1[0] * arg2, arg0[1] + arg1[1] * arg2, arg0[2] + arg1[2] * arg2);
   }

   private static double[] ZAsDoubleArray2(double[] arg0, double[] arg1, double arg2) {
      return hAsDoubleArray2(arg0[0] + (arg1[0] - arg0[0]) * arg2, arg0[1] + (arg1[1] - arg0[1]) * arg2, arg0[2] + (arg1[2] - arg0[2]) * arg2);
   }

   private static int zAsInt(double arg0) {
      return (int)Math.round(Math.clamp(arg0, 0.0, 1.0) * 255.0);
   }
}

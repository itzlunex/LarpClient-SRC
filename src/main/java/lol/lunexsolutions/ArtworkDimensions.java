package lol.lunexsolutions;

public record ArtworkDimensions(float u, float v, int width, int height) {
   public static ArtworkDimensions cover(int arg0, int arg1) {
      return cover(arg0, arg1, 1.0, 0.0, 0.0);
   }

   public static ArtworkDimensions cover(int arg0, int arg1, double arg2, double arg4, double arg6) {
      return cover(arg0, arg1, 1672, 941, arg2, arg4, arg6);
   }

   public static ArtworkDimensions cover(int arg0, int arg1, int arg2, int arg3, double arg4, double arg6, double arg8) {
      if (arg2 > 0 && arg3 > 0) {
         double d0 = Math.max((double)Math.max(1, arg0) / arg2, (double)Math.max(1, arg1) / arg3);
         double PDoubleOps = d0 * Math.clamp(Double.isFinite(arg4) ? arg4 : 1.0, 1.0, 1.1);
         int i = Math.min(arg2, Math.max(1, (int)Math.round(arg0 / PDoubleOps)));
         int j = Math.min(arg3, Math.max(1, (int)Math.round(arg1 / PDoubleOps)));
         double d2 = Math.min((arg2 - i) / 2.0, Math.max(0.0, (arg0 / d0 - i) / 2.0));
         double d3 = Math.min((arg3 - j) / 2.0, Math.max(0.0, (arg1 / d0 - j) / 2.0));
         double VoidPredicate3 = Double.isFinite(arg6) ? Math.clamp(arg6, -1.0, 1.0) : 0.0;
         double Obf_37bd83b7 = Double.isFinite(arg8) ? Math.clamp(arg8, -1.0, 1.0) : 0.0;
         return new ArtworkDimensions((float)((arg2 - i) / 2.0 - VoidPredicate3 * d2), (float)((arg3 - j) / 2.0 - Obf_37bd83b7 * d3), i, j);
      } else {
         throw new IllegalArgumentException("Invalid artwork dimensions");
      }
   }
}

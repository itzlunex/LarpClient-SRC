package lol.lunexsolutions;

import lol.lunexsolutions.module.HUD;

public final class FontPreset {
   public static TextDrawing.Type_x NAsV_Type_x(String arg0) {
      return switch (arg0) {
         case "SF Pro" -> TextDrawing.Type_x.HUD_SF_PRO;
         case "Minecraft" -> TextDrawing.Type_x.MINECRAFT;
         default -> TextDrawing.Type_x.MEDIUM;
      };
   }

   public static TextDrawing.Type_x wAsV_Type_x() {
      HUD hud = HUD.EAsHUD();
      return NAsV_Type_x(hud == null ? "Inter" : hud.T.getValue());
   }

   public static double rAsDouble() {
      return wAsV_Type_x() == TextDrawing.Type_x.MINECRAFT ? 9.0 : 11.0;
   }

   public static int cAsInt(String arg0, double arg1) {
      return (int)Math.ceil(TextDrawing.qAsInt(arg0, wAsV_Type_x()) * arg1 / rAsDouble());
   }

   public static String NAsString(String arg0, double arg1, double arg3) {
      return TextDrawing.sAsString(arg0, Math.max(0, (int)Math.floor(arg1 * rAsDouble() / arg3)), wAsV_Type_x());
   }

   public static double ODoubleOps(String arg0) {
      return switch (arg0) {
         case "SF Pro" -> 5.25;
         case "Minecraft" -> 4.5;
         default -> 5.125;
      };
   }

   public static double vAsDouble(double arg0, double arg2, double arg4) {
      HUD hud = HUD.EAsHUD();
      String s = hud == null ? "Inter" : hud.T.getValue();
      return arg0 + arg2 / 2.0 - ODoubleOps(s) * arg4 / rAsDouble();
   }

   private FontPreset() {
   }
}

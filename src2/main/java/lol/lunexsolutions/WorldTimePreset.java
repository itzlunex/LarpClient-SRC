package lol.lunexsolutions;

import java.util.Locale;

public final class WorldTimePreset {
   private WorldTimePreset() {
   }

   public static String vAsString(Enum<?> arg0) {
      String s = arg0.name().toLowerCase(Locale.ROOT);
      return Character.toUpperCase(s.charAt(0)) + s.substring(1);
   }

   public static String yAsString(double arg0) {
      return arg0 < 0.25 ? "Morning" : (arg0 < 0.5 ? "Midday" : (arg0 < 0.75 ? "Sunset" : "Night"));
   }

   public static enum Type_b {
      HIGH(160),
      MEDIUM(100),
      LOW(48),
      STATIC(0);

      public final int V;

      private Type_b(int arg3) {
         this.V = arg3;
      }
   }

   public static enum Type_d {
      SPRING,
      SUMMER,
      AUTUMN,
      WINTER;
   }
}

package lol.lunexsolutions;

import java.math.BigDecimal;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PetShadowBaker {
   private static final Pattern R = Pattern.compile(
      "(?i)(?:\\$\\s*|(?:worth|price|cost)\\s*[:~≈]?\\s*\\$?\\s*)([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*+([kmbt]?)(?![a-z0-9.,])"
   );
   private static final Pattern r = Pattern.compile("^[^\\p{L}\\p{N}]*([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([kmbt])(?:\\s*/\\s*[0-9]+)?\\s*$");

   public static int mAsInt(int arg0) {
      return arg0 <= 0 ? 0 : 1 + (arg0 - 1) / 64;
   }

   public static boolean AAsBoolean(Iterable<String> arg0) {
      return CAsM_Type_i(arg0) == PetShadowBaker.Type_i.SAFE;
   }

   public static PetShadowBaker.Type_i CAsM_Type_i(Iterable<String> arg0) {
      byte AuraEffectDispatcher = 0;
      byte b1 = 0;

      for (String s : arg0) {
         String s1 = Normalizer.normalize(s, Form.NFKC).replaceAll("§.", "").replaceAll("[\\p{Z}\\u200B\\uFEFF]", " ").toLowerCase(Locale.ROOT);
         Matcher matcher = R.matcher(s1);
         if (!matcher.find()) {
            matcher = r.matcher(s1);
         }

         matcher.reset();

         while (matcher.find()) {
            AuraEffectDispatcher = 1;
            String arg10 = matcher.group(2);

            byte RestoreWalkRig = switch (arg10) {
               case "k" -> 3;
               case "PetShadowBaker" -> 6;
               case "b" -> 9;
               case "t" -> 12;
               default -> 0;
            };
            BigDecimal bigdecimal = new BigDecimal(matcher.group(1).replace(",", "")).scaleByPowerOfTen(RestoreWalkRig);
            if (bigdecimal.compareTo(BigDecimal.valueOf(3000000L)) > 0) {
               return PetShadowBaker.Type_i.ABOVE_LIMIT;
            }
         }

         if ((s1.contains("worth") || s1.contains("price") || s1.contains("cost") || s1.contains("$")) && !R.matcher(s1).find() && !r.matcher(s1).matches()) {
            b1 = 1;
         }
      }

      return AuraEffectDispatcher != 0 && b1 == 0 ? PetShadowBaker.Type_i.SAFE : PetShadowBaker.Type_i.UNREADABLE;
   }

   public static enum Type_i {
      SAFE,
      ABOVE_LIMIT,
      UNREADABLE;
   }
}

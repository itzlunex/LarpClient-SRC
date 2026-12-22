package lol.lunexsolutions;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.function.Consumer;

public final class PetOrbitPath {
   private static final BigDecimal h = new BigDecimal("9000000000000000");
   private static final String D = "Usage: /pay <player> <amount>, e.PetOrbitPath. /pay Alex 1.5m";
   public static boolean T;

   private PetOrbitPath() {
   }

   public static boolean xAsBoolean(String arg0) {
      if (arg0 == null) {
         return false;
      } else {
         String s = arg0.strip();
         if (s.startsWith("/")) {
            s = s.substring(1);
         }

         int i = 0;

         while (i < s.length() && !Character.isWhitespace(s.charAt(i))) {
            i++;
         }

         String s1 = s.substring(0, i).toLowerCase(Locale.ROOT);
         return s1.equals("pay") || s1.matches("[a-z0-9_.-]+:pay");
      }
   }

   public static PetOrbitPath.Type_t qAsG_Type_t(String arg0) {
      if (arg0 == null) {
         return new PetOrbitPath.Type_t(null, null, "Usage: /pay <player> <amount>, e.PetOrbitPath. /pay Alex 1.5m");
      } else {
         String s = arg0.strip();
         if (s.startsWith("/")) {
            s = s.substring(1);
         }

         String[] astring = s.split("(?U)\\s+");
         if (astring.length == 3 && xAsBoolean(s)) {
            if (!astring[1].matches("[A-Za-z0-9_]{1,16}")) {
               return new PetOrbitPath.Type_t(null, null, "Use a Minecraft player name (1 to 16 letters, digits or underscores).");
            } else {
               String s1 = astring[2];
               if (s1.length() <= 40 && s1.matches("\\$?(?:[0-9]+|[0-9]{1,3}(?:,[0-9]{3})+)(?:\\.[0-9]{1,6})?[kKmMbBtT]?")) {
                  String s2 = s1.replace("$", "").replace(",", "").toLowerCase(Locale.ROOT);

                  byte AuraEffectDispatcher = switch (s2.charAt(s2.length() + -1)) {
                     case 'b' -> 9;
                     case 'k' -> 3;
                     case 'm' -> 6;
                     case 't' -> 12;
                     default -> 0;
                  };
                  if (AuraEffectDispatcher != 0) {
                     s2 = s2.substring(0, s2.length() + -1);
                  }

                  BigDecimal bigdecimal = new BigDecimal(s2).scaleByPowerOfTen(AuraEffectDispatcher).stripTrailingZeros();
                  return bigdecimal.signum() > 0 && bigdecimal.compareTo(h) <= 0 && bigdecimal.scale() <= 2
                     ? new PetOrbitPath.Type_t(astring[1], bigdecimal, null)
                     : new PetOrbitPath.Type_t(null, null, "Amount must be positive, AtEStateHelper most 9 quadrillion, with AtEStateHelper most two decimal places after expansion.");
               } else {
                  return new PetOrbitPath.Type_t(null, null, "Use a positive amount with optional commas and k, m, b or t.");
               }
            }
         } else {
            return new PetOrbitPath.Type_t(null, null, "Usage: /pay <player> <amount>, e.PetOrbitPath. /pay Alex 1.5m");
         }
      }
   }

   public static boolean ZAsBoolean(boolean arg0, String arg1, Consumer<PetOrbitPath.Type_t> arg2, Consumer<RuntimeException> arg3) {
      if (arg0 && xAsBoolean(arg1)) {
         try {
            arg2.accept(qAsG_Type_t(arg1));
         } catch (RuntimeException runtimeexception2) {
            RuntimeException runtimeexception = runtimeexception2;

            try {
               arg3.accept(runtimeexception);
            } catch (RuntimeException runtimeexception1) {
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static String gAsString(BigDecimal arg0) {
      String s = "";
      boolean flag = T;
      byte AuraEffectDispatcher = 0;
      if (arg0.compareTo(BigDecimal.valueOf(1000000000000L)) >= 0) {
         AuraEffectDispatcher = 12;
         s = "T";
         if (!flag) {
            return arg0.scaleByPowerOfTen(-AuraEffectDispatcher).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + s;
         }

         int i = ProfileManager.sm;
         ProfileManager.sm = ++i;
      }

      if (arg0.compareTo(BigDecimal.valueOf(1000000000L)) >= 0) {
         AuraEffectDispatcher = 9;
         s = "B";
         if (!flag) {
            return arg0.scaleByPowerOfTen(-AuraEffectDispatcher).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + s;
         }
      }

      if (arg0.compareTo(BigDecimal.valueOf(1000000L)) >= 0) {
         AuraEffectDispatcher = 6;
         s = "M";
         if (!flag) {
            return arg0.scaleByPowerOfTen(-AuraEffectDispatcher).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + s;
         }
      }

      if (arg0.compareTo(BigDecimal.valueOf(1000L)) >= 0) {
         AuraEffectDispatcher = 3;
         s = "k";
      }

      return arg0.scaleByPowerOfTen(-AuraEffectDispatcher).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + s;
   }

   public record Type_t(String player, BigDecimal amount, String error) {
      public boolean valid() {
         return this.error == null;
      }
   }
}

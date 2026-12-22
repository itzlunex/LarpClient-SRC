package lol.lunexsolutions;

import lol.lunexsolutions.module.Module;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public final class SkyShaderSettings {
   private SkyShaderSettings() {
   }

   private static String uAsString(String arg0) {
      StringBuilder stringbuilder = new StringBuilder();
      arg0.toLowerCase(Locale.ROOT).codePoints().filter(Character::isLetterOrDigit).forEach(stringbuilder::appendCodePoint);
      return stringbuilder.toString();
   }

   private static String EAsString(String arg0) {
      StringBuilder stringbuilder = new StringBuilder();
      byte AuraEffectDispatcher = 1;

      for (int i : arg0.codePoints().toArray()) {
         if (!Character.isLetterOrDigit(i)) {
            AuraEffectDispatcher = 1;
         } else {
            if (AuraEffectDispatcher != 0 || Character.isUpperCase(i)) {
               stringbuilder.appendCodePoint(Character.toLowerCase(i));
            }

            AuraEffectDispatcher = 0;
         }
      }

      return stringbuilder.toString();
   }

   public static int GAsInt(Module arg0, String arg1) {
      if (arg0 instanceof ModuleNk) {
         return Math.min(IAsInt("Sky Shader", arg1), Math.min(IAsInt("CustomSky", arg1), IAsInt("Sky", arg1)));
      } else {
         int i = Math.min(IAsInt(arg0.getDisplayName(), arg1), IAsInt(arg0.getName(), arg1));

         for (String s : arg0.getSearchAliases()) {
            i = Math.min(i, IAsInt(s, arg1));
         }

         return i;
      }
   }

   private static int IAsInt(String arg0, String arg1) {
      String s = uAsString(arg1);
      String s1 = uAsString(arg0);
      if (s.isEmpty()) {
         return 2147483647;
      } else if (s1.startsWith(s)) {
         return 0;
      } else if (s.length() >= 2 && EAsString(arg0).equals(s)) {
         return 2;
      } else if (s1.contains(s)) {
         return 3;
      } else if (s.length() >= 3 && s.length() <= 64) {
         int i = s.length() >= 7 ? 2 : 1;
         int j = i + 1;

         for (int k = Math.max(1, s.length() - i); k <= Math.min(s1.length(), s.length() + i); k++) {
            j = Math.min(j, xAsInt(s, s1.substring(0, k)));
         }

         return j <= i ? 10 + j : 2147483647;
      } else {
         return 2147483647;
      }
   }

   private static int xAsInt(String arg0, String arg1) {
      int[][] aint = new int[arg0.length() + 1][arg1.length() + 1];
      int i = 0;

      while (i <= arg0.length()) {
         aint[i][0] = i++;
      }

      i = 0;

      while (i <= arg1.length()) {
         aint[0][i] = i++;
      }

      for (int j = 1; j <= arg0.length(); j++) {
         for (int k = 1; k <= arg1.length(); k++) {
            aint[j][k] = Math.min(Math.min(aint[j - 1][k] + 1, aint[j][k - 1] + 1), aint[j - 1][k - 1] + (arg0.charAt(j - 1) == arg1.charAt(k - 1) ? 0 : 1));
            if (j > 1 && k > 1 && arg0.charAt(j - 1) == arg1.charAt(k - 2) && arg0.charAt(j - 2) == arg1.charAt(k - 1)) {
               aint[j][k] = Math.min(aint[j][k], aint[j - 2][k - 2] + 1);
            }
         }
      }

      return aint[arg0.length()][arg1.length()];
   }

   public static List<String> EAsList(List<Module> arg0, String arg1) {
      record RankedModule(Module module, int rank) {
      }

      return !arg1.isBlank() && !arg0.stream().anyMatch(var1xx -> var1xx.getDisplayName().equalsIgnoreCase(arg1.trim()))
         ? arg0.stream()
            .map(var1xx -> new RankedModule(var1xx, GAsInt(var1xx, arg1)))
            .filter(var0x -> var0x.rank() != 2147483647)
            .sorted(
               Comparator.comparingInt(RankedModule::rank)
                  .thenComparing(var0x -> var0x.module().getDisplayName(), String.CASE_INSENSITIVE_ORDER)
                  .thenComparing(var0x -> var0x.module().getName())
            )
            .map(var0x -> var0x.module().getDisplayName())
            .distinct()
            .limit(6L)
            .toList()
         : List.of();
   }
}

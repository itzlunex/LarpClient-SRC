package lol.lunexsolutions;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5223;
import net.minecraft.class_5250;

public final class TextStyleHelper {
   public static final BigDecimal j = new BigDecimal("10000000000000");
   private static final Pattern J = Pattern.compile(
      "(?iu)^[^\\p{L}\\p{N}$]*?(?:money\\s*[:»|]?\\s*[$＄]?\\s*|[$＄]\\s*)([0-9]+(?:,[0-9]{3})*(?:\\.[0-9]+)?[kmbt]?)\\s*$"
   );
   private static final Pattern E = Pattern.compile("(?iu)^\\s*(?:money|balance|cash|[$＄])\\s*[:»|]?\\s*[$＄]?\\s*$");
   private static final Pattern K = Pattern.compile("(?iu)^\\s*([0-9]+(?:,[0-9]{3})*(?:\\.[0-9]+)?[kmbt]?)\\s*$");
   private static final Pattern P = Pattern.compile("(?i)(?:^|[^a-z])(money|balance|cash)(?:$|[^a-z])");
   private static final Pattern f = Pattern.compile("^[\\p{Co} ]+([0-9]+(?:,[0-9]{3})*(?:\\.[0-9]+)?[kKmMbBtT]?) *$");
   private static final Pattern i = Pattern.compile("^[\\p{Co} ]+$");
   private static final Pattern G = Pattern.compile("(?imu)^\\h*[$＄]\\h*([0-9]+(?:,[0-9]{3})*(?:\\.[0-9]+)?[kmbt]?)\\h*(?=$|[·•▪|⋅●])");
   private static final Pattern n = Pattern.compile("(?iu)^\\s*You\\h+have\\h+[$＄]\\h*([0-9]+(?:,[0-9]{3})*(?:\\.[0-9]+)?[kmbt]?)\\s*$");
   private BigDecimal t = BigDecimal.ZERO;

   public void TextStyleHelper(BigDecimal arg1) {
      if (arg1.signum() < 0) {
         throw new IllegalArgumentException("Negative fake balance");
      } else {
         this.t = arg1;
      }
   }

   public BigDecimal gAsBigDecimal() {
      return this.t;
   }

   public boolean MAsBoolean(BigDecimal arg1) {
      if (arg1.signum() <= 0) {
         throw new IllegalArgumentException("Non-positive payment");
      } else if (arg1.compareTo(this.t) > 0) {
         return false;
      } else {
         this.t = this.t.subtract(arg1);
         return true;
      }
   }

   public static boolean MAsBoolean(class_2561 arg0) {
      return PetAnimationController.matcher(IAsAb_Type_p(arg0).text()).matches();
   }

   public static boolean sAsBoolean(class_2561 arg0, String arg1, String arg2) {
      String s = IAsAb_Type_p(arg0).text();
      return MAsBoolean(arg0) || i.matcher(s).matches() && (RAsBoolean(arg1, arg2) || vAsBoolean(arg0));
   }

   private static boolean RAsBoolean(String arg0, String arg1) {
      return P.matcher(arg0 + " " + arg1).find();
   }

   public static BigDecimal jAsBigDecimal(String arg0) {
      String s = arg0 == null ? "" : arg0.strip();
      if (s.matches("\\$?0+(?:\\.0+)?[kKmMbBtT]?")) {
         return BigDecimal.ZERO;
      } else {
         PetOrbitPath.Type_t g$type_t = PetOrbitPath.qAsG_Type_t("pay Local " + s);
         if (!g$type_t.valid()) {
            throw new IllegalArgumentException("Enter an amount from 0 to 10T, e.g. 10T, 1B or 61.4.");
         } else if (g$type_t.amount().compareTo(j) > 0) {
            throw new IllegalArgumentException("Fake balance must be between 0 and 10T.");
         } else {
            return g$type_t.amount();
         }
      }
   }

   private static String dAsString(class_2561 arg0) {
      StringBuilder stringbuilder = new StringBuilder();
      arg0.method_27658((var1xx, arg2) -> {
         class_5223.method_27479(arg2, var1xx, (var1xxxx, var2x, arg3) -> {
            stringbuilder.appendCodePoint(arg3);
            return true;
         });
         return Optional.empty();
      }, class_2583.field_24360);
      return stringbuilder.toString();
   }

   public static class_2561 QAsText(class_2561 arg0, BigDecimal arg1) {
      if (arg0 == null) {
         return null;
      } else {
         TextStyleHelper.Type_p TextStyleHelper$type_p = IAsAb_Type_p(arg0);
         Matcher matcher = PetOrbitPath.matcher(TextStyleHelper$type_p.text());
         return (class_2561)(!matcher.find()
            ? arg0
            : AAsMutableText(arg0, TextStyleHelper$type_p.positions().get(matcher.start(1)), TextStyleHelper$type_p.positions().get(matcher.end(1) - 1) + 1, PetOrbitPath.gAsString(arg1)));
      }
   }

   public static class_2561 JAsText(class_2561 arg0, BigDecimal arg1) {
      if (arg0 == null) {
         return null;
      } else {
         TextStyleHelper.Type_p TextStyleHelper$type_p = IAsAb_Type_p(arg0);
         Matcher matcher = Aura.matcher(TextStyleHelper$type_p.text());
         return (class_2561)(!matcher.matches()
            ? arg0
            : AAsMutableText(arg0, TextStyleHelper$type_p.positions().get(matcher.start(1)), TextStyleHelper$type_p.positions().get(matcher.end(1) - 1) + 1, PetOrbitPath.gAsString(arg1)));
      }
   }

   public static class_5250 gAsMutableText(class_5250 arg0, BigDecimal arg1) {
      TextStyleHelper.Type_p TextStyleHelper$type_p = IAsAb_Type_p(arg0);
      Matcher matcher = PetMaterialCache.matcher(TextStyleHelper$type_p.text());
      return !matcher.matches()
         ? arg0
         : AAsMutableText(arg0, TextStyleHelper$type_p.positions().get(matcher.start(1)), TextStyleHelper$type_p.positions().get(matcher.end(1) - 1) + 1, PetOrbitPath.gAsString(arg1));
   }

   public static class_5250 vAsMutableText(class_5250 arg0, BigDecimal arg1, String arg2, String arg3) {
      class_5250 class_5250 = gAsMutableText(arg0, arg1);
      if (class_5250 != arg0) {
         return class_5250;
      } else {
         TextStyleHelper.Type_p TextStyleHelper$type_p = IAsAb_Type_p(arg0);
         boolean flag = RAsBoolean(arg2, arg3);
         if (flag && K.matcher(TextStyleHelper$type_p.text()).matches()) {
            return KAsMutableText(arg0, arg1);
         } else {
            Matcher matcher = f.matcher(TextStyleHelper$type_p.text());
            if (!matcher.matches()) {
               return arg0;
            } else {
               return !flag && !vAsBoolean(arg0)
                  ? arg0
                  : AAsMutableText(arg0, TextStyleHelper$type_p.positions().get(matcher.start(1)), TextStyleHelper$type_p.positions().get(matcher.end(1) - 1) + 1, PetOrbitPath.gAsString(arg1));
            }
         }
      }
   }

   private static boolean vAsBoolean(class_2561 arg0) {
      boolean[] aboolean = new boolean[]{false};
      arg0.method_27658((var1xx, arg2) -> {
         class_5223.method_27479(arg2, var1xx, (var1xxxx, var2x, arg3) -> {
            if (Character.getType(arg3) == 18 && var2x.method_10973() != null) {
               int i = var2x.method_10973().method_27716();
               int j = i >> 16 & 0xFF;
               int k = i >> 8 & 0xFF;
               int l = i & 0xFF;
               if (k >= 120 && k > j * 1.3 && k > l * 1.3) {
                  aboolean[0] = true;
               }
            }

            return true;
         });
         return Optional.empty();
      }, class_2583.field_24360);
      return aboolean[0];
   }

   private static TextStyleHelper.Type_p IAsAb_Type_p(class_2561 arg0) {
      String s = dAsString(arg0);
      StringBuilder stringbuilder = new StringBuilder();
      ArrayList arraylist = new ArrayList();

      for (int i = 0; i < s.length(); i++) {
         char c0 = s.charAt(i);
         if (Character.getType(c0) != 16) {
            if (Character.isSpaceChar(c0)) {
               c0 = ' ';
            }
            c0 = switch (c0) {
               case 'ɴ' -> 'n';
               case 'ʏ' -> 'y';
               case 'ᴇ' -> 'e';
               case 'ᴍ' -> 'm';
               case 'ᴏ' -> 'o';
               default -> c0;
            };
            stringbuilder.append(c0);
            arraylist.add(i);
         }
      }

      return new TextStyleHelper.Type_p(stringbuilder.toString(), arraylist);
   }

   public static class_5250 KAsMutableText(class_5250 arg0, BigDecimal arg1) {
      if (dAsString(arg0).isBlank()) {
         return arg0;
      } else {
         class_5250 class_5250 = gAsMutableText(arg0, arg1);
         return class_5250 != arg0 ? class_5250 : AAsMutableText(arg0, 0, dAsString(arg0).length(), PetOrbitPath.gAsString(arg1));
      }
   }

   private static class_5250 AAsMutableText(class_2561 arg0, int arg1, int arg2, String arg3) {
      ArrayList arraylist = new ArrayList();
      int[] aint = new int[]{0};
      arg0.method_27658((var2x, var3x) -> {
         StringBuilder stringbuilder = new StringBuilder();
         class_2583[] aclass_2583 = new class_2583[]{var2x};
         class_5223.method_27479(var3x, var2x, (var4xxxx, var5xxxx, var6x) -> {
            if (!aclass_2583[0].equals(var5xxxx)) {
               NAsVoid(arraylist, aint, stringbuilder, aclass_2583[0]);
               aclass_2583[0] = var5xxxx;
            }

            stringbuilder.appendCodePoint(var6x);
            return true;
         });
         NAsVoid(arraylist, aint, stringbuilder, aclass_2583[0]);
         return Optional.empty();
      }, class_2583.field_24360);
      class_5250 class_5250 = class_2561.method_43473();
      byte AuraEffectDispatcher = 0;

      for (Object _o : arraylist) {
         TextStyleHelper.Type_l TextStyleHelper$type_l = (TextStyleHelper.Type_l)_o;
         if (TextStyleHelper$type_l.start() < arg1) {
            sAsVoid(class_5250, TextStyleHelper$type_l, TextStyleHelper$type_l.start(), Math.min(arg1, TextStyleHelper$type_l.end()));
         }

         if (AuraEffectDispatcher == 0 && TextStyleHelper$type_l.end() > arg1) {
            class_5250.method_10852(class_2561.method_43470(arg3).method_10862(TextStyleHelper$type_l.style()));
            AuraEffectDispatcher = 1;
         }

         if (TextStyleHelper$type_l.end() > arg2) {
            sAsVoid(class_5250, TextStyleHelper$type_l, Math.max(arg2, TextStyleHelper$type_l.start()), TextStyleHelper$type_l.end());
         }
      }

      return class_5250;
   }

   private static void sAsVoid(class_5250 arg0, TextStyleHelper.Type_l arg1, int arg2, int arg3) {
      if (arg3 > arg2) {
         arg0.method_10852(class_2561.method_43470(arg1.text().substring(arg2 - arg1.start(), arg3 - arg1.start())).method_10862(arg1.style()));
      }
   }

   private static void NAsVoid(List<TextStyleHelper.Type_l> arg0, int[] arg1, StringBuilder arg2, class_2583 arg3) {
      if (!arg2.isEmpty()) {
         arg0.add(new TextStyleHelper.Type_l(arg1[0], arg1[0] + arg2.length(), arg2.toString(), arg3));
         arg1[0] += arg2.length();
         arg2.setLength(0);
      }
   }

   private record Type_l(int start, int end, String text, class_2583 style) {
   }

   private record Type_p(String text, List<Integer> positions) {
   }
}

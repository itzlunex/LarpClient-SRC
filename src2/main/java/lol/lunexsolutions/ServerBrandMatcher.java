package lol.lunexsolutions;

import java.util.List;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_634;

public final class ServerBrandMatcher {
   private static final List<String> k = List.of("paper", "purpur", "folia", "pufferfish", "leaves", "gale", "leaf");

   public static boolean cAsBoolean(String arg0) {
      if (arg0 == null) {
         return false;
      } else {
         String s = arg0.toLowerCase(Locale.ROOT);

         for (String s1 : k) {
            if (s.contains(s1)) {
               return true;
            }
         }

         return false;
      }
   }

   public static String AAsString() {
      class_634 class_634 = class_310.method_1551().method_1562();
      return class_634 == null ? null : class_634.method_52790();
   }

   public static boolean YAsBoolean() {
      return cAsBoolean(AAsString());
   }

   private ServerBrandMatcher() {
   }
}

package lol.lunexsolutions;

import java.util.List;
import java.util.Locale;

public final class LungeController {
   public static final int U = 5;
   public static final int K = 4;
   public static final int i = 1000;

   public static int NAsInt(boolean arg0) {
      return arg0 ? 4 : 0;
   }

   public static int ZAsInt(int arg0, float arg1, float arg2, int arg3) {
      if (!(arg2 <= 0.0F) && arg1 > 0.0F) {
         for (int i = 0; i < 1000; i++) {
            if (!((arg0 + i + arg3) / arg1 < arg2)) {
               return i;
            }
         }

         return 1000;
      } else {
         return 0;
      }
   }

   public static boolean LAsBoolean(LungeController.Type_c arg0, boolean arg1, LungeController.Type_n arg2) {
      return !arg1 && !arg0.sameItem() && arg2 == LungeController.Type_n.RESET;
   }

   public static int qAsInt(LungeController.Type_c arg0, boolean arg1, LungeController.Type_n arg2, int arg3, float arg4, boolean arg5) {
      return !LAsBoolean(arg0, arg1, arg2) ? ZAsInt(arg3, arg4, arg0.minimum(), NAsInt(arg5)) : 1 + ZAsInt(0, arg0.delay(), arg0.minimum(), arg5 ? 5 : 0);
   }

   public static int NAsInt(float arg0, float arg1) {
      return ZAsInt(0, arg0, arg1, 5);
   }

   public static LungeController.Type_g fAsMh_Type_g(
      List<LungeController.Type_c> arg0, int arg1, LungeController.Type_n arg2, int arg3, float arg4, boolean arg5
   ) {
      LungeController.Type_c lungecontroller$type_c = null;
      int i = 1000;

      for (LungeController.Type_c lungecontroller$type_c1 : arg0) {
         int j = lungecontroller$type_c1.slot() == arg1 ? 1 : 0;
         int k = qAsInt(lungecontroller$type_c1, j != 0, arg2, arg3, arg4, arg5);
         if (lungecontroller$type_c == null || uAsBoolean(lungecontroller$type_c1, j != 0, k, lungecontroller$type_c, lungecontroller$type_c.slot() == arg1, i)
            )
          {
            lungecontroller$type_c = lungecontroller$type_c1;
            i = k;
         }
      }

      return lungecontroller$type_c == null
         ? null
         : new LungeController.Type_g(
            lungecontroller$type_c.slot(),
            i,
            lungecontroller$type_c.slot() != arg1,
            lungecontroller$type_c.lunge(),
            LAsBoolean(lungecontroller$type_c, lungecontroller$type_c.slot() == arg1, arg2)
         );
   }

   private static boolean uAsBoolean(LungeController.Type_c arg0, boolean arg1, int arg2, LungeController.Type_c arg3, boolean arg4, int arg5) {
      if (arg2 != arg5) {
         return arg2 < arg5;
      } else if (arg1 != arg4) {
         return arg1;
      } else if (arg0.breaks() != arg3.breaks()) {
         return !arg0.breaks();
      } else if (arg0.lunge() != arg3.lunge()) {
         return arg0.lunge() > arg3.lunge();
      } else {
         return arg0.durability() != arg3.durability() ? arg0.durability() > arg3.durability() : arg0.slot() < arg3.slot();
      }
   }

   public static String NAsString(int arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4) {
      if (arg3) {
         return "Lunge does not work while riding";
      } else if (arg4) {
         return "Lunge does not work while gliding";
      } else if (arg2) {
         return "Lunge does not work in water";
      } else {
         return !arg1 && arg0 < 7 ? "Lunge needs 7 food (you have " + arg0 + ")" : null;
      }
   }

   public static String kAsString(int arg0) {
      return String.format(Locale.ROOT, "%.2f s", Math.max(0, arg0) / 20.0);
   }

   private LungeController() {
   }

   public record Type_c(int slot, float delay, float minimum, int lunge, int durability, boolean breaks, boolean sameItem) {
   }

   public record Type_g(int slot, int ticks, boolean swap, int lunge, boolean resets) {
   }

   public static enum Type_n {
      KEPT,
      RESET;
   }
}

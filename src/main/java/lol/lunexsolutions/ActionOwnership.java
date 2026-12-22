package lol.lunexsolutions;

import java.util.Locale;
import java.util.function.BiPredicate;
import net.minecraft.class_238;
import net.minecraft.class_243;

public final class ActionOwnership {
   public static final float o = 1.15F;
   public static final double c = 0.35;
   public static final double h = -0.3;
   public static final double P = 0.1;
   public static final double U = 16.0;
   public static final double Z = 1.8;
   public static final double q = 0.3;

   public static int JAsInt(ActionOwnership.Type_g[] arg0, boolean arg1, boolean arg2) {
      int i = -1;
      int j = 0;
      float f = 0.0F;

      for (ActionOwnership.Type_g actionownership$type_g : arg0) {
         if (actionownership$type_g != null
            && actionownership$type_g.mace()
            && !actionownership$type_g.breaksNextUse()
            && (arg1 || actionownership$type_g.breach() != 0)) {
            int k = arg1 && arg2 && actionownership$type_g.windBurst() > 0 ? 1 : 0;
            if (i < 0 || (j == 0 || k != 0) && (j != k || !(actionownership$type_g.damage() <= f))) {
               i = actionownership$type_g.slot();
               j = k;
               f = actionownership$type_g.damage();
            }
         }
      }

      return i;
   }

   public static boolean uAsBoolean(boolean arg0, float arg1, float arg2) {
      return arg0 || !(arg1 < arg2 * 1.15F);
   }

   public static double ODoubleOps(double arg0) {
      if (arg0 <= 3.0) {
         return 4.0 * arg0;
      } else {
         return arg0 <= 8.0 ? 12.0 + 2.0 * (arg0 - 3.0) : 22.0 + arg0 - 8.0;
      }
   }

   public static float NAsFloat(float arg0, float arg1, float arg2, int arg3) {
      float f = Math.clamp(arg1 - arg0 / (2.0F + arg2 / 4.0F), arg1 * 0.2F, 20.0F) / 25.0F;
      return arg0 * (1.0F - Math.clamp(f - 0.15F * arg3, 0.0F, 1.0F));
   }

   public static float AAsFloat(
      double arg0, float arg2, double arg3, boolean arg5, boolean arg6, int arg7, boolean arg8, int arg9, float arg10, float arg11, int arg12
   ) {
      float f = (float)(1.0 + arg0) * (0.2F + 0.8F * arg2 * arg2);
      if (arg5 && arg6) {
         f += (float)(ODoubleOps(arg3) + 0.5 * arg7 * arg3);
      }

      if (arg8) {
         f *= 1.5F;
      }

      if (arg9 > 0) {
         f += arg2 * (0.5F * arg9 + 0.5F);
      }

      return NAsFloat(f, arg10, arg11, arg12);
   }

   public static boolean TAsBoolean(boolean arg0, boolean arg1, boolean arg2, double arg3, double arg5, boolean arg7, boolean arg8, boolean arg9) {
      return arg0 && !arg1 && arg2 && arg3 >= arg5 && (arg7 || arg8 && arg9);
   }

   public static boolean wAsBoolean(boolean arg0, boolean arg1, float arg2, float arg3, int arg4, boolean arg5) {
      int i = arg2 <= 0.9F && arg3 > 0.9F ? 1 : 0;
      return arg0 && (arg1 || i != 0 || arg4 > 0 || arg5);
   }

   public static ActionOwnership.Type_s iAsO3_Type_s(String arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4) {
      if (!arg1 || arg2 || !arg3) {
         return ActionOwnership.Type_s.NONE;
      } else if (arg4 && !"Off".equals(arg0)) {
         return "Next Tick".equals(arg0) ? ActionOwnership.Type_s.NEXT_TICK : ActionOwnership.Type_s.SAME_TICK;
      } else {
         return ActionOwnership.Type_s.BREAK_ONLY;
      }
   }

   public static String WAsString(
      boolean arg0,
      boolean arg1,
      boolean arg2,
      boolean arg3,
      boolean arg4,
      boolean arg5,
      boolean arg6,
      double arg7,
      double arg9,
      boolean arg11,
      boolean arg12,
      boolean arg13,
      boolean arg14
   ) {
      if (arg0) {
         return "another action this tick";
      } else if (arg1) {
         return "your own click this tick";
      } else if (arg2) {
         return "an item use this tick";
      } else if (arg3) {
         return "another rotation owner";
      } else if (!arg4) {
         return "busy hands";
      } else if (!arg5) {
         return "not falling";
      } else if (!arg6) {
         return "fall of 1.5 blocks not reached";
      } else if (arg7 < arg9) {
         return String.format(Locale.ROOT, "fall %.1f under Min Fall %.1f", arg7, arg9);
      } else if (arg11) {
         return "smash already landed this fall";
      } else if (arg12) {
         return "waiting for the server to confirm the last smash";
      } else if (!arg13) {
         return "no usable mace";
      } else {
         return !arg14 ? "facing not on the target yet" : null;
      }
   }

   public static boolean tAsBoolean(double arg0, double arg2, int arg4, int arg5) {
      return arg0 < -0.3 && arg2 > -0.1 || arg5 > arg4;
   }

   public static int Obf_fb0f88b2(int arg0) {
      return Math.max(0, arg0) + 3;
   }

   public static double lAsDouble(double arg0, boolean arg2, double arg3, int arg5, double arg6) {
      return arg2 && !(arg3 <= 0.0) ? Math.max(arg0, Math.min(16.0, arg6 + arg3 * (Math.max(0, arg5) + 1))) : arg0;
   }

   public static double UAsDouble(double arg0, double arg2, double arg4) {
      double d0 = Math.max(0.0, arg2 - (arg4 + 1.8));
      return !(arg0 <= 0.0) && !(d0 >= arg0) ? Math.sqrt(arg0 * arg0 - d0 * d0) + 0.3 : 0.0;
   }

   public static boolean bAsBoolean(
      boolean arg0,
      double arg1,
      class_243 arg3,
      class_243 arg4,
      class_238 arg5,
      class_243 arg6,
      float arg7,
      class_243 arg8,
      BiPredicate<class_243, class_243> arg9
   ) {
      double d0 = arg1 - 0.35;
      if (arg0 && !(d0 <= 0.0)) {
         class_243 class_243 = arg3.method_1019(arg4);
         class_238 class_238 = arg5.method_997(arg6).method_1014(arg7);
         return class_238.method_1006(class_243)
            ? true
            : class_238.method_992(class_243, class_243.method_1019(arg8.method_1021(d0))).filter(arg2 -> arg9.test(class_243, arg2)).isPresent();
      } else {
         return false;
      }
   }

   private ActionOwnership() {
   }

   public record Type_g(int slot, boolean mace, boolean breaksNextUse, int breach, int windBurst, float damage) {
   }

   public static enum Type_s {
      NONE,
      SAME_TICK,
      NEXT_TICK,
      BREAK_ONLY;
   }
}

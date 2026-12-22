package lol.lunexsolutions;

import java.util.function.Function;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_2338.class_2339;

public final class PetUniformBinder {
   public static boolean gAsBoolean(class_2680 arg0) {
      return arg0.method_27852(class_2246.field_9993)
         || arg0.method_27852(class_2246.field_10463)
         || arg0.method_27852(class_2246.field_10211)
         || arg0.method_27852(class_2246.field_16999)
         || arg0.method_27852(class_2246.field_10597)
         || arg0.method_27852(class_2246.field_28048);
   }

   public static PetUniformBinder.Type_o IAsU_Type_o(class_2680 arg0, class_2338 arg1, Function<class_2338, class_2680> arg2) {
      if (!arg0.method_27852(class_2246.field_9993) && !arg0.method_27852(class_2246.field_10463)) {
         if (arg0.method_27852(class_2246.field_10211)) {
            if (arg2.apply(arg1.method_10074()).method_27852(class_2246.field_10211)) {
               return null;
            } else {
               return xAsInt(arg1, class_2350.field_11036, arg2, class_2246.field_10211) >= 12 ? PetUniformBinder.Type_o.BAMBOO : null;
            }
         } else if (arg0.method_27852(class_2246.field_16999)) {
            return arg0.method_11654(class_2741.field_12497) == 3 ? PetUniformBinder.Type_o.BERRIES : null;
         } else if (arg0.method_27852(class_2246.field_10597)) {
            if (arg2.apply(arg1.method_10084()).method_27852(class_2246.field_10597)) {
               return null;
            } else {
               return xAsInt(arg1, class_2350.field_11033, arg2, class_2246.field_10597) >= 7 ? PetUniformBinder.Type_o.VINES : null;
            }
         } else if (arg0.method_27852(class_2246.field_28048) && arg0.method_11654(class_2741.field_28062) == class_2350.field_11033) {
            class_2680 class_2680 = arg2.apply(arg1.method_10084());
            if (class_2680.method_27852(class_2246.field_28048) && class_2680.method_11654(class_2741.field_28062) == class_2350.field_11033) {
               return null;
            } else {
               return xAsInt(
                        arg1,
                        class_2350.field_11033,
                        var1x -> {
                           class_2680 class_2680x = arg2.apply(var1x);
                           return class_2680x.method_27852(class_2246.field_28048)
                                 && class_2680x.method_11654(class_2741.field_28062) != class_2350.field_11033
                              ? class_2246.field_10124.method_9564()
                              : class_2680x;
                        },
                        class_2246.field_28048
                     )
                     >= 5
                  ? PetUniformBinder.Type_o.DRIPSTONE
                  : null;
            }
         } else {
            return null;
         }
      } else if (KAsBoolean(arg2.apply(arg1.method_10084()))) {
         return null;
      } else {
         int i = xAsInt(arg1, class_2350.field_11033, arg2, class_2246.field_9993, class_2246.field_10463);
         return i >= 14 || arg0.method_27852(class_2246.field_9993) && arg0.method_11654(class_2741.field_12517) == 25 && i >= 8 ? PetUniformBinder.Type_o.KELP : null;
      }
   }

   private static boolean KAsBoolean(class_2680 arg0) {
      return arg0.method_27852(class_2246.field_9993) || arg0.method_27852(class_2246.field_10463);
   }

   public static int xAsInt(class_2338 arg0, class_2350 arg1, Function<class_2338, class_2680> arg2, class_2248... arg3) {
      int i = 1;

      for (class_2339 class_2339 = arg0.method_25503(); i < 40; i++) {
         class_2339.method_10098(arg1);
         class_2680 class_2680 = arg2.apply(class_2339);
         byte AuraEffectDispatcher = 0;

         for (class_2248 class_2248 : arg3) {
            if (class_2680.method_27852(class_2248)) {
               AuraEffectDispatcher = 1;
               break;
            }
         }

         if (AuraEffectDispatcher == 0) {
            break;
         }
      }

      return i;
   }

   public static boolean DAsBoolean(class_2680 arg0, int arg1, class_2338 arg2, Function<class_2338, class_2680> arg3) {
      if (arg1 == 5 && (arg0.method_26215() || arg0.method_27852(class_2246.field_27161))) {
         for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
               for (int k = -1; k <= 1; k++) {
                  if (i != 0 || j != 0 || k != 0) {
                     class_2680 class_2680 = arg3.apply(arg2.method_10069(i, j, k));
                     if (class_2680.method_27852(class_2246.field_27159) || class_2680.method_27852(class_2246.field_27160)) {
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private PetUniformBinder() {
   }

   public static enum Type_o {
      KELP,
      BAMBOO,
      BERRIES,
      VINES,
      DRIPSTONE;
   }
}

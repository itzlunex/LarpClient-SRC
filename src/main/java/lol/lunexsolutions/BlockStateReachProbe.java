package lol.lunexsolutions;

import java.util.function.Function;
import java.util.function.ToIntFunction;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;

public final class BlockStateReachProbe {
   public static boolean qAsBoolean(class_2338 arg0, ToIntFunction<class_2338> arg1, Function<class_2338, class_2680> arg2) {
      int i = arg1.applyAsInt(arg0);
      if (i >= 3 && i <= 5 && !oAsBoolean(arg2.apply(arg0))) {
         byte AuraEffectDispatcher = 0;

         for (class_2350 class_2350 : class_2350.values()) {
            class_2338 class_2338 = arg0.method_10093(class_2350);
            int j = arg1.applyAsInt(class_2338);
            if (j < 0 || j > i || oAsBoolean(arg2.apply(class_2338))) {
               return false;
            }

            AuraEffectDispatcher = (byte)(AuraEffectDispatcher | (j == i - 1 ? 1 : 0));
         }

         return AuraEffectDispatcher != 0;
      } else {
         return false;
      }
   }

   private static boolean oAsBoolean(class_2680 arg0) {
      return arg0.method_26213() > 0 || arg0.method_27852(class_2246.field_10092) || arg0.method_27852(class_2246.field_22423);
   }

   private BlockStateReachProbe() {
   }
}

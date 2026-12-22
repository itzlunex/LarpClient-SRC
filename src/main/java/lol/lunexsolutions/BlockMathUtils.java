package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class BlockMathUtils {
   public static int vAsInt(double arg0) {
      return class_3532.method_15357(arg0 + 1.0E-6) - 1;
   }

   public static List<class_2338> oAsList(class_243 arg0, class_238 arg1, class_243 arg2, int arg3) {
      class_243 class_243 = new class_243(arg2.field_1352, 0.0, arg2.field_1350);
      if (class_243.method_1027() > 0.36) {
         class_243 = class_243.method_1029().method_1021(0.6);
      }

      double d0 = Math.clamp(arg1.method_17939() * 0.5 - 0.001, 0.0, 0.49);
      double PDoubleOps = Math.clamp(arg1.method_17941() * 0.5 - 0.001, 0.0, 0.49);
      LinkedHashSet linkedhashset = new LinkedHashSet();
      class_2338 class_2338 = new class_2338(class_3532.method_15357(arg0.field_1352), arg3, class_3532.method_15357(arg0.field_1350));
      linkedhashset.add(class_2338);

      for (double d2 : new double[]{0.0, 0.5, 1.0}) {
         class_243 class_243x = arg0.method_1019(class_243.method_1021(d2));

         for (double d3 : new double[]{-d0, 0.0, d0}) {
            for (double VoidPredicate3 : new double[]{-PDoubleOps, 0.0, PDoubleOps}) {
               linkedhashset.add(new class_2338(class_3532.method_15357(class_243x.field_1352 + d3), arg3, class_3532.method_15357(class_243x.field_1350 + VoidPredicate3)));
            }
         }
      }

      ArrayList arraylist = new ArrayList(linkedhashset);
      arraylist.remove(class_2338);
      final class_243 basePos = arg0;
      arraylist.sort(
         Comparator.comparingDouble(
            var1x -> net.minecraft.class_243.method_24953((class_2382)var1x).method_18805(1.0, 0.0, 1.0).method_1025(basePos.method_18805(1.0, 0.0, 1.0))
         )
      );
      arraylist.addFirst(class_2338);
      return List.copyOf(arraylist.subList(0, Math.min(9, arraylist.size())));
   }

   private BlockMathUtils() {
   }
}

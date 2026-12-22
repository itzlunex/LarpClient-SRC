package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;

public final class PetTintBlender {
   public static final List<BoxListHelper.Type_w> d = dAsList();

   private static List<BoxListHelper.Type_w> dAsList() {
      class_243[] aclass_243 = new class_243[6];

      for (int i = 0; i < 6; i++) {
         double d0 = i * 3.141592653589793 / 3.0 - 1.5707963267948966;
         aclass_243[i] = new class_243(Math.cos(d0), 0.0, Math.sin(d0));
      }

      ArrayList arraylist = new ArrayList();

      for (int k = 0; k < 2; k++) {
         for (int j = 0; j < 3; j++) {
            arraylist.add(new BoxListHelper.Type_w(aclass_243[k + j * 2], aclass_243[k + (j * 2 + 2) % 6], 0.5));
         }
      }

      return List.copyOf(arraylist);
   }

   public static double kAsDouble(double arg0, double arg2, double arg4) {
      return arg0 + arg2 * arg4;
   }

   private PetTintBlender() {
   }
}

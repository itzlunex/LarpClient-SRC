package lol.lunexsolutions.module;

import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class ModuleLineSmoother {
   private ModuleLineSmoother() {
   }

   public static class_243 AAsVec3d(class_1309 arg0, double arg1) {
      double d0 = class_3532.method_15350(arg1, 0.0, 4.0);
      class_243 class_243 = arg0.method_73189();
      if (d0 <= 9.999999747378752E-5) {
         return class_243;
      } else {
         class_243 class_243x = new class_243(
            arg0.method_23317() - arg0.field_6014, arg0.method_23318() - arg0.field_6036, arg0.method_23321() - arg0.field_5969
         );
         class_243 class_243xx = class_243x.method_1021(0.699999988079071).method_1019(arg0.method_18798().method_1021(0.30000001192092896));
         if (Double.isFinite(class_243xx.field_1352)
            && Double.isFinite(class_243xx.field_1351)
            && Double.isFinite(class_243xx.field_1350)
            && !(class_243xx.method_1027() < 9.999999974752427E-7)) {
            if (arg0.method_24828()) {
               class_243xx = new class_243(class_243xx.field_1352, 0.0, class_243xx.field_1350);
            }

            class_243 class_243xxx = class_243xx.method_1021(d0);
            double PDoubleOps = 6.0;
            if (class_243xxx.method_1027() > PDoubleOps * PDoubleOps) {
               class_243xxx = class_243xxx.method_1029().method_1021(PDoubleOps);
            }

            return class_243.method_1019(class_243xxx);
         } else {
            return class_243;
         }
      }
   }
}

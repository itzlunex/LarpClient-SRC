package lol.lunexsolutions;

import net.minecraft.class_310;
import net.minecraft.class_437;

public interface f {
   void lunexOpenMenuPopup();

   wz lunexMenuPopup();

   boolean lunexDrawingMenuPopup();

   static wz pAsWz(class_437 arg0) {
      return arg0 instanceof f f ? f.lunexMenuPopup() : null;
   }

   static aq.Type_x bAsAq_Type_x(class_437 arg0) {
      if (class_310.method_1551().field_1687 != null) {
         return aq.Type_x.REST;
      } else {
         wz wz = pAsWz(arg0);
         return wz == null ? aq.Type_x.REST : wz.AAsAq_Type_x();
      }
   }

   static boolean CAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
      return clientpreferences.Z && clientpreferences.L != WorldTimePreset.Type_b.STATIC && (Double)class_310.field_1690.method_45581().method_41753() > 0.0;
   }
}

package lol.lunexsolutions;

import net.minecraft.class_310;
import net.minecraft.class_437;

public interface PetTrailRenderer {
   void openMenuPopup();

   AnimationStateTracker menuPopup();

   boolean drawingMenuPopup();

   static AnimationStateTracker pAsWz(class_437 arg0) {
      return arg0 instanceof PetTrailRenderer PetTrailRenderer ? PetTrailRenderer.menuPopup() : null;
   }

   static Aq.Type_x bAsAq_Type_x(class_437 arg0) {
      if (class_310.method_1551().field_1687 != null) {
         return Aq.Type_x.REST;
      } else {
         AnimationStateTracker AnimationStateTracker = pAsWz(arg0);
         return AnimationStateTracker == null ? Aq.Type_x.REST : AnimationStateTracker.AAsAq_Type_x();
      }
   }

   static boolean CAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
      return clientpreferences.Z && clientpreferences.L != WorldTimePreset.Type_b.STATIC && (Double)class_310.field_1690.method_45581().method_41753() > 0.0;
   }
}

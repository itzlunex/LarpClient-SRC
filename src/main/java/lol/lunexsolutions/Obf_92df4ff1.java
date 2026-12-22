package lol.lunexsolutions;

import lol.lunexsolutions.module.Aura;
import lol.lunexsolutions.module.TargetStrafe;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class Obf_92df4ff1 {
   public static class_241 Obf_92df4ff1(class_241 arg0, float arg1, float arg2) {
      double d0 = Math.toRadians(arg1 - arg2);
      double PDoubleOps = Math.cos(d0);
      double d2 = Math.sin(d0);
      return new class_241((float)(arg0.field_1343 * PDoubleOps - arg0.field_1342 * d2), (float)(arg0.field_1343 * d2 + arg0.field_1342 * PDoubleOps));
   }

   public static class_241 hAsVec2f(class_241 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1724 != null && !TargetStrafe.yAsBoolean() && hAsBoolean() && !KAsBoolean()
         ? Obf_92df4ff1(arg0, AuraCombatState.jAsFloat(), class_310.field_1724.method_36454())
         : arg0;
   }

   public static boolean hAsBoolean() {
      AuraCombatState.Type_u AuraCombatState$type_u = AuraCombatState.AuraCombatState();
      if (AuraCombatState$type_u != AuraCombatState.Type_u.AUTOTRAP
         && AuraCombatState$type_u != AuraCombatState.Type_u.AUTOWEB
         && AuraCombatState$type_u != AuraCombatState.Type_u.SCAFFOLD
         && AuraCombatState$type_u != AuraCombatState.Type_u.AUTOANCHOR
         && AuraCombatState$type_u != AuraCombatState.Type_u.MACE
         && AuraCombatState$type_u != AuraCombatState.Type_u.AUTOCRYSTAL
         && AuraCombatState$type_u != AuraCombatState.Type_u.PEARLCATCH
         && AuraCombatState$type_u != AuraCombatState.Type_u.WINDHOP) {
         Aura aura = Aura.fAsAura();
         return aura != null && aura.DAsBoolean();
      } else {
         return true;
      }
   }

   public static boolean KAsBoolean() {
      AuraCombatState.Type_u AuraCombatState$type_u = AuraCombatState.AuraCombatState();
      return (
            AuraCombatState$type_u == AuraCombatState.Type_u.MACE
               || AuraCombatState$type_u == AuraCombatState.Type_u.AUTOTRAP
               || AuraCombatState$type_u == AuraCombatState.Type_u.AUTOWEB
               || AuraCombatState$type_u == AuraCombatState.Type_u.SCAFFOLD
               || AuraCombatState$type_u == AuraCombatState.Type_u.AUTOANCHOR
               || AuraCombatState$type_u == AuraCombatState.Type_u.AUTOCRYSTAL
               || AuraCombatState$type_u == AuraCombatState.Type_u.PEARLCATCH
               || AuraCombatState$type_u == AuraCombatState.Type_u.WINDHOP
         )
         && !TargetStrafe.yAsBoolean();
   }

   public static class_10185 eAsPlayerInput(class_746 arg0, class_10185 arg1) {
      if (arg0 != null && KAsBoolean()) {
         float f = arg1.comp_3159() == arg1.comp_3160() ? 0.0F : (arg1.comp_3159() ? 1.0F : -1.0F);
         float f1 = arg1.comp_3161() == arg1.comp_3162() ? 0.0F : (arg1.comp_3161() ? 1.0F : -1.0F);
         if (f == 0.0F && f1 == 0.0F) {
            return arg1;
         } else {
            double d0 = class_3532.method_15338(Math.toDegrees(Aura.rAsDouble(AuraCombatState.jAsFloat(), f, f1)));
            float[] afloat = Aura.sAsFloatArray(d0, arg0.method_36454());
            arg0.field_3913.field_55868 = new class_241(afloat[1], afloat[0]).method_35581();
            return new class_10185(afloat[0] > 0.0F, afloat[0] < 0.0F, afloat[1] > 0.0F, afloat[1] < 0.0F, arg1.comp_3163(), arg1.comp_3164(), arg1.comp_3165());
         }
      } else {
         return arg1;
      }
   }

   private Obf_92df4ff1() {
   }
}

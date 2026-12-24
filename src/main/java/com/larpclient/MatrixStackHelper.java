package com.larpclient;

import com.larpclient.module.Aura;
import com.larpclient.module.TargetStrafe;
import net.minecraft.class_10185;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class MatrixStackHelper {
   public static class_241 TAsVec2f(class_241 arg0, float arg1, float arg2) {
      double d0 = Math.toRadians(arg1 - arg2);
      double d1 = Math.cos(d0);
      double d2 = Math.sin(d0);
      return new class_241((float)(arg0.field_1343 * d1 - arg0.field_1342 * d2), (float)(arg0.field_1343 * d2 + arg0.field_1342 * d1));
   }

   public static class_241 hAsVec2f(class_241 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return class_310.field_1724 != null && !TargetStrafe.yAsBoolean() && hAsBoolean() && !KAsBoolean()
         ? TAsVec2f(arg0, FreecamCamera.jAsFloat(), class_310.field_1724.method_36454())
         : arg0;
   }

   public static boolean hAsBoolean() {
      FreecamCamera.Type_u p5$type_u = FreecamCamera.NAsP5_Type_u();
      if (p5$type_u != FreecamCamera.Type_u.AUTOTRAP
         && p5$type_u != FreecamCamera.Type_u.AUTOWEB
         && p5$type_u != FreecamCamera.Type_u.SCAFFOLD
         && p5$type_u != FreecamCamera.Type_u.AUTOANCHOR
         && p5$type_u != FreecamCamera.Type_u.MACE
         && p5$type_u != FreecamCamera.Type_u.AUTOCRYSTAL
         && p5$type_u != FreecamCamera.Type_u.PEARLCATCH
         && p5$type_u != FreecamCamera.Type_u.WINDHOP) {
         Aura aura = Aura.fAsAura();
         return aura != null && aura.DAsBoolean();
      } else {
         return true;
      }
   }

   public static boolean KAsBoolean() {
      FreecamCamera.Type_u p5$type_u = FreecamCamera.NAsP5_Type_u();
      return (
            p5$type_u == FreecamCamera.Type_u.MACE
               || p5$type_u == FreecamCamera.Type_u.AUTOTRAP
               || p5$type_u == FreecamCamera.Type_u.AUTOWEB
               || p5$type_u == FreecamCamera.Type_u.SCAFFOLD
               || p5$type_u == FreecamCamera.Type_u.AUTOANCHOR
               || p5$type_u == FreecamCamera.Type_u.AUTOCRYSTAL
               || p5$type_u == FreecamCamera.Type_u.PEARLCATCH
               || p5$type_u == FreecamCamera.Type_u.WINDHOP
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
            double d0 = class_3532.method_15338(Math.toDegrees(Aura.rAsDouble(FreecamCamera.jAsFloat(), f, f1)));
            float[] afloat = Aura.sAsFloatArray(d0, arg0.method_36454());
            arg0.field_3913.field_55868 = new class_241(afloat[1], afloat[0]).method_35581();
            return new class_10185(afloat[0] > 0.0F, afloat[0] < 0.0F, afloat[1] > 0.0F, afloat[1] < 0.0F, arg1.comp_3163(), arg1.comp_3164(), arg1.comp_3165());
         }
      } else {
         return arg1;
      }
   }

   private MatrixStackHelper() {
   }
}

package lol.lunexsolutions;

import lol.lunexsolutions.module.Module;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class PlayerStateCheck {
   private static PlayerStateCheck.Type_s f;
   private static Module y;
   private static float t;
   private static float F;

   public static void bAsVoid() {
      f = null;
      y = null;
   }

   public static boolean CAsBoolean(PlayerStateCheck.Type_s arg0) {
      return f == arg0;
   }

   public static boolean YAsBoolean() {
      return f != null;
   }

   public static boolean vAsBoolean(PlayerStateCheck.Type_s arg0, PlayerStateCheck.Type_s arg1) {
      return arg1 == null || arg0.ordinal() > arg1.ordinal();
   }

   public static void yAsVoid(PlayerStateCheck.Type_s arg0, float arg1, float arg2, double arg3) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 != null) {
         gAsVoid(arg0, arg1, arg2, arg3, class_746.method_36454(), class_746.method_36455());
      }
   }

   public static void gAsVoid(PlayerStateCheck.Type_s arg0, float arg1, float arg2, double arg3, float arg5, float arg6) {
      if (arg0 == f || vAsBoolean(arg0, f)) {
         f = arg0;
         y = null;
         float[] afloat = kAsFloatArray(arg5, arg6, arg1, arg2, arg3);
         t = afloat[0];
         F = afloat[1];
      }
   }

   public static void RAsVoid(Module arg0, PlayerStateCheck.Type_s arg1, float arg2, float arg3, double arg4) {
      yAsVoid(arg1, arg2, arg3, arg4);
      if (f == arg1) {
         y = arg0;
      }
   }

   public static float[] kAsFloatArray(float arg0, float arg1, float arg2, float arg3, double arg4) {
      double d0 = arg4 <= 0.0 ? 1.0 : Math.clamp(arg4, 0.0, 1.0);
      return new float[]{arg0 + class_3532.method_15393(arg2 - arg0) * (float)d0, class_3532.method_15363(arg1 + (arg3 - arg1) * (float)d0, -90.0F, 90.0F)};
   }

   public static void aAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (f != null && b_.tAsBoolean(y) && (y == null || y.isRuntimeActive())) {
         class_310.field_1724.method_36456(t);
         class_310.field_1724.method_36457(F);
      }
   }

   public static float[] QAsFloatArray(class_243 arg0, class_243 arg1) {
      class_243 class_243 = arg1.method_1020(arg0);
      return new float[]{
         (float)Math.toDegrees(Math.atan2(class_243.field_1350, class_243.field_1352)) - 90.0F,
         (float)(-Math.toDegrees(Math.atan2(class_243.field_1351, Math.hypot(class_243.field_1352, class_243.field_1350))))
      };
   }

   private PlayerStateCheck() {
   }

   public static enum Type_s {
      AUTODRAIN,
      TUNNEL,
      PLACEMENT,
      AURA,
      MACE,
      AUTOCART,
      AUTOCRYSTAL,
      AUTOMLG,
      WINDHOP,
      PEARLCATCH;
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.ActionOwnership;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import java.util.Optional;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class ModuleGeneralRenderer {
   private static final int d = 64;
   private static final float o = 3.5F;
   private static final double h = 0.06;
   private static final double e = 0.07;
   private static Object Q;
   private static long s = -9223372036854775808L;
   private static double z;
   private static double X = 0.0 / 0.0;

   public static void hAsVoid() {
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register(ModuleGeneralRenderer::QAsVoid);
   }

   private static void QAsVoid(WorldRenderContext arg0) {
      Mace mace = Mace.yAsMace();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (mace != null
         && mace.isRuntimeActive()
         && class_310.field_1724 != null
         && class_310.field_1687 != null
         && class_310.field_1755 == null
         && !class_310.field_1690.field_1842) {
         float f = class_310.method_61966().method_60637(false);
         ZAsVoid(mace, class_310, f);
         PAsVoid(mace, class_310.field_1724, f);
      }
   }

   private static void ZAsVoid(Mace arg0, class_310 arg1, float arg2) {
      class_746 class_746 = arg1.field_1724;
      long i = arg1.field_1687.method_75260();
      if (Q != arg1.field_1687 || s != i) {
         Q = arg1.field_1687;
         s = i;
         z = arg0.YAsDouble(class_746);
         X = z > 0.0 ? qAsDouble(arg1, class_746, z) : 0.0 / 0.0;
      }

      WAsVoid(class_746, z, X, arg2);
   }

   private static void WAsVoid(class_746 arg0, double arg1, double arg3, float arg5) {
      if (!(arg1 <= 0.0) && !Double.isNaN(arg3)) {
         class_243 class_243 = arg0.method_30950(arg5);
         double d0 = ActionOwnership.UAsDouble(arg1, class_243.field_1351 + arg0.method_5751(), arg3);
         if (!(d0 <= 0.0)) {
            class_243 class_243x = new class_243(class_243.field_1352, arg3 + 0.06, class_243.field_1350);
            int i = Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -1, 0.3) | 0xFF000000;

            for (int j = 0; j < 64; j++) {
               class_12180.method_75546(JAsVec3d(class_243x, j, d0), JAsVec3d(class_243x, j + 1, d0), i, 3.5F);
            }
         }
      }
   }

   private static double qAsDouble(class_310 arg0, class_746 arg1, double arg2) {
      class_243 class_243 = arg1.method_73189().method_1031(0.0, 0.05, 0.0);
      class_243 class_243x = arg1.method_33571().method_1023(0.0, 1.8 + arg2, 0.0);
      class_3965 class_3965 = arg0.field_1687.method_17742(new class_3959(class_243, class_243x, class_3960.field_17558, class_242.field_1348, arg1));
      return class_3965.method_17783() == class_240.field_1332 ? class_3965.method_17784().field_1351 : 0.0 / 0.0;
   }

   private static void PAsVoid(Mace arg0, class_746 arg1, float arg2) {
      class_1309 class_1309 = arg0.JAsLivingEntity();
      if (class_1309 != null) {
         PlayerActionHandler(arg1, class_1309, arg2);
      }
   }

   private static void PlayerActionHandler(class_746 arg0, class_1309 arg1, float arg2) {
      class_238 class_238 = arg1.method_5829().method_997(arg1.method_30950(arg2).method_1020(arg1.method_73189()));
      class_243 class_243 = arg0.method_5836(arg2);
      class_243 class_243x = arg0.method_5828(arg2);
      class_243 class_243xx = class_243.method_1019(class_243x.method_1021(class_243.method_1022(class_238.method_1005()) + class_238.method_995()));
      Optional<class_243> optional = class_238.method_1014(arg1.method_5871()).method_992(class_243, class_243xx);
      int i = (optional.isPresent() ? Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -8327246, 0.35) : Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -12672, 0.5)) | 0xFF000000;
      class_12180.method_75541(class_238, class_12179.method_75536(i, 2.0F)).method_75533();
      class_243 class_243xxx = optional.orElseGet(() -> dAsVec3d(class_243, class_243, class_238.method_1005()));
      class_12180.method_75541(new class_238(class_243xxx, class_243xxx).method_1014(0.07), class_12179.method_75539(i)).method_75533();
   }

   private static class_243 dAsVec3d(class_243 arg0, class_243 arg1, class_243 arg2) {
      return arg0.method_1019(arg1.method_1021(Math.max(0.0, arg2.method_1020(arg0).method_1026(arg1))));
   }

   private static class_243 JAsVec3d(class_243 arg0, int arg1, double arg2) {
      double d0 = 6.283185307179586 * arg1 / 64.0;
      return arg0.method_1031(Math.cos(d0) * arg2, 0.0, Math.sin(d0) * arg2);
   }

   private ModuleGeneralRenderer() {
   }
}

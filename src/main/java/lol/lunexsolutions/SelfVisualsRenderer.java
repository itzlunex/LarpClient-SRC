package lol.lunexsolutions;

import lol.lunexsolutions.module.SelfVisuals;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class SelfVisualsRenderer {
   private static final MotionTrailBuffer v = new MotionTrailBuffer();
   private static final RibbonCapacity.Type_v[] E = new RibbonCapacity.Type_v[3];
   private static final class_243[] o = new class_243[3];
   private static Object T;
   private static Object N;
   private static class_243 c;
   private static class_243 m;
   private static double j;
   private static double H;
   private static double l;
   private static double C;
   private static double z;
   private static double a;
   private static int R;
   private static int q;
   private static boolean P;
   private static boolean F;

   public static void uAsVoid() {
      FontPreset.aAsVoid();
      N = null;
      T = null;
      m = null;
      c = null;
      P = false;
   }

   public static void AAsVoid(float arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      SelfVisuals selfvisuals = SelfVisuals.zAsSelfVisuals();
      class_746 class_746 = class_310.field_1724;
      if (selfvisuals != null
         && selfvisuals.tAsBoolean()
         && selfvisuals.z.pAsBoolean("Comets")
         && class_746 != null
         && class_746.method_5805()
         && !class_746.method_5767()
         && !class_746.method_7325()) {
         class_243 class_243 = class_746.method_73189();
         int i = T != class_746 || N != class_310.field_1687 || c != null && c.method_1025(class_243) > 64.0 ? 1 : 0;
         if (i != 0) {
            uAsVoid();
         }

         T = class_746;
         N = class_310.field_1687;
         c = class_243;
         m = class_746.method_30950(arg0).method_1025(class_243) > 64.0 ? class_243 : class_746.method_30950(arg0);
         H = class_746.method_17682();
         l = MotionTrailBuffer.BowChargeMath(selfvisuals.w.getValue(), H);
         C = selfvisuals.Q.getValue();
         z = selfvisuals.A.getValue();
         F = selfvisuals.S.getValue();
         R = selfvisuals.N.getValue() ? AutoCloseableResource.w : selfvisuals.D.getValue();
         q = selfvisuals.N.getValue() ? AutoCloseableResource.Q : selfvisuals.H.getValue();
         j = JDoubleOps.RDoubleOps();
         double d0 = Math.max(selfvisuals.v.getValue(), class_746.method_17681() * 0.71 + l);
         FontPreset.VAsVoid(j, selfvisuals.T.getValue(), d0, C);
         a = FontPreset.yAsDouble(j);
         class_243 class_243x = class_310.field_1773.method_19418().method_71156();

         for (int j = 0; j < 3; j++) {
            RibbonCapacity.Type_v ribboncapacity$type_v = E[j];
            ribboncapacity$type_v.rAsVoid();
            class_243 class_243xx = o[j] = MotionTrailBuffer.dAsVec3d(FontPreset.gAsVec3d(j), m, H, l);

            for (int k = 0; k <= FontPreset.rAsInt(); k++) {
               class_243 class_243xxx = k == FontPreset.rAsInt() ? class_243xx : MotionTrailBuffer.dAsVec3d(FontPreset.bAsVec3d(j, k), m, H, l);
               double PDoubleOps = k == FontPreset.rAsInt() ? 1.0 : Math.clamp(1.0 - (j - FontPreset.wAsDouble(k)) / C, 0.0, 1.0);
               ribboncapacity$type_v.bAsVoid(class_243xxx, l * 1.4 * PDoubleOps * PDoubleOps, Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(q, R, PDoubleOps), PDoubleOps * PDoubleOps * z * a));
            }

            ribboncapacity$type_v.zAsVoid();
            ribboncapacity$type_v.aAsVoid(class_243x);
         }

         P = true;
      } else {
         uAsVoid();
      }
   }

   public static boolean zAsBoolean() {
      return P && F;
   }

   public static void iAsVoid(EffectGeometryRenderer arg0, boolean arg1) {
      if (P && (!arg1 || F)) {
         arg0.blend(ParticleEmitterConfig.Type_g.ADDITIVE);

         for (int i = 0; i < 3; i++) {
            class_243 class_243 = o[i];
            arg0.hAsVoid(E[i], true);
            arg0.cAsVoid(
               class_243.field_1352,
               class_243.field_1351,
               class_243.field_1350,
               l * 2.2,
               0.0,
               Obf_fb0f88b2.pAsInt(R, 0.35 * z * a),
               ParticleEmitterEngine.Type_a.Glow,
               0.0,
               0.0,
               0.0
            );
            arg0.cAsVoid(
               class_243.field_1352,
               class_243.field_1351,
               class_243.field_1350,
               l,
               0.0,
               Obf_fb0f88b2.pAsInt(R, 0.9 * a),
               ParticleEmitterEngine.Type_a.Circle,
               0.0,
               0.0,
               0.0
            );
            arg0.cAsVoid(
               class_243.field_1352,
               class_243.field_1351,
               class_243.field_1350,
               l * 0.55,
               0.0,
               Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(R, R & 0xFF000000 | 16777215, 0.8), a),
               ParticleEmitterEngine.Type_a.Glow,
               0.0,
               0.0,
               0.0
            );
         }

         arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);
      }
   }

   private SelfVisualsRenderer() {
   }

   static {
      for (int i = 0; i < E.length; i++) {
         E[i] = new RibbonCapacity.Type_v(257);
      }
   }
}

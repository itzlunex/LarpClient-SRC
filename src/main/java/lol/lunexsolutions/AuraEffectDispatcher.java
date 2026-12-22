package lol.lunexsolutions;

import net.minecraft.class_243;

public final class AuraEffectDispatcher {
   public static void yAsVoid(
      EffectGeometryRenderer arg0, KillFX arg1, Az.Type_x[] arg2, double arg3, int arg5, int arg6, boolean arg7, MathUtils3d.Type_z arg8, Az.Type_z arg9, PetParticleEmitter.Type_g arg10
   ) {
      arg0.blend(ParticleEmitterConfig.Type_g.ADDITIVE);
      double d0 = arg7 ? 0.55 : 1.0;
      switch (arg1.C) {
         case EXECUTION:
            RAsVoid(arg0, arg1, arg2, arg3, arg5, arg6, d0);
            break;
         case SINGULARITY:
            XVoidOps(arg0, arg1, arg3, arg5, arg6, d0);
            break;
         case SOUL_PYRE:
            bAsVoid(arg0, arg1, arg3, arg5, arg6, d0);
            break;
         case STAR_OF_DAVID:
            XVoidOps(arg0, arg1, arg3, arg5, arg6, d0, arg8);
            break;
         case TUNG_TUNG:
            vAsVoid(arg0, arg1, arg9, arg3, arg5, arg6, d0);
            break;
         case TUNG_TUNG_FLOSS:
            bAsVoid(arg0, arg1, arg10, arg3, arg5, arg6, d0);
      }
   }

   private static void bAsVoid(EffectGeometryRenderer arg0, KillFX arg1, PetParticleEmitter.Type_g arg2, double arg3, int arg5, int arg6, double arg7) {
      if (arg2 != null) {
         double d0 = KillFX.GAsDouble(arg3, 0.0, 0.78) * arg7;
         ZAsVoid(arg0, arg2.feet().method_1031(0.0, 0.025, 0.0), 0.52, 0.025, arg5, d0 * 0.7);
         double PDoubleOps = arg3 - 1.62;
         class_243 class_243 = arg1.X.method_1031(-Math.sin(arg1.M) * 0.84, 0.42, Math.cos(arg1.M) * 0.84);
         double d2 = KillFX.GAsDouble(PDoubleOps, 0.0, 0.55) * arg7;
         ZAsVoid(arg0, class_243, 0.18 + Math.max(0.0, PDoubleOps) * 2.4, 0.04, arg5, d2);
         ZAsVoid(arg0, class_243.method_1031(0.0, 0.015, 0.0), 0.15 + Math.max(0.0, PDoubleOps) * 1.8, 0.016, arg6, d2 * 0.7);
         Obf_5819aee9(arg0, arg1, PDoubleOps, class_243, arg5, arg6, 28, 1.1, arg7 * 0.7);
         double d3 = KillFX.GAsDouble(arg3, 2.16, 6.94) * arg7;
         double VoidPredicate3 = 0.5 + 0.5 * Math.cos((arg3 - 2.16) * 3.141592653589793 * 4.0 / 1.12);
         ZAsVoid(arg0, class_243.method_1031(0.0, 0.025, 0.0), 0.38 + VoidPredicate3 * 0.06, 0.012, arg5, d3 * 0.22);

         for (class_243 class_243x : new class_243[]{arg2.rightHand(), arg2.leftHand()}) {
            arg0.QuaternionDoubleMath(class_243x.field_1352, class_243x.field_1351, class_243x.field_1350, 0.035, 0.0, Obf_fb0f88b2.pAsInt(arg6, d3 * 0.65));
         }

         double d6 = KillFX.GAsDouble(arg3, 6.640000000000001, 7.5) * arg7;

         for (int i = 0; i < 12; i++) {
            double Obf_e9a65e8b = arg1.rAsDouble(i + 970) * 3.141592653589793 * 2.0;
            double Obf_37bd83b7 = arg1.rAsDouble(i + 990) * 3.6;
            class_243 class_243x = arg2.feet().method_1031(Math.cos(Obf_e9a65e8b) * 0.45, Obf_37bd83b7 + (arg3 - 6.640000000000001) * 0.3, Math.sin(Obf_e9a65e8b) * 0.45);
            arg0.QuaternionDoubleMath(class_243x.field_1352, class_243x.field_1351, class_243x.field_1350, 0.022, Obf_e9a65e8b, Obf_fb0f88b2.pAsInt(arg5, d6 * 0.5));
         }
      }
   }

   private static void vAsVoid(EffectGeometryRenderer arg0, KillFX arg1, Az.Type_z arg2, double arg3, int arg5, int arg6, double arg7) {
      if (arg2 != null) {
         double d0 = KillFX.GAsDouble(arg3, 0.0, 1.8) * arg7;
         ZAsVoid(arg0, arg2.feet().method_1031(0.0, 0.035, 0.0), 0.72, 0.024, arg5, d0 * 0.65);
         ZAsVoid(arg0, arg2.feet().method_1031(0.0, 0.04, 0.0), 0.92, 0.01, arg6, d0 * 0.35);
         double PDoubleOps = KillFX.GAsDouble(arg3, 0.0, 0.85) * arg7;

         for (int i = 0; i < 24; i++) {
            double d2 = i / 24.0;
            double d3 = d2 * 3.141592653589793 * 5.0 + arg3 * 5.0;
            class_243 class_243 = arg2.feet().method_1031(Math.cos(d3) * 0.52, d2 * 3.6, Math.sin(d3) * 0.52);
            arg0.QuaternionDoubleMath(class_243.field_1352, class_243.field_1351, class_243.field_1350, 0.025, d3, Obf_fb0f88b2.pAsInt(arg6, PDoubleOps * Math.sin(d2 * 3.141592653589793)));
         }

         double Obf_e9a65e8b = KillFX.GAsDouble(arg3, 1.28, 1.86) * arg7;

         for (int j = 1; j < arg2.trail().length; j++) {
            double d8 = (double)j / arg2.trail().length;
            iAsVoid(arg0, arg2.trail()[j - 1], arg2.trail()[j], 0.085 * d8, arg5, arg6, Obf_e9a65e8b * d8);
         }

         class_243 class_243 = arg2.tip();
         arg0.QuaternionDoubleMath(class_243.field_1352, class_243.field_1351, class_243.field_1350, 0.09, 0.0, Obf_fb0f88b2.pAsInt(arg6, Obf_e9a65e8b * 0.8));
         double d9 = arg3 - 1.56;
         double d10 = KillFX.GAsDouble(d9, 0.0, 0.65) * arg7;
         class_243 class_243x = arg1.X.method_1031(0.0, 1.65, 0.0);
         arg0.QuaternionDoubleMath(class_243x.field_1352, class_243x.field_1351, class_243x.field_1350, 0.18 + d10 * 0.22, arg3, Obf_fb0f88b2.pAsInt(arg6, d10));
         ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.04, 0.0), 0.15 + Math.max(0.0, d9) * 3.1, 0.06, arg5, d10);
         ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.045, 0.0), 0.12 + Math.max(0.0, d9) * 2.35, 0.018, arg6, d10 * 0.7);
         Obf_5819aee9(arg0, arg1, d9, class_243x, arg5, arg6, 40, 1.7, arg7);
         double VoidPredicate3 = KillFX.GAsDouble(arg3, 3.25, 4.6) * arg7;

         for (int k = 0; k < 16; k++) {
            double Obf_37bd83b7 = arg1.rAsDouble(k + 930);
            double d6 = arg1.rAsDouble(k + 950) * 3.141592653589793 * 2.0;
            class_243 class_243xx = arg2.feet()
               .method_1031(Math.cos(d6) * (0.35 + Obf_37bd83b7 * 0.4), Obf_37bd83b7 * 3.6 + Math.max(0.0, arg3 - 3.25) * 0.45, Math.sin(d6) * (0.35 + Obf_37bd83b7 * 0.4));
            arg0.QuaternionDoubleMath(class_243xx.field_1352, class_243xx.field_1351, class_243xx.field_1350, 0.025, d6, Obf_fb0f88b2.pAsInt(arg5, VoidPredicate3 * 0.65));
         }
      }
   }

   private static void XVoidOps(EffectGeometryRenderer arg0, KillFX arg1, double arg2, int arg4, int arg5, double arg6, MathUtils3d.Type_z arg8) {
      double d0 = MathUtils3d.AAsDouble(arg2);
      double PDoubleOps = KillFX.mAsDouble((4.6 - arg2) / 0.75);
      double d2 = KillFX.GAsDouble(arg2, 0.0, 1.55) * arg6;
      double d3 = 1.7 * KillFX.mAsDouble(arg2 / 0.85);
      ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.04, 0.0), 0.65 + 0.2 * Math.sin(arg2 * 3.0), 0.025, arg4, d2);

      for (int i = 0; i < 2; i++) {
         class_243 class_243 = null;

         for (int j = 0; j <= 30; j++) {
            double VoidPredicate3 = j / 30.0;
            double Obf_37bd83b7 = VoidPredicate3 * 3.141592653589793 * 3.0 + arg2 * 4.0 + i * 3.141592653589793;
            class_243 class_243x = arg1.X.method_1031(Math.cos(Obf_37bd83b7) * 0.52, d3 + VoidPredicate3 * 1.8, Math.sin(Obf_37bd83b7) * 0.52);
            if (class_243 != null) {
               iAsVoid(arg0, class_243, class_243x, 0.025, arg4, arg5, d2 * Math.sin(VoidPredicate3 * 3.141592653589793));
            }

            class_243 = class_243x;
         }
      }

      class_243 class_243 = MathUtils3d.IAsVec3d(arg1, arg2);
      double d9 = KillFX.GAsDouble(arg2, 1.75, 2.5);
      double d10 = d0 * PDoubleOps * arg6 * (0.6 + 0.12 * Math.sin(arg2 * 4.0) + d9 * 0.35);

      for (int l = 0; l < 6; l++) {
         MathUtils3d.Type_j MathUtils3d$type_j = MathUtils3d.nAsAa_Type_j(arg1, arg2, arg8, l);
         class_243 class_243x = MathUtils3d$type_j.center().method_35590(MathUtils3d$type_j.from(), d0);
         class_243 class_243xx = MathUtils3d$type_j.center().method_35590(MathUtils3d$type_j.to(), d0);
         iAsVoid(arg0, class_243x, class_243xx, 0.065, arg4, arg5, d10);
         class_243 class_243xxx = MathUtils3d$type_j.from();
         arg0.QuaternionDoubleMath(class_243xxx.field_1352, class_243xxx.field_1351, class_243xxx.field_1350, 0.07 + d9 * 0.055, arg2 + l, Obf_fb0f88b2.pAsInt(arg5, d10));

         for (int k = 0; k < 3; k++) {
            double d6 = (arg2 * 0.45 + l * 0.13 + k / 3.0) % 1.0;
            class_243 class_243xxxx = class_243x.method_35590(class_243xx, d6).method_1019(arg8.normal().method_1021(0.13));
            arg0.QuaternionDoubleMath(class_243xxxx.field_1352, class_243xxxx.field_1351, class_243xxxx.field_1350, 0.025, 0.0, Obf_fb0f88b2.pAsInt(arg5, d10 * 0.7));
         }
      }

      double d11 = (d0 * 0.6 + d9 * 0.4) * PDoubleOps * arg6;
      if (d11 > 0.001) {
         arg0.TextStyleHelper(
            class_243.field_1352,
            class_243.field_1351,
            class_243.field_1350,
            1.1729999999999998 + d9 * 0.18,
            0.018,
            Obf_fb0f88b2.pAsInt(arg4, d11 * 0.55),
            arg8.normal().field_1352,
            arg8.normal().field_1351,
            arg8.normal().field_1350
         );
      }

      double d12 = arg2 - 3.8;
      if (d12 >= 0.0) {
         double d13 = KillFX.GAsDouble(d12, 0.0, 0.8) * arg6;

         for (int i1 = 0; i1 < 24; i1++) {
            double Obf_e9a65e8b = arg1.rAsDouble(i1 + 700) * 3.141592653589793 * 2.0;
            double d8 = 1.02 + d12 * (0.4 + arg1.rAsDouble(i1 + 730));
            class_243 class_243x = class_243.method_1019(arg8.right().method_1021(Math.cos(Obf_e9a65e8b) * d8)).method_1019(arg8.up().method_1021(Math.sin(Obf_e9a65e8b) * d8));
            arg0.QuaternionDoubleMath(class_243x.field_1352, class_243x.field_1351, class_243x.field_1350, 0.025, Obf_e9a65e8b, Obf_fb0f88b2.pAsInt(arg5, d13));
         }
      }
   }

   private static void RAsVoid(EffectGeometryRenderer arg0, KillFX arg1, Az.Type_x[] arg2, double arg3, int arg5, int arg6, double arg7) {
      double d0 = 1.7 * KillFX.mAsDouble(arg3 / 0.85);
      double PDoubleOps = KillFX.GAsDouble(arg3, 0.0, 1.4) * arg7;
      ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.035, 0.0), 0.65 + 0.35 * KillFX.mAsDouble(arg3 / 0.8), 0.035, arg5, PDoubleOps);
      ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.04, 0.0), 1.08, 0.012, arg6, PDoubleOps * 0.6);

      for (int i = 0; i < 2; i++) {
         class_243 class_243 = null;

         for (int j = 0; j <= 40; j++) {
            double d2 = j / 40.0;
            double d3 = d2 * 3.141592653589793 * 3.0 + arg3 * 4.0 + i * 3.141592653589793;
            class_243 class_243x = arg1.X.method_1031(Math.cos(d3) * 0.64, d0 + d2 * 1.95, Math.sin(d3) * 0.64);
            if (class_243 != null) {
               iAsVoid(arg0, class_243, class_243x, 0.022, arg5, arg6, PDoubleOps * Math.sin(d2 * 3.141592653589793));
            }

            class_243 = class_243x;
         }
      }

      for (int k = 0; k < 3; k++) {
         double Obf_e9a65e8b = arg3 - (0.82 + k * 0.14);
         double d8 = KillFX.GAsDouble(Obf_e9a65e8b, 0.0, 0.55) * arg7;
         if (!(d8 <= 0.0)) {
            class_243 class_243 = arg1.X.method_1031(0.0, 2.25 + k * 0.55, 0.0);
            class_243 class_243x = null;

            for (int i1 = 0; i1 <= 28; i1++) {
               double VoidPredicate3 = i1 / 28.0;
               double Obf_37bd83b7 = -2.7 + VoidPredicate3 * 4.6 + Math.min(Obf_e9a65e8b / 0.12, 1.0) * 0.5;
               class_243 class_243xx = class_243.method_1031(Math.cos(Obf_37bd83b7) * 1.1, Math.sin(Obf_37bd83b7) * 0.3 * (k == 1 ? -1 : 1), Math.sin(Obf_37bd83b7) * 1.1);
               if (class_243x != null) {
                  iAsVoid(arg0, class_243x, class_243xx, 0.085 * Math.sin(VoidPredicate3 * 3.141592653589793), arg5, arg6, d8);
               }

               class_243x = class_243xx;
            }

            ZAsVoid(arg0, class_243, 0.45 + Obf_e9a65e8b * 2.0, 0.028, arg6, d8 * 0.55);
         }
      }

      Obf_5819aee9(arg0, arg1, arg3 - 1.25, arg1.X.method_1031(0.0, 2.65, 0.0), arg5, arg6, 48, 1.7, arg7);
      double d6 = arg3 - 1.25;
      ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.035, 0.0), 0.2 + Math.max(0.0, d6) * 2.6, 0.07, arg6, KillFX.GAsDouble(d6, 0.0, 0.75) * arg7);

      for (int l = 0; l < arg2.length; l++) {
         if (arg2[l].landed()) {
            Az.Type_x Az$type_x = arg2[l];
            arg0.QuaternionDoubleMath(
               Az$type_x.position().field_1352,
               Az$type_x.position().field_1351 + 0.01,
               Az$type_x.position().field_1350,
               0.11,
               0.0,
               Obf_fb0f88b2.pAsInt(arg5, Az$type_x.alpha() * 0.6 * arg7)
            );
         }
      }
   }

   private static void XVoidOps(EffectGeometryRenderer arg0, KillFX arg1, double arg2, int arg4, int arg5, double arg6) {
      double d0 = KillFX.GAsDouble(arg2, 0.0, 2.05) * arg6;
      class_243 class_243 = arg1.X.method_1031(0.0, 1.15, 0.0);
      double PDoubleOps = KillFX.mAsDouble((arg2 - 1.45) / 0.45);

      for (int i = 0; i < 3; i++) {
         class_243 class_243x = null;

         for (int j = 0; j <= 56; j++) {
            double d2 = j / 56.0;
            double d3 = d2 * 3.141592653589793 * 5.0 - arg2 * 5.0 + i * 3.141592653589793 * 2.0 / 3.0;
            double VoidPredicate3 = (1.45 * (1.0 - d2) + 0.08) * (1.0 - PDoubleOps);
            class_243 class_243xx = class_243.method_1031(Math.cos(d3) * VoidPredicate3, (d2 - 0.5) * 1.4 * (1.0 - PDoubleOps), Math.sin(d3) * VoidPredicate3);
            if (class_243x != null) {
               iAsVoid(arg0, class_243x, class_243xx, 0.032, arg4, arg5, d0 * Math.sin(d2 * 3.141592653589793));
            }

            class_243x = class_243xx;
         }
      }

      ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.04, 0.0), 1.3 * (1.0 - PDoubleOps), 0.05, arg4, d0);
      double Obf_37bd83b7 = KillFX.GAsDouble(arg2, 1.83, 2.3) * arg6;
      arg0.QuaternionDoubleMath(class_243.field_1352, class_243.field_1351, class_243.field_1350, 0.2 + Obf_37bd83b7 * 0.5, arg2, Obf_fb0f88b2.pAsInt(arg5, Obf_37bd83b7));
      ZAsVoid(arg0, class_243, Math.max(0.0, arg2 - 1.85) * 4.0, 0.065, arg5, Obf_37bd83b7);
      Obf_5819aee9(arg0, arg1, arg2 - 1.9, class_243, arg4, arg5, 56, 2.4, arg6);

      for (int k = 0; k < 48; k++) {
         double d6 = (arg2 * 0.75 + arg1.rAsDouble(k)) % 1.0;
         double Obf_e9a65e8b = arg1.rAsDouble(k + 70) * 3.141592653589793 * 2.0 + arg2 * 3.0;
         double d8 = (1.0 - d6) * 2.2;
         class_243 class_243x = class_243.method_1031(Math.cos(Obf_e9a65e8b) * d8, (arg1.rAsDouble(k + 140) - 0.5) * d8, Math.sin(Obf_e9a65e8b) * d8);
         arg0.QuaternionDoubleMath(
            class_243x.field_1352,
            class_243x.field_1351,
            class_243x.field_1350,
            0.025 + 0.035 * d6,
            Obf_e9a65e8b,
            Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg4, arg5, d6), d0 * Math.sin(d6 * 3.141592653589793))
         );
      }
   }

   private static void bAsVoid(EffectGeometryRenderer arg0, KillFX arg1, double arg2, int arg4, int arg5, double arg6) {
      double d0 = KillFX.GAsDouble(arg2, 0.0, 2.9) * arg6;
      ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.04, 0.0), 0.65 + Math.sin(arg2 * 3.0) * 0.06, 0.045, arg4, d0);

      for (int i = 0; i < 3; i++) {
         class_243 class_243 = null;

         for (int j = 0; j <= 36; j++) {
            double PDoubleOps = j / 36.0;
            double d2 = PDoubleOps * 5.0 + arg2 * 2.0 + i * 3.141592653589793 * 2.0 / 3.0;
            double d3 = 0.45 * (1.0 - PDoubleOps) + 0.05;
            class_243 class_243x = arg1.X.method_1031(Math.cos(d2) * d3, 0.2 + PDoubleOps * 3.4, Math.sin(d2) * d3);
            if (class_243 != null) {
               iAsVoid(arg0, class_243, class_243x, 0.04 * (1.0 - PDoubleOps), arg4, arg5, d0 * Math.sin(PDoubleOps * 3.141592653589793));
            }

            class_243 = class_243x;
         }
      }

      for (int k = 0; k < 88; k++) {
         double Obf_37bd83b7 = arg1.rAsDouble(k) * 1.5 + 0.3;
         double d6 = arg2 - Obf_37bd83b7;
         if (!(d6 < 0.0) && !(d6 > 2.0)) {
            double Obf_e9a65e8b = arg1.rAsDouble(k + 100) * 3.141592653589793 * 2.0 + d6 * 1.4;
            double d8 = (0.12 + arg1.rAsDouble(k + 200) * 0.5) * (1.0 - d6 / 2.0);
            class_243 class_243 = arg1.X.method_1031(Math.cos(Obf_e9a65e8b) * d8, arg1.rAsDouble(k + 300) * 1.8 + d6 * 1.65, Math.sin(Obf_e9a65e8b) * d8);
            class_243 class_243x = class_243.method_1031(-Math.cos(Obf_e9a65e8b) * 0.02, -0.1 - d6 * 0.03, -Math.sin(Obf_e9a65e8b) * 0.02);
            double VoidPredicate3 = KillFX.GAsDouble(d6, 0.0, 2.0) * arg6;
            iAsVoid(arg0, class_243x, class_243, 0.025, arg4, arg5, VoidPredicate3);
            arg0.QuaternionDoubleMath(class_243.field_1352, class_243.field_1351, class_243.field_1350, 0.035, Obf_e9a65e8b, Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg4, arg5, d6 / 2.0), VoidPredicate3));
         }
      }

      ZAsVoid(arg0, arg1.X.method_1031(0.0, 0.05, 0.0), Math.max(0.0, arg2 - 1.55) * 1.9, 0.045, arg5, KillFX.GAsDouble(arg2, 1.55, 2.5) * arg6);
   }

   private static void Obf_5819aee9(EffectGeometryRenderer arg0, KillFX arg1, double arg2, class_243 arg4, int arg5, int arg6, int arg7, double arg8, double arg10) {
      if (!(arg2 < 0.0) && !(arg2 > 1.2)) {
         for (int i = 0; i < arg7; i++) {
            double d0 = arg1.rAsDouble(i + 400) * 3.141592653589793 * 2.0;
            class_243 class_243 = new class_243(Math.cos(d0) * arg8, (arg1.rAsDouble(i + 500) - 0.3) * arg8, Math.sin(d0) * arg8);
            class_243 class_243x = arg4.method_1019(class_243.method_1021(arg2)).method_1031(0.0, -arg2 * arg2 * 0.9, 0.0);
            class_243 class_243xx = class_243x.method_1020(class_243.method_1021(0.06));
            double PDoubleOps = KillFX.GAsDouble(arg2, 0.0, 1.2) * arg10;
            iAsVoid(arg0, class_243xx, class_243x, 0.022, arg5, arg6, PDoubleOps);
            arg0.QuaternionDoubleMath(class_243x.field_1352, class_243x.field_1351, class_243x.field_1350, 0.027, d0, Obf_fb0f88b2.pAsInt(arg6, PDoubleOps));
         }
      }
   }

   private static void ZAsVoid(EffectGeometryRenderer arg0, class_243 arg1, double arg2, double arg4, int arg6, double arg7) {
      if (arg7 > 0.001 && arg2 > 0.001) {
         arg0.oAsVoid(arg1, arg2, arg4, Obf_fb0f88b2.pAsInt(arg6, arg7));
      }
   }

   private static void iAsVoid(EffectGeometryRenderer arg0, class_243 arg1, class_243 arg2, double arg3, int arg5, int arg6, double arg7) {
      if (!(arg7 <= 0.001) && !(arg3 <= 0.001)) {
         arg0.ribbon(arg1, arg2, arg3, Obf_fb0f88b2.pAsInt(arg5, arg7 * 0.5), Obf_fb0f88b2.pAsInt(arg6, arg7 * 0.5));
         arg0.ribbon(arg1, arg2, arg3 * 0.3, Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg5, -1, 0.75), arg7), Obf_fb0f88b2.pAsInt(-1, arg7));
      }
   }

   private AuraEffectDispatcher() {
   }
}

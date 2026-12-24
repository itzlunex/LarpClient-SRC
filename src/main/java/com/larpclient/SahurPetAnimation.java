package com.larpclient;

import net.minecraft.class_243;
import org.joml.Quaternionf;

final class SahurPetAnimation {
   static void jAsVoid(EffectGeometryRenderer arg0, Pets.Type_w arg1, boolean arg2) {
      if (arg1.style().equals("Tung Tung Tung Sahur")) {
         if (!arg2) {
            SahurPetRenderer.AAsVoid(arg0, arg1.center(), arg1.rotation(), (float)arg1.scale());
         }
      } else {
         int i = arg2 ? ColorMath.pAsInt(arg1.glow(), arg1.glowStrength() * 0.6) : arg1.body();
         int j = ColorMath.pAsInt(arg1.glow(), arg2 ? arg1.glowStrength() : 1.0);
         MeshTransformHelper br = new MeshTransformHelper(arg0, arg1.center(), arg1.rotation(), arg1.scale(), arg2).wAsBr(arg1.realism() ? "Matte" : arg1.finish(), arg1.view());
         String s = arg1.style();
         switch (s) {
            case "Jellyfish":
               JAsVoid(br, arg1, i, j, arg2);
               break;
            case "Rune Orb":
               AAsVoid(br, arg1, i, j, arg2);
               break;
            case "Ghost":
               bAsVoid(br, arg1, i, j, arg2);
               break;
            case "Bee":
               ZAsVoid(br, arg1, i, arg2);
               break;
            default:
               mAsVoid(arg0, br, arg1, i, j, arg2);
         }
      }
   }

   private static void LAsVoid(MeshTransformHelper arg0, double arg1, double arg3, double arg5, double arg7, int arg9, boolean arg10) {
      for (int i = -1; i <= 1; i += 2) {
         arg0.LAsVoid(i * arg1, arg3, arg5, arg7, arg10 ? 0.003 : arg7 * 0.8, arg7 * 0.5, -658456);
         arg0.LAsVoid(i * arg1, arg3 - 0.001, arg5 + arg7 * 0.43, arg7 * 0.42, arg10 ? 0.002 : arg7 * 0.55, arg7 * 0.18, -15263967);
         if (!arg10) {
            arg0.LAsVoid(i * arg1 - arg7 * 0.12, arg3 + arg7 * 0.2, arg5 + arg7 * 0.62, arg7 * 0.12, arg7 * 0.12, arg7 * 0.08, arg9);
         }
      }
   }

   private static void JAsVoid(MeshTransformHelper arg0, Pets.Type_w arg1, int arg2, int arg3, boolean arg4) {
      double d0 = Math.pow(Math.max(0.0, Math.sin(arg1.time() * 2.4)), 3.0);
      double d1 = 0.2 + d0 * 0.03;
      double d2 = 0.15 - d0 * 0.03;
      arg0.LAsVoid(0.0, -0.02, 0.0, d1 * 0.45, d2 * 0.5, d1 * 0.45, arg3);
      if (!arg4) {
         if (arg1.finish().equals("Crystal") && !arg1.realism()) {
            arg0.rAsVoid(d1, d2, d2 * 0.5, arg1.time() * 0.3, ColorMath.pAsInt(arg2, 0.65));
         } else {
            arg0.LAsVoid(0.0, 0.0, 0.0, d1, d2, d1, ColorMath.pAsInt(ColorMath.xAsInt(arg2, -1, 0.35), 0.47));
         }

         arg0.KAsVoid(d1 * 0.9, 0.018, new Quaternionf(), ColorMath.xAsInt(arg2, -1, 0.5));
         LAsVoid(arg0, 0.07, 0.01, d1 * 0.92, 0.02, arg3, Math.sin(arg1.time() * 0.8) > 0.995);
      }

      for (int i = 0; i < 8; i++) {
         double d3 = arg1.time() * 0.3 + i * 3.141592653589793 / 4.0;
         class_243 class_243 = null;

         for (int j = 0; j < 9; j++) {
            double d4 = j / 8.0;
            double d5 = d1 * 0.75 * (1.0 - d4 * 0.35);
            class_243 class_243x = new class_243(
               Math.cos(d3) * d5 + Math.sin(arg1.time() * 2.2 - d4 * 4.0 + i) * 0.06 * d4,
               -d2 * 0.5 - d4 * (0.38 + 0.08 * Math.sin(i)),
               Math.sin(d3) * d5 + Math.cos(arg1.time() * 1.9 - d4 * 3.5 + i) * 0.05 * d4
            );
            if (class_243 != null) {
               arg0.CAsVoid(class_243, class_243x, 0.012 * (1.0 - (d4 - 0.125) * 0.7), 0.012 * (1.0 - d4 * 0.7), ColorMath.pAsInt(arg3, 0.9 * (1.0 - d4 * 0.6)));
            }

            class_243 = class_243x;
         }
      }

      if (arg1.realism() && !arg4) {
         for (int k = 0; k < 4; k++) {
            double d6 = arg1.time() * 0.3 + k * 3.141592653589793 / 2.0;
            arg0.LAsVoid(Math.cos(d6) * d1 * 0.32, d2 * 0.05, Math.sin(d6) * d1 * 0.32, d1 * 0.16, d2 * 0.18, d1 * 0.09, ColorMath.xAsInt(arg2, -1, 0.5));
         }
      }
   }

   private static void AAsVoid(MeshTransformHelper arg0, Pets.Type_w arg1, int arg2, int arg3, boolean arg4) {
      double d0 = Math.pow(Math.max(0.0, Math.sin(arg1.time() * 2.6)), 6.0);
      double d1 = 1.0 + d0 * 0.12;
      arg0.rAsVoid(0.13 * d1, 0.042 * d1, 0.042 * d1, arg1.time() * 0.9, ColorMath.xAsInt(arg3, -1, 0.3 + 0.3 * d0));
      if (!arg4) {
         if (arg1.finish().equals("Crystal") && !arg1.realism()) {
            arg0.rAsVoid(0.125, 0.13, 0.13, arg1.time() * 0.9, ColorMath.pAsInt(arg2, 0.65));
         } else if (arg1.finish().equals("Obsidian") && !arg1.realism()) {
            arg0.SAsVoid(0.0, 0.0, 0.0, 0.11, 0.11, 0.11, ColorMath.pAsInt(arg2, 0.9));
         } else {
            arg0.LAsVoid(0.0, 0.0, 0.0, 0.125, 0.125, 0.125, ColorMath.pAsInt(arg2, 0.5));
         }

         LAsVoid(arg0, 0.042, 0.03, 0.112, 0.017, arg3, Math.sin(arg1.time() * 0.8) > 0.995);
      }

      for (int i = 0; i < 2; i++) {
         Quaternionf quaternionf = new Quaternionf()
            .rotationY((float)(arg1.time() * (0.5 + i * 0.3) + i * 1.7))
            .rotateX((float)(0.5 + i * 1.1 + Math.sin(arg1.time() * 0.4 + i) * 0.25));
         arg0.KAsVoid(0.165 + i * 0.03, 0.006, quaternionf, arg3);
      }
   }

   private static void bAsVoid(MeshTransformHelper arg0, Pets.Type_w arg1, int arg2, int arg3, boolean arg4) {
      double d0 = 0.135;
      double d1 = Math.min(0.12, arg1.speed() * 0.03);
      int i = arg4 ? ColorMath.pAsInt(arg3, 0.32) : ColorMath.pAsInt(ColorMath.xAsInt(arg2, -1, 0.35), 0.88);

      for (int j = 0; j < 18; j++) {
         for (int k = 0; k < 32; k++) {
            double d2 = k / 32.0;
            double d3 = j / 18.0;
            arg0.MAsVoid(
               JAsVec3d(d2, d3, arg1.time(), d0, d1),
               JAsVec3d(d2, (j + 1) / 18.0, arg1.time(), d0, d1),
               JAsVec3d((k + 1) / 32.0, (j + 1) / 18.0, arg1.time(), d0, d1),
               JAsVec3d((k + 1) / 32.0, d3, arg1.time(), d0, d1),
               i
            );
         }
      }

      if (!arg4) {
         int l = Math.sin(arg1.time() * 0.8) > 0.995 ? 1 : 0;
         LAsVoid(arg0, 0.045, 0.07, d0 * 0.96, 0.018, -1, l != 0);
         arg0.LAsVoid(0.0, 0.015, d0 * 0.98, 0.014, arg1.reaction() > 0.0 ? 0.022 : 0.01, 0.008, -14408136);

         for (int i1 = -1; i1 <= 1; i1 += 2) {
            double d4 = Math.sin(arg1.time() * 3.2 + i1) * 0.25 + (arg1.reaction() > 0.0 ? Math.sin(arg1.time() * 14.0) * 0.4 : 0.0);
            class_243 class_243 = new class_243(i1 * d0 * 1.05, -0.02, 0.01);
            class_243 class_243x = class_243.method_1031(i1 * Math.cos(0.9 + d4) * 0.065, -Math.sin(0.9 + d4) * 0.065, 0.0);
            arg0.CAsVoid(class_243, class_243x, 0.028, 0.025, i);
         }
      }
   }

   static class_243 JAsVec3d(double arg0, double arg2, double arg4, double arg6, double arg8) {
      double d0 = arg0 * 3.141592653589793 * 2.0;
      double d1 = arg2 < 0.42 ? arg6 * Math.sqrt(Math.max(0.0, 1.0 - Math.pow(1.0 - arg2 / 0.42, 2.0))) : arg6 * (1.0 + (arg2 - 0.42) * 0.45);
      double d2 = Math.max(0.0, (arg2 - 0.55) / 0.45);
      double d3 = Math.sin(arg4 * 2.0 + arg2 * 2.5) * 0.02 * d2;
      return new class_243(
         Math.cos(d0) * d1 + d3, 0.171 - arg2 * 0.38 + Math.sin(d0 * 6.0 + arg4 * 5.0) * 0.022 * d2 * d2 * 2.5, Math.sin(d0) * d1 - arg8 * d2 * d2
      );
   }

   private static void mAsVoid(EffectGeometryRenderer arg0, MeshTransformHelper arg1, Pets.Type_w arg2, int arg3, int arg4, boolean arg5) {
      int i = ColorMath.xAsInt(arg3, -9830, 0.5);
      int j = ColorMath.xAsInt(arg3, -728387, 0.65);
      arg1.LAsVoid(0.0, -arg2.wings() * 0.015, 0.0, 0.085, 0.085, 0.13, arg3);
      arg1.LAsVoid(0.0, -0.01, -0.1, 0.07, 0.065, 0.08, arg3);
      if (!arg5) {
         for (int k = 0; k < 5; k++) {
            arg1.LAsVoid(0.0, -0.06 + k * 0.004, 0.08 - k * 0.042, 0.05, 0.022, 0.028, i);
         }
      }

      arg1.CAsVoid(new class_243(0.0, 0.04, 0.1), new class_243(0.0, 0.15, 0.17), 0.05, 0.043, arg3);
      class_243 class_243 = arg1.EAsVec3d(0.0, 0.15, 0.17);
      MeshTransformHelper br = new MeshTransformHelper(arg0, class_243, new Quaternionf(arg2.rotation()).rotateY((float)(-arg2.gazeYaw())).rotateX((float)arg2.gazePitch()), arg2.scale(), arg5)
         .wAsBr(arg2.realism() ? "Matte" : arg2.finish(), arg2.view());
      br.LAsVoid(0.0, 0.0, 0.0, 0.075, 0.068, 0.08, arg3);
      br.LAsVoid(0.0, -0.026, 0.06, 0.055, 0.032, 0.085, ColorMath.xAsInt(arg3, i, 0.25));
      if (!arg5) {
         LAsVoid(br, 0.042, 0.018, 0.078, 0.018, arg4, Math.sin(arg2.time() * 0.8) > 0.995);

         for (int l = -1; l <= 1; l += 2) {
            br.CAsVoid(new class_243(l * 0.035, 0.045, -0.01), new class_243(l * 0.065, 0.065, -0.11), 0.017, 0.002, j);
            br.LAsVoid(l * 0.018, -0.003, 0.135, 0.006, 0.004, 0.005, -14540244);
            br.iAsVoid(
               new class_243(l * 0.035, 0.0, -0.005), new class_243(l * 0.11, 0.022, -0.07), new class_243(l * 0.065, -0.04, -0.04), ColorMath.pAsInt(arg4, 0.8)
            );
         }

         for (int k1 = -1; k1 <= 1; k1 += 2) {
            arg1.LAsVoid(k1 * 0.06, -0.06, 0.07, 0.02, 0.032, 0.022, i);
            arg1.LAsVoid(k1 * 0.055, -0.07, -0.08, 0.028, 0.036, 0.035, i);

            for (int i1 = -1; i1 <= 1; i1++) {
               arg1.CAsVoid(new class_243(k1 * 0.055 + i1 * 0.011, -0.1, -0.058), new class_243(k1 * 0.055 + i1 * 0.011, -0.106, -0.025), 0.006, 0.001, j);
            }
         }
      }

      for (int l1 = -1; l1 <= 1; l1 += 2) {
         double d3 = 0.35 + arg2.wings() * 0.7;
         class_243 class_243x = new class_243(l1 * 0.06, 0.06, 0.05);
         class_243 class_243xx = class_243x.method_1031(l1 * 0.13 * Math.cos(d3), 0.13 * Math.sin(d3), -0.03);
         class_243 class_243xxx = class_243x.method_1031(l1 * 0.24 * Math.cos(d3 * 0.8), 0.24 * Math.sin(d3 * 0.8) + 0.02, -0.02);
         class_243 class_243xxxx = new class_243(l1 * 0.07, 0.0, -0.08);
         arg1.CAsVoid(class_243x, class_243xx, 0.016, 0.012, i);
         arg1.CAsVoid(class_243xx, class_243xxx, 0.012, 0.01, i);
         class_243[] aclass_243 = new class_243[3];
         double[] adouble = new double[]{0.35, -0.15, -0.75};
         double[] adouble1 = new double[]{0.2, 0.24, 0.2};

         for (int j1 = 0; j1 < 3; j1++) {
            double d1 = adouble[j1] + arg2.wings() * 0.25;
            double d2 = adouble1[j1];
            aclass_243[j1] = class_243xxx.method_1031(
               l1 * d2 * Math.cos(d1) * Math.cos(d3 * 0.5), d2 * Math.sin(d3 * 0.5) * 0.6 - 0.08 * j1, d2 * Math.sin(d1) * 0.9
            );
            arg1.CAsVoid(class_243xxx, aclass_243[j1], 0.008, 0.003, i);
         }

         int i3 = ColorMath.pAsInt(ColorMath.xAsInt(arg3, arg4, 0.3), arg5 ? 0.25 : 0.78);
         arg1.iAsVoid(class_243x, class_243xxx, aclass_243[0], i3);
         arg1.iAsVoid(class_243xxx, aclass_243[0], aclass_243[1], i3);
         arg1.iAsVoid(class_243xxx, aclass_243[1], aclass_243[2], i3);
         arg1.iAsVoid(class_243xxx, aclass_243[2], class_243xxxx, i3);
         arg1.iAsVoid(class_243x, class_243xxx, class_243xxxx, i3);
      }

      class_243 class_243x = new class_243(0.0, -0.01, -0.1);

      for (int i2 = 1; i2 <= 12; i2++) {
         double d0 = i2 / 12.0;
         class_243 class_243xx = new class_243(Math.sin(arg2.time() * 2.4 - d0 * 3.0) * 0.08 * d0, -0.01 - d0 * 0.07 + d0 * d0 * 0.1, -0.15 - d0 * 0.32);
         arg1.CAsVoid(class_243x, class_243xx, 0.045 * (1.0 - (d0 - 0.08333333333333333) * 0.82), 0.045 * (1.0 - d0 * 0.82), arg3);
         class_243x = class_243xx;
      }

      if (!arg5) {
         arg1.LAsVoid(class_243x.field_1352, class_243x.field_1351, class_243x.field_1350, 0.04, 0.02, 0.07, arg4);

         for (int j2 = 0; j2 < 6; j2++) {
            double d5 = j2 / 5.0;
            arg1.iAsVoid(
               new class_243(-0.012, 0.08 - d5 * 0.03, 0.08 - d5 * 0.2),
               new class_243(0.0, 0.13 - d5 * 0.04, 0.04 - d5 * 0.2),
               new class_243(0.012, 0.08 - d5 * 0.03, 0.08 - d5 * 0.2),
               j
            );
         }

         if (arg2.realism() || arg2.finish().equals("Scales")) {
            for (int k2 = 0; k2 < 5; k2++) {
               for (int l2 = -1; l2 <= 1; l2 += 2) {
                  double d6 = 0.075 - k2 * 0.04;
                  arg1.LAsVoid(l2 * 0.07, 0.035, d6, 0.013, 0.008, 0.014, ColorMath.xAsInt(arg3, -1, 0.15));
               }
            }
         }
      }

      double d4 = arg2.time() % 4.0 / 4.0;
      if (d4 < 0.2 && !arg5) {
         br.LAsVoid(0.0, -0.02, 0.15 + d4 * 0.6, 0.025 + d4 * 0.1, 0.025 + d4 * 0.1, 0.05 + d4 * 0.2, ColorMath.XAsInt(arg4, 1.0 - d4 * 5.0));
      }
   }

   private static void ZAsVoid(MeshTransformHelper arg0, Pets.Type_w arg1, int arg2, boolean arg3) {
      arg0.LAsVoid(0.0, 0.0, 0.0, 0.1, 0.08, 0.15, arg2);
      if (!arg3) {
         for (int i = 0; i < 3; i++) {
            arg0.LAsVoid(0.0, 0.0, -0.075 + i * 0.065, 0.101, 0.081, 0.022, -13358815);
         }

         arg0.LAsVoid(0.0, 0.015, 0.12, 0.07, 0.065, 0.065, -1721248);
         LAsVoid(arg0, 0.032, 0.03, 0.17, 0.015, -1, false);
         double d0 = Math.sin(arg1.time() * 35.0) * 0.05;

         for (int j = -1; j <= 1; j += 2) {
            arg0.iAsVoid(
               new class_243(j * 0.025, 0.065, 0.0), new class_243(j * 0.19, 0.09 + d0, -0.045), new class_243(j * 0.1, 0.095 + d0, 0.065), -1428296209
            );
            arg0.CAsVoid(new class_243(j * 0.035, 0.07, 0.12), new class_243(j * 0.055, 0.12, 0.13), 0.004, 0.003, -13424351);
         }
      }
   }

   private SahurPetAnimation() {
   }
}

package com.larpclient;

import net.minecraft.class_238;

public final class HitEffectHelper {
   public static void lAsVoid(
      EffectGeometryRenderer arg0, boolean arg1, RayTraceHelper arg2, class_238 arg3, double arg4, int arg6, double arg7, double arg9, double arg11, double arg13
   ) {
      arg0.blend(BlendMode.Type_g.ADDITIVE);
      class_238 class_238 = arg3;

      for (RayTraceHelper.Type_z dz$type_z : arg2.edges()) {
         double d0 = XAsDouble(dz$type_z.ax(), class_238.field_1323, class_238.field_1320);
         double d1 = XAsDouble(dz$type_z.ay(), class_238.field_1322, class_238.field_1325);
         double d2 = XAsDouble(dz$type_z.az(), class_238.field_1321, class_238.field_1324);
         double d3 = XAsDouble(dz$type_z.bx(), class_238.field_1323, class_238.field_1320);
         double d4 = XAsDouble(dz$type_z.by(), class_238.field_1322, class_238.field_1325);
         double d5 = XAsDouble(dz$type_z.bz(), class_238.field_1321, class_238.field_1324);
         double d6 = arg4 * arg7;
         if (arg13 > 0.0) {
            int i = ColorMath.pAsInt(arg6, d6 * arg13 * (arg1 ? 0.25 : 0.09));
            arg0.ZAsVoid(d0, d1, d2, d3, d4, d5, arg9 * 3.0, arg9 * 3.0, i, i);
            if (!arg1) {
               arg0.ZAsVoid(d0, d1, d2, d3, d4, d5, arg9 * 5.0, arg9 * 5.0, ColorMath.pAsInt(i, 0.35), ColorMath.pAsInt(i, 0.35));
            }
         }

         if (!arg1) {
            int j = ColorMath.pAsInt(arg6, d6);
            arg0.ZAsVoid(d0, d1, d2, d3, d4, d5, arg9, arg9, j, j);
         }
      }

      arg0.blend(BlendMode.Type_g.ALPHA);
      if (!arg1 && arg11 > 0.0) {
         for (class_238 class_238x : arg2.boxes()) {
            gAsVoid(
               arg0,
               new class_238(
                  XAsDouble(class_238x.field_1323, class_238.field_1323, class_238.field_1320),
                  XAsDouble(class_238x.field_1322, class_238.field_1322, class_238.field_1325),
                  XAsDouble(class_238x.field_1321, class_238.field_1321, class_238.field_1324),
                  XAsDouble(class_238x.field_1320, class_238.field_1323, class_238.field_1320),
                  XAsDouble(class_238x.field_1325, class_238.field_1322, class_238.field_1325),
                  XAsDouble(class_238x.field_1324, class_238.field_1321, class_238.field_1324)
               ),
               ColorMath.pAsInt(arg6, arg4 * arg11)
            );
         }
      }
   }

   private static double XAsDouble(double arg0, double arg2, double arg4) {
      return RayTraceHelper.map(arg0, arg2, arg4);
   }

   private static void gAsVoid(EffectGeometryRenderer arg0, class_238 arg1, int arg2) {
      double d0 = arg1.field_1323;
      double d1 = arg1.field_1322;
      double d2 = arg1.field_1321;
      double d3 = arg1.field_1320;
      double d4 = arg1.field_1325;
      double d5 = arg1.field_1324;
      PAsVoid(arg0, arg2, d0, d1, d2, d3, d1, d2, d3, d4, d2, d0, d4, d2);
      PAsVoid(arg0, arg2, d0, d1, d5, d0, d4, d5, d3, d4, d5, d3, d1, d5);
      PAsVoid(arg0, arg2, d0, d1, d2, d0, d4, d2, d0, d4, d5, d0, d1, d5);
      PAsVoid(arg0, arg2, d3, d1, d2, d3, d1, d5, d3, d4, d5, d3, d4, d2);
      PAsVoid(arg0, arg2, d0, d1, d2, d0, d1, d5, d3, d1, d5, d3, d1, d2);
      PAsVoid(arg0, arg2, d0, d4, d2, d3, d4, d2, d3, d4, d5, d0, d4, d5);
   }

   private static void PAsVoid(
      EffectGeometryRenderer arg0,
      int arg1,
      double arg2,
      double arg4,
      double arg6,
      double arg8,
      double arg10,
      double arg12,
      double arg14,
      double arg16,
      double arg18,
      double arg20,
      double arg22,
      double arg24
   ) {
      arg0.vertex(arg2, arg4, arg6, arg1);
      arg0.vertex(arg8, arg10, arg12, arg1);
      arg0.vertex(arg14, arg16, arg18, arg1);
      arg0.vertex(arg20, arg22, arg24, arg1);
   }

   private HitEffectHelper() {
   }
}

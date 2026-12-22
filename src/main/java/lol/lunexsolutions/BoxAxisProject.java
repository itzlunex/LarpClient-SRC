package lol.lunexsolutions;

import net.minecraft.class_238;

public final class BoxAxisProject {
   public static void lAsVoid(
      EffectGeometryRenderer arg0, boolean arg1, Dz arg2, class_238 arg3, double arg4, int arg6, double arg7, double arg9, double arg11, double arg13
   ) {
      arg0.blend(ParticleEmitterConfig.Type_g.ADDITIVE);
      class_238 class_238 = arg3;

      for (Dz.Type_z Dz$type_z : arg2.edges()) {
         double d0 = XAsDouble(Dz$type_z.ax(), class_238.field_1323, class_238.field_1320);
         double PDoubleOps = XAsDouble(Dz$type_z.RDoubleOps(), class_238.field_1322, class_238.field_1325);
         double d2 = XAsDouble(Dz$type_z.Az(), class_238.field_1321, class_238.field_1324);
         double d3 = XAsDouble(Dz$type_z.bx(), class_238.field_1323, class_238.field_1320);
         double VoidPredicate3 = XAsDouble(Dz$type_z.by(), class_238.field_1322, class_238.field_1325);
         double Obf_37bd83b7 = XAsDouble(Dz$type_z.IntBitOperations(), class_238.field_1321, class_238.field_1324);
         double d6 = arg4 * arg7;
         if (arg13 > 0.0) {
            int i = Obf_fb0f88b2.pAsInt(arg6, d6 * arg13 * (arg1 ? 0.25 : 0.09));
            arg0.ZAsVoid(d0, PDoubleOps, d2, d3, VoidPredicate3, Obf_37bd83b7, arg9 * 3.0, arg9 * 3.0, i, i);
            if (!arg1) {
               arg0.ZAsVoid(d0, PDoubleOps, d2, d3, VoidPredicate3, Obf_37bd83b7, arg9 * 5.0, arg9 * 5.0, Obf_fb0f88b2.pAsInt(i, 0.35), Obf_fb0f88b2.pAsInt(i, 0.35));
            }
         }

         if (!arg1) {
            int j = Obf_fb0f88b2.pAsInt(arg6, d6);
            arg0.ZAsVoid(d0, PDoubleOps, d2, d3, VoidPredicate3, Obf_37bd83b7, arg9, arg9, j, j);
         }
      }

      arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);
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
               Obf_fb0f88b2.pAsInt(arg6, arg4 * arg11)
            );
         }
      }
   }

   private static double XAsDouble(double arg0, double arg2, double arg4) {
      return Dz.map(arg0, arg2, arg4);
   }

   private static void gAsVoid(EffectGeometryRenderer arg0, class_238 arg1, int arg2) {
      double d0 = arg1.field_1323;
      double PDoubleOps = arg1.field_1322;
      double d2 = arg1.field_1321;
      double d3 = arg1.field_1320;
      double VoidPredicate3 = arg1.field_1325;
      double Obf_37bd83b7 = arg1.field_1324;
      PAsVoid(arg0, arg2, d0, PDoubleOps, d2, d3, PDoubleOps, d2, d3, VoidPredicate3, d2, d0, VoidPredicate3, d2);
      PAsVoid(arg0, arg2, d0, PDoubleOps, Obf_37bd83b7, d0, VoidPredicate3, Obf_37bd83b7, d3, VoidPredicate3, Obf_37bd83b7, d3, PDoubleOps, Obf_37bd83b7);
      PAsVoid(arg0, arg2, d0, PDoubleOps, d2, d0, VoidPredicate3, d2, d0, VoidPredicate3, Obf_37bd83b7, d0, PDoubleOps, Obf_37bd83b7);
      PAsVoid(arg0, arg2, d3, PDoubleOps, d2, d3, PDoubleOps, Obf_37bd83b7, d3, VoidPredicate3, Obf_37bd83b7, d3, VoidPredicate3, d2);
      PAsVoid(arg0, arg2, d0, PDoubleOps, d2, d0, PDoubleOps, Obf_37bd83b7, d3, PDoubleOps, Obf_37bd83b7, d3, PDoubleOps, d2);
      PAsVoid(arg0, arg2, d0, VoidPredicate3, d2, d3, VoidPredicate3, d2, d3, VoidPredicate3, Obf_37bd83b7, d0, VoidPredicate3, Obf_37bd83b7);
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

   private BoxAxisProject() {
   }
}

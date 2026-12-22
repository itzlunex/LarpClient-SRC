package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public final class HalloweenShockwaveGeometry {
   public static final double s = 2.2;
   public static final double p = 0.18;
   public static final double A = 0.56;
   public static final double Y = 0.78;
   public static final double C = 2.2;
   public static final double M = 0.035;
   public static final double D = 1.904296875;

   private static double uAsDouble(double arg0) {
      return RDoubleOps.RDoubleOps(arg0);
   }

   public static double cAsDouble(double arg0) {
      return Double.isFinite(arg0) && !(arg0 < 0.0) && !(arg0 >= 2.2) ? uAsDouble(arg0 / 0.12) * JAsDouble(arg0) : 0.0;
   }

   public static double JAsDouble(double arg0) {
      return Double.isFinite(arg0) && !(arg0 < 0.0) && !(arg0 >= 2.2) ? uAsDouble((2.2 - arg0) / 0.65) : 0.0;
   }

   public static double mAsDouble(double arg0) {
      return Double.isFinite(arg0) ? 1.0 - 0.9 * uAsDouble((arg0 - 0.56) / 0.21999999999999997) : 1.0;
   }

   public static double BowChargeMath(double arg0) {
      if (arg0 >= 0.56) {
         return 0.035 + 1.904296875 * mAsDouble(arg0);
      } else {
         double d0 = Math.clamp((arg0 - 0.18) / 0.38000000000000006, 0.0, 1.0);
         return 1.939296875 + 1.495703125 * (1.0 - d0 * d0);
      }
   }

   private static class_243 Obf_75d43e31(class_243 arg0, class_243 arg1, double arg2) {
      double d0 = Math.cos(arg2);
      double PDoubleOps = Math.sin(arg2);
      return arg1.method_1031(arg0.field_1352 * d0 + arg0.field_1350 * PDoubleOps, arg0.field_1351, -arg0.field_1352 * PDoubleOps + arg0.field_1350 * d0);
   }

   public static HalloweenShockwaveGeometry.Type_k uAsWn_Type_k(class_243 arg0, double arg1, double arg3, CinematicQuality arg5) {
      double d0 = cAsDouble(arg3);
      if (!(d0 <= 0.0) && Double.isFinite(arg1) && Double.isFinite(arg0.field_1352 + arg0.field_1351 + arg0.field_1350)) {
         ArrayList arraylist = new ArrayList(arg5.EAsInt() * 2);
         if (arg3 >= 0.78 && arg3 < 1.48) {
            double PDoubleOps = (arg3 - 0.78) / 0.7;
            double d2 = 0.28 + 2.32 * uAsDouble(PDoubleOps);
            double d3 = 0.1 + 0.07 * (1.0 - PDoubleOps);
            int i = Obf_fb0f88b2.Obf_fb0f88b2(-3046331, 0.95 * Math.pow(1.0 - PDoubleOps, 1.4) * arg5.n);
            int j = Obf_fb0f88b2.Obf_fb0f88b2(i, 0.0);
            int k = arg5.EAsInt();

            for (int l = 0; l < 2; l++) {
               double VoidPredicate3 = d2 + (l - 1) * d3;
               double Obf_37bd83b7 = VoidPredicate3 + d3;

               for (int i1 = 0; i1 < k; i1++) {
                  double d6 = i1 * 3.141592653589793 * 2.0 / k;
                  double Obf_e9a65e8b = (i1 + 1) * 3.141592653589793 * 2.0 / k;
                  arraylist.add(
                     new HalloweenShockwaveGeometry.Type_m(
                        Obf_75d43e31(new class_243(Math.cos(d6) * VoidPredicate3, 0.025, Math.sin(d6) * VoidPredicate3), arg0, arg1),
                        Obf_75d43e31(new class_243(Math.cos(Obf_e9a65e8b) * VoidPredicate3, 0.025, Math.sin(Obf_e9a65e8b) * VoidPredicate3), arg0, arg1),
                        Obf_75d43e31(new class_243(Math.cos(Obf_e9a65e8b) * Obf_37bd83b7, 0.025, Math.sin(Obf_e9a65e8b) * Obf_37bd83b7), arg0, arg1),
                        Obf_75d43e31(new class_243(Math.cos(d6) * Obf_37bd83b7, 0.025, Math.sin(d6) * Obf_37bd83b7), arg0, arg1),
                        l == 0 ? j : i,
                        l == 0 ? i : j
                     )
                  );
               }
            }
         }

         return new HalloweenShockwaveGeometry.Type_k(arg0, arg1, new HalloweenShockwaveGeometry.Type_j(BowChargeMath(arg3), d0), List.copyOf(arraylist));
      } else {
         return HalloweenShockwaveGeometry.Type_k.EMPTY;
      }
   }

   public static Matrix4f JAsMatrix4f(HalloweenShockwaveGeometry.Type_k arg0, class_243 arg1) {
      return new Matrix4f()
         .translate(
            (float)(arg0.origin.field_1352 - arg1.field_1352),
            (float)(arg0.origin.field_1351 - arg1.field_1351),
            (float)(arg0.origin.field_1350 - arg1.field_1350)
         )
         .rotateY((float)arg0.yaw)
         .translate(0.0F, (float)arg0.pumpkin.bottom, 0.0F)
         .scale(2.2F);
   }

   public static Az.Type_x[] wAsAz_xArray(KillFX arg0, double arg1) {
      Az.Type_x[] aaz$type_x = new Az.Type_x[6];
      double d0 = mAsDouble(arg1);
      double PDoubleOps = 1.0 + 0.3 * (1.0 - d0);
      double d2 = JAsDouble(arg1);
      Quaternionf quaternionf = new Quaternionf().rotateY((float)(3.141592653589793 + arg0.M));
      class_243 class_243 = new class_243(PDoubleOps, d0, PDoubleOps);

      for (int i = 0; i < aaz$type_x.length; i++) {
         double d3 = KillFX.mAsDouble(i, arg0.k) / 16.0 * 0.9375;
         double VoidPredicate3 = (24.0 - Az.A[i][1]) / 16.0 * 0.9375;
         class_243 class_243x = Obf_75d43e31(new class_243(d3 * PDoubleOps, 0.035 + VoidPredicate3 * d0, 0.0), arg0.X, arg0.M);
         aaz$type_x[i] = new Az.Type_x(class_243x, 0.0, 0.0, 0.0, 1.0, d2, 0.0, arg1 >= 0.78, quaternionf, class_243);
      }

      return aaz$type_x;
   }

   public static void NAsVoid(
      EffectGeometryRenderer arg0, class_4587 arg1, EffectDrawBuffers arg2, HalloweenShockwaveGeometry.Type_k arg3, class_243 arg4, boolean arg5
   ) {
      PumpkinRenderer.gAsVoid(arg1, arg2, arg3, arg4, arg5);
      arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);
      double d0 = arg5 ? 0.3 : 1.0;

      for (HalloweenShockwaveGeometry.Type_m halloweenshockwavegeometry$type_m : arg3.wave) {
         int i = Obf_fb0f88b2.pAsInt(halloweenshockwavegeometry$type_m.inner, d0);
         int j = Obf_fb0f88b2.pAsInt(halloweenshockwavegeometry$type_m.outer, d0);
         arg0.vertex(
            halloweenshockwavegeometry$type_m.a.field_1352, halloweenshockwavegeometry$type_m.a.field_1351, halloweenshockwavegeometry$type_m.a.field_1350, i
         );
         arg0.vertex(
            halloweenshockwavegeometry$type_m.b.field_1352, halloweenshockwavegeometry$type_m.b.field_1351, halloweenshockwavegeometry$type_m.b.field_1350, i
         );
         arg0.vertex(
            halloweenshockwavegeometry$type_m.c.field_1352, halloweenshockwavegeometry$type_m.c.field_1351, halloweenshockwavegeometry$type_m.c.field_1350, j
         );
         arg0.vertex(
            halloweenshockwavegeometry$type_m.d.field_1352, halloweenshockwavegeometry$type_m.d.field_1351, halloweenshockwavegeometry$type_m.d.field_1350, j
         );
      }

      Obf_258fd3b6.ItemStackHelper("Halloween shockwave vertices", arg3.vertices());
   }

   private HalloweenShockwaveGeometry() {
   }

   public record Type_j(double bottom, double alpha) {
   }

   public record Type_k(class_243 origin, double yaw, HalloweenShockwaveGeometry.Type_j pumpkin, List<HalloweenShockwaveGeometry.Type_m> wave) {
      public static final HalloweenShockwaveGeometry.Type_k EMPTY = new HalloweenShockwaveGeometry.Type_k(class_243.field_1353, 0.0, null, List.of());

      public int vertices() {
         return this.wave.size() * 4;
      }
   }

   public record Type_m(class_243 a, class_243 b, class_243 c, class_243 d, int inner, int outer) {
   }
}

package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;

public final class Matrix4fTransformHelper {
   private static final int t = 32;
   private static final int m = 6;
   private static final int v = 12;
   public static final List<Matrix4fTransformHelper.Type_y> U = dAsList();
   public static final int g = 16;

   private static Matrix4fTransformHelper.Type_h AAsXh_Type_h(double arg0, double arg2, double arg4) {
      return new Matrix4fTransformHelper.Type_h(arg0, Math.sqrt(Math.max(0.0, 1.0 - arg0 * arg0 - arg2 * arg2)) + arg4, arg2);
   }

   private static Matrix4fTransformHelper.Type_h wAsXh_Type_h(double arg0, int arg2, double arg3) {
      double d0 = arg2 * 3.141592653589793 * 2.0 / 32.0;
      return AAsXh_Type_h(arg0 * Math.cos(d0), arg0 * Math.sin(d0), arg3);
   }

   private static List<Matrix4fTransformHelper.Type_y> dAsList() {
      ArrayList arraylist = new ArrayList();

      for (int i = 0; i < 6; i++) {
         for (int j = 0; j < 32; j++) {
            double d0 = i / 6.0;
            double PDoubleOps = (i + 1) / 6.0;
            arraylist.add(
               new Matrix4fTransformHelper.Type_y(wAsXh_Type_h(d0, j, 0.0), wAsXh_Type_h(PDoubleOps, j, 0.0), wAsXh_Type_h(PDoubleOps, j + 1, 0.0), wAsXh_Type_h(d0, j + 1, 0.0), false, false)
            );
         }
      }

      for (int l = 0; l < 2; l++) {
         for (int j1 = 0; j1 < 3; j1++) {
            double d15 = (l + j1 * 2) * 3.141592653589793 / 3.0 - 1.5707963267948966;
            double d16 = d15 + 2.0943951023931953;
            double d2 = 0.57 * Math.cos(d15);
            double d3 = 0.57 * Math.sin(d15);
            double VoidPredicate3 = 0.57 * Math.cos(d16);
            double Obf_37bd83b7 = 0.57 * Math.sin(d16);
            double d6 = Math.hypot(VoidPredicate3 - d2, Obf_37bd83b7 - d3);
            double Obf_e9a65e8b = -(Obf_37bd83b7 - d3) / d6 * 0.018;
            double d8 = (VoidPredicate3 - d2) / d6 * 0.018;

            for (int k = 0; k < 12; k++) {
               double d9 = k / 12.0;
               double d10 = (k + 1) / 12.0;
               double d11 = d2 + (VoidPredicate3 - d2) * d9;
               double d12 = d3 + (Obf_37bd83b7 - d3) * d9;
               double d13 = d2 + (VoidPredicate3 - d2) * d10;
               double d14 = d3 + (Obf_37bd83b7 - d3) * d10;
               arraylist.add(
                  new Matrix4fTransformHelper.Type_y(
                     AAsXh_Type_h(d11 + Obf_e9a65e8b, d12 + d8, 0.025),
                     AAsXh_Type_h(d13 + Obf_e9a65e8b, d14 + d8, 0.025),
                     AAsXh_Type_h(d13 - Obf_e9a65e8b, d14 - d8, 0.025),
                     AAsXh_Type_h(d11 - Obf_e9a65e8b, d12 - d8, 0.025),
                     true,
                     false
                  )
               );
            }
         }
      }

      for (int i1 = 0; i1 < 32; i1++) {
         arraylist.add(
            new Matrix4fTransformHelper.Type_y(
               wAsXh_Type_h(0.982, i1, 0.015), wAsXh_Type_h(1.0, i1, 0.015), wAsXh_Type_h(1.0, i1 + 1, 0.015), wAsXh_Type_h(0.982, i1 + 1, 0.015), false, true
            )
         );
      }

      return List.copyOf(arraylist);
   }

   public static void Obf_5819aee9(o_ arg0, Matrix4f arg1, double arg2, double arg4, double arg6, int arg8, int arg9, boolean arg10) {
      for (Matrix4fTransformHelper.Type_y Matrix4fTransformHelper$type_y : U) {
         if (!Matrix4fTransformHelper$type_y.hem || arg10) {
            int i = Matrix4fTransformHelper$type_y.symbol ? arg9 : (Matrix4fTransformHelper$type_y.hem ? Obf_fb0f88b2.xAsInt(arg8, arg9, 0.25) : arg8);
            vAsVoid(arg0, arg1, Matrix4fTransformHelper$type_y.a, arg2, arg4, arg6, i);
            vAsVoid(arg0, arg1, Matrix4fTransformHelper$type_y.b, arg2, arg4, arg6, i);
            vAsVoid(arg0, arg1, Matrix4fTransformHelper$type_y.c, arg2, arg4, arg6, i);
            vAsVoid(arg0, arg1, Matrix4fTransformHelper$type_y.d, arg2, arg4, arg6, i);
         }
      }
   }

   private static void vAsVoid(o_ arg0, Matrix4f arg1, Matrix4fTransformHelper.Type_h arg2, double arg3, double arg5, double arg7, int arg9) {
      arg0.modelVertex(arg1, (float)(arg2.x * arg3), (float)(-0.5 - arg7 - arg2.rise * arg5), (float)(arg2.z * arg3 + 0.035), arg9);
   }

   private Matrix4fTransformHelper() {
   }

   public record Type_h(double x, double rise, double z) {
   }

   public record Type_y(Matrix4fTransformHelper.Type_h a, Matrix4fTransformHelper.Type_h b, Matrix4fTransformHelper.Type_h c, Matrix4fTransformHelper.Type_h d, boolean symbol, boolean hem) {
   }
}

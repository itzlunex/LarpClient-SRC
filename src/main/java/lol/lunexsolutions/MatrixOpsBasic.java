package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix4f;

public final class MatrixOpsBasic {
   private static final int Y = 64;
   private static final int h = 3;
   public static final List<MatrixOpsBasic.Type_k> o = yAsList();
   private static final double[] S = new double[65];
   private static final double[] i = new double[65];

   private static MatrixOpsBasic.Type_e bAsMo_Type_e(double arg0, int arg2, double arg3) {
      double d0 = arg2 * 3.141592653589793 * 2.0 / 64.0;
      double PDoubleOps = Math.cos(d0);
      double d2 = Math.sin(d0);
      double d3 = 0.76 + 0.18 * Math.max(0.0, -0.6 * PDoubleOps + 0.8 * d2);
      return new MatrixOpsBasic.Type_e(PDoubleOps * arg0, arg3, d2 * arg0, arg0, d3);
   }

   private static List<MatrixOpsBasic.Type_k> yAsList() {
      ArrayList arraylist = new ArrayList();

      for (int i = 0; i < 3; i++) {
         double d0 = i / 3.0;
         double PDoubleOps = (i + 1) / 3.0;

         for (int j = 0; j < 64; j++) {
            arraylist.add(
               new MatrixOpsBasic.Type_k(
                  bAsMo_Type_e(d0, j, 1.0 - d0), bAsMo_Type_e(PDoubleOps, j, 1.0 - PDoubleOps), bAsMo_Type_e(PDoubleOps, j + 1, 1.0 - PDoubleOps), bAsMo_Type_e(d0, j + 1, 1.0 - d0), false
               )
            );
         }
      }

      for (int k = 0; k < 64; k++) {
         arraylist.add(
            new MatrixOpsBasic.Type_k(bAsMo_Type_e(0.96, k, -0.022), bAsMo_Type_e(1.0, k, 0.0), bAsMo_Type_e(1.0, k + 1, 0.0), bAsMo_Type_e(0.96, k + 1, -0.022), true)
         );
      }

      return List.copyOf(arraylist);
   }

   public static int wAsInt(int arg0, double arg1) {
      return arg0 & 0xFF000000 | (int)((arg0 >>> 16 & 0xFF) * arg1) << 16 | (int)((arg0 >>> 8 & 0xFF) * arg1) << 8 | (int)((arg0 & 0xFF) * arg1);
   }

   public static void JDoubleOps(o_ arg0, Matrix4f arg1, double arg2, double arg4, double arg6, int arg8, int arg9, boolean arg10) {
      arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);

      for (MatrixOpsBasic.Type_k MatrixOpsBasic$type_k : o) {
         lAsVoid(arg0, arg1, MatrixOpsBasic$type_k.a, MatrixOpsBasic$type_k.brim, arg2, arg4, arg6, arg8, arg9);
         lAsVoid(arg0, arg1, MatrixOpsBasic$type_k.b, MatrixOpsBasic$type_k.brim, arg2, arg4, arg6, arg8, arg9);
         lAsVoid(arg0, arg1, MatrixOpsBasic$type_k.c, MatrixOpsBasic$type_k.brim, arg2, arg4, arg6, arg8, arg9);
         lAsVoid(arg0, arg1, MatrixOpsBasic$type_k.d, MatrixOpsBasic$type_k.brim, arg2, arg4, arg6, arg8, arg9);
      }

      if (arg10) {
         arg0.blend(ParticleEmitterConfig.Type_g.ADDITIVE);
         WAsVoid(arg0, arg1, arg2, arg6, 0.014, Obf_fb0f88b2.pAsInt(arg9, 0.22));
         WAsVoid(arg0, arg1, arg2, arg6, 0.004, Obf_fb0f88b2.xAsInt(arg9, arg9 & 0xFF000000 | 16777215, 0.52));
         arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);
      }
   }

   private static void WAsVoid(o_ arg0, Matrix4f arg1, double arg2, double arg4, double arg6, int arg8) {
      float f = (float)(-0.503 - arg4);

      for (int idx = 0; idx < 64; idx++) {
         arg0.modelVertex(arg1, (float)(S[idx] * (arg2 - arg6)), f, (float)(i[idx] * (arg2 - arg6)), arg8);
         arg0.modelVertex(arg1, (float)(S[idx] * (arg2 + arg6)), f, (float)(i[idx] * (arg2 + arg6)), arg8);
         arg0.modelVertex(arg1, (float)(S[idx + 1] * (arg2 + arg6)), f, (float)(i[idx + 1] * (arg2 + arg6)), arg8);
         arg0.modelVertex(arg1, (float)(S[idx + 1] * (arg2 - arg6)), f, (float)(i[idx + 1] * (arg2 - arg6)), arg8);
      }
   }

   private static void lAsVoid(o_ arg0, Matrix4f arg1, MatrixOpsBasic.Type_e arg2, boolean arg3, double arg4, double arg6, double arg8, int arg10, int arg11) {
      int i = arg3 ? wAsInt(arg11, 0.58) : wAsInt(Obf_fb0f88b2.xAsInt(arg10, arg11, arg2.radius), arg2.light);
      rAsVoid(arg0, arg1, arg2, arg4, arg6, arg8, i);
   }

   private static void rAsVoid(o_ arg0, Matrix4f arg1, MatrixOpsBasic.Type_e arg2, double arg3, double arg5, double arg7, int arg9) {
      arg0.modelVertex(arg1, (float)(arg2.x * arg3), (float)(-0.5 - arg7 - arg2.rise * arg5), (float)(arg2.z * arg3), arg9);
   }

   private MatrixOpsBasic() {
   }

   static {
      for (int idx = 0; idx <= 64; idx++) {
         S[idx] = Math.cos(idx * 3.141592653589793 * 2.0 / 64.0);
         i[idx] = Math.sin(idx * 3.141592653589793 * 2.0 / 64.0);
      }
   }

   public record Type_e(double x, double rise, double z, double radius, double light) {
   }

   public record Type_k(MatrixOpsBasic.Type_e a, MatrixOpsBasic.Type_e b, MatrixOpsBasic.Type_e c, MatrixOpsBasic.Type_e d, boolean brim) {
   }
}

package com.larpclient;

import net.minecraft.class_243;
import org.joml.Quaternionf;
import org.joml.Vector3f;

final class MeshTransformHelper {
   private final EffectGeometryRenderer P;
   private final class_243 x;
   private final Quaternionf O;
   private final double C;
   private final boolean i;
   private String V = "Matte";
   private class_243 a = new class_243(0.0, 0.3, 1.0).method_1029();

   MeshTransformHelper wAsBr(String arg1, class_243 arg2) {
      this.V = arg1;
      this.a = arg2;
      return this;
   }

   MeshTransformHelper(EffectGeometryRenderer arg1, class_243 arg2, Quaternionf arg3, double arg4, boolean arg6) {
      this.P = arg1;
      this.x = arg2;
      this.O = arg3;
      this.C = arg4;
      this.i = arg6;
   }

   class_243 EAsVec3d(double arg1, double arg3, double arg5) {
      Vector3f vector3f = this.O.transform(new Vector3f((float)(arg1 * this.C), (float)(arg3 * this.C), (float)(arg5 * this.C)));
      return this.x.method_1031(vector3f.x, vector3f.y, vector3f.z);
   }

   private void SAsVoid(double arg1, double arg3, double arg5, int arg7) {
      class_243 class_243 = this.EAsVec3d(arg1, arg3, arg5);
      this.P.vertex(class_243.field_1352, class_243.field_1351, class_243.field_1350, arg7);
   }

   void MAsVoid(class_243 arg1, class_243 arg2, class_243 arg3, class_243 arg4, int arg5) {
      class_243 class_243 = arg2.method_1020(arg1).method_1036(arg3.method_1020(arg1)).method_1029();
      double d0 = this.i ? 1.0 : 0.68 + 0.32 * Math.max(0.0, class_243.method_1026(new class_243(-0.35, 0.8, 0.45).method_1029()));
      int i = ColorMath.xAsInt(arg5, arg5 & 0xFF000000, 1.0 - d0);
      Vector3f vector3f = this.O.transform(new Vector3f((float)class_243.field_1352, (float)class_243.field_1351, (float)class_243.field_1350));
      class_243 class_243x = new class_243(vector3f.x, vector3f.y, vector3f.z);
      double d1 = Math.abs(class_243x.method_1026(this.a));
      if (!this.i) {
         String s = this.V;
         switch (s) {
            case "Glass":
               i = ColorMath.pAsInt(ColorMath.xAsInt(i, -1, 0.18 * Math.pow(1.0 - d1, 3.0)), 0.32 + 0.68 * Math.pow(1.0 - d1, 2.0));
               break;
            case "Crystal":
               i = ColorMath.xAsInt(i, ColorMath.XAsInt(-1, (i >>> 24) / 255.0), 0.35 * Math.pow(1.0 - d1, 4.0));
               break;
            case "Gold":
               i = ColorMath.xAsInt(
                  i,
                  ColorMath.XAsInt(-4683, (i >>> 24) / 255.0),
                  0.65 * Math.pow(Math.max(0.0, class_243x.method_1026(new class_243(-0.35, 0.8, 0.45).method_1029())), 16.0)
               );
               break;
            case "Obsidian":
               i = ColorMath.xAsInt(i, ColorMath.XAsInt(-7301451, (i >>> 24) / 255.0), 0.3 * Math.pow(d1, 28.0));
               break;
            case "Silk":
               i = ColorMath.xAsInt(i, ColorMath.XAsInt(-5893, (i >>> 24) / 255.0), 0.3 * Math.pow(1.0 - d1, 2.0));
               break;
            case "Energy":
               i = ColorMath.xAsInt(arg5, ColorMath.XAsInt(-1, (arg5 >>> 24) / 255.0), 0.16 + 0.2 * Math.pow(1.0 - d1, 2.0));
         }
      }

      this.SAsVoid(arg1.field_1352, arg1.field_1351, arg1.field_1350, i);
      this.SAsVoid(arg2.field_1352, arg2.field_1351, arg2.field_1350, i);
      this.SAsVoid(arg3.field_1352, arg3.field_1351, arg3.field_1350, i);
      this.SAsVoid(arg4.field_1352, arg4.field_1351, arg4.field_1350, i);
   }

   void iAsVoid(class_243 arg1, class_243 arg2, class_243 arg3, int arg4) {
      this.MAsVoid(arg1, arg2, arg3, arg3, arg4);
   }

   void LAsVoid(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, int arg13) {
      byte b0 = 10;
      byte b1 = 20;

      for (int i = 0; i < b0; i++) {
         for (int j = 0; j < b1; j++) {
            double d0 = 3.141592653589793 * i / b0;
            double d1 = 3.141592653589793 * (i + 1) / b0;
            double d2 = 6.283185307179586 * j / b1;
            double d3 = 6.283185307179586 * (j + 1) / b1;
            this.MAsVoid(
               rAsVec3d(arg1, arg3, arg5, arg7, arg9, arg11, d0, d2),
               rAsVec3d(arg1, arg3, arg5, arg7, arg9, arg11, d1, d2),
               rAsVec3d(arg1, arg3, arg5, arg7, arg9, arg11, d1, d3),
               rAsVec3d(arg1, arg3, arg5, arg7, arg9, arg11, d0, d3),
               arg13
            );
         }
      }
   }

   private static class_243 rAsVec3d(double arg0, double arg2, double arg4, double arg6, double arg8, double arg10, double arg12, double arg14) {
      return new class_243(arg0 + arg6 * Math.sin(arg12) * Math.cos(arg14), arg2 + arg8 * Math.cos(arg12), arg4 + arg10 * Math.sin(arg12) * Math.sin(arg14));
   }

   void SAsVoid(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, int arg13) {
      class_243[] aclass_243 = new class_243[8];

      for (int i = 0; i < 8; i++) {
         aclass_243[i] = new class_243(arg1 + ((i & 1) == 0 ? -arg7 : arg7), arg3 + ((i & 2) == 0 ? -arg9 : arg9), arg5 + ((i & 4) == 0 ? -arg11 : arg11));
      }

      int[][] aint1 = new int[][]{{0, 2, 3, 1}, {4, 5, 7, 6}, {0, 4, 6, 2}, {1, 3, 7, 5}, {0, 1, 5, 4}, {2, 6, 7, 3}};

      for (int[] aint : aint1) {
         this.MAsVoid(aclass_243[aint[0]], aclass_243[aint[1]], aclass_243[aint[2]], aclass_243[aint[3]], arg13);
      }
   }

   void rAsVoid(double arg1, double arg3, double arg5, double arg7, int arg9) {
      for (int i = 0; i < 8; i++) {
         double d0 = arg7 + i * 3.141592653589793 / 4.0;
         double d1 = arg7 + (i + 1) * 3.141592653589793 / 4.0;
         class_243 class_243 = new class_243(Math.cos(d0) * arg1, 0.0, Math.sin(d0) * arg1);
         class_243 class_243x = new class_243(Math.cos(d1) * arg1, 0.0, Math.sin(d1) * arg1);
         this.iAsVoid(new class_243(0.0, arg3, 0.0), class_243x, class_243, arg9);
         this.iAsVoid(new class_243(0.0, -arg5, 0.0), class_243, class_243x, arg9);
      }
   }

   void KAsVoid(double arg1, double arg3, Quaternionf arg5, int arg6) {
      for (int i = 0; i < 48; i++) {
         double d0 = 6.283185307179586 * i / 48.0;
         double d1 = 6.283185307179586 * (i + 1) / 48.0;
         this.MAsVoid(JAsVec3d(arg1 - arg3, d0, arg5), JAsVec3d(arg1 + arg3, d0, arg5), JAsVec3d(arg1 + arg3, d1, arg5), JAsVec3d(arg1 - arg3, d1, arg5), arg6);
      }
   }

   private static class_243 JAsVec3d(double arg0, double arg2, Quaternionf arg4) {
      Vector3f vector3f = arg4.transform(new Vector3f((float)(Math.cos(arg2) * arg0), 0.0F, (float)(Math.sin(arg2) * arg0)));
      return new class_243(vector3f.x, vector3f.y, vector3f.z);
   }

   void CAsVoid(class_243 arg1, class_243 arg2, double arg3, double arg5, int arg7) {
      class_243 class_243 = arg2.method_1020(arg1).method_1029();
      class_243 class_243x = class_243.method_1036(Math.abs(class_243.field_1351) > 0.9 ? new class_243(1.0, 0.0, 0.0) : new class_243(0.0, 1.0, 0.0))
         .method_1029();
      class_243 class_243xx = class_243.method_1036(class_243x).method_1029();

      for (int i = 0; i < 8; i++) {
         double d0 = i * 3.141592653589793 / 4.0;
         double d1 = (i + 1) * 3.141592653589793 / 4.0;
         class_243 class_243xxx = class_243x.method_1021(Math.cos(d0)).method_1019(class_243xx.method_1021(Math.sin(d0)));
         class_243 class_243xxxx = class_243x.method_1021(Math.cos(d1)).method_1019(class_243xx.method_1021(Math.sin(d1)));
         this.MAsVoid(
            arg1.method_1019(class_243xxx.method_1021(arg3)),
            arg2.method_1019(class_243xxx.method_1021(arg5)),
            arg2.method_1019(class_243xxxx.method_1021(arg5)),
            arg1.method_1019(class_243xxxx.method_1021(arg3)),
            arg7
         );
      }
   }
}

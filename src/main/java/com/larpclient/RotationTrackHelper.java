package com.larpclient;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_243;
import org.joml.Matrix4f;

public final class RotationTrackHelper {
   public static final float n = 0.12F;
   public static final int S = 73;
   private static final int[] Z = new int[]{4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 0};
   private static final float[] g = new float[]{0.27F, 0.2F, 0.2F, 0.1F};
   public static final List<RotationTrackHelper.Type_s> L = YAsList();
   public static final List<RotationTrackHelper.Type_t> T;
   public static final List<RotationTrackHelper.Type_d> m = List.of(
      new RotationTrackHelper.Type_d(0, 1, 0.028F, true),
      new RotationTrackHelper.Type_d(1, 2, 0.024F, true),
      new RotationTrackHelper.Type_d(2, 3, 0.019F, true),
      new RotationTrackHelper.Type_d(3, 4, 0.012F, false),
      new RotationTrackHelper.Type_d(2, 19, 0.013F, false),
      new RotationTrackHelper.Type_d(19, 7, 0.008F, false),
      new RotationTrackHelper.Type_d(2, 22, 0.012F, false),
      new RotationTrackHelper.Type_d(22, 10, 0.007F, false),
      new RotationTrackHelper.Type_d(2, 25, 0.01F, false),
      new RotationTrackHelper.Type_d(25, 13, 0.005F, false)
   );
   public static final float h = 1.38F;
   public static final float a = 0.16F;
   public static final float E = 2.0F;

   private static List<RotationTrackHelper.Type_s> YAsList() {
      ArrayList arraylist = new ArrayList<>(
         List.of(
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F),
            new RotationTrackHelper.Type_s(0.21F, 0.29F, -0.015F),
            new RotationTrackHelper.Type_s(0.48F, 0.47F, 0.045F),
            new RotationTrackHelper.Type_s(1.14F, 0.49F, 0.05F),
            new RotationTrackHelper.Type_s(1.52F, 0.12F, 0.08F),
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F),
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F),
            new RotationTrackHelper.Type_s(1.18F, -0.45F, 0.06F),
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F),
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F),
            new RotationTrackHelper.Type_s(0.68F, -0.55F, 0.03F),
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F),
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F),
            new RotationTrackHelper.Type_s(0.1F, -0.7F, 0.005F),
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F),
            new RotationTrackHelper.Type_s(0.0F, 0.0F, 0.0F)
         )
      );

      for (int i = 0; i < 4; i++) {
         RotationTrackHelper.Type_s ro$type_s = (RotationTrackHelper.Type_s)arraylist.get(Z[i * 3]);
         RotationTrackHelper.Type_s ro$type_sx = (RotationTrackHelper.Type_s)arraylist.get(Z[i * 3 + 3]);
         RotationTrackHelper.Type_s ro$type_sxx = nAsRo_Type_s(nAsRo_Type_s(ro$type_s, ro$type_sx, 0.5F), (RotationTrackHelper.Type_s)arraylist.get(2), g[i] * 2.0F);

         for (int j = 1; j < 3; j++) {
            float f = j / 3.0F;
            arraylist.set(Z[i * 3 + j], nAsRo_Type_s(nAsRo_Type_s(ro$type_s, ro$type_sxx, f), nAsRo_Type_s(ro$type_sxx, ro$type_sx, f), f));
         }
      }

      return List.copyOf(arraylist);
   }

   public static RotationTrackHelper.Type_h wAsRo_Type_h(boolean arg0, boolean arg1, float arg2, float arg3) {
      return rAsRo_Type_h(arg0 ? 1.0F : 0.0F, arg1 ? 1.0F : 0.0F, arg2, arg3);
   }

   public static RotationTrackHelper.Type_h rAsRo_Type_h(float arg0, float arg1, float arg2, float arg3) {
      float f = Math.clamp(arg0, 0.0F, 1.0F);
      float f1 = Math.clamp(arg1, 0.0F, 1.0F);
      float f2 = Math.clamp(arg2 * arg2 / 100.0F, 0.0F, 1.0F) * (-90.0F - arg3);
      return new RotationTrackHelper.Type_h(
         0.34F * f1,
         0.46F * f1,
         (1.38F - 0.42F * f) * (1.0F - f1),
         0.16F * (1.0F - f1),
         18.0F * f * (1.0F - f1) + f2 * f1,
         1.0F - 0.24F * f1,
         1.0F - 0.08F * f1,
         7.0F * (1.0F - f1) + 2.0F * f1,
         11.0F * (1.0F - f1) + 1.5F * f1,
         0.09F,
         0.025F,
         -6.0F - 3.0F * f,
         -3.0F,
         0.12F
      );
   }

   public static Matrix4f lAsMatrix4f(RotationTrackHelper.Type_h arg0, float arg1, float arg2, float arg3, float arg4, int arg5) {
      return MAsMatrix4f(
         new Matrix4f()
            .rotateY(vAsFloat(180.0F - arg1))
            .translate(0.0F, arg0.preY, arg0.preZ)
            .rotateX(vAsFloat(arg0.pitch))
            .translate(0.0F, arg0.anchorY, arg0.anchorZ),
         arg0,
         arg2,
         arg3,
         arg4,
         arg5
      );
   }

   public static Matrix4f RAsMatrix4f(RotationTrackHelper.Type_h arg0, float arg1, float arg2, float arg3, int arg4, boolean arg5) {
      return MAsMatrix4f(
         new Matrix4f()
            .translate(0.0F, arg5 ? 0.125F : 0.0F, 0.0F)
            .translate(0.0F, 1.501F, 0.0F)
            .scale(1.0666667F)
            .scale(-1.0F, -1.0F, 1.0F)
            .translate(0.0F, 1.38F, 0.16F),
         arg0,
         arg1,
         arg2,
         arg3,
         arg4
      );
   }

   private static Matrix4f MAsMatrix4f(Matrix4f arg0, RotationTrackHelper.Type_h arg1, float arg2, float arg3, float arg4, int arg5) {
      float f = arg2 * arg1.frequency;
      float f1 = (float)(Math.sin(f) + 0.16 * Math.sin(f * 2.0F)) * arg1.amplitude;
      float f2 = (18.0F + f1 + Math.clamp(arg3, 0.0F, 1.0F) * arg1.walkSpread) * arg1.openScale;
      return arg0.scale(arg4 * arg1.scale)
         .translate(arg5 * arg1.hingeX, 0.0F, arg1.hingeZ)
         .rotateY(vAsFloat(-arg5 * f2))
         .rotateZ(vAsFloat(arg5 * (arg1.splay + 3.5F * (float)Math.cos(f))))
         .rotateX(vAsFloat(arg1.wingPitch));
   }

   public static RotationTrackHelper.Type_v vAsRo_Type_v(float arg0, float arg1, float arg2, float arg3) {
      ArrayList arraylist = new ArrayList<>(L);
      RotationTrackHelper.Type_s ro$type_s = (RotationTrackHelper.Type_s)arraylist.get(2);
      float f = arg0 * 0.12F;
      float f1 = 0.075F + 0.018F * (float)Math.sin(f - 0.7F);

      for (int i = 0; i < 13; i++) {
         RotationTrackHelper.Type_s ro$type_sx = nAsRo_Type_s(ro$type_s, (RotationTrackHelper.Type_s)arraylist.get(Z[i]), 0.5F);
         arraylist.add(new RotationTrackHelper.Type_s(ro$type_sx.x, ro$type_sx.y, ro$type_sx.z + (i % 3 != 0 ? f1 : 0.008F)));
      }

      float f11 = vAsFloat(8.0F + 7.0F * (float)Math.sin(f - 0.65F) + 5.0F * Math.clamp(arg1, 0.0F, 1.0F) + 7.0F * arg2);
      float f12 = vAsFloat(-4.0F * arg2 + 2.0F * (float)Math.sin(f - 0.95F));
      float f2 = 1.0F - 0.7F * Math.clamp(arg3, 0.0F, 1.0F);

      for (int j = 0; j < arraylist.size(); j++) {
         if (j != 0 && j != 1 && j != 2) {
            RotationTrackHelper.Type_s ro$type_sx = (RotationTrackHelper.Type_s)arraylist.get(j);
            float f3 = Math.clamp(ro$type_sx.x / 0.48F, 0.0F, 1.0F);
            float f4 = f11 * f3 * f2;
            float f5 = f12 * f3 * f2;
            float f6 = ro$type_sx.x - ro$type_s.x;
            float f7 = ro$type_sx.y - ro$type_s.y;
            float f8 = ro$type_sx.z - ro$type_s.z;
            float f9 = f6 * (float)Math.cos(f4) + f8 * (float)Math.sin(f4);
            float f10 = -f6 * (float)Math.sin(f4) + f8 * (float)Math.cos(f4);
            arraylist.set(
               j,
               new RotationTrackHelper.Type_s(
                  ro$type_s.x + f9 * (float)Math.cos(f5) - f7 * (float)Math.sin(f5),
                  ro$type_s.y + f9 * (float)Math.sin(f5) + f7 * (float)Math.cos(f5),
                  ro$type_s.z + f10
               )
            );
         }
      }

      return new RotationTrackHelper.Type_v(List.copyOf(arraylist), 0.88F + 0.12F * (float)Math.sin(f - 0.25F));
   }

   public static class_243 vAsVec3d(class_243 arg0, Matrix4f arg1, int arg2, RotationTrackHelper.Type_s arg3) {
      float f = arg2 * arg3.x;
      float f1 = arg3.y;
      float f2 = arg3.z;
      return arg0.method_1031(
         arg1.m00() * f + arg1.m10() * f1 + arg1.m20() * f2 + arg1.m30(),
         arg1.m01() * f + arg1.m11() * f1 + arg1.m21() * f2 + arg1.m31(),
         arg1.m02() * f + arg1.m12() * f1 + arg1.m22() * f2 + arg1.m32()
      );
   }

   public static RotationTrackHelper.Type_r gAsRo_Type_r(class_243 arg0, Matrix4f arg1, int arg2, RotationTrackHelper.Type_v arg3, int arg4, int arg5, float arg6) {
      return new RotationTrackHelper.Type_r(
         arg3.points.stream().map(var3x -> vAsVec3d(arg0, arg1, arg2, var3x)).toList(),
         new class_243(arg1.m20(), arg1.m21(), arg1.m22()).method_1029(),
         arg4,
         arg5,
         arg6,
         arg3.pulse
      );
   }

   public static int ZAsInt(RotationTrackHelper.Type_r arg0, int arg1) {
      float f = arg1 < L.size() ? L.get(arg1).x / 1.52F : 0.4F;
      int i = ColorMath.xAsInt(arg0.primary, arg0.secondary, Math.clamp(f, 0.0F, 1.0F));
      int j = arg1 >= L.size() && (arg1 - L.size()) % 3 != 0 ? 1 : 0;
      double d0 = j != 0 ? 0.9 : (arg1 >= L.size() ? 0.56 : (arg1 < 3 ? 0.3 : 0.62));
      int k = arg1 >= L.size() ? 212 : (arg1 < 3 ? 225 : 145);
      return VAsInt(ColorMath.xAsInt(-15526620, i, d0), Math.round(k * (i >>> 24) / 255.0F));
   }

   public static int iAsInt(RotationTrackHelper.Type_r arg0, int arg1, boolean arg2) {
      double d0 = arg1 >= L.size() ? 0.4 : Math.clamp(L.get(arg1).x / 1.52F, 0.0F, 1.0F);
      int i = ColorMath.xAsInt(arg0.primary, arg0.secondary, d0);
      return VAsInt(ColorMath.xAsInt(i, -1, arg2 ? 0.22 : 0.38), Math.round((arg2 ? 88 : 215) * arg0.pulse * (i >>> 24) / 255.0F));
   }

   public static boolean UAsBoolean(RotationTrackHelper.Type_r arg0) {
      return arg0.primary >>> 24 > 0 || arg0.secondary >>> 24 > 0;
   }

   public static void vAsVoid(GeometryBatchWriter arg0, RotationTrackHelper.Type_r arg1, RotationTrackHelper.Type_x arg2) {
      List list = arg1.points;
      if (arg2 != RotationTrackHelper.Type_x.SURFACE) {
         arg0.blend(BlendMode.Type_g.ADDITIVE);
         double d0 = (arg2 == RotationTrackHelper.Type_x.HALO ? 0.047 : 0.008) * arg1.size;

         for (int i = 0; i < L.size(); i++) {
            arg0.ribbon(
               (class_243)list.get(i),
               (class_243)list.get((i + 1) % L.size()),
               d0,
               iAsInt(arg1, i, arg2 == RotationTrackHelper.Type_x.HALO),
               iAsInt(arg1, (i + 1) % L.size(), arg2 == RotationTrackHelper.Type_x.HALO)
            );
         }
      } else {
         arg0.blend(BlendMode.Type_g.ALPHA);

         for (RotationTrackHelper.Type_t ro$type_t : T) {
            LAsVoid(arg0, (class_243)list.get(ro$type_t.a), ZAsInt(arg1, ro$type_t.a));
            LAsVoid(arg0, (class_243)list.get(ro$type_t.b), ZAsInt(arg1, ro$type_t.b));
            LAsVoid(arg0, (class_243)list.get(ro$type_t.c), ZAsInt(arg1, ro$type_t.c));
            LAsVoid(arg0, (class_243)list.get(ro$type_t.d), ZAsInt(arg1, ro$type_t.d));
         }

         for (RotationTrackHelper.Type_d ro$type_d : m) {
            int k = iAsInt(arg1, ro$type_d.a, false);
            int j = iAsInt(arg1, ro$type_d.b, false);
            arg0.ribbon((class_243)list.get(ro$type_d.a), (class_243)list.get(ro$type_d.b), ro$type_d.width * arg1.size, k, j);
            if (ro$type_d.ridge) {
               bAsVoid(arg0, (class_243)list.get(ro$type_d.a), (class_243)list.get(ro$type_d.b), arg1.normal, ro$type_d.width * arg1.size, k, j);
            }
         }

         rAsVoid(arg0, (class_243)list.get(1), (class_243)list.get(0), (class_243)list.get(2), arg1.normal, 0.045 * arg1.size, iAsInt(arg1, 1, false));
         rAsVoid(arg0, (class_243)list.get(2), (class_243)list.get(1), (class_243)list.get(3), arg1.normal, 0.036 * arg1.size, iAsInt(arg1, 2, false));
      }
   }

   public static void MAsVoid(EffectGeometryRenderer arg0, RotationTrackHelper.Type_r arg1) {
      if (UAsBoolean(arg1)) {
         arg0.blend(BlendMode.Type_g.ADDITIVE);
         List list = arg1.points;

         for (int i = 0; i < L.size(); i++) {
            arg0.ribbon(
               (class_243)list.get(i),
               (class_243)list.get((i + 1) % L.size()),
               0.016 * arg1.size,
               iAsInt(arg1, i, false),
               iAsInt(arg1, (i + 1) % L.size(), false)
            );
         }

         for (RotationTrackHelper.Type_d ro$type_d : m) {
            if (ro$type_d.a == 2) {
               arg0.ribbon(
                  (class_243)list.get(ro$type_d.a),
                  (class_243)list.get(ro$type_d.b),
                  0.01 * arg1.size,
                  iAsInt(arg1, ro$type_d.a, false),
                  iAsInt(arg1, ro$type_d.b, false)
               );
            }
         }
      }
   }

   private static void bAsVoid(GeometryBatchWriter arg0, class_243 arg1, class_243 arg2, class_243 arg3, double arg4, int arg6, int arg7) {
      class_243 class_243 = arg3.method_1021(arg4 * 0.4);
      LAsVoid(arg0, arg1.method_1019(class_243), ColorMath.pAsInt(arg6, 0.72));
      LAsVoid(arg0, arg2.method_1019(class_243), ColorMath.pAsInt(arg7, 0.72));
      LAsVoid(arg0, arg2.method_1020(class_243), ColorMath.pAsInt(arg7, 0.45));
      LAsVoid(arg0, arg1.method_1020(class_243), ColorMath.pAsInt(arg6, 0.45));
   }

   private static void rAsVoid(GeometryBatchWriter arg0, class_243 arg1, class_243 arg2, class_243 arg3, class_243 arg4, double arg5, int arg7) {
      class_243 class_243 = arg3.method_1020(arg2).method_1029().method_1021(arg5);
      class_243 class_243x = class_243.method_1036(arg4).method_1029().method_1021(arg5);
      LAsVoid(arg0, arg1.method_1019(class_243), arg7);
      LAsVoid(arg0, arg1.method_1019(class_243x), ColorMath.pAsInt(arg7, 0.75));
      LAsVoid(arg0, arg1.method_1020(class_243), ColorMath.pAsInt(arg7, 0.55));
      LAsVoid(arg0, arg1.method_1020(class_243x), arg7);
   }

   private static RotationTrackHelper.Type_s nAsRo_Type_s(RotationTrackHelper.Type_s arg0, RotationTrackHelper.Type_s arg1, float arg2) {
      return new RotationTrackHelper.Type_s(arg0.x + (arg1.x - arg0.x) * arg2, arg0.y + (arg1.y - arg0.y) * arg2, arg0.z + (arg1.z - arg0.z) * arg2);
   }

   private static void LAsVoid(GeometryBatchWriter arg0, class_243 arg1, int arg2) {
      arg0.vertex(arg1.field_1352, arg1.field_1351, arg1.field_1350, arg2);
   }

   private static int VAsInt(int arg0, int arg1) {
      return arg1 << 24 | arg0 & 16777215;
   }

   private static float vAsFloat(float arg0) {
      return arg0 * 0.017453292F;
   }

   private RotationTrackHelper() {
   }

   static {
      ArrayList arraylist = new ArrayList();

      for (int i = 0; i < 12; i++) {
         arraylist.add(new RotationTrackHelper.Type_t(2, 16 + i, 17 + i, 2));
         arraylist.add(new RotationTrackHelper.Type_t(16 + i, Z[i], Z[i + 1], 17 + i));
      }

      arraylist.add(new RotationTrackHelper.Type_t(0, 1, 2, 28));
      arraylist.add(new RotationTrackHelper.Type_t(2, 3, 4, 16));
      T = List.copyOf(arraylist);
   }

   public record Type_d(int a, int b, float width, boolean ridge) {
   }

   public record Type_h(
      float preY,
      float preZ,
      float anchorY,
      float anchorZ,
      float pitch,
      float openScale,
      float scale,
      float walkSpread,
      float amplitude,
      float hingeX,
      float hingeZ,
      float splay,
      float wingPitch,
      float frequency
   ) {
   }

   public static final class Type_j {
      private boolean o;
      private float p;
      private float E;
      private float Z;
      private float c;
      private float h;
      private float u;
      private float A;
      private class_243 a;

      public void GAsVoid(float arg1, boolean arg2, float arg3, boolean arg4, class_243 arg5) {
         this.cAsVoid(arg1, arg2, arg3, arg4, false, arg5);
      }

      public void cAsVoid(float arg1, boolean arg2, float arg3, boolean arg4, boolean arg5, class_243 arg6) {
         float f = Math.clamp(arg3, 0.0F, 1.0F);
         int i = !this.o || arg1 < this.p || arg1 - this.p > 10.0F || this.a != null && arg6.method_1025(this.a) > 64.0 ? 1 : 0;
         if (i != 0) {
            this.E = arg2 ? 1.0F : 0.0F;
            this.Z = f;
            this.c = arg4 ? 1.0F : 0.0F;
            this.h = arg5 ? 1.0F : 0.0F;
            this.u = 0.0F;
         } else {
            float f1 = Math.clamp((arg1 - this.p) * 0.05F, 0.0F, 0.1F);
            float f2 = 1.0F - (float)Math.exp(-f1 / 0.13F);
            float f3 = 1.0F - (float)Math.exp(-f1 / 0.19F);
            this.E = this.E + ((arg2 ? 1 : 0) - this.E) * f2;
            this.c = this.c + ((arg4 ? 1 : 0) - this.c) * f2;
            this.h = this.h + ((arg5 ? 1 : 0) - this.h) * f2;
            this.Z = this.Z + (f - this.Z) * f3;
            this.u = f1 * 20.0F;
         }

         this.p = arg1;
         this.a = arg6;
         this.o = true;
      }

      public void OAsVoid(float arg1) {
         this.A = (float)((this.A + this.u * arg1) % 6.283185307179586);
      }

      public float eAsFloat() {
         return this.E;
      }

      public float aAsFloat() {
         return this.Z;
      }

      public float YAsFloat() {
         return this.c;
      }

      public float vAsFloat() {
         return this.h;
      }

      public float ZAsFloat() {
         return this.A;
      }
   }

   public record Type_r(List<class_243> points, class_243 normal, int primary, int secondary, float size, float pulse) {
   }

   public record Type_s(float x, float y, float z) {
   }

   public record Type_t(int a, int b, int c, int d) {
   }

   public record Type_v(List<RotationTrackHelper.Type_s> points, float pulse) {
   }

   public static enum Type_x {
      HALO,
      SURFACE,
      DETAIL;
   }
}

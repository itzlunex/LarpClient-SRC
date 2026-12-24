package com.larpclient;

import net.minecraft.class_238;
import net.minecraft.class_243;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class ScreenProjection {
   public static ScreenProjection.Type_e vAsD5_Type_e(class_243 arg0, class_243 arg1, Matrix4f arg2, Vector3f arg3, int arg4, int arg5, boolean arg6) {
      Vector4f vector4f = arg2.transform(
         new Vector4f((float)(arg0.field_1352 - arg1.field_1352), (float)(arg0.field_1351 - arg1.field_1351), (float)(arg0.field_1350 - arg1.field_1350), 1.0F)
      );
      if (!(vector4f.w <= 1.0E-4F)
         && !(vector4f.z > vector4f.w)
         && !(vector4f.z < (arg6 ? 0.0F : -vector4f.w))
         && !(Math.abs(vector4f.x) > vector4f.w)
         && !(Math.abs(vector4f.y) > vector4f.w)) {
         Vector4f vector4f1 = arg2.transform(new Vector4f(arg3.x, arg3.y, arg3.z, 0.0F));
         float f = (vector4f.x / vector4f.w + 1.0F) * arg4 * 0.5F;
         float f1 = (1.0F - vector4f.y / vector4f.w) * arg5 * 0.5F;
         float f2 = vector4f.w + vector4f1.w;
         if (f2 <= 1.0E-4F) {
            return null;
         } else {
            float f3 = ((vector4f.x + vector4f1.x) / f2 - vector4f.x / vector4f.w) * arg4 * 0.5F;
            float f4 = ((vector4f.y + vector4f1.y) / f2 - vector4f.y / vector4f.w) * arg5 * 0.5F;
            float f5 = (float)Math.hypot(f3, f4);
            return Float.isFinite(f) && Float.isFinite(f1) && Float.isFinite(f5) && f5 > 0.0F ? new ScreenProjection.Type_e(f, f1, f5) : null;
         }
      } else {
         return null;
      }
   }

   public static ScreenProjection.Type_s dAsD5_Type_s(class_238 arg0, class_243 arg1, Matrix4f arg2, int arg3, int arg4, boolean arg5) {
      if (arg0.method_1006(arg1)) {
         return null;
      } else {
         Vector4f[] avector4f = new Vector4f[8];

         for (int i = 0; i < 8; i++) {
            avector4f[i] = arg2.transform(
               new Vector4f(
                  (float)(((i & 1) == 0 ? arg0.field_1323 : arg0.field_1320) - arg1.field_1352),
                  (float)(((i & 2) == 0 ? arg0.field_1322 : arg0.field_1325) - arg1.field_1351),
                  (float)(((i & 4) == 0 ? arg0.field_1321 : arg0.field_1324) - arg1.field_1350),
                  1.0F
               )
            );
         }

         float f5 = 1.0F / 0.0F;
         float f = f5;
         float f1 = -1.0F / 0.0F;
         float f2 = f1;

         for (int j = 0; j < 8; j++) {
            for (int k = 1; k <= 4; k <<= 1) {
               if ((j & k) == 0) {
                  Vector4f vector4f = new Vector4f(avector4f[j]);
                  Vector4f vector4f1 = new Vector4f(avector4f[j | k]);
                  if (cAsBoolean(vector4f, vector4f1, arg5)) {
                     for (Vector4f vector4f2 : new Vector4f[]{vector4f, vector4f1}) {
                        float f3 = (vector4f2.x / vector4f2.w + 1.0F) * arg3 * 0.5F;
                        float f4 = (1.0F - vector4f2.y / vector4f2.w) * arg4 * 0.5F;
                        f5 = Math.min(f5, f3);
                        f1 = Math.max(f1, f3);
                        f = Math.min(f, f4);
                        f2 = Math.max(f2, f4);
                     }
                  }
               }
            }
         }

         if (Float.isFinite(f5) && !(f1 < 0.0F) && !(f2 < 0.0F) && !(f5 > arg3) && !(f > arg4)) {
            int l = (int)Math.floor(Math.clamp(f5, 0.0F, (float)arg3));
            int i1 = (int)Math.ceil(Math.clamp(f1, 0.0F, (float)arg3));
            int j1 = (int)Math.floor(Math.clamp(f, 0.0F, (float)arg4));
            int k1 = (int)Math.ceil(Math.clamp(f2, 0.0F, (float)arg4));
            return i1 - l >= 2 && k1 - j1 >= 3 ? new ScreenProjection.Type_s(l, j1, i1, k1) : null;
         } else {
            return null;
         }
      }
   }

   public static ScreenProjection.Type_w CAsD5_Type_w(class_243 arg0, class_243 arg1, class_243 arg2, Matrix4f arg3, int arg4, int arg5, boolean arg6) {
      Vector4f vector4f = arg3.transform(
         new Vector4f((float)(arg0.field_1352 - arg2.field_1352), (float)(arg0.field_1351 - arg2.field_1351), (float)(arg0.field_1350 - arg2.field_1350), 1.0F)
      );
      Vector4f vector4f1 = arg3.transform(
         new Vector4f((float)(arg1.field_1352 - arg2.field_1352), (float)(arg1.field_1351 - arg2.field_1351), (float)(arg1.field_1350 - arg2.field_1350), 1.0F)
      );
      if (!cAsBoolean(vector4f, vector4f1, arg6)) {
         return null;
      } else {
         float f = (vector4f.x / vector4f.w + 1.0F) * arg4 * 0.5F;
         float f1 = (1.0F - vector4f.y / vector4f.w) * arg5 * 0.5F;
         float f2 = (vector4f1.x / vector4f1.w + 1.0F) * arg4 * 0.5F;
         float f3 = (1.0F - vector4f1.y / vector4f1.w) * arg5 * 0.5F;
         return Float.isFinite(f)
               && Float.isFinite(f1)
               && Float.isFinite(f2)
               && Float.isFinite(f3)
               && !(Math.max(f, f2) < 0.0F)
               && !(Math.max(f1, f3) < 0.0F)
               && !(Math.min(f, f2) > arg4)
               && !(Math.min(f1, f3) > arg5)
            ? new ScreenProjection.Type_w(f, f1, f2, f3)
            : null;
      }
   }

   private static boolean cAsBoolean(Vector4f arg0, Vector4f arg1, boolean arg2) {
      for (int i = 0; i < 3; i++) {
         float f = i == 0 ? arg0.w - 1.0E-4F : (i == 1 ? (arg2 ? arg0.z : arg0.w + arg0.z) : arg0.w - arg0.z);
         float f1 = i == 0 ? arg1.w - 1.0E-4F : (i == 1 ? (arg2 ? arg1.z : arg1.w + arg1.z) : arg1.w - arg1.z);
         if (f < 0.0F && f1 < 0.0F) {
            return false;
         }

         if (f < 0.0F) {
            arg0.lerp(arg1, f / (f - f1));
         } else if (f1 < 0.0F) {
            arg1.lerp(arg0, f1 / (f1 - f));
         }
      }

      return true;
   }

   private ScreenProjection() {
   }

   public record Type_e(float x, float y, float scale) {
   }

   public record Type_s(int left, int top, int right, int bottom) {
   }

   public record Type_w(float x1, float y1, float x2, float y2) {
   }
}

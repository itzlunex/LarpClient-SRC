package com.larpclient;

import java.util.Arrays;

public final class MeshVertexHelper {
   public static final float S = 0.9F;
   public static final float H = 4.8F;
   public static final float g = 12.0F;
   public static final int t = 64;
   private static final float[][] p = new float[][]{
      {0.9F, 0.64F}, {1.4F, 0.57F}, {2.06F, 0.51F}, {2.73F, 0.46F}, {3.39F, 0.39F}, {3.97F, 0.3F}, {4.39F, 0.18F}
   };
   private static final float[] q = new float[]{1.0F, 0.86F, 0.95F, 1.08F, 0.9F, 0.97F};
   private static final float O = 0.88F;
   private static final float F = 0.24F;
   private static final float V = 0.08F;
   private static final float T = 0.4F;
   private static MeshVertexHelper.Type_w w;

   private MeshVertexHelper() {
   }

   public static synchronized MeshVertexHelper.Type_w ZAsMs_Type_w() {
      if (w == null) {
         w = nAsMs_Type_w();
      }

      return w;
   }

   static MeshVertexHelper.Type_w nAsMs_Type_w() {
      MeshVertexHelper.Type_n ms$type_n = new MeshVertexHelper.Type_n();
      ms$type_n.dAsVoid(0.3F, -0.05F, 0.05F, 1.0F, 0.9F, 0.95F, 8, 5, 11);
      ms$type_n.dAsVoid(-0.45F, 0.4F, -0.1F, 0.6F, 0.55F, 0.58F, 7, 4, 23);
      int i = q.length;
      int[] aint = null;

      for (int j = 0; j < p.length; j++) {
         float f = p[j][0];
         float f1 = p[j][1];
         float f2 = xAsFloat(f);
         float f3 = cAsFloat(f2, true);
         float f4 = cAsFloat(f2, false);
         float f5 = p[Math.max(0, j - 1)][1];
         float f6 = j + 1 < p.length ? p[j + 1][1] : 0.0F;
         float f7 = (j + 1 < p.length ? p[j + 1][0] : 4.8F) - p[Math.max(0, j - 1)][0];
         float f8 = (f5 - f6) / f7;
         int[] aint1 = new int[i + 1];

         for (int k = 0; k <= i; k++) {
            double d0 = 6.283185307179586 * k / i + 0.4F * f2;
            float f9 = f1 * q[k % i];
            float f10 = f3 + (float)Math.cos(d0) * f9;
            float f11 = f4 + (float)Math.sin(d0) * f9 * 0.88F;
            aint1[k] = ms$type_n.CAsInt(
               f10, f, f11, (float)Math.cos(d0), f8, (float)Math.sin(d0) / 0.88F, WAsFloat((float)k / i), UAsFloat(0.25F + 0.75F * f2), 0.1F + 0.9F * f2, 1.0F
            );
         }

         if (aint != null) {
            for (int k2 = 0; k2 < i; k2++) {
               ms$type_n.FAsVoid(aint[k2], aint1[k2], aint1[k2 + 1], aint[k2 + 1]);
            }
         } else {
            int j2 = ms$type_n.CAsInt(f3, f, f4, 0.0F, -1.0F, 0.0F, WAsFloat(0.5F), UAsFloat(0.25F), 0.1F, 1.0F);
            float[] afloat1 = new float[]{0.0F, -1.0F, 0.0F};
            int[] aint2 = new int[i + 1];

            for (int l2 = 0; l2 <= i; l2++) {
               aint2[l2] = ms$type_n.UAsInt(aint1[l2], afloat1);
            }

            for (int i3 = 0; i3 < i; i3++) {
               ms$type_n.FAsVoid(j2, aint2[i3], aint2[i3 + 1], aint2[i3 + 1]);
            }
         }

         aint = aint1;
      }

      float f12 = cAsFloat(1.0F, true);
      float f13 = cAsFloat(1.0F, false);

      for (int l = 0; l < i; l++) {
         int i1 = aint[l];
         int j1 = aint[l + 1];
         float[] afloat = ms$type_n.SAsFloatArray(i1, j1, f12, 4.8F, f13);
         int k1 = ms$type_n.UAsInt(i1, afloat);
         int l1 = ms$type_n.UAsInt(j1, afloat);
         int i2 = ms$type_n.CAsInt(f12, 4.8F, f13, afloat[0], afloat[1], afloat[2], WAsFloat((l + 0.5F) / i), UAsFloat(1.0F), 1.0F, 1.0F);
         ms$type_n.FAsVoid(k1, i2, i2, l1);
      }

      return ms$type_n.TAsMs_Type_w();
   }

   static float WAsFloat(float arg0) {
      return (0.5F + 31.0F * arg0) / 64.0F;
   }

   static float UAsFloat(float arg0) {
      return (0.5F + 63.0F * arg0) / 64.0F;
   }

   static float xAsFloat(float arg0) {
      return Math.clamp((arg0 - 0.9F) / 3.9F, 0.0F, 1.0F);
   }

   private static float cAsFloat(float arg0, boolean arg1) {
      return arg1 ? 0.08F * arg0 : -0.24F * (float)Math.sin(3.141592653589793 * arg0);
   }

   public static float qAsFloat(float arg0, float arg1, double arg2) {
      return arg0 + (arg0 - 0.9F) * (float)(arg2 - 1.0) * arg1;
   }

   public static double fAsDouble() {
      return 2.846153974533081;
   }

   public static void dAsVoid(MeshVertexHelper.Type_w arg0, int arg1, double arg2, double arg4, boolean arg6, float[] arg7) {
      float f = arg0.positions[arg1 * 3];
      float f1 = arg0.positions[arg1 * 3 + 1];
      float f2 = arg0.positions[arg1 * 3 + 2];
      float f3 = arg0.stretch[arg1];
      float f4 = (float)arg4;
      float f5 = arg6 ? -1.0F : 1.0F;
      int i = f3 > 0.0F ? 1 : 0;
      float f6 = i != 0 ? 1.0F + (float)(arg2 - 1.0) * f3 : f4;
      arg7[0] = f * f4 * f5;
      arg7[1] = i != 0 ? qAsFloat(f1, f3, arg2) : f1 * f4;
      arg7[2] = f2 * f4;
      float f7 = arg0.normals[arg1 * 3] / f4 * f5;
      float f8 = arg0.normals[arg1 * 3 + 1] / f6;
      float f9 = arg0.normals[arg1 * 3 + 2] / f4;
      float f10 = (float)Math.sqrt(f7 * f7 + f8 * f8 + f9 * f9);
      arg7[3] = f7 / f10;
      arg7[4] = f8 / f10;
      arg7[5] = f9 / f10;
   }

   public static int EAsInt(int arg0, int arg1, float arg2) {
      float f = Math.clamp((arg2 - 0.1F) / 0.9F, 0.0F, 1.0F);
      int i = -16777216;

      for (int j = 16; j >= 0; j -= 8) {
         int k = arg0 >> j & 0xFF;
         int l = arg1 >> j & 0xFF;
         i |= Math.round(k + (l - k) * f) << j;
      }

      return i;
   }

   public static float lAsFloat(float arg0) {
      float f = Math.clamp((arg0 - 0.45F) / 0.55F, 0.0F, 1.0F);
      return f * f * (3.0F - 2.0F * f);
   }

   public static int xAsInt(int arg0, double arg1, float arg3) {
      float f = (float)(Math.clamp(arg1, 0.0, 1.0) * lAsFloat(arg3) * 2.2);
      int i = -16777216;

      for (int j = 16; j >= 0; j -= 8) {
         i |= Math.min(255, Math.round((arg0 >> j & 0xFF) * f)) << j;
      }

      return i;
   }

   public static int[] sAsIntArray() {
      byte b0 = 64;
      int i = b0 / 2;
      int j = b0 / 4;
      int[] aint = new int[b0 * b0];

      for (int k = 0; k < b0; k++) {
         for (int l = 0; l < i; l++) {
            float f;
            float f1;
            if (k < j) {
               f = 0.8F + 0.07F * DAsFloat(l, k, 5);
               f1 = 0.0F;
            } else {
               float f2 = (k - j + 0.5F) / (b0 - j);
               float f3 = (l + 0.5F) / i;
               float f4 = 0.0F;

               for (int i1 = 0; i1 < 3; i1++) {
                  float f5 = (float)(i1 * 0.33 + 0.12 + 0.05 * Math.sin(f2 * 9.0F + i1 * 2.1));
                  float f6 = Math.abs(f3 - (f5 - (float)Math.floor(f5)));
                  f6 = Math.min(f6, 1.0F - f6) * i;
                  float f7 = (float)(0.55 + 0.45 * Math.sin(f2 * 13.0F + i1 * 1.7));
                  f4 += (float)Math.exp(-f6 * f6 / 1.2) * f7;
               }

               f4 = Math.min(1.0F, f4);
               f = Math.min(1.0F, 0.86F + 0.05F * DAsFloat(l, k, 9) + 0.2F * f4);
               f1 = (float)Math.pow(Math.clamp((f2 - 0.45F) / 0.55F, 0.0F, 1.0F), 1.5) * (0.35F + 0.65F * f4);
            }

            aint[k * b0 + l] = MAsInt(f);
            aint[k * b0 + l + i] = MAsInt(f1);
         }
      }

      return aint;
   }

   static float DAsFloat(int arg0, int arg1, int arg2) {
      int i = arg0 * 374761393 + arg1 * 668265263 + arg2 * 2147483647;
      i = (i ^ i >>> 13) * 1274126177;
      i ^= i >>> 16;
      return (i & 65535) / 32767.5F - 1.0F;
   }

   private static int MAsInt(float arg0) {
      int i = Math.round(Math.clamp(arg0, 0.0F, 1.0F) * 255.0F);
      return 0xFF000000 | i << 16 | i << 8 | i;
   }

   private static final class Type_n {
      private float[] M = new float[384];
      private float[] c = new float[384];
      private float[] a = new float[256];
      private float[] k = new float[128];
      private float[] z = new float[128];
      private int[] H = new int[512];
      private int f;
      private int x;

      int CAsInt(float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10) {
         if (this.f == this.k.length) {
            this.M = Arrays.copyOf(this.M, this.f * 6);
            this.c = Arrays.copyOf(this.c, this.f * 6);
            this.a = Arrays.copyOf(this.a, this.f * 4);
            this.k = Arrays.copyOf(this.k, this.f * 2);
            this.z = Arrays.copyOf(this.z, this.f * 2);
         }

         float f = (float)Math.sqrt(arg4 * arg4 + arg5 * arg5 + arg6 * arg6);
         if (f < 1.0E-6F) {
            arg4 = 0.0F;
            arg5 = 1.0F;
            arg6 = 0.0F;
            f = 1.0F;
         }

         this.M[this.f * 3] = arg1;
         this.M[this.f * 3 + 1] = arg2;
         this.M[this.f * 3 + 2] = arg3;
         this.c[this.f * 3] = arg4 / f;
         this.c[this.f * 3 + 1] = arg5 / f;
         this.c[this.f * 3 + 2] = arg6 / f;
         this.a[this.f * 2] = arg7;
         this.a[this.f * 2 + 1] = arg8;
         this.k[this.f] = arg9;
         this.z[this.f] = arg10;
         return this.f++;
      }

      int UAsInt(int arg1, float[] arg2) {
         return this.CAsInt(
            this.M[arg1 * 3],
            this.M[arg1 * 3 + 1],
            this.M[arg1 * 3 + 2],
            arg2[0],
            arg2[1],
            arg2[2],
            this.a[arg1 * 2],
            this.a[arg1 * 2 + 1],
            this.k[arg1],
            this.z[arg1]
         );
      }

      float[] SAsFloatArray(int arg1, int arg2, float arg3, float arg4, float arg5) {
         float f = this.M[arg1 * 3];
         float f1 = this.M[arg1 * 3 + 1];
         float f2 = this.M[arg1 * 3 + 2];
         float f3 = arg3 - f;
         float f4 = arg4 - f1;
         float f5 = arg5 - f2;
         float f6 = this.M[arg2 * 3] - f;
         float f7 = this.M[arg2 * 3 + 1] - f1;
         float f8 = this.M[arg2 * 3 + 2] - f2;
         return new float[]{f4 * f8 - f5 * f7, f5 * f6 - f3 * f8, f3 * f7 - f4 * f6};
      }

      void FAsVoid(int arg1, int arg2, int arg3, int arg4) {
         if (this.x * 4 == this.H.length) {
            this.H = Arrays.copyOf(this.H, this.H.length * 2);
         }

         this.H[this.x * 4] = arg1;
         this.H[this.x * 4 + 1] = arg2;
         this.H[this.x * 4 + 2] = arg3;
         this.H[this.x * 4 + 3] = arg4;
         this.x++;
      }

      void dAsVoid(float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, int arg7, int arg8, int arg9) {
         int[][] aint = new int[arg8 + 1][arg7 + 1];

         for (int i = 0; i <= arg8; i++) {
            double d0 = 3.141592653589793 * i / arg8;

            for (int j = 0; j <= arg7; j++) {
               double d1 = 6.283185307179586 * j / arg7;
               float f = i != 0 && i != arg8 ? 1.0F + 0.07F * MeshVertexHelper.DAsFloat(i, j % arg7, arg9) : 1.0F;
               float f1 = (float)(Math.sin(d0) * Math.cos(d1));
               float f2 = (float)(-Math.cos(d0));
               float f3 = (float)(Math.sin(d0) * Math.sin(d1));
               aint[i][j] = this.CAsInt(
                  arg1 + f1 * arg4 * f,
                  arg2 + f2 * arg5 * f,
                  arg3 + f3 * arg6 * f,
                  f1 / arg4,
                  f2 / arg5,
                  f3 / arg6,
                  MeshVertexHelper.WAsFloat((float)j / arg7),
                  MeshVertexHelper.UAsFloat(0.25F * i / arg8),
                  0.1F * i / arg8,
                  0.0F
               );
            }
         }

         for (int k = 0; k < arg8; k++) {
            for (int l = 0; l < arg7; l++) {
               this.FAsVoid(aint[k][l], aint[k + 1][l], aint[k + 1][l + 1], aint[k][l + 1]);
            }
         }
      }

      MeshVertexHelper.Type_w TAsMs_Type_w() {
         return new MeshVertexHelper.Type_w(
            Arrays.copyOf(this.M, this.f * 3),
            Arrays.copyOf(this.c, this.f * 3),
            Arrays.copyOf(this.a, this.f * 2),
            Arrays.copyOf(this.k, this.f),
            Arrays.copyOf(this.z, this.f),
            Arrays.copyOf(this.H, this.x * 4)
         );
      }
   }

   public record Type_w(float[] positions, float[] normals, float[] uvs, float[] gradient, float[] stretch, int[] quads) {
      public int vertices() {
         return this.gradient.length;
      }

      public int faces() {
         return this.quads.length / 4;
      }
   }
}

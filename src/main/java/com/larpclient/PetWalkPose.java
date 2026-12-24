package com.larpclient;

import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class PetWalkPose {
   private static final Vector3f[] X = new Vector3f[]{new Vector3f(-0.031F, 0.08F, -0.067F), new Vector3f(0.088F, 0.08F, -0.067F)};
   private static final Vector3f[] l = new Vector3f[]{new Vector3f(-0.038F, 0.002F, -0.068F), new Vector3f(0.096F, 0.002F, -0.068F)};
   private static final Vector3f[] i = new Vector3f[]{new Vector3f(0.001F, -0.105F, -0.062F), new Vector3f(0.055F, -0.105F, -0.062F)};
   private static final Vector3f[] G = new Vector3f[]{new Vector3f(-0.001F, -0.194F, -0.067F), new Vector3f(0.057F, -0.194F, -0.067F)};
   private static final float g = 0.002F;
   private static final float Z = -0.194F;
   private static final float O = 0.9F;
   private static final float H = 0.7F;
   private final SahurMeshReader.Type_u m;
   private final SahurMeshReader.Type_u D;
   private final int[] r;
   private final float[] n;
   private final Matrix4f[] j = new Matrix4f[]{new Matrix4f(), new Matrix4f(), new Matrix4f(), new Matrix4f()};
   private final Matrix4f[] b = new Matrix4f[]{new Matrix4f(), new Matrix4f(), new Matrix4f(), new Matrix4f()};
   private final Vector3f h = new Vector3f();
   private final Vector3f o = new Vector3f();
   private float V;

   public PetWalkPose(SahurMeshReader.Type_u arg1) {
      SahurArticulation.Type_b sahurarticulation$type_b = SahurArticulation.eAsAu_Type_b(arg1);
      this.m = arg1;
      this.D = sahurarticulation$type_b.mesh();
      this.r = sahurarticulation$type_b.joints();
      this.n = (float[])this.D.vertices().clone();
   }

   public SahurMeshReader.Type_u pAsAo_Type_u() {
      return this.m;
   }

   public SahurMeshReader.Type_u aAsAo_Type_u() {
      return this.D;
   }

   public float[] vAsFloatArray() {
      return this.n;
   }

   private static void kAsVoid(Matrix4f arg0, Matrix4f arg1, Vector3f arg2, float arg3) {
      arg0.set(arg1).translate(arg2).rotateX(arg3).translate(-arg2.x, -arg2.y, -arg2.z);
   }

   private static float xAsFloat(float arg0) {
      arg0 = Math.clamp(arg0, 0.0F, 1.0F);
      return arg0 * arg0 * (3.0F - 2.0F * arg0);
   }

   public float[] xAsFloatArray(float arg1, float arg2) {
      float f = Math.clamp(arg2, 0.0F, 1.0F);
      float f1 = arg1 * 0.6662F;
      float f2 = (float)Math.cos(f1) * f;
      float f3 = (float)Math.sin(f1) * f;
      float[] afloat = new float[]{f2 * 0.9F, -f2 * 0.9F};
      float[] afloat1 = new float[]{-f2 * 0.7F, f2 * 0.7F};
      float[] afloat2 = new float[]{Math.max(0.0F, f3) * 0.9F, Math.max(0.0F, -f3) * 0.9F};
      Matrix4f matrix4f = new Matrix4f();

      for (int idx = 0; idx < 2; idx++) {
         float f4 = -0.3F * f - (idx == 0 ? Math.max(0.0F, afloat1[idx]) : 0.0F);
         kAsVoid(this.j[idx], matrix4f, X[idx], afloat1[idx]);
         kAsVoid(this.b[idx], this.j[idx], l[idx], f4);
         kAsVoid(this.j[idx + 2], matrix4f, i[idx], afloat[idx]);
         kAsVoid(this.b[idx + 2], this.j[idx + 2], G[idx], afloat2[idx]);
      }

      float[] afloat3 = this.D.vertices();
      float f8 = 1.0F / 0.0F;

      for (int j = 0; j < this.r.length; j++) {
         int k = j * 5;
         int l = this.r[j];
         float f5 = afloat3[k];
         float f6 = afloat3[k + 1];
         float f7 = afloat3[k + 2];
         this.h.set(f5, f6, f7);
         if (l > 0) {
            int i1 = l >= 3 ? 1 : 0;
            int j1 = (l - 1) % 2 + (i1 != 0 ? 2 : 0);
            this.o.set(this.h);
            this.j[j1].transformPosition(this.h);
            this.b[j1].transformPosition(this.o);
            this.h.lerp(this.o, xAsFloat(((i1 != 0 ? -0.194F : 0.002F) + 0.013F - f6) / 0.026F));
            if (i1 != 0) {
               f8 = Math.min(f8, this.h.y);
            }
         }

         this.n[k] = this.h.x;
         this.n[k + 1] = this.h.y;
         this.n[k + 2] = this.h.z;
      }

      this.V = f8 - this.D.minimumY();

      for (int k1 = 1; k1 < this.n.length; k1 += 5) {
         this.n[k1] = this.n[k1] - this.V;
      }

      return this.n;
   }

   public Vector3f NAsVector3f(boolean arg1, Vector3f arg2) {
      return this.b[arg1 ? 0 : 1].transformPosition(arg2).sub(0.0F, this.V, 0.0F);
   }
}

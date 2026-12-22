package lol.lunexsolutions;

import java.util.Arrays;
import net.minecraft.class_4587;
import org.joml.Matrix3f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class RifleMeshConstraints {
   public static final String V = "ak47";
   public static final double Q = -1.0;
   public static final double W = 8.0;
   public static final double K = -1.5;
   public static final double d = -2.0;
   public static final double g = 1.2;
   public static final double x = 3.3;
   public static final double M = 0.64;
   public static final float q = -0.11886F;
   public static final float F = -0.77511F;
   public static final float I = -0.04688F;
   public static final float R = -0.11886F;
   public static final float Y = -0.19011F;
   public static final int z = 32;
   public static final int B = 2;
   public static final int u = 12;
   public static final int C = 8;
   static final float X = 1.0F;
   static final float f = 4.5F;
   static final float v = 1.6F;
   static final float l = 14.0F;
   static final int b = 4;
   static final float m = 7.0F;
   static final float s = 0.035F;
   private static final float a = 0.03125F;
   private static final float e = 0.0625F;
   private static final int U = 2;
   private static final int D = 4;

   private RifleMeshConstraints() {
   }

   public static float[] FAsFloatArray(PropMeshReader.Type_a arg0) {
      if (arg0.parts().size() != 1) {
         throw new IllegalArgumentException("The rifle mesh has one part");
      } else {
         float[] afloat = arg0.parts().getFirst().vertices();
         int i = afloat.length / 15;
         float[] afloat1 = new float[i * 4 * 8];
         int j = 0;

         for (int k = 0; k < i; k++) {
            int l = k * 15;
            int[] aint = null;
            if (k + 1 < i) {
               int i1 = l + 15;
               if (vAsBoolean(afloat, l, i1) && vAsBoolean(afloat, l + 10, i1 + 5)) {
                  aint = new int[]{l, l + 5, l + 10, i1 + 10};
               } else if (vAsBoolean(afloat, l, i1) && vAsBoolean(afloat, l + 5, i1 + 10)) {
                  aint = new int[]{i1, i1 + 5, i1 + 10, l + 10};
               }
            }

            if (aint == null) {
               aint = new int[]{l, l + 5, l + 10, l + 10};
            } else {
               k++;
            }

            float[] afloat2 = qAsFloatArray(afloat, aint[0], aint[1], aint[2]);

            for (int j1 : aint) {
               int k1 = j++ * 8;
               System.arraycopy(afloat, j1, afloat1, k1, 5);
               System.arraycopy(afloat2, 0, afloat1, k1 + 5, 3);
            }
         }

         return Arrays.copyOf(afloat1, j * 8);
      }
   }

   private static boolean vAsBoolean(float[] arg0, int arg1, int arg2) {
      return arg0[arg1] == arg0[arg2] && arg0[arg1 + 1] == arg0[arg2 + 1] && arg0[arg1 + 2] == arg0[arg2 + 2];
   }

   private static float[] qAsFloatArray(float[] arg0, int arg1, int arg2, int arg3) {
      Vector3f vector3f = new Vector3f(arg0[arg2] - arg0[arg1], arg0[arg2 + 1] - arg0[arg1 + 1], arg0[arg2 + 2] - arg0[arg1 + 2])
         .cross(arg0[arg3] - arg0[arg1], arg0[arg3 + 1] - arg0[arg1 + 1], arg0[arg3 + 2] - arg0[arg1 + 2]);
      if (vector3f.lengthSquared() < 1.0E-20F) {
         return new float[]{0.0F, -1.0F, 0.0F};
      } else {
         vector3f.normalize();
         return new float[]{vector3f.x, vector3f.y, vector3f.z};
      }
   }

   public static void uAsVoid(class_4587 arg0, boolean arg1, double arg2, double arg4, double arg6, double arg8) {
      if (arg1) {
         arg0.method_22904(-0.0625, 0.5, -0.09375);
         arg0.method_22907(new Quaternionf().rotationZYX((float)arg6, (float)arg4, (float)arg2));
      } else {
         arg0.method_22904(-0.125, 0.075, 0.20625);
         arg0.method_22907(PAsQuaternionf());
      }

      arg0.method_22905((float)arg8, (float)arg8, (float)arg8);
   }

   public static Quaternionf PAsQuaternionf() {
      float f = (float)Math.sin(0.64);
      float f1 = (float)Math.cos(0.64);
      return new Quaternionf().setFromNormalized(new Matrix3f(0.0F, 0.0F, 1.0F, -f1, f, 0.0F, -f, -f1, 0.0F));
   }

   public static int mAsInt(float arg0, int arg1) {
      if (!(arg0 >= 0.0F)) {
         return -1;
      } else {
         int i = (int)Math.floor(arg0 * 32.0F / 2.0F) - arg1;
         return i >= 0 && i < 12 ? i : -1;
      }
   }

   public static float KAsFloat(float arg0, int arg1) {
      return arg0 * 32.0F - arg1 * 2;
   }

   public static float[] pAsFloatArray(float arg0) {
      RifleMeshConstraints.Type_q riflemeshconstraints$type_q = new RifleMeshConstraints.Type_q();
      int i = mAsInt(arg0, 0);
      if (i >= 0) {
         float f = KAsFloat(arg0, i);
         if (f < 1.0F) {
            float f1 = (float)Math.sqrt(1.0F - f / 1.0F);
            float f2 = 0.3F * f1;
            float f3 = 0.085F * f1;
            float f4 = 0.5F;
            float f5 = 1.0F;
            float f6 = -0.78511F;
            float f7 = f6 - f2;
            riflemeshconstraints$type_q.xAsVoid(
               new float[]{-f3, -0.11886F, f6, f4, 0.0F},
               new float[]{f3, -0.11886F, f6, f4, 1.0F},
               new float[]{f3, -0.11886F, f7, f5, 1.0F},
               new float[]{-f3, -0.11886F, f7, f5, 0.0F}
            );
            riflemeshconstraints$type_q.xAsVoid(
               new float[]{0.0F, -0.11886F - f3, f6, f4, 0.0F},
               new float[]{0.0F, -0.11886F + f3, f6, f4, 1.0F},
               new float[]{0.0F, -0.11886F + f3, f7, f5, 1.0F},
               new float[]{0.0F, -0.11886F - f3, f7, f5, 0.0F}
            );
            double d0 = i * 1.1;
            float f9 = f3 * 1.5F;
            float f10 = (float)Math.cos(d0) * f9;
            float f11 = (float)Math.sin(d0) * f9;
            float f12 = f6 - 0.02F;
            riflemeshconstraints$type_q.xAsVoid(
               new float[]{-f10 + f11, -0.11886F - f11 - f10, f12, f4, 0.0F},
               new float[]{f10 + f11, -0.11886F + f11 - f10, f12, f5, 0.0F},
               new float[]{f10 - f11, -0.11886F + f11 + f10, f12, f5, 1.0F},
               new float[]{-f10 - f11, -0.11886F - f11 + f10, f12, f4, 1.0F}
            );
         }
      }

      for (int j = 0; j < 2; j++) {
         int k = mAsInt(arg0, j);
         if (k >= 0) {
            float f13 = KAsFloat(arg0, k) * 4.5F;
            float f14 = Math.max(0.0F, f13 - 1.6F);
            if (!(f14 >= 14.0F)) {
               float f15 = (float)Math.sin(k * 2.39) * 0.022F;
               float f16 = (float)Math.sin(k * 1.71 + 1.0) * 0.018F;
               Vector3f vector3f = new Vector3f(f15, f16, -1.0F).normalize();
               float f17 = 0.018F;
               float f18 = 0.15625F;
               float f8 = 0.015625F;
               float f19 = 0.484375F;
               float[] afloat = dAsFloatArray(vector3f, f14);
               float[] afloat1 = dAsFloatArray(vector3f, Math.min(f13, 14.0F));
               riflemeshconstraints$type_q.xAsVoid(
                  new float[]{afloat[0] - f17, afloat[1], afloat[2], f8, f18},
                  new float[]{afloat[0] + f17, afloat[1], afloat[2], f8, f18},
                  new float[]{afloat1[0] + f17, afloat1[1], afloat1[2], f19, f18},
                  new float[]{afloat1[0] - f17, afloat1[1], afloat1[2], f19, f18}
               );
               riflemeshconstraints$type_q.xAsVoid(
                  new float[]{afloat[0], afloat[1] - f17, afloat[2], f8, f18},
                  new float[]{afloat[0], afloat[1] + f17, afloat[2], f8, f18},
                  new float[]{afloat1[0], afloat1[1] + f17, afloat1[2], f19, f18},
                  new float[]{afloat1[0], afloat1[1] - f17, afloat1[2], f19, f18}
               );
            }
         }
      }

      return riflemeshconstraints$type_q.xAsFloatArray();
   }

   private static float[] dAsFloatArray(Vector3f arg0, float arg1) {
      return new float[]{arg0.x * arg1, -0.11886F + arg0.y * arg1, -0.77511F + arg0.z * arg1};
   }

   public static float[] rAsFloatArray(float arg0, Vector3f arg1) {
      RifleMeshConstraints.Type_q riflemeshconstraints$type_q = new RifleMeshConstraints.Type_q();

      for (int i = 0; i < 4; i++) {
         int j = mAsInt(arg0, i);
         if (j >= 0) {
            float f = KAsFloat(arg0, j);
            if (!(f >= 7.0F)) {
               float f1 = (float)Math.sin(j * 3.7) * 0.008F;
               Vector3f vector3f = new Vector3f(-0.04688F, -0.11886F, -0.19011F)
                  .add(new Vector3f(-0.055F + f1, -0.045F, 0.012F).mul(f))
                  .add(new Vector3f(arg1).mul(0.0175F * f * f));
               Quaternionf quaternionf = new Quaternionf().rotationXYZ(f * 0.9F + j, f * 1.3F, j * 0.7F);
               jAsVoid(riflemeshconstraints$type_q, vector3f, quaternionf, 0.011F, 0.011F, 0.028F, 0.28125F);
            }
         }
      }

      return riflemeshconstraints$type_q.xAsFloatArray();
   }

   private static void jAsVoid(RifleMeshConstraints.Type_q arg0, Vector3f arg1, Quaternionf arg2, float arg3, float arg4, float arg5, float arg6) {
      float[][] afloat = new float[][]{
         {1.0F, 0.0F, 0.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, 1.0F, 0.0F}, {0.0F, -1.0F, 0.0F}, {0.0F, 0.0F, 1.0F}, {0.0F, 0.0F, -1.0F}
      };
      float[] afloat1 = new float[]{arg3, arg4, arg5};

      for (float[] afloat2 : afloat) {
         int i = afloat2[0] != 0.0F ? 0 : (afloat2[1] != 0.0F ? 1 : 2);
         int j = (i + 1) % 3;
         int k = (i + 2) % 3;
         float f = afloat2[i];
         float f1 = (i == 2 ? 1.5F : 0.5F) * 0.03125F;
         float[][] afloat3 = new float[4][];
         float[][] afloat4 = new float[][]{{-1.0F, -1.0F}, {1.0F, -1.0F}, {1.0F, 1.0F}, {-1.0F, 1.0F}};

         for (int l = 0; l < 4; l++) {
            float[] afloat5 = afloat4[f > 0.0F ? l : 3 - l];
            Vector3f vector3f = new Vector3f();
            vector3f.setComponent(i, f * afloat1[i]);
            vector3f.setComponent(j, afloat5[0] * afloat1[j]);
            vector3f.setComponent(k, afloat5[1] * afloat1[k]);
            arg2.transform(vector3f).add(arg1);
            afloat3[l] = new float[]{vector3f.x, vector3f.y, vector3f.z, f1, arg6};
         }

         Vector3f vector3f1 = arg2.transform(new Vector3f(afloat2[0], afloat2[1], afloat2[2]));
         arg0.tAsVoid(afloat3, vector3f1);
      }
   }

   private static final class Type_q {
      private float[] w = new float[512];
      private int p;

      void xAsVoid(float[] arg1, float[] arg2, float[] arg3, float[] arg4) {
         this.tAsVoid(new float[][]{arg1, arg2, arg3, arg4}, null);
         this.tAsVoid(new float[][]{arg4, arg3, arg2, arg1}, null);
      }

      void tAsVoid(float[][] arg1, Vector3f arg2) {
         if (arg2 == null) {
            Vector3f vector3f = new Vector3f(arg1[1][0] - arg1[0][0], arg1[1][1] - arg1[0][1], arg1[1][2] - arg1[0][2])
               .cross(arg1[2][0] - arg1[0][0], arg1[2][1] - arg1[0][1], arg1[2][2] - arg1[0][2]);
            arg2 = vector3f.lengthSquared() < 1.0E-20F ? new Vector3f(0.0F, -1.0F, 0.0F) : vector3f.normalize();
         }

         if (this.p + 32 > this.w.length) {
            this.w = Arrays.copyOf(this.w, this.w.length * 2);
         }

         for (float[] afloat : arg1) {
            System.arraycopy(afloat, 0, this.w, this.p, 5);
            this.w[this.p + 5] = arg2.x;
            this.w[this.p + 6] = arg2.y;
            this.w[this.p + 7] = arg2.z;
            this.p += 8;
         }
      }

      float[] xAsFloatArray() {
         return Arrays.copyOf(this.w, this.p);
      }
   }
}

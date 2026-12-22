package lol.lunexsolutions;

import net.minecraft.class_4588;
import net.minecraft.class_5611;
import net.minecraft.class_777;
import net.minecraft.class_4587.class_4665;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class SnowSubdivision {
   public static final float I = 0.55F;
   public static final int f = 9;

   public static class_4588 zAsVertexConsumer(class_4588 arg0) {
      return (class_4588)(TerrainMaterialClassifier.aAsBoolean() ? new SnowSubdivision.Type_i(arg0) : arg0);
   }

   public static void JDoubleOps(
      class_4588 arg0, class_4665 arg1, class_777 arg2, float[] arg3, float arg4, float arg5, float arg6, float arg7, int[] arg8, int arg9, int arg10
   ) {
      if (arg10 >= 1 && arg10 <= 3) {
         Vector3fc vector3fc = arg2.comp_5238();
         Vector3fc vector3fc1 = arg2.comp_5239();
         Vector3fc vector3fc2 = arg2.comp_5241();
         int i = gAsBoolean(vector3fc, vector3fc1) ? arg10 : 1;
         int j = gAsBoolean(vector3fc, vector3fc2) ? arg10 : 1;

         for (int k = 0; k < j; k++) {
            for (int l = 0; l < i; l++) {
               float f = (float)l / i;
               float f1 = (float)(l + 1) / i;
               float f2 = (float)k / j;
               float f3 = (float)(k + 1) / j;
               float[] afloat = new float[]{f, f1, f1, f};
               float[] afloat1 = new float[]{f2, f2, f3, f3};
               Vector3f[] avector3f = new Vector3f[4];
               long[] along = new long[4];
               float[] afloat2 = new float[4];
               int[] aint = new int[4];

               for (int i1 = 0; i1 < 4; i1++) {
                  float f4 = afloat[i1];
                  float f5 = afloat1[i1];
                  avector3f[i1] = new Vector3f(
                     LAsFloat(vector3fc.x(), vector3fc1.x(), arg2.comp_5240().x(), vector3fc2.x(), f4, f5),
                     LAsFloat(vector3fc.y(), vector3fc1.y(), arg2.comp_5240().y(), vector3fc2.y(), f4, f5),
                     LAsFloat(vector3fc.z(), vector3fc1.z(), arg2.comp_5240().z(), vector3fc2.z(), f4, f5)
                  );
                  along[i1] = class_5611.method_76640(PAsFloat(arg2, f4, f5, true), PAsFloat(arg2, f4, f5, false));
                  afloat2[i1] = LAsFloat(arg3[0], arg3[1], arg3[2], arg3[3], f4, f5);
                  aint[i1] = kAsInt(arg8, f4, f5);
               }

               class_777 class_777 = new class_777(
                  avector3f[0],
                  avector3f[1],
                  avector3f[2],
                  avector3f[3],
                  along[0],
                  along[1],
                  along[2],
                  along[3],
                  arg2.comp_3722(),
                  arg2.comp_3723(),
                  arg2.comp_3724(),
                  arg2.comp_3725(),
                  arg2.comp_3726()
               );
               arg0.method_22920(arg1, class_777, afloat2, arg4, arg5, arg6, arg7, aint, arg9);
            }
         }
      } else {
         throw new IllegalArgumentException("Unbounded snow subdivision");
      }
   }

   private static boolean gAsBoolean(Vector3fc arg0, Vector3fc arg1) {
      return Math.abs(arg0.x() - arg1.x()) + Math.abs(arg0.z() - arg1.z()) > 1.0E-5F;
   }

   private static float LAsFloat(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5) {
      return arg4 >= arg5 ? arg0 + (arg1 - arg0) * (arg4 - arg5) + (arg2 - arg0) * arg5 : arg0 + (arg2 - arg0) * arg4 + (arg3 - arg0) * (arg5 - arg4);
   }

   private static float PAsFloat(class_777 arg0, float arg1, float arg2, boolean arg3) {
      return arg3
         ? LAsFloat(
            class_5611.method_76641(arg0.comp_5242()),
            class_5611.method_76641(arg0.comp_5243()),
            class_5611.method_76641(arg0.comp_5244()),
            class_5611.method_76641(arg0.comp_5245()),
            arg1,
            arg2
         )
         : LAsFloat(
            class_5611.method_76642(arg0.comp_5242()),
            class_5611.method_76642(arg0.comp_5243()),
            class_5611.method_76642(arg0.comp_5244()),
            class_5611.method_76642(arg0.comp_5245()),
            arg1,
            arg2
         );
   }

   private static int kAsInt(int[] arg0, float arg1, float arg2) {
      int i = 0;

      for (int j : new int[]{0, 16}) {
         i |= Math.clamp(
               (long)Math.round(LAsFloat(arg0[0] >>> j & 65535, arg0[1] >>> j & 65535, arg0[2] >>> j & 65535, arg0[3] >>> j & 65535, arg1, arg2)), 0, 240
            )
            << j;
      }

      return i;
   }

   private SnowSubdivision() {
   }

   private record Type_i(class_4588 output) implements class_4588 {
      public void method_22920(class_4665 arg1, class_777 arg2, float[] arg3, float arg4, float arg5, float arg6, float arg7, int[] arg8, int arg9) {
         int i = TerrainMaterialClassifier.MAsInt(arg2, arg8);
         if (i == 0) {
            this.output.method_22920(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
         } else {
            SnowSubdivision.JDoubleOps(this.output, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, i);
         }
      }

      public class_4588 method_22912(float arg1, float arg2, float arg3) {
         this.output.method_22912(arg1, arg2, arg3);
         return this;
      }

      public class_4588 method_1336(int arg1, int arg2, int arg3, int arg4) {
         this.output.method_1336(arg1, arg2, arg3, arg4);
         return this;
      }

      public class_4588 method_39415(int arg1) {
         this.output.method_39415(arg1);
         return this;
      }

      public class_4588 method_22913(float arg1, float arg2) {
         this.output.method_22913(arg1, arg2);
         return this;
      }

      public class_4588 method_60796(int arg1, int arg2) {
         this.output.method_60796(arg1, arg2);
         return this;
      }

      public class_4588 method_22921(int arg1, int arg2) {
         this.output.method_22921(arg1, arg2);
         return this;
      }

      public class_4588 method_22914(float arg1, float arg2, float arg3) {
         this.output.method_22914(arg1, arg2, arg3);
         return this;
      }

      public class_4588 method_75298(float arg1) {
         this.output.method_75298(arg1);
         return this;
      }
   }
}

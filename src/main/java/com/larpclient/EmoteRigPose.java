package com.larpclient;

import net.minecraft.class_4587;
import net.minecraft.class_572;
import net.minecraft.class_630;
import net.minecraft.class_7833;

public final class EmoteRigPose {
   private EmoteRigPose() {
   }

   public static void iAsVoid(class_572<?> arg0, float[] arg1, float arg2) {
      QAsVoid(arg0.field_3398, arg1, EmotecraftJsonReader.Type_r.HEAD, arg2);
      QAsVoid(arg0.field_3391, arg1, EmotecraftJsonReader.Type_r.TORSO, arg2);
      QAsVoid(arg0.field_3401, arg1, EmotecraftJsonReader.Type_r.RIGHT_ARM, arg2);
      QAsVoid(arg0.field_27433, arg1, EmotecraftJsonReader.Type_r.LEFT_ARM, arg2);
      QAsVoid(arg0.field_3392, arg1, EmotecraftJsonReader.Type_r.RIGHT_LEG, arg2);
      QAsVoid(arg0.field_3397, arg1, EmotecraftJsonReader.Type_r.LEFT_LEG, arg2);
   }

   public static float[] AAsFloatArray(float[] arg0, float arg1) {
      EmotecraftJsonReader.Type_r[] aemotecraftjsonreader$type_r = new EmotecraftJsonReader.Type_r[]{
         EmotecraftJsonReader.Type_r.RIGHT_ARM,
         EmotecraftJsonReader.Type_r.LEFT_ARM,
         EmotecraftJsonReader.Type_r.RIGHT_LEG,
         EmotecraftJsonReader.Type_r.LEFT_LEG
      };
      float[] afloat = null;

      for (int i = 0; i < aemotecraftjsonreader$type_r.length; i++) {
         float f = arg0[aemotecraftjsonreader$type_r[i].ordinal() * 10 + 6];
         if (!Float.isNaN(f)) {
            if (afloat == null) {
               afloat = new float[4];
            }

            afloat[i] = f * arg1;
         }
      }

      return afloat;
   }

   public static void IAsVoid(class_4587 arg0, float[] arg1, float arg2) {
      int i = EmotecraftJsonReader.Type_r.BODY.ordinal() * 10;
      arg0.method_46416(pAsFloat(arg1[i], arg2), pAsFloat(arg1[i + 1], arg2) + 0.7F, pAsFloat(arg1[i + 2], arg2));
      arg0.method_22907(class_7833.field_40718.rotation(pAsFloat(arg1[i + 5], arg2)));
      arg0.method_22907(class_7833.field_40716.rotation(pAsFloat(arg1[i + 4], arg2)));
      arg0.method_22907(class_7833.field_40714.rotation(pAsFloat(arg1[i + 3], arg2)));
      arg0.method_46416(0.0F, -0.7F, 0.0F);
   }

   private static void QAsVoid(class_630 arg0, float[] arg1, EmotecraftJsonReader.Type_r arg2, float arg3) {
      int i = arg2.ordinal() * 10;
      arg0.field_3657 = LAsFloat(arg0.field_3657, arg1[i], arg3);
      arg0.field_3656 = LAsFloat(arg0.field_3656, arg1[i + 1], arg3);
      arg0.field_3655 = LAsFloat(arg0.field_3655, arg1[i + 2], arg3);
      arg0.field_3654 = LAsFloat(arg0.field_3654, arg1[i + 3], arg3);
      arg0.field_3675 = LAsFloat(arg0.field_3675, arg1[i + 4], arg3);
      arg0.field_3674 = LAsFloat(arg0.field_3674, arg1[i + 5], arg3);
   }

   static float LAsFloat(float arg0, float arg1, float arg2) {
      return Float.isNaN(arg1) ? arg0 : arg0 + (arg1 - arg0) * arg2;
   }

   private static float pAsFloat(float arg0, float arg1) {
      return Float.isNaN(arg0) ? 0.0F : arg0 * arg1;
   }
}

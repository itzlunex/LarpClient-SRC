package com.larpclient.module;

import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class RotationMath {
   private RotationMath() {
   }

   public static float TAsFloat() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null && class_310.field_1690 != null && class_310.field_1690.method_42495() != null) {
         double d0 = (Double)class_310.field_1690.method_42495().method_41753();
         double d1 = d0 * 0.6000000238418579 + 0.20000000298023224;
         return (float)(d1 * d1 * d1 * 1.2000000476837158);
      } else {
         return 0.00405F;
      }
   }

   public static float WAsFloat(float arg0, float arg1) {
      float f = arg1 - arg0;

      while (f > 180.0F) {
         f -= 360.0F;
      }

      while (f < -180.0F) {
         f += 360.0F;
      }

      return f;
   }

   public static float aAsFloat(float arg0, float arg1) {
      return arg0 + WAsFloat(arg0, arg1);
   }

   public static RotationAngles XAsL6(class_243 arg0) {
      class_746 class_746 = class_310.method_1551().field_1724;
      double d0 = arg0.field_1352 - class_746.method_23317();
      double d1 = arg0.field_1351 - (class_746.method_23318() + class_746.method_18381(class_746.method_18376()));
      double d2 = arg0.field_1350 - class_746.method_23321();
      double d3 = Math.sqrt(d0 * d0 + d2 * d2);
      float f = (float)Math.toDegrees(Math.atan2(d2, d0)) - 90.0F;
      float f1 = (float)(-Math.toDegrees(Math.atan2(d1, d3)));
      return new RotationAngles(f, f1);
   }

   public static RotationAngles UAsL6(RotationAngles arg0, RotationAngles arg1) {
      float f = TAsFloat();
      if (!(f <= 1.0E-6F) && Float.isFinite(f)) {
         float f1 = WAsFloat(arg0.n, arg1.n);
         float f2 = arg1.m - arg0.m;
         int i = Math.round(f1 / f);
         int j = Math.round(f2 / f);
         if (i == 0 && Math.abs(f1) >= f * 0.25F && Math.abs(f1) > 0.001F) {
            i = (int)Math.signum(f1);
         }

         if (j == 0 && Math.abs(f2) >= f * 0.25F && Math.abs(f2) > 0.001F) {
            j = (int)Math.signum(f2);
         }

         return new RotationAngles(arg0.n + i * f, class_3532.method_15363(arg0.m + j * f, -90.0F, 90.0F));
      } else {
         return arg1;
      }
   }

   public static float tAsFloat(float arg0, float arg1) {
      float f = TAsFloat();
      return !(f <= 1.0E-6F) && Float.isFinite(f) ? arg0 + Math.round((arg1 - arg0) / f) * f : arg1;
   }

   public static class_243 MAsVec3d(float arg0, float arg1) {
      float f = arg1 * 0.017453292F;
      float f1 = -arg0 * 0.017453292F;
      float f2 = class_3532.method_15362(f1);
      float f3 = class_3532.method_15374(f1);
      float f4 = class_3532.method_15362(f);
      float f5 = class_3532.method_15374(f);
      return new class_243(f3 * f4, -f5, f2 * f4);
   }
}

package com.larpclient;

import net.minecraft.class_1041;
import org.joml.Matrix3x2f;

record MathClampHelper(int width, int height, float scale) {
   static final int MIN_WIDTH = 640;
   static final int MIN_HEIGHT = 360;
   static final int PAIRED_WIDTH = 766;
   static final double MIN_PAIRED_UNIT = 1.5;

   static MathClampHelper from(class_1041 arg0) {
      return from(arg0, 1.0);
   }

   static MathClampHelper from(class_1041 arg0, double arg1) {
      return calculate(arg0.method_4489(), arg0.method_4506(), arg0.method_4495(), arg0.method_4476(2, false), arg1);
   }

   static MathClampHelper calculate(int arg0, int arg1, int arg2, int arg3) {
      return new MathClampHelper(Math.max(1, Math.ceilDiv(arg0, arg3)), Math.max(1, Math.ceilDiv(arg1, arg3)), (float)arg3 / arg2);
   }

   static MathClampHelper calculate(int arg0, int arg1, int arg2, int arg3, double arg4) {
      if (arg4 != 1.0 && Double.isFinite(arg4)) {
         double d0 = Math.max((double)arg3, Math.min(arg0 / 640.0, arg1 / 360.0));
         double d1 = Math.min(arg3 * arg4, d0);
         return new MathClampHelper(Math.max(1, (int)Math.ceil(arg0 / d1)), Math.max(1, (int)Math.ceil(arg1 / d1)), (float)(d1 / arg2));
      } else {
         return calculate(arg0, arg1, arg2, arg3);
      }
   }

   static MathClampHelper paired(class_1041 arg0, double arg1) {
      return paired(from(arg0, arg1), arg0.method_4489(), arg0.method_4506(), arg0.method_4495());
   }

   static MathClampHelper paired(MathClampHelper arg0, int arg1, int arg2, int arg3) {
      if (arg0.width() >= 766) {
         return arg0;
      } else {
         double d0 = arg1 / 766.0;
         return !(d0 < 1.5) && !(d0 >= arg0.scale() * arg3) ? new MathClampHelper(766, Math.max(1, (int)Math.ceil(arg2 / d0)), (float)(d0 / arg3)) : arg0;
      }
   }

   Matrix3x2f transform() {
      return new Matrix3x2f().scaling(this.scale);
   }
}

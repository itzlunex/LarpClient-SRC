package com.larpclient;

import net.minecraft.class_243;
import org.joml.Matrix4f;

public interface GeometryBatchWriter {
   void blend(BlendMode.Type_g arg1);

   default void solid(boolean arg1) {
   }

   void modelVertex(Matrix4f arg1, float arg2, float arg3, float arg4, int arg5);

   void vertex(double arg1, double arg3, double arg5, int arg7);

   void ribbon(class_243 arg1, class_243 arg2, double arg3, int arg5, int arg6);
}

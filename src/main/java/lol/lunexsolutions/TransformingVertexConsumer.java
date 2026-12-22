package lol.lunexsolutions;

import net.minecraft.class_4588;
import org.joml.Matrix4fc;

final class TransformingVertexConsumer implements class_4588 {
   class_4588 U;
   int o;

   public class_4588 method_22912(float arg1, float arg2, float arg3) {
      this.U.method_22912(arg1, arg2, arg3);
      return this;
   }

   public class_4588 method_22918(Matrix4fc arg1, float arg2, float arg3, float arg4) {
      return this.method_22912(
         arg1.m00() * arg2 + arg1.m10() * arg3 + arg1.m20() * arg4 + arg1.m30(),
         arg1.m01() * arg2 + arg1.m11() * arg3 + arg1.m21() * arg4 + arg1.m31(),
         arg1.m02() * arg2 + arg1.m12() * arg3 + arg1.m22() * arg4 + arg1.m32()
      );
   }

   public class_4588 method_1336(int arg1, int arg2, int arg3, int arg4) {
      this.U.method_1336(arg1 * (this.o >>> 16 & 0xFF) / 255, arg2 * (this.o >>> 8 & 0xFF) / 255, arg3 * (this.o & 0xFF) / 255, arg4 * (this.o >>> 24) / 255);
      return this;
   }

   public class_4588 method_39415(int arg1) {
      return this.method_1336(arg1 >>> 16 & 0xFF, arg1 >>> 8 & 0xFF, arg1 & 0xFF, arg1 >>> 24);
   }

   public class_4588 method_22913(float arg1, float arg2) {
      this.U.method_22913(arg1, arg2);
      return this;
   }

   public class_4588 method_60796(int arg1, int arg2) {
      this.U.method_60796(arg1, arg2);
      return this;
   }

   public class_4588 method_22921(int arg1, int arg2) {
      this.U.method_22921(arg1, arg2);
      return this;
   }

   public class_4588 method_22914(float arg1, float arg2, float arg3) {
      this.U.method_22914(arg1, arg2, arg3);
      return this;
   }

   public class_4588 method_75298(float arg1) {
      this.U.method_75298(arg1);
      return this;
   }
}

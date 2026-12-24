package com.larpclient;

import net.minecraft.class_10055;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_5599;
import net.minecraft.class_5602;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_7920;
import org.joml.Quaternionf;

public final class RenderPassHelper {
   private class_591 x;
   private class_591 q;
   private int D = -1;

   public void SAsVoid() {
      this.x = this.q = null;
      this.D = -1;
   }

   public void sAsVoid() {
      if (this.D != BloomQuality.J || this.x == null) {
         class_5599 class_5599 = class_310.method_1551().method_31974();
         this.x = new class_591(class_5599.method_32072(class_5602.field_27577), false);
         this.q = new class_591(class_5599.method_32072(class_5602.field_27581), true);
         this.D = BloomQuality.J;
      }
   }

   public void MAsVoid(class_10055 arg1, KillEffectStyle arg2, KillEffectStyle.Type_x[] arg3, class_243 arg4, class_4587 arg5, EffectDrawBuffers arg6, int arg7, boolean arg8) {
      if (this.D == BloomQuality.J && this.x != null) {
         int i = arg1.field_53520.comp_1629() == class_7920.field_41122 ? 1 : 0;
         class_591 class_591 = i != 0 ? this.q : this.x;

         for (class_630 class_630 : class_591.method_63512().method_32088()) {
            class_630.method_41923();
            class_630.field_3665 = true;
         }

         class_591.field_3394.field_3665 = arg1.field_53543;
         class_591.field_3483.field_3665 = arg1.field_53544;
         class_591.field_3484.field_3665 = arg1.field_53530;
         class_591.field_3486.field_3665 = arg1.field_53531;
         class_591.field_3482.field_3665 = arg1.field_53545;
         class_591.field_3479.field_3665 = arg1.field_53546;
         class_630[] aclass_630 = new class_630[]{
            class_591.field_3398, class_591.field_3391, class_591.field_3401, class_591.field_27433, class_591.field_3392, class_591.field_3397
         };

         for (int j = 0; j < arg3.length; j++) {
            KillEffectStyle.Type_x az$type_x = arg3[j];
            if (!(az$type_x.alpha() <= 0.001) && !(az$type_x.scale() <= 0.001) && !(az$type_x.dissolve() >= 1.0)) {
               arg5.method_22903();

               try {
                  EAsVoid(arg5, az$type_x, arg2.M, j, i != 0, arg4);
                  CosmeticSubmissionHandler.TAsVoid(
                     aclass_630[j], arg5, arg6, arg1.field_53520.comp_1626().comp_3627(), arg7, az$type_x.alpha(), az$type_x.dissolve(), arg8
                  );
               } finally {
                  arg5.method_22909();
               }
            }
         }
      }
   }

   public static void EAsVoid(class_4587 arg0, KillEffectStyle.Type_x arg1, double arg2, int arg4, boolean arg5, class_243 arg6) {
      arg0.method_22904(
         arg1.position().field_1352 - arg6.field_1352, arg1.position().field_1351 - arg6.field_1351, arg1.position().field_1350 - arg6.field_1350
      );
      if (arg1.orientation() != null) {
         arg0.method_22907(arg1.orientation());
      } else {
         arg0.method_22907(new Quaternionf().rotateY((float)(3.141592653589793 - arg2)).rotateXYZ((float)arg1.rx(), (float)arg1.ry(), (float)arg1.rz()));
      }

      float f = (float)(0.9375 * arg1.scale());
      if (arg1.stretch() == null) {
         arg0.method_22905(-f, -f, f);
      } else {
         arg0.method_22905((float)(-f * arg1.stretch().field_1352), (float)(-f * arg1.stretch().field_1351), (float)(f * arg1.stretch().field_1350));
      }

      arg0.method_22904(-KillEffectStyle.mAsDouble(arg4, arg5) / 16.0, -KillEffectStyle.A[arg4][1] / 16.0, 0.0);
   }
}

package com.larpclient;

import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_3883;
import net.minecraft.class_3887;
import net.minecraft.class_4587;
import net.minecraft.class_591;
import net.minecraft.class_922;

public final class PlayerCosmeticsFeature extends class_3887<class_10055, class_591> {
   public PlayerCosmeticsFeature(class_3883<class_10055, class_591> arg1) {
      super(arg1);
   }

   @Override
   public void method_4199(class_4587 arg1, class_11659 arg2, int arg3, class_10055 arg4, float arg5, float arg6) {
      KorbloxData la = ((KorbloxRenderAccess)arg4).lunex$korblox();
      if (la != null && !arg4.field_53333 && !arg4.field_53542) {
         int i = class_922.method_23622(arg4, 0.0F);
         class_591 class_591 = (class_591)this.method_17165();
         if (la.right()) {
            KorbloxLegRenderer.JAsVoid(arg1, arg2, class_591.field_3392, la, arg3, i, false);
         }

         if (la.left()) {
            KorbloxLegRenderer.JAsVoid(arg1, arg2, class_591.field_3397, la, arg3, i, true);
         }
      }
   }
}

package com.larpclient;

import java.util.ArrayList;
import net.minecraft.class_1041;
import net.minecraft.class_1268;
import net.minecraft.class_310;

public final class HandChamsOutline {
   private static final ChamsOutlineEffect d = new ChamsOutlineEffect("ViewModel outline");
   private static class_1268 j;
   private static class_1268 o;
   private static boolean C;

   public static void gAsVoid(class_1268 arg0, class_1268 arg1) {
      j = arg0;
      o = arg1;
   }

   private static boolean nAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return ViewModelCameraData.nAsBoolean() && class_310.field_1690.method_31044().method_31034() && !class_310.field_1690.field_1842;
   }

   public static boolean FAsBoolean() {
      if (!nAsBoolean()) {
         eAsVoid();
         return false;
      } else {
         C = true;
         return d.HAsBoolean();
      }
   }

   public static void qAsVoid() {
      if (!nAsBoolean()) {
         eAsVoid();
      } else {
         class_1041 class_1041 = class_310.method_1551().method_22683();
         double d0 = (double)class_1041.method_4489() / Math.max(1, class_1041.method_4486());
         float f = (float)Math.max(2.0, d0);
         int i = (int)Math.ceil(f * 2.0F) + 2;
         ArrayList arraylist = new ArrayList(2);

         for (class_1268 class_1268 : class_1268.values()) {
            ViewModelCameraData.Type_w li$type_w = ViewModelCameraData.YAsLi_Type_w(class_1268);
            if (li$type_w != null) {
               int j = class_1268 == HandChamsOutline.j ? ColorMath.XAsInt(ShaderOverlayStyle.w, 0.95) : (class_1268 == o ? -922746881 : 1627389951);
               arraylist.add(
                  new ChamsOutlineEffect.Type_k(
                     (int)Math.floor(li$type_w.x() * d0) - i,
                     (int)Math.floor(li$type_w.y() * d0) - i,
                     (int)Math.ceil(li$type_w.width() * d0) + i * 2,
                     (int)Math.ceil(li$type_w.height() * d0) + i * 2,
                     new OutlineRenderParams.Type_e(j, j, f, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, false)
                  )
               );
            }
         }

         d.tAsVoid(arraylist);
      }
   }

   public static void eAsVoid() {
      if (C) {
         C = false;
         o = null;
         j = null;
         d.close();
      }
   }

   private HandChamsOutline() {
   }
}

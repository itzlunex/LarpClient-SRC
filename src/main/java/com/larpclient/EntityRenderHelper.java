package com.larpclient;

import com.larpclient.module.HeadlessKorblox;
import net.minecraft.class_10034;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_1799;
import net.minecraft.class_591;

public final class EntityRenderHelper {
   private EntityRenderHelper() {
   }

   public static void RAsVoid(class_11890 arg0, class_10055 arg1) {
      KorbloxRenderAccess mc = (KorbloxRenderAccess)arg1;
      mc.lunex$roblox(0, null);
      HeadlessKorblox headlesskorblox = HeadlessKorblox.lAsHeadlessKorblox();
      int i = headlesskorblox == null ? 0 : headlesskorblox.MAsInt(arg0);
      KorbloxData la = headlesskorblox == null ? null : headlesskorblox.kAsLa(arg0);
      if (la != null && !KorbloxLegRenderer.DAsBoolean()) {
         la = null;
      }

      mc.lunex$roblox(i, la);
      if (i == 2) {
         PAsVoid(arg1);
      }
   }

   public static void PAsVoid(class_10034 arg0) {
      arg0.field_55309 = class_1799.field_8037;
      arg0.field_53467.method_65605();
      arg0.field_55315 = null;
      arg0.field_55316 = null;
   }

   public static boolean gAsBoolean(class_591 arg0, boolean arg1, int arg2, KorbloxData arg3) {
      int i = arg1 && arg2 != 0 && arg0.field_3398.field_3665 ? 1 : 0;
      if (i != 0) {
         arg0.field_3398.field_3665 = false;
      }

      if (arg3 != null) {
         if (arg3.right()) {
            arg0.field_3392.field_3665 = false;
         }

         if (arg3.left()) {
            arg0.field_3397.field_3665 = false;
         }
      }

      return i != 0;
   }

   public static void OAsVoid(class_10055 arg0) {
      ((KorbloxRenderAccess)arg0).lunex$roblox(0, null);
   }
}

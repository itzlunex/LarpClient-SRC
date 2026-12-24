package com.larpclient;

import com.larpclient.module.HandChams;
import net.minecraft.class_310;

public final class HandChamsHelper {
   private static final ChamsOutlineEffect f = new ChamsOutlineEffect("HandChams");
   private static OutlineRenderParams.Type_e Z;
   private static Object o;
   private static Object w;

   public static boolean rAsBoolean() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      HandChams handchams = HandChams.eAsHandChams();
      return handchams != null
         && handchams.isRuntimeActive()
         && class_310.field_1687 != null
         && class_310.field_1724 != null
         && class_310.field_1690.method_31044().method_31034()
         && !class_310.field_1690.field_1842
         && !class_310.field_1724.method_6113()
         && !class_310.field_1724.method_7325();
   }

   public static boolean xAsBoolean() {
      if (!rAsBoolean()) {
         lAsVoid();
         return false;
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (o != class_310.field_1687 || w != class_310.field_1724) {
            lAsVoid();
         }

         o = class_310.field_1687;
         w = class_310.field_1724;
         Z = HandChams.eAsHandChams().t.NAsBp_Type_e(false);
         if (f.HAsBoolean()) {
            return true;
         } else {
            Z = null;
            return false;
         }
      }
   }

   public static void kAsVoid() {
      if (Z != null) {
         if (rAsBoolean() && o == class_310.method_1551().field_1687 && w == class_310.method_1551().field_1724) {
            OutlineRenderParams.Type_e bp$type_e = Z;
            Z = null;
            f.oAsVoid(bp$type_e);
         } else {
            lAsVoid();
         }
      }
   }

   public static void yAsVoid() {
      if (!rAsBoolean() || o != null && (o != class_310.method_1551().field_1687 || w != class_310.method_1551().field_1724)) {
         lAsVoid();
      }
   }

   public static void lAsVoid() {
      Z = null;
      w = null;
      o = null;
      f.close();
   }

   private HandChamsHelper() {
   }
}

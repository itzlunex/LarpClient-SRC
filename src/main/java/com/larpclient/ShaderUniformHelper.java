package com.larpclient;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class ShaderUniformHelper {
   public static ShaderUniformHelper.Type_l AAsLq_Type_l(class_638 arg0, class_243 arg1, class_243 arg2) {
      if (arg0 != null
         && !(arg1.method_1025(arg2) > 64.0)
         && arg0.method_22340(class_2338.method_49638(arg1))
         && arg0.method_22340(class_2338.method_49638(arg2))) {
         class_3965 class_3965 = arg0.method_17742(new class_3959(arg1, arg2, class_3960.field_17558, class_242.field_1348, class_3726.method_16194()));
         if (class_3965.method_17783() == class_240.field_1332 && !class_3965.method_17781()) {
            class_2350 class_2350 = class_3965.method_17780();
            return new ShaderUniformHelper.Type_l(class_3965.method_17784(), new class_243(class_2350.method_10148(), class_2350.method_10164(), class_2350.method_10165()));
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private ShaderUniformHelper() {
   }

   @FunctionalInterface
   public interface Type_a {
      ShaderUniformHelper.Type_l HAsLq_Type_l(class_243 arg1, class_243 arg2);
   }

   public record Type_l(class_243 point, class_243 normal) {
   }
}

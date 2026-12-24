package com.larpclient;

import net.minecraft.class_2596;
import net.minecraft.class_2797;
import net.minecraft.class_7472;
import net.minecraft.class_9449;

public final class AccountCacheHelper {
   private AccountCacheHelper() {
   }

   public static String iAsString(class_2596<?> arg0) {
      String s = switch (arg0) {
         case class_7472 class_7472 -> class_7472.comp_808();
         case class_9449 class_9449 -> class_9449.comp_2532();
         case class_2797 class_2797 -> class_2797.comp_945().strip().startsWith("/") ? class_2797.comp_945() : null;
         default -> null;
      };
      return GuiLayoutHelper.xAsBoolean(s) ? s : null;
   }
}

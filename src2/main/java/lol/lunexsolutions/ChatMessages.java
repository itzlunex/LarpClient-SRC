package lol.lunexsolutions;

import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class ChatMessages {
   private ChatMessages() {
   }

   public static void RAsVoid(class_2561 arg0, boolean arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null) {
         if (arg1) {
            class_310.field_1705.method_1758(arg0, false);
         } else {
            class_310.method_44714().method_44736(arg0, false);
         }
      }
   }
}

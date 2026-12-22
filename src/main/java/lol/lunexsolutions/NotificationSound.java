package lol.lunexsolutions;

import net.minecraft.class_1109;
import net.minecraft.class_1113;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3419;
import net.minecraft.class_1113.class_1114;
import net.minecraft.class_1140.class_11518;

public final class NotificationSound {
   private static final class_2960 N = class_2960.method_60655("lunexsolutions", "notification");
   private static boolean A;

   private NotificationSound() {
   }

   public static class_1109 WAsPositionedSoundInstance() {
      return new class_1109(N, class_3419.field_15250, 1.0F, 1.0F, class_1113.method_43221(), false, 0, class_1114.field_5478, 0.0, 0.0, 0.0, true);
   }

   public static void XVoidOps() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310 != null) {
         if (!class_310.method_18854()) {
            class_310.execute(NotificationSound::XVoidOps);
         } else if (!(class_310.field_1690.method_71978(class_3419.field_15250) <= 0.0F)) {
            try {
               class_11518 class_11518 = class_310.method_1483().method_4873(WAsPositionedSoundInstance());
               if (!A) {
                  A = true;
                  ClientLog.GenericVoidOps("ESP", "Notification sound uses Minecraft Master volume; playback={}", class_11518);
               }
            } catch (RuntimeException runtimeexception) {
               ClientLog.hAsVoid("ESP", "Notification playback failed; alerts remain available, reload resources to retry", runtimeexception);
            }
         }
      }
   }
}

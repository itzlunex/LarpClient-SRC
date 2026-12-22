package lol.lunexsolutions;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_638;

public final class ItemEntityPickup {
   private static Object t;
   private static final Map<class_2338, Long> X = new HashMap<>();

   private static void yAsVoid() {
      class_638 class_638 = class_310.method_1551().field_1687;
      if (class_638 != t) {
         t = class_638;
         X.clear();
      }

      long i = System.currentTimeMillis();
      X.values().removeIf(arg2 -> arg2 < i);
   }

   public static void xAsVoid(class_2338 arg0) {
      yAsVoid();
      X.put(arg0.method_10062(), System.currentTimeMillis() + 10000L);
   }

   public static void RAsVoid() {
      yAsVoid();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1687 != null && !X.isEmpty()) {
         for (class_1297 class_1297 : class_310.field_1687.method_18112()) {
            if (class_1297 instanceof class_1542 class_1542) {
               tAsVoid(class_1542);
            }
         }
      }
   }

   public static void tAsVoid(class_1542 arg0) {
      yAsVoid();
      if (arg0 != null && FakeSpawnerController.ZAsMa().LAsNa(arg0.method_6983().method_7909()) != null) {
         for (class_2338 class_2338 : X.keySet()) {
            if (arg0.method_5649(class_2338.method_10263() + 0.5, class_2338.method_10264() + 0.5, class_2338.method_10260() + 0.5) < 4.0) {
               Sha256Digest.RAsVoid(arg0.method_6983(), true);
               return;
            }
         }
      }
   }
}

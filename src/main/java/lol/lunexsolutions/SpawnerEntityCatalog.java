package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.class_10712;
import net.minecraft.class_1299;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_9296;
import net.minecraft.class_9334;

public enum SpawnerEntityCatalog {
   SKELETON("Skeleton", class_1299.field_6137, class_1802.field_8606, class_1802.field_8107, null),
   IRON_GOLEM("Iron Golem", class_1299.field_6147, class_1802.field_8620, class_1802.field_8162, "MHF_Golem"),
   PIGLIN("Zombified Piglin", class_1299.field_6050, class_1802.field_8511, class_1802.field_8397, "MHF_PigZombie");

   public final String g;
   public final class_1299<?> w;
   public final class_1792 a;
   public final class_1792 o;
   private final String N;
   private class_9296 h;

   private SpawnerEntityCatalog(String arg3, class_1299<?> arg4, class_1792 arg5, class_1792 arg6, String arg7) {
      this.g = arg3;
      this.w = arg4;
      this.a = arg5;
      this.o = arg6;
      this.N = arg7;
   }

   public class_1799 AAsItemStack() {
      class_1799 class_1799 = new class_1799(this.N == null ? class_1802.field_8398 : class_1802.field_8575);
      if (this.N != null) {
         if (this.h == null) {
            JsonObject jsonobject = new JsonObject();
            jsonobject.addProperty("name", this.N);
            this.h = (class_9296)class_9296.field_49359.parse(JsonOps.INSTANCE, jsonobject).getOrThrow();
         }

         class_1799.method_57379(class_9334.field_49617, this.h);
         class_1799.method_57379(class_9334.field_56400, class_10712.field_56318.method_67215(class_9334.field_49617, true));
      }

      return class_1799;
   }

   public static boolean oAsBoolean(class_1792 arg0) {
      for (SpawnerEntityCatalog spawnerentitycatalog : values()) {
         if (arg0 == spawnerentitycatalog.a || arg0 != class_1802.field_8162 && arg0 == spawnerentitycatalog.o) {
            return true;
         }
      }

      return false;
   }
}

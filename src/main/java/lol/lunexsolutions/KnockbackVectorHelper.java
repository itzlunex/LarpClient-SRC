package lol.lunexsolutions;

import lol.lunexsolutions.module.AntiKnockback;
import lol.lunexsolutions.module.ModuleManager;
import net.minecraft.class_243;

public final class KnockbackVectorHelper {
   public static class_243 bAsVec3d(class_243 arg0, double arg1, double arg3) {
      return new class_243(arg0.field_1352 * arg1, arg0.field_1351 * arg3, arg0.field_1350 * arg1);
   }

   public static class_243 eAsVec3d(class_243 arg0, boolean arg1) {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      if (lunexsolutions != null && lunexsolutions.mAsF() != null) {
         ModuleManager modulemanager = lunexsolutions.mAsF();
         AntiKnockback antiknockback = modulemanager.EAsModule(AntiKnockback.class);
         return antiknockback != null && antiknockback.isRuntimeActive() ? bAsVec3d(arg0, antiknockback.DoubleFormatter(), antiknockback.nAsDouble()) : arg0;
      } else {
         return arg0;
      }
   }

   private KnockbackVectorHelper() {
   }
}

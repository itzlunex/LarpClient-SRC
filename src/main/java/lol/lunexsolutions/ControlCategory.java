package lol.lunexsolutions;

import lol.lunexsolutions.module.Aura;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_3966;

public final class ControlCategory {
   public static class_1309 CAsLivingEntity(String arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_1309 class_1309 = null;
      if (arg0.equals("Auto") || arg0.equals("Aura")) {
         Aura aura = Aura.fAsAura();
         if (aura != null) {
            class_1309 = aura.hAsLivingEntity();
         }
      }

      if (class_1309 == null && (arg0.equals("Auto") || arg0.equals("Combat"))) {
         class_1309 = SharedRenderEffects.HAsLivingEntity();
      }

      if (class_1309 == null
         && (arg0.equals("Auto") || arg0.equals("Crosshair"))
         && class_310.field_1765 instanceof class_3966 class_3966
         && class_3966.method_17782() instanceof class_1309 class_1309x) {
         class_1309 = class_1309x;
      }

      return class_1309 != null
            && class_1309.method_5805()
            && class_1309.method_73183() == class_310.field_1687
            && class_310.field_1724 != null
            && class_1309.method_5858(class_310.field_1724) < 4096.0
         ? class_1309
         : null;
   }
}

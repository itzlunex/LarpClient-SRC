package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_243;

public class ElytraFly extends Module {
   private final NumberSetting a = this.addSetting(new NumberSetting("Speed", "Target flight speed", 1.5, 0.5, 5.0, 0.1));
   private final ModeSetting u = this.addSetting(new ModeSetting("Mode", "Bounded elytra assistance", "Boost", "Boost", "Glide", "Control"));

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   public ElytraFly() {
      super("ElytraFly", "Control elytra speed and flight", Category.MOVEMENT, -1);
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(459) == 1560738716
         && this.isInGame()
         && RecoveredRuntimeOperations.m4(mc.field_1724.method_6128(), 0, 1018257246) == 0
         && RecoveredRuntimeOperations.m4(r6.VAsBoolean(), 0, 1727746851) != 0) {
         class_243 class_243 = mc.field_1724.method_18798();
         class_243 class_243x = mc.field_1724.method_5720().method_1021(this.a.getValue());
         if (RecoveredRuntimeOperations.m4(this.u.pAsBoolean("Glide"), 0, 862223855) == 0) {
            class_243 class_243xx = new class_243(class_243.field_1352, 0.0, class_243.field_1350);
            double d0;
            if (RecoveredRuntimeOperations.m4((d0 = class_243xx.method_1033() - this.a.getValue()) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 790580607) == 0) {
               class_243xx = class_243xx.method_1029().method_1021(this.a.getValue());
            }

            class_243x = new class_243(class_243xx.field_1352, Math.max(class_243.field_1351, -0.02), class_243xx.field_1350);
         }

         mc.field_1724.method_18799(r6.PAsVec3d(class_243, class_243x, this.u.pAsBoolean("Boost") ? 0.04 : 0.08));
      }
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_243;

public class EntitySpeed extends Module {
   private final NumberSetting J = this.addSetting(new NumberSetting("Speed", "Entity speed multiplier", 2.0, 1.0, 5.0, 0.1));

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   public EntitySpeed() {
      super("EntitySpeed", "Ride entities faster", Category.MOVEMENT, -1);
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(429) == 2037255050 && this.isInGame() && r6.VAsBoolean() && mc.field_1724.method_5765()) {
         class_1297 class_1297 = mc.field_1724.method_5854();
         if (class_1297 != null) {
            float f = mc.field_1724.method_36454();
            double d0 = Math.toRadians(f);
            double d1 = 0.0;
            double d2 = 0.0;
            if (RecoveredRuntimeOperations.m4(mc.field_1690.field_1894.method_1434(), 0, 1770747603) == 0) {
               d1++;
            }

            if (RecoveredRuntimeOperations.m4(mc.field_1690.field_1881.method_1434(), 0, 916031404) == 0) {
               d1--;
            }

            if (mc.field_1690.field_1913.method_1434()) {
               d2++;
            }

            if (mc.field_1690.field_1849.method_1434()) {
               d2--;
            }

            double d3;
            if (RecoveredRuntimeOperations.m4((d3 = d1 - 0.0) == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1), 0, 1161269048) != 0 || d2 != 0.0) {
               double d4 = this.J.getValue() * 0.3;
               double d5 = -Math.sin(d0) * d1 + Math.cos(d0) * d2;
               double d6 = Math.cos(d0) * d1 + Math.sin(d0) * d2;
               double d7 = Math.sqrt(d5 * d5 + d6 * d6);
               double d8;
               if (RecoveredRuntimeOperations.m4((d8 = d7 - 0.0) == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1), 0, 1268006009) == 0) {
                  d5 = d5 / d7 * d4;
                  d6 = d6 / d7 * d4;
               }

               class_243 class_243 = class_1297.method_18798();
               class_1297.method_18800(d5, class_243.field_1351, d6);
            }
         }
      }
   }
}

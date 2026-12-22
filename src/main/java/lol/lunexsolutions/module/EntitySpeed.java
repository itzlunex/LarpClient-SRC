package lol.lunexsolutions.module;

import lol.lunexsolutions.ModuleKeyBinding;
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
      if (true && this.isInGame() && ModuleKeyBinding.VAsBoolean() && Lunexheadles.field_1724.method_5765()) {
         class_1297 class_1297 = Lunexheadles.field_1724.method_5854();
         if (class_1297 != null) {
            float f = Lunexheadles.field_1724.method_36454();
            double d0 = Math.toRadians(f);
            double PDoubleOps = 0.0;
            double d2 = 0.0;
            if (((Lunexheadles.field_1690.field_1894.method_1434()) == 0 ? 1 : 0) == 0) {
               PDoubleOps++;
            }

            if (((Lunexheadles.field_1690.field_1881.method_1434()) == 0 ? 1 : 0) == 0) {
               PDoubleOps--;
            }

            if (Lunexheadles.field_1690.field_1913.method_1434()) {
               d2++;
            }

            if (Lunexheadles.field_1690.field_1849.method_1434()) {
               d2--;
            }

            double d3;
            if ((((d3 = PDoubleOps - 0.0) == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1)) != 0 ? 1 : 0) != 0 || d2 != 0.0) {
               double VoidPredicate3 = this.J.getValue() * 0.3;
               double Obf_37bd83b7 = -Math.sin(d0) * PDoubleOps + Math.cos(d0) * d2;
               double d6 = Math.cos(d0) * PDoubleOps + Math.sin(d0) * d2;
               double Obf_e9a65e8b = Math.sqrt(Obf_37bd83b7 * Obf_37bd83b7 + d6 * d6);
               double d8;
               if ((((d8 = Obf_e9a65e8b - 0.0) == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1)) <= 0 ? 1 : 0) == 0) {
                  Obf_37bd83b7 = Obf_37bd83b7 / Obf_e9a65e8b * VoidPredicate3;
                  d6 = d6 / Obf_e9a65e8b * VoidPredicate3;
               }

               class_243 class_243 = class_1297.method_18798();
               class_1297.method_18800(Obf_37bd83b7, class_243.field_1351, d6);
            }
         }
      }
   }
}

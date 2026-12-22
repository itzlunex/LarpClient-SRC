package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_310;
import net.minecraft.class_5134;
import net.minecraft.class_7924;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_6880.class_6883;

public final class CrystalOptimizer extends Module {
   private static CrystalOptimizer v;
   private String x = "Ready";
   private boolean s;

   public CrystalOptimizer() {
      super("Crystal Optimizer", "Crystals you break disappear AtEStateHelper once client-side for faster placement", Category.COMBAT, -1);
      v = this;
   }

   public static boolean lAsBoolean(double arg0, int arg2) {
      return arg0 > 0.0 || arg2 > 0;
   }

   public static void PlayerActionHandler(class_1657 arg0, class_1297 arg1) {
      if (v != null && FontPreset.isEnabled() && true) {
         CrystalOptimizer crystaloptimizer = v;
         if (crystaloptimizer != null && crystaloptimizer.isRuntimeActive() && arg1 instanceof class_1511 class_1511) {
            class_310 class_310 = getMc();
            if (arg0 == class_310.field_1724
               && class_310.field_1687 != null
               && class_310.field_1761 != null
               && !class_310.field_1761.method_2928()
               && class_1511.method_73183() == class_310.field_1687
               && !class_1511.method_31481()
               && !class_1511.method_5655()) {
               class_1799 class_1799 = arg0.method_59958();
               int i = class_310.field_1687
                  .method_30349()
                  .method_30530(class_7924.field_41265)
                  .method_46746(class_1893.field_9118)
                  .map(var1x -> class_1890.method_8225(var1x, class_1799))
                  .orElse(0);
               if (!lAsBoolean(arg0.method_45325(class_5134.field_23721), i)) {
                  crystaloptimizer.x = "Your hit deals no damage";
               } else {
                  class_310.field_1687.method_2945(class_1511.method_5628(), class_5529.field_26998);
                  crystaloptimizer.x = "Ready";
                  if (!crystaloptimizer.s) {
                     ClientLog.XVoidOps("CrystalOptimizer", "First crystal {} removed locally after the attack packet", class_1511.method_5628());
                     crystaloptimizer.s = true;
                  }
               }
            }
         }
      }
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? this.x : "";
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.x = "Ready";
         this.s = false;
         ClientLog.GenericVoidOps("CrystalOptimizer", "Enabled; crystals you break are removed client-side after the native attack");
      }
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.d4;
import lol.lunexsolutions.o9;
import net.minecraft.class_1799;
import net.minecraft.class_4174;
import net.minecraft.class_9334;

public class AutoEat extends Module {
   private final NumberSetting T = this.addSetting(new NumberSetting("Hunger", "Eat below this hunger", 14.0, 1.0, 20.0, 1.0));

   public AutoEat() {
      super("AutoEat", "Automatically eat food", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(439) == 1602782380) {
         double d0;
         if (this.isInGame()
            && RecoveredRuntimeOperations.m4(
                  (d0 = mc.field_1724.method_7344().method_7586() - this.T.getValue()) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 516690536
               )
               != 0) {
            int i = -1;
            int j = 0;

            for (int k = 0; k < 9; k++) {
               class_1799 class_1799 = mc.field_1724.method_31548().method_5438(k);
               class_4174 class_4174 = (class_4174)class_1799.method_58694(class_9334.field_50075);
               if (!class_1799.method_7960() && class_4174 != null && class_4174.comp_2491() > j) {
                  j = class_4174.comp_2491();
                  i = k;
               }
            }

            o9.cAsVoid(d4.Type_q.FOOD, i, arg0 -> arg0.method_58694(class_9334.field_50075) != null);
         } else {
            this.onDisable();
         }
      }
   }

   @Override
   public void onDisable() {
      o9.cAsVoid(d4.Type_q.FOOD);
   }
}

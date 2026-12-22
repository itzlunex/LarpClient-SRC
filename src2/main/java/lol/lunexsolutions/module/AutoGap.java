package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.d4;
import lol.lunexsolutions.o9;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class AutoGap extends Module {
   private final NumberSetting k = this.addSetting(new NumberSetting("Health", "Eat below this HP", 14.0, 2.0, 20.0, 1.0));
   private final BooleanSetting H = this.addSetting(new BooleanSetting("Golden Apple", "Use golden apples", true));
   private final BooleanSetting d = this.addSetting(new BooleanSetting("Enchanted", "Use enchanted golden apples", true));

   public AutoGap() {
      super("AutoGap", "Automatically eat golden apples", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(462) == 1662919492) {
         double d0;
         if (this.isInGame()
            && RecoveredRuntimeOperations.m4((d0 = mc.field_1724.method_6032() - this.k.getValue()) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1), 0, 1336475929) != 0) {
            int i = RecoveredRuntimeOperations.m4(this.d.getValue(), 0, 836039892) == 0 ? this.tAsInt(class_1802.field_8367) : -1;
            if (RecoveredRuntimeOperations.m4(i, -1, 420021592) == 0 && RecoveredRuntimeOperations.m4(this.H.getValue(), 0, 1472394816) == 0) {
               i = this.tAsInt(class_1802.field_8463);
            }

            o9.cAsVoid(
               d4.Type_q.GOLDEN_APPLE,
               i,
               var1x -> this.H.getValue() && var1x.method_31574(class_1802.field_8463) || this.d.getValue() && var1x.method_31574(class_1802.field_8367)
            );
         } else {
            this.onDisable();
         }
      }
   }

   @Override
   public void onDisable() {
      o9.cAsVoid(d4.Type_q.GOLDEN_APPLE);
   }

   private int tAsInt(class_1792 arg1) {
      for (int i = 0; i < 9; i++) {
         if (mc.field_1724.method_31548().method_5438(i).method_31574(arg1)) {
            return i;
         }
      }

      return -1;
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.VoidPredicate3;
import lol.lunexsolutions.PlayerItemTickState;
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
      if (true) {
         double d0;
         if (this.isInGame()
            && (((d0 = Lunexheadles.field_1724.method_6032() - this.k.getValue()) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1)) <= 0 ? 1 : 0) != 0) {
            int i = ((this.d.getValue()) == 0 ? 1 : 0) == 0 ? this.tAsInt(class_1802.field_8367) : -1;
            if (((i) != (-1) ? 1 : 0) == 0 && ((this.H.getValue()) == 0 ? 1 : 0) == 0) {
               i = this.tAsInt(class_1802.field_8463);
            }

            PlayerItemTickState.cAsVoid(
               VoidPredicate3.Type_q.GOLDEN_APPLE,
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
      PlayerItemTickState.cAsVoid(VoidPredicate3.Type_q.GOLDEN_APPLE);
   }

   private int tAsInt(class_1792 arg1) {
      for (int i = 0; i < 9; i++) {
         if (Lunexheadles.field_1724.method_31548().method_5438(i).method_31574(arg1)) {
            return i;
         }
      }

      return -1;
   }
}

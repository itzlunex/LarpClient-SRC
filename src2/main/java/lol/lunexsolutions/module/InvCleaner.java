package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class InvCleaner extends Module {
   private final BooleanSetting E = this.addSetting(new BooleanSetting("Dirt", "Drop dirt blocks", true));
   private final BooleanSetting S = this.addSetting(new BooleanSetting("Cobble", "Drop cobblestone", true));
   private final BooleanSetting G = this.addSetting(new BooleanSetting("Gravel", "Drop gravel", true));
   private final BooleanSetting c = this.addSetting(new BooleanSetting("Seeds", "Drop seeds", true));
   private final BooleanSetting I = this.addSetting(new BooleanSetting("Rotten Flesh", "Drop rotten flesh", true));
   private int C = 0;

   public InvCleaner() {
      super("InvCleaner", "Automatically drop junk items", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(471) == 1513503925 && this.isInGame() && mc.field_1755 == null) {
         if (RecoveredRuntimeOperations.m4(this.C, 0, 1425237774) == 0) {
            this.C = RecoveredRuntimeOperations.m4(this.C, 1, 1061294274);
         } else {
            for (int i = 0; i < 36; i++) {
               class_1799 class_1799 = mc.field_1724.method_31548().method_5438(i);
               if (!class_1799.method_7960() && this.OAsBoolean(class_1799)) {
                  int j = i < 9 ? i + 36 : i;
                  mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, j, 1, class_1713.field_7795, mc.field_1724);
                  this.C = 3;
                  return;
               }
            }
         }
      }
   }

   private boolean OAsBoolean(class_1799 arg1) {
      class_1792 class_1792 = arg1.method_7909();
      if (!this.E.getValue() || class_1792 != class_1802.field_8831 && class_1792 != class_1802.field_8460) {
         if (this.S.getValue() && class_1792 == class_1802.field_20412) {
            return true;
         } else if (!this.G.getValue() || class_1792 != class_1802.field_8110 && class_1792 != class_1802.field_8145) {
            return !this.c.getValue()
                  || class_1792 != class_1802.field_8317
                     && class_1792 != class_1802.field_8309
                     && class_1792 != class_1802.field_46250
                     && class_1792 != class_1802.field_46249
               ? this.I.getValue() && class_1792 == class_1802.field_8511
               : true;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }
}

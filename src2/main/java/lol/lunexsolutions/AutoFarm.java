package lol.lunexsolutions;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.NumberSetting;
import net.minecraft.class_2302;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;

public final class AutoFarm extends nd {
   private final BooleanSetting Q = this.QAsBooleanSetting("Legit", "Look at reachable crops and harvest through the real crosshair", false);
   private final NumberSetting k = this.HAsNumberSetting("Range", "Harvest radius measured from your eyes", 4.0, 1.0, 6.0, 1.0);

   public AutoFarm() {
      super("Auto Farm", "Harvest mature crops around you while walking through a farm");
   }

   private boolean sAsBoolean(class_2338 arg1) {
      if (!mc.field_1687.method_22340(arg1)) {
         return false;
      } else {
         class_2680 class_2680 = mc.field_1687.method_8320(arg1);
         return class_2680.method_26204() instanceof class_2302 class_2302 && class_2302.method_9825(class_2680);
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(511) == 665181192) {
         if (RecoveredRuntimeOperations.m4(this.fAsBoolean(), 0, 625116879) == 0) {
            MiningProgress.cAsVoid(this);
         } else {
            double d0 = Math.min(this.k.getValue(), mc.field_1724.method_55754());
            int i = (int)Math.ceil(d0);
            class_2338 class_2338 = mc.field_1724.method_24515();
            class_2338 class_2338x = null;
            double d1 = d0 * d0;

            for (class_2338 class_2338xx : class_2338.method_10097(
               class_2338.method_10069(
                  RecoveredRuntimeOperations.m4(i, 0, 897900024),
                  RecoveredRuntimeOperations.m4(i, 0, 1713696101),
                  RecoveredRuntimeOperations.m4(i, 0, 82923636)
               ),
               class_2338.method_10069(i, i, i)
            )) {
               if (this.sAsBoolean(class_2338xx)) {
                  double d2 = mc.field_1724.method_33571().method_1025(class_243.method_24953(class_2338xx));
                  if (!(d2 >= d1) && (!this.Q.getValue() || MiningProgress.PAsBlockHitResult(class_2338xx, d0) != null)) {
                     class_2338x = class_2338xx.method_10062();
                     d1 = d2;
                  }
               }
            }

            if (class_2338x == null) {
               MiningProgress.cAsVoid(this);
               this.SAsVoid("No mature crops in reach");
            } else {
               class_2338 class_2338xxx = class_2338x;
               MiningProgress.UAsBoolean(this, class_2338xxx, d0, this.Q.getValue(), 35.0F, false, () -> this.sAsBoolean(class_2338));
            }
         }
      }
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_1656;
import net.minecraft.class_243;
import net.minecraft.class_746;

public class Fly extends Module {
   private final NumberSetting g = this.addSetting(new NumberSetting("Speed", "Flight speed", 2.0, 0.5, 10.0, 0.1));
   private final ModeSetting i = this.addSetting(new ModeSetting("Mode", "Vanilla flight or gradual glide descent", "Vanilla", "Vanilla", "Glide"));
   private final NumberSetting m = this.addSetting(new NumberSetting("Glide Speed", "Target descent speed", 0.02, 0.0, 0.1, 0.005));
   private static Fly d;
   private class_746 J;
   private boolean c;
   private boolean C;
   private boolean S;
   private float R;
   private float T;

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   public Fly() {
      super("Fly", "Fly or glide slowly", Category.MOVEMENT, -1);
      d = this;
      this.m.visibleWhen(() -> this.i.pAsBoolean("Glide"));
   }

   public static Fly bAsFly() {
      return d;
   }

   public boolean vAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(457) == 562345808
         ? this.isRuntimeActive() && getMc().field_1724 != null && getMc().field_1724.method_5805()
         : false;
   }

   @Override
   public String getStatus() {
      if (!this.isEnabled()) {
         return "Vanilla flight or gradual glide descent";
      } else {
         return this.vAsBoolean() ? "Flight active" : "Waiting for player";
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(458) == 1512641075) {
         if (!this.isInGame() || !this.vAsBoolean() || RecoveredRuntimeOperations.m4(r6.VAsBoolean(), 0, 1582243006) == 0) {
            this.YAsVoid();
         } else if (this.i.pAsBoolean("Vanilla")) {
            class_1656 class_1656 = mc.field_1724.method_31549();
            if (this.J != mc.field_1724) {
               this.YAsVoid();
               this.J = mc.field_1724;
               this.S = class_1656.field_7478;
               this.c = class_1656.field_7479;
               this.R = class_1656.field_7481;
            }

            if (RecoveredRuntimeOperations.m4(class_1656.field_7479, this.C, 998721535) == 0) {
               this.c = class_1656.field_7479;
            }

            if (class_1656.field_7481 != this.T) {
               this.R = class_1656.field_7481;
            }

            if (RecoveredRuntimeOperations.m4(class_1656.field_7478, 0, 1411906367) == 0) {
               this.S = false;
            }

            int i = RecoveredRuntimeOperations.m4(class_1656.field_7479, 0, 1487863711) == 0 ? 1 : 0;
            class_1656.field_7478 = true;
            class_1656.field_7479 = this.C = true;
            class_1656.field_7481 = this.T = this.g.getValue().floatValue() * 0.05F;
            if (i != 0) {
               mc.field_1724.method_7355();
            }
         } else {
            this.YAsVoid();
            class_243 class_243 = mc.field_1724.method_18798();
            if (!mc.field_1724.method_24828() && class_243.field_1351 < 0.0 && !mc.field_1724.method_5799() && !mc.field_1724.method_5771()) {
               class_243 class_243x = r6.JAsVec3d().method_1021(this.g.getValue() * 0.15);
               class_243 class_243xx = r6.PAsVec3d(new class_243(class_243.field_1352, 0.0, class_243.field_1350), class_243x, 0.04);
               mc.field_1724
                  .method_18800(
                     class_243xx.field_1352,
                     Math.min(0.0, class_243.field_1351 + Math.min(0.08, -this.m.getValue() - class_243.field_1351)),
                     class_243xx.field_1350
                  );
            }
         }
      }
   }

   private void YAsVoid() {
      if (this.J != null) {
         class_1656 class_1656 = this.J.method_31549();
         boolean flag = class_1656.field_7479;
         if (class_1656.field_7478) {
            class_1656.field_7478 = this.S;
         }

         if (class_1656.field_7479 == this.C) {
            class_1656.field_7479 = class_1656.field_7478 && this.c;
         }

         if (class_1656.field_7481 == this.T) {
            class_1656.field_7481 = this.R;
         }

         if (flag != class_1656.field_7479 && this.J == getMc().field_1724 && this.J.method_5805()) {
            this.J.method_7355();
         }

         this.J = null;
      }
   }

   public void jAsVoid() {
      this.J = null;
   }

   @Override
   public void onDisable() {
      this.YAsVoid();
   }
}

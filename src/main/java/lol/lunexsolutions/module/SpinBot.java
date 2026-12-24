package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_437;

public final class SpinBot extends Module {
   private static SpinBot H;
   private final NumberSetting E = this.addSetting(new NumberSetting("Speed", "Model spin speed in degrees per second", 360.0, 15.0, 1440.0, 15.0));
   private final ModeSetting M = this.addSetting(new ModeSetting("Direction", "Model spin direction", "Clockwise", "Clockwise", "Counterclockwise"));
   private float u;
   private float B;

   public SpinBot() {
      super("Spin Bot", "Spin your player model on your screen only; real facing and movement are unchanged", Category.COMBAT, -1);
      H = this;
   }

   public static SpinBot GAsSpinBot() {
      return H;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(158) != 1561730283) {
         throw new AuthorizationChangedException();
      } else {
         getMc();
         this.u = this.B = mc.field_1724 == null ? 0.0F : mc.field_1724.field_6283;
         ClientLog.GAsVoid(this.getName(), "Enabled: client-side model spin at {} degrees/s, {}", this.E.getValue(), this.M.getValue());
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XAsVoid(this.getName(), "Disabled: native model facing restored");
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(159) == 1016810748) {
         this.B = this.u;
         this.u = class_3532.method_15393(
            this.u + this.E.getValue().floatValue() / 20.0F * (RecoveredRuntimeOperations.m4(this.M.pAsBoolean("Clockwise"), 0, 561727524) == 0 ? 1 : -1)
         );
      }
   }

   public float gAsFloat(float arg1, float arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(160) == 1647465073) {
         return this.mAsBoolean() ? class_3532.method_15393(class_3532.method_17821(arg2, this.B, this.u)) : arg1;
      } else {
         return arg1;
      }
   }

   public float gAsFloat(float arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(161) == 454557011) {
         return this.mAsBoolean() ? 0.0F : arg1;
      } else {
         return arg1;
      }
   }

   private boolean mAsBoolean() {
      if (!this.isRuntimeActive() || mc == null || mc.field_1724 == null) {
         return false;
      } else if (mc.field_1690 != null && !mc.field_1690.method_31044().method_31034()) {
         class_437 class_437 = mc.field_1755;
         return class_437 == null || class_437 instanceof class_408;
      } else {
         return false;
      }
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_243;

public final class AirStuck extends Module {
   private static AirStuck a;

   public AirStuck() {
      super("AirStuck", "Hold your position", Category.MOVEMENT, -1);
      a = this;
   }

   public static AirStuck zAsAirStuck() {
      return a;
   }

   public boolean wAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(117) == 329570240
         ? this.isRuntimeActive() && this.isInGame() && r6.VAsBoolean() && !mc.field_1724.method_5765()
         : false;
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.CONSTRAINT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(118) == 1239640262 && RecoveredRuntimeOperations.m4(this.wAsBoolean(), 0, 159000130) == 0) {
         mc.field_1724.method_18799(class_243.field_1353);
      }
   }

   @Override
   public String getStatus() {
      return this.wAsBoolean() ? "Holding" : "";
   }
}

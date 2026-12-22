package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.p5;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_1309;
import net.minecraft.class_310;

public final class NoJumpDelay extends Module {
   private static NoJumpDelay T;
   private final NumberSetting q = this.addSetting(
      new NumberSetting("Jump Cooldown", "Ticks before a held jump can rearm after a grounded jump", 0.0, 0.0, 10.0, 1.0)
   );

   public NoJumpDelay() {
      super("No Jump Delay", "Remove the delay between grounded jumps", Category.MOVEMENT, -1);
      T = this;
   }

   public static int VAsInt(int arg0) {
      return Math.clamp((long)arg0, 0, 10);
   }

   public static int vAsInt(class_1309 arg0, int arg1) {
      if (T != null && T.isEnabled() && RecoveredRuntimeOperations.m2(415) == 37158131) {
         NoJumpDelay nojumpdelay = T;
         if (nojumpdelay != null && nojumpdelay.isRuntimeActive()) {
            class_310 class_310 = getMc();
            if (arg0 == class_310.field_1724
               && class_310.field_1724 != null
               && r6.VAsBoolean()
               && p5.NAsP5_Type_u() == p5.Type_u.NONE
               && class_310.field_1755 == null
               && class_310.method_1569()
               && !arg0.method_5765()
               && !arg0.method_5799()
               && !arg0.method_5771()
               && !class_310.field_1724.method_31549().field_7479
               && !class_310.field_1724.method_6128()) {
               AirStuck airstuck = AirStuck.zAsAirStuck();
               ElytraMotion elytramotion = ElytraMotion.vAsElytraMotion();
               Fly fly = Fly.bAsFly();
               return (airstuck == null || !airstuck.wAsBoolean())
                     && (elytramotion == null || !elytramotion.ZAsBoolean())
                     && (fly == null || !fly.vAsBoolean())
                  ? VAsInt(nojumpdelay.q.getValue().intValue())
                  : arg1;
            } else {
               return arg1;
            }
         } else {
            return arg1;
         }
      } else {
         return arg1;
      }
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(416) != 1581788523) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.XAsVoid("NoJumpDelay", "Native grounded jump cooldown: {} ticks", this.q.getValue().intValue());
      }
   }

   @Override
   public String getStatus() {
      int i = this.q.getValue().intValue();
      return i == 0 ? "Ready immediately" : i + (i == 1 ? " tick cooldown" : " ticks cooldown");
   }
}

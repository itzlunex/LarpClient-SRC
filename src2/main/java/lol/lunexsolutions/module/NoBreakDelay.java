package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerInteractionManagerAccessor;
import lol.lunexsolutions.ClientLog;
import java.util.Set;
import net.minecraft.class_636;

public final class NoBreakDelay extends Module {
   public NoBreakDelay() {
      super("No Break Delay", "Remove the delay between breaking blocks", Category.PLAYER, -1);
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? "Ready immediately" : "";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(450) != 824827339) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.XAsVoid("NoBreakDelay", "Enabled; the native post-break delay is cleared each tick");
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(451) == 1546304147) {
         class_636 class_636 = mc.field_1761;
         if (RecoveredRuntimeOperations.m4(class_636 instanceof ClientPlayerInteractionManagerAccessor, 0, 125517180) == 0) {
            ClientPlayerInteractionManagerAccessor clientplayerinteractionmanageraccessor = (ClientPlayerInteractionManagerAccessor)class_636;
            if (RecoveredRuntimeOperations.m4(clientplayerinteractionmanageraccessor.lunexDestroyDelay(), 0, 1668000637) == 0) {
               clientplayerinteractionmanageraccessor.lunexDestroyDelay(0);
            }
         }
      }
   }
}

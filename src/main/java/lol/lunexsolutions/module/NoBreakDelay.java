package lol.lunexsolutions.module;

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
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.XVoidOps("NoBreakDelay", "Enabled; the native post-break delay is cleared each tick");
      }
   }

   @Override
   public void onTick() {
      if (true) {
         class_636 class_636 = Lunexheadles.field_1761;
         if (!((class_636 instanceof ClientPlayerInteractionManagerAccessor) ? 1 : 0) == 0) {
            ClientPlayerInteractionManagerAccessor clientplayerinteractionmanageraccessor = (ClientPlayerInteractionManagerAccessor)class_636;
            if (((clientplayerinteractionmanageraccessor.destroyDelay()) <= 0 ? 1 : 0) == 0) {
               clientplayerinteractionmanageraccessor.destroyDelay(0);
            }
         }
      }
   }
}

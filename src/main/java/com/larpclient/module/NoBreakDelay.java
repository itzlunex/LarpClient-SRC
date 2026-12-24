package com.larpclient.module;

import com.larpclient.mixin.ClientPlayerInteractionManagerAccessor;
import com.larpclient.ClientLog;
import java.util.Set;
import net.minecraft.class_636;

public final class NoBreakDelay extends Module {
   public NoBreakDelay() {
      super("No Break Delay", "Remove the delay between breaking blocks", Category.PLAYER, -1);
   }

   @Override
   public Set<ReachHelper> getNetworkImpacts() {
      return Set.of(ReachHelper.SERVER_STATE_MODIFYING);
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
         ClientLog.XAsVoid("NoBreakDelay", "Enabled; the native post-break delay is cleared each tick");
      }
   }

   @Override
   public void onTick() {
      if (true) {
         class_636 class_636 = mc.field_1761;
         if (((class_636 instanceof ClientPlayerInteractionManagerAccessor) ? 0 : 1) == 0) {
            ClientPlayerInteractionManagerAccessor clientplayerinteractionmanageraccessor = (ClientPlayerInteractionManagerAccessor)class_636;
            if (((clientplayerinteractionmanageraccessor.lunexDestroyDelay()) <= 0 ? 1 : 0) == 0) {
               clientplayerinteractionmanageraccessor.lunexDestroyDelay(0);
            }
         }
      }
   }
}

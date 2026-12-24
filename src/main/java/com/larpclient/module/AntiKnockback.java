package com.larpclient.module;

import java.util.Set;

public class AntiKnockback extends Module {
   private final NumberSetting g = this.addSetting(new NumberSetting("Horizontal", "Horizontal KB multiplier", 0.0, 0.0, 1.0, 0.05));
   private final NumberSetting h = this.addSetting(new NumberSetting("Vertical", "Vertical KB multiplier", 0.0, 0.0, 1.0, 0.05));

   @Override
   public Set<ReachHelper> getNetworkImpacts() {
      return Set.of(ReachHelper.SERVER_STATE_MODIFYING);
   }

   public AntiKnockback() {
      super("AntiKnockback", "Reduce knockback from hits and explosions", Category.COMBAT, -1);
   }

   public double CAsDouble() {
      return this.isEnabled() && true ? this.g.getValue() : 1.0;
   }

   public double nAsDouble() {
      return this.isEnabled() && true ? this.h.getValue() : 1.0;
   }
}

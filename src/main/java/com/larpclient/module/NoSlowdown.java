package com.larpclient.module;

import java.util.Set;

public class NoSlowdown extends Module {
   private final BooleanSetting t = this.addSetting(new BooleanSetting("Items", "No item use slowdown", true));
   private final BooleanSetting u = this.addSetting(new BooleanSetting("Webs", "No cobweb slowdown", true));
   private final BooleanSetting N = this.addSetting(new BooleanSetting("Soul Sand", "No soul sand slowdown", true));
   private static NoSlowdown j;

   @Override
   public Set<ReachHelper> getNetworkImpacts() {
      return Set.of(ReachHelper.SERVER_STATE_MODIFYING);
   }

   public NoSlowdown() {
      super("NoSlowdown", "Reduce item and block slowdown", Category.MOVEMENT, -1);
      j = this;
   }

   public static NoSlowdown yAsNoSlowdown() {
      return j;
   }

   public boolean MAsBoolean() {
      return this.isEnabled() && true ? this.isRuntimeActive() && this.t.getValue() : false;
   }

   public boolean YAsBoolean() {
      return this.isEnabled() && true ? this.isRuntimeActive() && this.u.getValue() : false;
   }

   public boolean OAsBoolean() {
      return this.isEnabled() && true ? this.isRuntimeActive() && this.N.getValue() : false;
   }
}

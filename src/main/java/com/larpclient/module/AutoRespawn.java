package com.larpclient.module;

import com.larpclient.ClientLog;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class AutoRespawn extends Module {
   private class_746 S;
   private class_638 c;

   public AutoRespawn() {
      super("AutoRespawn", "Respawn automatically", Category.PLAYER, -1);
   }

   @Override
   protected boolean canActivateWhileDead() {
      return true;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.EAsVoid();
         ClientLog.GAsVoid("AutoRespawn", "Active; waiting for death or respawn confirmation");
      }
   }

   @Override
   public void onDisable() {
      this.EAsVoid();
   }

   @Override
   public void suspendForDisconnect() {
      this.EAsVoid();
      super.suspendForDisconnect();
   }

   private void EAsVoid() {
      if (!this.isInGame() || mc.field_1724 != this.S || mc.field_1687 != this.c || mc.field_1724.method_5805()) {
         this.S = null;
         this.c = null;
      }
   }

   @Override
   public void onTick() {
      if (true) {
         this.EAsVoid();
         if (this.isInGame() && ((mc.field_1724.method_29504()) ? 0 : 1) == 0 && this.S == null) {
            this.S = mc.field_1724;
            this.c = mc.field_1687;
            mc.field_1724.method_7331();
            mc.method_1507(null);
            ClientLog.GAsVoid("AutoRespawn", "Requested respawn; waiting for server confirmation");
         }
      }
   }
}

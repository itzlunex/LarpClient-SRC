package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b8;
import lol.lunexsolutions.bp;

public final class HandChams extends Module {
   private static HandChams d;
   public final bp t = new bp(arg1 -> this.addSetting(arg1));

   public HandChams() {
      super("Hand Chams", "Animated gradient outlines, fill and glow on your hands and held items", Category.RENDER, -1);
      d = this;
   }

   public static HandChams eAsHandChams() {
      return d;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(378) != 1126402579) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid("HandChams", "Echo gradient enabled for native hands and held items");
      }
   }

   @Override
   public void onDisable() {
      b8.lAsVoid();
      this.t.EAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(379) == 707585463) {
         b8.yAsVoid();
      }
   }
}

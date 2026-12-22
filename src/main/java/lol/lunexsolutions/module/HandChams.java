package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.HandChamsGate;
import lol.lunexsolutions.Bp;

public final class HandChams extends Module {
   private static HandChams d;
   public final HandChamsGate t = new HandChamsGate(arg1 -> this.addSetting(arg1));

   public HandChams() {
      super("Hand Chams", "Animated gradient outlines, fill and glow on your hands and held items", Category.RENDER, -1);
      d = this;
   }

   public static HandChams eAsHandChams() {
      return d;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.GenericVoidOps("HandChams", "Echo gradient enabled for native hands and held items");
      }
   }

   @Override
   public void onDisable() {
      HandChamsGate.lAsVoid();
      this.t.EAsVoid();
   }

   @Override
   public void onTick() {
      if (true) {
         HandChamsGate.yAsVoid();
      }
   }
}

package com.larpclient.module;

import com.larpclient.ClientLog;
import com.larpclient.HandChamsHelper;
import com.larpclient.OutlineRenderParams;

public final class HandChams extends Module {
   private static HandChams d;
   public final OutlineRenderParams t = new OutlineRenderParams(arg1 -> this.addSetting(arg1));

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
         ClientLog.GAsVoid("HandChams", "Echo gradient enabled for native hands and held items");
      }
   }

   @Override
   public void onDisable() {
      HandChamsHelper.lAsVoid();
      this.t.EAsVoid();
   }

   @Override
   public void onTick() {
      if (true) {
         HandChamsHelper.yAsVoid();
      }
   }
}

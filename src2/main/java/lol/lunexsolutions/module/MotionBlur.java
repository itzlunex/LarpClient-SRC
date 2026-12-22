package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.MotionBlurEffect;

public final class MotionBlur extends Module {
   private static MotionBlur U;
   public final ModeSetting n = this.addSetting(
      new ModeSetting("Mode", "Smooth follows camera turns; Classic blends recent frames", "Smooth", "Smooth", "Classic")
   );
   public final NumberSetting h = this.addSetting(new NumberSetting("Strength", "Shutter length; higher leaves longer streaks", 0.5, 0.1, 1.0, 0.05));
   public final ModeSetting G = this.addSetting(new ModeSetting("Quality", "Samples along each streak", "Medium", "Low", "Medium", "High"));
   public final NumberSetting o = this.addSetting(new NumberSetting("Max Length", "Longest streak as a percent of the screen", 12.0, 2.0, 25.0, 1.0));

   public MotionBlur() {
      super("Motion Blur", "Smooth camera motion blur", Category.RENDER, -1);
      U = this;
      this.G.visibleWhen(() -> this.n.getValue().equals("Smooth"));
      this.o.visibleWhen(() -> this.n.getValue().equals("Smooth"));
   }

   public static MotionBlur XAsMotionBlur() {
      return U;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(380) != 1737686004) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid("MotionBlur", "Enabled; mode={}; strength={}; quality={}", this.n.getValue(), this.h.getValue(), this.G.getValue());
      }
   }

   @Override
   public void onDisable() {
      MotionBlurEffect.QAsVoid();
   }
}

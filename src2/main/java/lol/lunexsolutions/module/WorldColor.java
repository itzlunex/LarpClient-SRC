package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.WorldColorPostEffect;

public final class WorldColor extends Module {
   private static WorldColor K;
   public final NumberSetting s = this.addSetting(new NumberSetting("Saturation", "Color intensity", 1.0, 0.0, 2.0, 0.05));
   public final NumberSetting Y = this.addSetting(new NumberSetting("Contrast", "Mid-tone contrast", 1.0, 0.5, 1.5, 0.025));
   public final NumberSetting a = this.addSetting(new NumberSetting("Exposure", "Exposure stops", 0.0, -2.0, 2.0, 0.05));
   public final NumberSetting L = this.addSetting(new NumberSetting("Gamma", "Display gamma adjustment", 1.0, 0.5, 2.0, 0.05));
   public final ColorSetting l = this.addSetting(new ColorSetting("Tint", "Overall multiplicative tint", -1));
   public final ColorSetting t = this.addSetting(new ColorSetting("Shadow Tint", "Dark-region tint", -1));
   public final ColorSetting b = this.addSetting(new ColorSetting("Highlight Tint", "Bright-region tint", -1));
   public final NumberSetting o = this.addSetting(new NumberSetting("Vignette", "Subtle edge darkening", 0.0, 0.0, 0.4, 0.01));
   public final ColorSetting p = this.addSetting(new ColorSetting("Ambient Color", "Flat tint of native world lighting", -5342721));
   public final NumberSetting R = this.addSetting(
      new NumberSetting("Ambient Strength", "Lighting tint strength; zero keeps native lighting", 0.0, 0.0, 1.0, 0.05)
   );

   public WorldColor() {
      super("WorldColor", "Adjust world colors", Category.RENDER, -1);
      K = this;
      this.p.visibleWhen(() -> this.R.getValue() > 0.0);
   }

   public static WorldColor FAsWorldColor() {
      return K;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(32) != 679293802) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid(
            "WorldColor",
            "Native lighting tint enabled; color={}; strength={}; grading controls retained",
            Integer.toHexString(this.p.getValue()),
            this.R.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      WorldColorPostEffect.YAsVoid();
   }
}

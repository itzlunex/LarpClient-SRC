package lol.lunexsolutions;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;

public final class WetGround extends Module {
   private static WetGround F;
   public final ModeSetting i = this.addSetting(
      new ModeSetting("Style", "Patches of puddles or a reflective sheet across exposed ground", "Puddles", "Puddles", "Flooded")
   );
   public final NumberSetting d = this.addSetting(new NumberSetting("Puddles", "Coverage of exposed ground, percent", 45.0, 0.0, 100.0, 5.0));
   public final NumberSetting t = this.addSetting(
      new NumberSetting("Wetness", "Soaked look: darker soil, wider puddles and mirror-like reflections, percent", 50.0, 0.0, 100.0, 5.0)
   );
   public final NumberSetting E = this.addSetting(new NumberSetting("Shine", "Strength of sky, world and sun reflections, percent", 70.0, 0.0, 100.0, 5.0));
   public final BooleanSetting m = this.addSetting(
      new BooleanSetting("World reflections", "Reflect visible trees, buildings and entities; costs GPU time", true)
   );
   public final BooleanSetting X = this.addSetting(new BooleanSetting("Raindrops", "Expanding rings disturb puddle reflections", true));
   public final BooleanSetting r = this.addSetting(new BooleanSetting("Wetter in rain", "Rain increases puddle coverage and sheen", true));

   public WetGround() {
      super("Wet Ground", "Damp soil, reflective puddles and rain rings on exposed terrain", Category.RENDER, -1);
      F = this;
      this.d.visibleWhen(() -> this.i.pAsBoolean("Puddles"));
   }

   @Override
   public String getStatus() {
      return this.isRuntimeActive() && WetReflectionEffect.zAsBoolean() ? "Material fallback" : "";
   }

   public static WetGround KAsWetGround() {
      return F;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(535) != 2405278) {
         throw new AuthorizationChangedException();
      } else {
         WetReflectionEffect.gAsVoid();
      }
   }

   @Override
   public void onDisable() {
      WetReflectionEffect.OAsVoid();
   }
}

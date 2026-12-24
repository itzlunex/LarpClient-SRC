package lol.lunexsolutions;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;

public final class RealisticWater extends Module {
   private static RealisticWater k;
   public final NumberSetting C = this.addSetting(new NumberSetting("Intensity", "Strength of the water material, percent", 100.0, 0.0, 100.0, 5.0));
   public final NumberSetting T = this.addSetting(new NumberSetting("Waves", "Height of rolling surface waves, percent", 60.0, 0.0, 100.0, 5.0));
   public final BooleanSetting I = this.addSetting(new BooleanSetting("World reflections", "Reflect visible surroundings; costs GPU time", true));
   public final BooleanSetting K = this.addSetting(new BooleanSetting("Foam", "Shoreline foam and waterfall streaks", true));
   public final BooleanSetting h = this.addSetting(new BooleanSetting("Caustics", "Sunlight patterns on the bed of shallow water", true));
   public final BooleanSetting P = this.addSetting(new BooleanSetting("Underwater", "Clear depth color, light shafts and caustics beneath water", true));
   public final BooleanSetting L = this.addSetting(
      new BooleanSetting("Volumetric", "Poured or newly released water becomes persistent droplets; real fluid still controls swimming and drowning", false)
   );

   public RealisticWater() {
      super("Realistic Water", "Rolling waves, reflections, refraction, depth color and shoreline foam", Category.RENDER, -1);
      k = this;
      this.L.onChanged(arg0 -> {
         VolumetricWaterEngine.YAsVoid();
         WetReflectionEffect.TAsVoid();
      });
   }

   @Override
   public String getStatus() {
      return this.isRuntimeActive() && WetReflectionEffect.NAsBoolean() ? "Material fallback" : "";
   }

   public static RealisticWater tAsRealisticWater() {
      return k;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(532) != 916371732) {
         throw new AuthorizationChangedException();
      } else {
         WetReflectionEffect.TAsVoid();
      }
   }

   @Override
   public void onDisable() {
      VolumetricWaterEngine.YAsVoid();
      WetReflectionEffect.TAsVoid();
      WetReflectionEffect.OAsVoid();
   }

   public static boolean wAsBoolean() {
      if (k != null && k.isEnabled() && RecoveredRuntimeOperations.m2(533) == 12818657) {
         RealisticWater realisticwater = k;
         return realisticwater != null && realisticwater.isRuntimeActive() && realisticwater.P.getValue() && WetReflectionEffect.gAsBoolean();
      } else {
         return false;
      }
   }
}

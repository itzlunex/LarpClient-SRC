package lol.lunexsolutions;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;

public final class WavingFoliage extends Module {
   private static WavingFoliage f;
   public final BooleanSetting n = this.addSetting(new BooleanSetting("Leaves", "Leaves and vines sway", true));
   public final BooleanSetting G = this.addSetting(new BooleanSetting("Trees", "Bend natural trees from their planted base; log buildings stay still", true));
   public final BooleanSetting R = this.addSetting(new BooleanSetting("Plants", "Grass, flowers, crops and saplings bend from their base", true));
   public final NumberSetting Z = this.addSetting(new NumberSetting("Strength", "How far foliage sways", 1.0, 0.2, 3.0, 0.1));
   public final NumberSetting m = this.addSetting(new NumberSetting("Speed", "Wind animation speed", 1.0, 0.2, 3.0, 0.1));
   public final NumberSetting M = this.addSetting(new NumberSetting("Gusts", "Variation in wind strength, percent", 60.0, 0.0, 100.0, 5.0));

   public WavingFoliage() {
      super("Waving Foliage", "Trees, grass, flowers and crops sway in wind and passing gusts", Category.RENDER, -1);
      f = this;
      this.G.visibleWhen(() -> this.n.getValue());
      this.n.onChanged(arg1 -> this.xAsVoid());
      this.G.onChanged(arg1 -> this.xAsVoid());
      this.R.onChanged(arg1 -> this.xAsVoid());
   }

   @Override
   public String getStatus() {
      return this.isRuntimeActive() && WetReflectionEffect.NAsBoolean() ? "Material fallback" : "";
   }

   public static WavingFoliage DAsWavingFoliage() {
      return f;
   }

   private void xAsVoid() {
      WetReflectionEffect.TAsVoid();
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(534) != 1144565397) {
         throw new AuthorizationChangedException();
      } else {
         this.xAsVoid();
      }
   }

   @Override
   public void onDisable() {
      this.xAsVoid();
      WetReflectionEffect.OAsVoid();
   }
}

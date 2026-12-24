package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.AppearanceAssets;

public final class Lunex extends Module {
   private static Lunex Z;
   public final BooleanSetting e = this.addSetting(new BooleanSetting("Share Appearance", "Retired sharing preference", false));
   public final BooleanSetting A = this.addSetting(new BooleanSetting("Receive Cosmetics", "Retired receive preference", true));

   public Lunex() {
      super("Lunex", "Copy a skin, cape and name locally", Category.PLAYER, -1);
      this.e.visibleWhen(() -> false);
      this.A.visibleWhen(() -> false);
      Z = this;
   }

   public static Lunex BAsLARP() {
      return Z;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(377) != 170414715) {
         throw new AuthorizationChangedException();
      } else {
         AppearanceAssets.GAsVoid();
      }
   }

   @Override
   public void onDisable() {
      AppearanceAssets.hAsVoid();
   }

   @Override
   public String getStatus() {
      return (AppearanceAssets.O.isEmpty() ? "" : AppearanceAssets.O + " · ") + AppearanceAssets.y;
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.AppearanceAssets;

public final class AppearanceSync extends Module {
   private static AppearanceSync Z;
   public final BooleanSetting e = this.addSetting(new BooleanSetting("Share Appearance", "Retired sharing preference", false));
   public final BooleanSetting A = this.addSetting(new BooleanSetting("Receive Cosmetics", "Retired receive preference", true));

   public AppearanceSync() {
      super("lunex", "Copy a skin, cape and name locally", Category.PLAYER, -1);
      this.e.visibleWhen(() -> false);
      this.A.visibleWhen(() -> false);
      Z = this;
   }

   public static AppearanceSync BAsLUNEX() {
      return Z;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         AppearanceAssets.GenericVoidOps();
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

package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;

public final class ItemPhysic extends Module {
   private static ItemPhysic S;
   private final ModeSetting p = this.addSetting(new ModeSetting("Physics", "Dropped-item presentation", "Normal", "Normal", "2D"));

   public ItemPhysic() {
      super("Item Physic", "Rest dropped items on the ground, float them in water and tumble them in the air", Category.VISUALS, -1);
      S = this;
   }

   public static ItemPhysic lAsItemPhysic() {
      return S;
   }

   public boolean wAsBoolean() {
      return this.p.pAsBoolean("2D");
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.GenericVoidOps("ItemPhysic", "Dropped-item render choreography enabled; native physics retained");
      }
   }
}

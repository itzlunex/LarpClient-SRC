package com.larpclient.module;

import net.minecraft.class_2561;

public class AutoDisconnect extends Module {
   private final NumberSetting a = this.addSetting(new NumberSetting("Health", "Disconnect below health", 4.0, 1.0, 20.0, 0.5));

   public AutoDisconnect() {
      super("AutoDisconnect", "Disconnect at low health", Category.PLAYER, -1);
   }

   @Override
   public void onTick() {
      double d0;
      float f;
      if (true
         && this.isInGame()
         && (((d0 = mc.field_1724.method_6032() - this.a.getValue()) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1)) > 0 ? 1 : 0) == 0
         && (((f = mc.field_1724.method_6032() - 0.0F) == 0.0F ? 0 : (f < 0.0F ? -1 : 1)) <= 0 ? 1 : 0) == 0) {
         mc.field_1724.field_3944.method_48296().method_10747(class_2561.method_43470("LarpClient AutoDisconnect - Health too low!"));
         this.disable();
      }
   }
}

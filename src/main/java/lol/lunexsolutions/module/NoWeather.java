package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;

public class NoWeather extends Module {
   private static boolean F = false;

   public NoWeather() {
      super("NoWeather", "Hide rain and snow", Category.RENDER, -1);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(252) != 879467681) {
         throw new AuthorizationChangedException();
      } else {
         F = true;
      }
   }

   @Override
   public void onDisable() {
      F = false;
   }

   public static boolean iAsBoolean() {
      return RecoveredRuntimeOperations.m2(253) != 1590173737 ? false : F;
   }
}

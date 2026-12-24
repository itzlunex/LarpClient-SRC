package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.AutoTunnel;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_10185;
import net.minecraft.class_746;

public final class AutoSprint extends Module {
   private static AutoSprint Y;
   private String s = "Waiting for movement";

   public AutoSprint() {
      super("Auto Sprint", "Sprint automatically without holding the sprint key", Category.MOVEMENT, -1);
      Y = this;
   }

   public static AutoSprint OAsAutoSprint() {
      return Y;
   }

   public static class_10185 gAsPlayerInput(class_10185 arg0) {
      return arg0.comp_3165()
         ? arg0
         : new class_10185(arg0.comp_3159(), arg0.comp_3160(), arg0.comp_3161(), arg0.comp_3162(), arg0.comp_3163(), arg0.comp_3164(), true);
   }

   public static class_10185 qAsPlayerInput(class_746 arg0, class_10185 arg1) {
      if (Y != null && Y.isEnabled() && RecoveredRuntimeOperations.m2(432) == 1185144888) {
         AutoSprint autosprint = Y;
         if (autosprint != null && autosprint.isRuntimeActive() && arg0 != null) {
            try {
               if (arg0 != getMc().field_1724 || !r6.VAsBoolean()) {
                  autosprint.s = "Movement unavailable";
                  return arg1;
               } else if (AutoTunnel.SAsVec2f() != null) {
                  autosprint.s = "Pause: AutoTunnel is steering";
                  return arg1;
               } else if (Aura.rAsBoolean()) {
                  autosprint.s = "Pause: critical sprint release";
                  return arg1;
               } else {
                  autosprint.s = arg0.method_5624() ? "Sprinting" : "Waiting for movement";
                  return gAsPlayerInput(arg1);
               }
            } catch (RuntimeException runtimeexception) {
               ClientLog.lAsVoid("AutoSprint", "Input assistance failed; disabling and keeping native input", runtimeexception);
               autosprint.disable();
               return arg1;
            }
         } else {
            return arg1;
         }
      } else {
         return arg1;
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(433) != 1584591832) {
         throw new AuthorizationChangedException();
      } else {
         this.s = "Waiting for movement";
         ClientLog.XAsVoid("AutoSprint", "Enabled: holding sprint input, native sprint eligibility");
      }
   }

   @Override
   public void onDisable() {
      this.s = "Waiting for movement";
      ClientLog.XAsVoid("AutoSprint", "Disabled: sprint follows the physical key again");
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT);
   }

   @Override
   public String getStatus() {
      return this.isRuntimeActive() ? this.s : "Inactive";
   }
}

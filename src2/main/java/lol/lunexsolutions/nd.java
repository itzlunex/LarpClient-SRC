package lol.lunexsolutions;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import java.util.Set;
import net.minecraft.class_243;
import net.minecraft.class_3532;

abstract class nd extends Module {
   private String y = "Waiting";

   nd(String arg1, String arg2) {
      super(arg1, arg2, Category.PLAYER, -1);
   }

   final BooleanSetting QAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
   }

   final NumberSetting HAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   final boolean fAsBoolean() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(527) == 1958229691) {
         getMc();
         return this.isRuntimeActive()
            && b_.tAsBoolean(this)
            && mc.method_18506() == null
            && mc.field_1724.field_3944.method_76760()
            && (this.allowsScreenInteractions() || mc.method_1569())
            && !mc.field_1724.method_6115()
            && (!mc.method_1569() || mc.field_1755 != null || !mc.field_1690.field_1886.method_1434());
      } else {
         return false;
      }
   }

   void aimAt(class_243 arg1, float arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(528) == 1560024095) {
         float[] afloat = dq.QAsFloatArray(mc.field_1724.method_33571(), arg1);
         double d0 = Math.max(Math.abs(class_3532.method_15393(afloat[0] - mc.field_1724.method_36454())), Math.abs(afloat[1] - mc.field_1724.method_36455()));
         dq.RAsVoid(this, dq.Type_s.PLACEMENT, afloat[0], afloat[1], d0 <= arg2 ? 1.0 : arg2 / d0);
      }
   }

   final void SAsVoid(String arg1) {
      if (!arg1.equals(this.y)) {
         this.y = arg1;
         ClientLog.XAsVoid(this.getName(), "State: {}", arg1);
      }
   }

   @Override
   public String getStatus() {
      return this.y;
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<lol.lunexsolutions.module.k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(529) != 420899195) {
         throw new AuthorizationChangedException();
      } else {
         getMc();
         this.SAsVoid("Waiting");
         ClientLog.GAsVoid(
            this.getName(),
            this.allowsScreenInteractions()
               ? "World automation enabled; mining continues in screens and while unfocused; manual movement, mining, item use and freecam yield control"
               : "World automation enabled; manual mining, item use, screens and focus loss pause actions"
         );
      }
   }

   @Override
   public void onDisable() {
      b_.KAsVoid(this);
      MiningProgress.cAsVoid(this);
      this.SAsVoid("Waiting");
   }
}

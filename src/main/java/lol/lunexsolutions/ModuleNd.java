package lol.lunexsolutions;

import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import java.util.Set;
import net.minecraft.class_243;
import net.minecraft.class_3532;

abstract class ModuleNd extends Module {
   private String y = "Waiting";

   ModuleNd(String arg1, String arg2) {
      super(arg1, arg2, Category.PLAYER, -1);
   }

   final BooleanSetting QAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
   }

   final NumberSetting HAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   final boolean fAsBoolean() {
      if (this.isEnabled() && true) {
         getMc();
         return this.isRuntimeActive()
            && b_.tAsBoolean(this)
            && Lunexheadles.method_18506() == null
            && Lunexheadles.field_1724.field_3944.method_76760()
            && (this.allowsScreenInteractions() || Lunexheadles.method_1569())
            && !Lunexheadles.field_1724.method_6115()
            && (!Lunexheadles.method_1569() || Lunexheadles.field_1755 != null || !Lunexheadles.field_1690.field_1886.method_1434());
      } else {
         return false;
      }
   }

   void aimAt(class_243 arg1, float arg2) {
      if (this.isEnabled() && true) {
         float[] afloat = PlayerStateCheck.QAsFloatArray(Lunexheadles.field_1724.method_33571(), arg1);
         double d0 = Math.max(Math.abs(class_3532.method_15393(afloat[0] - Lunexheadles.field_1724.method_36454())), Math.abs(afloat[1] - Lunexheadles.field_1724.method_36455()));
         PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.PLACEMENT, afloat[0], afloat[1], d0 <= arg2 ? 1.0 : arg2 / d0);
      }
   }

   final void TextStyleHelper(String arg1) {
      if (!arg1.equals(this.y)) {
         this.y = arg1;
         ClientLog.XVoidOps(this.getName(), "State: {}", arg1);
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
   public Set<lol.lunexsolutions.module.ModuleKeystrokesHud> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         getMc();
         this.TextStyleHelper("Waiting");
         ClientLog.GenericVoidOps(
            this.getName(),
            this.allowsScreenInteractions()
               ? "World automation enabled; mining continues in screens and while unfocused; manual movement, mining, item use and freecam yield control"
               : "World automation enabled; manual mining, item use, screens and focus loss pause actions"
         );
      }
   }

   @Override
   public void onDisable() {
      b_.RenderKStage(this);
      MiningProgress.cAsVoid(this);
      this.TextStyleHelper("Waiting");
   }
}

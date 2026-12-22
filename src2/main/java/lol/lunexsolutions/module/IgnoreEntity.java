package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;

public final class IgnoreEntity extends Module {
   private static IgnoreEntity f;

   public IgnoreEntity() {
      super("IgnoreEntity", "Place blocks, crystals and fluids through entities", Category.COMBAT, -1);
      f = this;
   }

   public static boolean yAsBoolean(class_1297 arg0) {
      if (f != null && f.isEnabled() && RecoveredRuntimeOperations.m2(195) == 693067176) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return f != null
            && f.isRuntimeActive()
            && arg0 != null
            && class_310.field_1724 != null
            && class_310.field_1687 != null
            && class_310.field_1690.field_1904.method_1434()
            && (yAsBoolean(class_310.field_1724.method_6047()) || yAsBoolean(class_310.field_1724.method_6079()));
      } else {
         return false;
      }
   }

   private static boolean yAsBoolean(class_1799 arg0) {
      return !arg0.method_7960()
         && (
            arg0.method_7909() instanceof class_1747
               || arg0.method_31574(class_1802.field_8301)
               || arg0.method_31574(class_1802.field_8705)
               || arg0.method_31574(class_1802.field_8187)
         );
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(196) != 570274064) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.XAsVoid("IgnoreEntity", "Placement entity pick filter active");
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XAsVoid("IgnoreEntity", "Placement entity pick filter released");
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT);
   }
}

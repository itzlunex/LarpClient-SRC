package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_746;

public class Criticals extends Module {
   private final ModeSetting B = this.addSetting(new ModeSetting("Mode", "Actual jump assistance; waits for falling eligibility", "Jump", "Jump", "MiniJump"));
   private static Criticals R;

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT, k.SERVER_STATE_MODIFYING);
   }

   public Criticals() {
      super("Criticals", "Help time jumps for critical hits", Category.COMBAT, -1);
      R = this;
   }

   @Override
   public Set<k> getCurrentNetworkImpacts() {
      return Set.of(this.B.pAsBoolean("Jump") ? k.VANILLA_INPUT : k.SERVER_STATE_MODIFYING);
   }

   public static boolean dAsBoolean() {
      if (R == null || !R.isEnabled() || RecoveredRuntimeOperations.m2(111) != 338614255) {
         return false;
      } else if (R != null && R.isRuntimeActive() && b_.jAsBoolean() && r6.hAsBoolean()) {
         class_746 class_746 = getMc().field_1724;
         return !class_746.method_5799()
            && !class_746.method_5771()
            && !class_746.method_6101()
            && !class_746.method_5765()
            && !class_746.method_5624()
            && !class_746.method_31549().field_7479
            && !class_746.method_6128()
            && !class_746.method_74025()
            && !class_746.method_6115();
      } else {
         return false;
      }
   }

   public static boolean qAsBoolean() {
      if (R == null || !R.isEnabled() || RecoveredRuntimeOperations.m2(112) != 1386362047) {
         return false;
      } else if (dAsBoolean() && !yAsBoolean()) {
         class_746 class_746 = getMc().field_1724;
         return !class_746.method_24828() && class_746.method_18798().field_1351 > 0.0 && class_746.method_7261(0.0F) >= 1.0F ? true : bAsBoolean();
      } else {
         return false;
      }
   }

   public static boolean bAsBoolean() {
      if (R == null || !R.isEnabled() || RecoveredRuntimeOperations.m2(113) != 1097205495) {
         return false;
      } else if (!dAsBoolean()) {
         return false;
      } else {
         class_746 class_746 = getMc().field_1724;
         if (class_746.method_24828() && !(class_746.method_18798().field_1351 > 0.0) && !(class_746.method_7261(0.0F) < 1.0F)) {
            if (R.B.pAsBoolean("Jump")) {
               class_746.method_6043();
            } else {
               class_746.method_18800(class_746.method_18798().field_1352, 0.1, class_746.method_18798().field_1350);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static boolean yAsBoolean() {
      if (R == null || !R.isEnabled() || RecoveredRuntimeOperations.m2(114) != 430707335) {
         return false;
      } else if (!dAsBoolean()) {
         return false;
      } else {
         class_746 class_746 = getMc().field_1724;
         return !class_746.method_24828() && class_746.field_6017 > 0.0 && class_746.method_18798().field_1351 < 0.0 && class_746.method_7261(0.0F) >= 1.0F;
      }
   }

   @Override
   public void onDisable() {
      b_.AAsVoid();
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import java.util.Set;
import java.util.UUID;
import net.minecraft.class_1132;
import net.minecraft.class_3222;
import net.minecraft.class_746;

public class NoFall extends Module {
   private static NoFall e;
   private volatile int A;

   public NoFall() {
      super("NoFall", "Try to reduce fall damage", Category.MOVEMENT, -1);
      e = this;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   public static boolean UAsBoolean(boolean arg0) {
      if (e != null && e.isEnabled() && RecoveredRuntimeOperations.m2(424) == 2010982728) {
         class_746 class_746 = getMc().field_1724;
         return arg0
            || e != null
               && e.isRuntimeActive()
               && class_746 != null
               && class_746.method_5805()
               && class_746.field_6017 > 2.0
               && class_746.method_18798().field_1351 < 0.0
               && !class_746.method_6128()
               && !class_746.method_31549().field_7479
               && !class_746.method_5765()
               && !class_746.method_5799()
               && !class_746.method_5771();
      } else {
         return arg0;
      }
   }

   @Override
   public String getStatus() {
      return this.isRuntimeActive() ? "Fall protection active" : "Inactive";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(425) != 1756439813) {
         throw new AuthorizationChangedException();
      } else {
         this.A++;
      }
   }

   @Override
   public void onDisable() {
      this.A++;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(426) == 548208141 && this.isInGame()) {
         class_1132 class_1132 = mc.method_1576();
         if (class_1132 != null) {
            UUID uuid = mc.field_1724.method_5667();
            int i = this.A;
            class_1132.execute(() -> {
               class_3222 class_3222 = class_1132.method_3760().method_14602(uuid);
               if (this.A == i && class_3222 != null && class_3222.method_5805()) {
                  class_3222.field_6017 = 0.0;
               }
            });
         }
      }
   }
}

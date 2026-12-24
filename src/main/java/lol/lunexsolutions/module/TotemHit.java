package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.pg;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_746;

public final class TotemHit extends Module {
   private static TotemHit G;
   private final NumberSetting r = this.addSetting(
      new NumberSetting("Switch Delay", "Milliseconds before returning to your totem after the sword hit", 30.0, 10.0, 100.0, 1.0)
   );
   private final pg l = new pg(this);
   private long H;
   private String j = "Ready";

   public TotemHit() {
      super("Totem Hit", "Hit with your sword while holding a totem, then switch back", Category.COMBAT, -1);
      G = this;
   }

   public static int vAsInt(class_746 arg0) {
      for (int i = 0; i < 9; i++) {
         if (arg0.method_31548().method_5438(i).method_31573(class_3489.field_42611)) {
            return i;
         }
      }

      return -1;
   }

   public static boolean zAsBoolean(long arg0, long arg2, double arg4) {
      return arg2 - arg0 >= (long)(arg4 * 1000000.0);
   }

   public static void fAsVoid(class_746 arg0, class_1297 arg1) {
      if (G != null && G.isEnabled() && RecoveredRuntimeOperations.m2(197) == 922490914) {
         TotemHit totemhit = G;
         if (totemhit != null && totemhit.isRuntimeActive() && arg1 != null && !b_.pAsBoolean()) {
            class_310 class_310 = getMc();
            if (arg0 == class_310.field_1724 && !totemhit.l.FAsBoolean() && arg0.method_6047().method_31574(class_1802.field_8288)) {
               int i = vAsInt(arg0);
               if (i < 0) {
                  totemhit.j = "No sword in hotbar";
               } else if (!totemhit.l.uAsBoolean(arg0, i)) {
                  totemhit.j = "Hotbar busy";
               } else {
                  totemhit.H = System.nanoTime();
                  totemhit.j = "Sword hit";
                  ClientLog.XAsVoid("TotemHit", "Hit {} with hotbar sword {}", arg1.method_5628(), i + 1);
               }
            }
         }
      }
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT, k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? this.j : "";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(198) != 1977445751) {
         throw new AuthorizationChangedException();
      } else {
         this.j = "Ready";
         ClientLog.GAsVoid("TotemHit", "Enabled; switch delay {} ms", this.r.getValue().intValue());
      }
   }

   @Override
   public void onDisable() {
      if (this.l.FAsBoolean()) {
         this.l.vAsVoid(getMc(), true);
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(199) == 79085480
         && RecoveredRuntimeOperations.m4(this.l.FAsBoolean(), 0, 1607897916) == 0
         && RecoveredRuntimeOperations.m4(zAsBoolean(this.H, System.nanoTime(), this.r.getValue()), 0, 2131486350) != 0) {
         this.l.vAsVoid(mc, true);
         this.j = "Ready";
      }
   }
}

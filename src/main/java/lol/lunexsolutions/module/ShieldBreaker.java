package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.pg;
import lol.lunexsolutions.pk;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_746;

public final class ShieldBreaker extends Module {
   private static ShieldBreaker K;
   private final BooleanSetting P = this.addSetting(new BooleanSetting("Swap Back", "Return to your previous hotbar slot on the tick after the hit", true));
   private final pg g = new pg(this);
   private String l = "Ready";
   private class_1657 t;
   private int z;

   public ShieldBreaker() {
      super("Shield Breaker", "Axe hit swap: your hits on a raised shield go out with your best axe, then your slot returns", Category.COMBAT, -1);
      K = this;
   }

   @Override
   public String getDisplayName() {
      return "Axe Shield Breaker";
   }

   public static void uAsVoid(class_746 arg0, class_1297 arg1) {
      if (K != null && K.isEnabled() && RecoveredRuntimeOperations.m2(230) == 1818861545) {
         ShieldBreaker shieldbreaker = K;
         if (shieldbreaker != null
            && shieldbreaker.isRuntimeActive()
            && !b_.pAsBoolean()
            && arg1 instanceof class_1657 class_1657
            && arg0 == getMc().field_1724
            && !shieldbreaker.g.FAsBoolean()
            && pk.PAsBoolean(class_1657, arg0)
            && !pk.NAsBoolean(class_1657)) {
            Mace mace = Mace.yAsMace();
            if (mace != null && mace.lAsBoolean(arg0, class_1657)) {
               shieldbreaker.l = "Stun Slam by Auto Mace";
            } else {
               int i = pk.JAsInt(arg0);
               if (i < 0) {
                  shieldbreaker.l = "No axe in hotbar";
               } else if (!shieldbreaker.g.uAsBoolean(arg0, i)) {
                  shieldbreaker.l = "Hotbar busy";
               } else {
                  pk.wAsVoid(class_1657);
                  shieldbreaker.t = class_1657;
                  shieldbreaker.z = class_1657.field_6012;
                  shieldbreaker.l = "Shield break hit";
                  ClientLog.XAsVoid(
                     "ShieldBreaker",
                     "Hit {} through a raised shield with hotbar slot {}, shield used {} ticks, ping {} ticks",
                     class_1657.method_5628(),
                     i + 1,
                     class_1657.method_6048(),
                     pk.WAsInt(arg0)
                  );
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
      return this.isEnabled() ? this.l : "";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(231) != 1111468064) {
         throw new AuthorizationChangedException();
      } else {
         this.l = "Ready";
         this.t = null;
         ClientLog.GAsVoid("ShieldBreaker", "Enabled; swap back {}", this.P.getValue());
      }
   }

   @Override
   public void onDisable() {
      if (this.g.FAsBoolean()) {
         this.g.vAsVoid(getMc(), this.P.getValue());
      }

      this.t = null;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(232) == 1157234437) {
         this.GAsVoid();
         if (RecoveredRuntimeOperations.m4(this.g.FAsBoolean(), 0, 798416037) != 0) {
            this.g.IAsVoid(mc, this.P.getValue());
            if (RecoveredRuntimeOperations.m4(this.g.FAsBoolean(), 0, 1031572913) == 0) {
               this.l = "Ready";
            }
         }
      }
   }

   private void GAsVoid() {
      class_1657 class_1657 = this.t;
      if (class_1657 != null) {
         int i = class_1657.field_6012 - this.z;
         if (class_1657.method_31481() || class_1657.method_73183() != mc.field_1687) {
            this.t = null;
         } else if (!class_1657.method_6115()) {
            this.t = null;
            ClientLog.XAsVoid("ShieldBreaker", "Shield of {} went down {} ticks after the axe hit", class_1657.method_5628(), i);
         } else if (!pk.NAsBoolean(class_1657)) {
            this.t = null;
            this.l = "Retrying";
            ClientLog.GAsVoid("ShieldBreaker", "Shield of {} still up {} ticks after the axe hit; the next hit retries", class_1657.method_5628(), i);
         }
      }
   }
}

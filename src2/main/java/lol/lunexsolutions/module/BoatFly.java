package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.da;
import lol.lunexsolutions.r6;
import java.util.Set;
import net.minecraft.class_10255;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_4970.class_4971;

public final class BoatFly extends Module {
   private static BoatFly E;
   private final NumberSetting L = this.addSetting(new NumberSetting("Speed", "Horizontal flight speed", 20.0, 2.0, 80.0, 1.0)).dAsNumberSetting(" b/s");
   private final NumberSetting T = this.addSetting(
         new NumberSetting("Vertical Speed", "Climb speed while holding Jump and descent speed while holding Sprint", 10.0, 1.0, 40.0, 1.0)
      )
      .dAsNumberSetting(" b/s");
   private final NumberSetting j = this.addSetting(
         new NumberSetting("Fall Speed", "Slow descent with no vertical input; 0 hovers in place", 0.0, 0.0, 10.0, 0.1)
      )
      .dAsNumberSetting(" b/s");
   private final NumberSetting r = this.addSetting(
      new NumberSetting("Smoothing", "Ticks to reach full speed or come to a stop; 0 is instant", 3.0, 0.0, 20.0, 1.0)
   );
   private final BooleanSetting A = this.addSetting(
      new BooleanSetting("Anti Kick", "Dip slightly every 2 seconds in open air so a vanilla server does not kick you for floating", true)
   );
   private class_10255 J;
   private da t;
   private double N;
   private long a;
   private int O;
   private int X;
   private String o = "Ride a boat";

   public BoatFly() {
      super("Boat Fly", "Fly the boat you steer where you look; Jump climbs, Sprint descends", Category.MOVEMENT, -1);
      E = this;
   }

   public static BoatFly qAsBoatFly() {
      return E;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? this.o : "";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(468) != 1149875280) {
         throw new AuthorizationChangedException();
      } else {
         this.LAsVoid(null);
         ClientLog.XAsVoid(
            "BoatFly",
            "Enabled: speed {} b/s, vertical {} b/s, fall {} b/s, smoothing {}, anti kick {}",
            this.L.getValue(),
            this.T.getValue(),
            this.j.getValue(),
            this.r.getValue(),
            this.A.getValue()
         );
      }
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(469) == 493885296
         && this.J != null
         && (!this.isInGame() || mc.field_1724.method_5854() != this.J || this.J.method_5642() != mc.field_1724)) {
         this.LAsVoid("Left the boat");
      }
   }

   @Override
   public void onDisable() {
      this.LAsVoid("Disabled");
   }

   public static boolean SAsBoolean(class_10255 arg0) {
      if (E != null && E.isEnabled() && RecoveredRuntimeOperations.m2(470) == 1722622923) {
         BoatFly boatfly = E;
         if (boatfly != null && boatfly.isRuntimeActive() && arg0 != null) {
            try {
               class_310 class_310 = getMc();
               if (class_310.field_1724 != null
                  && class_310.field_1724.method_5805()
                  && arg0.method_73183() == class_310.field_1687
                  && arg0.method_5642() == class_310.field_1724) {
                  boatfly.PAsVoid(arg0);
                  return true;
               } else {
                  return false;
               }
            } catch (RuntimeException runtimeexception) {
               ClientLog.lAsVoid("BoatFly", "Boat control failed; disabling and returning native boat steering", runtimeexception);
               boatfly.disable();
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void gAsVoid() {
      BoatFly boatfly = E;
      if (boatfly != null && boatfly.J != null && boatfly.t != null) {
         boatfly.t.aAsVoid();
         boatfly.O++;
         boatfly.X = 40;
         boatfly.o = "Server corrected the boat; try a lower speed";
         if (boatfly.O == 1 || boatfly.O % 20 == 0) {
            ClientLog.oAsVoid("BoatFly", "Server corrected the boat position ({} so far, speed {} b/s)", boatfly.O, boatfly.L.getValue());
         }
      }
   }

   private void PAsVoid(class_10255 arg1) {
      if (arg1 != this.J) {
         this.LAsVoid(this.J == null ? null : "Changed boats");
         this.J = arg1;
         this.t = new da();
         this.N = arg1.method_23318();
         ClientLog.XAsVoid("BoatFly", "Flying {} at {}", arg1.method_5477().getString(), arg1.method_24515().method_23854());
      }

      this.a++;
      this.t.kAsVoid(arg1.method_23318() - this.N, arg1.field_36331 || !this.vAsBoolean(arg1));
      this.N = arg1.method_23318();
      class_315 class_315 = mc.field_1690;
      int i = mc.field_1755 == null && r6.VAsBoolean() ? 1 : 0;
      class_243 class_243 = i != 0 ? r6.JAsVec3d() : net.minecraft.class_243.field_1353;
      int j = i == 0 ? 0 : (class_315.field_1903.method_1434() ? 1 : 0) - (r6.pAsBoolean(class_315.field_1867) ? 1 : 0);
      int k = this.t.JAsInt();
      class_243 class_243x = this.t
         .TAsVec3d(class_243, this.L.getValue() / 20.0, this.r.getValue().intValue(), j, this.T.getValue() / 20.0, this.j.getValue() / 20.0, this.A.getValue());
      if (this.t.JAsInt() == 1 && k == 0) {
         ClientLog.XAsVoid("BoatFly", "Anti Kick dip after {} floating ticks; later dips are not logged", 40);
      }

      arg1.method_36456(mc.field_1724.method_36454());
      arg1.method_18799(class_243x);
      int l = this.t.eAsVec3d().method_1027() > 1.0E-4 ? 1 : 0;
      arg1.method_64490(l != 0, l != 0);
      if (this.X > 0) {
         this.X--;
      } else if (this.t.uAsBoolean()) {
         this.o = "Anti Kick dip";
      } else if (l == 0 && j == 0) {
         this.o = this.j.getValue() > 0.0 ? "Gliding down" : "Hovering";
      } else {
         this.o = "Flying";
      }
   }

   private boolean vAsBoolean(class_10255 arg1) {
      return arg1.method_73183().method_29546(arg1.method_5829().method_1014(0.0625).method_1012(0.0, -0.55, 0.0)).allMatch(class_4971::method_26215);
   }

   private void LAsVoid(String arg1) {
      if (this.J != null && arg1 != null) {
         ClientLog.XAsVoid("BoatFly", "{} after {} ticks: {} anti kick dips, {} server corrections", arg1, this.a, this.t == null ? 0 : this.t.JAsInt(), this.O);
      }

      this.J = null;
      this.t = null;
      this.a = 0L;
      this.O = 0;
      this.X = 0;
      this.o = "Ride a boat";
   }
}

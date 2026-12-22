package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.o5;
import lol.lunexsolutions.pa;
import java.util.Optional;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;

public class TriggerBot extends Module {
   private final NumberSetting a = this.addSetting(new NumberSetting("Delay", "Attack delay (ticks)", 0.0, 0.0, 10.0, 1.0));
   private final BooleanSetting j = this.addSetting(new BooleanSetting("Players Only", "Only attack players", false));
   private final BooleanSetting E = this.addSetting(new BooleanSetting("Smart Delay", "Wait for attack cooldown", true));
   private final pa U = new pa();
   private class_1297 c;
   private String I = "Waiting for a target";
   private long z;

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT);
   }

   @Override
   public void onDisable() {
      this.uAsVoid("Waiting for a target");
      ClientLog.XAsVoid("TriggerBot", "Released target and queued attack");
   }

   private void uAsVoid(String arg1) {
      this.c = null;
      this.U.KAsVoid();
      b_.KAsVoid(this);
      this.VAsVoid(arg1);
   }

   public TriggerBot() {
      super("TriggerBot", "Attack the entity you aim at", Category.COMBAT, -1);
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(131) == 34960751) {
         if (RecoveredRuntimeOperations.m4(this.JAsBoolean(), 0, 1989871379) == 0) {
            this.uAsVoid("Paused: input unavailable");
         } else {
            class_1297 class_1297 = this.LAsEntity();
            if (RecoveredRuntimeOperations.m4(this.aAsBoolean(class_1297), 0, 18107355) == 0) {
               this.uAsVoid("Waiting for a target");
            } else {
               String s = b_.MAsString(class_1297, mc.field_1724.method_55755(), mc.field_1724.method_5720());
               if (s != null) {
                  this.uAsVoid("Waiting: " + s);
               } else {
                  this.c = class_1297;
                  if (RecoveredRuntimeOperations.m4(this.U.bAsBoolean(class_1297, mc.field_1687.method_75260(), this.a.getValue().intValue()), 0, 615139553)
                     == 0) {
                     this.VAsVoid("Waiting for delay");
                  } else if (RecoveredRuntimeOperations.m4(this.E.getValue(), 0, 1753579033) == 0 && !b_.VAsBoolean()) {
                     this.VAsVoid("Waiting for attack cooldown");
                  } else {
                     this.VAsVoid("Ready");
                     b_.tAsVoid(
                        this,
                        class_1297,
                        mc.field_1724.method_55755(),
                        this.E.getValue(),
                        () -> this.JAsBoolean() && this.c == class_1297 && this.aAsBoolean(class_1297),
                        1,
                        () -> {
                           this.U.JAsVoid(class_1297, mc.field_1687.method_75260());
                           this.VAsVoid("Attacked " + class_1297.method_5477().getString());
                        },
                        var1x -> this.VAsVoid("Waiting: " + var1x)
                     );
                  }
               }
            }
         }
      }
   }

   private boolean JAsBoolean() {
      return this.isInGame()
         && b_.jAsBoolean()
         && mc.method_1569()
         && mc.method_18506() == null
         && !mc.field_1724.method_6115()
         && !mc.field_1690.field_1904.method_1434();
   }

   private boolean aAsBoolean(class_1297 arg1) {
      return arg1 instanceof class_1309 class_1309
         && class_1309.method_5805()
         && !arg1.method_31481()
         && arg1.method_73183() == mc.field_1687
         && arg1 != mc.field_1724
         && (!this.j.getValue() || arg1 instanceof class_1657);
   }

   private class_1297 LAsEntity() {
      class_243 class_243 = mc.field_1724.method_33571();
      class_243 class_243x = mc.field_1724.method_5720();
      double d0 = mc.field_1724.method_55755();
      class_243 class_243xx = class_243.method_1019(class_243x.method_1021(d0));
      return jAsEntity(
         mc.field_1724, class_243, class_243x, d0, mc.field_1687.method_8335(mc.field_1724, new class_238(class_243, class_243xx).method_1014(1.0))
      );
   }

   private static class_1297 jAsEntity(class_1297 arg0, class_243 arg1, class_243 arg2, double arg3, Iterable<class_1297> arg5) {
      class_1297 class_1297 = null;
      double d0 = arg3 * arg3 + 1.0E-7;

      for (class_1297 class_1297x : arg5) {
         if (class_1297x != arg0
            && class_1297x.method_5863()
            && !class_1297x.method_7325()
            && !class_1297x.method_31481()
            && class_1297x.method_5668() != arg0.method_5668()) {
            Optional optional = o5.iAsOptional(arg1, arg2, class_1297x.method_5829(), arg3);
            if (!optional.isEmpty()) {
               double d1 = arg1.method_1025((class_243)optional.get());
               if (d1 < d0) {
                  class_1297 = class_1297x;
                  d0 = d1;
               }
            }
         }
      }

      return class_1297;
   }

   private void VAsVoid(String arg1) {
      if (!this.I.equals(arg1)) {
         this.I = arg1;
         long i = System.nanoTime() / 1000000L;
         if (i - this.z >= 1000L) {
            this.z = i;
            ClientLog.XAsVoid("TriggerBot", "{}", arg1);
         }
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(132) != 1970679829) {
         throw new AuthorizationChangedException();
      } else {
         this.uAsVoid("Waiting for a target");
         ClientLog.XAsVoid(
            "TriggerBot", "Fresh body-ray trigger active; delay={}, cooldown={}, players={}", this.a.getValue(), this.E.getValue(), this.j.getValue()
         );
      }
   }

   @Override
   public String getStatus() {
      return this.I;
   }
}

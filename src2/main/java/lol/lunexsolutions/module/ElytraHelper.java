package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.KeybindNames;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.r6;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1802;
import net.minecraft.class_2848;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2848.class_2849;

public final class ElytraHelper extends Module {
   private final KeybindSetting z = this.addSetting(new KeybindSetting("Firework Key", "Hold this key to use hotbar fireworks while gliding", -1));
   private final BooleanSetting V = this.addSetting(new BooleanSetting("Auto Start", "Start gliding when falling with an elytra equipped", true));
   private final BooleanSetting W = this.addSetting(new BooleanSetting("Fast Start", "Use a firework on the first automatic takeoff", true));
   private final BooleanSetting y = this.addSetting(new BooleanSetting("Combat Relaunch", "Jump and relaunch when landing with an elytra equipped", true));
   private final NumberSetting a = this.addSetting(
      new NumberSetting("Relaunch Delay", "Delay after the relaunch jump in milliseconds", 175.0, 0.0, 1000.0, 25.0)
   );
   private final BooleanSetting K = this.addSetting(new BooleanSetting("Relaunch Firework", "Use a firework after the relaunch", true));
   private final BooleanSetting P = this.addSetting(new BooleanSetting("Auto Firework", "Use hotbar fireworks when flight speed drops", false));
   private final NumberSetting A = this.addSetting(new NumberSetting("Delay", "Minimum time between fireworks in milliseconds", 650.0, 100.0, 2000.0, 25.0));
   private final BooleanSetting v = this.addSetting(new BooleanSetting("Only With Target", "Automatic fireworks require the current Kill Aura target", false));
   private final BooleanSetting O = this.addSetting(new BooleanSetting("Only While Gliding", "Automatic fireworks require active gliding", true));
   private class_746 f;
   private class_638 p;
   private class_304 c;
   private boolean J;
   private long h;
   private long g;
   private static boolean Q;
   private int e;
   private int u;
   private boolean l;
   private boolean F;
   private boolean E;
   private boolean m;

   public ElytraHelper() {
      super("ElytraHelper", "Automate elytra takeoff and fireworks", Category.MOVEMENT, -1);
      this.W.visibleWhen(this.V::getValue);
      this.a.visibleWhen(this.y::getValue);
      this.K.visibleWhen(this.y::getValue);
      this.A.visibleWhen(this.P::getValue);
      this.v.visibleWhen(this.P::getValue);
      this.O.visibleWhen(this.P::getValue);
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(498) != 90924031) {
         throw new AuthorizationChangedException();
      } else {
         this.DAsVoid();
         this.f = mc.field_1724;
         this.p = mc.field_1687;
         this.h = System.nanoTime();
      }
   }

   @Override
   public void onDisable() {
      b_.KAsVoid(this);
      this.DAsVoid();
      this.f = null;
      this.p = null;
   }

   private void DAsVoid() {
      this.aAsVoid();
      this.e = 0;
      this.l = false;
      this.F = false;
      this.E = false;
   }

   private void aAsVoid() {
      if (this.m && this.c != null && this.c.method_1434() == this.J) {
         this.c.method_23481(r6.pAsBoolean(this.c));
      }

      this.m = false;
      this.c = null;
   }

   private boolean nAsBoolean() {
      return this.isInGame()
         && mc.field_1724 == this.f
         && mc.field_1687 == this.p
         && r6.VAsBoolean()
         && b_.jAsBoolean()
         && !mc.field_1724.method_31549().field_7479
         && !mc.field_1724.method_5765()
         && !mc.field_1724.method_5799()
         && !mc.field_1724.method_5771()
         && mc.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
         && !this.FAsBoolean();
   }

   private boolean FAsBoolean() {
      AirStuck airstuck = AirStuck.zAsAirStuck();
      ElytraMotion elytramotion = ElytraMotion.vAsElytraMotion();
      return airstuck != null && airstuck.wAsBoolean() || elytramotion != null && elytramotion.ZAsBoolean();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(499) == 1022966416) {
         if (!this.nAsBoolean()) {
            b_.KAsVoid(this);
            this.DAsVoid();
         } else {
            long i = System.nanoTime();
            if (this.e != 0) {
               if (RecoveredRuntimeOperations.m4(mc.field_1724.field_6012, this.u, 1083645384) == 0) {
                  b_.KAsVoid(this);
                  this.DAsVoid();
                  ClientLog.XAsVoid("ElytraHelper", "Takeoff timed out; released jump input");
               } else if (RecoveredRuntimeOperations.m4(this.e, 1, 1164623413) == 0) {
                  if (mc.field_1724.method_24828()) {
                     this.DAsVoid();
                     return;
                  }

                  b_.UAsVoid(this, () -> {
                     if (this.e == 1 && this.nAsBoolean() && !mc.field_1724.method_24828()) {
                        mAsVoid();
                        this.mAsVoid(true);
                        this.e = 2;
                        if (this.E) {
                           DAsVoid(() -> this.h = System.nanoTime());
                        }

                        ClientLog.XAsVoid("ElytraHelper", "Takeoff requested; firework={}", this.E);
                     }
                  }, () -> this.e == 1 && this.nAsBoolean() && !mc.field_1724.method_24828());
               } else {
                  this.aAsVoid();
                  this.e = 0;
                  this.E = false;
               }
            } else if (mc.field_1724.method_24828()) {
               this.l = false;
               if (this.y.getValue() && !this.F) {
                  mc.field_1724.method_6043();
                  this.g = i;
                  this.F = true;
                  ClientLog.XAsVoid("ElytraHelper", "Relaunch jump; waiting {} ms", this.a.getValue());
               }
            } else {
               if (RecoveredRuntimeOperations.m4(this.F, 0, 1605607986) == 0 && !this.y.getValue()) {
                  this.F = false;
               }

               if (RecoveredRuntimeOperations.m4(this.F, 0, 1617290721) == 0) {
                  if (i - this.g >= (long)(this.a.getValue() * 1000000.0)) {
                     this.iAsVoid(this.K.getValue());
                     this.F = false;
                     this.l = true;
                  }
               } else if (this.V.getValue() && !mc.field_1724.method_6128() && mc.field_1724.field_6017 > 0.0) {
                  this.iAsVoid(this.W.getValue() && !this.l);
                  this.l = true;
               } else {
                  int j = mc.field_1724.method_6128() && KeybindNames.sAsBoolean(mc.method_22683().method_4490(), this.z.getValue()) ? 1 : 0;
                  if (j != 0 && i - this.h >= 180000000L) {
                     RAsVoid(
                        this,
                        () -> this.nAsBoolean() && mc.field_1724.method_6128() && KeybindNames.sAsBoolean(mc.method_22683().method_4490(), this.z.getValue()),
                        () -> this.h = System.nanoTime()
                     );
                  } else if (this.P.getValue() && this.PAsBoolean() && i - this.h >= (long)(this.A.getValue() * 1000000.0)) {
                     RAsVoid(this, () -> this.nAsBoolean() && this.PAsBoolean(), () -> this.h = System.nanoTime());
                  }
               }
            }
         }
      }
   }

   private void mAsVoid(boolean arg1) {
      this.c = mc.field_1690.field_1903;
      this.c.method_23481(arg1);
      this.J = arg1;
      this.m = true;
   }

   private void iAsVoid(boolean arg1) {
      this.mAsVoid(false);
      this.E = arg1;
      this.e = 1;
      this.u = mc.field_1724.field_6012 + 3;
   }

   private boolean PAsBoolean() {
      if (this.O.getValue() && !mc.field_1724.method_6128()) {
         return false;
      } else {
         class_1309 class_1309 = pAsLivingEntity();
         if (this.v.getValue() && class_1309 == null) {
            return false;
         } else {
            double d0 = mc.field_1724.method_18798().method_37267() * 20.0;
            return class_1309 == null
               ? d0 <= 22.0
               : !(mc.field_1724.method_5739(class_1309) < 5.0F) || !(d0 > class_1309.method_18798().method_37267() * 20.0 * 0.9);
         }
      }
   }

   static class_1309 pAsLivingEntity() {
      Aura aura = Aura.fAsAura();
      class_1309 class_1309 = aura == null ? null : aura.hAsLivingEntity();
      return class_1309 != null && class_1309.method_5805() && !class_1309.method_31481() && class_1309.method_73183() == getMc().field_1687
         ? class_1309
         : null;
   }

   static void mAsVoid() {
      if (RecoveredRuntimeOperations.m2(500) == 1755936958) {
         getMc().field_1724.method_23669();
         getMc().field_1724.field_3944.method_52787(new class_2848(getMc().field_1724, class_2849.field_12982));
      }
   }

   static void RAsVoid(Module arg0, BooleanSupplier arg1, Runnable arg2) {
      if (RecoveredRuntimeOperations.m2(501) == 1645032053) {
         b_.UAsVoid(arg0, () -> DAsVoid(arg2), arg1);
      }
   }

   static void DAsVoid(Runnable arg0) {
      if (RecoveredRuntimeOperations.m2(502) == 1028839764) {
         class_310 class_310 = getMc();
         if (b_.jAsBoolean() && !class_310.field_1724.method_6115()) {
            class_1661 class_1661 = class_310.field_1724.method_31548();
            int i = -1;

            for (int j = 0; j < 9; j++) {
               if (class_1661.method_5438(j).method_31574(class_1802.field_8639)) {
                  i = j;
                  break;
               }
            }

            if (i < 0) {
               if (!Q) {
                  ClientLog.XAsVoid("ElytraHelper", "Firework unavailable in hotbar");
               }

               Q = true;
            } else {
               Q = false;
               int k = class_1661.method_67532();
               class_1661.method_61496(i);

               try {
                  class_1269 class_1269 = class_310.field_1761.method_2919(class_310.field_1724, class_1268.field_5808);
                  if (class_1269.method_23665()) {
                     class_310.field_1724.method_6104(class_1268.field_5808);
                     arg0.run();
                  }
               } finally {
                  class_1661.method_61496(k);
               }
            }
         }
      }
   }

   @Override
   public String getStatus() {
      return this.e != 0 ? "Takeoff" : (this.F ? "Relaunch" : "");
   }
}

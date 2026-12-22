package lol.lunexsolutions.module;

import com.google.gson.JsonObject;
import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.p5;
import lol.lunexsolutions.r6;
import lol.lunexsolutions.x7;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_3966;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;

public final class AutoClicker extends Module {
   private static AutoClicker O;
   private final ModeSetting N = this.addSetting(
      new ModeSetting("Activation", "Hold each attack/use bind, or click while the module is enabled", "Hold", "Hold", "Automatic")
   );
   private final BooleanSetting a = this.addSetting(new BooleanSetting("Left Click", "Repeat attacks", true));
   private final BooleanSetting S = this.addSetting(new BooleanSetting("Right Click", "Repeat item use and placement", false));
   private final NumberSetting l = this.addSetting(new NumberSetting("CPS", "Maximum left clicks per second", 10.0, 1.0, 20.0, 1.0));
   private final NumberSetting C = this.addSetting(new NumberSetting("Right CPS", "Maximum right clicks per second", 10.0, 1.0, 20.0, 1.0));
   private final BooleanSetting B = this.addSetting(new BooleanSetting("Randomize CPS", "Choose a rate within each button's range after a click", false));
   private final NumberSetting R = this.addSetting(new NumberSetting("Min CPS", "Minimum left rate, capped by CPS", 8.0, 1.0, 20.0, 1.0));
   private final NumberSetting x = this.addSetting(new NumberSetting("Min Right CPS", "Minimum right rate, capped by Right CPS", 8.0, 1.0, 20.0, 1.0));
   private final BooleanSetting m = this.addSetting(new BooleanSetting("Only Weapon", "Only click while holding a weapon", false));
   private final BooleanSetting A = this.addSetting(new BooleanSetting("Wait Cooldown", "Wait for a fully charged attack", false));
   private final BooleanSetting k = this.addSetting(new BooleanSetting("Only Entities", "Left clicks require an entity under your actual aim", false));
   private final BooleanSetting p = this.addSetting(new BooleanSetting("Break Blocks", "Keep native continuous mining while aiming at blocks", true));
   private final x7 y = new x7();
   private final x7 T = new x7();
   private boolean L;
   private boolean j;
   private String H = "Waiting for input";
   private long z;
   private int g;
   private int U;

   public AutoClicker() {
      super("AutoClicker", "Customizable attack and use clicking", Category.COMBAT, -1);
      O = this;
      this.l.visibleWhen(this.a::getValue);
      this.C.visibleWhen(this.S::getValue);
      this.R.visibleWhen(() -> this.a.getValue() && this.B.getValue());
      this.x.visibleWhen(() -> this.S.getValue() && this.B.getValue());
      this.A.visibleWhen(this.a::getValue);
      this.k.visibleWhen(this.a::getValue);
      this.p.visibleWhen(() -> this.a.getValue() && !this.k.getValue());

      for (Setting setting : this.getSettings()) {
         setting.onChanged(arg1 -> this.cAsVoid());
      }
   }

   public static AutoClicker GAsAutoClicker() {
      return O;
   }

   public static void DAsVoid(JsonObject arg0) {
      if (!arg0.has("Right CPS") && arg0.has("CPS")) {
         arg0.add("Right CPS", arg0.get("CPS").deepCopy());
      }
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.k.VANILLA_INPUT);
   }

   public List<Setting<?>> nAsList() {
      return List.of(this.N, this.a, this.S, this.m);
   }

   public List<Setting<?>> LAsList() {
      return List.of(this.l, this.C, this.B, this.R, this.x, this.A);
   }

   public List<Setting<?>> FAsList() {
      return List.of(this.k, this.p);
   }

   private boolean tAsBoolean() {
      return this.isRuntimeActive()
         && this.isInGame()
         && mc.field_1761 != null
         && mc.field_1724.method_5805()
         && !mc.field_1724.method_7325()
         && mc.method_1569()
         && mc.field_1755 == null
         && mc.method_18506() == null
         && (!this.m.getValue() || Reach.dAsBoolean());
   }

   public boolean NAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(186) == 1798696978
         ? this.tAsBoolean() && this.a.getValue() && !mc.field_1724.method_6047().method_57826(class_9334.field_63631)
         : false;
   }

   public boolean jAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(187) == 180729686 ? this.tAsBoolean() && this.S.getValue() : false;
   }

   public boolean gAsBoolean() {
      return this.L;
   }

   private boolean AAsBoolean(boolean arg1) {
      return this.N.pAsBoolean("Automatic") || (arg1 ? mc.field_1690.field_1904 : mc.field_1690.field_1886).method_1434();
   }

   private boolean qAsBoolean() {
      return r6.NAsBoolean("Aura") || p5.NAsP5_Type_u() != p5.Type_u.NONE;
   }

   private boolean qAsBoolean(boolean arg1) {
      return (arg1 ? this.jAsBoolean() : this.NAsBoolean())
         && this.AAsBoolean(arg1)
         && b_.jAsBoolean()
         && !this.qAsBoolean()
         && !mc.field_1724.method_6115()
         && !mc.field_1724.method_3144()
         && (arg1 || !mc.field_1690.field_1904.method_1434());
   }

   public boolean RAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(188) == 127765420
         ? this.jAsBoolean() && this.N.pAsBoolean("Automatic") && !this.qAsBoolean() && b_.jAsBoolean() && mc.field_1724.method_6115()
         : false;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(189) == 809638193) {
         if (this.tAsBoolean() && b_.jAsBoolean() && RecoveredRuntimeOperations.m4(this.qAsBoolean(), 0, 599492079) != 0) {
            long i = System.nanoTime();
            this.H = mc.field_1724.method_6115() ? "Using held item" : "Waiting for input";
            if (!this.qAsBoolean(false)) {
               this.y.YAsVoid();
            }

            if (!this.qAsBoolean(true)) {
               this.T.YAsVoid();
            }

            int j = this.qAsBoolean(true) && this.T.dAsBoolean(i) ? 1 : 0;
            if (j != 0 && RecoveredRuntimeOperations.m4(this.j, 0, 452042327) == 0) {
               this.vAsVoid();
            } else {
               byte b0 = 0;
               if (this.qAsBoolean(false) && this.y.dAsBoolean(i)) {
                  class_239 class_239 = this.vAsHitResult();
                  if (RecoveredRuntimeOperations.m4(class_239 instanceof class_3966, 0, 1038752237) == 0) {
                     class_3966 class_3966 = (class_3966)class_239;
                     if (this.A.getValue() && !b_.VAsBoolean()) {
                        this.H = "Waiting for attack cooldown";
                     } else {
                        class_1297 class_1297 = class_3966.method_17782();
                        b_.tAsVoid(
                           this,
                           class_1297,
                           mc.field_1724.method_55755(),
                           this.A.getValue(),
                           () -> this.qAsBoolean(false) && this.vAsHitResult() instanceof class_3966 class_3966x && class_3966x.method_17782() == class_1297,
                           1,
                           () -> this.RAsVoid(false),
                           var1x -> this.H = "Waiting: " + var1x
                        );
                        b0 = 1;
                     }
                  } else if (class_239.method_17783() == class_240.field_1333 && !this.k.getValue()) {
                     b_.UAsVoid(
                        this,
                        () -> this.cAsVoid(() -> {
                           mc.method_1536();
                           this.RAsVoid(false);
                        }),
                        () -> this.qAsBoolean(false)
                           && !this.k.getValue()
                           && this.vAsHitResult().method_17783() == class_240.field_1333
                           && (!this.A.getValue() || b_.VAsBoolean())
                     );
                     b0 = 1;
                  }
               }

               if (RecoveredRuntimeOperations.m4(j, 0, 1991038384) == 0 && b0 == 0) {
                  this.vAsVoid();
               }
            }
         } else {
            this.cAsVoid();
            this.H = "Paused: camera or input unavailable";
         }
      }
   }

   private void vAsVoid() {
      b_.UAsVoid(this, () -> this.cAsVoid(() -> {
         mc.method_1583();
         this.RAsVoid(true);
      }), () -> this.qAsBoolean(true));
   }

   public void IAsVoid(Consumer<Boolean> arg1, boolean arg2) {
      if (!this.NAsBoolean()) {
         arg1.accept(arg2);
      } else {
         this.cAsVoid(() -> {
            int i = this.qAsBoolean(false) && this.p.getValue() && !this.k.getValue() && mc.field_1765.method_17783() == class_240.field_1332 ? 1 : 0;
            arg1.accept(i != 0);
            if (i != 0) {
               this.H = "Mining";
            }
         });
      }
   }

   private void cAsVoid(Runnable arg1) {
      class_239 class_239 = mc.field_1765;
      boolean flag = this.L;
      mc.field_1765 = this.vAsHitResult();
      this.L = true;

      try {
         arg1.run();
      } finally {
         mc.field_1765 = class_239;
         this.L = flag;
      }
   }

   private class_239 vAsHitResult() {
      return mc.field_1724.method_76762(1.0F, mc.field_1724);
   }

   private void RAsVoid(boolean arg1) {
      long i = System.nanoTime();
      double d0 = (arg1 ? this.C : this.l).getValue();
      double d1 = this.B.getValue() ? (arg1 ? this.x : this.R).getValue() : d0;
      (arg1 ? this.T : this.y).CAsVoid(i, d1, d0, ThreadLocalRandom.current().nextDouble());
      if (arg1) {
         this.U++;
      } else {
         this.g++;
      }

      this.j = !arg1;
      this.H = arg1 ? "Using" : "Clicking";
      if (i - this.z >= 1000000000L) {
         this.z = i;
         ClientLog.XAsVoid("AutoClicker", "Native clicks: left={}, right={}; activation={}", this.g, this.U, this.N.getValue());
      }
   }

   private void cAsVoid() {
      this.y.YAsVoid();
      this.T.YAsVoid();
      b_.KAsVoid(this);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(190) != 780702228) {
         throw new AuthorizationChangedException();
      } else {
         this.cAsVoid();
         this.g = this.U = 0;
         this.z = 0L;
         this.j = false;
         this.H = "Waiting for input";
         ClientLog.XAsVoid(
            "AutoClicker",
            "Enabled: activation={}, left={} CPS, right={} CPS, cooldown={}",
            this.N.getValue(),
            this.l.getValue(),
            this.C.getValue(),
            this.A.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.cAsVoid();
      this.H = "Waiting for input";
      ClientLog.XAsVoid("AutoClicker", "Released pending clicks and button timers");
   }

   @Override
   public String getStatus() {
      return this.H;
   }
}

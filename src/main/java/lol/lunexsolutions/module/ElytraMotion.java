package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.ModuleKeyBinding;
import java.util.Set;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class ElytraMotion extends Module {
   private static ElytraMotion A;
   private final NumberSetting a = this.addSetting(new NumberSetting("Distance", "Distance from your eyes to the Kill Aura target", 3.0, 0.1, 6.0, 0.1));
   private final BooleanSetting u = this.addSetting(new BooleanSetting("Swap Chestplate", "Equip a chestplate while holding near the target", true));
   private final BooleanSetting o = this.addSetting(new BooleanSetting("Use Firework", "Use a hotbar firework when returning to flight", true));
   private final BooleanSetting J = this.addSetting(new BooleanSetting("Legit", "Retained reference preference; takeoff uses normal client actions", false));
   private class_746 c;
   private class_746 k;
   private class_638 t;
   private class_638 I;
   private int x = -1;
   private class_1799 g = class_1799.field_8037;
   private class_1799 l = class_1799.field_8037;
   private boolean Q;
   private boolean e;

   public ElytraMotion() {
      super("ElytraMotion", "Stay near your Kill Aura target with elytra", Category.MOVEMENT, -1);
      A = this;
      this.o.visibleWhen(this.u::getValue);
      this.J.visibleWhen(() -> false);
   }

   public static ElytraMotion vAsElytraMotion() {
      return A;
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.CONSTRAINT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
   }

   private boolean lAsBoolean() {
      class_1309 class_1309 = ElytraHelper.pAsLivingEntity();
      return class_1309 != null && Lunexheadles.field_1724.method_33571().method_1022(class_1309.method_73189()) < this.a.getValue();
   }

   public boolean ZAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive()
            && this.OAsBoolean()
            && ModuleKeyBinding.VAsBoolean()
            && !Lunexheadles.field_1724.method_5765()
            && this.lAsBoolean()
            && (this.x >= 0 && this.qAsBoolean() || Lunexheadles.field_1724.method_6128())
         : false;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.Q = false;
         this.e = false;
         this.JDoubleOps();
         this.c = Lunexheadles.field_1724;
         this.t = Lunexheadles.field_1687;
      }
   }

   private boolean OAsBoolean() {
      return this.isInGame() && Lunexheadles.field_1724 == this.c && Lunexheadles.field_1687 == this.t;
   }

   private boolean qAsBoolean() {
      return this.isInGame() && Lunexheadles.field_1724 == this.k && Lunexheadles.field_1687 == this.I;
   }

   @Override
   public void onDisable() {
      b_.RenderKStage(this);
      if (this.RAsBoolean() && this.oAsBoolean()) {
         this.mAsVoid();
      } else if (this.x >= 0) {
         ClientLog.oAsVoid("ElytraMotion", "Cleanup kept current equipment: owned swap no longer verifiable");
      }

      this.Q = false;
      this.e = false;
      this.JDoubleOps();
      this.c = null;
      this.t = null;
   }

   @Override
   public void onTick() {
      if (true) {
         if (!this.OAsBoolean()) {
            b_.RenderKStage(this);
            this.Q = false;
            this.e = false;
            this.JDoubleOps();
         } else if (ModuleKeyBinding.VAsBoolean()) {
            if (this.x >= 0 && !this.RAsBoolean()) {
               this.JDoubleOps();
               this.Q = false;
               ClientLog.XVoidOps("ElytraMotion", "Equipment changed externally; released swap ownership");
            }

            boolean flag = this.ZAsBoolean();
            if (flag) {
               Lunexheadles.field_1724.method_18799(class_243.field_1353);
               if (!this.Q) {
                  ClientLog.XVoidOps("ElytraMotion", "Holding near Aura target");
               }

               this.Q = true;
               if (this.u.getValue()
                  && ((this.x) >= 0 ? 1 : 0) == 0
                  && Lunexheadles.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
                  && this.jAsBoolean()) {
                  b_.UAsVoid(
                     this,
                     this::sAsVoid,
                     () -> this.ZAsBoolean()
                        && this.u.getValue()
                        && this.jAsBoolean()
                        && Lunexheadles.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
                  );
               }
            } else {
               if (!((this.Q) ? 1 : 0) == 0) {
                  this.Q = false;
                  this.e = this.x >= 0;
                  ClientLog.XVoidOps("ElytraMotion", "Target left hold range; restoring flight");
               }

               if (this.x >= 0 && this.jAsBoolean()) {
                  b_.UAsVoid(this, this::mAsVoid, () -> !this.ZAsBoolean() && this.RAsBoolean() && this.jAsBoolean());
               } else if (!((this.e) ? 1 : 0) == 0 && ((this.x) >= 0 ? 1 : 0) == 0) {
                  if (!this.VAsBoolean()) {
                     this.e = false;
                     return;
                  }

                  b_.UAsVoid(this, () -> {
                     if (this.VAsBoolean()) {
                        ElytraHelper.mAsVoid();
                        if (this.o.getValue()) {
                           ElytraHelper.DAsVoid(() -> {});
                        }

                        this.e = false;
                        ClientLog.XVoidOps("ElytraMotion", "Flight restored; firework={}", this.o.getValue());
                     }
                  }, this::VAsBoolean);
               }
            }
         }
      }
   }

   private boolean VAsBoolean() {
      AirStuck airstuck = AirStuck.zAsAirStuck();
      return this.OAsBoolean()
         && ModuleKeyBinding.VAsBoolean()
         && b_.jAsBoolean()
         && !Lunexheadles.field_1724.method_31549().field_7479
         && !Lunexheadles.field_1724.method_24828()
         && !Lunexheadles.field_1724.method_5799()
         && !Lunexheadles.field_1724.method_5771()
         && !Lunexheadles.field_1724.method_5765()
         && !this.lAsBoolean()
         && Lunexheadles.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)
         && (airstuck == null || !airstuck.wAsBoolean());
   }

   private boolean jAsBoolean() {
      return this.oAsBoolean() && b_.jAsBoolean();
   }

   private boolean oAsBoolean() {
      return this.OAsBoolean()
         && Lunexheadles.field_1761 != null
         && Lunexheadles.field_1724.method_5805()
         && !Lunexheadles.field_1724.method_6115()
         && Lunexheadles.field_1724.field_7512 == Lunexheadles.field_1724.field_7498
         && Lunexheadles.field_1724.field_7498.method_34255().method_7960();
   }

   private void sAsVoid() {
      int i = this.FAsInt();
      if (i >= 0) {
         class_1799 class_1799 = Lunexheadles.field_1724.method_6118(class_1304.field_6174).method_7972();
         class_1799 class_1799x = Lunexheadles.field_1724.field_7498.method_7611(i).method_7677().method_7972();
         this.bAsVoid(i);
         if (class_1799.method_31577(Lunexheadles.field_1724.method_6118(class_1304.field_6174), class_1799x)
            && class_1799.method_31577(Lunexheadles.field_1724.field_7498.method_7611(i).method_7677(), class_1799)) {
            this.x = i;
            this.g = class_1799;
            this.l = class_1799x;
            this.k = Lunexheadles.field_1724;
            this.I = Lunexheadles.field_1687;
            ClientLog.XVoidOps("ElytraMotion", "Equipped chestplate from slot {}", i);
         } else {
            ClientLog.oAsVoid("ElytraMotion", "Chest swap prediction differed; kept current equipment");
         }
      }
   }

   private int FAsInt() {
      class_1792[] aclass_1792 = new class_1792[]{
         class_1802.field_22028, class_1802.field_8058, class_1802.field_8523, class_1802.field_8678, class_1802.field_8873, class_1802.field_8577
      };

      for (int i = 9; i < 45; i++) {
         for (class_1792 class_1792 : aclass_1792) {
            if (Lunexheadles.field_1724.field_7498.method_7611(i).method_7677().method_31574(class_1792)) {
               return i;
            }
         }
      }

      return -1;
   }

   private boolean RAsBoolean() {
      return this.x >= 0
         && this.qAsBoolean()
         && NAsBoolean(Lunexheadles.field_1724.method_6118(class_1304.field_6174), this.l)
         && NAsBoolean(Lunexheadles.field_1724.field_7498.method_7611(this.x).method_7677(), this.g);
   }

   private static boolean NAsBoolean(class_1799 arg0, class_1799 arg1) {
      class_1799 class_1799 = arg0.method_7972();
      class_1799.method_7974(arg1.method_7919());
      return class_1799.method_7973(class_1799, arg1);
   }

   private void mAsVoid() {
      if (this.RAsBoolean() && this.oAsBoolean()) {
         this.bAsVoid(this.x);
         if (Lunexheadles.field_1724.method_6118(class_1304.field_6174).method_31574(class_1802.field_8833)) {
            ClientLog.XVoidOps("ElytraMotion", "Restored owned elytra");
            this.JDoubleOps();
         } else {
            ClientLog.oAsVoid("ElytraMotion", "Elytra restore prediction differed; retaining ownership for retry");
         }
      }
   }

   private void bAsVoid(int arg1) {
      int i = Lunexheadles.field_1724.field_7498.field_7763;
      Lunexheadles.field_1761.method_2906(i, arg1, 0, class_1713.field_7790, Lunexheadles.field_1724);
      Lunexheadles.field_1761.method_2906(i, 6, 0, class_1713.field_7790, Lunexheadles.field_1724);
      Lunexheadles.field_1761.method_2906(i, arg1, 0, class_1713.field_7790, Lunexheadles.field_1724);
   }

   private void JDoubleOps() {
      this.x = -1;
      this.g = class_1799.field_8037;
      this.l = class_1799.field_8037;
      this.k = null;
      this.I = null;
   }

   @Override
   public String getStatus() {
      return this.Q ? "Holding" : (this.e ? "Resume" : "");
   }
}

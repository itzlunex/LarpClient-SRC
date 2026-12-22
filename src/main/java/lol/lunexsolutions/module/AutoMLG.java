package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerInteractionManagerAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.MinecraftClientAccessor;
import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.Pg;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_12206;
import net.minecraft.class_1268;
import net.minecraft.class_1656;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class AutoMLG extends Module {
   public static final float t = 89.5F;
   public static final double H = -0.6;
   public static final int w = 3;
   public static final int o = 40;
   private final NumberSetting X = this.addSetting(new NumberSetting("Fall Distance", "Blocks fallen before the water bucket is readied", 8.0, 3.0, 40.0, 1.0));
   private final BooleanSetting j = this.addSetting(new BooleanSetting("Pick Up", "Pick the water back up after landing", true));
   private final Pg A = new Pg(this);
   private AutoMLG.Type_c d = AutoMLG.Type_c.IDLE;
   private class_746 e;
   private class_638 g;
   private float l;
   private int r;
   private String k = "Ready";

   public AutoMLG() {
      super("Auto MLG", "Place water below you before a long fall lands", Category.MOVEMENT, -1);
   }

   public static boolean wAsBoolean(boolean arg0, boolean arg1, double arg2, double arg4, double arg6) {
      return !arg0 && !arg1 && arg2 >= arg6 && arg4 < -0.6;
   }

   public static boolean lAsBoolean(boolean arg0, boolean arg1, int arg2) {
      return (arg0 || arg1) && arg2 >= 3;
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.VANILLA_INPUT, lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? this.k : "";
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.tAsVoid();
         this.e = Lunexheadles.field_1724;
         this.g = Lunexheadles.field_1687;
         this.k = "Ready";
         ClientLog.GenericVoidOps("AutoMLG", "Enabled; fall distance {} blocks, pick up={}", this.X.getValue().intValue(), this.j.getValue());
      }
   }

   @Override
   public void onDisable() {
      b_.RenderKStage(this);
      if (this.d != AutoMLG.Type_c.IDLE && this.e != null && this.e == getMc().field_1724) {
         this.A.vAsVoid(Lunexheadles, true);
         this.e.method_36457(this.l);
      }

      this.tAsVoid();
      this.e = null;
      this.g = null;
   }

   private void tAsVoid() {
      b_.RenderKStage(this);
      this.d = AutoMLG.Type_c.IDLE;
      this.r = 0;
   }

   private boolean FAsBoolean() {
      AuraCombatState.Type_u AuraCombatState$type_u = AuraCombatState.AuraCombatState();
      return !b_.jAsBoolean() || Lunexheadles.field_1755 != null || AuraCombatState$type_u != AuraCombatState.Type_u.NONE;
   }

   @Override
   public void onTick() {
      if (true) {
         if (this.e != Lunexheadles.field_1724 || this.g != Lunexheadles.field_1687) {
            this.A.vAsVoid(getMc(), false);
            this.tAsVoid();
            this.e = Lunexheadles.field_1724;
            this.g = Lunexheadles.field_1687;
         }

         if (((this.FAsBoolean()) == 0 ? 1 : 0) == 0) {
            if (this.d != AutoMLG.Type_c.IDLE) {
               this.k = "Paused";
            }
         } else {
            switch (this.d) {
               case IDLE:
                  this.QAsVoid();
                  break;
               case ARMED:
                  this.NAsVoid();
                  break;
               case PICKUP:
                  this.hAsVoid();
                  break;
               case RESTORE:
                  this.mAsVoid();
            }
         }
      }
   }

   private void QAsVoid() {
      class_1656 class_1656 = this.e.method_31549();
      if (!class_1656.field_7479
         && !class_1656.field_7480
         && !this.e.method_6128()
         && !this.e.method_5765()
         && wAsBoolean(this.e.method_24828(), this.e.method_5799(), this.e.field_6017, this.e.method_18798().field_1351, this.X.getValue())) {
         if (BlockPlacementController.qAsInt(class_1802.field_8705, true) == -1) {
            this.k = "No water bucket in hotbar or hands";
         } else if ((Boolean)this.g.method_75728().method_75697(class_12206.field_63755, this.e.method_24515())) {
            this.k = "Water evaporates here";
         } else {
            this.l = this.e.method_36455();
            this.r = 0;
            this.d = AutoMLG.Type_c.ARMED;
            this.k = "Falling";
            this.BAsHand(class_1802.field_8705);
            ClientLog.XVoidOps(
               "AutoMLG",
               "Armed after {} blocks AtEStateHelper {} blocks per tick",
               String.format(Locale.ROOT, "%.1f", this.e.field_6017),
               String.format(Locale.ROOT, "%.2f", this.e.method_18798().field_1351)
            );
            this.NAsVoid();
         }
      }
   }

   private void NAsVoid() {
      if (!this.e.method_24828() && !this.e.method_5799() && !(this.e.field_6017 <= 0.0)) {
         this.EmptyActionMarker();
         this.k = "Falling";
         if (this.sAsVec3d(this.e.method_36454(), 89.5F) != null) {
            b_.UAsVoid(this, this::XVoidOps, this::cAsBoolean);
         }
      } else {
         this.d = AutoMLG.Type_c.RESTORE;
         this.mAsVoid();
      }
   }

   private void hAsVoid() {
      this.EmptyActionMarker();
      this.r++;
      if (this.r > 40) {
         this.k = "Pick up timed out";
         this.d = AutoMLG.Type_c.RESTORE;
      } else if (lAsBoolean(this.e.method_24828(), this.e.method_5799(), this.r)) {
         b_.UAsVoid(this, this::yAsVoid, () -> this.d == AutoMLG.Type_c.PICKUP && this.NAsBoolean(class_1802.field_8550));
      }
   }

   private void mAsVoid() {
      int i = this.e.method_31548().method_67532();
      this.A.vAsVoid(Lunexheadles, true);
      if (Lunexheadles.field_1761 != null && i != this.e.method_31548().method_67532()) {
         ((ClientPlayerInteractionManagerAccessor)Lunexheadles.field_1761).syncCarriedItem();
      }

      PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.AUTOMLG, this.e.method_36454(), this.l, 1.0);
      this.tAsVoid();
      this.k = "Ready";
   }

   private void EmptyActionMarker() {
      PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.AUTOMLG, this.e.method_36454(), 89.5F, 1.0);
   }

   private class_243 sAsVec3d(float arg1, float arg2) {
      class_243 class_243 = this.e.method_33571();
      class_243 class_243x = class_243.method_1019(class_243.method_1030(arg2, arg1).method_1021(this.e.method_55754()));
      class_3965 class_3965 = this.g.method_17742(new class_3959(class_243, class_243x, class_3960.field_17559, class_242.field_1348, this.e));
      return class_3965.method_17783() == class_240.field_1332 ? class_3965.method_17784() : null;
   }

   private boolean cAsBoolean() {
      return this.d == AutoMLG.Type_c.ARMED
         && !this.e.method_24828()
         && !this.e.method_5799()
         && Math.abs(this.e.method_36455() - 89.5F) < 0.5F
         && !this.e.method_6115()
         && this.NAsBoolean(class_1802.field_8705)
         && this.sAsVec3d(this.e.method_36454(), this.e.method_36455()) != null;
   }

   private boolean NAsBoolean(class_1792 arg1) {
      int i = BlockPlacementController.qAsInt(arg1, true);
      return i == -2 || i >= 0 && (i == this.e.method_31548().method_67532() || Pg.yAsBoolean(this));
   }

   private class_1268 BAsHand(class_1792 arg1) {
      int i = BlockPlacementController.qAsInt(arg1, true);
      if (i == -2) {
         return class_1268.field_5810;
      } else if (i < 0) {
         return null;
      } else {
         return i != this.e.method_31548().method_67532() && !this.A.uAsBoolean(this.e, i) ? null : net.minecraft.class_1268.field_5808;
      }
   }

   private boolean AAsBoolean(class_1792 arg1) {
      class_1268 class_1268 = this.BAsHand(arg1);
      if (class_1268 == null) {
         return false;
      } else {
         boolean flag = Lunexheadles.field_1761.method_2919(this.e, class_1268).method_23665();
         if (flag) {
            this.e.method_6104(class_1268);
            ((MinecraftClientAccessor)Lunexheadles).useDelay(4);
         }

         return flag;
      }
   }

   private void XVoidOps() {
      if (this.cAsBoolean()) {
         if (!this.AAsBoolean(class_1802.field_8705)) {
            this.k = "Water placement rejected";
         } else {
            this.d = this.j.getValue() ? AutoMLG.Type_c.PICKUP : AutoMLG.Type_c.RESTORE;
            this.r = 0;
            this.k = "Water placed";
            ClientLog.XVoidOps("AutoMLG", "Water placed after {} blocks", String.format(Locale.ROOT, "%.1f", this.e.field_6017));
         }
      }
   }

   private void yAsVoid() {
      boolean flag = this.AAsBoolean(class_1802.field_8550);
      this.k = flag ? "Water picked up" : "Pick up rejected";
      this.d = AutoMLG.Type_c.RESTORE;
      ClientLog.XVoidOps("AutoMLG", "Pick up {}", flag ? "requested" : "rejected locally");
   }

   public static enum Type_c {
      IDLE,
      ARMED,
      PICKUP,
      RESTORE;
   }
}

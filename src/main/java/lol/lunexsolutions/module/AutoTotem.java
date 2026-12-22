package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerEntityAccessor;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.AtEStateHelper;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.PlayerActionHandler;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10185;
import net.minecraft.class_156;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2815;
import net.minecraft.class_2846;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_746;
import net.minecraft.class_2846.class_2847;

public final class AutoTotem extends Module {
   private static AutoTotem J;
   private Object m;
   private Object G;
   private long e = -9223372036854775808L;
   private final ModeSetting W = this.addSetting(new ModeSetting("Mode", "When to protect your offhand", "Health", "Health", "Always"));
   private final NumberSetting p = this.addSetting(
      new NumberSetting("Health", "Equip AtEStateHelper or below this health; an empty offhand is always protected", 10.0, 1.0, 20.0, 0.5)
   );
   private final BooleanSetting j = this.addSetting(new BooleanSetting("Include Absorption", "Count absorption hearts when comparing health", false));
   private final ModeSetting F = this.addSetting(new ModeSetting("Swap Mode", "Route from inventory to offhand", "Direct", "Direct", "Hotbar"));
   private final ModeSetting c = this.addSetting(
      new ModeSetting(
         "Swap Style", "Legit stops and clicks like a player in the inventory; Instant clicks AtEStateHelper once and gets flagged", "Legit", "Legit", "Instant"
      )
   );
   private final NumberSetting y = this.addSetting(
      new NumberSetting("Click Delay", "Shortest pause in milliseconds before each legit inventory step", 100.0, 0.0, 1000.0, 10.0)
   );
   private final NumberSetting Z = this.addSetting(
      new NumberSetting("Click Delay Max", "Longest pause in milliseconds before each legit inventory step", 200.0, 0.0, 1000.0, 10.0)
   );
   private final BooleanSetting t = this.addSetting(
      new BooleanSetting("Offhand Key", "Equip hotbar totems with the swap hands key, which works while moving", true)
   );
   private final BooleanSetting w = this.addSetting(
      new BooleanSetting("Open Inventory", "Show the inventory during legit clicks, which also stops camera turns", false)
   );
   private final NumberSetting V = this.addSetting(new NumberSetting("Delay", "Milliseconds before equipping", 0.0, 0.0, 1000.0, 10.0));
   private final NumberSetting I = this.addSetting(
      new NumberSetting("Random Delay", "Maximum additional milliseconds, sampled once per equip", 0.0, 0.0, 1000.0, 10.0)
   );
   private final BooleanSetting D = this.addSetting(
      new BooleanSetting("Hotbar Refill", "Keep spare totems in empty hotbar slots without replacing items", false)
   );
   private final NumberSetting X = this.addSetting(
      new NumberSetting("Hotbar Reserves", "Desired number of hotbar slots holding spare totems", 1.0, 1.0, 9.0, 1.0)
   );
   private final BooleanSetting C = this.addSetting(new BooleanSetting("In Inventory", "Allow swaps in the survival inventory when the cursor is empty", true));
   private final AtEStateHelper.Type_s K = new AtEStateHelper.Type_s();
   private final AtEStateHelper.Type_a q = new AtEStateHelper.Type_a();
   private final AtEStateHelper.Type_r v = new AtEStateHelper.Type_r();
   private class_746 k;
   private Object A;
   private class_437 r;
   private boolean d;

   public AutoTotem() {
      super("AutoTotem", "Automatically equip offhand totems", Category.COMBAT, -1);
      J = this;
      this.p.visibleWhen(() -> this.W.pAsBoolean("Health"));
      this.j.visibleWhen(() -> this.W.pAsBoolean("Health"));
      this.X.visibleWhen(this.D::getValue);
      this.y.WAsNumberSetting(this.Z).displayName("Click Delay");
      this.y.visibleWhen(() -> this.c.pAsBoolean("Legit"));
      this.Z.visibleWhen(() -> this.c.pAsBoolean("Legit"));
      this.t.visibleWhen(() -> this.c.pAsBoolean("Legit"));
      this.w.visibleWhen(() -> this.c.pAsBoolean("Legit"));
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.K.ChunkRegionHelper();
         this.m = this.G = null;
         this.lAsVoid();
      }
   }

   @Override
   public void onDisable() {
      this.PlayerActionHandler("module disabled", true);
      this.K.ChunkRegionHelper();
      this.m = this.G = null;
   }

   public static boolean TAsBoolean(class_746 arg0) {
      if (J != null && PetMaterialCache.isEnabled() && true) {
         AutoTotem autototem = J;
         return autototem != null && arg0 != null && autototem.q.pAsBoolean() && autototem.k == arg0 && autototem.isRuntimeActive();
      } else {
         return false;
      }
   }

   public static boolean NAsBoolean() {
      return sAsBoolean(false);
   }

   public static boolean IAsBoolean() {
      return sAsBoolean(true);
   }

   private static boolean sAsBoolean(boolean arg0) {
      AutoTotem autototem = J;
      if (autototem != null && autototem.isRuntimeActive()) {
         class_310 class_310 = getMc();
         class_746 class_746 = class_310.field_1724;
         if (class_746 == null || autototem.k != class_746 || !autototem.v.iAsBoolean() && (!autototem.q.pAsBoolean() || arg0)) {
            if (class_746 != null
               && class_310.field_1687 != null
               && class_746.method_5805()
               && !class_746.method_7325()
               && !AuraCombatState.oAsBoolean()
               && class_746.field_7512 == class_746.field_7498
               && class_746.field_7498.method_34255().method_7960()
               && (class_310.field_1755 == null || autototem.C.getValue() && class_310.field_1755 instanceof class_490)) {
               if (arg0 && !autototem.F.pAsBoolean("Hotbar")) {
                  return false;
               } else if (autototem.m == class_746 && autototem.G == class_310.field_1687 && class_156.method_658() - autototem.e < 100L) {
                  return true;
               } else {
                  boolean flag = AtEStateHelper.oAsBoolean(
                     class_746.method_6079().method_31574(class_1802.field_8288),
                     class_746.method_6079().method_7960(),
                     autototem.W.pAsBoolean("Always"),
                     class_746.method_6032(),
                     class_746.method_6067(),
                     autototem.j.getValue(),
                     autototem.p.getValue()
                  );
                  long i = 0L;
                  int j = 0;

                  for (int k = 0; k < 36; k++) {
                     class_1799 class_1799 = class_746.method_31548().method_5438(k);
                     if (class_1799.method_31574(class_1802.field_8288)) {
                        i |= 1L << k;
                     } else if (k < 9 && class_1799.method_7960()) {
                        j |= 1 << k;
                     }
                  }

                  return AtEStateHelper.rAsAt_Type_e(i, j, flag, autototem.F.pAsBoolean("Hotbar"), autototem.D.getValue(), autototem.X.getValue().intValue()) != null;
               }
            } else {
               return false;
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public void onTick() {
      if (true) {
         if (this.k != null && (this.k != Lunexheadles.field_1724 || this.A != Lunexheadles.field_1687)) {
            ClientLog.XVoidOps("AutoTotem", "Player or world changed during a swap; state dropped without packets");
            this.lAsVoid();
         }

         if (this.isInGame()
            && Lunexheadles.field_1761 != null
            && ((Lunexheadles.field_1724.method_5805()) == 0 ? 1 : 0) == 0
            && !Lunexheadles.field_1724.method_7325()
            && !AuraCombatState.oAsBoolean()
            && Lunexheadles.field_1724.field_7512 == Lunexheadles.field_1724.field_7498
            && Lunexheadles.field_1724.field_7498.method_34255().method_7960()
            && this.EAsBoolean(Lunexheadles.field_1755)) {
            long i = class_156.method_658();
            boolean flag = this.d;
            this.d = Lunexheadles.field_1724.method_6115();
            if (this.v.iAsBoolean()) {
               this.cAsVoid(i, flag);
            } else if (((this.q.pAsBoolean()) == 0 ? 1 : 0) == 0) {
               this.VAsVoid(i);
            } else {
               boolean flag1 = this.CAsBoolean();
               if (!flag1) {
                  this.K.TextStyleHelper();
               }

               AtEStateHelper.Type_e AtEStateHelper$type_e = this.rAsAt_Type_e(flag1);
               if (AtEStateHelper$type_e == null) {
                  this.K.TextStyleHelper();
               } else {
                  if (!flag1) {
                     if (!this.K.nAsBoolean(i)) {
                        return;
                     }
                  } else {
                     double d0;
                     int j = ((this.K.lAsBoolean()) != 0 ? 1 : 0) == 0
                           && (((d0 = this.I.getValue() - 0.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1)) <= 0 ? 1 : 0) == 0
                        ? ThreadLocalRandom.current().nextInt(this.I.getValue().intValue() + 1)
                        : 0;
                     if (!this.K.eAsBoolean(i, this.V.getValue().intValue() + j)) {
                        return;
                     }
                  }

                  if (!this.eAsBoolean(AtEStateHelper$type_e)) {
                     this.K.TextStyleHelper();
                  } else if (this.c.pAsBoolean("Legit")) {
                     this.dAsVoid(i, AtEStateHelper$type_e, flag1);
                  } else {
                     class_1723 class_1723 = Lunexheadles.field_1724.field_7498;
                     Lunexheadles.field_1761.method_2906(class_1723.field_7763, AtEStateHelper$type_e.menuSlot(), AtEStateHelper$type_e.button(), class_1713.field_7791, Lunexheadles.field_1724);
                     this.m = Lunexheadles.field_1724;
                     this.G = Lunexheadles.field_1687;
                     this.e = i;
                     this.K.cAsVoid(i, AtEStateHelper$type_e.equips());
                  }
               }
            }
         } else {
            this.PlayerActionHandler("context changed", true);
            this.K.TextStyleHelper();
         }
      }
   }

   private void dAsVoid(long arg1, AtEStateHelper.Type_e arg3, boolean arg4) {
      class_437 class_437 = Lunexheadles.field_1755;
      if (arg3.equips() && arg3.source() < 9 && this.t.getValue() && class_437 == null) {
         if (!Lunexheadles.field_1724.method_6115()) {
            this.k = Lunexheadles.field_1724;
            this.A = Lunexheadles.field_1687;
            int j = Lunexheadles.field_1724.method_31548().method_67532();
            this.v.QAsVoid(arg1, j, arg3.source(), this.hAsInt());
            ClientLog.XVoidOps("AutoTotem", "Swap hands route: hotbar {} to offhand, selected slot {}", arg3.source() + 1, j + 1);
            this.cAsVoid(arg1, Lunexheadles.field_1724.method_6115());
         }
      } else if (arg4 || class_437 != null || this.EAsBoolean()) {
         this.k = Lunexheadles.field_1724;
         this.A = Lunexheadles.field_1687;
         int i = class_437 == null ? 1 : 0;
         this.q.GenericVoidOps(arg1, i != 0);
         if (i != 0 && this.w.getValue()) {
            this.r = new class_490(Lunexheadles.field_1724);
            Lunexheadles.method_1507(this.r);
         }

         ClientLog.XVoidOps(
            "AutoTotem",
            "Inventory visit for {} from slot {}: {}, waiting for idle input and no sprint",
            arg4 ? "equip" : "refill",
            arg3.source(),
            i != 0 ? (this.w.getValue() ? "opened the inventory" : "silent visit") : "player inventory already open"
         );
         this.VAsVoid(arg1);
      }
   }

   private void VAsVoid(long arg1) {
      if (this.r != null && Lunexheadles.field_1755 != this.r) {
         ClientLog.XVoidOps("AutoTotem", "Opened inventory was closed after {} clicks; visit ended", this.q.PAsInt());
         this.r = null;
         this.q.XVoidOps();
         this.bAsVoid();
      } else if (this.q.LAsBoolean(arg1)) {
         ClientLog.oAsVoid("AutoTotem", "Inventory visit timed out in stage {}; closing and releasing input", this.q.iAsAt_Type_a_Type_u());
         this.PlayerActionHandler("timed out", true);
      } else {
         boolean flag = this.EAsBoolean();
         switch (this.q.iAsAt_Type_a_Type_u()) {
            case STOPPING:
               if (this.q.PAsBoolean(arg1, flag, this.hAsInt())) {
                  ClientLog.XVoidOps("AutoTotem", "Server has idle input and no sprint; first click after a human pause");
               }
               break;
            case CLICKING:
               if (!this.q.mAsBoolean(arg1, flag)) {
                  return;
               }

               AtEStateHelper.Type_e AtEStateHelper$type_e = this.rAsAt_Type_e(this.CAsBoolean());
               if (AtEStateHelper$type_e != null && this.eAsBoolean(AtEStateHelper$type_e)) {
                  class_1723 class_1723 = Lunexheadles.field_1724.field_7498;
                  Lunexheadles.field_1761.method_2906(class_1723.field_7763, AtEStateHelper$type_e.menuSlot(), AtEStateHelper$type_e.button(), class_1713.field_7791, Lunexheadles.field_1724);
                  this.m = Lunexheadles.field_1724;
                  this.G = Lunexheadles.field_1687;
                  this.e = arg1;
                  this.K.cAsVoid(arg1, AtEStateHelper$type_e.equips());
                  this.q.xAsVoid(arg1, this.hAsInt());
                  ClientLog.XVoidOps(
                     "AutoTotem",
                     "Clicked slot {} to {} (state {})",
                     AtEStateHelper$type_e.menuSlot(),
                     AtEStateHelper$type_e.button() == 40 ? "offhand" : "hotbar " + (AtEStateHelper$type_e.button() + 1),
                     class_1723.method_37421()
                  );
                  break;
               }

               if (this.q.dAsBoolean(arg1, this.hAsInt())) {
                  ClientLog.XVoidOps("AutoTotem", "Clicks done ({}); closing the inventory after a pause", this.q.PAsInt());
               } else {
                  ClientLog.XVoidOps("AutoTotem", "Visit ended after {} clicks", this.q.PAsInt());
                  this.eAsVoid();
               }

               return;
            case CLOSING:
               if (!this.q.gAsBoolean(arg1, flag)) {
                  return;
               }

               this.pAsVoid();
               ClientLog.XVoidOps("AutoTotem", "Closed the inventory while still; input released");
               this.eAsVoid();
               break;
            default:
               this.eAsVoid();
         }
      }
   }

   private void cAsVoid(long arg1, boolean arg3) {
      class_746 class_746 = Lunexheadles.field_1724;
      class_1661 class_1661 = class_746.method_31548();
      if (this.v.kAsBoolean(arg1)) {
         ClientLog.oAsVoid("AutoTotem", "Swap hands route timed out in stage {}", this.v.aAsAt_Type_r_Type_v());
         this.PlayerActionHandler("timed out", true);
      } else if (this.v.fAsBoolean(arg1)) {
         int i = this.v.PAsInt();
         switch (this.v.aAsAt_Type_r_Type_v()) {
            case SELECT:
               if (!class_1661.method_5438(i).method_31574(class_1802.field_8288) || class_746.method_6079().method_31574(class_1802.field_8288)) {
                  ClientLog.XVoidOps("AutoTotem", "Hotbar totem moved before selection; route cancelled");
                  this.v.oAsVoid();
                  this.bAsVoid();
                  return;
               }

               if (arg3 || class_746.method_6115()) {
                  return;
               }

               class_1661.method_61496(i);
               this.v.mAsVoid(arg1, this.hAsInt());
               ClientLog.XVoidOps("AutoTotem", "Selected hotbar {}; swap hands follows on a later tick", i + 1);
               break;
            case SWAP:
               if (class_1661.method_67532() != i) {
                  ClientLog.XVoidOps("AutoTotem", "Player changed the selected slot; swap hands route cancelled");
                  this.v.oAsVoid();
                  this.bAsVoid();
                  return;
               }

               if (class_746.method_6079().method_31574(class_1802.field_8288) || !class_1661.method_5438(i).method_31574(class_1802.field_8288)) {
                  ClientLog.XVoidOps("AutoTotem", "Offhand or hotbar changed before swap hands; restoring the slot");
                  this.v.mAsVoid(arg1, this.hAsInt());
                  return;
               }

               if (arg3 || !PlayerActionHandler.hAsBoolean(Lunexheadles, class_746) || class_746.field_6252 && class_746.field_6279 < 0) {
                  return;
               }

               class_746.field_3944.method_52787(new class_2846(class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
               this.m = class_746;
               this.G = Lunexheadles.field_1687;
               this.e = arg1;
               this.K.cAsVoid(arg1, true);
               this.v.mAsVoid(arg1, this.hAsInt());
               ClientLog.XVoidOps("AutoTotem", "Pressed swap hands for hotbar {}", i + 1);
               break;
            case RESTORE:
               if (this.v.GAsBoolean(class_1661.method_67532())) {
                  class_1661.method_61496(this.v.sAsInt());
                  ClientLog.XVoidOps("AutoTotem", "Restored hotbar {}", this.v.sAsInt() + 1);
               } else {
                  ClientLog.XVoidOps("AutoTotem", "Player chose another slot; restore skipped");
               }

               this.v.oAsVoid();
               this.bAsVoid();
               break;
            default:
               this.v.oAsVoid();
               this.bAsVoid();
         }
      }
   }

   private void PlayerActionHandler(String arg1, boolean arg2) {
      int i = this.k != null && this.k == Lunexheadles.field_1724 && this.A == Lunexheadles.field_1687 ? 1 : 0;
      if (this.q.pAsBoolean()) {
         if (arg2 && i != 0 && this.q.nAsBoolean() && (this.q.PAsInt() > 0 || this.r != null)) {
            this.pAsVoid();
         }

         ClientLog.XVoidOps("AutoTotem", "Inventory visit stopped ({}) after {} clicks", arg1, this.q.PAsInt());
      }

      if (this.v.iAsBoolean() && i != 0 && this.v.aAsAt_Type_r_Type_v() != AtEStateHelper.Type_r.Type_v.SELECT && this.v.GAsBoolean(this.k.method_31548().method_67532())) {
         this.k.method_31548().method_61496(this.v.sAsInt());
         ClientLog.XVoidOps("AutoTotem", "Swap hands route stopped ({}); restored hotbar {}", arg1, this.v.sAsInt() + 1);
      }

      this.lAsVoid();
   }

   private void pAsVoid() {
      class_746 class_746 = Lunexheadles.field_1724;
      if (class_746 != null && class_746 == this.k && class_746.field_7512 == class_746.field_7498) {
         if (this.r != null && Lunexheadles.field_1755 == this.r) {
            class_746.method_7346();
         } else if (Lunexheadles.field_1755 == null) {
            class_746.field_3944.method_52787(new class_2815(class_746.field_7498.field_7763));
         }

         this.r = null;
      }
   }

   private void eAsVoid() {
      this.q.XVoidOps();
      this.bAsVoid();
   }

   private void bAsVoid() {
      if (!this.q.pAsBoolean() && !this.v.iAsBoolean()) {
         this.lAsVoid();
      }
   }

   private void lAsVoid() {
      this.q.XVoidOps();
      this.v.oAsVoid();
      this.k = null;
      this.A = null;
      this.r = null;
      this.d = false;
   }

   private boolean EAsBoolean(class_437 arg1) {
      return arg1 == null || this.r != null && arg1 == this.r || this.C.getValue() && arg1 instanceof class_490;
   }

   private boolean EAsBoolean() {
      ClientPlayerEntityAccessor clientplayerentityaccessor = (ClientPlayerEntityAccessor)Lunexheadles.field_1724;
      class_10185 class_10185 = clientplayerentityaccessor.lastSentInput();
      return class_10185 != null
         && AtEStateHelper.cAsBoolean(
            clientplayerentityaccessor.wasSprinting(),
            class_10185.comp_3159(),
            class_10185.comp_3160(),
            class_10185.comp_3161(),
            class_10185.comp_3162(),
            class_10185.comp_3163(),
            class_10185.comp_3164()
         );
   }

   private int hAsInt() {
      return AtEStateHelper.yAsInt(this.y.getValue().intValue(), this.Z.getValue().intValue(), ThreadLocalRandom.current().nextDouble());
   }

   private boolean CAsBoolean() {
      class_1799 class_1799 = Lunexheadles.field_1724.method_6079();
      return AtEStateHelper.oAsBoolean(
         class_1799.method_31574(class_1802.field_8288),
         class_1799.method_7960(),
         this.W.pAsBoolean("Always"),
         Lunexheadles.field_1724.method_6032(),
         Lunexheadles.field_1724.method_6067(),
         this.j.getValue(),
         this.p.getValue()
      );
   }

   private AtEStateHelper.Type_e rAsAt_Type_e(boolean arg1) {
      long i = 0L;
      int j = 0;

      for (int k = 0; k < 36; k++) {
         class_1799 class_1799 = Lunexheadles.field_1724.method_31548().method_5438(k);
         if (class_1799.method_31574(class_1802.field_8288)) {
            i |= 1L << k;
         } else if (k < 9 && class_1799.method_7960()) {
            j |= 1 << k;
         }
      }

      return AtEStateHelper.rAsAt_Type_e(i, j, arg1, this.F.pAsBoolean("Hotbar"), this.D.getValue(), this.X.getValue().intValue());
   }

   private boolean eAsBoolean(AtEStateHelper.Type_e arg1) {
      class_1735 class_1735 = Lunexheadles.field_1724.field_7498.method_7611(arg1.menuSlot());
      return class_1735.method_7677().method_31574(class_1802.field_8288)
         && class_1735.method_7674(Lunexheadles.field_1724)
         && class_1735.method_7680(arg1.equips() ? Lunexheadles.field_1724.method_6079() : class_1799.field_8037)
         && (arg1.equips() || Lunexheadles.field_1724.method_31548().method_5438(arg1.button()).method_7960());
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.class_12206;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import net.minecraft.class_4969;

public final class AnchorTap extends Module {
   private static AnchorTap N;
   private final NumberSetting m = this.addSetting(new NumberSetting("Delay", "Ticks between executed anchor steps", 0.0, 0.0, 20.0, 1.0));
   private final BooleanSetting o = this.addSetting(
      new BooleanSetting("Safe Anchor", "Place an obsidian shield between you and the anchor before detonation", false)
   );
   private final BooleanSetting C = this.addSetting(new BooleanSetting("Air Replace", "Replace the removed anchor once after detonation", false));
   private final NumberSetting Z = this.addSetting(new NumberSetting("Range", "Reach capped by native block interaction distance", 4.1, 1.0, 6.0, 0.1));
   private final ModeSetting H = this.addSetting(
      new ModeSetting("Rotation", "Visible turns the real view; Crosshair waits for your aim", "Visible", "Visible", "Crosshair")
   );
   private final BooleanSetting h = this.addSetting(new BooleanSetting("Auto AuraEffectDispatcher", "Use hotbar items and restore the selected slot after each step", true));
   private AnchorTap.Type_z D = AnchorTap.Type_z.IDLE;
   private class_2338 u;
   private boolean e;
   private long J;
   private long T;
   private String c = "Aim AtEStateHelper an anchor and press Use";

   public AnchorTap() {
      super("AnchorTap", "Charge and explode an anchor with the use key", Category.COMBAT, -1);
      N = this;
   }

   public static boolean YAsBoolean() {
      if (N != null && Aura.isEnabled() && true) {
         AnchorTap anchortap = N;
         if (anchortap != null && anchortap.isRuntimeActive() && b_.jAsBoolean()) {
            return anchortap.D != AnchorTap.Type_z.IDLE
               ? true
               : Lunexheadles.field_1765 instanceof class_3965 class_3965
                  && Lunexheadles.field_1690.field_1904.method_1434()
                  && Lunexheadles.field_1687.method_8320(class_3965.method_17777()).method_27852(class_2246.field_23152);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public String getStatus() {
      return this.c;
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.SERVER_STATE_MODIFYING);
   }

   @Override
   public void onTick() {
      if (true) {
         BlockPlacementController.WAsVoid(this);
         if (b_.jAsBoolean() && Lunexheadles.method_1569()) {
            boolean flag = Lunexheadles.field_1690.field_1904.method_1434();
            if (flag
               && ((this.e) ? 1 : 0) == 0
               && this.D == AnchorTap.Type_z.IDLE
               && Lunexheadles.field_1765 instanceof class_3965 class_3965
               && Lunexheadles.field_1687.method_8320(class_3965.method_17777()).method_27852(class_2246.field_23152)) {
               this.u = class_3965.method_17777().method_10062();
               this.D = AnchorTap.Type_z.CHARGE;
               this.J = Lunexheadles.field_1687.method_75260();
               this.T = 0L;
               ClientLog.XVoidOps("AnchorTap", "Anchor cycle started AtEStateHelper {}", this.u);
            }

            this.e = flag;
            if (this.D != AnchorTap.Type_z.IDLE && this.u != null) {
               long i = Lunexheadles.field_1687.method_75260();
               if (Lunexheadles.field_1687.method_22340(this.u) && !Lunexheadles.field_1724.method_6115()) {
                  if (i - this.J > 40L) {
                     this.eAsVoid("Anchor response timed out");
                  } else if (i >= this.T) {
                     class_2680 class_2680 = Lunexheadles.field_1687.method_8320(this.u);
                     boolean flag1 = class_2680.method_27852(class_2246.field_23152);
                     switch (this.D) {
                        case CHARGE:
                           if (!flag1) {
                              this.eAsVoid("Anchor no longer exists");
                              return;
                           }

                           if ((Integer)class_2680.method_11654(class_4969.field_23153) > 0) {
                              this.aAsVoid(AnchorTap.Type_z.SHIELD);
                              return;
                           }

                           this.ZAsVoid(
                              class_1802.field_8801,
                              AnchorTap.Type_z.WAIT_CHARGE,
                              () -> Lunexheadles.field_1687.method_8320(this.u).method_27852(class_2246.field_23152)
                                 && (Integer)Lunexheadles.field_1687.method_8320(this.u).method_11654(class_4969.field_23153) == 0
                           );
                           break;
                        case WAIT_CHARGE:
                           if (!flag1) {
                              this.eAsVoid("Anchor removed before charging");
                           } else if ((Integer)class_2680.method_11654(class_4969.field_23153) > 0) {
                              this.aAsVoid(AnchorTap.Type_z.SHIELD);
                           } else if (i - this.J > 8L) {
                              this.eAsVoid("Anchor charge not confirmed");
                           }
                           break;
                        case SHIELD:
                           if (!this.o.getValue()) {
                              this.aAsVoid(AnchorTap.Type_z.EXPLODE);
                              return;
                           }

                           class_2338 class_2338 = this.tAsBlockPos();
                           if (!BlockPlacementController.jAsBoolean(class_2338)) {
                              class_2680 class_2680x = Lunexheadles.field_1687.method_8320(class_2338);
                              if (!class_2680x.method_27852(class_2246.field_10540)
                                 && !class_2680x.method_27852(class_2246.field_22423)
                                 && !class_2680x.method_27852(class_2246.field_9987)) {
                                 this.eAsVoid("Safe Anchor shield position occupied by another block");
                              } else {
                                 this.aAsVoid(AnchorTap.Type_z.EXPLODE);
                              }

                              return;
                           }

                           if (Lunexheadles.field_1724.method_5829().method_994(new class_238(class_2338))) {
                              this.eAsVoid("No safe shield position outside your body");
                              return;
                           }

                           if (((BlockPlacementController.qAsInt(class_1802.field_8281, this.h.getValue())) != (-1) ? 1 : 0) == 0) {
                              this.eAsVoid("Safe Anchor requires hotbar obsidian");
                              return;
                           }

                           boolean flag2 = BlockPlacementController.sAsBoolean(
                              this,
                              class_2338,
                              class_1802.field_8281,
                              this.Z.getValue(),
                              this.H.pAsBoolean("Visible"),
                              this.h.getValue(),
                              () -> this.D == AnchorTap.Type_z.SHIELD
                                 && this.cAsBoolean()
                                 && !Lunexheadles.field_1724.method_5829().method_994(new class_238(class_2338)),
                              var1x -> {
                                 if (var1x) {
                                    this.T = Lunexheadles.field_1687.method_75260() + Math.max(1, this.m.getValue().intValue());
                                    this.c = "Waiting for obsidian shield";
                                 }
                              }
                           );
                           if (!flag2) {
                              this.c = "Aim AtEStateHelper a reachable shield support";
                           }
                           break;
                        case EXPLODE:
                           if (!this.cAsBoolean()) {
                              this.eAsVoid("Charged anchor no longer exists");
                              return;
                           }

                           if ((Boolean)Lunexheadles.field_1687.method_75728().method_75697(class_12206.field_63757, this.u)) {
                              this.eAsVoid("Anchors set spawn here; detonation skipped");
                              return;
                           }

                           if (Lunexheadles.field_1724.method_6079().method_31574(class_1802.field_8801)
                              && (((Integer)class_2680.method_11654(class_4969.field_23153)) >= (4) ? 1 : 0) == 0) {
                              this.c = "Move offhand glowstone before detonation";
                              return;
                           }

                           class_1792 class_1792 = this.iAsItem();
                           if (class_1792 == null) {
                              this.eAsVoid("A non-glowstone hotbar item is required");
                              return;
                           }

                           this.ZAsVoid(
                              class_1792,
                              AnchorTap.Type_z.WAIT_REMOVE,
                              () -> this.cAsBoolean()
                                 && (
                                    !Lunexheadles.field_1724.method_6079().method_31574(class_1802.field_8801)
                                       || (Integer)Lunexheadles.field_1687.method_8320(this.u).method_11654(class_4969.field_23153) == 4
                                 )
                                 && !(Boolean)Lunexheadles.field_1687.method_75728().method_75697(class_12206.field_63757, this.u)
                           );
                           break;
                        case WAIT_REMOVE:
                           if (!flag1) {
                              if (this.C.getValue() && BlockPlacementController.jAsBoolean(this.u)) {
                                 this.aAsVoid(AnchorTap.Type_z.REPLACE);
                              } else {
                                 this.eAsVoid("Anchor cycle complete");
                              }
                           } else if (i - this.J > 8L) {
                              this.eAsVoid("Anchor removal not confirmed");
                           }
                           break;
                        case REPLACE:
                           if (!BlockPlacementController.jAsBoolean(this.u)) {
                              this.eAsVoid("Replacement position occupied");
                              return;
                           }

                           if (((BlockPlacementController.qAsInt(class_1802.field_23141, this.h.getValue())) != (-1) ? 1 : 0) == 0) {
                              this.eAsVoid("Replacement anchor missing from hotbar");
                              return;
                           }

                           boolean flag3 = BlockPlacementController.sAsBoolean(
                              this,
                              this.u,
                              class_1802.field_23141,
                              this.Z.getValue(),
                              this.H.pAsBoolean("Visible"),
                              this.h.getValue(),
                              () -> this.D == AnchorTap.Type_z.REPLACE && BlockPlacementController.jAsBoolean(this.u),
                              var1x -> {
                                 if (var1x) {
                                    this.aAsVoid(AnchorTap.Type_z.WAIT_REPLACE);
                                 }
                              }
                           );
                           if (!flag3) {
                              this.c = "Aim AtEStateHelper a reachable replacement support";
                           }
                           break;
                        case WAIT_REPLACE:
                           if (flag1) {
                              this.eAsVoid("Anchor replacement complete");
                           } else if (i - this.J > 8L) {
                              this.eAsVoid("Anchor replacement not confirmed");
                           }
                     }
                  }
               } else {
                  this.eAsVoid("Anchor cycle cancelled");
               }
            }
         } else {
            this.eAsVoid("Anchor interaction suspended");
         }
      }
   }

   private class_2338 tAsBlockPos() {
      class_243 class_243 = Lunexheadles.field_1724.method_73189().method_1020(net.minecraft.class_243.method_24953(this.u));
      class_2350 dir = Math.abs(class_243.field_1352) > Math.abs(class_243.field_1350)
         ? (class_243.field_1352 >= 0.0 ? class_2350.field_11034 : class_2350.field_11039)
         : (class_243.field_1350 >= 0.0 ? class_2350.field_11035 : class_2350.field_11043);
      return this.u.method_10093(dir);
   }

   private boolean cAsBoolean() {
      return this.u != null
         && Lunexheadles.field_1687.method_8320(this.u).method_27852(class_2246.field_23152)
         && (Integer)Lunexheadles.field_1687.method_8320(this.u).method_11654(class_4969.field_23153) > 0;
   }

   private class_1792 iAsItem() {
      class_1799 class_1799 = Lunexheadles.field_1724.method_6047();
      if (!class_1799.method_31574(class_1802.field_8801)) {
         return class_1799.method_7909();
      } else {
         if (this.h.getValue()) {
            for (int i = 0; i < 9; i++) {
               class_1799 class_1799x = Lunexheadles.field_1724.method_31548().method_5438(i);
               if (!class_1799x.method_31574(class_1802.field_8801)) {
                  return class_1799x.method_7909();
               }
            }
         }

         return null;
      }
   }

   private void ZAsVoid(class_1792 arg1, AnchorTap.Type_z arg2, BooleanSupplier arg3) {
      if (BlockPlacementController.qAsInt(arg1, this.h.getValue()) == -1) {
         this.eAsVoid("Required anchor item missing from hotbar");
      } else {
         AnchorTap.Type_z anchortap$type_z = this.D;
         boolean flag = BlockPlacementController.xAsBoolean(
            this,
            this.u,
            arg1,
            this.Z.getValue(),
            this.H.pAsBoolean("Visible"),
            this.h.getValue(),
            () -> this.D == anchortap$type_z && arg3.getAsBoolean(),
            var2xx -> {
               if (var2xx) {
                  this.aAsVoid(arg2);
                  this.T = Lunexheadles.field_1687.method_75260() + Math.max(1, this.m.getValue().intValue());
               } else {
                  this.c = "Anchor interaction rejected; retrying";
               }
            }
         );
         if (!flag) {
            this.c = "Aim AtEStateHelper the anchor within native reach";
         }
      }
   }

   private void aAsVoid(AnchorTap.Type_z arg1) {
      this.D = arg1;
      this.J = Lunexheadles.field_1687.method_75260();
      this.c = arg1.name().toLowerCase().replace('_', ' ');
   }

   private void eAsVoid(String arg1) {
      BlockPlacementController.WAsVoid(this);
      if (this.D != AnchorTap.Type_z.IDLE) {
         ClientLog.XVoidOps("AnchorTap", "{}", arg1);
      }

      this.D = AnchorTap.Type_z.IDLE;
      this.u = null;
      this.J = 0L;
      this.T = 0L;
      this.c = arg1;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.e = Lunexheadles.field_1724 != null && Lunexheadles.field_1690.field_1904.method_1434();
         this.eAsVoid("Aim AtEStateHelper an anchor and press Use");
         ClientLog.XVoidOps("AnchorTap", "Anchor use handler active");
      }
   }

   @Override
   public void onDisable() {
      this.eAsVoid("Anchor intents cleared");
      this.e = false;
   }

   private static enum Type_z {
      IDLE,
      CHARGE,
      WAIT_CHARGE,
      SHIELD,
      EXPLODE,
      WAIT_REMOVE,
      REPLACE,
      WAIT_REPLACE;
   }
}

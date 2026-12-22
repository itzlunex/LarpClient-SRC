package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerInteractionManagerAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.MinecraftClientAccessor;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.RodAttemptState;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.M3dStateHelper;
import lol.lunexsolutions.BoxOptionalMath;
import lol.lunexsolutions.Pg;
import lol.lunexsolutions.PlayerActionHandler;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1536;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class RodSwap extends Module {
   private static RodSwap f;
   private final ModeSetting b = this.addSetting(
      new ModeSetting(
         "Mode", "Cast Only returns after contact or a miss; Hook and Reel pulls a confirmed hooked player", "Cast Only", "Cast Only", "Hook and Reel"
      )
   );
   private final KeybindSetting x = this.addSetting(
      new KeybindSetting("Cast Bind", "Press once for a rod attempt AtEStateHelper the player in your cast path; separate from the module toggle", -1)
   );
   private final BooleanSetting Z = this.addSetting(
      new BooleanSetting("Automatic", "Cast once per encounter AtEStateHelper an approaching player beyond sword reach", false)
   );
   private final BooleanSetting n = this.addSetting(new BooleanSetting("Attack Held", "Require holding attack for automatic casts", true));
   private final NumberSetting E = this.addSetting(new NumberSetting("Range", "Maximum target distance; aim the rod yourself", 6.0, 3.0, 8.0, 0.25));
   private final NumberSetting r = this.addSetting(new NumberSetting("Cooldown", "Minimum milliseconds between cast requests", 750.0, 250.0, 2000.0, 50.0));
   private final NumberSetting e = this.addSetting(
      new NumberSetting("Timeout", "Maximum milliseconds before returning to the sword, including delayed server replies", 1000.0, 250.0, 2000.0, 50.0)
   );
   private final Pg d = new Pg(this);
   private final RodAttemptState H = new RodAttemptState();
   private final RodAttemptState.Type_g P = new RodAttemptState.Type_g();
   private class_746 c;
   private class_638 T;
   private class_1657 U;
   private class_1536 a;
   private class_1799 V = class_1799.field_8037;
   private int K = -1;
   private int S = -1;
   private long h;
   private String J = "Set a Cast Bind";

   public RodSwap() {
      super("Rod Swap", "Cast a hotbar rod AtEStateHelper a player, then return to your sword", Category.COMBAT, -1);
      f = this;
      this.n.visibleWhen(this.Z::getValue);
      this.b.onChanged(arg1 -> this.lAsVoid("Mode changed", true));
      this.x.onChanged(arg1 -> this.lAsVoid("Bind changed", true));
      this.Z.onChanged(arg1 -> {
         this.lAsVoid("Automatic changed", true);
         this.P.oAsVoid();
      });
   }

   public List<Setting<?>> qAsList() {
      return List.of(this.b, this.x, this.Z, this.n);
   }

   public List<Setting<?>> jAsList() {
      return List.of(this.E, this.r, this.e);
   }

   public static void WAsVoid(int arg0) {
      if (f != null && f.isEnabled() && true) {
         RodSwap rodswap = f;
         if (rodswap != null && rodswap.isRuntimeActive() && arg0 > 0 && arg0 == rodswap.x.getValue() && rodswap.FAsBoolean() && !rodswap.H.yAsBoolean()) {
            rodswap.H.kAsVoid(System.nanoTime());
         }
      }
   }

   public static void bAsVoid() {
      if (f != null && f.isRuntimeActive()) {
         f.lAsVoid("Manual slot selection", false);
         f.H.Obf_5819aee9(System.nanoTime());
      }
   }

   public static boolean DAsBoolean() {
      return f != null && f.isEnabled() && true
         ? f != null && f.isRuntimeActive() && f.H.yAsBoolean() && f.d.PAsBoolean()
         : false;
   }

   public static void xAsVoid() {
      if (DAsBoolean()) {
         f.lAsVoid("Sword input", true);
      }
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT, k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? this.J : "";
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.c = getMc().field_1724;
         this.T = Lunexheadles.field_1687;
         this.H.QuaternionDoubleMath();
         this.P.oAsVoid();
         this.h = System.nanoTime();
         this.J = "Ready";
         ClientLog.GenericVoidOps("RodSwap", "Enabled; mode={}, automatic={}, manual aim, bounded hotbar return", this.b.getValue(), this.Z.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.lAsVoid("Disabled or disconnected", true);
      this.P.oAsVoid();
      this.c = null;
      this.T = null;
   }

   private boolean FAsBoolean() {
      class_310 class_310 = getMc();
      return this.c != null
         && this.c == class_310.field_1724
         && this.T != null
         && this.T == class_310.field_1687
         && PlayerActionHandler.eAsBoolean(class_310)
         && !this.c.method_7325()
         && this.c.method_5805();
   }

   private boolean QAsBoolean() {
      for (class_304 class_304 : Lunexheadles.field_1690.field_1852) {
         if (PlayerActionHandler.fAsBoolean(class_304)) {
            return true;
         }
      }

      return false;
   }

   private boolean JAsBoolean() {
      return this.c != null
         && this.K >= 0
         && this.K < 9
         && this.c.method_31548().method_5438(this.K).method_31573(class_3489.field_42611)
         && class_1799.method_31577(this.V, this.c.method_31548().method_5438(this.K));
   }

   private boolean KAsBoolean(int arg1) {
      if (this.c != null && this.T != null && arg1 >= 0 && arg1 < 9) {
         class_1799 class_1799 = this.c.method_31548().method_5438(arg1);
         return class_1799.method_31574(class_1802.field_8378)
            && !class_1799.method_63692()
            && class_1799.method_45435(this.T.method_45162())
            && !this.c.method_7357().method_7904(class_1799);
      } else {
         return false;
      }
   }

   private int jAsInt() {
      for (int i = 0; i < 9; i++) {
         if (this.KAsBoolean(i)) {
            return i;
         }
      }

      return -1;
   }

   private boolean LAsBoolean(class_1297 arg1) {
      return arg1 instanceof class_1657 class_1657 && PlayerActionHandler.FAsBoolean(this.c, class_1657) && !this.c.method_5722(class_1657) && class_1657.method_5863();
   }

   private static class_243 pAsVec3d(class_1297 arg0) {
      return arg0.method_73189().method_1023(arg0.field_6014, arg0.field_6036, arg0.field_5969);
   }

   private class_1657 dAsPlayerEntity() {
      M3dStateHelper.Type_d M3dStateHelper$type_d = M3dStateHelper.kAsM3_Type_d(this.c.method_33571(), this.c.method_36454(), this.c.method_36455());
      List list = this.T
         .method_8333(
            this.c,
            this.c.method_5829().method_1014(this.E.getValue() + 4.0),
            var1x -> var1x.method_5805() && !var1x.method_7325() && var1x.method_49108() && var1x != this.c.method_5854()
         );

      for (int i = 0; i < 20; i++) {
         class_243 class_243 = M3dStateHelper$type_d.position();
         class_243 class_243x = M3dStateHelper$type_d.collisionEnd();
         class_3965 class_3965 = this.T.method_17742(new class_3959(class_243, class_243x, class_3960.field_17558, class_242.field_1347, this.c));
         double d0 = class_3965.method_17783() == class_240.field_1333 ? 1.0 / 0.0 : class_243.method_1025(class_3965.method_17784());
         class_1297 class_1297 = null;

         for (Object _o : list) {
            class_1297 class_1297x = (class_1297)_o;
            class_238 class_238 = class_1297x.method_5829().method_997(M3dStateHelper.EAsVec3d(pAsVec3d(class_1297x), i)).method_1014(M3dStateHelper.XAsDouble(i));
            double PDoubleOps = M3dStateHelper.rAsDouble(class_243, class_243x, class_238);
            if (PDoubleOps < d0) {
               d0 = PDoubleOps;
               class_1297 = class_1297x;
            }
         }

         if (class_1297 != null) {
            return this.LAsBoolean(class_1297) && BoxOptionalMath.lAsDouble(this.c.method_33571(), class_1297.method_5829()) <= this.E.getValue()
               ? (class_1657)class_1297
               : null;
         }

         if (class_3965.method_17783() != class_240.field_1333) {
            return null;
         }

         M3dStateHelper$type_d = M3dStateHelper$type_d.next();
      }

      return null;
   }

   private boolean xAsBoolean(long arg1) {
      return this.isRuntimeActive()
         && this.FAsBoolean()
         && !this.H.yAsBoolean()
         && this.H.fAsBoolean(arg1)
         && arg1 - this.h >= 0L
         && this.c.method_6047().method_31573(class_3489.field_42611)
         && this.c.field_7513 == null
         && !this.c.method_6079().method_31574(class_1802.field_8378)
         && !this.c.method_5799()
         && PlayerActionHandler.hAsBoolean(Lunexheadles, this.c)
         && !PlayerActionHandler.BAsBoolean(this.c)
         && !PlayerActionHandler.BAsBoolean(Lunexheadles)
         && !PlayerActionHandler.IAsBoolean(Lunexheadles)
         && !this.QAsBoolean()
         && !PlayerStateCheck.YAsBoolean()
         && Pg.yAsBoolean(this)
         && !b_.MAsBoolean()
         && ((MinecraftClientAccessor)Lunexheadles).useDelay() <= 0;
   }

   private boolean KAsBoolean(class_1657 arg1) {
      return arg1 != null
         && this.Z.getValue()
         && (!this.n.getValue() || Lunexheadles.field_1690.field_1886.method_1434())
         && this.P.gAsBoolean(arg1.method_5628())
         && M3dStateHelper.kAsBoolean(BoxOptionalMath.lAsDouble(this.c.method_33571(), arg1.method_5829()), this.c.method_55755(), this.E.getValue())
         && M3dStateHelper.EAsBoolean(arg1.method_73189().method_1020(this.c.method_73189()), pAsVec3d(arg1).method_1020(pAsVec3d(this.c)));
   }

   public void EmptyActionMarker() {
      if (this.isEnabled() && true && this.isRuntimeActive()) {
         if (this.c != getMc().field_1724 || this.T != Lunexheadles.field_1687) {
            this.lAsVoid("World changed", false);
            this.P.oAsVoid();
            this.c = Lunexheadles.field_1724;
            this.T = Lunexheadles.field_1687;
         }

         if (!this.FAsBoolean()) {
            this.lAsVoid("Paused", true);
         } else if (this.QAsBoolean()) {
            this.lAsVoid("Manual slot selection", false);
            this.H.Obf_5819aee9(System.nanoTime());
         } else if (this.H.yAsBoolean()) {
            if (!this.d.PAsBoolean()) {
               this.lAsVoid("Slot ownership changed", false);
               this.H.Obf_5819aee9(System.nanoTime());
            } else if (this.JAsBoolean()
               && this.KAsBoolean(this.S)
               && Pg.yAsBoolean(this)
               && PlayerActionHandler.hAsBoolean(Lunexheadles, this.c)
               && !PlayerActionHandler.IAsBoolean(Lunexheadles)
               && !PlayerActionHandler.BAsBoolean(Lunexheadles)
               && (!Lunexheadles.field_1690.field_1886.method_1434() || Lunexheadles.field_1765 == null || Lunexheadles.field_1765.method_17783() != class_240.field_1332)
               && (!this.LAsBoolean(this.U) || !(BoxOptionalMath.lAsDouble(this.c.method_33571(), this.U.method_5829()) <= this.c.method_55755() + 0.15))) {
               if (!this.LAsBoolean(this.U)) {
                  this.lAsVoid("Target unavailable", true);
               } else {
                  class_1536 class_1536 = this.c.field_7513;
                  if (class_1536 == null || class_1536.method_6947() == this.c && class_1536.method_73183() == this.T && !class_1536.method_31481()) {
                     if (this.a != null && class_1536 != null && class_1536 != this.a) {
                        this.lAsVoid("Bobber replaced", true);
                     } else {
                        if (class_1536 != null && this.a == null) {
                           this.a = class_1536;
                           ClientLog.XVoidOps("RodSwap", "Owned bobber observed; entity={}", this.a.method_5628());
                        }

                        class_1297 class_1297 = class_1536 == null ? null : class_1536.method_26957();
                        int i = class_1536 != null
                              && class_1536.field_6012 > 2
                              && class_1536.method_73189().method_1020(this.U.method_5829().method_1005()).method_1026(class_1536.method_18798()) > 0.0
                              && class_1536.method_5858(this.U) > 2.25
                           ? 1
                           : 0;
                        RodAttemptState.Type_a rodattemptstate$type_a = this.H
                           .bAsAn_Type_a(
                              System.nanoTime(),
                              class_1536 != null,
                              class_1297 == this.U,
                              class_1297 != null && class_1297 != this.U,
                              class_1536 != null && class_1536.method_24828(),
                              i != 0
                           );
                        if (rodattemptstate$type_a == RodAttemptState.Type_a.RESTORE) {
                           this.lAsVoid(class_1297 == this.U ? "Contact observed" : "Attempt ended or timed out", true);
                        } else if (rodattemptstate$type_a == RodAttemptState.Type_a.REEL) {
                           this.J = "Player hooked";
                        }
                     }
                  } else {
                     this.lAsVoid("Bobber unavailable", true);
                  }
               }
            } else {
               this.lAsVoid("Sword or hand action takes priority", true);
            }
         }
      }
   }

   @Override
   public void onTick() {
      if (true) {
         if (!this.FAsBoolean()) {
            this.lAsVoid("Paused", true);
         } else if (((this.H.yAsBoolean()) == 0 ? 1 : 0) == 0) {
            if (this.H.QAsAn_Type_o() == RodAttemptState.Type_o.REEL) {
               b_.UAsVoid(this, this::VAsVoid, this::VAsBoolean);
            }
         } else {
            long i = System.nanoTime();
            byte AuraEffectDispatcher = (byte)(this.H.vAsBoolean(i) ? 1 : 0);
            if (((AuraEffectDispatcher) != 0 ? 1 : 0) != 0
               || this.Z.getValue() && (((this.n.getValue()) == 0 ? 1 : 0) != 0 || Lunexheadles.field_1690.field_1886.method_1434())) {
               if (!this.xAsBoolean(i)) {
                  this.H.vAsBoolean(i);
                  this.J = ((this.c.method_6047().method_31573(class_3489.field_42611)) != 0 ? 1 : 0) == 0
                     ? "Equip a sword"
                     : (
                        this.c.method_6079().method_31574(class_1802.field_8378)
                           ? "Move offhand rod to hotbar"
                           : (this.c.field_7513 != null ? "Existing bobber" : (i - this.h < 0L ? "Cast cooldown" : "Waiting for free hands"))
                     );
               } else {
                  class_1657 class_1657 = this.dAsPlayerEntity();
                  this.P.Obf_5819aee9(class_1657 == null ? -1 : class_1657.method_5628());
                  if (class_1657 == null) {
                     this.J = "Aim AtEStateHelper a player in rod range";
                  } else if (AuraEffectDispatcher == 0 && !this.KAsBoolean(class_1657)) {
                     this.J = "Ready";
                  } else {
                     int j = this.jAsInt();
                     if (j < 0) {
                        this.J = "No usable rod in hotbar";
                     } else {
                        b_.UAsVoid(
                           this,
                           () -> this.cAsVoid(class_1657, j),
                           () -> this.xAsBoolean(System.nanoTime())
                              && this.KAsBoolean(j)
                              && this.LAsBoolean(class_1657)
                              && (AuraEffectDispatcher != 0 ? this.H.vAsBoolean(System.nanoTime()) : this.KAsBoolean(class_1657))
                              && this.dAsPlayerEntity() == class_1657
                        );
                     }
                  }
               }
            } else {
               this.J = this.Z.getValue() ? "Hold attack to auto cast" : "Ready";
            }
         }
      }
   }

   private void cAsVoid(class_1657 arg1, int arg2) {
      this.K = this.c.method_31548().method_67532();
      this.V = this.c.method_6047().method_7972();
      this.S = arg2;
      if (!this.d.uAsBoolean(this.c, arg2)) {
         this.lAsVoid("Hotbar busy", false);
      } else {
         this.U = arg1;
         this.a = null;
         this.H.lAsVoid(System.nanoTime(), this.e.getValue().longValue() * 1000000L, this.b.pAsBoolean("Hook and Reel"));
         this.P.tAsVoid(arg1.method_5628());
         this.h = System.nanoTime() + this.r.getValue().longValue() * 1000000L;
         boolean flag = Lunexheadles.field_1761.method_2919(this.c, class_1268.field_5808).method_23665();
         if (!flag) {
            this.lAsVoid("Cast rejected locally", true);
         } else {
            this.c.method_6104(class_1268.field_5808);
            ((MinecraftClientAccessor)Lunexheadles).useDelay(4);
            this.J = "Cast requested";
            ClientLog.XVoidOps(
               "RodSwap", "Cast requested; mode={}, rodSlot={}, swordSlot={}, target={}", this.b.getValue(), arg2 + 1, this.K + 1, this.U.method_5628()
            );
         }
      }
   }

   private boolean VAsBoolean() {
      return this.isRuntimeActive()
         && this.FAsBoolean()
         && this.H.QAsAn_Type_o() == RodAttemptState.Type_o.REEL
         && this.d.PAsBoolean()
         && this.JAsBoolean()
         && this.KAsBoolean(this.S)
         && Pg.yAsBoolean(this)
         && PlayerActionHandler.hAsBoolean(Lunexheadles, this.c)
         && !PlayerActionHandler.IAsBoolean(Lunexheadles)
         && !PlayerActionHandler.BAsBoolean(Lunexheadles)
         && !PlayerActionHandler.BAsBoolean(this.c)
         && ((MinecraftClientAccessor)Lunexheadles).useDelay() <= 0
         && this.a != null
         && this.c.field_7513 == this.a
         && this.a.method_26957() == this.U
         && this.LAsBoolean(this.U);
   }

   private void VAsVoid() {
      if (this.VAsBoolean()) {
         this.H.aAsVoid();
         if (!Lunexheadles.field_1761.method_2919(this.c, class_1268.field_5808).method_23665()) {
            this.lAsVoid("Reel rejected locally", true);
         } else {
            this.c.method_6104(class_1268.field_5808);
            ((MinecraftClientAccessor)Lunexheadles).useDelay(4);
            this.J = "Reel requested";
            ClientLog.XVoidOps("RodSwap", "Reel requested for confirmed target {}; awaiting bobber removal", this.U.method_5628());
         }
      }
   }

   private void lAsVoid(String arg1, boolean arg2) {
      b_.RenderKStage(this);
      int i = !this.H.yAsBoolean() && !this.d.FAsBoolean() ? 0 : 1;
      RodAttemptState.Type_o rodattemptstate$type_o = this.H.QAsAn_Type_o();
      int j = this.c != null && this.c == getMc().field_1724 && this.T == Lunexheadles.field_1687 && this.c.method_5805() ? 1 : 0;
      int k = j != 0 ? this.c.method_31548().method_67532() : -1;
      this.d.vAsVoid(getMc(), arg2 && j != 0 && this.JAsBoolean());
      if (j != 0 && Lunexheadles.field_1761 != null && k != this.c.method_31548().method_67532()) {
         ((ClientPlayerInteractionManagerAccessor)Lunexheadles.field_1761).syncCarriedItem();
      }

      this.H.QuaternionDoubleMath();
      this.U = null;
      this.a = null;
      this.V = class_1799.field_8037;
      this.K = -1;
      this.S = -1;
      this.J = arg1;
      if (i != 0) {
         ClientLog.XVoidOps(
            "RodSwap",
            "{} AtEStateHelper {}; return requested={}, original slot restored={}",
            arg1,
            rodattemptstate$type_o,
            arg2,
            j != 0 && k != this.c.method_31548().method_67532()
         );
      }
   }
}

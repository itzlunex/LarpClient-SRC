package lol.lunexsolutions.module;

import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.PlacementPreview;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.EntityDistanceCalc;
import lol.lunexsolutions.StatusEffectReader;
import lol.lunexsolutions.AuraCombatState;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_12206;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4969;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class AutoAnchor extends Module implements PlacementPreview.Type_e, BlockPlacementController.Type_n {
   private static final int k = 12;
   private static final int C = 2;
   private static AutoAnchor j;
   private final NumberSetting w = this.IAsNumberSetting("Range", "Anchor reach, capped by native block interaction distance", 4.5, 2.0, 6.0, 0.1);
   private final NumberSetting S = this.IAsNumberSetting("Delay", "Ticks between confirmed anchor steps", 0.0, 0.0, 20.0, 1.0);
   private final BooleanSetting G = this.NAsBooleanSetting("Auto AuraEffectDispatcher", "Use hotbar items and restore the selected slot after each step", true);
   private final BooleanSetting P = this.NAsBooleanSetting(
      "Safe Anchor", "Place a block between you and the anchor before detonating, where it leaves you least exposed", true
   );
   private final ModeSetting n = this.addSetting(
      new ModeSetting("Shield Block", "Block placed as the shield; the blast hurts players before it breaks blocks", "Glowstone", "Glowstone", "Obsidian")
   );
   private final BooleanSetting c = this.NAsBooleanSetting("Players", "Target other survival players", true);
   private final BooleanSetting X = this.NAsBooleanSetting("Mobs", "Also target hostile mobs for combat or testing", false);
   private final NumberSetting e = this.IAsNumberSetting("Target Range", "Search distance for opponents", 8.0, 2.0, 14.0, 0.5);
   private final NumberSetting i = this.IAsNumberSetting("Min Damage", "Minimum estimated target damage in HP", 6.0, 0.0, 36.0, 0.5);
   private final BooleanSetting l = this.NAsBooleanSetting("Anti Self", "Reject excessive or lethal estimated self damage", true);
   private final NumberSetting z = this.IAsNumberSetting("Max Self Damage", "Maximum estimated self damage in HP", 8.0, 0.0, 36.0, 0.5);
   private final BooleanSetting r = this.NAsBooleanSetting("Pause Using Item", "Pause while eating, drinking or using an item", true);
   private final ModeSetting O = this.addSetting(
      new ModeSetting("Rotation", "Visible turns the player while your camera stays free; Crosshair waits for your aim", "Visible", "Visible", "Crosshair")
   );
   private final PlacementPreview M;
   private AutoAnchor.Type_u J;
   private String p;
   private String D = "";
   private String F = "";
   private String f = "Waiting for a target";
   private BooleanSupplier L;
   private long Y;
   private long s;
   private Object y;
   private Object E;
   private Object V;
   private Object A;
   private int a;

   public AutoAnchor() {
      super("AutoAnchor", "Automatically place, charge and detonate respawn anchors", Category.COMBAT, -1);
      j = this;
      this.n.visibleWhen(this.P::getValue);
      this.z.visibleWhen(this.l::getValue);
      this.O.onChanged(arg1 -> {
         this.ZAsVoid("Rotation changed");
         this.dAsVoid();
      });
      this.M = new PlacementPreview(this, arg1 -> this.addSetting(arg1), 0.5, 0.3);
   }

   private NumberSetting IAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   private BooleanSetting NAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
   }

   public static AutoAnchor SAsAutoAnchor() {
      return j;
   }

   public List<Setting<?>> BlockPosListUtils() {
      return List.of(this.w, this.S, this.G, this.P, this.n);
   }

   public List<Setting<?>> sAsList() {
      return List.of(this.c, this.X, this.e);
   }

   public List<Setting<?>> wAsList() {
      return List.of(this.i, this.l, this.z, this.r);
   }

   public List<Setting<?>> MAsList() {
      return List.of(this.O);
   }

   @Override
   public PlacementPreview placementHighlight() {
      return this.M;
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
      return this.isEnabled() ? this.f : "";
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.y = this.E = null;
         this.ZAsVoid("Waiting for a target");
         this.M.TextStyleHelper();
         ClientLog.GenericVoidOps(
            "AutoAnchor",
            "Enabled; rotation={}, range={}, safeAnchor={}, minDamage={}, maxSelf={}",
            this.O.getValue(),
            this.w.getValue(),
            this.P.getValue(),
            this.i.getValue(),
            this.l.getValue() ? this.z.getValue() : "off"
         );
      }
   }

   @Override
   public void onDisable() {
      this.ZAsVoid("Waiting for a target");
      this.dAsVoid();
      this.M.rAsVoid();
      this.y = this.E = null;
      ClientLog.GenericVoidOps("AutoAnchor", "Disabled; anchor intents and server waits cleared");
   }

   @Override
   public void aimPlacement(float arg1, float arg2) {
      if (this.isEnabled() && true && AuraCombatState.fAsBoolean(AuraCombatState.Type_u.AUTOANCHOR)) {
         PlayerStateCheck.yAsVoid(PlayerStateCheck.Type_s.PLACEMENT, arg1, arg2, 1.0);
         if (PlayerStateCheck.CAsBoolean(PlayerStateCheck.Type_s.PLACEMENT)) {
            this.V = Lunexheadles.field_1724;
            this.A = Lunexheadles.field_1687;
            this.a = Lunexheadles.field_1724.field_6012;
            AuraCombatState.jAsVoid(AuraCombatState.Type_u.AUTOANCHOR);
         } else {
            this.dAsVoid();
         }
      }
   }

   private void dAsVoid() {
      this.V = this.A = null;
      AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.AUTOANCHOR);
   }

   public boolean LAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive()
            && this.O.pAsBoolean("Visible")
            && Lunexheadles.field_1724 != null
            && this.V == Lunexheadles.field_1724
            && this.A == Lunexheadles.field_1687
            && Lunexheadles.field_1724.field_6012 >= this.a
            && Lunexheadles.field_1724.field_6012 - this.a <= 1
            && (!this.r.getValue() || !Lunexheadles.field_1724.method_6115())
         : false;
   }

   public float IAsFloat(float arg1) {
      if (!this.isEnabled() || false) {
         return arg1;
      } else if (this.isRuntimeActive() && AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.AUTOANCHOR && PlayerStateCheck.CAsBoolean(PlayerStateCheck.Type_s.PLACEMENT)) {
         Lunexheadles.field_1724.method_5847(Lunexheadles.field_1724.method_36454());
         return Lunexheadles.field_1724.method_36454();
      } else {
         return arg1;
      }
   }

   @Override
   public void onTick() {
      if (true) {
         this.M.mAsVoid(null);
         BlockPlacementController.WAsVoid(this);
         if (!this.isInGame()) {
            this.ZAsVoid("Waiting for a world");
         } else {
            if (this.y != Lunexheadles.field_1724 || this.E != Lunexheadles.field_1687) {
               this.ZAsVoid("Waiting for a target");
               this.y = Lunexheadles.field_1724;
               this.E = Lunexheadles.field_1687;
            }

            boolean flag = false;

            try {
               flag = true;
               this.qAsVoid();
               flag = false;
            } finally {
               if (flag && ((this.f.equals(this.F)) != 0 ? 1 : 0) == 0) {
                  this.F = this.f;
                  ClientLog.XVoidOps("AutoAnchor", "Status: {}", this.f);
               }
            }

            if (((this.f.equals(this.F)) != 0 ? 1 : 0) == 0) {
               this.F = this.f;
               ClientLog.XVoidOps("AutoAnchor", "Status: {}", this.f);
            }
         }
      }
   }

   private void qAsVoid() {
      long i = Lunexheadles.field_1687.method_75260();
      if (this.p != null) {
         if (!this.L.getAsBoolean()) {
            if (i - this.Y > 12L) {
               ClientLog.GenericVoidOps("AutoAnchor", "No server update after {} ticks for: {}; replanning", 12, this.p);
               this.ZAsVoid("Server did not confirm the last step");
               return;
            }

            if (this.J != null) {
               this.M.mAsVoid(this.J.anchor());
            }

            this.f = "Waiting for " + this.p;
            return;
         }

         ClientLog.XVoidOps("AutoAnchor", "Server confirmed: {}", this.p);
         if (this.p.equals("detonation")) {
            this.J = null;
         }

         this.p = null;
         this.s = i + this.S.getValue().intValue();
      }

      String s = this.dAsString();
      if (s != null) {
         this.J = null;
         this.f = s;
      } else if (i < this.s) {
         if (this.J != null) {
            this.M.mAsVoid(this.J.anchor());
         }
      } else {
         List list = this.EAsList();
         if (list.isEmpty()) {
            this.J = null;
            this.f = this.X.getValue() ? "No target in range" : "No target (enable Mobs to test on hostile mobs)";
         } else {
            if (this.J != null) {
               this.J = this.uAsAutoAnchor_Type_u(this.J, list);
            }

            if (this.J == null) {
               this.J = this.vAsAutoAnchor_Type_u(list);
            }

            if (this.J == null) {
               this.f = this.D;
            } else {
               this.M.mAsVoid(this.J.anchor());
               SharedRenderEffects.UAsVoid(this.J.target());
               this.EAsVoid(this.J);
            }
         }
      }
   }

   private String dAsString() {
      if (!b_.jAsBoolean() || !Lunexheadles.method_1569()) {
         return "Paused: screen, focus or detached camera";
      } else if (this.r.getValue() && Lunexheadles.field_1724.method_6115()) {
         return "Paused while using an item";
      } else if (Lunexheadles.field_1724.method_21823()) {
         return "Paused while sneaking";
      } else if (this.sAsBoolean(Lunexheadles.field_1724.method_24515())) {
         return "Anchors set spawn here, so they cannot explode";
      } else {
         return this.O.pAsBoolean("Visible") && !AuraCombatState.fAsBoolean(AuraCombatState.Type_u.AUTOANCHOR) ? "Paused for another camera owner" : null;
      }
   }

   private void EAsVoid(AutoAnchor.Type_u arg1) {
      class_2680 class_2680 = Lunexheadles.field_1687.method_8320(arg1.anchor());
      class_2338 class_2338 = arg1.anchor();
      if (!class_2680.method_27852(class_2246.field_23152)) {
         this.QAsVoid(
            true, class_2338, class_1802.field_23141, "anchor placement", () -> Lunexheadles.field_1687.method_8320(class_2338).method_27852(class_2246.field_23152)
         );
      } else if ((Integer)class_2680.method_11654(class_4969.field_23153) == 0) {
         this.QAsVoid(false, class_2338, class_1802.field_8801, "anchor charge", () -> this.KAsInt(class_2338) > 0);
      } else if (arg1.shield() != null && BlockPlacementController.jAsBoolean(arg1.shield())) {
         class_2338 class_2338x = arg1.shield();
         this.QAsVoid(true, class_2338x, this.MAsItem(), "shield placement", () -> !BlockPlacementController.jAsBoolean(class_2338));
      } else {
         if (Lunexheadles.field_1724.method_6079().method_31574(class_1802.field_8801) && (Integer)class_2680.method_11654(class_4969.field_23153) < 4) {
            this.f = "Move offhand glowstone before detonation";
            return;
         }

         class_1792 class_1792 = this.JAsItem();
         if (class_1792 == null) {
            this.f = "A hotbar item other than glowstone is required to detonate";
            return;
         }

         this.QAsVoid(false, class_2338, class_1792, "detonation", () -> !Lunexheadles.field_1687.method_8320(class_2338).method_27852(class_2246.field_23152));
      }
   }

   private void QAsVoid(boolean arg1, class_2338 arg2, class_1792 arg3, String arg4, BooleanSupplier arg5) {
      AutoAnchor.Type_u autoanchor$type_u = this.J;
      BooleanSupplier booleansupplier = () -> this.J == autoanchor$type_u && this.p == null && this.dAsString() == null;
      Consumer consumer = var5xx -> {
         if (!(Boolean)var5xx) {
            this.f = "Anchor " + arg4 + " rejected; retrying";
         } else {
            this.p = arg4;
            this.L = arg5;
            this.Y = Lunexheadles.field_1687.method_75260();
            if (arg4.equals("detonation")) {
               ClientLog.GenericVoidOps(
                  "AutoAnchor",
                  "Detonating anchor AtEStateHelper {}: {} HP on {}, {} HP to you, {}% exposed{}",
                  arg2.method_23854(),
                  String.format(Locale.ROOT, "%.1f", autoanchor$type_u.damage()),
                  autoanchor$type_u.target().method_5477().getString(),
                  String.format(Locale.ROOT, "%.1f", autoanchor$type_u.self()),
                  Math.round(autoanchor$type_u.exposure() * 100.0),
                  autoanchor$type_u.shield() == null ? "" : " behind a shield AtEStateHelper " + autoanchor$type_u.shield().method_23854()
               );
            }
         }
      };
      boolean flag = this.O.pAsBoolean("Visible");
      boolean flag1 = arg1
         ? BlockPlacementController.sAsBoolean(this, arg2, arg3, this.w.getValue(), flag, this.G.getValue(), booleansupplier, consumer)
         : BlockPlacementController.xAsBoolean(this, arg2, arg3, this.w.getValue(), flag, this.G.getValue(), booleansupplier, consumer);
      this.f = flag1
         ? String.format(
            Locale.ROOT,
            "%s%s; %.1f HP on %s",
            Character.toUpperCase(arg4.charAt(0)),
            arg4.substring(1),
            this.J.damage(),
            this.J.target().method_5477().getString()
         )
         : (flag ? "No reachable face for " + arg4 : "Aim AtEStateHelper the " + (arg1 ? "support" : "anchor") + " for " + arg4);
   }

   private boolean sAsBoolean(class_2338 arg1) {
      return Boolean.TRUE.equals(Lunexheadles.field_1687.method_75728().method_75697(class_12206.field_63757, arg1));
   }

   private int KAsInt(class_2338 arg1) {
      class_2680 class_2680 = Lunexheadles.field_1687.method_8320(arg1);
      return class_2680.method_27852(class_2246.field_23152) ? (Integer)class_2680.method_11654(class_4969.field_23153) : 0;
   }

   private class_1792 MAsItem() {
      return this.n.pAsBoolean("Obsidian") ? class_1802.field_8281 : class_1802.field_8801;
   }

   private class_1792 JAsItem() {
      class_1799 class_1799 = Lunexheadles.field_1724.method_6079();
      class_1799 class_1799x = Lunexheadles.field_1724.method_6047();
      if (!class_1799x.method_31574(class_1802.field_8801)) {
         return class_1799x.method_7960() ? class_1802.field_8162 : class_1799x.method_7909();
      } else {
         if (this.G.getValue()) {
            for (int i = 0; i < 9; i++) {
               class_1799 class_1799xx = Lunexheadles.field_1724.method_31548().method_5438(i);
               if (!class_1799xx.method_31574(class_1802.field_8801)
                  && (class_1799xx.method_7960() ? !class_1799.method_7960() : !class_1799.method_31574(class_1799xx.method_7909()))) {
                  return class_1799xx.method_7960() ? class_1802.field_8162 : class_1799xx.method_7909();
               }
            }
         }

         return null;
      }
   }

   private boolean MAsBoolean(class_1309 arg1) {
      if (arg1 == Lunexheadles.field_1724
         || !arg1.method_5805()
         || arg1.method_31481()
         || arg1.method_7325()
         || arg1.method_73183() != Lunexheadles.field_1687
         || Lunexheadles.field_1724.method_5739(arg1) > this.e.getValue()
         || Lunexheadles.field_1724.method_5722(arg1)) {
         return false;
      } else if (arg1 instanceof class_1657 class_1657) {
         if (this.c.getValue() && !class_1657.method_31549().field_7480) {
            MCFriend mcfriend = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(MCFriend.class);
            return mcfriend == null || !mcfriend.SAsBoolean(class_1657.method_5477().getString());
         } else {
            return false;
         }
      } else {
         return this.X.getValue() && arg1 instanceof class_1569;
      }
   }

   private List<class_1309> EAsList() {
      ArrayList arraylist = new ArrayList();

      for (class_1297 class_1297 : Lunexheadles.field_1687.method_18112()) {
         if (class_1297 instanceof class_1309 class_1309 && this.MAsBoolean(class_1309)) {
            arraylist.add(class_1309);
         }
      }

      arraylist.sort(Comparator.comparingDouble(entity -> Lunexheadles.field_1724.method_5858((class_1297)entity)));
      return arraylist.size() > 4 ? new ArrayList<>(arraylist.subList(0, 4)) : arraylist;
   }

   private double BowChargeMath() {
      return Math.min(this.w.getValue(), Lunexheadles.field_1724.method_55754());
   }

   private boolean DAsBoolean(double arg1) {
      return !this.l.getValue() || StatusEffectReader.uAsBoolean(arg1, this.z.getValue(), Lunexheadles.field_1724.method_6032() + Lunexheadles.field_1724.method_6067());
   }

   private AutoAnchor.Type_u IAsAutoAnchor_Type_u(class_2338 arg1, class_2338 arg2, List<class_1309> arg3, double arg4, double arg6) {
      class_1309 class_1309 = null;
      double d0 = 0.0;

      for (class_1309 class_1309x : arg3) {
         double PDoubleOps = EntityDistanceCalc.EntityDistanceCalc(class_1309x, arg1, arg2);
         if (PDoubleOps > d0) {
            d0 = PDoubleOps;
            class_1309 = class_1309x;
         }
      }

      return class_1309 == null ? null : new AutoAnchor.Type_u(arg1, arg2, class_1309, d0, arg4, arg6);
   }

   private AutoAnchor.Type_u uAsAutoAnchor_Type_u(AutoAnchor.Type_u arg1, List<class_1309> arg2) {
      boolean flag = Lunexheadles.field_1687.method_8320(arg1.anchor()).method_27852(class_2246.field_23152);
      if ((flag || BlockPlacementController.jAsBoolean(arg1.anchor())) && !this.sAsBoolean(arg1.anchor())) {
         if (this.LAsBoolean(arg1.anchor(), flag) && this.FAsBoolean(arg1.anchor(), flag)) {
            class_2338 class_2338 = arg1.shield() == null
                  || BlockPlacementController.jAsBoolean(arg1.shield()) && (!this.dAsBoolean(arg1.shield()) || !this.LAsBoolean(arg1.anchor(), arg1.shield()))
               ? null
               : arg1.shield();
            float f = EntityDistanceCalc.LAsFloat(Lunexheadles.field_1724, arg1.anchor(), class_2338);
            double d0 = EntityDistanceCalc.pAsFloat(Lunexheadles.field_1724, arg1.anchor(), f);
            if (!this.DAsBoolean(d0)) {
               return null;
            } else {
               AutoAnchor.Type_u autoanchor$type_u = this.IAsAutoAnchor_Type_u(arg1.anchor(), class_2338, arg2, d0, f);
               return autoanchor$type_u != null && autoanchor$type_u.damage() >= this.i.getValue() ? autoanchor$type_u : null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private AutoAnchor.Type_u vAsAutoAnchor_Type_u(List<class_1309> arg1) {
      class_243 class_243 = Lunexheadles.field_1724.method_33571();
      double d0 = this.BowChargeMath();
      int i = BlockPlacementController.qAsInt(class_1802.field_23141, this.G.getValue()) != -1 ? 1 : 0;
      int j = BlockPlacementController.qAsInt(class_1802.field_8801, this.G.getValue()) != -1 ? 1 : 0;
      HashSet hashset = new HashSet();
      ArrayList arraylist = new ArrayList();
      int k = 0;

      record u(class_2338 pos, double bound) {
      }

      for (class_1309 class_1309 : arg1) {
         class_2338 class_2338 = class_1309.method_24515();

         for (int l = -1; l <= 2; l++) {
            for (int i1 = -2; i1 <= 2; i1++) {
               for (int j1 = -2; j1 <= 2; j1++) {
                  class_2338 class_2338x = class_2338.method_10069(i1, l, j1);
                  if (hashset.add(class_2338x)
                     && Lunexheadles.field_1687.method_22340(class_2338x)
                     && !(class_243.method_1025(class_243.method_24953(class_2338x)) > (d0 + 1.0) * (d0 + 1.0))
                     && !this.sAsBoolean(class_2338x)) {
                     boolean flag = Lunexheadles.field_1687.method_8320(class_2338x).method_27852(class_2246.field_23152);
                     if (flag) {
                        k++;
                     }

                     if (flag ? this.LAsBoolean(class_2338x, true) : i != 0 && j != 0 && BlockPlacementController.jAsBoolean(class_2338x)) {
                        double PDoubleOps = 0.0;

                        for (class_1309 class_1309x : arg1) {
                           PDoubleOps = Math.max(
                              PDoubleOps,
                              (double)StatusEffectReader.DAsFloat(
                                 class_1309x, StatusEffectReader.sAsFloat(class_1309x.method_73189().method_1022(class_243.method_24953(class_2338x)), 1.0, 5.0)
                              )
                           );
                        }

                        if (PDoubleOps >= this.i.getValue()) {
                           arraylist.add(new PetUniformBinder(class_2338x, PDoubleOps));
                        }
                     }
                  }
               }
            }
         }
      }

      if (arraylist.isEmpty()) {
         this.D = i == 0 && k == 0
            ? "No respawn anchors in hotbar or hands"
            : (j == 0 && k == 0 ? "No glowstone in hotbar or hands" : "No anchor spot in reach can reach Min Damage");
         return null;
      } else {
         arraylist.sort(Comparator.comparingDouble(u::bound).reversed());
         AutoAnchor.Type_u autoanchor$type_u2 = null;
         double d3 = 1.7976931348623157E308;
         double VoidPredicate3 = 0.0;

         for (Object _o : arraylist) {
            u autoanchor$1u = (u)_o;
            if (autoanchor$type_u2 != null && autoanchor$1u.bound() <= autoanchor$type_u2.value()) {
               break;
            }

            class_2338 class_2338 = autoanchor$1u.pos();
            boolean flag1 = Lunexheadles.field_1687.method_8320(class_2338).method_27852(class_2246.field_23152);
            AutoAnchor.Type_u autoanchor$type_u = this.IAsAutoAnchor_Type_u(class_2338, null, arg1, 0.0, 0.0);
            if (autoanchor$type_u != null) {
               VoidPredicate3 = Math.max(VoidPredicate3, autoanchor$type_u.damage());
               if (!(autoanchor$type_u.damage() < this.i.getValue())
                  && (autoanchor$type_u2 == null || !(autoanchor$type_u.damage() <= autoanchor$type_u2.value()))) {
                  float f1 = EntityDistanceCalc.LAsFloat(Lunexheadles.field_1724, class_2338, null);
                  ArrayList arraylist1 = new ArrayList();
                  if (this.P.getValue() && f1 > 0.0F && BlockPlacementController.qAsInt(this.MAsItem(), this.G.getValue()) != -1) {
                     for (class_2338 class_2338x : EntityDistanceCalc.fAsList(class_2338, Lunexheadles.field_1724.method_33571())) {
                        if (BlockPlacementController.jAsBoolean(class_2338x)) {
                           float f = EntityDistanceCalc.LAsFloat(Lunexheadles.field_1724, class_2338, class_2338x);
                           if (f < f1) {
                              arraylist1.add(new AutoAnchor.Type_q(class_2338x, f));
                           }
                        }
                     }

                     arraylist1.sort(Comparator.comparingDouble(AutoAnchor.Type_q::exposure));
                  }

                  arraylist1.add(new AutoAnchor.Type_q(null, f1));
                  Boolean obool = null;

                  for (Object _o2 : arraylist1) {
                     AutoAnchor.Type_q autoanchor$type_q = (AutoAnchor.Type_q)_o2;
                     double d2 = EntityDistanceCalc.pAsFloat(Lunexheadles.field_1724, class_2338, autoanchor$type_q.exposure());
                     AutoAnchor.Type_u autoanchor$type_u1 = autoanchor$type_q.pos() == null
                        ? new AutoAnchor.Type_u(class_2338, null, autoanchor$type_u.target(), autoanchor$type_u.damage(), d2, (double)f1)
                        : this.IAsAutoAnchor_Type_u(class_2338, autoanchor$type_q.pos(), arg1, d2, autoanchor$type_q.exposure());
                     if (autoanchor$type_u1 != null) {
                        d3 = Math.min(d3, autoanchor$type_u1.self());
                        if (this.DAsBoolean(autoanchor$type_u1.self())
                           && !(autoanchor$type_u1.damage() < this.i.getValue())
                           && (autoanchor$type_u2 == null || !(autoanchor$type_u1.value() <= autoanchor$type_u2.value()))) {
                           if (obool == null) {
                              obool = this.FAsBoolean(class_2338, flag1);
                           }

                           if (!obool) {
                              break;
                           }

                           if (autoanchor$type_u1.shield() == null
                              || this.dAsBoolean(autoanchor$type_u1.shield()) && this.LAsBoolean(class_2338, autoanchor$type_u1.shield())) {
                              autoanchor$type_u2 = autoanchor$type_u1;
                              break;
                           }
                        }
                     }
                  }
               }
            }
         }

         if (autoanchor$type_u2 == null) {
            this.D = d3 != 1.7976931348623157E308 && !this.DAsBoolean(d3)
               ? String.format(Locale.ROOT, "Self damage too high: lowest %.1f HP, Max Self Damage %.1f", d3, this.z.getValue())
               : (
                  VoidPredicate3 < this.i.getValue()
                     ? String.format(Locale.ROOT, "Target damage too low: best %.1f HP, Min Damage %.1f", VoidPredicate3, this.i.getValue())
                     : (
                        this.O.pAsBoolean("Visible")
                           ? "No anchor spot with a reachable face or support"
                           : "Aim AtEStateHelper an anchor or AtEStateHelper a support beside an anchor spot"
                     )
               );
         } else {
            ClientLog.XVoidOps(
               "AutoAnchor",
               "Planned anchor AtEStateHelper {}{}: {} HP on {}, {} HP to you",
               autoanchor$type_u2.anchor().method_23854(),
               autoanchor$type_u2.shield() == null ? "" : " with shield AtEStateHelper " + autoanchor$type_u2.shield().method_23854(),
               String.format(Locale.ROOT, "%.1f", autoanchor$type_u2.damage()),
               autoanchor$type_u2.target().method_5477().getString(),
               String.format(Locale.ROOT, "%.1f", autoanchor$type_u2.self())
            );
         }

         return autoanchor$type_u2;
      }
   }

   private boolean LAsBoolean(class_2338 arg1, boolean arg2) {
      int i = BlockPlacementController.qAsInt(class_1802.field_8801, this.G.getValue()) != -1 ? 1 : 0;
      return !arg2 ? i != 0 && BlockPlacementController.qAsInt(class_1802.field_23141, this.G.getValue()) != -1 : this.KAsInt(arg1) > 0 || i != 0;
   }

   private boolean FAsBoolean(class_2338 arg1, boolean arg2) {
      boolean flag = this.O.pAsBoolean("Visible");
      if (!arg2) {
         return BlockPlacementController.HAsBlockHitResult(arg1, class_1802.field_23141, this.w.getValue(), flag, this.G.getValue()) != null;
      } else if (!flag) {
         return b_.TAsBlockHitResult(arg1, this.BowChargeMath()) != null;
      } else {
         class_243 class_243 = Lunexheadles.field_1724.method_33571();

         for (class_243 class_243x : AutoCrystal.HAsList(arg1, class_243)) {
            if (b_.eAsBlockHitResult(arg1, this.BowChargeMath(), class_243x.method_1020(class_243)) != null) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean dAsBoolean(class_2338 arg1) {
      return BlockPlacementController.HAsBlockHitResult(arg1, this.MAsItem(), this.w.getValue(), this.O.pAsBoolean("Visible"), this.G.getValue()) != null;
   }

   private boolean LAsBoolean(class_2338 arg1, class_2338 arg2) {
      class_243 class_243 = Lunexheadles.field_1724.method_33571();
      class_238 class_238 = new class_238(arg2);
      double d0 = this.BowChargeMath();

      for (class_243 class_243x : AutoCrystal.HAsList(arg1, class_243)) {
         if (!(class_243.method_1025(class_243x) > d0 * d0) && !class_238.method_992(class_243, class_243x).isPresent()) {
            class_3965 class_3965 = Lunexheadles.field_1687
               .method_17742(new class_3959(class_243, class_243x, class_3960.field_17559, class_242.field_1348, Lunexheadles.field_1724));
            if (class_3965.method_17783() == class_240.field_1333 || class_3965.method_17777().equals(arg1)) {
               return true;
            }
         }
      }

      return false;
   }

   private void ZAsVoid(String arg1) {
      BlockPlacementController.WAsVoid(this);
      this.J = null;
      this.p = null;
      this.L = null;
      this.Y = this.s = 0L;
      this.f = arg1;
   }

   private record Type_q(class_2338 pos, float exposure) {
   }

   private record Type_u(class_2338 anchor, class_2338 shield, class_1309 target, double damage, double self, double exposure) {
      double value() {
         return this.damage - this.self * 0.25;
      }
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.PlacementPreview;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.EntityPacketProjection;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.StatusEffectReader;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.BowChargeMath;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1688;
import net.minecraft.class_1701;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2241;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2768;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9304;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class AutoCart extends Module implements PlacementPreview.Type_e {
   private static final class_1792[] l = new class_1792[]{class_1802.field_8129, class_1802.field_8848, class_1802.field_8211, class_1802.field_8655};
   private static final int K = 20;
   private static final int o = 40;
   private static AutoCart M;
   private final ModeSetting Q = this.addSetting(
      new ModeSetting(
         "Rotation", "Visible picks a rail spot by an opponent and turns the real view; Crosshair uses the block you aim AtEStateHelper", "Visible", "Visible", "Crosshair"
      )
   );
   private final NumberSetting u = this.PAsNumberSetting("Turn Speed", "Maximum visible turn in degrees per tick", 60.0, 5.0, 180.0, 5.0);
   private final NumberSetting r = this.PAsNumberSetting("Charge", "Bow draw ticks before release; 20 is full power", 20.0, 3.0, 20.0, 1.0);
   private final NumberSetting e = this.PAsNumberSetting("Range", "Rail and cart reach, capped by native block interaction distance", 4.5, 2.0, 6.0, 0.1);
   private final BooleanSetting x = this.XAsBooleanSetting("Players", "Target other survival players", true);
   private final BooleanSetting v = this.XAsBooleanSetting("Mobs", "Also target hostile mobs for combat or testing", false);
   private final NumberSetting s = this.PAsNumberSetting("Target Range", "Search distance for opponents", 7.0, 2.0, 12.0, 0.5);
   private final NumberSetting k = this.PAsNumberSetting("Min Damage", "Minimum expected target damage in HP", 6.0, 0.0, 36.0, 0.5);
   private final BooleanSetting y = this.XAsBooleanSetting("Anti Self", "Reject shots whose strongest possible blast is excessive or lethal for you", true);
   private final NumberSetting c = this.PAsNumberSetting(
      "Max Self Damage", "Maximum self damage from the strongest possible blast, in HP", 10.0, 0.0, 36.0, 0.5
   );
   private final PlacementPreview C;
   private AutoCart.Type_l N = AutoCart.Type_l.IDLE;
   private AutoCart.Type_t U;
   private AutoCart.Type_t b;
   private AutoCart.Type_k R;
   private double[] X;
   private class_2338 f;
   private class_243 W;
   private long D;
   private long H = -9223372036854775808L;
   private float w = -1.0F;
   private Object G;
   private Object T;
   private String P = "Draw a Flame bow to arm";
   private String S = "";

   public AutoCart() {
      super("AutoCart", "Release a drawn Flame bow into a freshly placed TNT cart", Category.COMBAT, -1);
      M = this;
      this.u.visibleWhen(this::gAsBoolean);

      for (Setting setting : List.of(this.x, this.v, this.s, this.k)) {
         setting.visibleWhen(this::gAsBoolean);
      }

      this.c.visibleWhen(this.y::getValue);
      this.Q.onChanged(arg1 -> this.LAsVoid("Rotation changed"));
      this.C = new PlacementPreview(this, arg1 -> this.addSetting(arg1));
   }

   private NumberSetting PAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   private BooleanSetting XAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
   }

   public List<Setting<?>> QAsList() {
      return List.of(this.Q, this.u);
   }

   public List<Setting<?>> YListOps() {
      return List.of(this.r, this.e);
   }

   public List<Setting<?>> dAsList() {
      return List.of(this.x, this.v, this.s, this.k);
   }

   public List<Setting<?>> qAsList() {
      return List.of(this.y, this.c);
   }

   @Override
   public PlacementPreview placementHighlight() {
      return this.C;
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
      return this.isEnabled() ? this.P : "";
   }

   public static void RenderKStage(class_243 arg0, float arg1) {
      if (M != null && PetShadowBaker.isEnabled() && true) {
         AutoCart autocart = M;
         if (autocart != null && autocart.N == AutoCart.Type_l.CONFIRM && autocart.W != null && arg0.method_1025(autocart.W) < 1.0) {
            autocart.w = arg1;
         }
      }
   }

   @Override
   public void onTick() {
      if (true) {
         this.C.mAsVoid(null);
         if (!this.isInGame()) {
            this.LAsVoid("Waiting for a world");
         } else {
            if (this.G != Lunexheadles.field_1724 || this.T != Lunexheadles.field_1687) {
               this.LAsVoid("Draw a Flame bow to arm");
               this.G = Lunexheadles.field_1724;
               this.T = Lunexheadles.field_1687;
            }

            long i = Lunexheadles.field_1687.method_75260();
            if (this.N != AutoCart.Type_l.CONFIRM || !this.wAsBoolean(i)) {
               if (((b_.jAsBoolean()) == 0 ? 1 : 0) == 0 && Lunexheadles.method_1569() && AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.NONE) {
                  int j = this.IntTableOps();
                  if (j < 0) {
                     this.EAsVoid("Draw a Flame bow to arm");
                  } else {
                     class_1792 class_1792 = bAsItem();
                     if (class_1792 == null || ((BlockPlacementController.qAsInt(class_1802.field_8069, true)) != (-1) ? 1 : 0) == 0) {
                        this.EAsVoid("Rails and TNT carts must be in your hotbar or hands");
                     } else if (Aura.WAsBoolean()) {
                        this.EAsVoid("Paused while Kill Aura lowers your shield");
                     } else {
                        double[] adouble = BowChargeMath.tAsDoubleArray2(BowChargeMath.BowChargeMath(Math.max(j, this.r.getValue().intValue())));
                        this.U = this.gAsBoolean() ? this.WAsAutoCart_Type_t(class_1792, adouble) : this.KAsAutoCart_Type_t(class_1792, adouble);
                        if (this.U == null) {
                           this.N = AutoCart.Type_l.IDLE;
                           this.R = null;
                           this.tAsVoid(this.S);
                        } else {
                           this.N = AutoCart.Type_l.AIM;
                           this.C.mAsVoid(this.U.rail());
                           if (((this.gAsBoolean()) == 0 ? 1 : 0) == 0 && b_.nAsBoolean(this)) {
                              float[] afloat = PlayerStateCheck.QAsFloatArray(Lunexheadles.field_1724.method_33571(), this.U.aim());
                              float[] afloat1 = lol.lunexsolutions.PetTrailSpline.JAsFloatArray(
                                 Lunexheadles.field_1724.method_36454(), Lunexheadles.field_1724.method_36455(), afloat[0], afloat[1], this.u.getValue()
                              );
                              PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.AUTOCART, afloat1[0], afloat1[1], 1.0);
                           }

                           double d0;
                           if ((((d0 = j - this.r.getValue()) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1)) >= 0 ? 1 : 0) == 0) {
                              this.P = String.format(Locale.ROOT, "Drawing %d/%d; expected %.1f HP", j, this.r.getValue().intValue(), this.U.damage());
                           } else {
                              this.P = String.format(Locale.ROOT, "Armed; expected %.1f HP, worst self %.1f HP", this.U.damage(), this.U.self());
                              AutoCart.Type_t autocart$type_t = this.U;
                              b_.UAsVoid(this, this::gAsVoid, () -> this.U == autocart$type_t && this.N == AutoCart.Type_l.AIM && this.ZAsBoolean());
                           }
                        }
                     }
                  }
               } else {
                  this.EAsVoid("Paused: screen, focus or another camera owner");
               }
            }
         }
      }
   }

   private AutoCart.Type_t WAsAutoCart_Type_t(class_1792 arg1, double[] arg2) {
      List list = this.MAsList();
      if (list.isEmpty()) {
         return this.VAsObject(this.v.getValue() ? "No target in range" : "No target (enable Mobs to test on hostile mobs)");
      } else {
         if (this.U != null && this.U.target() != null && list.contains(this.U.target())) {
            AutoCart.Type_t autocart$type_t = this.hAsAutoCart_Type_t(this.U.rail(), this.U.aim(), arg1, arg2, list);
            if (autocart$type_t != null) {
               return autocart$type_t;
            }
         }

         AutoCart.Type_t autocart$type_t2 = null;
         HashSet hashset = new HashSet();

         for (Object _o : list) {
            class_1309 class_1309 = (class_1309)_o;
            for (int i = -1; i <= 0; i++) {
               for (int j = -1; j <= 1; j++) {
                  for (int k = -1; k <= 1; k++) {
                     class_2338 class_2338 = class_1309.method_24515().method_10069(j, i, k);
                     if (hashset.add(class_2338)) {
                        AutoCart.Type_t autocart$type_t1 = this.hAsAutoCart_Type_t(class_2338, null, arg1, arg2, list);
                        if (autocart$type_t1 != null && (autocart$type_t2 == null || jAsDouble(autocart$type_t1) > jAsDouble(autocart$type_t2))) {
                           autocart$type_t2 = autocart$type_t1;
                        }
                     }
                  }
               }
            }
         }

         return autocart$type_t2 != null ? autocart$type_t2 : this.VAsObject("No reachable rail spot meets the damage limits");
      }
   }

   private static double jAsDouble(AutoCart.Type_t arg0) {
      return arg0.damage() - arg0.self() * 0.25;
   }

   private AutoCart.Type_t hAsAutoCart_Type_t(class_2338 arg1, class_243 arg2, class_1792 arg3, double[] arg4, List<class_1309> arg5) {
      if (!Lunexheadles.field_1687.method_22340(arg1)) {
         return null;
      } else if (!Lunexheadles.field_1687.method_8320(arg1).method_26164(class_3481.field_15463) && !BlockPlacementController.jAsBoolean(arg1)) {
         return null;
      } else {
         class_243 class_243 = Lunexheadles.field_1724.method_33571();
         double d0 = this.rAsDouble();
         if (class_243.method_1025(class_243.method_24953(arg1)) > (d0 + 1.0) * (d0 + 1.0)) {
            return null;
         } else {
            for (class_243 class_243x : arg2 != null ? List.of(arg2) : gAsList(arg1)) {
               class_243 class_243xx = class_243x.method_1020(class_243);
               AutoCart.Type_k autocart$type_k = this.mAsAutoCart_Type_k(class_243xx, class_243xx, arg1, arg3);
               if (autocart$type_k != null) {
                  return this.NAsAutoCart_Type_t(autocart$type_k, class_243x, arg4, arg5, true);
               }
            }

            return null;
         }
      }
   }

   private static List<class_243> gAsList(class_2338 arg0) {
      ArrayList arraylist = new ArrayList(9);

      for (double d0 : new double[]{0.0, -0.42, 0.42}) {
         for (double PDoubleOps : new double[]{0.0, -0.42, 0.42}) {
            arraylist.add(new class_243(arg0.method_10263() + 0.5 + d0, arg0.method_10264() + 0.0625, arg0.method_10260() + 0.5 + PDoubleOps));
         }
      }

      return arraylist;
   }

   private AutoCart.Type_t KAsAutoCart_Type_t(class_1792 arg1, double[] arg2) {
      class_243 class_243 = Lunexheadles.field_1724.method_5720();
      AutoCart.Type_k autocart$type_k = this.mAsAutoCart_Type_k(class_243, class_243, null, arg1);
      return autocart$type_k == null ? null : this.NAsAutoCart_Type_t(autocart$type_k, autocart$type_k.center(), arg2, this.MAsList(), false);
   }

   private AutoCart.Type_t NAsAutoCart_Type_t(AutoCart.Type_k arg1, class_243 arg2, double[] arg3, List<class_1309> arg4, boolean arg5) {
      double d0 = StatusEffectReader.TAsFloat(Lunexheadles.field_1724, arg1.center(), arg3[2]);
      if (this.y.getValue() && !StatusEffectReader.uAsBoolean(d0, this.c.getValue(), Lunexheadles.field_1724.method_6032() + Lunexheadles.field_1724.method_6067())) {
         return this.VAsObject(String.format(Locale.ROOT, "Worst-case self damage %.1f HP is over the limit", d0));
      } else {
         class_1309 class_1309 = null;
         double PDoubleOps = 0.0;

         for (class_1309 class_1309x : arg4) {
            double d2 = BowChargeMath.jAsDouble(StatusEffectReader.wAsFloatArray(class_1309x, arg1.center(), arg3));
            if (d2 > PDoubleOps) {
               PDoubleOps = d2;
               class_1309 = class_1309x;
            }
         }

         return !arg5 || class_1309 != null && !(PDoubleOps < this.k.getValue())
            ? new AutoCart.Type_t(arg1.rail(), arg2, class_1309, PDoubleOps, d0)
            : this.VAsObject(String.format(Locale.ROOT, "Expected %.1f HP is below Min Damage", PDoubleOps));
      }
   }

   private AutoCart.Type_k mAsAutoCart_Type_k(class_243 arg1, class_243 arg2, class_2338 arg3, class_1792 arg4) {
      class_243 class_243 = Lunexheadles.field_1724.method_33571();
      double d0 = this.rAsDouble();
      class_243 class_243x = class_243.method_1019(arg1.method_1029().method_1021(d0));
      class_3965 class_3965 = Lunexheadles.field_1687.method_17742(new class_3959(class_243, class_243x, class_3960.field_17559, class_242.field_1348, Lunexheadles.field_1724));
      if (class_3965.method_17783() != class_240.field_1332) {
         return this.VAsObject("Aim AtEStateHelper the top of a block within reach");
      } else {
         class_3965 class_3965x = null;
         class_2680 class_2680 = Lunexheadles.field_1687.method_8320(class_3965.method_17777());
         class_2338 class_2338;
         class_2680 class_2680x;
         if (class_2680.method_26164(class_3481.field_15463)) {
            if (BlockPlacementController.BAsBlockHitResult(class_3965.method_17777(), arg1, d0) == null) {
               return this.VAsObject("That rail is outside native reach");
            }

            class_2338 = class_3965.method_17777();
            class_2680x = class_2680;
         } else {
            class_3965x = BlockPlacementController.BAsBlockHitResult(class_3965.method_17777(), arg1, d0);
            BlockPlacementController.Type_i blockplacementcontroller$type_i = class_3965x == null
               ? null
               : BlockPlacementController.vAsRe_Type_i(class_3965x, arg4, true);
            if (blockplacementcontroller$type_i == null) {
               return this.VAsObject("A rail cannot be placed on that support");
            }

            class_2338 = blockplacementcontroller$type_i.target();
            class_2680x = blockplacementcontroller$type_i.state();
         }

         if (arg3 != null && !class_2338.equals(arg3)) {
            return this.VAsObject("Aim does not reach the planned rail");
         } else if (class_3965x != null && class_2680x.method_26218(Lunexheadles.field_1687, class_2338).method_1092(class_243, class_243x, class_2338) == null) {
            return this.VAsObject("Aim AtEStateHelper a top face so the cart lands on the new rail");
         } else {
            int i = class_2680x.method_26204() instanceof class_2241 class_2241
                  && ((class_2768)class_2680x.method_11654(class_2241.method_9474())).method_11897()
               ? 1
               : 0;
            class_243 class_243xx = new class_243(
               class_2338.method_10263() + 0.5, class_2338.method_10264() + 0.0625 + (i != 0 ? 0.5 : 0.0), class_2338.method_10260() + 0.5
            );
            class_238 class_238 = class_1299.field_6053.method_18386().method_30757(class_243xx);
            if (!Lunexheadles.field_1687.method_8333((class_1297)null, class_238, arg0 -> arg0 instanceof class_1688).isEmpty()) {
               return this.VAsObject("A minecart already occupies that rail");
            } else {
               class_243 class_243xxx = class_243.method_1023(0.0, 0.1, 0.0);
               class_243 class_243xxxx = class_243xxx.method_1019(arg2.method_1029().method_1021(class_243xxx.method_1022(class_243xx) + 2.0));
               class_3965 class_3965xx = Lunexheadles.field_1687
                  .method_17742(new class_3959(class_243xxx, class_243xxxx, class_3960.field_17558, class_242.field_1348, Lunexheadles.field_1724));
               if (class_3965xx.method_17783() != class_240.field_1333) {
                  class_243xxxx = class_3965xx.method_17784();
               }

               ArrayList arraylist = new ArrayList();

               for (class_1297 class_1297 : Lunexheadles.field_1687
                  .method_8333(Lunexheadles.field_1724, new class_238(class_243xxx, class_243xxxx).method_1014(1.0), arg0 -> arg0.method_49108() && !arg0.method_7325())) {
                  arraylist.add(class_1297.method_5829());
               }

               if (!BowChargeMath.IAsBoolean(class_243xxx, class_243xxxx, class_238, arraylist)) {
                  return this.VAsObject("The arrow would hit something before the cart");
               } else {
                  return !this.PAsBoolean(class_243xxx) && !this.PAsBoolean(class_243xx)
                     ? new AutoCart.Type_k(class_2338, class_3965x, arg4, class_243xx)
                     : this.VAsObject("Rain or water would put out the Flame arrow");
               }
            }
         }
      }
   }

   private boolean PAsBoolean(class_243 arg1) {
      class_2338 class_2338 = net.minecraft.class_2338.method_49638(arg1);
      return Lunexheadles.field_1687.method_8520(class_2338) || Lunexheadles.field_1687.method_8316(class_2338).method_15767(class_3486.field_15517);
   }

   private boolean ZAsBoolean() {
      this.R = null;
      int i = this.IntTableOps();
      if (this.isRuntimeActive()
         && this.U != null
         && !(i < this.r.getValue())
         && !Aura.WAsBoolean()
         && (this.U.target() == null || !this.gAsBoolean() || this.HAsBoolean(this.U.target()))) {
         class_1792 class_1792 = bAsItem();
         if (class_1792 != null && BlockPlacementController.qAsInt(class_1802.field_8069, true) != -1) {
            class_243 class_243 = Lunexheadles.field_1724.method_5720();
            class_243 class_243x = EntityPacketProjection.JAsVec3d(class_243);
            AutoCart.Type_k autocart$type_k = this.mAsAutoCart_Type_k(class_243, class_243x, this.U.rail(), class_1792);
            if (autocart$type_k == null) {
               this.tAsVoid(class_243x.method_1026(class_243) < Math.cos(Math.toRadians(0.5)) ? "Waiting for the aim to reach the server" : this.S);
               return false;
            } else {
               double[] adouble = BowChargeMath.tAsDoubleArray2(BowChargeMath.BowChargeMath(i));
               AutoCart.Type_t autocart$type_t = this.NAsAutoCart_Type_t(
                  autocart$type_k, this.U.aim(), adouble, this.U.target() == null ? List.of() : List.of(this.U.target()), this.gAsBoolean()
               );
               if (autocart$type_t == null) {
                  this.tAsVoid(this.S);
                  return false;
               } else {
                  this.R = autocart$type_k;
                  this.b = autocart$type_t;
                  this.X = adouble;
                  return true;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void gAsVoid() {
      AutoCart.Type_k autocart$type_k = this.R;
      this.R = null;
      if (autocart$type_k != null) {
         class_1661 class_1661 = Lunexheadles.field_1724.method_31548();
         int i = class_1661.method_67532();
         int j = autocart$type_k.railHit() == null ? i : BlockPlacementController.qAsInt(autocart$type_k.railItem(), true);
         int k = BlockPlacementController.qAsInt(class_1802.field_8069, true);
         if (j != -1 && k != -1) {
            int l = this.IntTableOps();

            try {
               Lunexheadles.field_1761.method_2897(Lunexheadles.field_1724);
               if (autocart$type_k.railHit() != null && !this.rAsBoolean(j, autocart$type_k.railHit())) {
                  this.hAsVoid("Rail placement rejected; the arrow flew without a cart");
                  return;
               }

               class_3965 class_3965 = BlockPlacementController.BAsBlockHitResult(autocart$type_k.rail(), Lunexheadles.field_1724.method_5720(), this.rAsDouble());
               if (class_3965 == null || !Lunexheadles.field_1687.method_8320(autocart$type_k.rail()).method_26164(class_3481.field_15463)) {
                  this.hAsVoid("Placed rail is off the look; the arrow flew without a cart");
                  return;
               }

               if (!this.rAsBoolean(k, class_3965)) {
                  this.hAsVoid("Cart use rejected; the arrow flew without a cart");
                  return;
               }
            } finally {
               class_1661.method_61496(i);
            }

            this.N = AutoCart.Type_l.CONFIRM;
            this.f = autocart$type_k.rail();
            this.W = autocart$type_k.center();
            this.D = Lunexheadles.field_1687.method_75260();
            this.w = -1.0F;
            this.P = "Released; waiting for detonation";
            ClientLog.GenericVoidOps(
               "AutoCart",
               "Released after {} draw ticks into a cart on {}{}; power {} to {}, expected {} HP{}, worst self {} HP",
               l,
               autocart$type_k.rail(),
               autocart$type_k.railHit() == null ? " (existing rail)" : "",
               tAsString(this.X[0]),
               tAsString(this.X[2]),
               tAsString(this.b.damage()),
               this.b.target() == null ? "" : " to " + this.b.target().method_5477().getString(),
               tAsString(this.b.self())
            );
            return;
         }
      }
   }

   private boolean rAsBoolean(int arg1, class_3965 arg2) {
      if (arg1 >= 0) {
         Lunexheadles.field_1724.method_31548().method_61496(arg1);
      }

      class_1268 class_1268 = arg1 == -2 ? net.minecraft.class_1268.field_5810 : net.minecraft.class_1268.field_5808;
      boolean flag = Lunexheadles.field_1761.method_2896(Lunexheadles.field_1724, class_1268, arg2).method_23665();
      if (flag) {
         Lunexheadles.field_1724.method_6104(class_1268);
      }

      return flag;
   }

   private boolean wAsBoolean(long arg1) {
      if (this.w >= 0.0F) {
         ClientLog.GenericVoidOps("AutoCart", "Cart on {} detonated {} ticks after release with server power {}", this.f, arg1 - this.D, tAsString(this.w));
         this.wAsVoid(String.format(Locale.ROOT, "Detonated with power %.2f", this.w));
         return false;
      } else if (arg1 - this.D <= 20L) {
         return true;
      } else {
         class_2338 class_2338 = this.f;
         int i = !Lunexheadles.field_1687.method_8333((class_1297)null, new class_238(class_2338), arg0 -> arg0 instanceof class_1701).isEmpty() ? 1 : 0;
         this.hAsVoid(
            (i != 0 ? "No detonation; the cart remains, so the arrow missed or was put out" : "No detonation observed within one second")
               + " AtEStateHelper "
               + class_2338.method_23854()
         );
         return false;
      }
   }

   private boolean HAsBoolean(class_1309 arg1) {
      if (arg1 == Lunexheadles.field_1724
         || !arg1.method_5805()
         || arg1.method_31481()
         || arg1.method_7325()
         || arg1.method_73183() != Lunexheadles.field_1687
         || Lunexheadles.field_1724.method_5739(arg1) > this.s.getValue()
         || Lunexheadles.field_1724.method_5722(arg1)) {
         return false;
      } else if (arg1 instanceof class_1657 class_1657) {
         if (this.x.getValue() && !class_1657.method_31549().field_7480) {
            MCFriend mcfriend = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(MCFriend.class);
            return mcfriend == null || !mcfriend.SAsBoolean(class_1657.method_5477().getString());
         } else {
            return false;
         }
      } else {
         return this.v.getValue() && arg1 instanceof class_1569;
      }
   }

   private List<class_1309> MAsList() {
      ArrayList arraylist = new ArrayList();

      for (class_1297 class_1297 : Lunexheadles.field_1687.method_18112()) {
         if (class_1297 instanceof class_1309 class_1309 && this.HAsBoolean(class_1309)) {
            arraylist.add(class_1309);
         }
      }

      arraylist.sort(Comparator.comparingDouble(entity -> Lunexheadles.field_1724.method_5858((class_1297)entity)));
      return arraylist.size() > 4 ? new ArrayList<>(arraylist.subList(0, 4)) : arraylist;
   }

   private int IntTableOps() {
      class_746 class_746 = Lunexheadles.field_1724;
      if (class_746 != null && class_746.method_6115()) {
         class_1799 class_1799 = class_746.method_6030();
         return class_1799.method_31574(class_1802.field_8102) && NAsBoolean(class_1799) ? class_746.method_6048() : -1;
      } else {
         return -1;
      }
   }

   private static boolean NAsBoolean(class_1799 arg0) {
      class_9304 class_9304 = (class_9304)arg0.method_58694(class_9334.field_49633);
      if (class_9304 == null) {
         return false;
      } else {
         for (Entry entry : class_9304.method_57539()) {
            if (((class_6880)entry.getKey()).method_40225(class_1893.field_9126)) {
               return true;
            }
         }

         return false;
      }
   }

   private static class_1792 bAsItem() {
      for (class_1792 class_1792 : l) {
         if (BlockPlacementController.qAsInt(class_1792, true) != -1) {
            return class_1792;
         }
      }

      return null;
   }

   private boolean gAsBoolean() {
      return this.Q.pAsBoolean("Visible");
   }

   private double rAsDouble() {
      return Math.min(this.e.getValue(), Lunexheadles.field_1724.method_55754());
   }

   private static String tAsString(double arg0) {
      return String.format(Locale.ROOT, "%.2f", arg0);
   }

   private <T> T VAsObject(String arg1) {
      this.S = arg1;
      return null;
   }

   private void tAsVoid(String arg1) {
      long i = Lunexheadles.field_1687 == null ? 0L : Lunexheadles.field_1687.method_75260();
      if (!arg1.equals(this.P) && (this.H == -9223372036854775808L || i < this.H || i - this.H >= 40L)) {
         ClientLog.XVoidOps("AutoCart", "{}", arg1);
         this.H = i;
      }

      this.P = arg1;
   }

   private void EAsVoid(String arg1) {
      this.N = AutoCart.Type_l.IDLE;
      this.U = null;
      this.R = null;
      this.tAsVoid(arg1);
   }

   private void hAsVoid(String arg1) {
      ClientLog.GenericVoidOps("AutoCart", "{}", arg1);
      this.wAsVoid(arg1);
   }

   private void wAsVoid(String arg1) {
      this.N = AutoCart.Type_l.IDLE;
      this.U = null;
      this.R = null;
      this.f = null;
      this.W = null;
      this.w = -1.0F;
      this.P = arg1;
   }

   private void LAsVoid(String arg1) {
      b_.RenderKStage(this);
      this.C.rAsVoid();
      this.wAsVoid(arg1);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.G = this.T = null;
         this.H = -9223372036854775808L;
         this.LAsVoid("Draw a Flame bow to arm");
         this.C.TextStyleHelper();
         ClientLog.GenericVoidOps(
            "AutoCart", "Insta-cart armed; rotation={}, charge={} ticks, range={}", this.Q.getValue(), this.r.getValue().intValue(), this.e.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.LAsVoid("Draw a Flame bow to arm");
      this.G = this.T = null;
      ClientLog.GenericVoidOps("AutoCart", "Insta-cart disarmed; aim, pending release and detonation wait cleared");
   }

   private record Type_k(class_2338 rail, class_3965 railHit, class_1792 railItem, class_243 center) {
   }

   private static enum Type_l {
      IDLE,
      AIM,
      CONFIRM;
   }

   private record Type_t(class_2338 rail, class_243 aim, class_1309 target, double damage, double self) {
   }
}

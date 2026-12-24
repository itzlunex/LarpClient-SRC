package com.larpclient.module;

import com.larpclient.BlockPlacementController;
import com.larpclient.ClientLog;
import com.larpclient.LarpClient;
import com.larpclient.PlacementPreview;
import com.larpclient.SharedRenderEffects;
import com.larpclient.BlockPlaceQueue;
import com.larpclient.GuiColorPalette;
import com.larpclient.AimAngleHelper;
import com.larpclient.FogRenderHelper;
import com.larpclient.TextWrapHelper;
import com.larpclient.FreecamCamera;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2663;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class AutoCrystal extends Module implements PlacementPreview.Type_e {
   private final PlacementPreview a;
   private class_746 KS;
   private class_638 c;
   private final NumberSetting L = this.rAsNumberSetting("Range", "Maximum crystal interaction distance", 4.5, 2.0, 6.0, 0.5);
   private final NumberSetting Kj = this.rAsNumberSetting("Target Range", "Search distance for opponents", 10.0, 2.0, 16.0, 1.0);
   private final NumberSetting y = this.rAsNumberSetting("Break Delay", "Ticks between executed attacks", 2.0, 0.0, 10.0, 1.0);
   private final NumberSetting R = this.rAsNumberSetting("Place Delay", "Ticks between placement attempts", 2.0, 0.0, 10.0, 1.0);
   private final NumberSetting F = this.rAsNumberSetting(
      "Min Damage", "Minimum estimated target damage in HP; a hit that kills or pops always qualifies", 4.0, 0.0, 20.0, 0.5
   );
   private final NumberSetting M = this.rAsNumberSetting(
      "Face Place Health", "Once a target's health and absorption fall to this, crystals down to 1.5 HP qualify; 0 turns it off", 8.0, 0.0, 36.0, 0.5
   );
   private final NumberSetting i = this.rAsNumberSetting(
      "Predict Ticks", "Score new crystals and obsidian against where a moving target will be after this many ticks", 2.0, 0.0, 10.0, 1.0
   );
   private final NumberSetting x = this.rAsNumberSetting("Max Self Damage", "Maximum estimated self damage in HP", 6.0, 0.0, 36.0, 0.5);
   private final BooleanSetting N = this.EAsBooleanSetting("Anti Self", "Reject excessive or lethal estimated self damage", true);
   private final BooleanSetting W = this.EAsBooleanSetting("Players", "Target other survival players", true);
   private final BooleanSetting e = this.EAsBooleanSetting("Mobs", "Also target hostile mobs for combat or testing", false);
   private final BooleanSetting d = this.EAsBooleanSetting("Auto Switch", "Use hotbar crystals and restore the selected slot", true);
   private final BooleanSetting f = this.EAsBooleanSetting("Pause Using Item", "Pause while eating, drinking or using an item", true);
   private final BooleanSetting k = this.EAsBooleanSetting("Place", "Place crystals on existing obsidian or bedrock", true);
   private final BooleanSetting KB = this.EAsBooleanSetting("Place Obsidian", "Place an obsidian base first when no existing base is good enough", true);
   private final ModeSetting C = this.addSetting(
      new ModeSetting(
         "Obsidian Mode",
         "Best places obsidian when no base qualifies, or when a new one kills or adds Obsidian Gain; Lethal only where its crystal kills or pops; Damage only when no existing base qualifies",
         "Best",
         "Best",
         "Lethal",
         "Damage"
      )
   );
   private final NumberSetting G = this.rAsNumberSetting(
      "Obsidian Gain", "Extra target damage in HP a new obsidian base must add over the best existing base", 3.0, 0.0, 20.0, 0.5
   );
   private final NumberSetting Kz = this.rAsNumberSetting("Obsidian Delay", "Ticks after placing obsidian before the crystal goes on it", 1.0, 0.0, 10.0, 1.0);
   private final BooleanSetting KE = this.EAsBooleanSetting("Break", "Attack crystals that can damage a target", true);
   private final ModeSetting u = this.addSetting(
      new ModeSetting("Rotation", "Visible turns the player while your camera stays free; Crosshair waits for your aim", "Visible", "Visible", "Crosshair")
   );
   private final NumberSetting T = this.rAsNumberSetting("Turn Speed", "Maximum visible turn in degrees per tick", 45.0, 5.0, 180.0, 5.0);
   private final NumberSetting H = this.rAsNumberSetting("Aim Hold", "Consecutive aligned ticks before acting", 1.0, 1.0, 5.0, 1.0);
   private final NumberSetting K_ = this.rAsNumberSetting("Place Range", "Placement reach, capped by Range and native block reach", 4.5, 2.0, 6.0, 0.5);
   private final NumberSetting Z = this.rAsNumberSetting("Break Range", "Attack reach, capped by Range and native entity reach", 3.0, 2.0, 6.0, 0.5);
   private final NumberSetting I = this.rAsNumberSetting("Scan Interval", "Ticks to retain a valid selected action before rescoring", 2.0, 1.0, 10.0, 1.0);
   private final NumberSetting Kw = this.rAsNumberSetting(
      "Response Timeout", "Ticks to wait for server crystal spawn or removal before retrying", 10.0, 2.0, 40.0, 1.0
   );
   private final BooleanSetting m = this.EAsBooleanSetting("Pause Weakness", "Pause placement too when weakness prevents crystal attacks", true);
   private final BooleanSetting l = this.EAsBooleanSetting(
      "Pause On Kill", "Stop placing and breaking after a nearby opponent dies, so explosions spare their drops", false
   );
   private final NumberSetting Y = this.rAsNumberSetting("Kill Pause", "Seconds to stay paused after a kill", 10.0, 1.0, 60.0, 1.0);
   private final BooleanSetting Ks = this.EAsBooleanSetting("Work with Crystal", "Start while holding an end crystal", true);
   private final BooleanSetting U = this.EAsBooleanSetting("Work with Sword", "Start while holding a sword", true);
   private final BooleanSetting r = this.EAsBooleanSetting("Work with Totem", "Start while holding a totem", true);
   private final BooleanSetting p = this.EAsBooleanSetting("Work with Fist", "Start with an empty main hand", true);
   private final NumberSetting B = this.DAsNumberSetting("Switch Delay Min", 1.0);
   private final NumberSetting Q = this.DAsNumberSetting("Switch Delay Max", 50.0);
   private final NumberSetting Kc = this.DAsNumberSetting("Place Delay Min", 50.0);
   private final NumberSetting n = this.DAsNumberSetting("Place Delay Max", 100.0);
   private final NumberSetting V = this.DAsNumberSetting("Break Delay Min", 50.0);
   private final NumberSetting o = this.DAsNumberSetting("Break Delay Max", 100.0);
   private final BooleanSetting D = this.EAsBooleanSetting("Swap Back", "Restore your starting slot after releasing use", true);
   private final NumberSetting h = this.DAsNumberSetting("Swap Back Delay Min", 50.0);
   private final NumberSetting z = this.DAsNumberSetting("Swap Back Delay Max", 100.0);
   private static final double[][] g = new double[][]{{0.5, 0.5}, {0.15, 0.15}, {0.15, 0.85}, {0.85, 0.15}, {0.85, 0.85}};
   private static final class_2350[] E = new class_2350[]{
      class_2350.field_11036, class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034, class_2350.field_11033
   };
   private static final int J = 24;
   private static final int w = 96;
   public static final double K6 = 1.5;
   private AutoCrystal.Type_g KD;
   private long K;
   private String Kb = "";
   private final Map<class_1309, class_243> q = new IdentityHashMap<>();
   private class_2338 KO;
   private class_1309 S;
   private Object P;
   private Object v;
   private int KY;
   private String K8 = "";
   private Object j;
   private class_1309 s;
   private long O;
   private long X;
   private final com.larpclient.TimerUtil A = new com.larpclient.TimerUtil();
   private static AutoCrystal Kn;
   private final GuiColorPalette t = new GuiColorPalette();
   private String b = "Waiting for a target";

   @Override
   public PlacementPreview placementHighlight() {
      return this.a;
   }

   public static AutoCrystal vAsAutoCrystal() {
      return Kn;
   }

   public List<Setting<?>> HAsList() {
      return List.of(this.k, this.KE, this.L, this.K_, this.Z, this.R, this.y, this.Kw, this.I, this.d);
   }

   public List<Setting<?>> NAsList() {
      return List.of(this.KB, this.C, this.G, this.Kz);
   }

   public List<Setting<?>> zAsList() {
      return List.of(this.W, this.e, this.Kj, this.i);
   }

   public List<Setting<?>> kAsList() {
      return List.of(this.u, this.T, this.H);
   }

   public List<Setting<?>> VAsList() {
      return List.of(this.F, this.M, this.N, this.x, this.f, this.m, this.l, this.Y);
   }

   public AutoCrystal() {
      super("AutoCrystal", "Automatically place and break end crystals", Category.COMBAT, -1);
      Kn = this;
      this.T.visibleWhen(() -> this.u.pAsBoolean("Visible"));
      this.K_.visibleWhen(this.k::getValue);
      this.R.visibleWhen(this.k::getValue);
      this.KB.visibleWhen(this.k::getValue);
      this.C.visibleWhen(() -> this.k.getValue() && this.KB.getValue());
      this.G.visibleWhen(() -> this.k.getValue() && this.KB.getValue() && this.C.pAsBoolean("Best"));
      this.Kz.visibleWhen(() -> this.k.getValue() && this.KB.getValue());
      this.Z.visibleWhen(this.KE::getValue);
      this.y.visibleWhen(this.KE::getValue);
      this.x.visibleWhen(this.N::getValue);
      this.Y.visibleWhen(this.l::getValue);
      this.l.onChanged(arg1 -> {
         if (!arg1) {
            this.X = 0L;
         }
      });
      this.u.onChanged(arg1 -> {
         this.eAsVoid();
         this.tAsVoid();
      });

      for (Setting setting : List.of(this.Ks, this.U, this.r, this.p, this.B, this.Q, this.Kc, this.n, this.V, this.o, this.D, this.h, this.z)) {
         setting.visibleWhen(() -> false);
      }

      this.a = new PlacementPreview(this, arg1 -> this.addSetting(arg1), 0.5, 0.3);
   }

   private NumberSetting rAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   private BooleanSetting EAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
   }

   private NumberSetting DAsNumberSetting(String arg1, double arg2) {
      return this.rAsNumberSetting(arg1, "Random delay endpoint in milliseconds; reversed endpoints are ordered automatically", arg2, 0.0, 500.0, 1.0);
   }

   public static long yAsLong(double arg0, double arg2, double arg4) {
      long i = Math.round(Math.min(arg0, arg2));
      long j = Math.round(Math.max(arg0, arg2));
      return i + Math.min(j - i, (long)(Math.clamp(arg4, 0.0, 1.0) * (j - i + 1L)));
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<ReachHelper> getNetworkImpacts() {
      return Set.of(com.larpclient.module.ReachHelper.VANILLA_INPUT, com.larpclient.module.ReachHelper.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? this.b : "";
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.ZAsVoid();
         this.a.SAsVoid();
         ClientLog.GAsVoid(
            "AutoCrystal",
            "Autonomous target selection enabled; native reach, damage limits and final look-ray validation; obsidian bases {}",
            this.KB.getValue() ? this.C.getValue() : "off"
         );
      }
   }

   @Override
   public void onDisable() {
      this.ZAsVoid();
      ClientLog.GAsVoid("AutoCrystal", "Autonomous actions cancelled; target and server-response waits cleared");
   }

   private void ZAsVoid() {
      this.t.zAsVoid();
      this.eAsVoid();
      this.tAsVoid();
      this.a.rAsVoid();
      this.KS = null;
      this.c = null;
      this.KO = null;
      this.S = null;
      this.X = 0L;
      this.K = 0L;
      this.q.clear();
      this.b = "Waiting for a target";
   }

   private boolean wAsBoolean() {
      return this.isRuntimeActive()
         && this.isInGame()
         && BlockPlaceQueue.jAsBoolean()
         && mc.method_1569()
         && this.yAsBoolean()
         && (!this.f.getValue() || !mc.field_1724.method_6115())
         && (!this.m.getValue() || !this.hAsBoolean());
   }

   private boolean yAsBoolean() {
      FreecamCamera.Type_u p5$type_u = FreecamCamera.NAsP5_Type_u();
      return this.u.pAsBoolean("Visible") ? FreecamCamera.fAsBoolean(FreecamCamera.Type_u.AUTOCRYSTAL) : p5$type_u == FreecamCamera.Type_u.NONE;
   }

   private void tAsVoid() {
      this.P = this.v = null;
      FreecamCamera.GAsVoid(FreecamCamera.Type_u.AUTOCRYSTAL);
   }

   public boolean zAsBoolean() {
      if (!this.isEnabled() || false) {
         return false;
      } else if (this.isRuntimeActive()
         && this.u.pAsBoolean("Visible")
         && mc.field_1724 != null
         && this.P == mc.field_1724
         && this.v == mc.field_1687
         && mc.field_1724.field_6012 >= this.KY
         && (!this.f.getValue() || !mc.field_1724.method_6115())) {
         int i = mc.field_1724.field_6012 - this.KY;
         return i <= 1 || (this.t.JAsBoolean() || this.t.UAsBoolean()) && i <= this.Kw.getValue();
      } else {
         return false;
      }
   }

   public float DAsFloat(float arg1) {
      if (!this.isEnabled() || false) {
         return arg1;
      } else if (this.isRuntimeActive() && FreecamCamera.NAsP5_Type_u() == FreecamCamera.Type_u.AUTOCRYSTAL) {
         mc.field_1724.method_5847(mc.field_1724.method_36454());
         return mc.field_1724.method_36454();
      } else {
         return arg1;
      }
   }

   private boolean UAsBoolean(class_1309 arg1) {
      return arg1.method_5805() && !arg1.method_31481() && this.dAsBoolean(arg1);
   }

   private boolean dAsBoolean(class_1309 arg1) {
      if (arg1 == mc.field_1724
         || arg1.method_7325()
         || arg1.method_73183() != mc.field_1687
         || mc.field_1724.method_5739(arg1) > this.Kj.getValue()
         || mc.field_1724.method_5722(arg1)) {
         return false;
      } else if (arg1 instanceof class_1657 class_1657) {
         if (this.W.getValue() && !class_1657.method_31549().field_7480) {
            MCFriend mcfriend = LarpClient.CAsLarpClient().mAsF().EAsModule(MCFriend.class);
            return mcfriend == null || !mcfriend.SAsBoolean(class_1657.method_5477().getString());
         } else {
            return false;
         }
      } else {
         return this.e.getValue() && arg1 instanceof class_1569;
      }
   }

   public static double hAsDouble(double arg0, double arg2, double arg4) {
      double d0 = arg4 > 0.0 && arg0 <= arg4 ? Math.min(arg2, 1.5) : arg2;
      return Math.min(d0, arg0);
   }

   public static boolean HAsBoolean(String arg0, double arg1, boolean arg3, double arg4, boolean arg6, double arg7) {
      if (Double.isNaN(arg1)) {
         return true;
      } else if (arg3) {
         return false;
      } else {
         return switch (arg0) {
            case "Lethal" -> arg6;
            case "Damage" -> false;
            default -> arg6 || arg4 >= arg1 + arg7;
         };
      }
   }

   private AutoCrystal.Type_b NAsAutoCrystal_Type_b(class_243 arg1, List<class_1309> arg2) {
      return this.qAsAutoCrystal_Type_b(arg1, arg2, null, null, false, false);
   }

   private static double aAsDouble(class_1309 arg0) {
      return arg0.method_6032() + arg0.method_6067();
   }

   private double GAsDouble(class_1309 arg1) {
      return hAsDouble(aAsDouble(arg1), this.F.getValue(), this.M.getValue());
   }

   private class_243 BAsVec3d(class_1309 arg1) {
      int i = this.i.getValue().intValue();
      return i <= 0 ? class_243.field_1353 : this.q.computeIfAbsent(arg1, var1x -> {
         class_243 class_243 = new class_243(var1x.method_23317() - var1x.field_6014, 0.0, var1x.method_23321() - var1x.field_5969);
         if (!(class_243.method_1027() < 1.0E-6) && !(class_243.method_1027() > 1.0)) {
            class_243 class_243x = class_243.method_1021(i);
            return mc.field_1687.method_8587(var1x, var1x.method_5829().method_997(class_243x)) ? class_243x : class_243.field_1353;
         } else {
            return class_243.field_1353;
         }
      });
   }

   private AutoCrystal.Type_b qAsAutoCrystal_Type_b(class_243 arg1, List<class_1309> arg2, AutoCrystal.Type_h arg3, class_2338 arg4, boolean arg5, boolean arg6) {
      double d0 = FogRenderHelper.aAsFloat(mc.field_1724, arg1, arg4);
      if (this.N.getValue() && !FogRenderHelper.uAsBoolean(d0, this.x.getValue(), mc.field_1724.method_6032() + mc.field_1724.method_6067())) {
         if (arg3 != null) {
            arg3.E++;
            arg3.Y = Math.min(arg3.Y, d0);
         }

         return null;
      } else {
         AutoCrystal.Type_b autocrystal$type_b = null;

         for (class_1309 class_1309 : arg2) {
            if (this.UAsBoolean(class_1309)) {
               double d1 = FogRenderHelper.DAsFloat(class_1309, arg1, arg4, arg5 ? this.BAsVec3d(class_1309) : class_243.field_1353);
               if (!(d1 <= 0.0) && !(d1 < this.GAsDouble(class_1309))) {
                  if (!arg6 || !(d1 < aAsDouble(class_1309))) {
                     AutoCrystal.Type_b autocrystal$type_b1 = new AutoCrystal.Type_b(class_1309, d1, d0, d1 >= aAsDouble(class_1309));
                     if (autocrystal$type_b == null || autocrystal$type_b1.value() > autocrystal$type_b.value()) {
                        autocrystal$type_b = autocrystal$type_b1;
                     }
                  } else if (arg3 != null && (Double.isNaN(arg3.H) || d1 - aAsDouble(class_1309) > arg3.k - arg3.H)) {
                     arg3.k = d1;
                     arg3.H = aAsDouble(class_1309);
                  }
               } else if (arg3 != null) {
                  arg3.r = Math.max(arg3.r, d1);
               }
            }
         }

         return autocrystal$type_b;
      }
   }

   private Optional<class_243> PAsOptional(class_1511 arg1, class_243 arg2) {
      return BlockPlaceQueue.nAsOptional(arg1, this.ZAsDouble(), arg2 == null ? arg1.method_5829().method_1005() : arg2, arg2);
   }

   public static class_238 ZAsBox(class_2338 arg0) {
      return class_1299.field_6110.method_18386().method_30757(class_243.method_24955(arg0.method_10084()));
   }

   public static List<class_243> HAsList(class_2338 arg0, class_243 arg1) {
      ArrayList arraylist = new ArrayList(15);
      class_243 class_243 = net.minecraft.class_243.method_24953(arg0);

      for (class_2350 class_2350 : E) {
         int i = class_2350.method_10148();
         int j = class_2350.method_10164();
         int k = class_2350.method_10165();
         if (!(
            (arg1.field_1352 - class_243.field_1352 - i * 0.5) * i
                  + (arg1.field_1351 - class_243.field_1351 - j * 0.5) * j
                  + (arg1.field_1350 - class_243.field_1350 - k * 0.5) * k
               <= 0.0
         )) {
            for (double[] adouble : g) {
               double d0 = adouble[0];
               double d1 = adouble[1];

               arraylist.add(switch (class_2350.method_10166()) {
                  case field_11052 -> new class_243(arg0.method_10263() + d0, arg0.method_10264() + (j > 0 ? 1 : 0), arg0.method_10260() + d1);
                  case field_11048 -> new class_243(arg0.method_10263() + (i > 0 ? 1 : 0), arg0.method_10264() + d0, arg0.method_10260() + d1);
                  case field_11051 -> new class_243(arg0.method_10263() + d0, arg0.method_10264() + d1, arg0.method_10260() + (k > 0 ? 1 : 0));
                  default -> throw new MatchException(null, null);
               });
            }
         }
      }

      return arraylist;
   }

   @Override
   public void onTick() {
      if (true) {
         this.a.mAsVoid(null);
         if (!this.isInGame()) {
            this.ZAsVoid();
         } else {
            if (this.KS != mc.field_1724 || this.c != mc.field_1687) {
               this.ZAsVoid();
               this.KS = mc.field_1724;
               this.c = mc.field_1687;
            }

            this.hAsVoid();
            String s = ((this.b.contains(":")) ? 0 : 1) == 0 ? this.b.substring(0, this.b.indexOf(58)) : this.b;
            if (((s.equals(this.K8)) ? 1 : 0) == 0) {
               this.K8 = s;
               ClientLog.XAsVoid("AutoCrystal", "Status: {}", this.b);
            }
         }
      }
   }

   private void hAsVoid() {
      this.q.clear();
      if (!this.wAsBoolean()) {
         this.eAsVoid();
         this.b = "Paused: held-use optimizer, screen, focus, camera, item use or weakness";
      } else {
         long i = mc.field_1687.method_75260();
         if (i < this.X) {
            this.eAsVoid();
            this.b = String.format(Locale.ROOT, "Paused after kill: %.1f s left", (this.X - i) / 20.0);
         } else {
            this.t
               .AAsVoid(
                  i,
                  arg0 -> mc.field_1687.method_8469(arg0) != null,
                  arg0 -> !mc.field_1687
                     .method_8333((class_1297)null, new class_238(arg0.method_10084()).method_1012(0.0, 1.0, 0.0), var0x -> var0x instanceof class_1511)
                     .isEmpty()
               );
            if (!this.t.JAsBoolean() && !this.t.UAsBoolean()) {
               this.KO = null;
            } else {
               this.a.mAsVoid(this.KO);
               if (this.S != null && this.UAsBoolean(this.S)) {
                  SharedRenderEffects.UAsVoid(this.S);
               }
            }

            if (this.KD != null && i - this.KD.created() < this.I.getValue() && this.aAsBoolean(this.KD)) {
               this.IAsVoid(this.KD, i);
            } else {
               this.KD = null;
               ArrayList arraylist = new ArrayList();

               for (class_1297 class_1297 : mc.field_1687.method_18112()) {
                  if (class_1297 instanceof class_1309 class_1309 && this.UAsBoolean(class_1309)) {
                     arraylist.add(class_1309);
                  }
               }

               arraylist.sort(Comparator.comparingDouble(entity -> mc.field_1724.method_5858((class_1297)entity)));
               if (arraylist.size() > 8) {
                  arraylist = new ArrayList(arraylist.subList(0, 8));
               }

               if (arraylist.isEmpty()) {
                  this.b = "No target (enable Mobs to test on hostile mobs)";
               } else {
                  if (this.KE.getValue() && !this.hAsBoolean()) {
                     class_1511 class_1511 = null;
                     AutoCrystal.Type_b autocrystal$type_b2 = null;
                     class_243 class_243 = null;

                     for (class_1297 class_1297x : mc.field_1687.method_18112()) {
                        if (class_1297x instanceof class_1511 class_1511x
                           && this.t.cAsBoolean(i, class_1297x.method_5628())
                           && !(BlockPlaceQueue.HAsDouble(class_1297x) > this.ZAsDouble())) {
                           AutoCrystal.Type_b autocrystal$type_b = this.NAsAutoCrystal_Type_b(class_1297x.method_73189(), arraylist);
                           if (autocrystal$type_b != null && (autocrystal$type_b2 == null || !(autocrystal$type_b.value() <= autocrystal$type_b2.value()))) {
                              Optional optional = this.PAsOptional(class_1511x, null);
                              if (!optional.isEmpty()) {
                                 class_1511 = class_1511x;
                                 autocrystal$type_b2 = autocrystal$type_b;
                                 class_243 = (class_243)optional.get();
                              }
                           }
                        }
                     }

                     if (class_1511 != null) {
                        this.KD = new AutoCrystal.Type_g(null, class_1511, autocrystal$type_b2.target(), i, class_243, null);
                        this.IAsVoid(this.KD, i);
                        return;
                     }
                  }

                  if (this.t.UAsBoolean()) {
                     this.b = "Waiting for crystal removal";
                  } else if (!this.k.getValue()) {
                     this.b = "No suitable crystal to break";
                  } else if (this.t.JAsBoolean()) {
                     this.b = "Waiting for crystal spawn";
                  } else if (!this.t.IAsBoolean(i)) {
                     this.b = "Placement cooldown";
                  } else if (this.jAsInt() == -1) {
                     this.b = "No crystals in hands or hotbar";
                  } else {
                     class_3965 class_3965 = null;
                     AutoCrystal.Type_b autocrystal$type_b3 = null;
                     AutoCrystal.Type_h autocrystal$type_h = new AutoCrystal.Type_h();
                     int j = (int)Math.ceil(this.JAsDouble());
                     class_2338 class_2338 = net.minecraft.class_2338.method_49638(mc.field_1724.method_33571());

                     for (class_2338 class_2338x : class_2338.method_10097(class_2338.method_10069(-j, -j, -j), class_2338.method_10069(j, j, j))) {
                        class_2338 class_2338xx = class_2338x.method_10062();
                        class_3965 class_3965x = this.gAsBlockHitResult(class_2338xx, null);
                        if (class_3965x != null) {
                           autocrystal$type_h.C++;
                           AutoCrystal.Type_b autocrystal$type_b1 = this.qAsAutoCrystal_Type_b(
                              class_243.method_24955(class_2338xx.method_10084()), arraylist, autocrystal$type_h, null, true, false
                           );
                           if (autocrystal$type_b1 != null && (autocrystal$type_b3 == null || autocrystal$type_b1.value() > autocrystal$type_b3.value())) {
                              class_3965 = class_3965x;
                              autocrystal$type_b3 = autocrystal$type_b1;
                           }
                        }
                     }

                     if (this.KB.getValue() && (autocrystal$type_b3 == null || !autocrystal$type_b3.lethal() && !this.C.pAsBoolean("Damage"))) {
                        AutoCrystal.Type_g autocrystal$type_g = this.WAsAutoCrystal_Type_g(arraylist, autocrystal$type_b3, i, autocrystal$type_h);
                        if (autocrystal$type_g != null) {
                           this.KD = autocrystal$type_g;
                           this.IAsVoid(this.KD, i);
                           return;
                        }

                        if (class_3965 == null) {
                           this.b = this.Kb;
                           return;
                        }
                     }

                     if (class_3965 == null) {
                        this.b = this.NAsString(autocrystal$type_h);
                     } else {
                        this.KD = new AutoCrystal.Type_g(class_3965.method_17777(), null, autocrystal$type_b3.target(), i, class_3965.method_17784(), null);
                        this.IAsVoid(this.KD, i);
                     }
                  }
               }
            }
         }
      }
   }

   private AutoCrystal.Type_g WAsAutoCrystal_Type_g(List<class_1309> arg1, AutoCrystal.Type_b arg2, long arg3, AutoCrystal.Type_h arg5) {
      boolean flag = this.C.pAsBoolean("Lethal");
      double d0 = arg2 == null ? 0.0 / 0.0 : arg2.damage();
      if (arg3 < this.K) {
         this.Kb = "Waiting for a crystal on the new obsidian";
         return null;
      } else if (BlockPlacementController.qAsInt(class_1802.field_8281, this.d.getValue()) == -1) {
         this.Kb = this.NAsString(arg5) + "; no obsidian in hands or hotbar";
         return null;
      } else {
         class_243 class_243 = mc.field_1724.method_33571();
         double d1 = this.JAsDouble();
         int i = (int)Math.ceil(d1);
         class_2338 class_2338 = net.minecraft.class_2338.method_49638(class_243);
         ArrayList arraylist = new ArrayList();

         for (class_2338 class_2338x : class_2338.method_10097(class_2338.method_10069(-i, -i, -i), class_2338.method_10069(i, i, i))) {
            if (this.VAsBoolean(class_2338x, class_243, d1)) {
               class_243 class_243x = class_243.method_24955(class_2338x.method_10084());
               double d2 = 1.7976931348623157E308;

               for (class_1309 class_1309 : arg1) {
                  double d3 = class_1309.method_73189().method_1019(this.BAsVec3d(class_1309)).method_1022(class_243x);
                  double d4 = flag ? aAsDouble(class_1309) : this.GAsDouble(class_1309);
                  if (arg2 != null && this.C.pAsBoolean("Best")) {
                     d4 = Math.max(d4, Math.min(aAsDouble(class_1309), d0 + this.G.getValue()));
                  }

                  if (FogRenderHelper.vAsFloat(d3, 1.0) * 1.5 >= d4) {
                     d2 = Math.min(d2, d3);
                  }
               }

               if (d2 < 1.7976931348623157E308) {
                  arraylist.add(new AutoCrystal.Type_y(class_2338x.method_10062(), d2));
               }
            }
         }

         arraylist.sort(Comparator.comparingDouble(AutoCrystal.Type_y::distance));
         AutoCrystal.Type_h autocrystal$type_h = new AutoCrystal.Type_h();
         AutoCrystal.Type_b autocrystal$type_b = null;
         class_3965 class_3965 = null;
         class_2338 class_2338xx = null;
         int j = 0;

         for (Object _o : arraylist.subList(0, Math.min(96, arraylist.size()))) {
            AutoCrystal.Type_y autocrystal$type_y = (AutoCrystal.Type_y)_o;
            if (j >= 24) {
               break;
            }

            class_2338 class_2338xxx = autocrystal$type_y.pos();
            if (this.ZAsBoolean(class_2338xxx) && this.XAsBoolean(class_2338xxx, class_243, d1)) {
               class_3965 class_3965x = BlockPlacementController.HAsBlockHitResult(class_2338xxx, class_1802.field_8281, d1, true, this.d.getValue());
               if (class_3965x != null) {
                  autocrystal$type_h.C++;
                  j++;
                  AutoCrystal.Type_b autocrystal$type_b1 = this.qAsAutoCrystal_Type_b(
                     class_243.method_24955(class_2338xxx.method_10084()), arg1, autocrystal$type_h, class_2338xxx, true, flag
                  );
                  if (autocrystal$type_b1 != null
                     && HAsBoolean(this.C.getValue(), d0, false, autocrystal$type_b1.damage(), autocrystal$type_b1.lethal(), this.G.getValue())
                     && (autocrystal$type_b == null || !(autocrystal$type_b1.value() <= autocrystal$type_b.value()))) {
                     autocrystal$type_b = autocrystal$type_b1;
                     class_3965 = class_3965x;
                     class_2338xx = class_2338xxx;
                  }
               }
            }
         }

         if (autocrystal$type_b == null) {
            this.Kb = this.jAsString(autocrystal$type_h, flag);
            return null;
         } else {
            return new AutoCrystal.Type_g(class_2338xx, null, autocrystal$type_b.target(), arg3, class_3965.method_17784(), class_3965);
         }
      }
   }

   private boolean VAsBoolean(class_2338 arg1, class_243 arg2, double arg3) {
      if (!(arg2.method_1025(class_243.method_24953(arg1)) > (arg3 + 1.0) * (arg3 + 1.0))
         && BlockPlacementController.jAsBoolean(arg1)
         && mc.field_1687.method_22347(arg1.method_10084())) {
         if (this.KE.getValue() && TextWrapHelper.lAsDouble(arg2, ZAsBox(arg1)) > this.ZAsDouble()) {
            return false;
         } else {
            for (class_2350 class_2350 : class_2350.values()) {
               if (BlockPlacementController.CAsBoolean(arg1.method_10093(class_2350))) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private boolean ZAsBoolean(class_2338 arg1) {
      return mc.field_1687.method_8335((class_1297)null, new class_238(arg1).method_1012(0.0, 2.0, 0.0)).isEmpty();
   }

   private boolean XAsBoolean(class_2338 arg1, class_243 arg2, double arg3) {
      for (class_243 class_243 : HAsList(arg1, arg2)) {
         if (!(arg2.method_1025(class_243) > arg3 * arg3)
            && mc.field_1687.method_17742(new class_3959(arg2, class_243, class_3960.field_17559, class_242.field_1348, mc.field_1724)).method_17783()
               == class_240.field_1333) {
            return true;
         }
      }

      return false;
   }

   private class_3965 JAsBlockHitResult(class_3965 arg1, class_2338 arg2, class_243 arg3) {
      class_3965 class_3965 = BlockPlacementController.BAsBlockHitResult(arg1.method_17777(), arg3, this.JAsDouble());
      if (class_3965 != null && class_3965.method_17780() == arg1.method_17780() && BlockPlacementController.CAsBoolean(class_3965.method_17777())) {
         BlockPlacementController.Type_i blockplacementcontroller$type_i = BlockPlacementController.vAsRe_Type_i(
            class_3965, class_1802.field_8281, this.d.getValue()
         );
         return blockplacementcontroller$type_i != null && blockplacementcontroller$type_i.target().equals(arg2) ? class_3965 : null;
      } else {
         return null;
      }
   }

   private String jAsString(AutoCrystal.Type_h arg1, boolean arg2) {
      if (arg1.C == 0) {
         return "No reachable obsidian or bedrock base, or open spot to place one";
      } else {
         return arg2 && !Double.isNaN(arg1.H) && arg1.E < arg1.C
            ? String.format(Locale.ROOT, "No lethal obsidian spot: best %.1f HP against %.1f HP health", arg1.k, arg1.H)
            : this.NAsString(arg1);
      }
   }

   public void AAsVoid(class_2663 arg1) {
      if (this.isEnabled()
         && true
         && arg1.method_11470() == 3
         && this.l.getValue()
         && this.isRuntimeActive()
         && this.isInGame()
         && arg1.method_11469(mc.field_1687) instanceof class_1309 class_1309
         && this.dAsBoolean(class_1309)) {
         this.X = mc.field_1687.method_75260() + Math.round(this.Y.getValue() * 20.0);
         this.t.zAsVoid();
         this.eAsVoid();
         this.tAsVoid();
         this.KO = null;
         this.S = null;
         this.b = String.format(Locale.ROOT, "Paused after kill: %.1f s left", this.Y.getValue());
         ClientLog.GAsVoid(
            "AutoCrystal",
            "{} died nearby; placing and breaking paused for {} s to protect drops",
            class_1309.method_5477().getString(),
            this.Y.getValue().intValue()
         );
      }
   }

   private String NAsString(AutoCrystal.Type_h arg1) {
      if (arg1.C == 0) {
         return "No reachable obsidian or bedrock base";
      } else {
         return arg1.E == arg1.C
            ? String.format(Locale.ROOT, "Self damage too high: lowest %.1f HP, Max Self Damage %.1f", arg1.Y, this.x.getValue())
            : String.format(Locale.ROOT, "Target damage too low: best %.1f HP, Min Damage %.1f", arg1.r, this.F.getValue());
      }
   }

   private void eAsVoid() {
      this.KD = null;
      this.j = null;
      this.s = null;
      this.A.VAsVoid();
      BlockPlaceQueue.KAsVoid(this);
   }

   private double JAsDouble() {
      return Math.min(this.L.getValue(), Math.min(this.K_.getValue(), mc.field_1724.method_55754()));
   }

   private double ZAsDouble() {
      return Math.min(this.L.getValue(), Math.min(this.Z.getValue(), mc.field_1724.method_55755()));
   }

   private boolean hAsBoolean() {
      return mc.field_1724.method_6059(class_1294.field_5911) && mc.field_1724.method_45325(class_5134.field_23721) <= 0.0;
   }

   private boolean aAsBoolean(AutoCrystal.Type_g arg1) {
      if (this.wAsBoolean() && this.UAsBoolean(arg1.victim())) {
         long i = mc.field_1687.method_75260();
         if (arg1.crystal() != null) {
            return this.KE.getValue()
               && !this.hAsBoolean()
               && this.t.cAsBoolean(i, arg1.crystal().method_5628())
               && this.PAsOptional(arg1.crystal(), arg1.aim()).isPresent()
               && this.NAsAutoCrystal_Type_b(arg1.crystal().method_73189(), List.of(arg1.victim())) != null;
         } else if (arg1.support() != null) {
            class_243 class_243 = mc.field_1724.method_33571();
            return this.k.getValue()
               && this.KB.getValue()
               && this.t.IAsBoolean(i)
               && i >= this.K
               && this.jAsInt() != -1
               && BlockPlacementController.qAsInt(class_1802.field_8281, this.d.getValue()) != -1
               && this.VAsBoolean(arg1.base(), class_243, this.JAsDouble())
               && this.ZAsBoolean(arg1.base())
               && this.XAsBoolean(arg1.base(), class_243, this.JAsDouble())
               && this.JAsBlockHitResult(arg1.support(), arg1.base(), arg1.aim().method_1020(class_243)) != null
               && this.qAsAutoCrystal_Type_b(
                     class_243.method_24955(arg1.base().method_10084()), List.of(arg1.victim()), null, arg1.base(), true, this.C.pAsBoolean("Lethal")
                  )
                  != null;
         } else {
            return this.k.getValue()
               && this.t.IAsBoolean(i)
               && this.jAsInt() != -1
               && this.gAsBlockHitResult(arg1.base(), arg1.aim()) != null
               && this.qAsAutoCrystal_Type_b(class_243.method_24955(arg1.base().method_10084()), List.of(arg1.victim()), null, null, true, false) != null;
         }
      } else {
         return false;
      }
   }

   private boolean UAsBoolean(AutoCrystal.Type_g arg1) {
      if (arg1.support() != null) {
         return this.JAsBlockHitResult(arg1.support(), arg1.base(), mc.field_1724.method_5720()) != null;
      } else {
         return arg1.crystal() != null ? BlockPlaceQueue.nAsBoolean(arg1.crystal(), this.ZAsDouble()) : BlockPlaceQueue.TAsBlockHitResult(arg1.base(), this.JAsDouble()) != null;
      }
   }

   public void LAsVoid() {
      if (this.isEnabled()
         && true
         && this.isRuntimeActive()
         && this.isInGame()
         && this.KD != null
         && this.O == mc.field_1687.method_75260()) {
         if (BlockPlaceQueue.nAsBoolean(this) && this.aAsBoolean(this.KD)) {
            if (this.u.pAsBoolean("Visible")) {
               if (!FreecamCamera.fAsBoolean(FreecamCamera.Type_u.AUTOCRYSTAL)) {
                  this.A.VAsVoid();
                  return;
               }

               FreecamCamera.jAsVoid(FreecamCamera.Type_u.AUTOCRYSTAL);
               this.P = mc.field_1724;
               this.v = mc.field_1687;
               this.KY = mc.field_1724.field_6012;
               float[] afloat = AimAngleHelper.QAsFloatArray(mc.field_1724.method_33571(), this.KD.aim());
               float[] afloat1 = com.larpclient.TimerUtil.JAsFloatArray(
                  mc.field_1724.method_36454(), mc.field_1724.method_36455(), afloat[0], afloat[1], this.T.getValue()
               );
               AimAngleHelper.yAsVoid(AimAngleHelper.Type_s.AUTOCRYSTAL, afloat1[0], afloat1[1], 1.0);
               AimAngleHelper.aAsVoid();
            }

            this.A.hAsVoid(mc.field_1724.field_6012, this.UAsBoolean(this.KD));
            this.b = this.A.EAsBoolean(mc.field_1724.field_6012, this.H.getValue().intValue())
               ? "Aim ready"
               : (
                  !this.u.pAsBoolean("Visible")
                     ? "Waiting for your crosshair"
                     : (this.KD.support() != null ? "Aiming at obsidian spot" : "Aiming at crystal action")
               );
         } else {
            this.A.VAsVoid();
         }
      }
   }

   private boolean qAsBoolean(AutoCrystal.Type_g arg1) {
      return this.KD == arg1
         && this.O == mc.field_1687.method_75260()
         && this.aAsBoolean(arg1)
         && this.A.EAsBoolean(mc.field_1724.field_6012, this.H.getValue().intValue())
         && this.UAsBoolean(arg1);
   }

   private void IAsVoid(AutoCrystal.Type_g arg1, long arg2) {
      class_2338 class_2338 = arg1.base() != null ? arg1.base() : arg1.crystal().method_24515().method_10074();
      this.a.mAsVoid(class_2338);
      SharedRenderEffects.UAsVoid(arg1.victim());
      this.S = arg1.victim();
      this.O = arg2;
      Object object = arg1.support() != null ? new AutoCrystal.Type_z(arg1.base()) : (arg1.crystal() == null ? arg1.base() : arg1.crystal());
      if (!Objects.equals(this.j, object) || this.s != arg1.victim()) {
         this.A.VAsVoid();
      }

      this.j = object;
      this.s = arg1.victim();
      if (arg1.crystal() != null) {
         BlockPlaceQueue.tAsVoid(this, arg1.crystal(), this.ZAsDouble(), false, () -> this.qAsBoolean(arg1), 1, () -> {
            this.t.gAsVoid(mc.field_1687.method_75260(), arg1.crystal().method_5628(), this.y.getValue().intValue(), this.Kw.getValue().intValue());
            this.KO = class_2338;
            this.b = "Waiting for crystal removal";
            this.eAsVoid();
         }, var2x -> {
            if (this.qAsBoolean(arg1)) {
               this.b = "Waiting: " + var2x;
            }
         });
      } else if (arg1.support() != null) {
         BlockPlaceQueue.UAsVoid(this, () -> this.tAsVoid(arg1), () -> this.qAsBoolean(arg1));
      } else {
         BlockPlaceQueue.UAsVoid(this, () -> this.XAsVoid(arg1.base()), () -> this.qAsBoolean(arg1));
      }
   }

   private void tAsVoid(AutoCrystal.Type_g arg1) {
      class_3965 class_3965 = this.JAsBlockHitResult(arg1.support(), arg1.base(), mc.field_1724.method_5720());
      int i = BlockPlacementController.qAsInt(class_1802.field_8281, this.d.getValue());
      if (class_3965 != null && i != -1) {
         int j = mc.field_1724.method_31548().method_67532();
         int k = i >= 0 && i != j ? 1 : 0;

         try {
            if (k != 0) {
               mc.field_1724.method_31548().method_61496(i);
            }

            class_1268 class_1268 = i == -2 ? net.minecraft.class_1268.field_5810 : net.minecraft.class_1268.field_5808;
            class_1269 class_1269 = mc.field_1761.method_2896(mc.field_1724, class_1268, class_3965);
            long l = mc.field_1687.method_75260();
            if (class_1269.method_23665()) {
               mc.field_1724.method_6104(class_1268);
               this.t.nAsVoid(l, this.Kz.getValue().intValue());
               this.K = l + this.Kw.getValue().intValue();
               this.b = "Placed obsidian; crystal next";
               ClientLog.XAsVoid(
                  "AutoCrystal", "Obsidian base at {} for {} ({} mode)", arg1.base().method_23854(), arg1.victim().method_5477().getString(), this.C.getValue()
               );
            } else {
               this.t.nAsVoid(l, this.R.getValue().intValue());
               this.b = "Obsidian placement rejected; retrying";
            }

            this.eAsVoid();
         } finally {
            if (k != 0) {
               mc.field_1724.method_31548().method_61496(j);
            }
         }
      }
   }

   private int jAsInt() {
      if (mc.field_1724.method_6079().method_31574(class_1802.field_8301)) {
         return -2;
      } else {
         int i = mc.field_1724.method_31548().method_67532();
         if (mc.field_1724.method_6047().method_31574(class_1802.field_8301)) {
            return i;
         } else {
            if (this.d.getValue()) {
               for (int j = 0; j < 9; j++) {
                  if (mc.field_1724.method_31548().method_5438(j).method_31574(class_1802.field_8301)) {
                     return j;
                  }
               }
            }

            return -1;
         }
      }
   }

   private class_3965 gAsBlockHitResult(class_2338 arg1, class_243 arg2) {
      if (mc.field_1687.method_22340(arg1) && mc.field_1687.method_8621().method_11952(arg1)) {
         class_2680 class_2680 = mc.field_1687.method_8320(arg1);
         if ((class_2680.method_27852(class_2246.field_10540) || class_2680.method_27852(class_2246.field_9987))
            && mc.field_1687.method_22347(arg1.method_10084())
            && mc.field_1687.method_8335(null, new class_238(arg1.method_10084()).method_1012(0.0, 1.0, 0.0)).isEmpty()) {
            class_243 class_243 = mc.field_1724.method_33571();
            double d0 = this.JAsDouble();
            if (class_243.method_1025(class_243.method_24953(arg1)) > (d0 + 1.0) * (d0 + 1.0)) {
               return null;
            } else if (this.KE.getValue() && TextWrapHelper.lAsDouble(class_243, ZAsBox(arg1)) > this.ZAsDouble()) {
               return null;
            } else {
               if (arg2 != null) {
                  class_3965 class_3965 = BlockPlaceQueue.eAsBlockHitResult(arg1, d0, arg2.method_1020(class_243));
                  if (class_3965 != null) {
                     return class_3965;
                  }
               }

               for (class_243 class_243x : HAsList(arg1, class_243)) {
                  class_3965 class_3965 = BlockPlaceQueue.eAsBlockHitResult(arg1, d0, class_243x.method_1020(class_243));
                  if (class_3965 != null) {
                     return class_3965;
                  }
               }

               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void XAsVoid(class_2338 arg1) {
      class_3965 class_3965 = BlockPlaceQueue.TAsBlockHitResult(arg1, this.JAsDouble());
      int i = this.jAsInt();
      if (class_3965 != null && i != -1 && this.gAsBlockHitResult(arg1, class_3965.method_17784()) != null) {
         int j = mc.field_1724.method_31548().method_67532();
         int k = i >= 0 && i != j ? 1 : 0;

         try {
            if (k != 0) {
               mc.field_1724.method_31548().method_61496(i);
            }

            class_1268 class_1268 = i == -2 ? net.minecraft.class_1268.field_5810 : net.minecraft.class_1268.field_5808;
            class_1269 class_1269 = mc.field_1761.method_2896(mc.field_1724, class_1268, class_3965);
            this.t.xAsVoid(mc.field_1687.method_75260(), arg1, this.R.getValue().intValue(), class_1269.method_23665(), this.Kw.getValue().intValue());
            if (class_1269.method_23665()) {
               mc.field_1724.method_6104(class_1268);
               this.KO = arg1;
               this.K = 0L;
               this.b = "Waiting for crystal spawn";
            } else {
               this.b = "Placement rejected; retrying";
            }

            this.eAsVoid();
         } finally {
            if (k != 0) {
               mc.field_1724.method_31548().method_61496(j);
            }
         }
      }
   }

   private record Type_b(class_1309 target, double damage, double self, boolean lethal) {
      double value() {
         return this.lethal ? 1000.0 - this.self : this.damage - this.self * 0.25;
      }
   }

   private record Type_g(class_2338 base, class_1511 crystal, class_1309 victim, long created, class_243 aim, class_3965 support) {
   }

   private static final class Type_h {
      int C;
      int E;
      double Y = 1.7976931348623157E308;
      double r;
      double k;
      double H = 0.0 / 0.0;
   }

   private record Type_y(class_2338 pos, double distance) {
   }

   private record Type_z(class_2338 pos) {
   }
}

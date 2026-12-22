package lol.lunexsolutions;

import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Setting;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SplittableRandom;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_10185;
import net.minecraft.class_1109;
import net.minecraft.class_1799;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2480;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_465;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_7923;

public final class AutoTunnel extends ModuleNd {
   private static AutoTunnel L;
   private final BooleanSetting j = this.QAsBooleanSetting("Legit", "Select the best hotbar tool while smoothly aiming AtEStateHelper each block", false);
   private final ModeSetting e = this.addSetting(
      new ModeSetting("Width", "Tunnel cross section; 1x1 is a crawl tunnel that needs a crawling start", "1x2", "1x1", "1x2", "3x3")
   );
   private final NumberSetting s = this.HAsNumberSetting("Reach", "How far ahead to mine", 4.0, 2.0, 6.0, 1.0);
   private final BooleanSetting J = this.QAsBooleanSetting("Base finder", "Walk a fixed heading, avoid hazards and stop AtEStateHelper nearby storage clusters", false);
   private final NumberSetting W = this.HAsNumberSetting("Hazard scan", "Distance ahead to inspect lava, water and drops", 6.0, 3.0, 12.0, 1.0);
   private final BooleanSetting V = this.QAsBooleanSetting("Avoid lava", "Avoid lava beside, above and below the tunnel", true);
   private final BooleanSetting o = this.QAsBooleanSetting("Avoid water", "Avoid water that would flood the tunnel", true);
   private final BooleanSetting X = this.QAsBooleanSetting("Avoid drops", "Avoid drops of two or more blocks", true);
   private final BooleanSetting G = this.QAsBooleanSetting("Avoid gravel", "Avoid falling sand and gravel above the tunnel", false);
   private final NumberSetting i = this.HAsNumberSetting("Detour", "Maximum sideways distance for a safe return to the main heading", 4.0, 2.0, 12.0, 1.0);
   private final BooleanSetting S = this.KAsBooleanSetting("Chests", "Include chests and trapped chests", true);
   private final BooleanSetting O = this.KAsBooleanSetting("Barrels", "Include barrels", true);
   private final BooleanSetting d = this.KAsBooleanSetting("Ender Chests", "Include ender chests", true);
   private final BooleanSetting z = this.KAsBooleanSetting("Hoppers", "Include hoppers", true);
   private final BooleanSetting q = this.KAsBooleanSetting("Spawners", "Include mob spawners", true);
   private final BooleanSetting T = this.KAsBooleanSetting("Shulker Boxes", "Include uncolored and all colored shulker boxes", true);
   private final NumberSetting I = this.HAsNumberSetting(
      "Blocks to flag", "Selected storage blocks within 12 blocks of each other needed for a find", 5.0, 1.0, 64.0, 1.0
   );
   private final BooleanSetting a = this.QAsBooleanSetting("Skip dungeons", "Ignore spawners on cobblestone floors or near cobwebs", true);
   private final NumberSetting x = this.HAsNumberSetting("Ignore near start", "Ignore finds this close to the starting point", 48.0, 0.0, 256.0, 8.0);
   private final ModeSetting C = this.addSetting(
      new ModeSetting("On find", "Report and stop, or disconnect after reporting", "Notify and stop", "Notify and stop", "Leave") {
         @Override
         public String getModeLabel(String arg1) {
            return arg1.equals("Notify and stop") ? "Notify & stop" : arg1;
         }

         @Override
         public String getValueAsString() {
            return this.getModeLabel(this.getValue());
         }
      }
   );
   private final BooleanSetting f = this.QAsBooleanSetting("Log finds", "Append time, server, dimension and coordinates to config/lunexsolutions/bases.txt", true);
   private final NumberSetting b = this.HAsNumberSetting(
      "Save tool AtEStateHelper", "Stop before the selected tool has fewer remaining uses; zero allows breaking", 30.0, 0.0, 200.0, 5.0
   );
   private final NumberSetting u = this.HAsNumberSetting("Stop AtEStateHelper health", "Stop when health reaches this value; zero disables the limit", 8.0, 0.0, 20.0, 1.0);
   private final ChunkScanBudget<class_2818> g = new ChunkScanBudget<>();
   private final Map<Long, AutoTunnel.Type_x> r = new HashMap<>();
   private final List<class_2338> w = new ArrayList<>();
   private final ArrayDeque<class_2338> K = new ArrayDeque<>();
   private class_638 v;
   private class_2338 E;
   private class_243 A;
   private class_2350 t;
   private class_2350 k;
   private class_2338 l;
   private class_2338 Y;
   private final x H = new x();
   private final SplittableRandom U = new SplittableRandom();
   private class_243 Z = class_243.field_1353;
   private boolean m;
   private boolean h;
   private int F;
   private class_2338 N;
   private class_243 c = class_243.field_1353;
   private double Q = 0.6;
   private final ChunkScanBudget.Type_v<class_2818> R = new ChunkScanBudget.Type_v<class_2818>() {
      public class_2818 loaded(int arg1, int arg2) {
         return AutoTunnel.this.v.method_2935().method_21730(arg1, arg2);
      }

      @Override
      public boolean due(int arg1, int arg2) {
         AutoTunnel.Type_x autotunnel$type_x = AutoTunnel.this.r.get(class_1923.method_8331(arg1, arg2));
         return autotunnel$type_x == null || AutoTunnel.Lunexheadles.field_1724.field_6012 - autotunnel$type_x.tick >= 80L;
      }

      public int sections(class_2818 arg1) {
         return arg1.method_12006().length;
      }

      public boolean candidate(class_2818 arg1, int arg2) {
         class_2826 class_2826 = arg1.method_12006()[arg2];
         return !class_2826.method_38292() && class_2826.method_19523(AutoTunnel.this::jAsBoolean);
      }

      @Override
      public void begin() {
         AutoTunnel.this.w.clear();
      }

      public void scan(class_2818 arg1, int arg2) {
         class_2826 class_2826 = arg1.method_12006()[arg2];

         for (int i = 0; i < 16; i++) {
            for (int j = 0; j < 16; j++) {
               for (int k = 0; k < 16; k++) {
                  class_2680 class_2680 = class_2826.method_12254(k, i, j);
                  if (AutoTunnel.this.jAsBoolean(class_2680) && AutoTunnel.this.w.size() < 256) {
                     class_2338 class_2338 = new class_2338(
                        arg1.method_12004().method_8326() + k, arg1.method_31607() + arg2 * 16 + i, arg1.method_12004().method_8328() + j
                     );
                     if (!(AutoTunnel.this.E.method_10262(class_2338) < AutoTunnel.this.x.getValue() * AutoTunnel.this.x.getValue())
                        && (!AutoTunnel.this.a.getValue() || !class_2680.method_27852(class_2246.field_10260) || !AutoTunnel.this.aAsBoolean(class_2338))) {
                        AutoTunnel.this.w.add(class_2338);
                     }
                  }
               }
            }
         }
      }

      @Override
      public void finish(int arg1, int arg2) {
         AutoTunnel.this.r
            .put(class_1923.method_8331(arg1, arg2), new AutoTunnel.Type_x(List.copyOf(AutoTunnel.this.w), (long)AutoTunnel.Lunexheadles.field_1724.field_6012));
      }
   };

   private BooleanSetting KAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting("Storage " + arg1, arg2, arg3) {
         @Override
         public String getDisplayName() {
            return "Storage: " + arg1;
         }
      });
   }

   public AutoTunnel() {
      super("Auto Tunnel", "Mine and walk a centered 1x1, 1x2 or 3x3 tunnel, including while menus are open");
      L = this;

      for (Setting setting : List.of(this.W, this.i, this.S, this.O, this.d, this.z, this.q, this.T, this.I, this.x, this.C, this.f)) {
         setting.visibleWhen(this.J::getValue);
      }

      this.a.visibleWhen(() -> this.J.getValue() && this.q.getValue());
      this.J.onChanged(arg1 -> this.dAsVoid());
      this.e.onChanged(arg1 -> this.dAsVoid());

      for (BooleanSetting booleansetting : List.of(this.S, this.O, this.d, this.z, this.q, this.T, this.a)) {
         booleansetting.onChanged(arg1 -> {
            this.g.lAsVoid();
            this.r.clear();
            this.w.clear();
         });
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         super.onEnable();
         this.dAsVoid();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.dAsVoid();
   }

   @Override
   public boolean allowsScreenInteractions() {
      return true;
   }

   public static boolean IAsBoolean() {
      if (L != null && JumpFX.isEnabled() && true) {
         AutoTunnel autotunnel = L;
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return autotunnel != null
            && autotunnel.isRuntimeActive()
            && b_.tAsBoolean(autotunnel)
            && class_310.method_18506() == null
            && class_310.field_1724.field_3944.method_76760();
      } else {
         return false;
      }
   }

   @Override
   void aimAt(class_243 arg1, float arg2) {
      if (this.isEnabled() && true && !this.h) {
         double d0 = Math.min(this.s.getValue(), Lunexheadles.field_1724.method_55754());
         class_243 class_243 = arg1;
         if (this.Y != null) {
            if (!this.Y.equals(this.N)) {
               this.N = this.Y;
               this.c = new class_243(this.U.nextDouble(-0.22, 0.22), this.U.nextDouble(-0.22, 0.22), this.U.nextDouble(-0.22, 0.22));
            }

            class_243 class_243x = arg1.method_1019(this.c);
            if (MiningProgress.NAsBoolean(this.Y, class_243x, d0)) {
               class_243 = class_243x;
            }
         }

         float[] afloat1 = PlayerStateCheck.QAsFloatArray(Lunexheadles.field_1724.method_33571(), class_243);
         int i = this.Y != null && MiningProgress.NAsBlockHitResult(this.Y, d0) == null ? 0 : 1;
         float[] afloat = this.H.eAsFloatArray(Lunexheadles.field_1724.method_36454(), Lunexheadles.field_1724.method_36455(), afloat1[0], afloat1[1], i != 0);
         PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.TUNNEL, afloat[0], afloat[1], 1.0);
      }
   }

   private void dAsVoid() {
      b_.RenderKStage(this);
      MiningProgress.cAsVoid(this);
      this.m = this.h = false;
      this.k = this.t = null;
      this.E = null;
      this.A = null;
      this.l = this.Y = this.N = null;
      this.Z = class_243.field_1353;
      this.H.eAsVoid();
      this.Q = this.U.nextDouble(0.35, 1.1);
      this.K.clear();
      this.g.lAsVoid();
      this.r.clear();
      this.w.clear();
      this.v = null;
      this.F = 0;
   }

   @Override
   public void onTick() {
      if (true) {
         this.m = false;
         this.Z = class_243.field_1353;
         if (this.fAsBoolean() && !this.wAsBoolean()) {
            byte AuraEffectDispatcher = (byte)(this.KAsBoolean() ? 1 : 0);
            if (((AuraEffectDispatcher != 0) == (this.h) ? 1 : 0) == 0) {
               this.h = AuraEffectDispatcher != 0;
               ClientLog.GenericVoidOps(
                  this.getName(),
                  AuraEffectDispatcher != 0
                     ? "Inventory menu open; holding position and facing, mining only the block under the crosshair"
                     : "Inventory menu closed; resuming walking and aiming"
               );
               if (AuraEffectDispatcher == 0) {
                  this.H.eAsVoid();
               }
            }

            double d0;
            if (this.v != Lunexheadles.field_1687
               || this.A != null
                  && (((d0 = Lunexheadles.field_1724.method_73189().method_1025(this.A) - 64.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1)) <= 0 ? 1 : 0)
                     == 0) {
               this.dAsVoid();
               this.v = Lunexheadles.field_1687;
               this.E = Lunexheadles.field_1724.method_24515();
               this.t = class_2350.method_10150(Lunexheadles.field_1724.method_36454());
            }

            class_2350 class_2350 = this.t;
            double PDoubleOps;
            if ((((PDoubleOps = this.u.getValue() - 0.0) == 0.0 ? 0 : (PDoubleOps < 0.0 ? -1 : 1)) <= 0 ? 1 : 0) == 0
               && Lunexheadles.field_1724.method_6032() <= this.u.getValue()) {
               this.ZAsVoid("Low health");
            } else if (this.e.pAsBoolean("1x1") && !Lunexheadles.field_1724.method_20448()) {
               MiningProgress.cAsVoid(this);
               this.H.eAsVoid();
               this.Y = null;
               this.TextStyleHelper("Waiting: 1x1 needs a crawling start, such as under a trapdoor");
            } else {
               if (this.J.getValue()) {
                  this.DAsVoid();
                  if (!this.isRuntimeActive()) {
                     return;
                  }

                  class_2350 = this.wAsDirection();
                  if (class_2350 == null) {
                     return;
                  }
               }

               if (this.k != class_2350 || this.l == null) {
                  this.k = class_2350;
                  this.l = Lunexheadles.field_1724.method_24515().method_10093(class_2350);
                  this.Y = null;
                  this.H.eAsVoid();
                  ClientLog.GenericVoidOps(
                     this.getName(),
                     "Following {} through lane {}, {} AtEStateHelper Y {} ({})",
                     class_2350,
                     this.l.method_10263(),
                     this.l.method_10260(),
                     this.l.method_10264(),
                     this.e.getValue()
                  );
               }

               this.l = pAsBlockPos(this.l, Lunexheadles.field_1724.method_73189(), class_2350, this.zAsBoolean(this.l, class_2350));
               String s = this.hAsString(this.l, class_2350);
               if (s != null) {
                  MiningProgress.cAsVoid(this);
                  this.H.eAsVoid();
                  this.Y = null;
                  this.TextStyleHelper("Waiting: " + s);
               } else {
                  double d2 = Math.min(this.s.getValue(), Lunexheadles.field_1724.method_55754());
                  class_2338 class_2338 = this.qAsBlockPos(class_2350, d2);
                  if (class_2338 != null) {
                     if (this.gAsBoolean(class_2338)) {
                        this.ZAsVoid("Tool nearly broken");
                        return;
                     }

                     class_2350 class_2350x = class_2350;
                     class_2338 class_2338x = this.l;
                     boolean flag = MiningProgress.UAsBoolean(
                        this,
                        class_2338,
                        d2,
                        true,
                        12.0F,
                        this.j.getValue() || this.J.getValue(),
                        () -> !this.wAsBoolean()
                           && this.hAsString(class_2338, class_2350x) == null
                           && (!this.J.getValue() || !Lunexheadles.field_1687.method_8320(class_2338).method_31709())
                     );
                     if (!flag) {
                        this.TextStyleHelper("Waiting for a reachable tunnel face");
                     }
                  } else {
                     MiningProgress.cAsVoid(this);
                  }

                  this.QuaternionDoubleMath(class_2350, class_2338);
               }
            }
         } else {
            MiningProgress.cAsVoid(this);
            this.H.eAsVoid();
            this.Y = null;
            this.TextStyleHelper(
               ((this.wAsBoolean()) == 0 ? 1 : 0) == 0 ? "Paused for manual movement" : "Waiting for world or interaction control"
            );
         }
      }
   }

   private void QuaternionDoubleMath(class_2350 arg1, class_2338 arg2) {
      class_243 class_243 = net.minecraft.class_243.method_24955(this.l);
      boolean flag = this.zAsBoolean(this.l, arg1);
      double d0 = lol.lunexsolutions.PetMatrixStack.vAsDouble(Lunexheadles.field_1724.method_73189(), class_243, arg1) - (flag ? -0.5 : 0.85);
      class_243 class_243x = Lunexheadles.field_1724.method_18798();
      double PDoubleOps = class_243x.field_1352 * arg1.method_10148() + class_243x.field_1350 * arg1.method_10165();
      class_243 class_243xx = lol.lunexsolutions.PetMatrixStack.WAsVec3d(Lunexheadles.field_1724.method_73189(), class_243, arg1);
      boolean flag1 = this.H.UAsBoolean();
      int i = b_.nAsBoolean(this) && !this.h && !Obf_92df4ff1.hAsBoolean() && this.eAsBoolean(OAsVec3d(class_243xx)) ? 1 : 0;
      this.m = this.H.fAsBoolean(d0, PDoubleOps, i != 0);
      this.Z = this.m ? class_243xx : class_243.field_1353;
      if (this.m != flag1) {
         ClientLog.XVoidOps(
            this.getName(), this.m ? "Walk keys pressed; {} clear ahead" : "Walk keys released; {} clear ahead", String.format(Locale.ROOT, "%.2f", d0)
         );
      }

      if (arg2 == null && b_.nAsBoolean(this)) {
         class_243 class_243xxx = class_243.method_1031(arg1.method_10148() * 6, 0.0, arg1.method_10165() * 6);
         if (Lunexheadles.field_1724.field_6012 % 60 == 0 && this.U.nextInt(4) == 0) {
            this.Q = this.U.nextDouble(0.35, 1.1);
         }

         this.aimAt(new class_243(class_243xxx.field_1352, Lunexheadles.field_1724.method_23320() - this.Q, class_243xxx.field_1350), 12.0F);
      }

      if (this.A != null && Lunexheadles.field_1724.method_73189().method_1025(this.A) < 1.0E-4 && this.m && arg2 == null) {
         this.F++;
      } else {
         this.F = 0;
      }

      this.A = Lunexheadles.field_1724.method_73189();
      if (arg2 == null) {
         this.TextStyleHelper(
            this.h
               ? "Holding still while an inventory menu is open"
               : (this.m ? (this.J.getValue() ? "Searching for bases" : "Following the cleared tunnel") : "Waiting AtEStateHelper a protected or unreachable obstruction")
         );
      }

      if (this.F > 160) {
         this.ZAsVoid("Movement blocked; clear the route or choose a new heading");
      }
   }

   public static class_2338 pAsBlockPos(class_2338 arg0, class_243 arg1, class_2350 arg2, boolean arg3) {
      return arg3 && lol.lunexsolutions.PetMatrixStack.vAsDouble(arg1, class_243.method_24955(arg0), arg2) < 0.12 ? arg0.method_10093(arg2) : arg0;
   }

   private boolean KAsBoolean() {
      return Lunexheadles.field_1755 instanceof class_465;
   }

   private boolean wAsBoolean() {
      return Lunexheadles != null
         && Lunexheadles.field_1724 != null
         && Lunexheadles.method_1569()
         && Lunexheadles.field_1755 == null
         && (
            ModuleKeyBinding.pAsBoolean(Lunexheadles.field_1690.field_1894)
               || ModuleKeyBinding.pAsBoolean(Lunexheadles.field_1690.field_1881)
               || ModuleKeyBinding.pAsBoolean(Lunexheadles.field_1690.field_1913)
               || ModuleKeyBinding.pAsBoolean(Lunexheadles.field_1690.field_1849)
               || ModuleKeyBinding.pAsBoolean(Lunexheadles.field_1690.field_1903)
               || ModuleKeyBinding.pAsBoolean(Lunexheadles.field_1690.field_1832)
         );
   }

   private List<class_2338> mAsList(class_2338 arg1, class_2350 arg2) {
      return dAsList(arg1, arg2, this.e.getValue());
   }

   public static int cAsInt(String arg0) {
      return switch (arg0) {
         case "1x1" -> 1;
         case "3x3" -> 3;
         default -> 2;
      };
   }

   public static List<class_2338> dAsList(class_2338 arg0, class_2350 arg1, String arg2) {
      boolean flag = arg2.equals("3x3");
      int i = cAsInt(arg2);
      ArrayList arraylist = new ArrayList(flag ? 9 : i);

      for (int j = 0; j < i; j++) {
         arraylist.add(arg0.method_10086(j));
         if (flag) {
            arraylist.add(arg0.method_10093(arg1.method_10170()).method_10086(j));
            arraylist.add(arg0.method_10093(arg1.method_10160()).method_10086(j));
         }
      }

      return arraylist;
   }

   private class_2338 qAsBlockPos(class_2350 arg1, double arg2) {
      for (int i = 0; i < Math.ceil(arg2); i++) {
         class_2338 class_2338 = this.l.method_10079(arg1, i);
         if (!this.K.isEmpty()
               && lol.lunexsolutions.PetMatrixStack.vAsDouble(class_243.method_24955(class_2338), class_243.method_24955((class_2382)this.K.peekFirst()), arg1) < -0.01
            || this.hAsString(class_2338, arg1) != null) {
            break;
         }

         List<class_2338> list = this.mAsList(class_2338, arg1).stream().filter(arg3 -> this.TAsBoolean(arg3, arg2)).toList();
         if (!list.isEmpty()) {
            if (this.Y != null && list.contains(this.Y)) {
               return this.Y;
            }

            this.Y = list.stream().min(Comparator.comparingDouble(this::aAsDouble)).orElseThrow();
            return this.Y;
         }

         if (!this.zAsBoolean(class_2338, arg1)) {
            break;
         }
      }

      this.Y = null;
      return null;
   }

   private boolean TAsBoolean(class_2338 arg1, double arg2) {
      return MiningProgress.VAsBoolean(arg1)
         && Lunexheadles.field_1724.method_33571().method_1025(class_243.method_24953(arg1)) <= arg2 * arg2
         && (!this.J.getValue() || !Lunexheadles.field_1687.method_8320(arg1).method_31709())
         && MiningProgress.BAsBlockHitResult(this, arg1, arg2) != null;
   }

   private double aAsDouble(class_2338 arg1) {
      float[] afloat = PlayerStateCheck.QAsFloatArray(Lunexheadles.field_1724.method_33571(), class_243.method_24953(arg1));
      return Math.hypot(class_3532.method_15393(afloat[0] - Lunexheadles.field_1724.method_36454()), afloat[1] - Lunexheadles.field_1724.method_36455());
   }

   private boolean zAsBoolean(class_2338 arg1, class_2350 arg2) {
      for (class_2338 class_2338 : this.mAsList(arg1, arg2)) {
         if (!Lunexheadles.field_1687.method_22340(class_2338) || !Lunexheadles.field_1687.method_8320(class_2338).method_26220(Lunexheadles.field_1687, class_2338).method_1110()) {
            return false;
         }
      }

      return true;
   }

   private static class_243 OAsVec3d(class_243 arg0) {
      return arg0.method_1029().method_1021(0.55);
   }

   private boolean eAsBoolean(class_243 arg1) {
      class_243 class_243 = arg1.method_1021(0.65);
      class_238 class_238 = Lunexheadles.field_1724.method_5829().method_18804(class_243);
      if (!Lunexheadles.field_1687.method_8587(Lunexheadles.field_1724, class_238)) {
         return false;
      } else {
         class_2338 class_2338 = net.minecraft.class_2338.method_49638(Lunexheadles.field_1724.method_73189().method_1019(class_243));
         return this.cAsBoolean(class_2338) && this.hAsString(class_2338, this.k) == null;
      }
   }

   private boolean gAsBoolean(class_2338 arg1) {
      if (this.b.getValue() <= 0.0) {
         return false;
      } else {
         class_2680 class_2680 = Lunexheadles.field_1687.method_8320(arg1);
         class_1799 class_1799 = Lunexheadles.field_1724.method_6047();
         float f = class_1799.method_7924(class_2680) + (class_1799.method_7951(class_2680) ? 1000 : 0);

         for (int i = 0; (this.j.getValue() || this.J.getValue()) && i < 9; i++) {
            class_1799 class_1799x = Lunexheadles.field_1724.method_31548().method_5438(i);
            float f1 = class_1799x.method_7924(class_2680) + (class_1799x.method_7951(class_2680) ? 1000 : 0);
            if (f1 > f) {
               class_1799 = class_1799x;
               f = f1;
            }
         }

         return class_1799.method_7963() && class_1799.method_7936() - class_1799.method_7919() <= this.b.getValue();
      }
   }

   private boolean cAsBoolean(class_2338 arg1) {
      if (!Lunexheadles.field_1687.method_22340(arg1)) {
         return false;
      } else {
         int i = Math.min(cAsInt(this.e.getValue()), 2);

         for (int j = 0; j < i; j++) {
            if (!Lunexheadles.field_1687.method_8320(arg1.method_10086(j)).method_26220(Lunexheadles.field_1687, arg1.method_10086(j)).method_1110()) {
               return false;
            }
         }

         return true;
      }
   }

   private String hAsString(class_2338 arg1, class_2350 arg2) {
      if (!Lunexheadles.field_1687.method_22340(arg1)) {
         return "Waiting for loaded terrain";
      } else {
         for (class_2338 class_2338 : this.mAsList(arg1, arg2)) {
            for (class_2350 class_2350 : class_2350.values()) {
               class_2338 class_2338x = class_2338.method_10093(class_2350);
               if (!Lunexheadles.field_1687.method_22340(class_2338x)) {
                  return "Waiting for loaded terrain";
               }

               class_3610 class_3610 = Lunexheadles.field_1687.method_8316(class_2338x);
               if (this.V.getValue() && class_3610.method_15767(class_3486.field_15518)) {
                  return "Lava";
               }

               if (this.o.getValue() && class_3610.method_15767(class_3486.field_15517)) {
                  return "Water";
               }
            }

            class_3610 class_3610x = Lunexheadles.field_1687.method_8316(class_2338);
            if (this.V.getValue() && class_3610x.method_15767(class_3486.field_15518)) {
               return "Lava";
            }

            if (this.o.getValue() && class_3610x.method_15767(class_3486.field_15517)) {
               return "Water";
            }
         }

         if (this.X.getValue()
            && tAsBoolean(
               Lunexheadles.field_1687.method_8320(arg1.method_10074()).method_26220(Lunexheadles.field_1687, arg1.method_10074()).method_1110(),
               Lunexheadles.field_1687.method_8320(arg1.method_10087(2)).method_26220(Lunexheadles.field_1687, arg1.method_10087(2)).method_1110()
            )) {
            return "Deep drop";
         } else {
            if (this.G.getValue()) {
               for (class_2338 class_2338 : this.mAsList(arg1, arg2)) {
                  if (Lunexheadles.field_1687.method_8320(class_2338.method_10084()).method_26204() instanceof class_2346) {
                     return "Falling sand or gravel";
                  }
               }
            }

            return null;
         }
      }
   }

   private class_2350 wAsDirection() {
      class_2338 class_2338 = Lunexheadles.field_1724.method_24515();

      while (
         !this.K.isEmpty()
            && Lunexheadles.field_1724
                  .method_73189()
                  .method_18805(1.0, 0.0, 1.0)
                  .method_1025(class_243.method_24955((class_2382)this.K.peekFirst()).method_18805(1.0, 0.0, 1.0))
               < 0.08
      ) {
         this.K.removeFirst();
      }

      if (!this.K.isEmpty()) {
         class_2350 class_2350 = class_2338.equals(this.K.peekFirst()) ? this.k : tAsDirection(class_2338, this.K.peekFirst());
         String s1 = this.hAsString(class_2338.method_10093(class_2350), class_2350);
         if (s1 != null) {
            this.ZAsVoid("Detour blocked by " + s1.toLowerCase(Locale.ROOT));
            return null;
         } else {
            return class_2350;
         }
      } else {
         String s = null;

         for (int i = 1; i <= this.W.getValue().intValue(); i++) {
            s = this.hAsString(class_2338.method_10079(this.t, i), this.t);
            if (s != null) {
               break;
            }
         }

         if (s == null) {
            return this.t;
         } else if (s.equals("Waiting for loaded terrain")) {
            MiningProgress.cAsVoid(this);
            this.TextStyleHelper(s);
            return null;
         } else {
            for (int k = 1; k <= this.i.getValue().intValue(); k++) {
               for (class_2350 class_2350 : List.of(this.t.method_10170(), this.t.method_10160())) {
                  int j = this.W.getValue().intValue() + 2;
                  class_2338 class_2338x = class_2338.method_10079(class_2350, k);
                  class_2338 class_2338xx = class_2338x.method_10079(this.t, j);
                  if (this.TAsBoolean(class_2338, class_2350, k)
                     && this.TAsBoolean(class_2338x, this.t, j)
                     && this.TAsBoolean(class_2338xx, class_2350.method_10153(), k)) {
                     this.K.add(class_2338x);
                     this.K.add(class_2338xx);
                     this.K.add(class_2338.method_10079(this.t, j));
                     ClientLog.GenericVoidOps(this.getName(), "Routing {} blocks around {} using {}", k, s, class_2350);
                     this.TextStyleHelper("Detouring around " + s.toLowerCase(Locale.ROOT));
                     return class_2350;
                  }
               }
            }

            this.ZAsVoid("No safe detour around " + s.toLowerCase(Locale.ROOT));
            return null;
         }
      }
   }

   private boolean TAsBoolean(class_2338 arg1, class_2350 arg2, int arg3) {
      for (int i = 1; i <= arg3; i++) {
         if (this.hAsString(arg1.method_10079(arg2, i), arg2) != null) {
            return false;
         }
      }

      return true;
   }

   private static class_2350 tAsDirection(class_2338 arg0, class_2338 arg1) {
      int i = arg1.method_10263() - arg0.method_10263();
      int j = arg1.method_10260() - arg0.method_10260();
      return Math.abs(i) > Math.abs(j) ? (i > 0 ? class_2350.field_11034 : class_2350.field_11039) : (j > 0 ? class_2350.field_11035 : class_2350.field_11043);
   }

   public static class_10185 LAsPlayerInput() {
      AutoTunnel autotunnel = L;
      if (autotunnel != null
         && autotunnel.fAsBoolean()
         && autotunnel.m
         && !autotunnel.h
         && autotunnel.k != null
         && !AuraCombatState.oAsBoolean()
         && !Obf_92df4ff1.hAsBoolean()
         && !autotunnel.wAsBoolean()) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (autotunnel.v == class_310.field_1687
            && !(autotunnel.Z.method_1027() < 1.0E-6)
            && autotunnel.eAsBoolean(OAsVec3d(autotunnel.Z))
            && (!PlayerStateCheck.YAsBoolean() || PlayerStateCheck.CAsBoolean(PlayerStateCheck.Type_s.TUNNEL))) {
            class_10185 class_10185 = autotunnel.H.jAsPlayerInput(class_310.field_1724.method_36454(), autotunnel.Z);
            return class_10185.comp_3160() ? null : class_10185;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static class_241 SAsVec2f() {
      class_10185 class_10185 = LAsPlayerInput();
      return class_10185 == null ? null : lol.lunexsolutions.PetMatrixStack.sAsVec2f(class_10185);
   }

   public static boolean tAsBoolean(boolean arg0, boolean arg1) {
      return arg0 && arg1;
   }

   public static boolean AAsBoolean(class_2338 arg0, class_2338 arg1) {
      return Math.abs((long)arg1.method_10263() - arg0.method_10263()) <= 12L
         && Math.abs((long)arg1.method_10264() - arg0.method_10264()) <= 12L
         && Math.abs((long)arg1.method_10260() - arg0.method_10260()) <= 12L;
   }

   public static class_241 vAsVec2f(float arg0, class_2350 arg1) {
      double d0 = Math.toRadians(arg0 - arg1.method_10144());
      return new class_241((float)Math.sin(d0), (float)Math.cos(d0));
   }

   private boolean jAsBoolean(class_2680 arg1) {
      class_2248 class_2248 = arg1.method_26204();
      return this.S.getValue() && (class_2248 == class_2246.field_10034 || class_2248 == class_2246.field_10380)
         || this.O.getValue() && class_2248 == class_2246.field_16328
         || this.d.getValue() && class_2248 == class_2246.field_10443
         || this.z.getValue() && class_2248 == class_2246.field_10312
         || this.q.getValue() && class_2248 == class_2246.field_10260
         || this.T.getValue() && class_2248 instanceof class_2480;
   }

   private boolean aAsBoolean(class_2338 arg1) {
      class_2680 class_2680 = Lunexheadles.field_1687.method_8320(arg1.method_10074());
      if (!class_2680.method_27852(class_2246.field_10445) && !class_2680.method_27852(class_2246.field_9989)) {
         for (class_2338 class_2338 : class_2338.method_10097(arg1.method_10069(-2, -1, -2), arg1.method_10069(2, 1, 2))) {
            if (Lunexheadles.field_1687.method_22340(class_2338) && Lunexheadles.field_1687.method_8320(class_2338).method_27852(class_2246.field_10343)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private void DAsVoid() {
      class_1923 class_1923 = Lunexheadles.field_1724.method_31476();
      int i = Math.clamp((long)Lunexheadles.field_1690.method_38521(), 1, 12);
      this.r
         .entrySet()
         .removeIf(
            var3x -> {
               class_1923 class_1923x = new class_1923(var3x.getKey());
               return Math.abs(class_1923x.field_9181 - class_1923.field_9181) > i
                  || Math.abs(class_1923x.field_9180 - class_1923.field_9180) > i
                  || this.v.method_2935().method_21730(class_1923x.field_9181, class_1923x.field_9180) == null;
            }
         );
      this.g.sAsVoid(this.R, class_1923.field_9181, class_1923.field_9180, i, 2);
      if (Lunexheadles.field_1724.field_6012 % 10 == 0) {
         ArrayList arraylist = new ArrayList();

         for (AutoTunnel.Type_x autotunnel$type_x : this.r.values()) {
            for (class_2338 class_2338 : autotunnel$type_x.positions) {
               if (arraylist.size() >= 4096) {
                  break;
               }

               if (Lunexheadles.field_1687.method_22340(class_2338)
                  && this.jAsBoolean(Lunexheadles.field_1687.method_8320(class_2338))
                  && this.E.method_10262(class_2338) >= this.x.getValue() * this.x.getValue()
                  && (!this.a.getValue() || !Lunexheadles.field_1687.method_8320(class_2338).method_27852(class_2246.field_10260) || !this.aAsBoolean(class_2338))) {
                  arraylist.add(class_2338);
               }
            }
         }

         HashMap<String, List<class_2338>> hashmap = new HashMap<>();

         for (Object _o : arraylist) {
            class_2338 class_2338 = (class_2338)_o;
            hashmap.computeIfAbsent(pAsString(class_2338.method_10263(), class_2338.method_10264(), class_2338.method_10260()), arg0 -> new ArrayList<>())
               .add(class_2338);
         }

         for (Object _o : arraylist) {
            class_2338 class_2338 = (class_2338)_o;
            ArrayList arraylist1 = new ArrayList();
            int j = Math.floorDiv(class_2338.method_10263(), 12);
            int k = Math.floorDiv(class_2338.method_10264(), 12);
            int l = Math.floorDiv(class_2338.method_10260(), 12);

            for (int i1 = j - 1; i1 <= j + 1; i1++) {
               for (int j1 = k - 1; j1 <= k + 1; j1++) {
                  for (int k1 = l - 1; k1 <= l + 1; k1++) {
                     for (class_2338 class_2338x : hashmap.getOrDefault(i1 + ":" + j1 + ":" + k1, List.of())) {
                        if (AAsBoolean(class_2338, class_2338x)) {
                           arraylist1.add(class_2338x);
                        }
                     }
                  }
               }
            }

            if (arraylist1.size() >= this.I.getValue()) {
               this.ItemStackHelper(class_2338, arraylist1);
               return;
            }
         }
      }
   }

   private static String pAsString(int arg0, int arg1, int arg2) {
      return Math.floorDiv(arg0, 12) + ":" + Math.floorDiv(arg1, 12) + ":" + Math.floorDiv(arg2, 12);
   }

   private void ItemStackHelper(class_2338 arg1, List<class_2338> arg2) {
      TreeMap<String, Integer> treemap = new TreeMap<>();

      for (class_2338 class_2338 : arg2) {
         treemap.merge(class_7923.field_41175.method_10221(Lunexheadles.field_1687.method_8320(class_2338).method_26204()).method_12832(), 1, Integer::sum);
      }

      String s1 = arg1.method_10263() + ", " + arg1.method_10264() + ", " + arg1.method_10260();
      String s2 = s1 + " (" + treemap.entrySet().stream().map(arg0 -> arg0.getValue() + " " + arg0.getKey()).collect(Collectors.joining(", ")) + ")";
      Lunexheadles.field_1724.method_7353(class_2561.method_43470("lunex Auto Tunnel: base found AtEStateHelper " + s2), false);
      NotificationHud.GAsW8().RAsVoid("Base found", s2, NotificationHud.Type_u.SUCCESS, 10000L);
      Lunexheadles.method_1483().method_4873(class_1109.method_4758(class_3417.field_14709, 1.4F));
      ClientLog.GenericVoidOps(this.getName(), "Base found AtEStateHelper {}", s2);
      if (this.f.getValue()) {
         Path path = FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions/bases.txt");
         class_642 class_642 = Lunexheadles.method_1558();
         String s = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-Dd HH:mm"))
            + "  "
            + (class_642 == null ? "singleplayer" : class_642.field_3761)
            + "  "
            + Lunexheadles.field_1687.method_27983().method_29177()
            + "  "
            + s2
            + System.lineSeparator();

         try {
            Files.createDirectories(path.getParent());
            Files.writeString(path, s, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (IOException ioexception) {
            ClientLog.lAsVoid(this.getName(), "Could not append base find to " + path, ioexception);
         }
      }

      boolean flag = this.C.pAsBoolean("Leave");
      this.disable();
      if (flag) {
         Lunexheadles.method_73360(class_2561.method_43470("lunex Auto Tunnel found a base AtEStateHelper " + s2));
      }
   }

   private void ZAsVoid(String arg1) {
      ClientLog.GenericVoidOps(this.getName(), "Stopped: {}", arg1);
      Lunexheadles.field_1724.method_7353(class_2561.method_43470("lunex Auto Tunnel stopped: " + arg1), false);
      NotificationHud.GAsW8().ChunkRegionHelper("Auto Tunnel stopped", arg1, NotificationHud.Type_u.WARNING);
      this.disable();
      this.TextStyleHelper(arg1);
   }

   private record Type_x(List<class_2338> positions, long tick) {
   }
}

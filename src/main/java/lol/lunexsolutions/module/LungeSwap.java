package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.LivingEntityAccessor;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.KeybindNames;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.LungeController;
import lol.lunexsolutions.ServerBrandMatcher;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.Pg;
import lol.lunexsolutions.PlayerActionHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_12125;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_1324;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_243;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7924;
import net.minecraft.class_9334;
import net.minecraft.class_1322.class_1323;
import net.minecraft.class_6880.class_6883;

public final class LungeSwap extends Module {
   private static LungeSwap Z;
   public static final long e = 15L;
   public static final long C = 30L;
   public static final long n = 10L;
   public static final int R = 10;
   public static final int h = 12;
   public static final double G = 0.4;
   private final ModeSetting b = this.addSetting(
      new ModeSetting("Mode", "Legit waits for full charges like vanilla; Blatant jabs as soon as the server accepts it", "Legit", "Legit", "Blatant")
   );
   private final KeybindSetting P = this.addSetting(
      new KeybindSetting("Activation Key", "Press to swap to your Lunge spear and jab; separate from the module toggle", 86)
   );
   private final BooleanSetting D = this.addSetting(new BooleanSetting("Swap Back", "Return after the jab; Blatant always returns", true));
   private final BooleanSetting p = this.addSetting(
      new BooleanSetting("Swap Back To Slot", "Return to a fixed hotbar slot instead of your previous one", false)
   );
   private final NumberSetting O = this.addSetting(new NumberSetting("Swap Back Slot", "Hotbar slot to return to", 1.0, 1.0, 9.0, 1.0));
   private final BooleanSetting M = this.addSetting(new BooleanSetting("Hold To Lunge", "Keep jabbing while the activation key is held", false));
   private final BooleanSetting d = this.addSetting(
      new BooleanSetting(
         "Charge After Swap", "On a server that resets charge on a swap, hold the spear until its own charge is ready. Off always jabs in the swap tick", true
      )
   );
   private final ModeSetting t = this.addSetting(
      new ModeSetting(
         "Swap Rule",
         "How the server treats charge across a swap. Detect jabs in the swap tick and waits for the spear's charge on a server where that did not lunge",
         "Detect",
         "Detect",
         "Kept",
         "Reset"
      )
   );
   private static final Map<String, Boolean> A = new HashMap<>();
   private LungeSwap.Type_f x = LungeSwap.Type_f.IDLE;
   private boolean V;
   private long T;
   private int F = -1;
   private int Q = -1;
   private int W;
   private int j;
   private int r;
   private int S;
   private int E;
   private LungeController.Type_n f = LungeController.Type_n.KEPT;
   private String y = "";
   private String q = "";
   private float U;
   private class_746 z;
   private class_638 H;
   private String i = "Ready";
   private String X = "";
   private int N;
   private int o;
   private double s;
   private boolean K;
   private boolean Y;
   private class_243 k = class_243.field_1353;

   public LungeSwap() {
      super("Lunge Swap", "Swap to your Lunge spear and jab with an activation key", Category.COMBAT, -1);
      Z = this;
      this.D.visibleWhen(this::BAsBoolean);
      this.p.visibleWhen(this::oAsBoolean);
      this.O.visibleWhen(() -> this.oAsBoolean() && this.p.getValue());
      this.t.visibleWhen(this.d::getValue);
      this.b.onChanged(arg1 -> this.uAsVoid(true));
      this.P.onChanged(arg1 -> {
         this.uAsVoid(true);
         this.N = 0;
      });
      this.t.onChanged(arg1 -> this.uAsVoid(true));
   }

   private boolean BAsBoolean() {
      return this.b.pAsBoolean("Legit");
   }

   private boolean YAsBoolean() {
      return this.b.pAsBoolean("Blatant");
   }

   private boolean oAsBoolean() {
      return this.YAsBoolean() || this.D.getValue();
   }

   public static int yAsInt(boolean arg0) {
      return LungeController.NAsInt(arg0);
   }

   public static long qAsLong(boolean arg0, double arg1) {
      if (arg0) {
         return 10000000L;
      } else {
         long i = 16L;
         return (15L + Math.min(i - 1L, (long)(Math.clamp(arg1, 0.0, 1.0) * i))) * 1000000L;
      }
   }

   public static int AAsInt(boolean arg0, boolean arg1, int arg2, int arg3, int arg4, int arg5) {
      int i = arg1 ? arg2 : arg3;
      return arg0 && arg4 == arg5 && i >= 0 && i < 9 && i != arg4 ? i : -1;
   }

   public static LungeController.Type_n pAsMh_Type_n(boolean arg0, String arg1, Boolean arg2, boolean arg3) {
      if (!arg0 || "Kept".equals(arg1)) {
         return LungeController.Type_n.KEPT;
      } else if ("Reset".equals(arg1)) {
         return LungeController.Type_n.RESET;
      } else if (arg2 != null) {
         return arg2 ? LungeController.Type_n.RESET : LungeController.Type_n.KEPT;
      } else {
         return arg3 ? LungeController.Type_n.RESET : LungeController.Type_n.KEPT;
      }
   }

   public static void TextStyleHelper(int arg0) {
      if (Z != null && Z.isEnabled() && true) {
         LungeSwap lungeswap = Z;
         if (lungeswap != null && lungeswap.isRuntimeActive() && KeybindNames.hAsBoolean(arg0) && arg0 == lungeswap.P.getValue()) {
            lungeswap.V = true;
         }
      }
   }

   public boolean yAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive() && this.x != LungeSwap.Type_f.IDLE && this.z != null && this.z == getMc().field_1724
         : false;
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
      if (!this.isEnabled()) {
         return "";
      } else {
         return this.x == LungeSwap.Type_f.IDLE && !this.X.isEmpty() ? KeybindNames.eAsString(this.P.getValue()) + " also triggers " + this.X : this.i;
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.vAsVoid();
         this.z = Lunexheadles.field_1724;
         this.H = Lunexheadles.field_1687;
         this.i = "Ready";
         this.X = "";
         this.N = 0;
         ClientLog.GenericVoidOps(
            "LungeSwap",
            "Enabled; mode={}, activation key={}, hold={}, charge after swap={}, swap rule={}",
            this.b.getValue(),
            this.P.getValue(),
            this.M.getValue(),
            this.d.getValue(),
            this.t.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.uAsVoid(true);
      this.z = null;
      this.H = null;
   }

   private boolean HAsBoolean() {
      return this.isInGame()
         && this.z == Lunexheadles.field_1724
         && this.H == Lunexheadles.field_1687
         && Lunexheadles.field_1724.method_5805()
         && !Lunexheadles.field_1724.method_7325()
         && Lunexheadles.field_1755 == null
         && PlayerActionHandler.eAsBoolean(Lunexheadles);
   }

   @Override
   public void onTick() {
      if (true) {
         boolean flag = this.V;
         this.V = false;
         if (((--this.N) > 0 ? 1 : 0) == 0) {
            this.N = 20;
            this.iAsVoid();
         }

         if (this.z != Lunexheadles.field_1724 || this.H != Lunexheadles.field_1687) {
            this.uAsVoid(false);
            this.z = Lunexheadles.field_1724;
            this.H = Lunexheadles.field_1687;
            this.o = 0;
         }

         if (((this.o) <= 0 ? 1 : 0) == 0) {
            this.nAsVoid();
         }

         if (!this.HAsBoolean()) {
            this.uAsVoid(true);
            this.i = "Paused";
         } else {
            long i = System.nanoTime();
            boolean flag1 = KeybindNames.sAsBoolean(Lunexheadles.method_22683().method_4490(), this.P.getValue());
            if (this.x == LungeSwap.Type_f.IDLE && (flag || this.M.getValue() && flag1)) {
               this.RAsVoid(flag);
            }

            if (this.x == LungeSwap.Type_f.WAITING) {
               this.kAsVoid();
            } else if (this.x == LungeSwap.Type_f.CHARGING) {
               this.wAsVoid();
            } else {
               long j;
               if (this.x == LungeSwap.Type_f.SWAPPED && (((j = i - this.T - 0L) == 0L ? 0 : (j < 0L ? -1 : 1)) < 0 ? 1 : 0) == 0
                  )
                {
                  this.NAsVoid();
                  this.i = "Ready";
               } else if (this.x == LungeSwap.Type_f.IDLE && ((KeybindNames.hAsBoolean(this.P.getValue())) != 0 ? 1 : 0) == 0) {
                  this.i = "Set an Activation Key";
               }
            }
         }
      }
   }

   public static String VAsString(Module arg0, int arg1, Iterable<Module> arg2) {
      if (!KeybindNames.hAsBoolean(arg1)) {
         return "";
      } else if (arg0.getKeyBind() == arg1) {
         return "the Lunge Swap toggle";
      } else {
         for (Module module : arg2) {
            if (module != arg0) {
               if (module.getKeyBind() == arg1) {
                  return module.getName();
               }

               for (Setting setting : module.getSettings()) {
                  if (setting instanceof KeybindSetting keybindsetting && keybindsetting.getValue() == arg1) {
                     return module.getName();
                  }
               }
            }
         }

         return "";
      }
   }

   private void iAsVoid() {
      LunexSolutions lunexsolutions = LunexSolutions.CAsLunexSolutions();
      int i = this.P.getValue();
      String s = lunexsolutions != null && lunexsolutions.mAsF() != null ? VAsString(this, i, lunexsolutions.mAsF().NAsList()) : "";
      if (!s.isEmpty() && !s.equals(this.X)) {
         ClientLog.oAsVoid(
            "LungeSwap",
            "Activation Key {} is also bound to {}; one press triggers both, and a movement module such as Fly cancels the lunge. Rebind one of them",
            KeybindNames.eAsString(i),
            s
         );
      }

      this.X = s;
   }

   private void nAsVoid() {
      class_746 class_746 = Lunexheadles.field_1724;
      this.s = Math.max(this.s, class_746.method_18798().method_37267());
      if (--this.o <= 0) {
         int i = this.s >= 0.4 ? 1 : 0;
         ClientLog.GenericVoidOps(
            "LungeSwap",
            "Jab result: peak horizontal speed {} blocks/tick, moved {} blocks in {} ticks ({})",
            String.format(Locale.ROOT, "%.3f", this.s),
            String.format(Locale.ROOT, "%.2f", class_746.method_73189().method_1020(this.k).method_37267()),
            12,
            i != 0 ? "lunge push arrived" : "no lunge push; the server refused it or another movement owner replaced it"
         );
         if (this.K && this.d.getValue() && this.t.pAsBoolean("Detect")) {
            String s = this.YAsString();
            Boolean obool = ModuleArmorHud.get(s);
            ModuleArmorHud.put(s, i == 0);
            if (i == 0 && !Boolean.TRUE.equals(obool)) {
               ClientLog.GenericVoidOps("LungeSwap", "A swap-tick jab did not lunge on {}; later presses there wait for the spear's own charge", s);
            } else if (i != 0 && obool == null) {
               ClientLog.GenericVoidOps("LungeSwap", "{} keeps the charge across a swap; presses there jab in the swap tick", s);
            }
         }
      }
   }

   private String YAsString() {
      class_642 class_642 = Lunexheadles.method_1558();
      return class_642 != null ? class_642.field_3761 : (Lunexheadles.method_1496() ? "singleplayer" : "this server");
   }

   private void RAsVoid(boolean arg1) {
      String s = this.PAsString();
      if (s != null) {
         this.i = s;
         if (arg1) {
            ClientLog.GenericVoidOps("LungeSwap", "Press refused: {}", s);
         }
      } else if (this.EAsMh_Type_g() == null) {
         this.i = "No Lunge spear in hotbar";
         if (arg1) {
            ClientLog.GenericVoidOps("LungeSwap", "Press ignored: no Lunge spear in the hotbar");
         }
      } else {
         this.F = Lunexheadles.field_1724.method_31548().method_67532();
         this.y = Lunexheadles.field_1724.method_6047().method_7964().getString();
         this.U = Lunexheadles.field_1724.method_7261(0.0F);
         this.f = pAsMh_Type_n(this.d.getValue(), this.t.getValue(), ModuleArmorHud.get(this.YAsString()), ServerBrandMatcher.YAsBoolean());
         this.W = this.j = 0;
         this.r = -1;
         this.q = "";
         this.x = LungeSwap.Type_f.WAITING;
      }
   }

   private String PAsString() {
      class_746 class_746 = Lunexheadles.field_1724;
      return LungeController.NAsString(
         class_746.method_7344().method_7586(), class_746.method_31549().field_7477, class_746.method_5799(), class_746.method_5765(), class_746.method_6128()
      );
   }

   private LungeController.Type_g EAsMh_Type_g() {
      class_746 class_746 = Lunexheadles.field_1724;
      class_1799 class_1799 = class_746.method_6047();
      ArrayList arraylist = new ArrayList();

      for (int i = 0; i < 9; i++) {
         int j = this.tAsInt(i);
         if (j > 0) {
            class_1799 class_1799x = class_746.method_31548().method_5438(i);
            if (class_1799x.method_45435(this.H.method_45162())) {
               arraylist.add(
                  new LungeController.Type_c(
                     i,
                     JAsFloat(class_746, class_1799x),
                     (Float)class_1799x.method_58695(class_9334.field_63635, 0.0F),
                     j,
                     class_1799x.method_7963() ? class_1799x.method_7936() - class_1799x.method_7919() : 2147483647,
                     class_1799x.method_63692(),
                     class_1799.method_7984(class_1799x, class_1799)
                  )
               );
            }
         }
      }

      return LungeController.fAsMh_Type_g(
         arraylist,
         class_746.method_31548().method_67532(),
         this.f,
         ((LivingEntityAccessor)class_746).attackStrengthTicker(),
         class_746.method_7279(),
         this.YAsBoolean()
      );
   }

   private static float JAsFloat(class_746 arg0, class_1799 arg1) {
      class_1324 class_1324 = arg0.method_5996(class_5134.field_23723);
      if (class_1324 == null) {
         return arg0.method_7279();
      } else {
         ArrayList arraylist = new ArrayList();

         for (class_1322 class_1322 : class_1324.method_6195()) {
            if (!class_1322.comp_2447().equals(class_1792.field_8001)) {
               arraylist.add(class_1322);
            }
         }

         arg1.method_57354(class_1304.field_6173, (var1x, var2x) -> {
            if (var1x.equals(class_5134.field_23723)) {
               arraylist.add(var2x);
            }
         });
         double d0 = class_1324.method_6201();

         for (Object o1322 : arraylist) {
            class_1322 class_1322x = (class_1322)o1322;
            if (class_1322x.comp_2450() == class_1323.field_6328) {
               d0 += class_1322x.comp_2449();
            }
         }

         double PDoubleOps = d0;

         for (Object o1322b : arraylist) {
            class_1322 class_1322xx = (class_1322)o1322b;
            if (class_1322xx.comp_2450() == class_1323.field_6330) {
               PDoubleOps += d0 * class_1322xx.comp_2449();
            }
         }

         for (Object o1322c : arraylist) {
            class_1322 class_1322xxx = (class_1322)o1322c;
            if (class_1322xxx.comp_2450() == class_1323.field_6331) {
               PDoubleOps *= 1.0 + class_1322xxx.comp_2449();
            }
         }

         return (float)(1.0 / ((class_1320)class_1324.method_6198().comp_349()).method_6165(PDoubleOps) * 20.0);
      }
   }

   private void kAsVoid() {
      LungeController.Type_g lungecontroller$type_g = this.EAsMh_Type_g();
      if (lungecontroller$type_g == null) {
         this.vAsVoid();
         this.i = "No Lunge spear in hotbar";
      } else {
         if (this.r < 0) {
            this.r = lungecontroller$type_g.ticks();
            ClientLog.GenericVoidOps(
               "LungeSwap",
               "Press: {} rule, slot {} (Lunge {}) from slot {} ({}, charge {}); {}",
               this.f,
               lungecontroller$type_g.slot() + 1,
               lungecontroller$type_g.lunge(),
               this.F + 1,
               this.y,
               nAsString(this.U),
               lungecontroller$type_g.ticks() == 0
                  ? (lungecontroller$type_g.swap() ? "swap and jab now" : "jab now")
                  : "server needs " + lungecontroller$type_g.ticks() + " more ticks"
            );
         }

         this.Q = lungecontroller$type_g.slot();
         if (lungecontroller$type_g.ticks() > 0 && !lungecontroller$type_g.resets()) {
            this.W++;
            this.i = "Lunge in " + LungeController.kAsString(lungecontroller$type_g.ticks());
            this.EmptyActionMarker("charge");
            if (this.W > this.r + 10 + 2) {
               this.WAsVoid("the charge never passed");
            }
         } else {
            String s = this.mAsString();
            if (s != null) {
               this.EmptyActionMarker(s);
               this.i = "Waiting for " + s;
               if (++this.j > 10) {
                  this.WAsVoid(s);
               }
            } else {
               this.i = "Lunging";
               b_.UAsVoid(this, this::EAsVoid, () -> this.mAsString() == null && this.x == LungeSwap.Type_f.WAITING);
            }
         }
      }
   }

   private String mAsString() {
      if (!this.isRuntimeActive() || !this.HAsBoolean()) {
         return "the game";
      } else if (!Pg.yAsBoolean(this)) {
         return "the hotbar";
      } else if (!PlayerActionHandler.hAsBoolean(Lunexheadles, Lunexheadles.field_1724)) {
         return "free hands";
      } else if (this.BAsBoolean() && PlayerActionHandler.kAsInt(Lunexheadles) > 0) {
         return "the miss delay";
      } else if (this.PAsString() != null) {
         return "the Lunge conditions";
      } else {
         return this.Q >= 0 && this.XAsBoolean(this.Q) ? null : "the spear";
      }
   }

   private void EmptyActionMarker(String arg1) {
      if (!arg1.equals(this.q)) {
         this.q = arg1;
         ClientLog.GenericVoidOps("LungeSwap", "Jab held by {}", arg1);
      }
   }

   private void WAsVoid(String arg1) {
      ClientLog.GenericVoidOps("LungeSwap", "Press lapsed after {} ticks, held by {}", this.W + this.j, arg1);
      this.uAsVoid(true);
      this.i = "Lunge blocked by " + arg1;
   }

   private void EAsVoid() {
      LungeController.Type_g lungecontroller$type_g = this.EAsMh_Type_g();
      if (this.x == LungeSwap.Type_f.WAITING
         && lungecontroller$type_g != null
         && (lungecontroller$type_g.ticks() <= 0 || lungecontroller$type_g.resets())
         && this.mAsString() == null) {
         class_746 class_746 = Lunexheadles.field_1724;
         this.Q = lungecontroller$type_g.slot();
         boolean flag = lungecontroller$type_g.swap();
         if (lungecontroller$type_g.resets()) {
            this.E = LungeController.qAsInt(this.KAsMh_Type_c(this.Q), false, this.f, 0, 0.0F, this.YAsBoolean());
            class_746.method_31548().method_61496(this.Q);
            this.x = LungeSwap.Type_f.CHARGING;
            this.S = 0;
            this.i = "Charging spear " + LungeController.kAsString(this.E);
            ClientLog.GenericVoidOps("LungeSwap", "Selected spear slot {}; the server restarts its charge, so the jab waits {} ticks", this.Q + 1, this.E);
         } else {
            this.Y = flag && !class_1799.method_7984(class_746.method_6047(), class_746.method_31548().method_5438(this.Q));
            class_746.method_31548().method_61496(this.Q);
            this.vAsVoid(flag);
         }
      }
   }

   private LungeController.Type_c KAsMh_Type_c(int arg1) {
      class_746 class_746 = Lunexheadles.field_1724;
      class_1799 class_1799 = class_746.method_31548().method_5438(arg1);
      return new LungeController.Type_c(
         arg1, JAsFloat(class_746, class_1799), (Float)class_1799.method_58695(class_9334.field_63635, 0.0F), this.tAsInt(arg1), 0, false, false
      );
   }

   private void wAsVoid() {
      class_746 class_746 = Lunexheadles.field_1724;
      this.S++;
      if (class_746.method_31548().method_67532() == this.Q && this.XAsBoolean(this.Q)) {
         int i = this.E - this.S;
         if (i > 0) {
            this.i = "Charging spear " + LungeController.kAsString(i);
         } else {
            String s = this.mAsString();
            if (s != null) {
               this.EmptyActionMarker(s);
               this.i = "Waiting for " + s;
               if (++this.j > 10) {
                  ClientLog.GenericVoidOps("LungeSwap", "Charged jab lapsed, held by {}", s);
                  b_.RenderKStage(this);
                  this.NAsVoid();
                  this.i = "Lunge blocked by " + s;
               }
            } else {
               b_.UAsVoid(this, () -> {
                  if (this.x == LungeSwap.Type_f.CHARGING && this.mAsString() == null) {
                     this.vAsVoid(true);
                  }
               }, () -> this.x == LungeSwap.Type_f.CHARGING && this.mAsString() == null);
            }
         }
      } else {
         ClientLog.GenericVoidOps("LungeSwap", "Charge interrupted after {} ticks: slot {} selected", this.S, class_746.method_31548().method_67532() + 1);
         b_.RenderKStage(this);
         this.vAsVoid();
         this.i = "Swap interrupted";
      }
   }

   private void vAsVoid(boolean arg1) {
      class_746 class_746 = Lunexheadles.field_1724;
      class_1799 class_1799 = class_746.method_31548().method_5438(this.Q);
      int i = arg1 && this.x == LungeSwap.Type_f.WAITING ? 1 : 0;
      if (class_1799.method_45435(this.H.method_45162())) {
         Lunexheadles.field_1761.method_75407((class_12125)class_1799.method_58694(class_9334.field_63631));
         class_746.method_6104(class_1268.field_5808);
         this.i = "Lunged";
         this.o = 12;
         this.s = 0.0;
         this.k = class_746.method_73189();
         this.K = i != 0 && this.Y;
      } else {
         this.i = "Spear not enabled here";
      }

      int j = this.W + this.j + this.S;
      this.x = LungeSwap.Type_f.SWAPPED;
      this.T = System.nanoTime() + qAsLong(this.YAsBoolean(), ThreadLocalRandom.current().nextDouble());
      ClientLog.GenericVoidOps(
         "LungeSwap",
         "{}: {} {} rule, slot {} ({}, charge {}) to spear slot {} (Lunge {}) {} ticks after the press{}; food {}, ground {}, sprint {}",
         this.i,
         this.b.getValue(),
         this.f,
         this.F + 1,
         this.y,
         nAsString(this.U),
         this.Q + 1,
         this.tAsInt(this.Q),
         j,
         i != 0 ? ", swapped in the jab tick" : (arg1 ? ", spear charged after the swap" : ", spear already held"),
         class_746.method_7344().method_7586(),
         class_746.method_24828(),
         class_746.method_5624()
      );
   }

   private void NAsVoid() {
      class_746 class_746 = getMc() == null ? null : Lunexheadles.field_1724;
      if (class_746 != null && class_746 == this.z && class_746.method_73183() == this.H) {
         int i = AAsInt(this.oAsBoolean(), this.p.getValue(), this.O.getValue().intValue() - 1, this.F, class_746.method_31548().method_67532(), this.Q);
         if (i >= 0) {
            class_746.method_31548().method_61496(i);
         }
      }

      this.vAsVoid();
   }

   private void uAsVoid(boolean arg1) {
      b_.RenderKStage(this);
      if (this.x != LungeSwap.Type_f.IDLE) {
         ClientLog.GenericVoidOps("LungeSwap", "Cancelled AtEStateHelper {}; restore={}, status {}", this.x, arg1, this.i);
      }

      if (arg1 && (this.x == LungeSwap.Type_f.SWAPPED || this.x == LungeSwap.Type_f.CHARGING)) {
         this.NAsVoid();
      } else {
         this.vAsVoid();
      }
   }

   private void vAsVoid() {
      this.x = LungeSwap.Type_f.IDLE;
      this.Y = false;
      this.F = this.Q = -1;
      this.T = 0L;
      this.W = this.j = this.S = this.E = 0;
      this.r = -1;
      this.V = false;
      this.q = "";
   }

   private boolean XAsBoolean(int arg1) {
      return this.tAsInt(arg1) > 0;
   }

   private int tAsInt(int arg1) {
      if (arg1 >= 0 && arg1 < 9 && Lunexheadles.field_1724 != null && Lunexheadles.field_1687 != null) {
         class_1799 class_1799 = Lunexheadles.field_1724.method_31548().method_5438(arg1);
         if (!class_1799.method_57826(class_9334.field_63631)) {
            return 0;
         } else {
            Optional<class_6883<class_1887>> optional = Lunexheadles.field_1687.method_30349().method_30530(class_7924.field_41265).method_46746(class_1893.field_63420);
            return optional.<Integer>map(var1x -> class_1890.method_8225(var1x, class_1799)).orElse(0);
         }
      } else {
         return 0;
      }
   }

   private static String nAsString(double arg0) {
      return String.format(Locale.ROOT, "%.2f", arg0);
   }

   public static enum Type_f {
      IDLE,
      WAITING,
      CHARGING,
      SWAPPED;
   }
}

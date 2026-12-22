package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.CosmeticSubmissionHandler;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.HoldHistory;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.ParticleEmitterEngine;
import lol.lunexsolutions.RibbonCapacity;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.RDoubleOps;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.JDoubleOps;
import lol.lunexsolutions.Obf_258fd3b6;
import lol.lunexsolutions.EfectName;
import lol.lunexsolutions.ParticleEmitterConfig;
import io.netty.channel.ChannelFutureListener;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.DebugRender;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_10182;
import net.minecraft.class_10264;
import net.minecraft.class_12075;
import net.minecraft.class_12179;
import net.minecraft.class_12180;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import net.minecraft.class_2600;
import net.minecraft.class_2658;
import net.minecraft.class_2661;
import net.minecraft.class_2664;
import net.minecraft.class_2670;
import net.minecraft.class_2675;
import net.minecraft.class_2684;
import net.minecraft.class_2708;
import net.minecraft.class_2716;
import net.minecraft.class_2726;
import net.minecraft.class_2739;
import net.minecraft.class_2743;
import net.minecraft.class_2749;
import net.minecraft.class_2767;
import net.minecraft.class_2777;
import net.minecraft.class_2923;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_3532;
import net.minecraft.class_5890;
import net.minecraft.class_5891;
import net.minecraft.class_5894;
import net.minecraft.class_634;
import net.minecraft.class_6373;
import net.minecraft.class_6374;
import net.minecraft.class_638;
import net.minecraft.class_7422;
import net.minecraft.class_7438;
import net.minecraft.class_7439;
import net.minecraft.class_7827;
import net.minecraft.class_8042;
import net.minecraft.class_8738;
import net.minecraft.class_8739;
import net.minecraft.class_9178;

public final class Backtrack extends Module implements EfectName {
   private static Backtrack D;
   private static final int y = 65536;
   private static final long z = System.nanoTime();
   private final ModeSetting Y = this.addSetting(new ModeSetting("Version", "Packet delay algorithm", "New", "Old", "New"));
   private final NumberSetting O = this.addSetting(new NumberSetting("Range Min", "Lower bound of the box distance to the target", 1.0, 0.0, 10.0, 0.1));
   private final NumberSetting h = this.addSetting(new NumberSetting("Range Max", "Upper bound of the box distance to the target", 3.0, 0.0, 10.0, 0.1));
   private final NumberSetting W = this.addSetting(new NumberSetting("Delay Min", "Shortest hold window in milliseconds", 280.0, 0.0, 2000.0, 1.0));
   private final NumberSetting J = this.addSetting(new NumberSetting("Delay Max", "Longest hold window in milliseconds", 480.0, 0.0, 2000.0, 1.0));
   private final NumberSetting K = this.addSetting(
      new NumberSetting("Next Backtrack Delay Min", "Shortest wait before the next window in milliseconds", 0.0, 0.0, 2000.0, 1.0)
   );
   private final NumberSetting M = this.addSetting(
      new NumberSetting("Next Backtrack Delay Max", "Longest wait before the next window in milliseconds", 10.0, 0.0, 2000.0, 1.0)
   );
   private final NumberSetting Z = this.addSetting(
      new NumberSetting("Tracking Buffer", "Keep windows available after the target leaves range, in milliseconds", 500.0, 0.0, 2000.0, 1.0)
   );
   private final NumberSetting W5 = this.addSetting(new NumberSetting("Chance", "Chance that an attack allows windows, in percent", 50.0, 0.0, 100.0, 1.0));
   private final BooleanSetting l = this.addSetting(new BooleanSetting("Pause On Hurt Time", "Skip windows while the target is hurt", false));
   private final NumberSetting B = this.addSetting(new NumberSetting("Hurt Time", "Target hurt time that pauses windows", 3.0, 0.0, 10.0, 1.0));
   private final ModeSetting N = this.addSetting(
      new ModeSetting("Target Mode", "Use the attacked entity or the nearest one in range", "Attack", "Attack", "Range")
   );
   private final NumberSetting L = this.addSetting(
      new NumberSetting("Time Since Last Attack", "How long an attack keeps windows available, in milliseconds", 1000.0, 0.0, 5000.0, 1.0)
   );
   private final BooleanSetting WZ = this.addSetting(
      new BooleanSetting("Release Out Of Reach", "Release held packets as soon as the target's server position is too far to hit", true)
   );
   private final NumberSetting A = this.addSetting(
      new NumberSetting(
         "Release Distance", "Server position distance from your eyes that releases held packets. Vanilla ignores hits past 6", 6.0, 1.0, 10.0, 0.1
      )
   );
   private final ModeSetting H = this.addSetting(new ModeSetting("ESP", "Draw the target's server position", "Box", "Box", "Wireframe", "Fill", "None"));
   private final ColorSetting WX = this.addSetting(new ColorSetting("Color", "Server position box color", -1));
   private final ColorSetting o = this.addSetting(new ColorSetting("Gradient", "Second ESP color, blended toward the top", -6862849));
   private final BooleanSetting s = this.addSetting(new BooleanSetting("Ghost Model", "Draw a hologram of the target AtEStateHelper its server position", true));
   private final BooleanSetting X = this.addSetting(new BooleanSetting("Tether", "Link the displayed target to its server position", true));
   private final BooleanSetting a = this.addSetting(new BooleanSetting("Bloom", "Glow pass for the ESP", true));
   private final BooleanSetting W7 = this.addSetting(new BooleanSetting("Through Walls", "Keep a faint outline visible behind blocks", true));
   private final NumberSetting WU = this.addSetting(
      new NumberSetting("New Range Min", "Lower bound of the distance to the target player", 0.0, 0.0, 10.0, 0.01)
   );
   private final NumberSetting V = this.addSetting(
      new NumberSetting("New Range Max", "Upper bound of the distance to the target player", 10.0, 0.0, 10.0, 0.01)
   );
   private final NumberSetting v = this.addSetting(
      new NumberSetting("New Delay", "How long each held update waits, in milliseconds", 15000.0, 0.0, 15000.0, 1.0)
   );
   private final BooleanSetting p = this.addSetting(new BooleanSetting("Only Attack", "Release held updates when the target moves closer", true));
   private class_1297 C;
   private String d = "Old";
   private final HoldHistory R = new HoldHistory(65536);
   private final ArrayDeque<Runnable> e = new ArrayDeque<>();
   private final class_7422 x = new class_7422();
   private boolean P;
   private boolean Wa;
   private long WY;
   private long g;
   private long q;
   private int b;
   private final ArrayDeque<Runnable> u = new ArrayDeque<>();
   private final ArrayDeque<Long> WL = new ArrayDeque<>();
   private class_7422 U;
   private boolean S;
   private class_634 E;
   private class_638 W0;
   private volatile int Q;
   private static final double w = 0.55;
   private static final int[][] G = new int[][]{{0, 1}, {2, 3}, {4, 5}, {6, 7}, {0, 2}, {1, 3}, {4, 6}, {5, 7}, {0, 4}, {1, 5}, {2, 6}, {3, 7}};
   private final RibbonCapacity.Type_v j = new RibbonCapacity.Type_v(25);
   private boolean WC;
   private boolean r;
   private Object n;
   private int F = -1;
   private int m;
   private int i;
   private class_243 c;
   private double T;
   private double I;
   private double f;
   private double Ww;
   private double k;
   private double t = -1.0;
   private class_10017 WO;
   private class_243 W6;
   private double W9;
   private double W_;
   private double Wv = -10.0;

   public Backtrack() {
      super("Backtrack", "Backtracks player position to a hittable state", Category.COMBAT, -1);
      D = this;
      this.O.WAsNumberSetting(this.h).displayName("Range");
      this.W.WAsNumberSetting(this.J).displayName("Delay");
      this.K.WAsNumberSetting(this.M).displayName("Next Backtrack Delay");
      this.WU.WAsNumberSetting(this.V).displayName("New Range");
      this.Z.dAsNumberSetting("Ms");
      this.W5.dAsNumberSetting("%");
      this.B.dAsNumberSetting("");
      this.L.dAsNumberSetting("Ms").displayName("Last Attack Time To Work");
      this.v.dAsNumberSetting("Ms");

      for (Setting setting : new Setting[]{this.O, this.h, this.W, this.J, this.K, this.M, this.Z, this.W5, this.l, this.N, this.L}) {
         setting.visibleWhen(() -> this.Y.pAsBoolean("Old"));
      }

      this.B.visibleWhen(() -> this.Y.pAsBoolean("Old") && this.l.getValue());
      this.A.visibleWhen(this.WZ::getValue);

      for (Setting setting1 : new Setting[]{this.WX, this.o, this.s, this.X, this.a, this.W7}) {
         setting1.visibleWhen(() -> !this.H.pAsBoolean("None"));
      }

      for (Setting setting2 : new Setting[]{this.WU, this.V, this.v, this.p}) {
         setting2.visibleWhen(() -> this.Y.pAsBoolean("New"));
      }

      WorldRenderEvents.BEFORE_DEBUG_RENDER.register((DebugRender)arg1 -> this.xAsVoid());
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      if (!this.isRuntimeActive()) {
         return "Inactive";
      } else if (this.C == null) {
         return "Waiting for target";
      } else {
         int i = this.R.NAsInt() + this.u.size();
         return "Tracking " + this.C.method_5477().getString() + (i > 0 ? " · " + i + " held" : "");
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.d = this.Y.getValue();
         this.b = ThreadLocalRandom.current().nextInt(0, 101);
         this.IAsVoid(false, false, false, null);
         this.GenericVoidOps(false, false, null);
         this.clear();
         this.ItemStackHelper();
      }
   }

   @Override
   public void onDisable() {
      this.Q = 0;
      this.IAsVoid(true, false, true, "Stopped");
      this.GenericVoidOps(true, false, "Stopped");
      this.clear();
   }

   private void ItemStackHelper() {
      this.Q = !this.isRuntimeActive() ? 0 : (this.Y.pAsBoolean("Old") ? (this.C == null && this.R.NAsInt() <= 0 ? 0 : 1) : (!this.u.isEmpty() ? 2 : 0));
   }

   public static void RenderKStage(class_2596<?> arg0, class_2547 arg1) {
      if (D != null && PetParticleEmitter.isEnabled() && true) {
         Backtrack backtrack = D;
         if (backtrack != null && backtrack.Q != 0 && arg1 instanceof class_634 class_634) {
            class_310 class_310 = getMc();
            if (class_310 != null && !class_310.method_18854() && (backtrack.Q == 1 ? tAsBoolean(arg0) : arg0 instanceof class_2661)) {
               class_2600.method_11074((class_2596<class_634>)arg0, class_634, class_310.method_74186());
            }
         }
      }
   }

   static boolean tAsBoolean(class_2596<?> arg0) {
      return arg0 instanceof class_2670
         || arg0 instanceof class_2661
         || arg0 instanceof class_2658
         || arg0 instanceof class_8739
         || arg0 instanceof class_8738
         || arg0 instanceof class_9178
         || arg0 instanceof class_5891
         || arg0 instanceof class_5890
         || arg0 instanceof class_2923;
   }

   public static boolean pAsBoolean() {
      Backtrack backtrack = D;
      return backtrack != null && backtrack.R.NAsInt() > 0;
   }

   private static long dAsLong() {
      return (System.nanoTime() - z) / 1000000L;
   }

   private void uAsVoid() {
      String s = this.Y.getValue();
      if (!s.equals(this.d)) {
         this.IAsVoid(true, false, false, "Version changed");
         this.GenericVoidOps(true, false, "Version changed");
         this.d = s;
      }
   }

   private boolean VAsBoolean() {
      class_310 class_310 = getMc();
      return this.E != null && class_310.method_1562() == this.E && class_310.field_1687 == this.W0 && this.E.method_48296().method_10758();
   }

   private void ChunkRegionHelper() {
      if (this.R.NAsInt() <= 0 && this.e.isEmpty() && this.u.isEmpty()) {
         this.E = Lunexheadles.method_1562();
         this.W0 = Lunexheadles.field_1687;
      }
   }

   public static boolean WAsBoolean() {
      Backtrack backtrack = D;
      return backtrack != null && (backtrack.R.VAsBoolean() || backtrack.S || backtrack.Wa);
   }

   public static boolean MAsBoolean(class_2596<?> arg0, class_2547 arg1, Runnable arg2) {
      if (D != null && PetParticleEmitter.isEnabled() && true) {
         Backtrack backtrack = D;
         class_310 class_310 = getMc();
         if (backtrack != null
            && !WAsBoolean()
            && class_310.method_18854()
            && !(arg0 instanceof class_8042)
            && arg1 instanceof class_634
            && arg1 == class_310.method_1562()
            && backtrack.isRuntimeActive()) {
            boolean flag;
            try {
               backtrack.uAsVoid();
               flag = backtrack.Y.pAsBoolean("New") ? backtrack.CAsBoolean(arg0, arg2) : backtrack.JAsBoolean(arg0, arg2);
            } finally {
               backtrack.ItemStackHelper();
            }

            return flag;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean zAsBoolean(class_2535 arg0, class_2596<?> arg1, ChannelFutureListener arg2, boolean arg3) {
      if (D != null && PetParticleEmitter.isEnabled() && true) {
         Backtrack backtrack = D;
         class_310 class_310 = getMc();
         if (backtrack != null
            && !WAsBoolean()
            && class_310 != null
            && class_310.method_18854()
            && backtrack.isRuntimeActive()
            && class_310.field_1724 != null
            && class_310.field_1687 != null
            && class_310.method_1562() != null
            && !class_310.method_1542()
            && arg0 == class_310.method_1562().method_48296()) {
            backtrack.uAsVoid();
            if (!backtrack.Y.pAsBoolean("New") && arg1 instanceof class_6374 && backtrack.R.NAsInt() != 0) {
               backtrack.e.addLast(() -> arg0.method_52906(arg1, arg2, arg3));
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean zAsBoolean() {
      Backtrack backtrack = D;
      return backtrack != null && backtrack.Wa;
   }

   public static void EAsVoid(class_1297 arg0) {
      if (D != null && PetParticleEmitter.isEnabled() && true) {
         Backtrack backtrack = D;
         if (backtrack != null && arg0 != null && backtrack.isRuntimeActive() && backtrack.isInGame()) {
            try {
               backtrack.uAsVoid();
               if (backtrack.Y.pAsBoolean("New")) {
                  backtrack.JDoubleOps(arg0);
                  return;
               }

               backtrack.g = dAsLong();
               backtrack.b = ThreadLocalRandom.current().nextInt(0, 101);
               if (backtrack.N.pAsBoolean("Attack")) {
                  backtrack.iAsVoid(arg0);
               }
            } finally {
               backtrack.ItemStackHelper();
            }

            return;
         }
      }
   }

   @Override
   public void onTick() {
      if (true) {
         try {
            this.Obf_863015af();
         } finally {
            this.ItemStackHelper();
         }
      }
   }

   private void Obf_863015af() {
      this.uAsVoid();
      if (this.Y.pAsBoolean("New")) {
         this.cAsVoid();
      } else if (Lunexheadles.field_1724 != null && Lunexheadles.field_1687 != null) {
         if (this.N.pAsBoolean("Range")) {
            class_1297 class_1297 = this.EAsEntity();
            if (class_1297 == null) {
               this.IAsVoid(true, false, true, "No target in range");
            } else {
               this.iAsVoid(class_1297);
            }
         }

         int i = this.R.NAsInt() > 0 ? 1 : 0;
         if (i == 0 || !this.OAsBoolean(this.TAsBox())) {
            if (this.iAsBoolean()) {
               if (i != 0 && this.R.eAsBoolean(dAsLong())) {
                  this.iAsVoid("Window ended");
                  this.IAsVoid(false, false, true, null);
               }
            } else if (i != 0) {
               this.iAsVoid("Target no longer eligible");
               this.IAsVoid(false, false, true, null);
            }
         }
      } else {
         this.IAsVoid(false, true, false, "World unavailable");
      }
   }

   private boolean JAsBoolean(class_2596<?> arg1, Runnable arg2) {
      if (Lunexheadles.field_1724 == null || Lunexheadles.field_1687 == null || Lunexheadles.method_1562() == null || Lunexheadles.method_1542()) {
         return false;
      } else if (kAsBoolean(arg1)) {
         return false;
      } else if (this.XAsBoolean(arg1)) {
         this.IAsVoid(true, false, true, "Server boundary packet");
         return false;
      } else {
         boolean flag = this.iAsBoolean();
         int i = this.R.NAsInt() > 0 ? 1 : 0;
         if (i == 0 && !flag) {
            return false;
         } else {
            class_1297 class_1297 = this.C;
            if (i == 0 && !(arg1 instanceof class_6373)) {
               this.dAsVec3d(arg1, class_1297);
               return false;
            } else {
               if (class_1297 != null) {
                  class_243 class_243 = this.dAsVec3d(arg1, class_1297);
                  if (class_243 != null && this.OAsBoolean(class_1297.method_5864().method_18386().method_30757(class_243))) {
                     return false;
                  }

                  if (class_243 != null && this.iAsBoolean(class_1297, class_243)) {
                     this.iAsVoid("Target moved closer");
                     return false;
                  }
               }

               if (i == 0) {
                  if (class_1297 != null && this.QAsBoolean(this.TAsBox())) {
                     return false;
                  }

                  this.ChunkRegionHelper();
                  long j = dAsLong(this.W, this.J);
                  if (this.R.UAsBoolean()) {
                     this.R.xAsVoid();
                  }

                  this.R.JDoubleOps(dAsLong(), j);
                  ClientLog.XVoidOps("Backtrack", "Old window opened for {} Ms", j);
               }

               if (this.R.aAsBoolean(arg2)) {
                  return true;
               } else {
                  this.iAsVoid("Packet capacity reached");
                  return false;
               }
            }
         }
      }
   }

   private static boolean kAsBoolean(class_2596<?> arg0) {
      return arg0 instanceof class_7438
         || arg0 instanceof class_7439
         || arg0 instanceof class_7827
         || arg0 instanceof class_5894
         || arg0 instanceof class_2767 class_2767 && class_2767.method_11894().comp_349() == class_3417.field_15115;
   }

   private boolean XAsBoolean(class_2596<?> arg1) {
      return arg1 instanceof class_2708
         || arg1 instanceof class_2661
         || arg1 instanceof class_2749 class_2749 && class_2749.method_11833() <= 0.0F
         || arg1 instanceof class_2716 class_2716 && this.C != null && class_2716.method_36548().contains(this.C.method_5628());
   }

   private class_243 dAsVec3d(class_2596<?> arg1, class_1297 arg2) {
      return arg2 != null && Lunexheadles.field_1687 != null ? yAsVec3d(this.x, arg1, Lunexheadles.field_1687, arg2) : null;
   }

   static class_243 yAsVec3d(class_7422 arg0, class_2596<?> arg1, class_638 arg2, class_1297 arg3) {
      class_243 class_243 = null;
      if (arg1 instanceof class_2684 class_2684 && class_2684.method_22826() && class_2684.method_11645(arg2) == arg3) {
         class_243 = arg0.method_43489(class_2684.method_36150(), class_2684.method_36151(), class_2684.method_36152());
      } else if (arg1 instanceof class_2777 class_2777 && class_2777.comp_3237() == arg3.method_5628()) {
         class_243 = class_2777.comp_3239().isEmpty()
            ? class_2777.comp_3238().comp_3148()
            : class_10182.method_63639(
                  new class_10182(arg0.method_60933(), arg3.method_18798(), arg3.method_36454(), arg3.method_36455()),
                  class_2777.comp_3238(),
                  class_2777.comp_3239()
               )
               .comp_3148();
      } else if (arg1 instanceof class_10264 class_10264 && class_10264.comp_3223() == arg3.method_5628()) {
         class_243 = class_10264.comp_3224().comp_3148();
      }

      if (class_243 != null) {
         arg0.method_43494(class_243);
      }

      return class_243;
   }

   private boolean iAsBoolean(class_1297 arg1, class_243 arg2) {
      class_238 class_238 = arg1.method_5864().method_18386().method_30757(arg2);
      class_238 class_238x = Lunexheadles.field_1724.method_5829();
      return cAsDouble(class_238x, class_238) < cAsDouble(class_238x, arg1.method_5829());
   }

   private boolean iAsBoolean() {
      return this.C != null && this.C.method_5805() && this.uAsBoolean(this.C);
   }

   private boolean uAsBoolean(class_1297 arg1) {
      if (Lunexheadles.field_1724 != null && arg1 != null) {
         boolean flag = this.pAsBoolean(arg1);
         long i = dAsLong();
         if (flag) {
            this.WY = i;
         }

         return (flag || this.WY != 0L && i - this.WY <= this.Z.getValue().longValue())
            && this.NAsBoolean(arg1)
            && Lunexheadles.field_1724.field_6012 > 10
            && this.b < this.W5.getValue()
            && i >= this.q
            && (!this.l.getValue() || !this.P)
            && this.g != 0L
            && i - this.g <= this.L.getValue().longValue();
      } else {
         return false;
      }
   }

   private boolean NAsBoolean(class_1297 arg1) {
      if (!(arg1 instanceof class_1309 class_1309 && Lunexheadles.field_1724 != null && arg1 != Lunexheadles.field_1724)) {
         return false;
      } else if (!class_1309.method_5805() || class_1309.method_31481() || class_1309.method_7325() || !class_1309.method_5863()) {
         return false;
      } else if (!(arg1 instanceof class_1657)) {
         return true;
      } else {
         MCFriend mcfriend = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(MCFriend.class);
         return mcfriend == null || !mcfriend.SAsBoolean(arg1.method_5477().getString());
      }
   }

   private boolean pAsBoolean(class_1297 arg1) {
      double d0 = Math.sqrt(cAsDouble(Lunexheadles.field_1724.method_5829(), arg1.method_5829()));
      return d0 >= Math.min(this.O.getValue(), this.h.getValue()) && d0 <= Math.max(this.O.getValue(), this.h.getValue());
   }

   private class_1297 EAsEntity() {
      double d0 = Math.min(this.O.getValue(), this.h.getValue());
      double PDoubleOps = Math.max(this.O.getValue(), this.h.getValue());
      class_238 class_238 = Lunexheadles.field_1724.method_5829();
      class_1297 class_1297 = null;
      double d2 = 1.7976931348623157E308;

      for (class_1297 class_1297x : Lunexheadles.field_1687.method_8333(Lunexheadles.field_1724, class_238.method_1014(PDoubleOps + 1.0), this::NAsBoolean)) {
         double d3 = Math.sqrt(cAsDouble(class_238, class_1297x.method_5829()));
         if (d3 >= d0 && d3 <= PDoubleOps && d3 < d2) {
            class_1297 = class_1297x;
            d2 = d3;
         }
      }

      return class_1297;
   }

   private void iAsVoid(class_1297 arg1) {
      this.P = arg1 instanceof class_1309 class_1309 && class_1309.field_6235 >= this.B.getValue();
      if (this.uAsBoolean(arg1)) {
         if (arg1 != this.C) {
            this.IAsVoid(true, false, false, "Target changed");
            this.x.method_43494(arg1.method_43389().method_60933());
         }

         this.C = arg1;
      }
   }

   private void IAsVoid(boolean arg1, boolean arg2, boolean arg3, String arg4) {
      if (arg1 && !arg2) {
         this.iAsVoid(arg4);
      } else if (arg2) {
         this.ZAsVoid(arg4);
      }

      if (this.C != null && arg3) {
         this.q = dAsLong() + dAsLong(this.K, this.M);
      }

      this.C = null;
      this.P = false;
      this.x.method_43494(class_243.field_1353);
   }

   private void iAsVoid(String arg1) {
      int i = this.R.NAsInt() + this.e.size();
      if (i == 0) {
         this.R.xAsVoid();
      } else if (Lunexheadles.method_1562() != null && this.VAsBoolean()) {
         this.Wa = true;

         try {
            while (!this.e.isEmpty() && this.VAsBoolean()) {
               this.e.removeFirst().run();
            }
         } finally {
            this.Wa = false;
            this.e.clear();
         }

         this.R.IAsVoid(this::VAsBoolean);
         if (arg1 != null) {
            ClientLog.XVoidOps("Backtrack", "Released {} held packets: {}", i, arg1);
         }
      } else {
         this.ZAsVoid(arg1 + "; session changed");
      }
   }

   private void ZAsVoid(String arg1) {
      int i = this.R.NAsInt() + this.e.size();
      this.R.xAsVoid();
      this.e.clear();
      if (i > 0 && arg1 != null) {
         ClientLog.XVoidOps("Backtrack", "Discarded {} held packets: {}", i, arg1);
      }
   }

   private void cAsVoid() {
      if (Lunexheadles.field_1724 == null || Lunexheadles.field_1687 == null) {
         this.GenericVoidOps(true, true, "World unavailable");
      } else if (!this.lAsBoolean()) {
         this.GenericVoidOps(true, false, "Target left New range");
      } else if (!this.OAsBoolean(this.TAsBox())) {
         this.PlayerActionHandler(false, null);
      }
   }

   private boolean CAsBoolean(class_2596<?> arg1, Runnable arg2) {
      if (Lunexheadles.field_1724 == null || Lunexheadles.field_1687 == null) {
         this.GenericVoidOps(true, true, "World unavailable");
         return false;
      } else if (arg1 instanceof class_2708 || arg1 instanceof class_2661 || arg1 instanceof class_2749 class_2749 && class_2749.method_11833() <= 0.0F) {
         this.GenericVoidOps(true, false, "Server boundary packet");
         return false;
      } else if (this.u.isEmpty() && !this.lAsBoolean()) {
         return false;
      } else {
         this.EAsVoid(arg1);
         if (this.C == null || zAsBoolean(arg1) || !TAsBoolean(arg1)) {
            return false;
         } else if (this.u.size() >= 65536) {
            this.PlayerActionHandler(true, "Packet capacity reached");
            return false;
         } else {
            if (this.u.isEmpty()) {
               this.ChunkRegionHelper();
               ClientLog.XVoidOps("Backtrack", "New queue opened with {} Ms delay", this.v.getValue().longValue());
            }

            this.u.addLast(arg2);
            this.WL.addLast(dAsLong());
            return true;
         }
      }
   }

   private static boolean zAsBoolean(class_2596<?> arg0) {
      return arg0 instanceof class_2767 || arg0 instanceof class_2749 || arg0 instanceof class_2739;
   }

   private static boolean TAsBoolean(class_2596<?> arg0) {
      return arg0 instanceof class_6373
         || arg0 instanceof class_2726
         || arg0 instanceof class_2777
         || arg0 instanceof class_10264
         || arg0 instanceof class_2743
         || arg0 instanceof class_2684
         || arg0 instanceof class_2675
         || arg0 instanceof class_2664;
   }

   private void EAsVoid(class_2596<?> arg1) {
      if (Lunexheadles.field_1724 != null && Lunexheadles.field_1687 != null && this.C != null) {
         class_243 class_243 = null;
         if (arg1 instanceof class_2684 class_2684 && class_2684.method_22826() && class_2684.method_11645(Lunexheadles.field_1687) == this.C && this.U != null) {
            class_243 = this.U.method_43489(class_2684.method_36150(), class_2684.method_36151(), class_2684.method_36152());
         } else if (arg1 instanceof class_2777 class_2777 && class_2777.comp_3237() == this.C.method_5628()) {
            class_243 = class_2777.comp_3238().comp_3148();
         } else if (arg1 instanceof class_10264 class_10264 && class_10264.comp_3223() == this.C.method_5628()) {
            class_243 = class_10264.comp_3224().comp_3148();
         }

         if (class_243 != null) {
            if (this.U == null) {
               this.U = new class_7422();
            }

            this.U.method_43494(class_243);
            class_238 class_238 = this.C.method_5829().method_997(class_243.method_1020(this.C.method_73189()));
            if (!this.OAsBoolean(class_238) && this.p.getValue()) {
               class_243 class_243x = Lunexheadles.field_1724.method_73189();
               if (rAsDouble(class_243x, class_238) < rAsDouble(class_243x, this.C.method_5829())) {
                  this.PlayerActionHandler(true, "Target moved closer");
               }
            }
         }
      }
   }

   private boolean lAsBoolean() {
      return this.C != null && this.C.method_5805() && this.XAsBoolean(this.C);
   }

   private boolean XAsBoolean(class_1297 arg1) {
      if (Lunexheadles.field_1724 != null && arg1 instanceof class_1657 && arg1 != Lunexheadles.field_1724) {
         double d0 = rAsDouble(Lunexheadles.field_1724.method_73189(), arg1.method_5829());
         double PDoubleOps = Math.min(this.WU.getValue(), this.V.getValue());
         double d2 = Math.max(this.WU.getValue(), this.V.getValue());
         return d0 >= PDoubleOps * PDoubleOps && d0 <= d2 * d2;
      } else {
         return false;
      }
   }

   private void JDoubleOps(class_1297 arg1) {
      if (this.XAsBoolean(arg1)) {
         if (arg1 != this.C) {
            this.GenericVoidOps(true, false, "Target changed");
            this.U = new class_7422();
            this.U.method_43494(arg1.method_73189());
            ClientLog.XVoidOps("Backtrack", "New target {}", arg1.method_5477().getString());
         }

         this.C = arg1;
      }
   }

   private void GenericVoidOps(boolean arg1, boolean arg2, String arg3) {
      if (arg2) {
         this.eAsVoid(arg3);
      } else if (arg1) {
         this.PlayerActionHandler(true, arg3);
      }

      this.C = null;
      this.U = null;
   }

   private void PlayerActionHandler(boolean arg1, String arg2) {
      if (!this.S && !this.u.isEmpty()) {
         if (Lunexheadles.method_1562() != null && this.VAsBoolean()) {
            long i = dAsLong();
            long j = this.v.getValue().longValue();
            int k = 0;
            this.S = true;

            try {
               while (!this.u.isEmpty() && (arg1 || i - this.WL.peekFirst() >= j) && this.VAsBoolean()) {
                  this.WL.removeFirst();
                  this.u.removeFirst().run();
                  k++;
               }

               if (!this.VAsBoolean()) {
                  this.eAsVoid("Session changed during release");
               }
            } catch (Error | RuntimeException runtimeexception) {
               this.u.clear();
               this.WL.clear();
               throw runtimeexception;
            } finally {
               this.S = false;
            }

            if (k > 0 && arg2 != null) {
               ClientLog.XVoidOps("Backtrack", "Released {} held updates: {}", k, arg2);
            }
         } else {
            this.eAsVoid(arg2 == null ? "Session changed" : arg2 + "; session changed");
         }
      }
   }

   private void eAsVoid(String arg1) {
      int i = this.u.size();
      this.u.clear();
      this.WL.clear();
      if (i > 0 && arg1 != null) {
         ClientLog.XVoidOps("Backtrack", "Discarded {} held updates: {}", i, arg1);
      }
   }

   static long dAsLong(NumberSetting arg0, NumberSetting arg1) {
      int i = Math.round((float)Math.min(arg0.getValue(), arg1.getValue()));
      int j = Math.round((float)Math.max(arg0.getValue(), arg1.getValue()));
      return j > i ? ThreadLocalRandom.current().nextInt(i, j + 1) : Math.max(0, i);
   }

   static double cAsDouble(class_238 arg0, class_238 arg1) {
      double d0 = Math.max(0.0, Math.max(arg0.field_1323 - arg1.field_1320, arg1.field_1323 - arg0.field_1320));
      double PDoubleOps = Math.max(0.0, Math.max(arg0.field_1322 - arg1.field_1325, arg1.field_1322 - arg0.field_1325));
      double d2 = Math.max(0.0, Math.max(arg0.field_1321 - arg1.field_1324, arg1.field_1321 - arg0.field_1324));
      return d0 * d0 + PDoubleOps * PDoubleOps + d2 * d2;
   }

   static double rAsDouble(class_243 arg0, class_238 arg1) {
      return arg0.method_1025(
         new class_243(
            class_3532.method_15350(arg0.field_1352, arg1.field_1323, arg1.field_1320),
            class_3532.method_15350(arg0.field_1351, arg1.field_1322, arg1.field_1325),
            class_3532.method_15350(arg0.field_1350, arg1.field_1321, arg1.field_1324)
         )
      );
   }

   private boolean QAsBoolean(class_238 arg1) {
      if (arg1 != null && Lunexheadles.field_1724 != null && this.WZ.getValue()) {
         double d0 = this.A.getValue();
         return rAsDouble(Lunexheadles.field_1724.method_33571(), arg1) > d0 * d0;
      } else {
         return false;
      }
   }

   private boolean OAsBoolean(class_238 arg1) {
      if (!this.QAsBoolean(arg1)) {
         return false;
      } else {
         String s = String.format(Locale.ROOT, "Target out of reach (%.1f blocks)", Math.sqrt(rAsDouble(Lunexheadles.field_1724.method_33571(), arg1)));
         if (this.R.NAsInt() + this.u.size() > 0) {
            this.JDoubleOps(arg1);
         }

         if (this.Y.pAsBoolean("New")) {
            this.GenericVoidOps(true, false, s);
         } else {
            this.iAsVoid(s);
            this.IAsVoid(false, false, true, null);
         }

         return true;
      }
   }

   private class_238 TAsBox() {
      if (this.C == null) {
         return null;
      } else if (this.Y.pAsBoolean("New")) {
         return this.U == null ? null : this.C.method_5829().method_997(this.U.method_60933().method_1020(this.C.method_73189()));
      } else {
         return this.C.method_5805() && !this.x.method_60933().equals(class_243.field_1353)
            ? this.C.method_5864().method_18386().method_30757(this.x.method_60933())
            : null;
      }
   }

   private void JDoubleOps(class_238 arg1) {
      this.W6 = new class_243((arg1.field_1323 + arg1.field_1320) / 2.0, arg1.field_1322, (arg1.field_1321 + arg1.field_1324) / 2.0);
      this.W9 = Math.max(arg1.method_17939(), arg1.method_17941()) / 2.0;
      this.W_ = arg1.method_17940();
      this.Wv = JDoubleOps.RDoubleOps();
   }

   @Override
   public String effectName() {
      return "Backtrack";
   }

   @Override
   public void tick(class_310 arg1) {
      if (this.isEnabled() && false) {
      }
   }

   @Override
   public boolean glowing() {
      return this.isEnabled() && true ? this.WC && this.r : false;
   }

   @Override
   public void clear() {
      this.WC = false;
      this.c = this.W6 = null;
      this.WO = null;
      this.n = null;
      this.F = -1;
      this.k = this.Ww = 0.0;
      this.t = -1.0;
      this.Wv = -10.0;
      this.j.rAsVoid();
   }

   @Override
   public void prepare(float arg1, class_12075 arg2) {
      if (this.isEnabled() && true) {
         this.WC = false;
         this.WO = null;
         this.j.rAsVoid();
         if (this.isInGame() && !this.H.pAsBoolean("None")) {
            double d0 = JDoubleOps.RDoubleOps();
            double PDoubleOps = JDoubleOps.YAsDouble();
            this.r = this.a.getValue();
            this.m = this.WX.getValue();
            this.i = this.o.getValue();
            this.t = this.W6 != null && d0 - this.Wv < 0.55 ? Math.max(0.0, d0 - this.Wv) / 0.55 : -1.0;
            class_238 class_238 = this.TAsBox();
            if (class_238 == null) {
               this.c = null;
               this.F = -1;
               this.k = 0.0;
               this.WC = this.t >= 0.0;
            } else {
               class_243 class_243 = new class_243(
                  (class_238.field_1323 + class_238.field_1320) / 2.0, class_238.field_1322, (class_238.field_1321 + class_238.field_1324) / 2.0
               );
               int i = this.c != null && this.F == this.C.method_5628() && this.n == Lunexheadles.field_1687 && this.c.method_1025(class_243) < 16.0 ? 1 : 0;
               this.c = i != 0 ? this.c.method_35590(class_243, 1.0 - Math.exp(-PDoubleOps * 24.0)) : class_243;
               this.F = this.C.method_5628();
               this.n = Lunexheadles.field_1687;
               this.T = class_238.method_17939() / 2.0;
               this.I = class_238.method_17941() / 2.0;
               this.f = class_238.method_17940();
               this.k = this.k + ((this.R.NAsInt() + this.u.size() > 0 ? 1 : 0) - this.k) * (1.0 - Math.exp(-PDoubleOps * 10.0));
               class_243 class_243x = this.C.method_30950(arg1);
               this.Ww = RDoubleOps.RDoubleOps((class_243x.method_1022(this.c) - 0.05) / 0.45);
               if (this.s.getValue() && this.Ww > 0.01) {
                  class_10017 class_10017 = CosmeticSubmissionHandler.oAsEntityRenderState(this.C, arg1);
                  class_10017.field_53325 = this.c.field_1352;
                  class_10017.field_53326 = this.c.field_1351;
                  class_10017.field_53327 = this.c.field_1350;
                  class_10017.field_53337 = null;
                  if (class_10017 instanceof class_10055 class_10055) {
                     class_10055.field_53525 = null;
                  }

                  class_10017.field_60160 = null;
                  class_10017.field_53335 = false;
                  class_10017.field_61823.clear();
                  class_10017.field_61821 = 0;
                  this.WO = class_10017;
               }

               if (this.X.getValue() && this.Ww > 0.01) {
                  class_243 class_243xx = class_243x.method_1031(0.0, this.f * 0.55, 0.0);
                  class_243 class_243xxx = this.c.method_1031(0.0, this.f * 0.55, 0.0);
                  double d2 = Math.min(0.3, class_243xx.method_1022(class_243xxx) * 0.12);

                  for (int j = 0; j <= 24; j++) {
                     double d3 = j / 24.0;
                     double VoidPredicate3 = Math.pow(0.5 + 0.5 * Math.cos((d3 * 2.5 - d0 * 1.6) * 3.141592653589793 * 2.0), 6.0);
                     double Obf_37bd83b7 = RDoubleOps.RDoubleOps(d3 / 0.12) * RDoubleOps.RDoubleOps((1.0 - d3) / 0.12);
                     this.j
                        .bAsVoid(
                           class_243xx.method_35590(class_243xxx, d3).method_1031(0.0, Math.sin(3.141592653589793 * d3) * d2, 0.0),
                           0.03 * (1.0 + 0.7 * VoidPredicate3) * (0.35 + 0.65 * Obf_37bd83b7),
                           Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(this.m, this.i, d3), this.Ww * (0.3 + 0.7 * VoidPredicate3))
                        );
                  }

                  this.j.aAsVoid(arg2.field_63078);
               }

               this.WC = true;
            }
         } else {
            this.clear();
         }
      }
   }

   @Override
   public void render(EffectGeometryRenderer arg1, boolean arg2) {
      if (this.isEnabled() && true && this.WC && (!arg2 || this.r)) {
         long i = Obf_258fd3b6.RAsLong();
         double d0 = JDoubleOps.RDoubleOps();
         if (this.c != null) {
            double PDoubleOps = 0.65 + 0.35 * this.k;
            class_238 class_238 = new class_238(
                  this.c.field_1352 - this.T,
                  this.c.field_1351,
                  this.c.field_1350 - this.I,
                  this.c.field_1352 + this.T,
                  this.c.field_1351 + this.f,
                  this.c.field_1350 + this.I
               )
               .method_1014(0.03);
            if (this.WO != null) {
               arg1.TextStyleHelper(this.WO, CosmeticSubmissionHandler.Type_n.HOLOGRAM, Obf_fb0f88b2.xAsInt(this.m, this.i, 0.4), 0.55 * this.Ww * (arg2 ? 0.5 : 1.0));
            }

            arg1.blend(ParticleEmitterConfig.Type_g.ADDITIVE);
            if (!this.H.pAsBoolean("Fill")) {
               this.yAsVoid(arg1, class_238, d0, PDoubleOps);
            }

            if (!this.H.pAsBoolean("Wireframe")) {
               this.wAsVoid(arg1, class_238, d0, PDoubleOps);
            }

            this.zAsVoid(arg1, class_238, d0, PDoubleOps);
            this.ZAsVoid(arg1, class_238, d0, PDoubleOps, arg2);
            if (this.j.PAsInt() > 1) {
               arg1.hAsVoid(this.j, true);
            }

            arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
            if (!arg2 && !this.H.pAsBoolean("Wireframe")) {
               this.fAsVoid(arg1, class_238, PDoubleOps);
            }
         }

         if (this.t >= 0.0) {
            arg1.blend(ParticleEmitterConfig.Type_g.ADDITIVE);
            this.kAsVoid(arg1, this.t);
            arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
         }

         Obf_258fd3b6.aAsVoid("Backtrack ESP", i);
      }
   }

   private static class_243 DAsVec3d(class_238 arg0, int arg1) {
      return new class_243(
         (arg1 & 1) == 0 ? arg0.field_1323 : arg0.field_1320,
         (arg1 & 2) == 0 ? arg0.field_1322 : arg0.field_1325,
         (arg1 & 4) == 0 ? arg0.field_1321 : arg0.field_1324
      );
   }

   private void yAsVoid(EffectGeometryRenderer arg1, class_238 arg2, double arg3, double arg5) {
      class_243 class_243 = arg2.method_1005();

      for (int[] aint : G) {
         class_243 class_243x = DAsVec3d(arg2, aint[0]);
         class_243 class_243xx = DAsVec3d(arg2, aint[1]);

         for (int i = 0; i < 6; i++) {
            class_243 class_243xxx = class_243x.method_35590(class_243xx, i / 6.0);
            class_243 class_243xxxx = class_243x.method_35590(class_243xx, (i + 1) / 6.0);
            arg1.zAsVoid(
               class_243xxx.field_1352,
               class_243xxx.field_1351,
               class_243xxx.field_1350,
               class_243xxxx.field_1352,
               class_243xxxx.field_1351,
               class_243xxxx.field_1350,
               0.045,
               0.045,
               this.zAsInt(arg2, class_243, class_243xxx, arg3, arg5),
               this.zAsInt(arg2, class_243, class_243xxxx, arg3, arg5)
            );
         }
      }
   }

   private int zAsInt(class_238 arg1, class_243 arg2, class_243 arg3, double arg4, double arg6) {
      double d0 = Math.clamp((arg3.field_1351 - arg1.field_1322) / Math.max(1.0E-6, arg1.method_17940()), 0.0, 1.0);
      double PDoubleOps = Math.atan2(arg3.field_1350 - arg2.field_1350, arg3.field_1352 - arg2.field_1352);
      double d2 = Math.pow(0.5 + 0.5 * Math.cos(PDoubleOps * 2.0 + d0 * 4.0 - arg4 * 3.2), 10.0);
      int i = Obf_fb0f88b2.xAsInt(this.m, this.i, d0);
      return Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(i, i | 16777215, d2 * 0.6), arg6 * (0.6 + 0.4 * d2));
   }

   private void wAsVoid(EffectGeometryRenderer arg1, class_238 arg2, double arg3, double arg5) {
      double d0 = arg3 * 1.6;
      double PDoubleOps = 0.5 - 0.5 * Math.cos(d0);
      double d2 = Math.sin(d0);

      for (int i = 0; i < 3; i++) {
         double d3 = Math.clamp(PDoubleOps - Math.signum(d2) * i * 0.07, 0.0, 1.0);
         double VoidPredicate3 = i == 0 ? 0.85 : 0.4 / i * Math.abs(d2);
         int j = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(this.m, this.i, d3), VoidPredicate3 * arg5);
         double Obf_37bd83b7 = arg2.field_1322 + arg2.method_17940() * d3;
         double d6 = i == 0 ? 0.04 : 0.025;
         arg1.zAsVoid(arg2.field_1323, Obf_37bd83b7, arg2.field_1321, arg2.field_1320, Obf_37bd83b7, arg2.field_1321, d6, d6, j, j);
         arg1.zAsVoid(arg2.field_1320, Obf_37bd83b7, arg2.field_1321, arg2.field_1320, Obf_37bd83b7, arg2.field_1324, d6, d6, j, j);
         arg1.zAsVoid(arg2.field_1320, Obf_37bd83b7, arg2.field_1324, arg2.field_1323, Obf_37bd83b7, arg2.field_1324, d6, d6, j, j);
         arg1.zAsVoid(arg2.field_1323, Obf_37bd83b7, arg2.field_1324, arg2.field_1323, Obf_37bd83b7, arg2.field_1321, d6, d6, j, j);
      }
   }

   private void zAsVoid(EffectGeometryRenderer arg1, class_238 arg2, double arg3, double arg5) {
      class_243 class_243 = arg2.method_1005();
      double d0 = Math.max(arg2.method_17939(), arg2.method_17941()) * 0.75;
      double PDoubleOps = arg2.field_1322 + 0.02;
      double d2 = arg3 / 1.3 - Math.floor(arg3 / 1.3);
      arg1.bAsVoid(class_243.field_1352, PDoubleOps, class_243.field_1350, d0 * (1.0 + 0.04 * Math.sin(arg3 * 3.0)), 0.14, Obf_fb0f88b2.pAsInt(this.i, 0.7 * arg5));
      arg1.bAsVoid(class_243.field_1352, PDoubleOps, class_243.field_1350, d0 * (1.0 + d2 * 1.1), 0.1, Obf_fb0f88b2.pAsInt(this.m, 0.5 * arg5 * (1.0 - d2) * (1.0 - d2)));
   }

   private void ZAsVoid(EffectGeometryRenderer arg1, class_238 arg2, double arg3, double arg5, boolean arg7) {
      for (int i = 0; i < 8; i++) {
         class_243 class_243 = DAsVec3d(arg2, i);
         double d0 = 0.5 + 0.5 * Math.sin(arg3 * 4.5 + i * 1.9);
         int j = Obf_fb0f88b2.xAsInt((i & 2) == 0 ? this.m : this.i, -1, 0.45);
         arg1.cAsVoid(
            class_243.field_1352,
            class_243.field_1351,
            class_243.field_1350,
            arg7 ? 0.22 : 0.16,
            0.0,
            Obf_fb0f88b2.pAsInt(j, (arg7 ? 0.35 : 0.2) * arg5),
            ParticleEmitterEngine.Type_a.Glow,
            0.0,
            0.0,
            0.0
         );
         if (!arg7) {
            arg1.QuaternionDoubleMath(
               class_243.field_1352, class_243.field_1351, class_243.field_1350, 0.05 + 0.035 * d0, arg3 * 0.8 + i, Obf_fb0f88b2.pAsInt(j, arg5 * (0.55 + 0.45 * d0))
            );
         }
      }
   }

   private void fAsVoid(EffectGeometryRenderer arg1, class_238 arg2, double arg3) {
      double d0 = this.H.pAsBoolean("Fill") ? 1.8 : 1.0;
      int i = Obf_fb0f88b2.pAsInt(this.m, 0.16 * d0 * arg3);
      int j = Obf_fb0f88b2.pAsInt(this.i, 0.035 * d0 * arg3);
      double[][] adouble = new double[][]{
         {arg2.field_1323, arg2.field_1321, arg2.field_1320, arg2.field_1321},
         {arg2.field_1320, arg2.field_1321, arg2.field_1320, arg2.field_1324},
         {arg2.field_1320, arg2.field_1324, arg2.field_1323, arg2.field_1324},
         {arg2.field_1323, arg2.field_1324, arg2.field_1323, arg2.field_1321}
      };

      for (double[] adouble1 : adouble) {
         arg1.vertex(adouble1[0], arg2.field_1322, adouble1[1], i);
         arg1.vertex(adouble1[2], arg2.field_1322, adouble1[3], i);
         arg1.vertex(adouble1[2], arg2.field_1325, adouble1[3], j);
         arg1.vertex(adouble1[0], arg2.field_1325, adouble1[1], j);
      }

      arg1.vertex(arg2.field_1323, arg2.field_1325, arg2.field_1321, j);
      arg1.vertex(arg2.field_1320, arg2.field_1325, arg2.field_1321, j);
      arg1.vertex(arg2.field_1320, arg2.field_1325, arg2.field_1324, j);
      arg1.vertex(arg2.field_1323, arg2.field_1325, arg2.field_1324, j);
   }

   private void kAsVoid(EffectGeometryRenderer arg1, double arg2) {
      double d0 = 1.0 - Math.pow(1.0 - arg2, 3.0);
      double PDoubleOps = Math.pow(1.0 - arg2, 1.5);
      class_243 class_243 = this.W6;
      double d2 = this.W9 * 1.5 * (1.0 + d0 * 2.2);
      double d3 = class_243.field_1351 + 0.03;
      arg1.bAsVoid(class_243.field_1352, d3, class_243.field_1350, d2, 0.05 + 0.22 * (1.0 - arg2), Obf_fb0f88b2.pAsInt(this.m, 0.9 * PDoubleOps));
      arg1.bAsVoid(class_243.field_1352, d3, class_243.field_1350, d2 * 0.7, 0.12, Obf_fb0f88b2.pAsInt(this.i, 0.6 * PDoubleOps));
      class_238 class_238 = new class_238(
            class_243.field_1352 - this.W9,
            class_243.field_1351,
            class_243.field_1350 - this.W9,
            class_243.field_1352 + this.W9,
            class_243.field_1351 + this.W_,
            class_243.field_1350 + this.W9
         )
         .method_1014(0.35 * d0);
      int i = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(this.m, this.i, 0.5), PDoubleOps * PDoubleOps);

      for (int[] aint : G) {
         class_243 class_243x = DAsVec3d(class_238, aint[0]);
         class_243 class_243xx = DAsVec3d(class_238, aint[1]);
         arg1.zAsVoid(
            class_243x.field_1352,
            class_243x.field_1351,
            class_243x.field_1350,
            class_243xx.field_1352,
            class_243xx.field_1351,
            class_243xx.field_1350,
            0.05,
            0.05,
            i,
            i
         );
      }

      int j = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(this.i, -1, 0.5), PDoubleOps);

      for (int k = 0; k < 12; k++) {
         double Obf_37bd83b7 = k * 3.141592653589793 / 6.0 + arg2;
         double d6 = Math.cos(Obf_37bd83b7);
         double VoidPredicate3 = Math.sin(Obf_37bd83b7);
         arg1.cAsVoid(
            class_243.field_1352 + d6 * d2,
            d3 + 0.1 + k % 2 * d0 * 0.4,
            class_243.field_1350 + VoidPredicate3 * d2,
            0.02 + 0.06 * (1.0 - arg2),
            Obf_37bd83b7,
            j,
            ParticleEmitterEngine.Type_a.Spark,
            d6,
            0.0,
            VoidPredicate3
         );
      }
   }

   private void xAsVoid() {
      if (this.isRuntimeActive() && this.isInGame() && this.C != null && !this.H.pAsBoolean("None")) {
         int i = SharedRenderEffects.RAsBoolean() && SharedRenderEffects.ZAsBoolean(this.effectName()) ? 1 : 0;
         class_238 class_238 = i != 0 && this.c != null && this.F == this.C.method_5628()
            ? new class_238(
               this.c.field_1352 - this.T,
               this.c.field_1351,
               this.c.field_1350 - this.I,
               this.c.field_1352 + this.T,
               this.c.field_1351 + this.f,
               this.c.field_1350 + this.I
            )
            : this.TAsBox();
         if (class_238 != null) {
            int j = this.WX.getValue() & 16777215;
            if (i == 0) {
               int k = this.H.pAsBoolean("Fill") ? 0 : -520093696 | j;
               int l = this.H.pAsBoolean("Wireframe") ? 0 : 754974720 | j;
               class_12180.method_75541(class_238, class_12179.method_75537(k, 1.0F, l)).method_75533();
            } else if (this.W7.getValue()) {
               int i1 = this.H.pAsBoolean("Fill") ? 0 : 1174405120 | j;
               int j1 = this.H.pAsBoolean("Fill") ? 503316480 | j : 0;
               class_12180.method_75541(class_238, class_12179.method_75537(i1, 1.0F, j1)).method_75533();
            }
         }
      }
   }
}

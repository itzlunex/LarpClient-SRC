package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerInteractionManagerAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.MinecraftClientAccessor;
import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.dq;
import lol.lunexsolutions.p5;
import lol.lunexsolutions.pg;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2263;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3612;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class AutoDrain extends Module {
   public static final long w = 120000L;
   public static final int V = 2;
   public static final long z = 60000L;
   private static final double W = 0.4;
   private static final int q = 512;
   private static final Map<class_2338, Long> U = new HashMap<>();
   private final NumberSetting h = this.addSetting(new NumberSetting("Range", "Furthest water to scoop, capped by your reach", 4.5, 2.0, 6.0, 0.5));
   private final NumberSetting x = this.addSetting(new NumberSetting("Delay", "Ticks to wait between scoops", 2.0, 0.0, 20.0, 1.0));
   private final BooleanSetting d = this.addSetting(
      new BooleanSetting("Waterlogged", "Also drain water inside stairs, slabs and other waterlogged blocks", false)
   );
   private final BooleanSetting e = this.addSetting(new BooleanSetting("Ignore My Water", "Leave water you emptied yourself in the last two minutes", true));
   private final pg f = new pg(this);
   private final Map<class_2338, int[]> Z = new HashMap<>();
   private final Map<class_2338, Long> r = new HashMap<>();
   private class_746 l;
   private class_638 D;
   private class_2338 Y;
   private class_243 I;
   private boolean t;
   private float L;
   private float k;
   private int F;
   private int S;
   private String b = "Ready";

   public AutoDrain() {
      super("Auto Drain", "Scoop up nearby still water with empty buckets", Category.PLAYER, -1);
   }

   public static int GAsInt(double arg0, int arg2, double arg3, int arg5) {
      int i = Double.compare(arg3, arg0);
      return i != 0 ? i : Integer.compare(arg5, arg2);
   }

   public static boolean CAsBoolean(int arg0, boolean arg1) {
      return arg0 == 1 || arg1;
   }

   public static boolean aAsBoolean(int arg0) {
      return arg0 >= 2;
   }

   public static void QAsVoid(class_1657 arg0, class_1268 arg1) {
      if (RecoveredRuntimeOperations.m2(484) == 855440126) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (arg0 == class_310.field_1724 && class_310.field_1687 != null && arg0.method_5998(arg1).method_31574(class_1802.field_8705)) {
            class_243 class_243 = arg0.method_33571();
            class_243 class_243x = class_243.method_1019(arg0.method_5720().method_1021(arg0.method_55754()));
            class_3965 class_3965 = class_310.field_1687
               .method_17742(new class_3959(class_243, class_243x, class_3960.field_17559, class_242.field_1348, arg0));
            if (class_3965.method_17783() == class_240.field_1332) {
               long i = System.currentTimeMillis();
               if (U.size() >= 512) {
                  U.clear();
               }

               U.put(class_3965.method_17777().method_10062(), i);
               U.put(class_3965.method_17777().method_10093(class_3965.method_17780()).method_10062(), i);
            }
         }
      }
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.k.VANILLA_INPUT, lol.lunexsolutions.module.k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? this.b : "";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(485) != 28907894) {
         throw new AuthorizationChangedException();
      } else {
         this.mAsVoid();
         this.l = mc.field_1724;
         this.D = mc.field_1687;
         this.b = "Ready";
         ClientLog.GAsVoid(
            "AutoDrain",
            "Enabled; range {}, delay {} ticks, waterlogged={}, ignore own={}",
            this.h.getValue(),
            this.x.getValue().intValue(),
            this.d.getValue(),
            this.e.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      if (this.t && this.l != null && this.l == getMc().field_1724) {
         this.f.vAsVoid(mc, true);
         this.l.method_36456(this.L);
         this.l.method_36457(this.k);
      }

      this.mAsVoid();
      this.l = null;
      this.D = null;
   }

   private void mAsVoid() {
      b_.KAsVoid(this);
      this.t = false;
      this.Y = null;
      this.I = null;
      this.F = 0;
      this.S = 0;
      this.Z.clear();
      this.r.clear();
   }

   private boolean uAsBoolean() {
      p5.Type_u p5$type_u = p5.NAsP5_Type_u();
      return !b_.jAsBoolean() || mc.field_1755 != null || p5$type_u != p5.Type_u.NONE;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(486) == 2002227799) {
         if (this.l != mc.field_1724 || this.D != mc.field_1687) {
            this.f.vAsVoid(getMc(), false);
            this.mAsVoid();
            U.clear();
            this.l = mc.field_1724;
            this.D = mc.field_1687;
         }

         if (this.l != null && this.D != null) {
            if (this.uAsBoolean()) {
               if (this.t) {
                  this.b = "Paused";
               }
            } else {
               this.BAsVoid(System.currentTimeMillis());
               if (this.F > 0) {
                  this.F = RecoveredRuntimeOperations.m4(this.F, 1, 1070890658);
               } else {
                  int i = BlockPlacementController.qAsInt(class_1802.field_8550, true);
                  if (RecoveredRuntimeOperations.m4(i, -1, 506250388) == 0) {
                     this.DAsVoid("No empty buckets");
                  } else {
                     class_1799 class_1799 = RecoveredRuntimeOperations.m4(i, -2, 1080851676) == 0
                        ? this.l.method_6079()
                        : this.l.method_31548().method_5438(i);
                     if (!CAsBoolean(class_1799.method_7947(), RecoveredRuntimeOperations.m4(this.l.method_31548().method_7376(), -1, 41182845) == 0)) {
                        this.DAsVoid("Inventory full");
                     } else if (!this.bAsBoolean()) {
                        this.DAsVoid(this.S > 0 ? "Drained " + this.S : "No water in reach");
                     } else {
                        if (!this.t) {
                           this.t = true;
                           this.S = 0;
                           this.L = this.l.method_36454();
                           this.k = this.l.method_36455();
                           ClientLog.XAsVoid("AutoDrain", "Run started at {}", this.Y);
                        }

                        this.b = "Draining";
                        float[] afloat = dq.QAsFloatArray(this.l.method_33571(), this.I);
                        dq.RAsVoid(this, dq.Type_s.AUTODRAIN, afloat[0], afloat[1], 1.0);
                        b_.UAsVoid(this, this::bAsVoid, this::WAsBoolean);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean bAsBoolean() {
      double d0 = Math.min(this.h.getValue(), this.l.method_55754());
      class_243 class_243 = this.l.method_33571();
      int i = (int)Math.ceil(d0);
      class_2338 class_2338 = net.minecraft.class_2338.method_49638(class_243);
      long j = System.currentTimeMillis();
      class_2338 class_2338x = null;
      class_243 class_243x = null;
      double d1 = 0.0;

      for (class_2338 class_2338xx : class_2338.method_10097(class_2338.method_10069(-i, -i, -i), class_2338.method_10069(i, i, i))) {
         if (this.jAsBoolean(class_2338xx, j)) {
            class_243 class_243xx = class_243.method_24955(class_2338xx).method_1031(0.0, 0.4, 0.0);
            double d2 = class_243.method_1022(class_243xx);
            if (!(d2 > d0)
               && (class_2338x == null || GAsInt(d2, class_2338xx.method_10264(), d1, class_2338x.method_10264()) < 0)
               && this.GAsBoolean(class_2338xx, class_243, class_243xx.method_1020(class_243), d0)) {
               class_2338x = class_2338xx.method_10062();
               class_243x = class_243xx;
               d1 = d2;
            }
         }
      }

      this.Y = class_2338x;
      this.I = class_243x;
      return class_2338x != null;
   }

   private boolean jAsBoolean(class_2338 arg1, long arg2) {
      if (!this.D.method_8316(arg1).method_33659(class_3612.field_15910)) {
         return false;
      } else {
         class_2680 class_2680 = this.D.method_8320(arg1);
         if (!(class_2680.method_26204() instanceof class_2263)) {
            return false;
         } else if (!(class_2680.method_26204() instanceof class_2404) && !this.d.getValue()) {
            return false;
         } else if (this.l.method_5829().method_994(new class_238(arg1))) {
            return false;
         } else {
            if (this.e.getValue()) {
               Long olong = U.get(arg1);
               if (olong != null && arg2 - olong < 120000L) {
                  return false;
               }
            }

            int[] aint = this.Z.get(arg1);
            return aint == null || !aAsBoolean(aint[0]);
         }
      }
   }

   private boolean GAsBoolean(class_2338 arg1, class_243 arg2, class_243 arg3, double arg4) {
      class_243 class_243 = arg2.method_1019(arg3.method_1029().method_1021(arg4));
      class_3965 class_3965 = this.D.method_17742(new class_3959(arg2, class_243, class_3960.field_17559, class_242.field_1345, this.l));
      return class_3965.method_17783() == class_240.field_1332 && class_3965.method_17777().equals(arg1);
   }

   private boolean WAsBoolean() {
      if (this.t && this.Y != null && !this.l.method_6115() && this.RAsBoolean()) {
         if (!this.D.method_8316(this.Y).method_33659(class_3612.field_15910)) {
            return false;
         } else {
            double d0 = Math.min(this.h.getValue(), this.l.method_55754());
            return this.GAsBoolean(this.Y, this.l.method_33571(), this.l.method_5720(), d0);
         }
      } else {
         return false;
      }
   }

   private boolean RAsBoolean() {
      int i = BlockPlacementController.qAsInt(class_1802.field_8550, true);
      return i == -2 || i >= 0 && (i == this.l.method_31548().method_67532() || pg.yAsBoolean(this));
   }

   private class_1268 oAsHand() {
      int i = BlockPlacementController.qAsInt(class_1802.field_8550, true);
      if (i == -2) {
         return class_1268.field_5810;
      } else if (i < 0) {
         return null;
      } else {
         return i != this.l.method_31548().method_67532() && !this.f.uAsBoolean(this.l, i) ? null : net.minecraft.class_1268.field_5808;
      }
   }

   private void bAsVoid() {
      if (this.WAsBoolean()) {
         class_1268 class_1268 = this.oAsHand();
         if (class_1268 != null) {
            class_2338 class_2338 = this.Y;
            boolean flag = mc.field_1761.method_2919(this.l, class_1268).method_23665();
            this.F = this.x.getValue().intValue();
            if (!flag) {
               this.b = "Scoop rejected";
               ClientLog.XAsVoid("AutoDrain", "Scoop at {} rejected locally", class_2338);
            } else {
               this.l.method_6104(class_1268);
               ((MinecraftClientAccessor)mc).lunexUseDelay(4);
               long i = System.currentTimeMillis();
               int[] aint = this.Z.computeIfAbsent(class_2338, arg0 -> new int[1]);
               aint[0]++;
               this.r.put(class_2338, i);
               this.S++;
               if (aAsBoolean(aint[0])) {
                  ClientLog.XAsVoid("AutoDrain", "{} refills; skipped for {} s", class_2338, 60L);
               }

               ClientLog.XAsVoid("AutoDrain", "Scooped {} ({} this run)", class_2338, this.S);
            }
         }
      }
   }

   private void DAsVoid(String arg1) {
      this.b = arg1;
      if (this.t) {
         int i = this.l.method_31548().method_67532();
         this.f.vAsVoid(mc, true);
         if (mc.field_1761 != null && i != this.l.method_31548().method_67532()) {
            ((ClientPlayerInteractionManagerAccessor)mc.field_1761).lunexSyncCarriedItem();
         }

         dq.RAsVoid(this, dq.Type_s.AUTODRAIN, this.L, this.k, 1.0);
         ClientLog.XAsVoid("AutoDrain", "Run ended after {} scoops: {}", this.S, arg1);
         this.t = false;
         this.Y = null;
         this.I = null;
      }
   }

   private void BAsVoid(long arg1) {
      U.values().removeIf(arg2 -> arg1 - arg2 >= 120000L);
      this.r.entrySet().removeIf(arg3 -> {
         int i = arg1 - arg3.getValue() >= 60000L ? 1 : 0;
         if (i != 0) {
            this.Z.remove(arg3.getKey());
         }

         return i != 0;
      });
      if (this.Z.size() > 512) {
         this.Z.clear();
         this.r.clear();
      }
   }
}

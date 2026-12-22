package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerInteractionManagerAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.MinecraftClientAccessor;
import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.PearlCatchAttempt;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.Obf_aad924ac;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.Pg;
import lol.lunexsolutions.Type_qQi;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_10130;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1684;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class AutoPearlCatch extends Module {
   private static final int R = 20;
   private static final int o = 20;
   private static final int n = 20;
   private static final int A = 3;
   private static final int f = 4;
   private static final double I = 0.6;
   private static final double h = 5.0;
   private static final double y = 0.05;
   private static AutoPearlCatch V;
   private final KeybindSetting x = this.addSetting(
      new KeybindSetting("Catch Bind", "Press for one pearl catch; pressing again while it throws cancels it. Separate from the module toggle", -1)
   );
   private final ModeSetting m = this.addSetting(
      new ModeSetting("Direction", "Up throws straight up for height; Look throws where you aim for distance", "Up", "Up", "Look")
   );
   private final ModeSetting d = this.addSetting(
      new ModeSetting(
         "Timing",
         "Instant throws both in one tick for a catch a few blocks out; Solved aims the wind charge a tick or more later for a farther catch; Fixed Delay throws it along the same look after Delay",
         "Instant",
         "Instant",
         "Solved",
         "Fixed Delay"
      )
   );
   private final NumberSetting u = this.addSetting(
      new NumberSetting("Delay", "Ticks from the pearl to the wind charge; same-look catches work near straight up", 2.0, 1.0, 10.0, 1.0)
   );
   private final NumberSetting W = this.addSetting(
      new NumberSetting("Turn Speed", "Maximum player turn in degrees per tick; your camera stays on your look. 180 turns AtEStateHelper once", 90.0, 10.0, 180.0, 5.0)
   );
   private final BooleanSetting D = this.addSetting(new BooleanSetting("Swap Back", "Return to your previous hotbar slot after each throw", true));
   private final Pg Z = new Pg(this);
   private final PearlCatchAttempt s = new PearlCatchAttempt();
   private final Set<Integer> a = new HashSet<>();
   private final List<AutoPearlCatch.Type_g> O = new ArrayList<>();
   private class_746 H;
   private class_638 t;
   private long j;
   private long i = -9223372036854775808L;
   private long z = -1L;
   private float[] X;
   private float S;
   private float r;
   private List<Obf_aad924ac.Type_d> T;
   private class_243 p;
   private class_243 g = class_243.field_1353;
   private class_243 N;
   private class_243 B = class_243.field_1353;
   private class_243 C = class_243.field_1353;
   private class_243 G = class_243.field_1353;
   private class_243 e = class_243.field_1353;
   private float E;
   private float c;
   private class_1684 L;
   private Obf_aad924ac.Type_v l;
   private Obf_aad924ac.Type_v Q;
   private String b = "Set a Catch Bind";

   public AutoPearlCatch() {
      super("Auto Pearl Catch", "Throw a pearl, then a wind charge it hits in flight, to teleport mid-air", Category.MOVEMENT, -1);
      V = this;
      this.u.visibleWhen(this::zAsBoolean);
      this.m.onChanged(arg1 -> this.DAsVoid("Direction changed"));
      this.d.onChanged(arg1 -> this.DAsVoid("Timing changed"));
      this.x.onChanged(arg1 -> this.DAsVoid("Bind changed"));
   }

   public static AutoPearlCatch cAsAutoPearlCatch() {
      return V;
   }

   public List<Setting<?>> LAsList() {
      return List.of(this.x, this.m, this.d, this.u);
   }

   public List<Setting<?>> zAsList() {
      return List.of(this.W, this.D);
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT, k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isEnabled() ? this.b : "";
   }

   public boolean NAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive() && this.H != null && this.H == Lunexheadles.field_1724 && this.t == Lunexheadles.field_1687 && (this.s.kAsBoolean() || this.j == this.i)
         : false;
   }

   public static void JDoubleOps(int arg0) {
      if (V != null && FontPreset.isEnabled() && true) {
         AutoPearlCatch autopearlcatch = V;
         if (autopearlcatch != null && autopearlcatch.isRuntimeActive() && arg0 > 0 && arg0 == autopearlcatch.x.getValue() && !autopearlcatch.s.xAsBoolean()) {
            autopearlcatch.DAsVoid("Cancelled with Catch Bind");
         }
      }
   }

   @Override
   public void onTick() {
      if (true) {
         if (!this.isInGame()) {
            this.DAsVoid("Waiting for a world");
            this.O.clear();
         } else {
            if (this.H != Lunexheadles.field_1724 || this.t != Lunexheadles.field_1687) {
               float[] afloat = ((this.s.kAsBoolean()) != 0 ? 1 : 0) == 0 && this.j != this.i ? null : this.X;
               this.DAsVoid("World changed");
               this.O.clear();
               this.H = Lunexheadles.field_1724;
               this.t = Lunexheadles.field_1687;
               this.p = null;
               if (afloat != null) {
                  this.H.method_36456(afloat[0]);
                  this.H.method_36457(afloat[1]);
                  this.H.field_5982 = afloat[0];
                  this.H.field_6004 = afloat[1];
                  ClientLog.GenericVoidOps(
                     "PearlCatch", "World changed during a catch; your look (yaw {} pitch {}) restored", sAsString(afloat[0]), sAsString(afloat[1])
                  );
               }
            }

            this.j++;
            if (AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.PEARLCATCH) {
               this.X = AuraCombatState.sAsFloatArray(AuraCombatState.JAsFloat(), AuraCombatState.mAsFloat(), Lunexheadles.field_1690.method_31044().method_31035());
            }

            class_243 class_243 = this.H.method_73189();
            double d0;
            this.g = this.p != null
                  && (((d0 = class_243.method_1025(this.p) - 16.0) == 0.0 ? 0 : (d0 < 0.0 ? -1 : 1)) <= 0 ? 1 : 0) != 0
               ? class_243.method_1020(this.p)
               : class_243.field_1353;
            this.p = class_243;
            this.NAsVoid();
            byte AuraEffectDispatcher = (byte)(this.s.HAsBoolean() ? 1 : 0);
            PearlCatchAttempt.Type_w pearlcatchattempt$type_w = this.s.jAsWc_Type_w();
            if (pearlcatchattempt$type_w == PearlCatchAttempt.Type_w.IDLE) {
               if (!((AuraEffectDispatcher) ? 1 : 0) == 0 && ((this.s.lAsBoolean()) != 0 ? 1 : 0) == 0) {
                  this.S = this.r = 0.0F;
                  this.s.vAsVoid(this.j);
               }

               if (this.s.lAsBoolean()) {
                  this.PlayerActionHandler();
               }
            } else {
               String s = this.hAsString();
               if (s != null) {
                  this.DAsVoid(s);
               } else if (this.s.CAsBoolean(this.j)) {
                  this.DAsVoid(
                     pearlcatchattempt$type_w == PearlCatchAttempt.Type_w.PEARL
                        ? "The view did not reach the throw angle in time"
                        : (this.zAsBoolean() ? "The wind charge could not be thrown on its tick" : "No reliable catch before the pearl came down")
                  );
               } else if (pearlcatchattempt$type_w == PearlCatchAttempt.Type_w.PEARL) {
                  this.zAsVoid();
               } else {
                  this.oAsVoid();
               }
            }
         }
      }
   }

   private void PlayerActionHandler() {
      String s = this.hAsString();
      if (s == null) {
         s = this.NAsString();
      }

      if (s != null) {
         this.s.nAsVoid();
         this.dAsVoid(s);
      } else {
         int i = this.nAsInt();
         if (i > 0) {
            if (i <= 30 && !this.s.uAsBoolean(this.j)) {
               this.b = String.format(Locale.ROOT, "Catch in %.2f s (cooldown)", i / 20.0);
            } else {
               this.s.nAsVoid();
               this.dAsVoid(String.format(Locale.ROOT, "Ender pearl or wind charge is cooling down (%.1f s left)", i / 20.0));
            }
         } else {
            this.s.nAsVoid();
            this.LAsVoid();
         }
      }
   }

   private int nAsInt() {
      float f = this.mAsFloat(class_1802.field_8634);
      float f1 = this.mAsFloat(class_1802.field_49098);
      int i = Math.max(mAsInt(f, this.S, class_1802.field_8634), mAsInt(f1, this.r, class_1802.field_49098));
      this.S = f;
      this.r = f1;
      return i;
   }

   private float mAsFloat(class_1792 arg1) {
      int i = BlockPlacementController.qAsInt(arg1, true);
      if (i == -1) {
         return 0.0F;
      } else {
         class_1799 class_1799 = i == -2 ? this.H.method_6079() : this.H.method_31548().method_5438(i);
         return this.H.method_7357().method_7905(class_1799, 0.0F);
      }
   }

   private static int mAsInt(float arg0, float arg1, class_1792 arg2) {
      if (arg0 <= 0.0F) {
         return 0;
      } else {
         float f = arg1 - arg0;
         if (f > 0.0F) {
            return (int)Math.ceil(arg0 / f);
         } else {
            class_10130 class_10130 = (class_10130)new class_1799(arg2).method_58694(class_9334.field_53966);
            return (int)Math.ceil(arg0 * (class_10130 == null ? 20 : class_10130.method_62860()));
         }
      }
   }

   private void LAsVoid() {
      String s = this.hAsString();
      if (s == null) {
         s = this.NAsString();
      }

      if (s != null) {
         this.dAsVoid(s);
      } else {
         float[] afloat = this.BAsFloatArray();
         float f = afloat[0];
         float f1 = afloat[1];
         float f2 = this.MAsBoolean() ? -90.0F : f1;
         class_243 class_243 = this.H.method_33571();
         Obf_aad924ac.Type_v Obf_aad924ac$type_v;
         if (this.qAsBoolean()) {
            Obf_aad924ac.Type_y Obf_aad924ac$type_y = Obf_aad924ac.iAsOi_Type_y(class_243, f, f2, this.UAsVec3d(), this.zAsOi_Type_q(), 0.6);
            if (Obf_aad924ac$type_y == null) {
               this.dAsVoid(this.MAsBoolean() ? "No instant catch: clear the space above you" : "No instant catch along this look; clear the space ahead");
               return;
            }

            f2 = Obf_aad924ac$type_y.pitch();
            Obf_aad924ac$type_v = Obf_aad924ac$type_y.plan();
         } else {
            class_243 class_243x = Obf_aad924ac.uAsVec3d(f, f2);
            Obf_aad924ac$type_v = this.zAsBoolean()
               ? Obf_aad924ac.uAsOi_Type_v(
                  this.VAsList(class_243, class_243x, this.UAsVec3d(), this.u.getValue().intValue()),
                  class_243,
                  this.UAsVec3d(),
                  class_243x,
                  this.zAsOi_Type_q()
               )
               : this.FAsOi_Type_v(class_243, class_243x, this.UAsVec3d());
            if (Obf_aad924ac$type_v == null || Obf_aad924ac$type_v.reliability() < 0.6) {
               this.dAsVoid(this.rAsString(Obf_aad924ac$type_v));
               return;
            }
         }

         this.E = f;
         this.c = f2;
         this.l = Obf_aad924ac$type_v;
         this.a.clear();

         for (class_1297 class_1297 : Lunexheadles.field_1687.method_18112()) {
            if (class_1297 instanceof class_1684 class_1684 && class_1684.method_24921() == this.H) {
               this.a.add(class_1684.method_5628());
            }
         }

         this.s.vAsVoid(this.j, 20);
         this.b = this.rAsBoolean(f, f2) ? "Throwing" : "Turning to throw";
         ClientLog.GenericVoidOps(
            "PearlCatch",
            "Catch started; direction={}, timing={}, pitch {}{}, forecast catch on step {} AtEStateHelper {} ({}/{} samples)",
            this.m.getValue(),
            this.d.getValue(),
            sAsString(f2),
            !this.MAsBoolean() && f2 < f1 - 0.5F ? " raised from " + sAsString(f1) : "",
            Obf_aad924ac$type_v.nominal().tick(),
            kAsString(Obf_aad924ac$type_v.nominal().point()),
            Obf_aad924ac$type_v.score(),
            Obf_aad924ac$type_v.samples()
         );
         this.zAsVoid();
      }
   }

   private Obf_aad924ac.Type_v FAsOi_Type_v(class_243 arg1, class_243 arg2, class_243 arg3) {
      Obf_aad924ac.Type_v Obf_aad924ac$type_v = null;

      for (int i = 1; i <= 20; i++) {
         Obf_aad924ac.Type_v Obf_aad924ac$type_vx = Obf_aad924ac.SAsOi_Type_v(this.VAsList(arg1, arg2, arg3, i), arg1, arg3, this.zAsOi_Type_q());
         if (Obf_aad924ac$type_vx != null && Obf_aad924ac$type_vx.reliability() >= 0.6) {
            return Obf_aad924ac$type_vx;
         }

         if (Obf_aad924ac$type_vx != null && (Obf_aad924ac$type_v == null || Obf_aad924ac$type_vx.score() > Obf_aad924ac$type_v.score())) {
            Obf_aad924ac$type_v = Obf_aad924ac$type_vx;
         }
      }

      return Obf_aad924ac$type_v;
   }

   private List<Obf_aad924ac.Type_d> VAsList(class_243 arg1, class_243 arg2, class_243 arg3, int arg4) {
      return Obf_aad924ac.NAsList(arg1, arg2, arg3, arg4, this.zAsOi_Type_q());
   }

   private String rAsString(Obf_aad924ac.Type_v arg1) {
      if (this.zAsBoolean() && !this.MAsBoolean()) {
         return "Fixed Delay only catches near straight up; use Instant or Solved for Look";
      } else if (arg1 == null) {
         return this.MAsBoolean()
            ? "No catch: the pearl would come down first, so clear the space above you"
            : "No catch AtEStateHelper this angle; aim higher or use Instant";
      } else {
         return String.format(
            Locale.ROOT,
            "Only %d of %d samples catch here; %s",
            arg1.score(),
            arg1.samples(),
            this.zAsBoolean() ? "try another Delay or Instant" : (this.MAsBoolean() ? "clear the space above you" : "aim higher or use Instant")
         );
      }
   }

   private void zAsVoid() {
      if (b_.nAsBoolean(this)) {
         this.TextStyleHelper(this.E, this.c);
      }

      b_.UAsVoid(this, this.qAsBoolean() ? this::DAsVoid : this::hAsVoid, this::HAsBoolean);
   }

   private boolean HAsBoolean() {
      if (!this.isRuntimeActive()
         || this.s.jAsWc_Type_w() != PearlCatchAttempt.Type_w.PEARL
         || this.hAsString() != null
         || !this.rAsBoolean(this.E, this.c)
         || !this.xAsBoolean(class_1802.field_8634)
         || !this.xAsBoolean(class_1802.field_49098)
         || !this.eAsBoolean(class_1802.field_8634)
         || Aura.WAsBoolean()) {
         return false;
      } else if (!this.qAsBoolean()) {
         return true;
      } else if (!this.eAsBoolean(class_1802.field_49098)) {
         return false;
      } else {
         class_243 class_243 = this.H.method_33571();
         class_243 class_243x = Obf_aad924ac.uAsVec3d(this.H.method_36454(), this.H.method_36455());
         Obf_aad924ac.Type_v Obf_aad924ac$type_v = Obf_aad924ac.uAsOi_Type_v(
            Obf_aad924ac.jAsList(class_243, class_243x, this.UAsVec3d(), this.zAsOi_Type_q()), class_243, this.UAsVec3d(), class_243x, this.zAsOi_Type_q()
         );
         if (Obf_aad924ac$type_v != null && !(Obf_aad924ac$type_v.reliability() < 0.6)) {
            this.Q = Obf_aad924ac$type_v;
            return true;
         } else {
            return false;
         }
      }
   }

   private void DAsVoid() {
      Obf_aad924ac.Type_v Obf_aad924ac$type_v = this.Q;
      this.B = this.H.method_73189();
      boolean flag = false;
      byte AuraEffectDispatcher = 0;

      try {
         flag = this.gAsBoolean(class_1802.field_8634);
         if (flag) {
            AuraEffectDispatcher = (byte)(this.gAsBoolean(class_1802.field_49098) ? 1 : 0);
         }
      } finally {
         this.tAsVoid();
      }

      if (!flag) {
         this.DAsVoid("The pearl throw was rejected");
      } else if (AuraEffectDispatcher == 0) {
         this.DAsVoid("The wind charge was rejected after the pearl, so the pearl flies on");
      } else {
         this.l = Obf_aad924ac$type_v;
         this.i = this.j;
         this.s.jAsVoid(this.j, 1);
         this.s.vAsVoid();
         this.kAsVoid(Obf_aad924ac$type_v);
         this.b = "Pearl and wind charge thrown together";
         ClientLog.GenericVoidOps(
            "PearlCatch",
            "Instant pair thrown AtEStateHelper yaw {} pitch {} from {}; expected catch on step {} AtEStateHelper {} ({}/{} samples)",
            sAsString(this.H.method_36454()),
            sAsString(this.H.method_36455()),
            kAsString(this.H.method_33571()),
            Obf_aad924ac$type_v == null ? "?" : Obf_aad924ac$type_v.nominal().tick(),
            Obf_aad924ac$type_v == null ? "?" : kAsString(Obf_aad924ac$type_v.nominal().point()),
            Obf_aad924ac$type_v == null ? 0 : Obf_aad924ac$type_v.score(),
            Obf_aad924ac$type_v == null ? 0 : Obf_aad924ac$type_v.samples()
         );
      }
   }

   private void hAsVoid() {
      this.B = this.H.method_73189();
      class_243 class_243 = this.H.method_33571();
      class_243 class_243x = this.UAsVec3d();
      if (!this.fAsBoolean(class_1802.field_8634)) {
         this.DAsVoid("The pearl throw was rejected");
      } else {
         this.E = this.H.method_36454();
         this.c = this.H.method_36455();
         this.C = class_243;
         this.G = Obf_aad924ac.uAsVec3d(this.E, this.c);
         this.e = class_243x;
         this.s.jAsVoid(this.j, this.zAsBoolean() ? this.u.getValue().intValue() + 1 : 21);
         this.b = this.zAsBoolean() ? "Pearl thrown; wind charge in " + this.u.getValue().intValue() + " ticks" : "Pearl thrown; aiming the wind charge";
         ClientLog.GenericVoidOps("PearlCatch", "Pearl thrown AtEStateHelper yaw {} pitch {} from {}", sAsString(this.E), sAsString(this.c), kAsString(class_243));
      }
   }

   private void oAsVoid() {
      this.aAsVoid();
      if (this.L != null && this.L.method_31481()) {
         this.DAsVoid("The pearl came down before the wind charge");
      } else if (this.zAsBoolean()) {
         if (b_.nAsBoolean(this)) {
            this.TextStyleHelper(this.E, this.c);
         }

         if (this.s.XAsLong(this.j) >= this.u.getValue().intValue()) {
            b_.UAsVoid(this, this::xAsVoid, this::TAsBoolean);
         }
      } else {
         List list = this.WAsList();
         if (this.N == null) {
            this.N = ((Obf_aad924ac.Type_d)list.get(0)).KnockbackVectorHelper();
         }

         Obf_aad924ac.Type_v Obf_aad924ac$type_v = Obf_aad924ac.SAsOi_Type_v(list, this.H.method_33571(), this.UAsVec3d(), this.zAsOi_Type_q());
         if (Obf_aad924ac$type_v != null && !(Obf_aad924ac$type_v.reliability() < 0.6)) {
            this.l = Obf_aad924ac$type_v;
            float[] afloat = PlayerStateCheck.QAsFloatArray(class_243.field_1353, Obf_aad924ac$type_v.direction());
            this.E = afloat[0];
            this.c = class_3532.method_15363(afloat[1], -90.0F, 90.0F);
            if (b_.nAsBoolean(this)) {
               this.TextStyleHelper(this.E, this.c);
            }

            b_.UAsVoid(this, this::xAsVoid, this::TAsBoolean);
            this.b = "Aiming wind charge";
         } else {
            this.b = "Waiting for a reliable catch line";
         }
      }
   }

   private boolean TAsBoolean() {
      if (this.isRuntimeActive()
         && this.s.jAsWc_Type_w() == PearlCatchAttempt.Type_w.CHARGE
         && this.hAsString() == null
         && this.xAsBoolean(class_1802.field_49098)
         && this.eAsBoolean(class_1802.field_49098)
         && !Aura.WAsBoolean()) {
         class_243 class_243 = Obf_aad924ac.uAsVec3d(this.H.method_36454(), this.H.method_36455());
         Obf_aad924ac.Type_v Obf_aad924ac$type_v = Obf_aad924ac.uAsOi_Type_v(this.WAsList(), this.H.method_33571(), this.UAsVec3d(), class_243, this.zAsOi_Type_q());
         if (this.zAsBoolean()) {
            this.Q = Obf_aad924ac$type_v;
            return this.s.XAsLong(this.j) == this.u.getValue().intValue() && this.rAsBoolean(this.E, this.c);
         } else if (Obf_aad924ac$type_v != null && !(Obf_aad924ac$type_v.reliability() < 0.6)) {
            this.Q = Obf_aad924ac$type_v;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void xAsVoid() {
      Obf_aad924ac.Type_v Obf_aad924ac$type_v = this.Q;
      long i = this.s.XAsLong(this.j);
      if (!this.fAsBoolean(class_1802.field_49098)) {
         this.DAsVoid("The wind charge throw was rejected");
      } else {
         this.l = Obf_aad924ac$type_v;
         this.i = this.j;
         this.s.vAsVoid();
         this.kAsVoid(Obf_aad924ac$type_v);
         this.b = "Wind charge thrown";
         if (Obf_aad924ac$type_v == null) {
            ClientLog.GenericVoidOps("PearlCatch", "Wind charge thrown {} ticks after the pearl; no catch expected along this look", i);
         } else {
            ClientLog.GenericVoidOps(
               "PearlCatch",
               "Wind charge thrown {} ticks after the pearl AtEStateHelper yaw {} pitch {}; expected catch on step {} AtEStateHelper {} ({}/{} samples){}",
               i,
               sAsString(this.H.method_36454()),
               sAsString(this.H.method_36455()),
               Obf_aad924ac$type_v.nominal().tick(),
               kAsString(Obf_aad924ac$type_v.nominal().point()),
               Obf_aad924ac$type_v.score(),
               Obf_aad924ac$type_v.samples(),
               Obf_aad924ac$type_v.nominal().burst() ? ", charge bursts on you" : ""
            );
         }
      }
   }

   private void kAsVoid(Obf_aad924ac.Type_v arg1) {
      if (this.O.size() >= 4) {
         this.O.remove(0);
      }

      int i = (arg1 == null ? 60 : arg1.nominal().tick()) + this.DAsInt() + 20;
      AutoPearlCatch.Type_g autopearlcatch$type_g = new AutoPearlCatch.Type_g(new HashSet<>(this.a), this.B, arg1, this.N, this.j, this.j + i);
      autopearlcatch$type_g.F = this.L;
      this.O.add(autopearlcatch$type_g);
      this.L = null;
      this.a.clear();
      this.N = null;
   }

   private void NAsVoid() {
      Iterator iterator = this.O.iterator();

      while (iterator.hasNext()) {
         AutoPearlCatch.Type_g autopearlcatch$type_g = (AutoPearlCatch.Type_g)iterator.next();
         if (autopearlcatch$type_g.F == null) {
            autopearlcatch$type_g.F = this.AAsEnderPearlEntity(autopearlcatch$type_g.R);
         }

         class_1684 class_1684 = autopearlcatch$type_g.F;
         if (autopearlcatch$type_g.L < 0L
            && class_1684 != null
            && (class_1684.method_31481() || Lunexheadles.field_1687.method_8469(class_1684.method_5628()) != class_1684)) {
            autopearlcatch$type_g.L = this.j;
         }

         if (autopearlcatch$type_g.w == null && !autopearlcatch$type_g.s && autopearlcatch$type_g.L < 0L && class_1684 != null) {
            autopearlcatch$type_g.w = Obf_aad924ac.FAsOi_Type_d(
                  new Obf_aad924ac.Type_x(class_1684.method_73189(), class_1684.method_18798(), 1 + class_1684.field_6012), this.zAsOi_Type_q()
               )
               .KnockbackVectorHelper();
            autopearlcatch$type_g.s = true;
         }

         if (autopearlcatch$type_g.L >= 0L && this.j > autopearlcatch$type_g.L) {
            this.qAsVoid(autopearlcatch$type_g);
            iterator.remove();
         } else if (this.j - autopearlcatch$type_g.A >= 0L) {
            String s = class_1684 == null ? "Pearl not seen; the outcome is unknown" : "No catch observed in time";
            ClientLog.GenericVoidOps("PearlCatch", "{}, {} ticks after the wind charge", s, this.j - autopearlcatch$type_g.W);
            if (!this.s.kAsBoolean()) {
               this.b = s;
            }

            iterator.remove();
         }
      }
   }

   private class_1684 AAsEnderPearlEntity(Set<Integer> arg1) {
      for (class_1297 class_1297 : Lunexheadles.field_1687.method_18112()) {
         if (class_1297 instanceof class_1684 class_1684
            && !class_1684.method_31481()
            && class_1684.method_24921() == this.H
            && !arg1.contains(class_1684.method_5628())
            && this.O.stream().noneMatch(var1x -> var1x.F == class_1684)) {
            return class_1684;
         }
      }

      return null;
   }

   private void qAsVoid(AutoPearlCatch.Type_g arg1) {
      class_243 class_243 = this.H.method_73189();
      class_243 class_243x = arg1.m == null ? null : arg1.m.nominal().point();
      double d0 = class_243x == null ? 0.0 / 0.0 : class_243.method_1022(class_243x);
      int i = class_243.method_1022(arg1.a) > 1.0 ? 1 : 0;
      String s;
      if (arg1.w != null && class_243.method_1022(arg1.w) <= 1.0) {
         s = "Missed: the pearl landed";
      } else if (i == 0 || class_243x != null && !(d0 <= 3.0)) {
         if (i != 0) {
            s = String.format(
               Locale.ROOT,
               "Caught %.1f blocks out, %.1f up, %.1f blocks from the predicted point (a tick of server timing)",
               class_243.method_1022(arg1.a),
               class_243.field_1351 - arg1.a.field_1351,
               d0
            );
         } else {
            s = "No teleport: the pearl ended near where you threw it";
         }
      } else {
         s = String.format(Locale.ROOT, "Caught %.1f blocks out, %.1f up", class_243.method_1022(arg1.a), class_243.field_1351 - arg1.a.field_1351);
      }

      ClientLog.GenericVoidOps(
         "PearlCatch",
         "{}; now AtEStateHelper {}, expected {} ({} blocks off), {} ticks after the wind charge",
         s,
         kAsString(class_243),
         class_243x == null ? "unknown" : kAsString(class_243x),
         Double.isNaN(d0) ? "?" : sAsString(d0),
         this.j - arg1.W
      );
      if (!this.s.kAsBoolean()) {
         this.b = s;
      }
   }

   private List<Obf_aad924ac.Type_d> WAsList() {
      if (this.z != this.j || this.T == null) {
         this.T = this.VAsList(this.C, this.G, this.e, (int)Math.max(1L, this.s.XAsLong(this.j)));
         this.z = this.j;
      }

      return this.T;
   }

   private void aAsVoid() {
      if (this.L == null) {
         for (class_1297 class_1297 : Lunexheadles.field_1687.method_18112()) {
            if (class_1297 instanceof class_1684 class_1684
               && !class_1684.method_31481()
               && class_1684.method_24921() == this.H
               && !this.a.contains(class_1684.method_5628())) {
               this.L = class_1684;
               ClientLog.XVoidOps("PearlCatch", "Own pearl seen {} ticks after the throw, {} client ticks old", this.s.XAsLong(this.j), class_1684.field_6012);
               return;
            }
         }
      }
   }

   private String hAsString() {
      if (!b_.jAsBoolean() || Lunexheadles.field_1755 != null) {
         return "Paused: a screen is open";
      } else if (!Lunexheadles.method_1569()) {
         return "Paused: the window lost focus";
      } else if (AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.PEARLCATCH && !AuraCombatState.fAsBoolean(AuraCombatState.Type_u.PEARLCATCH)) {
         return "Paused: Freecam or Freelook holds the view";
      } else if (this.H.method_5765()) {
         return "Not while riding";
      } else {
         return !this.H.method_5777(class_3486.field_15517) && !this.H.method_5771() ? null : "Not with your head in water or lava";
      }
   }

   private String NAsString() {
      if (this.H.method_6115()) {
         return "Stop using your item first";
      } else if (Aura.WAsBoolean()) {
         return "Paused while Kill Aura lowers your shield";
      } else if (BlockPlacementController.qAsInt(class_1802.field_8634, true) == -1) {
         return "No ender pearls in your hotbar or hands";
      } else if (BlockPlacementController.qAsInt(class_1802.field_49098, true) == -1) {
         return "No wind charges in your hotbar or hands";
      } else {
         return !this.H.method_31549().field_7480 && this.H.method_6032() + this.H.method_6067() <= 5.0 ? "The 5 HP pearl hit would be lethal" : null;
      }
   }

   private boolean xAsBoolean(class_1792 arg1) {
      int i = BlockPlacementController.qAsInt(arg1, true);
      if (i == -1) {
         return false;
      } else {
         class_1799 class_1799 = i == -2 ? this.H.method_6079() : this.H.method_31548().method_5438(i);
         return class_1799.method_45435(this.t.method_45162()) && !this.H.method_7357().method_7904(class_1799);
      }
   }

   private boolean eAsBoolean(class_1792 arg1) {
      int i = BlockPlacementController.qAsInt(arg1, true);
      return i == -2 || i == this.H.method_31548().method_67532() || i >= 0 && Pg.yAsBoolean(this);
   }

   private boolean fAsBoolean(class_1792 arg1) {
      boolean flag;
      try {
         flag = this.gAsBoolean(arg1);
      } finally {
         this.tAsVoid();
      }

      return flag;
   }

   private boolean gAsBoolean(class_1792 arg1) {
      int i = BlockPlacementController.qAsInt(arg1, true);
      if (i == -1) {
         return false;
      } else {
         class_1268 class_1268 = i == -2 ? net.minecraft.class_1268.field_5810 : net.minecraft.class_1268.field_5808;
         if (i >= 0 && i != this.H.method_31548().method_67532() && !this.Z.uAsBoolean(this.H, i)) {
            return false;
         } else {
            boolean flag = Lunexheadles.field_1761.method_2919(this.H, class_1268).method_23665();
            if (flag) {
               this.H.method_6104(class_1268);
               ((MinecraftClientAccessor)Lunexheadles).useDelay(4);
            }

            return flag;
         }
      }
   }

   private void tAsVoid() {
      if (this.Z.FAsBoolean()) {
         int i = this.H == null ? -1 : this.H.method_31548().method_67532();
         this.Z.vAsVoid(getMc(), this.D.getValue());
         if (this.H != null && this.H == Lunexheadles.field_1724 && Lunexheadles.field_1761 != null && i != this.H.method_31548().method_67532()) {
            ((ClientPlayerInteractionManagerAccessor)Lunexheadles.field_1761).syncCarriedItem();
         }
      }
   }

   private float[] BAsFloatArray() {
      return !AuraCombatState.TAsBoolean()
         ? new float[]{this.H.method_36454(), this.H.method_36455()}
         : AuraCombatState.sAsFloatArray(AuraCombatState.JAsFloat(), AuraCombatState.mAsFloat(), Lunexheadles.field_1690.method_31044().method_31035());
   }

   private void TextStyleHelper(float arg1, float arg2) {
      AuraCombatState.jAsVoid(AuraCombatState.Type_u.PEARLCATCH);
      if (AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.PEARLCATCH) {
         float[] afloat = lol.lunexsolutions.PetTrailSpline.JAsFloatArray(this.H.method_36454(), this.H.method_36455(), arg1, arg2, this.W.getValue());
         PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.PEARLCATCH, afloat[0], afloat[1], 1.0);
      }
   }

   private boolean rAsBoolean(float arg1, float arg2) {
      return Math.abs(class_3532.method_15393(this.H.method_36454() - arg1)) <= 0.05 && Math.abs(this.H.method_36455() - arg2) <= 0.05;
   }

   private class_243 UAsVec3d() {
      return this.H.method_24828() ? new class_243(this.g.field_1352, 0.0, this.g.field_1350) : this.g;
   }

   private int DAsInt() {
      class_634 class_634 = Lunexheadles.method_1562();
      class_640 class_640 = class_634 != null && this.H != null ? class_634.method_2871(this.H.method_5667()) : null;
      return class_640 == null ? 0 : Math.max(0, Math.round(class_640.method_2959() / 50.0F));
   }

   private Obf_aad924ac.Type_q zAsOi_Type_q() {
      return new Type_qQi(this.t, this.H);
   }

   private boolean MAsBoolean() {
      return this.m.pAsBoolean("Up");
   }

   private boolean zAsBoolean() {
      return this.d.pAsBoolean("Fixed Delay");
   }

   private boolean qAsBoolean() {
      return this.d.pAsBoolean("Instant");
   }

   private static String sAsString(double arg0) {
      return String.format(Locale.ROOT, "%.2f", arg0);
   }

   private static String kAsString(class_243 arg0) {
      return String.format(Locale.ROOT, "(%.1f, %.1f, %.1f)", arg0.field_1352, arg0.field_1351, arg0.field_1350);
   }

   private void dAsVoid(String arg1) {
      this.b = arg1;
      ClientLog.GenericVoidOps("PearlCatch", "Catch refused: {}", arg1);
   }

   private void DAsVoid(String arg1) {
      boolean flag = this.s.kAsBoolean();
      b_.RenderKStage(this);
      this.tAsVoid();
      this.GenericVoidOps();
      if (flag) {
         this.b = arg1;
         ClientLog.GenericVoidOps("PearlCatch", "Catch cancelled: {}", arg1);
      }
   }

   private void GenericVoidOps() {
      this.s.Obf_863015af();
      AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.PEARLCATCH);
      this.a.clear();
      this.L = null;
      this.l = this.Q = null;
      this.T = null;
      this.z = -1L;
      this.N = null;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.H = null;
         this.t = null;
         this.p = null;
         this.O.clear();
         this.i = -9223372036854775808L;
         this.GenericVoidOps();
         this.b = this.x.getValue() < 0 ? "Set a Catch Bind" : "Ready";
         ClientLog.GenericVoidOps(
            "PearlCatch",
            "Enabled; direction={}, timing={}, delay={}, turn speed={}",
            this.m.getValue(),
            this.d.getValue(),
            this.u.getValue().intValue(),
            this.W.getValue().intValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.DAsVoid("Disabled");
      this.O.clear();
      this.H = null;
      this.t = null;
      ClientLog.GenericVoidOps("PearlCatch", "Disabled; pending throws and aim released");
   }

   private static final class Type_g {
      final Set<Integer> R;
      final class_243 a;
      final Obf_aad924ac.Type_v m;
      final long W;
      final long A;
      class_1684 F;
      class_243 w;
      boolean s;
      long L = -1L;

      Type_g(Set<Integer> arg1, class_243 arg2, Obf_aad924ac.Type_v arg3, class_243 arg4, long arg5, long arg7) {
         this.R = arg1;
         this.a = arg2;
         this.m = arg3;
         this.w = arg4;
         this.W = arg5;
         this.A = arg7;
      }
   }
}

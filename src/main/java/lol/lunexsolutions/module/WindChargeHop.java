package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerInteractionManagerAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.MinecraftClientAccessor;
import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.Vec3dBuilder;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.Pg;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_10130;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_642;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class WindChargeHop extends Module {
   private static final int M = 40;
   private static WindChargeHop u;
   private final KeybindSetting o = this.addSetting(new KeybindSetting("Hop Bind", "Press for one wind charge hop; separate from the module toggle", -1));
   private final ModeSetting D = this.addSetting(
      new ModeSetting(
         "Direction", "Up throws straight down for height; Forward throws behind you so the burst pushes you where you look", "Up", "Up", "Forward"
      )
   );
   private final ModeSetting p = this.addSetting(
      new ModeSetting(
         "Jump",
         "With Throw jumps as you throw, so the push adds to the jump; Timed jumps just before the push arrives, from your ping and measured hops; Off never jumps",
         "With Throw",
         "With Throw",
         "Timed",
         "Off"
      )
   );
   private final BooleanSetting G = this.addSetting(new BooleanSetting("Swap Back", "Return to your previous hotbar slot after the throw", true));
   private final Pg i = new Pg(this);
   private static final Map<String, Integer> n = new HashMap<>();
   private WindChargeHop.Type_y g = WindChargeHop.Type_y.IDLE;
   private boolean q;
   private class_746 J;
   private class_638 d;
   private Vec3dBuilder.Type_y k;
   private long w;
   private long R = -9223372036854775808L;
   private int X;
   private int B;
   private double L;
   private double V;
   private double A;
   private boolean e;
   private String Y = "Set a Hop Bind";
   private int E;

   public WindChargeHop() {
      super("Wind Charge Hop", "Throw a wind charge AtEStateHelper the ground for a timed boost, with a silent turn", Category.MOVEMENT, -1);
      u = this;
      this.D.onChanged(arg1 -> this.jAsVoid("Direction changed"));
      this.o.onChanged(arg1 -> this.jAsVoid("Bind changed"));
   }

   public static WindChargeHop OAsWindChargeHop() {
      return u;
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
      return this.isEnabled() ? this.Y : "";
   }

   public boolean UAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive()
            && this.J != null
            && this.J == Lunexheadles.field_1724
            && this.d == Lunexheadles.field_1687
            && (this.g == WindChargeHop.Type_y.THROW || this.w == this.R)
         : false;
   }

   public static void qAsVoid(int arg0) {
      if (u != null && PetUniformBinder.isEnabled() && true) {
         WindChargeHop windchargehop = u;
         if (windchargehop != null && windchargehop.isRuntimeActive() && arg0 > 0 && arg0 == windchargehop.o.getValue()) {
            windchargehop.q = true;
         }
      }
   }

   @Override
   public void onTick() {
      if (true) {
         if (!this.isInGame()) {
            this.jAsVoid("Waiting for a world");
         } else {
            if (this.J != Lunexheadles.field_1724 || this.d != Lunexheadles.field_1687) {
               this.jAsVoid("World changed");
               this.J = Lunexheadles.field_1724;
               this.d = Lunexheadles.field_1687;
               this.B = 0;
            }

            this.w++;
            if (((this.B) <= 0 ? 1 : 0) == 0) {
               this.zAsVoid();
            }

            boolean flag = this.q;
            this.q = false;
            if (this.g == WindChargeHop.Type_y.IDLE) {
               if (flag) {
                  this.vAsVoid();
               } else if (((this.o.getValue()) >= 0 ? 1 : 0) == 0) {
                  this.Y = "Set a Hop Bind";
               }
            } else if (this.g == WindChargeHop.Type_y.JUMP) {
               this.lAsVoid();
            } else {
               String s = this.UAsString();
               if (s != null) {
                  this.jAsVoid(s);
               } else {
                  this.AAsVoid();
                  b_.UAsVoid(this, this::jAsVoid, () -> this.g == WindChargeHop.Type_y.THROW && this.UAsString() == null && this.DAsBoolean());
                  if (((this.E = ((this.E) + (1))) <= (10) ? 1 : 0) == 0) {
                     this.jAsVoid("The throw could not go out");
                  }
               }
            }
         }
      }
   }

   private void vAsVoid() {
      String s = this.UAsString();
      if (s == null) {
         s = this.EAsString();
      }

      if (s != null) {
         this.Y = s;
         ClientLog.GenericVoidOps("WindHop", "Hop refused: {}", s);
      } else {
         class_746 class_746 = this.J;
         float f = this.FAsFloatArray()[0];
         int i = !this.p.pAsBoolean("Off") && class_746.method_24828() ? 1 : 0;
         int j = this.p.pAsBoolean("With Throw") && i != 0 ? 1 : 0;
         this.k = Vec3dBuilder.rAsB6_Type_y(
            class_746.method_73189(),
            class_746.method_5751(),
            class_746.method_18798(),
            class_746.method_24828(),
            j != 0,
            f,
            this.D.pAsBoolean("Forward"),
            this::lAsB6_Type_k
         );
         if (this.k == null) {
            this.Y = "No ground close enough for a boost";
            ClientLog.GenericVoidOps("WindHop", "Hop refused: no burst within {} blocks of you", 2.4);
         } else {
            this.g = WindChargeHop.Type_y.THROW;
            this.E = 0;
            ClientLog.GenericVoidOps(
               "WindHop",
               "Hop: {}, throw yaw {} pitch {}, burst after {} ticks AtEStateHelper {}, predicted push {} up {} along ({} blocks/tick), jump {}",
               this.D.getValue(),
               eAsString(this.k.yaw()),
               eAsString(this.k.pitch()),
               this.k.ticks(),
               XAsString(this.k.burst()),
               eAsString(this.k.push().field_1351),
               eAsString(Math.hypot(this.k.push().field_1352, this.k.push().field_1350)),
               eAsString(this.k.push().method_1033()),
               i != 0 ? this.p.getValue() : "none"
            );
            this.AAsVoid();
            b_.UAsVoid(this, this::jAsVoid, () -> this.g == WindChargeHop.Type_y.THROW && this.UAsString() == null && this.DAsBoolean());
         }
      }
   }

   private Vec3dBuilder.Type_k lAsB6_Type_k(class_243 arg1, class_243 arg2) {
      class_3965 class_3965 = this.d.method_17742(new class_3959(arg1, arg2, class_3960.field_17558, class_242.field_1348, this.J));
      return class_3965.method_17783() == class_240.field_1333
         ? null
         : new Vec3dBuilder.Type_k(class_3965.method_17784(), class_243.method_24954(class_3965.method_17780().method_62675()));
   }

   private void AAsVoid() {
      if (b_.nAsBoolean(this)) {
         AuraCombatState.jAsVoid(AuraCombatState.Type_u.WINDHOP);
         if (AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.WINDHOP) {
            PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.WINDHOP, this.k.yaw(), this.k.pitch(), 1.0);
         }
      }
   }

   private void jAsVoid() {
      class_746 class_746 = this.J;
      if (this.g == WindChargeHop.Type_y.THROW
         && !(Math.abs(class_3532.method_15393(class_746.method_36454() - this.k.yaw())) > 0.05)
         && !(Math.abs(class_746.method_36455() - this.k.pitch()) > 0.05)) {
         int i = !this.p.pAsBoolean("Off") && class_746.method_24828() ? 1 : 0;
         if (this.p.pAsBoolean("With Throw") && i != 0) {
            class_746.method_6043();
         }

         boolean flag;
         try {
            flag = this.IAsBoolean();
         } finally {
            this.QuaternionDoubleMath();
         }

         if (!flag) {
            this.jAsVoid("The wind charge throw was rejected");
         } else {
            this.R = this.w;
            this.L = this.V = class_746.method_23318();
            this.A = class_746.method_18798().field_1351;
            this.e = false;
            this.B = 40;
            String s = this.HAsString();
            int j = Aura.getOrDefault(s, 0);
            this.X = Vec3dBuilder.DAsInt(this.k.ticks(), this.aAsInt(), j);
            if (this.p.pAsBoolean("Timed") && i != 0 && this.X > 0) {
               this.g = WindChargeHop.Type_y.JUMP;
               this.Y = "Wind charge thrown; jump in " + this.X + " ticks";
            } else {
               if (this.p.pAsBoolean("Timed") && i != 0) {
                  class_746.method_6043();
               }

               this.g = WindChargeHop.Type_y.IDLE;
               this.Y = "Wind charge thrown";
            }

            ClientLog.GenericVoidOps(
               "WindHop",
               "Thrown AtEStateHelper yaw {} pitch {}; jump {} ({} ticks from {}), round trip {} ticks",
               eAsString(class_746.method_36454()),
               eAsString(class_746.method_36455()),
               i != 0 ? this.p.getValue() : "none",
               this.X,
               j > 0 ? "measured hops" : "ping",
               this.aAsInt()
            );
         }
      }
   }

   private void lAsVoid() {
      if (this.w - this.R >= this.X) {
         this.g = WindChargeHop.Type_y.IDLE;
         if (this.J.method_24828() && !this.e) {
            this.J.method_6043();
            this.Y = "Jumped for the burst";
         } else {
            this.Y = this.e ? "The push came before the jump" : "Left the ground before the jump";
         }
      }
   }

   private void zAsVoid() {
      class_746 class_746 = this.J;
      double d0 = class_746.method_18798().field_1351;
      if (!this.e && d0 - this.A > 0.5) {
         this.e = true;
         int i = (int)(this.w - this.R);
         Aura.put(this.HAsString(), i);
         ClientLog.GenericVoidOps("WindHop", "Push arrived {} ticks after the throw: vertical speed {} to {}", i, eAsString(this.A), eAsString(d0));
      }

      this.A = d0;
      this.V = Math.max(this.V, class_746.method_23318());
      if (--this.B <= 0) {
         ClientLog.GenericVoidOps("WindHop", "Hop result: rose {} blocks{}", eAsString(this.V - this.L), this.e ? "" : "; no push seen, so the burst missed you");
         if (this.g == WindChargeHop.Type_y.IDLE) {
            this.Y = String.format(Locale.ROOT, "Hopped %.1f blocks", this.V - this.L);
         }
      }
   }

   private String UAsString() {
      if (!b_.jAsBoolean() || Lunexheadles.field_1755 != null) {
         return "Paused: a screen is open";
      } else if (!Lunexheadles.method_1569()) {
         return "Paused: the window lost focus";
      } else if (AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.WINDHOP && !AuraCombatState.fAsBoolean(AuraCombatState.Type_u.WINDHOP)) {
         return "Paused: Freecam, Freelook or a pearl catch holds the view";
      } else if (this.J.method_5765()) {
         return "Not while riding";
      } else if (!this.J.method_5799() && !this.J.method_5777(class_3486.field_15517) && !this.J.method_5771()) {
         return this.J.method_6128() ? "Not while gliding" : null;
      } else {
         return "Not in water or lava";
      }
   }

   private String EAsString() {
      if (this.J.method_6115()) {
         return "Stop using your item first";
      } else if (Aura.WAsBoolean()) {
         return "Paused while Kill Aura lowers your shield";
      } else {
         int i = BlockPlacementController.qAsInt(class_1802.field_49098, true);
         if (i == -1) {
            return "No wind charges in your hotbar or hands";
         } else {
            class_1799 class_1799 = this.KAsItemStack(i);
            if (!class_1799.method_45435(this.d.method_45162())) {
               return "Wind charges are disabled here";
            } else {
               float f = this.J.method_7357().method_7905(class_1799, 0.0F);
               if (f > 0.0F) {
                  class_10130 class_10130 = (class_10130)class_1799.method_58694(class_9334.field_53966);
                  return String.format(Locale.ROOT, "Wind charge cooling down (%.2f s)", f * (class_10130 == null ? 10 : class_10130.method_62860()) / 20.0);
               } else {
                  return i >= 0 && i != this.J.method_31548().method_67532() && !Pg.yAsBoolean(this) ? "Hotbar busy" : null;
               }
            }
         }
      }
   }

   private class_1799 KAsItemStack(int arg1) {
      return arg1 == -2 ? this.J.method_6079() : this.J.method_31548().method_5438(arg1);
   }

   private boolean DAsBoolean() {
      int i = BlockPlacementController.qAsInt(class_1802.field_49098, true);
      return i != -1
         && !this.J.method_7357().method_7904(this.KAsItemStack(i))
         && !Aura.WAsBoolean()
         && (i == -2 || i == this.J.method_31548().method_67532() || Pg.yAsBoolean(this));
   }

   private boolean IAsBoolean() {
      int i = BlockPlacementController.qAsInt(class_1802.field_49098, true);
      if (i == -1) {
         return false;
      } else {
         class_1268 class_1268 = i == -2 ? net.minecraft.class_1268.field_5810 : net.minecraft.class_1268.field_5808;
         if (i >= 0 && i != this.J.method_31548().method_67532() && !this.i.uAsBoolean(this.J, i)) {
            return false;
         } else {
            boolean flag = Lunexheadles.field_1761.method_2919(this.J, class_1268).method_23665();
            if (flag) {
               this.J.method_6104(class_1268);
               ((MinecraftClientAccessor)Lunexheadles).useDelay(4);
            }

            return flag;
         }
      }
   }

   private void QuaternionDoubleMath() {
      if (this.i.FAsBoolean()) {
         int i = this.J == null ? -1 : this.J.method_31548().method_67532();
         this.i.vAsVoid(getMc(), this.G.getValue());
         if (this.J != null && this.J == Lunexheadles.field_1724 && Lunexheadles.field_1761 != null && i != this.J.method_31548().method_67532()) {
            ((ClientPlayerInteractionManagerAccessor)Lunexheadles.field_1761).syncCarriedItem();
         }
      }
   }

   private float[] FAsFloatArray() {
      return !AuraCombatState.TAsBoolean()
         ? new float[]{this.J.method_36454(), this.J.method_36455()}
         : AuraCombatState.sAsFloatArray(AuraCombatState.JAsFloat(), AuraCombatState.mAsFloat(), Lunexheadles.field_1690.method_31044().method_31035());
   }

   private int aAsInt() {
      class_634 class_634 = Lunexheadles.method_1562();
      class_640 class_640 = class_634 != null && this.J != null ? class_634.method_2871(this.J.method_5667()) : null;
      return class_640 == null ? 0 : Math.max(0, Math.round(class_640.method_2959() / 50.0F));
   }

   private String HAsString() {
      class_642 class_642 = Lunexheadles.method_1558();
      return class_642 != null ? class_642.field_3761 : (Lunexheadles.method_1496() ? "singleplayer" : "this server");
   }

   private void jAsVoid(String arg1) {
      int i = this.g != WindChargeHop.Type_y.IDLE ? 1 : 0;
      b_.RenderKStage(this);
      this.QuaternionDoubleMath();
      this.g = WindChargeHop.Type_y.IDLE;
      AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.WINDHOP);
      if (i != 0) {
         this.Y = arg1;
         ClientLog.GenericVoidOps("WindHop", "Hop cancelled: {}", arg1);
      }
   }

   private static String eAsString(double arg0) {
      return String.format(Locale.ROOT, "%.2f", arg0);
   }

   private static String XAsString(class_243 arg0) {
      return String.format(Locale.ROOT, "(%.1f, %.1f, %.1f)", arg0.field_1352, arg0.field_1351, arg0.field_1350);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.J = null;
         this.d = null;
         this.g = WindChargeHop.Type_y.IDLE;
         this.R = -9223372036854775808L;
         this.B = 0;
         this.Y = this.o.getValue() < 0 ? "Set a Hop Bind" : "Ready";
         ClientLog.GenericVoidOps("WindHop", "Enabled; direction={}, jump={}, swap back={}", this.D.getValue(), this.p.getValue(), this.G.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.jAsVoid("Disabled");
      this.J = null;
      this.d = null;
      ClientLog.GenericVoidOps("WindHop", "Disabled; pending throw and view released");
   }

   private static enum Type_y {
      IDLE,
      THROW,
      JUMP;
   }
}

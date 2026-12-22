package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerEntityAccessor;
import lol.lunexsolutions.BlockPlacementController;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.KeybindNames;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.EntityPacketProjection;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.PlayerActionHandler;
import lol.lunexsolutions.ModuleKeyBinding;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_10185;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_1309;
import net.minecraft.class_1747;
import net.minecraft.class_1819;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2846;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_640;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2846.class_2847;
import org.lwjgl.glfw.GLFW;

public final class Aura extends Module {
   private static Aura A;
   public static volatile boolean Y;
   private final ModeSetting ZK = (ModeSetting)this.addSetting(
         new ModeSetting("Activation", "Toggle acts until you switch it off; Hold only acts while the module shortcut is held", "Toggle", "Toggle", "Hold")
      )
      .displayName("Keybind Mode");
   private final ModeSetting ZE = this.addSetting(
      new ModeSetting("Rotation", "Rotation engine that turns the player toward the aim point", "Sloth", "Sloth", "FunTime", "Polar", "Matrix", "Legit") {
         @Override
         public void setValue(String arg1) {
            super.setValue(Aura.kAsString(arg1));
         }

         @Override
         public boolean acceptsValue(String arg1) {
            return super.acceptsValue(Aura.kAsString(arg1));
         }
      }
   );
   private final ModeSetting k = this.addSetting(
      new ModeSetting("Aura Mode", "Blatant aims and swings on every chance; Normal waits until the attack is about to land", "Normal", "Blatant", "Normal") {
         @Override
         public void setValue(String arg1) {
            super.setValue(Aura.nAsString(arg1));
         }

         @Override
         public boolean acceptsValue(String arg1) {
            return super.acceptsValue(Aura.nAsString(arg1));
         }
      }
   );
   private final ModeSetting ZA = this.addSetting(
      new ModeSetting("Combat Version", "1.9+ waits for the attack charge; 1.8 clicks AtEStateHelper the CPS range", "1.9", "1.9", "1.8") {
         @Override
         public void setValue(String arg1) {
            super.setValue("1.9+".equals(arg1) ? "1.9" : arg1);
         }

         @Override
         public boolean acceptsValue(String arg1) {
            return "1.9+".equals(arg1) || super.acceptsValue(arg1);
         }

         @Override
         public String getModeLabel(String arg1) {
            return "1.9".equals(arg1) ? "1.9+" : arg1;
         }

         @Override
         public String getValueAsString() {
            return this.getModeLabel(this.getValue());
         }
      }
   );
   private final NumberSetting n = this.addSetting(new NumberSetting("Attack Range", "Maximum distance to the target box for an attack", 3.0, 2.0, 6.0, 0.1));
   private final NumberSetting w = this.addSetting(
      new NumberSetting("Aim Range", "Extra distance beyond Attack Range where targets are tracked", 1.5, 0.0, 9.0, 0.1)
   );
   private final NumberSetting P = this.addSetting(new NumberSetting("FOV", "Field of view around your camera for new targets", 360.0, 30.0, 360.0, 5.0));
   private final BooleanSetting x = this.addSetting(new BooleanSetting("Players", "Target players", true));
   private final BooleanSetting O = this.addSetting(new BooleanSetting("Mobs", "Target hostile and neutral mobs", true));
   private final BooleanSetting v = this.addSetting(new BooleanSetting("Animals", "Target animals", false));
   private final BooleanSetting W = this.addSetting(new BooleanSetting("Invisibles", "Target invisible players", true));
   private final BooleanSetting e = this.addSetting(new BooleanSetting("Naked Players", "Target players without armor", true));
   private final ModeSetting Q = this.addSetting(
      new ModeSetting(
         "Criticals", "Adaptive lands criticals when available; Always waits for a falling hit; None ignores them", "Adaptive", "Adaptive", "Always", "None"
      )
   );
   private final ModeSetting Zc = this.addSetting(
      new ModeSetting("Aim Point", "Where on the target box to aim", "Nearest", "Nearest", "Center", "Multipoint", "Head", "Body")
   );
   private final BooleanSetting s = this.addSetting(new BooleanSetting("Predict", "Lead moving targets", false));
   private final NumberSetting Z8 = this.addSetting(new NumberSetting("Predict Value", "Ticks of target motion to lead", 1.0, 0.0, 4.0, 0.1));
   private final NumberSetting I = this.addSetting(
      new NumberSetting("Reach Buffer", "Distance subtracted from Attack Range as a safety margin", 0.2, 0.0, 1.0, 0.05)
   );
   private final BooleanSetting m = this.addSetting(
      new BooleanSetting("Rotation ETA", "Retained from the reference, which never reads it; it has no effect", true)
   );
   private final BooleanSetting Z3 = this.addSetting(
      new BooleanSetting("Entity Raycast", "Attack whichever valid entity the final aim ray actually hits", true)
   );
   private final BooleanSetting F = this.addSetting(
      new BooleanSetting("Dynamic Safe Reach", "Shorten reach while the gap to the target is changing quickly, scaled by ping", true)
   );
   private final BooleanSetting Zf = this.addSetting(
      new BooleanSetting("Predict Criticals", "Start the sprint reset a tick or two before the jump arc falls", true)
   );
   private final BooleanSetting f = this.addSetting(new BooleanSetting("Randomize Timing", "Attack AtEStateHelper a randomized charge between 97 and 100 percent", true));
   private final ModeSetting ZB = this.addSetting(
      new ModeSetting(
         "Sprint Mode",
         "Legit drops sprint a tick before criticals; Keep Sprint keeps it held; None leaves sprint alone",
         "Legit",
         "Legit",
         "Keep Sprint",
         "None"
      )
   );
   private final BooleanSetting r = this.addSetting(new BooleanSetting("Through Walls", "Select and attack targets behind blocks", false));
   private final BooleanSetting Z4 = this.addSetting(
      new BooleanSetting("Wall Bypass", "Through-wall attacks that first send break start/abort actions for blocks along the line of sight", false)
   );
   private final BooleanSetting Zm = this.addSetting(
      new BooleanSetting("Shield Breaker", "Swap to your best hotbar axe for hits on a raised shield, then back next tick", true)
   );
   private final BooleanSetting L = this.addSetting(new BooleanSetting("Shield Unpress", "Lower your own shield right before attacking", false));
   private final BooleanSetting E = this.addSetting(new BooleanSetting("Raycast", "Require a block-free line to the target for each attack", true));
   private final BooleanSetting ZD = this.addSetting(new BooleanSetting("TPS Sync", "Scale timing and prediction to the measured server TPS", true));
   private final BooleanSetting ZJ = this.addSetting(new BooleanSetting("Eating", "Do not attack while eating or drinking", true));
   private final BooleanSetting h = this.addSetting(new BooleanSetting("Breaking", "Do not attack while mining", false));
   private final BooleanSetting V = this.addSetting(new BooleanSetting("Placing", "Do not attack while placing blocks", false));
   private final BooleanSetting o = this.addSetting(new BooleanSetting("In Inventory", "Do not attack with a screen open", false));
   private final BooleanSetting c = this.addSetting(new BooleanSetting("In Lava", "Do not attack while in lava", false));
   private final BooleanSetting Z9 = this.addSetting(new BooleanSetting("In Web", "Do not attack while in cobweb", false));
   private final BooleanSetting Zh = this.addSetting(new BooleanSetting("In Water", "Do not attack while in water", false));
   private final ModeSetting X = this.addSetting(
      new ModeSetting("Movement Reference", "Target follows combat facing; Camera uses Move Fix to follow your view", "Target", "Target", "Camera")
   );
   private final ModeSetting Zt = this.addSetting(
      new ModeSetting(
         "Move Fix",
         "Silent and Free steer your keys toward the camera direction; Targeted walks AtEStateHelper the target on W; None moves exactly with the camera",
         "Silent",
         "Silent",
         "Targeted",
         "Free",
         "None"
      )
   );
   private final NumberSetting R = this.addSetting(new NumberSetting("Min CPS", "Lowest 1.8 clicks per second", 8.0, 4.0, 16.0, 0.5));
   private final NumberSetting Zg = this.addSetting(new NumberSetting("Max CPS", "Highest 1.8 clicks per second", 11.0, 4.0, 16.0, 0.5));
   private final BooleanSetting ZV = this.addSetting(new BooleanSetting("Auto Jump", "Jump to set up criticals", false));
   private final BooleanSetting a = this.addSetting(
      new BooleanSetting("Smart Aim Visibility", "Move the aim point to the nearest visible part of the target", true) {
         @Override
         public String getDisplayName() {
            return "Smart Aim (Visibility)";
         }
      }
   );
   private final BooleanSetting ZS = this.addSetting(new BooleanSetting("Focus Target", "Keep the current target while it stays valid", true));
   private final ModeSetting S = this.addSetting(
      new ModeSetting("Sort Mode", "Order for choosing a new target", "Distance", "Distance", "Health", "FOV", "Armor")
   );
   private final BooleanSetting Zu = this.addSetting(new BooleanSetting("Deliberate Miss", "Occasionally swing just past the target", false));
   private final NumberSetting T = this.addSetting(new NumberSetting("Miss Threshold", "Average hits between deliberate misses", 28.0, 10.0, 80.0, 1.0));
   private final BooleanSetting i = this.addSetting(new BooleanSetting("FOV Cone", "Show the attack range arc on the ground", true));
   private final NumberSetting J = this.addSetting(new NumberSetting("Indicator Width", "Thickness of FOV range lines", 3.5, 1.0, 6.0, 0.5));
   private final BooleanSetting Zq = this.addSetting(new BooleanSetting("Visible Lines", "Keep FOV lines visible over terrain and entities", false));
   private final BooleanSetting M = this.addSetting(new BooleanSetting("Hit Zone", "Terrain positioning guide around the current target", true));
   private final NumberSetting U = this.addSetting(new NumberSetting("Zone Width", "Ground boundary stroke width", 2.0, 1.0, 6.0, 0.5));
   private final NumberSetting Zw = this.addSetting(new NumberSetting("Zone Opacity", "Ground guide opacity", 0.65, 0.05, 1.0, 0.05));
   private final BooleanSetting N = this.addSetting(new BooleanSetting("Zone Fill", "Faint fill on supported collision surfaces", false));
   private final BooleanSetting G = this.addSetting(new BooleanSetting("Zone Bloom", "Soft glow through the shared visual effects", true));
   private final BooleanSetting C = this.addSetting(new BooleanSetting("Zone Motion", "Traveling highlights along the terrain boundary", true));
   private final b g = new PetGeometryBuilder();
   private final AttackController ZC = new AttackController(this);
   private final v D = new FontPreset();
   private final o H = new o();
   private final r ZU = new r();
   private final c Zb = new c();
   private final t d = new t();
   private final x q = new x();
   private final p z = new p();
   private h Z;
   private class_1309 K;
   private class_1309 ZO;
   private float Z6;
   private float l;
   private long Z5;
   private int u = -2147483648;
   private double j = 1.0;
   private boolean ZL;
   private int p;
   private boolean t;
   private String b = "Idle";
   private int B;
   private int y = -2147483648;

   public Aura() {
      super("Aura", "Automatically attacks nearby entities", Category.COMBAT, -1);
      A = this;
      this.Z8.visibleWhen(this.s::getValue);
      this.Zt.visibleWhen(() -> this.X.pAsBoolean("Camera"));
      this.Zf.visibleWhen(() -> !this.Q.pAsBoolean("None"));
      this.f.visibleWhen(() -> !this.fAsBoolean());
      this.R.visibleWhen(this::fAsBoolean);
      this.Zg.visibleWhen(this::fAsBoolean);
      this.T.visibleWhen(this.Zu::getValue);
      this.J.visibleWhen(this.i::getValue);
      this.Zq.visibleWhen(this.i::getValue);
      this.U.visibleWhen(this.M::getValue);
      this.Zw.visibleWhen(this.M::getValue);
      this.N.visibleWhen(this.M::getValue);
      this.G.visibleWhen(this.M::getValue);
      this.C.visibleWhen(this.M::getValue);
      this.ZE.onChanged(arg1 -> this.xAsVoid("Rotation engine: " + arg1));
   }

   public static Aura fAsAura() {
      return A;
   }

   @Override
   public String getDisplayName() {
      return "Kill Aura";
   }

   public boolean SAsBoolean() {
      return this.ZK.pAsBoolean("Hold");
   }

   @Override
   public ModeSetting keybindMode() {
      return this.ZK;
   }

   @Override
   public void toggle() {
      if (this.SAsBoolean() && Lunexheadles != null && Lunexheadles.field_1705 != null && Lunexheadles.field_1755 == null) {
         this.setEnabled(true);
      } else {
         super.toggle();
      }
   }

   private boolean mAsBoolean() {
      if (!this.SAsBoolean()) {
         return true;
      } else {
         int i = this.getKeyBind();
         if (KeybindNames.hAsBoolean(i) && Lunexheadles.method_22683() != null) {
            return Lunexheadles.field_1755 == null && Lunexheadles.method_1569() ? KeybindNames.sAsBoolean(Lunexheadles.method_22683().method_4490(), i) : false;
         } else {
            return false;
         }
      }
   }

   private static String nAsString(String arg0) {
      if (!"Balanced".equalsIgnoreCase(arg0) && !"Balant".equalsIgnoreCase(arg0)) {
         return "Legit".equalsIgnoreCase(arg0) ? "Normal" : arg0;
      } else {
         return "Blatant";
      }
   }

   private static String kAsString(String arg0) {
      if ("TEST".equalsIgnoreCase(arg0)) {
         return "Legit";
      } else {
         return !"HolyWorld".equals(arg0) && !"Neuro".equals(arg0) && !"Smooth".equals(arg0) ? arg0 : "Sloth";
      }
   }

   @Override
   public boolean allowsScreenInteractions() {
      return !this.o.getValue();
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.VANILLA_INPUT, lol.lunexsolutions.module.ModuleKeystrokesHud.SERVER_STATE_MODIFYING);
   }

   public List<Setting<?>> cAsList() {
      return List.of(this.ZE, this.k, this.X, this.Zt, this.Zc, this.s, this.Z8, this.a, this.m);
   }

   public List<Setting<?>> zAsList() {
      return List.of(this.ZA, this.n, this.w, this.I, this.F, this.Q, this.Zf, this.ZB, this.ZV, this.f, this.R, this.Zg, this.Z3, this.Zu, this.T);
   }

   public List<Setting<?>> BoxListHelper() {
      return List.of(this.x, this.O, this.v, this.W, this.e);
   }

   public List<Setting<?>> MAsList() {
      return List.of(this.P, this.S, this.ZS);
   }

   public List<Setting<?>> PAsList() {
      return List.of(this.r, this.Z4, this.Zm, this.L, this.E, this.ZD);
   }

   public List<Setting<?>> mAsList() {
      return List.of(this.ZJ, this.h, this.V, this.o, this.c, this.Z9, this.Zh);
   }

   public List<Setting<?>> ZAsList() {
      return List.of(this.i, this.J, this.Zq, this.M, this.U, this.Zw, this.N, this.G, this.C);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.B = 3;
         this.y = -2147483648;
         this.ZC.LAsVoid();
         this.g.EmptyActionMarker();
         this.D.oAsVoid();
         lol.lunexsolutions.module.ModuleScoreboardHud.QAsVoid();
         this.K = this.ZO = null;
         Y = false;
         this.Z6 = this.l = 0.0F;
         this.Z5 = 0L;
         this.u = -2147483648;
         this.j = 1.0;
         this.ChunkRegionHelper();
         this.b = "Idle";
         ClientLog.GenericVoidOps(
            "Aura",
            "Movement: Reference="
               + this.X.getValue()
               + "; Move Fix="
               + this.Zt.getValue()
               + "; vanilla sprint eligibility; attacks wait for matching sprint reports"
         );
      }
   }

   @Override
   public void onDisable() {
      this.K = this.ZO = null;
      Y = false;
      this.Z6 = this.l = 0.0F;
      this.Z5 = 0L;
      this.u = -2147483648;
      this.j = 1.0;
      this.ChunkRegionHelper();
      this.VAsVoid();
      if (this.Z != null) {
         this.Z.reset();
      }

      this.Z = null;
      this.ZC.VAsVoid(this.getPlayer());
      this.ZC.GenericVoidOps(Lunexheadles);
      this.ZC.LAsVoid();
      this.g.EmptyActionMarker();
      this.D.oAsVoid();
      lol.lunexsolutions.module.ModuleScoreboardHud.QAsVoid();
      this.b = "Idle";
   }

   @Override
   public void onTick() {
      if (true) {
         this.ZC.wAsVoid(Lunexheadles);
         if (this.isInGame()) {
            class_746 class_746 = Lunexheadles.field_1724;
            if (!this.mAsBoolean()) {
               this.IAsVoid("Hold released");
            } else if (b_.tAsBoolean(this) && ((class_746.method_7325()) != 0 ? 1 : 0) == 0 && class_746.method_5805()) {
               if (((this.p) <= 0 ? 1 : 0) == 0) {
                  this.p = ((this.p) - (1));
               }

               boolean flag = this.k.pAsBoolean("Blatant");
               boolean flag1 = this.ZAsBoolean();
               int i = !flag1 && this.ZC.PAsBoolean(class_746, this.fAsBoolean(), this.ZD.getValue(), this.f.getValue(), flag) ? 1 : 0;
               float f = this.ZC.wAsFloat(class_746, this.fAsBoolean(), this.ZD.getValue(), this.f.getValue(), flag);
               int j = !this.r.getValue() && !this.Z4.getValue() ? 0 : 1;
               B.Type_p b$type_p = new B.Type_p(
                  this.n.getValue() + this.w.getValue(),
                  this.x.getValue(),
                  this.O.getValue(),
                  this.v.getValue(),
                  this.W.getValue(),
                  this.e.getValue(),
                  this.ZS.getValue(),
                  j != 0,
                  this.S.getValue(),
                  this.P.getValue()
               );
               this.K = this.g.HAsLivingEntity(b$type_p);
               RotationAngles rotationangles = new RotationAngles(class_746.method_36454(), class_746.method_36455());
               if (this.K != this.ZO) {
                  if (this.Z != null) {
                     this.Z.targetChanged(this.K);
                  }

                  lol.lunexsolutions.module.ModuleScoreboardHud.QAsVoid();
                  if (this.K != null) {
                     this.Z5 = System.currentTimeMillis();
                     this.ZC.EmptyActionMarker();
                     this.xAsVoid("Target acquired: entity=" + this.K.method_5628());
                  } else {
                     this.VAsVoid();
                     this.xAsVoid("Target lost");
                  }

                  this.ZO = this.K;
               }

               if (this.K == null) {
                  this.ChunkRegionHelper();
                  Y = false;
                  this.ZC.VAsVoid(class_746);
                  this.Z5 = 0L;
                  this.VAsVoid();
                  this.b = "No target";
               } else {
                  h h = this.TAsH();
                  if (h != this.Z) {
                     if (this.Z != null) {
                        this.Z.reset();
                     }

                     this.Z = h;
                  }

                  class_238 class_238 = this.K.method_5829();
                  double d0 = this.mAsDouble(this.K);
                  double PDoubleOps;
                  int k = (((PDoubleOps = lol.lunexsolutions.module.ModuleYawLock.sAsDouble(class_746, class_238) - d0) == 0.0 ? 0 : (PDoubleOps < 0.0 ? -1 : 1)) > 0 ? 1 : 0)
                        == 0
                     ? 1
                     : 0;
                  float f1 = 1.25F;
                  if (k != 0) {
                     RotationAngles rotationangles1 = Lk.XAsL6(lol.lunexsolutions.module.ModuleScoreboardHud.kAsVec3d(class_238));
                     f1 = Math.max(f1, this.Z.ticksToReach(rotationangles, rotationangles1) + 0.35F);
                     f1 = Math.max(f1, flag ? 1.0F : 4.5F);
                  }

                  int j2 = !flag1 && k != 0 && (i != 0 || f <= f1) ? 1 : 0;
                  int l = k != 0 && this.Z5 > 0L && System.currentTimeMillis() - this.Z5 < (flag ? 150L : 500L) ? 1 : 0;
                  int i1 = k != 0 && (flag || j2 != 0 || l != 0) ? 1 : 0;
                  class_243 class_243 = this.QAsVec3d(this.K, i1 != 0);
                  RotationAngles rotationangles2 = Lk.XAsL6(class_243);
                  boolean flag4 = lol.lunexsolutions.module.ModuleYawLock.sAsDouble(class_746, class_238) <= d0 && (flag || j2 != 0);
                  int j1 = flag4 && (i != 0 || f <= (flag ? 0.5F : 1.15F)) ? 1 : 0;
                  boolean flag2 = this.PAsBoolean(j1 != 0);
                  int k1 = this.Z == this.z ? 1 : 0;
                  if (this.Z5 > 0L && !flag4 && k1 == 0) {
                     long l1 = System.currentTimeMillis() - this.Z5;
                     long i2 = flag ? 0L : 120L;
                     float f2 = class_3532.method_15363((float)l1 / (float)i2, 0.0F, 1.0F);
                     if (f2 < 1.0F) {
                        rotationangles2 = new RotationAngles(
                           rotationangles.n + Lk.WAsFloat(rotationangles.n, rotationangles2.n) * f2,
                           rotationangles.m + (rotationangles2.m - rotationangles.m) * f2
                        );
                     }
                  }

                  RotationAngles rotationangles3 = xAsL6(class_746);
                  boolean flag3 = lol.lunexsolutions.module.ModuleYawLock.BAsBoolean(
                     class_746, class_238.method_1014(this.K.method_5871()), rotationangles3.n, rotationangles3.m, this.n.getValue() + 1.0, j != 0
                  );
                  RotationAngles rotationangles4 = this.Z.rotate(rotationangles, rotationangles2, this.K, flag4, flag3);
                  if (flag && k1 == 0) {
                     this.Z6 += 0.015F;
                     double d2 = this.H.dAsDouble(this.Z6, 0.0, 0.0);
                     double d3 = this.H.dAsDouble(0.0, this.Z6, 0.0);
                     float f3 = flag4 ? 0.15F : 1.0F;
                     rotationangles4.n += (float)(d2 * 0.11999999731779099 * f3);
                     rotationangles4.m = class_3532.method_15363(rotationangles4.m + (float)(d3 * 0.07999999821186066 * f3), -90.0F, 90.0F);
                  }

                  if (this.Zu.getValue()) {
                     this.D.GenericVoidOps(this.T.getValue().intValue());
                     this.D.yAsVoid();
                     if (this.D.UAsBoolean()) {
                        rotationangles4 = this.D.SAsL6(rotationangles4);
                     }
                  } else {
                     this.D.oAsVoid();
                  }

                  if (this.Z == this.z) {
                     rotationangles4 = this.z.vAsL6(rotationangles, rotationangles4);
                  } else {
                     rotationangles4 = Lk.UAsL6(rotationangles, rotationangles4);
                  }

                  this.qAsVoid(rotationangles4);
                  if (!flag2 && !flag1 && (!this.Zu.getValue() || !this.D.UAsBoolean())) {
                     boolean flag5 = lol.lunexsolutions.module.ModuleYawLock.BAsBoolean(
                        class_746, class_238.method_1014(this.K.method_5871()), rotationangles4.n, rotationangles4.m, d0, j != 0
                     );
                     RotationAngles rotationangles5 = !flag && !flag5 ? rotationangles3 : rotationangles4;
                     class_1309 class_1309 = this.K;
                     class_238 class_238x = class_238;
                     double VoidPredicate3 = d0;
                     byte AuraEffectDispatcher = 1;
                     if (this.Z3.getValue()) {
                        class_3966 class_3966 = lol.lunexsolutions.module.ModuleYawLock.hAsEntityHitResult(class_746, rotationangles5.n, rotationangles5.m, d0, j != 0);
                        AuraEffectDispatcher = 0;
                        if (class_3966 != null && class_3966.method_17782() instanceof class_1309 class_1309x && this.g.MAsBoolean(class_1309x, b$type_p)) {
                           double Obf_37bd83b7 = this.mAsDouble(class_1309x);
                           class_238 class_238xx = class_1309x.method_5829();
                           if (lol.lunexsolutions.module.ModuleYawLock.sAsDouble(class_746, class_238xx) <= Obf_37bd83b7) {
                              class_1309 = class_1309x;
                              class_238x = class_238xx;
                              VoidPredicate3 = Obf_37bd83b7;
                              AuraEffectDispatcher = 1;
                           }
                        }
                     }

                     class_1309 class_1309xx = class_1309;
                     Runnable runnable = this.Z4.getValue() ? () -> zAsVoid(class_1309xx) : null;
                     boolean flag6 = this.ZC
                        .tAsBoolean(
                           class_746,
                           new AttackController.Type_b(
                              class_1309,
                              class_238x,
                              rotationangles5.n,
                              rotationangles5.m,
                              VoidPredicate3,
                              j != 0,
                              this.LAsN_Type_s(),
                              this.zAsN_Type_h(),
                              this.Zm.getValue(),
                              this.ZJ.getValue(),
                              this.E.getValue() && j == 0,
                              AuraEffectDispatcher != 0,
                              this.ZV.getValue(),
                              this.Zf.getValue(),
                              runnable,
                              this.fAsBoolean(),
                              this.ZD.getValue(),
                              this.f.getValue(),
                              flag,
                              this.R.getValue().floatValue(),
                              this.Zg.getValue().floatValue()
                           )
                        );
                     this.vAsVoid();
                     if (flag6) {
                        this.xAsVoid("Attack executed: entity=" + class_1309.method_5628());
                        if (this.Zu.getValue()) {
                           this.D.AAsVoid();
                        }
                     }
                  } else if (flag1) {
                     this.ZC.VAsVoid(class_746);
                  }

                  this.b = k != 0 ? (i != 0 ? "Attacking" : "Charging") : "Tracking";
               }
            } else {
               this.IAsVoid("Interaction unavailable");
            }
         }
      }
   }

   private void IAsVoid(String arg1) {
      if (this.K != null || this.ZO != null) {
         this.xAsVoid("Paused: " + arg1);
      }

      this.K = this.ZO = null;
      Y = false;
      this.ZC.VAsVoid(this.getPlayer());
      this.ChunkRegionHelper();
      this.VAsVoid();
      this.b = arg1;
   }

   private double mAsDouble(class_1309 arg1) {
      double d0 = Math.max(0.0, this.n.getValue() - this.I.getValue());
      if (this.F.getValue() && Lunexheadles.field_1724 != null && arg1 != null) {
         class_238 class_238 = arg1.method_5829();
         double PDoubleOps = (class_238.field_1323 + class_238.field_1320) * 0.5 - Lunexheadles.field_1724.method_23317();
         double d2 = (class_238.field_1321 + class_238.field_1324) * 0.5 - Lunexheadles.field_1724.method_23321();
         double d3 = PDoubleOps * PDoubleOps + d2 * d2;
         if (d3 <= 1.0E-6) {
            return d0;
         } else {
            double VoidPredicate3 = 1.0 / Math.sqrt(d3);
            PDoubleOps *= VoidPredicate3;
            d2 *= VoidPredicate3;
            class_243 class_243 = Lunexheadles.field_1724.method_18798();
            class_243 class_243x = arg1.method_18798();
            double Obf_37bd83b7 = Math.abs((class_243x.field_1352 - class_243.field_1352) * PDoubleOps + (class_243x.field_1350 - class_243.field_1350) * d2);
            boolean flag = this.k.pAsBoolean("Blatant");
            double d6 = Obf_37bd83b7 * this.ODoubleOps() * (flag ? 0.15 : 0.4);
            double Obf_e9a65e8b = class_3532.method_15350(d6, 0.0, flag ? 0.08 : 0.25);
            return Math.max(0.0, d0 - Obf_e9a65e8b);
         }
      } else {
         return d0;
      }
   }

   private double ODoubleOps() {
      int i = Lunexheadles.field_1724.field_6012;
      if (this.u == -2147483648 || i < this.u || i - this.u >= 20) {
         double d0 = 1.0;
         if (Lunexheadles.method_1562() != null) {
            class_640 class_640 = Lunexheadles.method_1562().method_2871(Lunexheadles.field_1724.method_5667());
            if (class_640 != null) {
               d0 = class_640.method_2959() / 50.0F;
            }
         }

         this.j = class_3532.method_15350(d0, 0.5, 3.0);
         this.u = i;
      }

      return this.j;
   }

   private class_243 QAsVec3d(class_1309 arg1, boolean arg2) {
      double d0 = this.n.getValue() + this.w.getValue();
      int i = this.Z == this.z ? 1 : 0;
      int j = this.Z == this.z && this.s.getValue() && !arg2 ? 1 : 0;
      class_243 class_243 = j != 0
         ? lol.lunexsolutions.module.ModuleLineSmoother.AAsVec3d(arg1, this.JAsDouble())
         : (this.s.getValue() && !arg2 && i == 0 ? lol.lunexsolutions.module.ModuleLineSmoother.AAsVec3d(arg1, this.fAsDouble()) : arg1.method_73189());
      class_238 class_238 = arg1.method_5829()
         .method_989(class_243.field_1352 - arg1.method_23317(), class_243.field_1351 - arg1.method_23318(), class_243.field_1350 - arg1.method_23321());
      class_243 class_243x;
      if (i == 0
         && !this.Zc.pAsBoolean("Center")
         && (!this.k.pAsBoolean("Normal") || this.Zc.pAsBoolean("Head") || this.Zc.pAsBoolean("Body") || this.Zc.pAsBoolean("Multipoint"))) {
         if (this.Zc.pAsBoolean("Multipoint")) {
            class_243x = lol.lunexsolutions.module.ModuleScoreboardHud.dAsVec3d(arg1, class_238, d0);
         } else if (this.Zc.pAsBoolean("Head")) {
            class_243x = new class_243(
               class_238.method_1005().field_1352, class_238.field_1322 + class_238.method_17940() * 0.7799999713897705, class_238.method_1005().field_1350
            );
         } else if (this.Zc.pAsBoolean("Body")) {
            class_243x = new class_243(
               class_238.method_1005().field_1352, class_238.field_1322 + class_238.method_17940() * 0.550000011920929, class_238.method_1005().field_1350
            );
         } else {
            class_243x = lol.lunexsolutions.module.ModuleScoreboardHud.kAsVec3d(class_238);
         }
      } else {
         class_243x = new class_243(
            class_238.method_1005().field_1352, class_238.field_1322 + class_238.method_17940() * 0.6000000238418579, class_238.method_1005().field_1350
         );
      }

      if (arg2 && i != 0) {
         class_243x = HAsVec3d(arg1, class_238, class_243x);
      }

      int k = arg2 || !this.k.pAsBoolean("Normal") && i == 0 || i != 0 && i == 0 || i != 0 && pAsBoolean(arg1) ? 0 : 1;
      if (k != 0) {
         float f = i != 0 ? 0.032F : 0.012F;
         double PDoubleOps = arg1.method_17681() * (i != 0 ? 0.24F : 0.15F);
         double d2 = arg1.method_17682() * (i != 0 ? 0.16F : 0.12F);
         this.l += f;
         double d3 = this.H.dAsDouble(this.l, 120.0, 0.0) * PDoubleOps;
         double VoidPredicate3 = this.H.dAsDouble(0.0, this.l, 240.0) * d2;
         double Obf_37bd83b7 = this.H.dAsDouble(0.0, 120.0, this.l) * PDoubleOps;
         class_243x = pAsVec3d(class_243x.method_1031(d3, VoidPredicate3, Obf_37bd83b7), class_238);
      }

      if (this.a.getValue() && !this.r.getValue() && !this.Z4.getValue()) {
         class_243x = lol.lunexsolutions.module.ModuleScoreboardHud.aAsVec3d(class_238, class_243x, d0);
      }

      return class_243x;
   }

   private double fAsDouble() {
      double d0 = 1.0;
      if (this.ZD.getValue()) {
         float f = lol.lunexsolutions.module.ModuleQuickDrop.HAsFloat();
         if (Float.isFinite(f) && f > 0.0F) {
            d0 = 20.0F / class_3532.method_15363(f, 10.0F, 20.0F);
         }
      }

      return class_3532.method_15350(this.Z8.getValue() * d0, 0.0, 4.0);
   }

   private double JAsDouble() {
      return class_3532.method_15350(Math.max(1.0, this.fAsDouble()) + 1.0, 1.0, 3.0);
   }

   private static class_243 HAsVec3d(class_1309 arg0, class_238 arg1, class_243 arg2) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (class_746 != null && arg0 != null && arg1 != null) {
         class_243 class_243 = arg0.method_18798();
         class_243 class_243x = class_746.method_18798();
         double d0 = (arg0.method_23317() - arg0.field_6014) * 0.699999988079071 + class_243.field_1352 * 0.30000001192092896 - class_243x.field_1352;
         double PDoubleOps = (arg0.method_23318() - arg0.field_6036) * 0.699999988079071 + class_243.field_1351 * 0.30000001192092896 - class_243x.field_1351;
         double d2 = (arg0.method_23321() - arg0.field_5969) * 0.699999988079071 + class_243.field_1350 * 0.30000001192092896 - class_243x.field_1350;
         double d3 = Math.min(0.07999999821186066, arg1.method_17939() * 0.25);
         double VoidPredicate3 = Math.min(0.07999999821186066, arg1.method_17941() * 0.25);
         double Obf_37bd83b7 = Math.min(0.11999999731779099, arg1.method_17940() * 0.11999999731779099);
         double d6 = arg1.method_17939() * 0.2199999988079071;
         double Obf_e9a65e8b = arg1.method_17941() * 0.2199999988079071;
         double d8 = arg1.method_17940() * 0.10000000149011612;
         class_243 class_243xx = arg1.method_1005();
         return new class_243(
            class_3532.method_15350(
               class_243xx.field_1352 + class_3532.method_15350(d0 * 0.6499999761581421, -d6, d6), arg1.field_1323 + d3, arg1.field_1320 - d3
            ),
            class_3532.method_15350(
               class_243xx.field_1351 + class_3532.method_15350(PDoubleOps * 0.44999998807907104, -d8, d8), arg1.field_1322 + Obf_37bd83b7, arg1.field_1325 - Obf_37bd83b7
            ),
            class_3532.method_15350(
               class_243xx.field_1350 + class_3532.method_15350(d2 * 0.6499999761581421, -Obf_e9a65e8b, Obf_e9a65e8b), arg1.field_1321 + VoidPredicate3, arg1.field_1324 - VoidPredicate3
            )
         );
      } else {
         return arg2;
      }
   }

   private static boolean pAsBoolean(class_1309 arg0) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (arg0 != null && class_746 != null) {
         class_243 class_243 = arg0.method_18798();
         class_243 class_243x = class_746.method_18798();
         double d0 = (arg0.method_23317() - arg0.field_6014) * 0.699999988079071 + class_243.field_1352 * 0.30000001192092896 - class_243x.field_1352;
         double PDoubleOps = (arg0.method_23321() - arg0.field_5969) * 0.699999988079071 + class_243.field_1350 * 0.30000001192092896 - class_243x.field_1350;
         return d0 * d0 + PDoubleOps * PDoubleOps >= 0.0024999999441206455;
      } else {
         return false;
      }
   }

   private static class_243 pAsVec3d(class_243 arg0, class_238 arg1) {
      double d0 = 0.0010000000474974513;
      return new class_243(
         class_3532.method_15350(arg0.field_1352, arg1.field_1323 + d0, arg1.field_1320 - d0),
         class_3532.method_15350(arg0.field_1351, arg1.field_1322 + d0, arg1.field_1325 - d0),
         class_3532.method_15350(arg0.field_1350, arg1.field_1321 + d0, arg1.field_1324 - d0)
      );
   }

   private h TAsH() {
      String sx = this.ZE.getValue();

      return (h)(switch (sx) {
         case "FunTime" -> this.Zb;
         case "Polar" -> this.d;
         case "Matrix" -> this.q;
         case "Legit" -> this.z;
         default -> this.ZU;
      });
   }

   private AttackController.Type_s LAsN_Type_s() {
      String sx = this.Q.getValue();

      return switch (sx) {
         case "Always" -> AttackController.Type_s.ALWAYS;
         case "None" -> AttackController.Type_s.NONE;
         default -> AttackController.Type_s.ADAPTIVE;
      };
   }

   private AttackController.Type_h zAsN_Type_h() {
      String sx = this.ZB.getValue();

      return switch (sx) {
         case "Keep Sprint" -> AttackController.Type_h.KEEP;
         case "None" -> AttackController.Type_h.NONE;
         default -> AttackController.Type_h.LEGIT;
      };
   }

   private boolean fAsBoolean() {
      return this.ZA.pAsBoolean("1.8");
   }

   private boolean ZAsBoolean() {
      if (Lunexheadles.field_1724 != null && Lunexheadles.field_1687 != null) {
         AutoTrap autotrap = AutoTrap.oAsAutoTrap();
         AutoWeb autoweb = LunexSolutions.CAsLunexSolutions().mAsF().EAsModule(AutoWeb.class);
         if (autotrap != null && autotrap.isRuntimeActive() && BlockPlacementController.tAsBoolean(autotrap)) {
            return true;
         } else if (autoweb != null && autoweb.isRuntimeActive() && BlockPlacementController.tAsBoolean(autoweb)) {
            return true;
         } else {
            AutoAnchor autoanchor = AutoAnchor.SAsAutoAnchor();
            if (autoanchor != null && autoanchor.isRuntimeActive() && BlockPlacementController.tAsBoolean(autoanchor)) {
               return true;
            } else if (this.ZJ.getValue() && lol.lunexsolutions.module.ModuleYawLock.WAsBoolean()) {
               return true;
            } else if (this.h.getValue() && this.dAsBoolean()) {
               return true;
            } else if (this.V.getValue() && this.AAsBoolean()) {
               return true;
            } else if (this.o.getValue() && Lunexheadles.field_1755 != null) {
               return true;
            } else if (this.c.getValue() && Lunexheadles.field_1724.method_5771()) {
               return true;
            } else {
               return this.Z9.getValue() && lol.lunexsolutions.module.ModuleYawLock.lAsBoolean()
                  ? true
                  : this.Zh.getValue() && (Lunexheadles.field_1724.method_5799() || Lunexheadles.field_1724.method_5869());
            }
         }
      } else {
         return true;
      }
   }

   private boolean dAsBoolean() {
      return Lunexheadles.field_1761 != null && Lunexheadles.field_1761.method_2923()
         ? true
         : Lunexheadles.field_1690 != null && Lunexheadles.field_1690.field_1886.method_1434() && Lunexheadles.field_1765 != null && Lunexheadles.field_1765.method_17783() == class_240.field_1332;
   }

   private boolean AAsBoolean() {
      return Lunexheadles.field_1690 != null && Lunexheadles.field_1690.field_1904.method_1434()
         ? Lunexheadles.field_1724.method_6047().method_7909() instanceof class_1747 || Lunexheadles.field_1724.method_6079().method_7909() instanceof class_1747
         : false;
   }

   private boolean PAsBoolean(boolean arg1) {
      if (!this.L.getValue() || !arg1) {
         this.ChunkRegionHelper();
         return false;
      } else if (this.ZL) {
         return false;
      } else if (!Lunexheadles.field_1724.method_6115() || !(Lunexheadles.field_1724.method_6030().method_7909() instanceof class_1819)) {
         return false;
      } else if (Lunexheadles.field_1761 == null) {
         return false;
      } else {
         if (Lunexheadles.field_1690 != null) {
            Lunexheadles.field_1690.field_1904.method_23481(false);
            this.t = true;
         }

         Lunexheadles.field_1761.method_2897(Lunexheadles.field_1724);
         this.ZL = true;
         return true;
      }
   }

   private void vAsVoid() {
      if (this.ZL) {
         this.p = 1;
      }

      this.ZL = false;
      this.Obf_5819aee9();
   }

   private void ChunkRegionHelper() {
      this.ZL = false;
      this.p = 0;
      this.Obf_5819aee9();
   }

   private void Obf_5819aee9() {
      if (this.t && Lunexheadles.field_1690 != null) {
         int i = this.uAsInt();
         int j;
         if (i >= 0 && Lunexheadles.method_22683() != null) {
            j = GLFW.glfwGetMouseButton(Lunexheadles.method_22683().method_4490(), i) == 1 ? 1 : 0;
         } else {
            j = Lunexheadles.field_1690.field_1904.method_1434() ? 1 : 0;
         }

         Lunexheadles.field_1690.field_1904.method_23481(j != 0);
         this.t = false;
      } else {
         this.t = false;
      }
   }

   private int uAsInt() {
      if (Lunexheadles.field_1690 == null) {
         return -1;
      } else {
         for (int i = 0; i <= 7; i++) {
            if (Lunexheadles.field_1690.field_1904.method_1433(new class_11909(0.0, 0.0, new class_11910(i, 0)))) {
               return i;
            }
         }

         return -1;
      }
   }

   private static void zAsVoid(class_1309 arg0) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null && class_310.field_1687 != null && arg0 != null) {
         class_243 class_243 = class_310.field_1724.method_33571();
         class_243 class_243x = arg0.method_33571().method_1020(class_243);
         double d0 = class_243x.method_1033();
         if (!(d0 < 0.01)) {
            class_243 class_243xx = class_243x.method_1029();

            for (double PDoubleOps = 0.5; PDoubleOps < d0; PDoubleOps += 0.5) {
               class_243 class_243xxx = class_243.method_1019(class_243xx.method_1021(PDoubleOps));
               class_2338 class_2338 = new class_2338(
                  (int)Math.floor(class_243xxx.field_1352), (int)Math.floor(class_243xxx.field_1351), (int)Math.floor(class_243xxx.field_1350)
               );
               if (!class_310.field_1687.method_22347(class_2338)) {
                  class_310.field_1724.field_3944.method_52787(new class_2846(class_2847.field_12968, class_2338, class_2350.field_11036));
                  class_310.field_1724.field_3944.method_52787(new class_2846(class_2847.field_12971, class_2338, class_2350.field_11036));
               }
            }
         }
      }
   }

   private void qAsVoid(RotationAngles arg1) {
      if (Lunexheadles.field_1755 == null && !ModuleKeyBinding.NAsBoolean("Freelook") && !ModuleKeyBinding.NAsBoolean("Freecam")) {
         AuraCombatState.jAsVoid(AuraCombatState.Type_u.AURA);
      }

      PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.AURA, arg1.n, arg1.m, 1.0);
   }

   private void VAsVoid() {
      AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.AURA);
   }

   private static RotationAngles xAsL6(class_746 arg0) {
      ClientPlayerEntityAccessor clientplayerentityaccessor = (ClientPlayerEntityAccessor)arg0;
      return new RotationAngles(clientplayerentityaccessor.yRotLast(), clientplayerentityaccessor.xRotLast());
   }

   public boolean wAsBoolean() {
      return this.isEnabled() && true ? this.isRuntimeActive() && this.K != null && b_.fAsBoolean(this) : false;
   }

   public boolean DAsBoolean() {
      return this.isEnabled() && true
         ? this.wAsBoolean() && this.X.pAsBoolean("Camera") && this.Zt.pAsBoolean("None") && AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.AURA
         : false;
   }

   public static class_10185 qAsPlayerInput(class_746 arg0, class_10185 arg1) {
      if (A != null && ModuleArmorHud.isEnabled() && true) {
         Aura aura = A;
         if (aura != null && aura.isRuntimeActive() && aura.K != null && arg0 != null) {
            float f = arg1.comp_3159() == arg1.comp_3160() ? 0.0F : (arg1.comp_3159() ? 1.0F : -1.0F);
            byte AuraEffectDispatcher = (byte)(arg1.comp_3165() ? 1 : 0);
            if (aura.ZC.KAsBoolean(arg0)) {
               AuraEffectDispatcher = 0;
            } else if (aura.ZB.pAsBoolean("Keep Sprint") && f > 0.0F && !arg1.comp_3164() && !arg0.field_5976 && !arg0.method_5799() && !arg0.method_5869()) {
               AuraEffectDispatcher = 1;
            } else if (aura.ZB.pAsBoolean("Legit")
               && (arg1.comp_3165() || getMc().field_1690 != null && getMc().field_1690.field_1867.method_1434())
               && f > 0.0F
               && !arg1.comp_3164()
               && !arg0.field_5976) {
               AuraEffectDispatcher = 1;
            }

            class_10185 class_10185 = new class_10185(
               arg1.comp_3159(), arg1.comp_3160(), arg1.comp_3161(), arg1.comp_3162(), arg1.comp_3163(), arg1.comp_3164(), AuraEffectDispatcher != 0
            );
            if (AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.AURA) {
               double d0 = aura.K.method_23317() - arg0.method_23317();
               double PDoubleOps = aura.K.method_23321() - arg0.method_23321();
               double d2 = class_3532.method_15338(Math.toDegrees(Math.atan2(PDoubleOps, d0)) - 90.0);
               class_10185 = aura.mAsPlayerInput(
                  arg0.field_3913, class_10185, arg0.method_36454(), aura.X.pAsBoolean("Camera") ? FAsFloat() : arg0.method_36454(), d2
               );
            }

            return class_10185;
         } else {
            return arg1;
         }
      } else {
         return arg1;
      }
   }

   public class_10185 mAsPlayerInput(class_744 arg1, class_10185 arg2, float arg3, float arg4, double arg5) {
      if (!this.isEnabled() || false) {
         return arg2;
      } else if (!this.X.pAsBoolean("Target") && !this.Zt.pAsBoolean("None")) {
         float f = arg2.comp_3159() == arg2.comp_3160() ? 0.0F : (arg2.comp_3159() ? 1.0F : -1.0F);
         float f1 = arg2.comp_3161() == arg2.comp_3162() ? 0.0F : (arg2.comp_3161() ? 1.0F : -1.0F);
         if (f == 0.0F && f1 == 0.0F) {
            return arg2;
         } else {
            double d0 = this.Zt.pAsBoolean("Targeted") && f > 0.0F && f1 == 0.0F ? arg5 : class_3532.method_15338(Math.toDegrees(rAsDouble(arg4, f, f1)));
            float[] afloat = sAsFloatArray(d0, arg3);
            arg1.field_55868 = new class_241(afloat[1], afloat[0]).method_35581();
            return new class_10185(afloat[0] > 0.0F, afloat[0] < 0.0F, afloat[1] > 0.0F, afloat[1] < 0.0F, arg2.comp_3163(), arg2.comp_3164(), arg2.comp_3165());
         }
      } else {
         return arg2;
      }
   }

   public static double rAsDouble(float arg0, float arg1, float arg2) {
      if (arg1 < 0.0F) {
         arg0 += 180.0F;
      }

      float f = 1.0F;
      if (arg1 < 0.0F) {
         f = -0.5F;
      }

      if (arg1 > 0.0F) {
         f = 0.5F;
      }

      if (arg2 > 0.0F) {
         arg0 -= 90.0F * f;
      }

      if (arg2 < 0.0F) {
         arg0 += 90.0F * f;
      }

      return Math.toRadians(arg0);
   }

   public static float[] sAsFloatArray(double arg0, float arg2) {
      double d0 = class_3532.method_15338(arg0 - arg2);
      if (d0 >= -22.5 && d0 <= 22.5) {
         return new float[]{1.0F, 0.0F};
      } else if (d0 > 22.5 && d0 <= 67.5) {
         return new float[]{1.0F, -1.0F};
      } else if (d0 > 67.5 && d0 <= 112.5) {
         return new float[]{0.0F, -1.0F};
      } else if (d0 > 112.5 && d0 <= 157.5) {
         return new float[]{-1.0F, -1.0F};
      } else if (d0 > 157.5 || d0 <= -157.5) {
         return new float[]{-1.0F, 0.0F};
      } else if (d0 < -22.5 && d0 >= -67.5) {
         return new float[]{1.0F, 1.0F};
      } else {
         return d0 < -67.5 && d0 >= -112.5 ? new float[]{0.0F, 1.0F} : new float[]{-1.0F, 1.0F};
      }
   }

   public static boolean WAsBoolean() {
      if (A != null && ModuleArmorHud.isEnabled() && true) {
         Aura aura = A;
         return aura != null && aura.isRuntimeActive() && aura.L.getValue() && rAsClientPlayerEntity() != null && (aura.ZL || aura.p > 0);
      } else {
         return false;
      }
   }

   public float BAsFloat(float arg1, float arg2) {
      if (!this.isEnabled() || false) {
         return arg1;
      } else if (!this.wAsBoolean()) {
         return arg1;
      } else if (this.HAsBoolean()) {
         float f = class_3532.method_15393(FAsFloat() - arg1);
         return Math.abs(f) > 0.5F ? arg1 + f * 0.45F : FAsFloat();
      } else {
         boolean flag = this.k.pAsBoolean("Normal");
         return WAsFloat(arg1, arg2, flag ? 35.0F : 50.0F, flag ? 0.25F : 0.3F);
      }
   }

   public static float WAsFloat(float arg0, float arg1, float arg2, float arg3) {
      float f = class_3532.method_15393(arg1 - arg0);
      if (Math.abs(f) <= arg2) {
         return arg0;
      } else {
         float f1 = f < 0.0F ? arg1 + arg2 : arg1 - arg2;
         return arg0 + class_3532.method_15393(f1 - arg0) * arg3;
      }
   }

   private boolean HAsBoolean() {
      class_746 class_746 = rAsClientPlayerEntity();
      if (this.X.pAsBoolean("Camera") && this.Zt.pAsBoolean("Targeted") && class_746 != null && class_746.field_3913 != null && this.K != null) {
         class_241 class_241 = class_746.field_3913.method_3128();
         if (!(class_241.field_1342 <= 0.0F) && !(Math.abs(class_241.field_1343) > 0.05F)) {
            float f = class_3532.method_15393(
               (float)Math.toDegrees(Math.atan2(this.K.method_23321() - class_746.method_23321(), this.K.method_23317() - class_746.method_23317())) - 90.0F
            );
            return Math.abs(class_3532.method_15393(f - FAsFloat())) <= 15.0F;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static class_746 rAsClientPlayerEntity() {
      return getMc().field_1724;
   }

   public static boolean rAsBoolean() {
      if (A != null && ModuleArmorHud.isEnabled() && true) {
         Aura aura = A;
         return aura != null && aura.isRuntimeActive() && Y;
      } else {
         return false;
      }
   }

   public static float FAsFloat() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return gAsBoolean()
         ? AuraCombatState.sAsFloatArray(AuraCombatState.JAsFloat(), AuraCombatState.mAsFloat(), class_310.field_1690.method_31044().method_31035())[0]
         : class_310.field_1724.method_36454();
   }

   private static boolean gAsBoolean() {
      AuraCombatState.Type_u AuraCombatState$type_u = AuraCombatState.AuraCombatState();
      return AuraCombatState$type_u == AuraCombatState.Type_u.AURA || AuraCombatState$type_u == AuraCombatState.Type_u.MACE;
   }

   public static float KAsFloat() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      return gAsBoolean()
         ? AuraCombatState.sAsFloatArray(AuraCombatState.JAsFloat(), AuraCombatState.mAsFloat(), class_310.field_1690.method_31044().method_31035())[1]
         : class_310.field_1724.method_36455();
   }

   public static class_243 YAsVec3d() {
      return Lk.MAsVec3d(FAsFloat(), KAsFloat());
   }

   public class_1309 hAsLivingEntity() {
      if (this.isEnabled() && true) {
         return this.isRuntimeActive() ? this.K : null;
      } else {
         return null;
      }
   }

   public double zAsDouble() {
      return this.P.getValue();
   }

   public double uAsDouble() {
      return b_.MAsDouble(this.vAsDouble());
   }

   private double vAsDouble() {
      return Math.max(0.0, this.n.getValue() - this.I.getValue());
   }

   public boolean XAsBoolean() {
      return this.isEnabled() && true
         ? this.isOperational() && this.isInGame() && Lunexheadles.field_1755 == null && this.i.getValue() && this.mAsBoolean()
         : false;
   }

   public float JAsFloat() {
      return this.J.getValue().floatValue();
   }

   public boolean eAsBoolean() {
      return this.Zq.getValue();
   }

   public boolean qAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive() && this.K != null && this.M.getValue() && b_.jAsBoolean() && this.mAsBoolean()
         : false;
   }

   public float GAsFloat() {
      return this.U.getValue().floatValue();
   }

   public double sAsDouble() {
      return this.Zw.getValue();
   }

   public boolean TAsBoolean() {
      return this.N.getValue();
   }

   public boolean LAsBoolean() {
      return this.G.getValue();
   }

   public boolean pAsBoolean() {
      return this.C.getValue();
   }

   public String SAsString() {
      if (this.K != null && Lunexheadles.field_1724 != null) {
         String s = b_.MAsString(this.K, this.vAsDouble(), Lunexheadles.field_1724.method_5720());
         return "range".equals(s) ? "Outside reach" : (s == null ? "Valid attack ray" : "Inside reach: " + s);
      } else {
         return "No lock";
      }
   }

   @Override
   public String getStatus() {
      return this.b;
   }

   private void xAsVoid(String arg1) {
      ClientLog.XVoidOps("Aura", arg1);
   }

   public static void bAsVoid(class_746 arg0, String arg1) {
      Aura aura = A;
      if (aura != null && aura.isRuntimeActive() && aura.K != null && arg0 != null) {
         if (arg1.equals("jump-before")) {
            if (aura.B <= 0) {
               return;
            }

            aura.B--;
            aura.y = arg0.field_6012 + 16;
         }

         if (arg0.field_6012 <= aura.y) {
            class_10185 class_10185 = arg0.field_3913.field_54155;
            class_241 class_241 = arg0.field_3913.method_3128();
            class_243 class_243 = arg0.method_18798();
            RotationAngles rotationangles = xAsL6(arg0);
            class_315 class_315 = getMc().field_1690;
            class_10185 class_10185x = new class_10185(
               class_315.field_1894.method_1434(),
               class_315.field_1881.method_1434(),
               class_315.field_1913.method_1434(),
               class_315.field_1849.method_1434(),
               class_315.field_1903.method_1434(),
               class_315.field_1832.method_1434(),
               class_315.field_1867.method_1434()
            );
            ClientLog.GenericVoidOps(
               "AuraMovement",
               String.format(
                  Locale.ROOT,
                  "%s tick=%d mode=%s/%s/%s reference=%s target=%d ground=%s sprint=%s sprintReportMatches=%s reset=%s yaw=%.4f sentYaw=%.4f keys=%s physical=%s input=(%.5f,%.5f) pos=(%.6f,%.6f,%.6f) velocity=(%.6f,%.6f,%.6f) fall=%.5f orbit=%s",
                  arg1,
                  arg0.field_6012,
                  aura.ZE.getValue(),
                  aura.Zt.getValue(),
                  aura.ZB.getValue(),
                  aura.X.getValue(),
                  aura.K.method_5628(),
                  arg0.method_24828(),
                  arg0.method_5624(),
                  EntityPacketProjection.mAsBoolean(arg0.method_5624()),
                  Y,
                  arg0.method_36454(),
                  rotationangles.n,
                  class_10185,
                  class_10185x,
                  class_241.field_1343,
                  class_241.field_1342,
                  arg0.method_23317(),
                  arg0.method_23318(),
                  arg0.method_23321(),
                  class_243.field_1352,
                  class_243.field_1351,
                  class_243.field_1350,
                  arg0.field_6017,
                  TargetStrafe.yAsBoolean()
               )
            );
         }
      }
   }

   public static class_10185 DAsPlayerInput(class_10185 arg0) {
      return PlayerActionHandler.cAsPlayerInput(arg0);
   }
}

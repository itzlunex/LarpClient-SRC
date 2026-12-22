package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayerEntityAccessor;
import lol.lunexsolutions.ActionOwnership;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ServerBrandMatcher;
import lol.lunexsolutions.b_;
import lol.lunexsolutions.PlayerStateCheck;
import lol.lunexsolutions.BoxOptionalMath;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.Pg;
import lol.lunexsolutions.PlayerActionHandler;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_5134;
import net.minecraft.class_5321;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9362;

public final class Mace extends Module {
   private static Mace t;
   private final BooleanSetting W = this.addSetting(pAsBooleanSetting("auto-swap", "Auto Swap", "Select a mace immediately before a smash hit", true));
   private final ModeSetting v = this.addSetting(
      QAsModeSetting("pick", "Pick", "Prefer damage or a Wind Burst mace for smash hits", "Damage", "Damage", "Wind Burst")
   );
   private final BooleanSetting K = this.addSetting(
      pAsBooleanSetting(
         "breach-swap",
         "Breach Swap",
         "Use a Breach mace for ordinary hits when expected damage improves by 15%. Skipped on Paper servers, which reset the charge on a swap",
         false
      )
   );
   private final BooleanSetting m = this.addSetting(pAsBooleanSetting("swap-back", "Swap Back", "Return to the previous hotbar slot after the attack", true));
   private final BooleanSetting Q = this.addSetting(
      pAsBooleanSetting("smash-assist", "Smash Assist", "Attack the enemy under the crosshair during a qualifying fall", false)
   );
   private final ModeSetting F = this.addSetting(
      QAsModeSetting("smash-timing", "Smash Timing", "Delay while the next movement step can still reach the target", "Delayed", "Direct", "Delayed")
   );
   private final NumberSetting i = this.addSetting(new NumberSetting("min-fall", "Minimum fall distance for automatic smash hits", 3.0, 1.5, 30.0, 0.5) {
      @Override
      public String getDisplayName() {
         return "Min Fall";
      }
   });
   private final BooleanSetting H = this.addSetting(pAsBooleanSetting("mobs", "Mobs", "Allow smash assistance against non-player enemies", false));
   private final BooleanSetting Y = this.addSetting(
      pAsBooleanSetting("silent-aim", "Silent Aim", "Turn toward a nearby enemy and smash it during a fall while your view stays free", false)
   );
   private final NumberSetting o = this.addSetting(
      DAsNumberSetting("aim-range", "Aim Range", "Distance AtEStateHelper which Silent Aim starts turning toward an enemy", 6.0, 3.0, 10.0, 0.5)
   );
   private final NumberSetting c = this.addSetting(
      DAsNumberSetting("turn-speed", "Turn Speed", "Maximum Silent Aim turn in degrees per tick", 60.0, 10.0, 180.0, 5.0)
   );
   private final ModeSetting V = this.addSetting(
      QAsModeSetting(
         "rotation", "Rotation", "Kill Aura rotation engine that turns the player toward the target", "Sloth", "Sloth", "FunTime", "Polar", "Matrix", "Legit"
      )
   );
   private final BooleanSetting x = this.addSetting(
      pAsBooleanSetting("lead-turn", "Lead Turn", "In a fast fall, start turning early enough that the turn finishes before the target is in reach", true)
   );
   private final ModeSetting y = this.addSetting(
      QAsModeSetting(
         "stun-slam",
         "Stun Slam",
         "When a smash target raises a shield, hit it with your best axe to disable the shield, then smash. Same Tick sends both hits AtEStateHelper once; Next Tick smashes a tick later, which Grim's experimental packet order check does not flag",
         "Same Tick",
         "Same Tick",
         "Next Tick",
         "Off"
      )
   );
   private final ModeSetting D = this.addSetting(
      QAsModeSetting(
         "range-ring",
         "Range Ring",
         "Draw Silent Aim's reach on the ground below you: an enemy standing inside the ring is in range. In Air shows it only while you are off the ground",
         "In Air",
         "In Air",
         "Always",
         "Off"
      )
   );
   private final BooleanSetting G = this.addSetting(
      pAsBooleanSetting(
         "target-mark",
         "Target Mark",
         "Outline the enemy Silent Aim is turning toward and mark where your real facing points; green once that facing is on the enemy",
         true
      )
   );
   private final Pg S = new Pg(this);
   private final r f = new r();
   private final c N = new c();
   private final t g = new t();
   private final x A = new x();
   private final p k = new p();
   private h I;
   private boolean e;
   private boolean z;
   private class_746 R;
   private Object h;
   private int l = -2147483648;
   private class_1309 Z;
   private String s = "Waiting";
   private class_1309 a;
   private int b;
   private int X;
   private int j;
   private double d;
   private boolean E;
   private class_1309 T;
   private int n = -2147483648;
   private boolean p;
   private String B = "";
   private String w = "";

   public Mace() {
      super("Mace", "Select a mace for smash hits, with optional smash assistance and Silent Aim", Category.COMBAT, -1);
      t = this;
      this.v.visibleWhen(this.W::getValue);
      this.K.visibleWhen(this.W::getValue);
      this.m.visibleWhen(() -> this.W.getValue() || this.yAsBoolean());
      this.F.visibleWhen(this::yAsBoolean);
      this.i.visibleWhen(this::yAsBoolean);
      this.H.visibleWhen(this::yAsBoolean);
      this.o.visibleWhen(this.Y::getValue);
      this.x.visibleWhen(this.Y::getValue);
      this.c.visibleWhen(this.Y::getValue);
      this.V.visibleWhen(this.Y::getValue);
      this.D.visibleWhen(this.Y::getValue);
      this.G.visibleWhen(this.Y::getValue);
      this.Y.onChanged(arg1 -> this.tAsVoid());
   }

   public static Mace yAsMace() {
      return t;
   }

   @Override
   public String getDisplayName() {
      return "Auto Mace";
   }

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.INTENT;
   }

   private boolean yAsBoolean() {
      return this.Q.getValue() || this.Y.getValue();
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.ModuleKeystrokesHud.VANILLA_INPUT);
   }

   @Override
   public String getStatus() {
      return this.s;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.uAsVoid();
         ClientLog.GenericVoidOps(
            "Mace",
            "Active; autoSwap={}, smashAssist={}, silentAim={}, timing={}, minFall={}, stunSlam={}, leadTurn={}, rangeRing={}, targetMark={}",
            this.W.getValue(),
            this.Q.getValue(),
            this.Y.getValue(),
            this.F.getValue(),
            this.i.getValue(),
            this.y.getValue(),
            this.x.getValue(),
            this.D.getValue(),
            this.G.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.uAsVoid();
      this.tAsVoid();
      this.S.vAsVoid(getMc(), this.m.getValue());
      ClientLog.XVoidOps("Mace", "Disabled or context suspended; hotbar, view and sprint ownership released");
   }

   public static void eAsVoid() {
      if (t != null && t.isEnabled() && true) {
         Mace mace = t;
         if (mace != null && mace.isRuntimeActive()) {
            class_310 class_310 = getMc();
            mace.R = null;
            mace.h = null;
            mace.l = -2147483648;
            if (class_310.field_1724 != null && class_310.field_1724.method_24828()) {
               mace.Obf_5819aee9();
            }

            if (mace.T == null) {
               mace.S.IAsVoid(class_310, mace.m.getValue());
            }
         }
      }
   }

   private void Obf_5819aee9() {
      if (this.E) {
         ClientLog.GenericVoidOps("Mace", "Landed before the server confirmed the smash on {}", xAsString(this.a));
      }

      this.e = this.E = false;
      this.a = null;
      this.j = 0;
      this.T = null;
      this.B = "";
   }

   public void LAsVoid(class_746 arg1, class_1297 arg2) {
      if (this.isEnabled()
         && true
         && this.isRuntimeActive()
         && arg1 == getMc().field_1724
         && arg2 instanceof class_1309 class_1309) {
         boolean flag = class_9362.method_58659(arg1);
         if (this.lAsBoolean(arg1, arg2)) {
            int i = PlayerActionHandler.JAsInt(arg1);
            if (this.S.uAsBoolean(arg1, i)) {
               PlayerActionHandler.wAsVoid(class_1309);
               this.T = class_1309;
               this.n = arg1.field_6012;
               this.p = this.y.pAsBoolean("Same Tick");
               this.s = "Stun Slam";
               ClientLog.GenericVoidOps(
                  "Mace", "Stun Slam on {}: axe slot {} for your hit, smash {}", xAsString(class_1309), i + 1, this.p ? "in the same tick" : "next tick"
               );
            }
         } else if (this.W.getValue()
            && (!PlayerActionHandler.PAsBoolean(class_1309, arg1) || PlayerActionHandler.NAsBoolean(class_1309))
            && (flag || this.K.getValue() && !this.FAsBoolean("Breach Swap"))) {
            int k = this.IntBitOperations(arg1, class_1309, flag);
            if (k >= 0
               && ActionOwnership.uAsBoolean(
                  flag, EAsFloat(arg1, arg1.method_31548().method_5438(k), class_1309), EAsFloat(arg1, arg1.method_6047(), class_1309)
               )) {
               int j = arg1.method_31548().method_67532();
               if (this.S.uAsBoolean(arg1, k) && j != k) {
                  ClientLog.XVoidOps("Mace", "Selected hotbar slot {} for {} hit", k + 1, flag ? "smash" : "Breach");
               }

               if (flag) {
                  this.dAsVoid(arg1, class_1309);
               }
            }
         }
      }
   }

   private boolean FAsBoolean(String arg1) {
      if (!ServerBrandMatcher.YAsBoolean()) {
         return false;
      } else {
         if (!arg1.equals(this.w)) {
            ClientLog.GenericVoidOps("Mace", "{} skipped: {} resets the charge on a swap", arg1, ServerBrandMatcher.AAsString());
         }

         this.w = arg1;
         return true;
      }
   }

   public boolean lAsBoolean(class_746 arg1, class_1297 arg2) {
      if (this.isEnabled() && true) {
         if (this.isRuntimeActive()
            && !this.y.pAsBoolean("Off")
            && arg1 == getMc().field_1724
            && arg2 instanceof class_1657 class_1657
            && !b_.pAsBoolean()
            && class_9362.method_58659(arg1)) {
            ActionOwnership.Type_s actionownership$type_s = ActionOwnership.iAsO3_Type_s(
               this.y.getValue(), PlayerActionHandler.PAsBoolean(class_1657, arg1), PlayerActionHandler.NAsBoolean(class_1657), PlayerActionHandler.JAsInt(arg1) >= 0, this.fAsInt(arg1, class_1657) >= 0
            );
            return actionownership$type_s == ActionOwnership.Type_s.SAME_TICK || actionownership$type_s == ActionOwnership.Type_s.NEXT_TICK;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void wAsVoid(class_746 arg1, class_1297 arg2) {
      if (this.isEnabled()
         && true
         && this.isRuntimeActive()
         && arg2 == this.T
         && this.p
         && this.n == arg1.field_6012) {
         class_1309 class_1309 = this.T;
         this.T = null;
         this.KAsBoolean(getMc(), arg1, class_1309, "Stun Slam smash after your axe hit");
      }
   }

   private boolean KAsBoolean(class_310 arg1, class_746 arg2, class_1309 arg3, String arg4) {
      int i = this.fAsInt(arg2, arg3);
      if (i >= 0 && this.S.uAsBoolean(arg2, i)) {
         boolean flag = b_.DAsBoolean(this, arg3, () -> {
            arg1.field_1761.method_2918(arg2, arg3);
            arg2.method_6104(class_1268.field_5808);
         });
         if (flag) {
            this.dAsVoid(arg2, arg3);
            ClientLog.GenericVoidOps("Mace", "{}: fall {}, mace slot {}", arg4, IAsString(arg2.field_6017), i + 1);
         }

         return flag;
      } else {
         ClientLog.GenericVoidOps("Mace", "{} skipped: no usable mace", arg4);
         return false;
      }
   }

   private int fAsInt(class_746 arg1, class_1309 arg2) {
      if (arg1.method_6047().method_31574(class_1802.field_49814) && !arg1.method_6047().method_63692()) {
         return arg1.method_31548().method_67532();
      } else {
         return this.W.getValue() ? this.IntBitOperations(arg1, arg2, true) : -1;
      }
   }

   private int IntBitOperations(class_746 arg1, class_1309 arg2, boolean arg3) {
      ActionOwnership.Type_g[] aactionownership$type_g = new ActionOwnership.Type_g[class_1661.method_7368()];

      for (int i = 0; i < aactionownership$type_g.length; i++) {
         class_1799 class_1799 = arg1.method_31548().method_5438(i);
         if (class_1799.method_31574(class_1802.field_49814) && !class_1799.method_63692()) {
            int j = vAsInt(class_1799, class_1893.field_50158);
            if (arg3 || j != 0) {
               aactionownership$type_g[i] = new ActionOwnership.Type_g(
                  i, true, false, j, vAsInt(class_1799, class_1893.field_50159), EAsFloat(arg1, class_1799, arg2)
               );
            }
         }
      }

      return ActionOwnership.JAsInt(aactionownership$type_g, arg3, this.v.pAsBoolean("Wind Burst"));
   }

   private static float EAsFloat(class_746 arg0, class_1799 arg1, class_1309 arg2) {
      return ActionOwnership.AAsFloat(
         PlayerActionHandler.DoubleFormatter(arg0.method_6047()),
         PlayerActionHandler.jAsFloat(arg0),
         arg0.field_6017,
         arg1.method_31574(class_1802.field_49814),
         class_9362.method_58659(arg0),
         vAsInt(arg1, class_1893.field_50157),
         PlayerActionHandler.CAsBoolean(arg0, arg2),
         vAsInt(arg1, class_1893.field_9118),
         arg2.method_6096(),
         (float)arg2.method_45325(class_5134.field_23725),
         vAsInt(arg1, class_1893.field_50158)
      );
   }

   private static int vAsInt(class_1799 arg0, class_5321<class_1887> arg1) {
      for (Entry entry : arg0.method_58657().method_57539()) {
         if (((class_6880)entry.getKey()).method_40225(arg1)) {
            return entry.getIntValue();
         }
      }

      return 0;
   }

   @Override
   public void onTick() {
      if (true) {
         boolean flag = this.z;
         this.z = false;
         class_310 class_310 = getMc();
         if (class_310.field_1724 != null) {
            this.bAsVoid(class_310.field_1724);
         }

         this.s = (!(this.e) ? 1 : 0) == 0 ? (this.E ? "Waiting for the server" : "Smash used this fall") : "Waiting";
         if (this.T != null && ((this.p) ? 1 : 0) == 0) {
            this.JDoubleOps(class_310);
         } else {
            this.T = this.p
                  && this.T != null
                  && class_310.field_1724 != null
                  && ((this.n) != (class_310.field_1724.field_6012) ? 1 : 0) == 0
               ? this.T
               : null;
            if (!this.yAsBoolean()) {
               this.tAsVoid();
            } else {
               class_1309 class_1309 = this.Y.getValue() ? this.YAsLivingEntity(class_310) : null;
               if (class_1309 == null) {
                  this.tAsVoid();
               }

               if (PlayerActionHandler.FAsBoolean(class_310, AuraCombatState.Type_u.MACE) && Pg.yAsBoolean(this)) {
                  class_746 class_746 = class_310.field_1724;
                  class_3966 class_3966 = PlayerActionHandler.CAsEntityHitResult(class_310);
                  class_1309 class_1309x = this.eAsLivingEntity(class_746, class_3966, class_1309);
                  int i = class_1309x == null && class_1309 == null ? 0 : 1;
                  String s = ActionOwnership.WAsString(
                     PlayerActionHandler.BAsBoolean(class_746),
                     PlayerActionHandler.BAsBoolean(class_310),
                     PlayerActionHandler.IAsBoolean(class_310),
                     class_1309 == null && PlayerStateCheck.YAsBoolean(),
                     PlayerActionHandler.hAsBoolean(class_310, class_746),
                     class_746.method_18798().field_1351 < 0.0,
                     class_9362.method_58659(class_746),
                     class_746.field_6017,
                     this.i.getValue(),
                     this.e && !this.E,
                     this.E,
                     class_1309x != null && this.fAsInt(class_746, class_1309x) >= 0,
                     class_1309x != null
                  );
                  if (s == null) {
                     this.hAsVoid(class_310, class_746, class_3966, class_1309x, class_1309, flag);
                  } else if (i != 0) {
                     this.pAsVoid(s, class_746, class_1309);
                  }

                  if (class_1309 != null && (!((this.e) ? 1 : 0) != 0 || this.E)) {
                     if (!PlayerActionHandler.BAsBoolean(class_746)) {
                        this.EmptyActionMarker(class_310, class_1309);
                     }
                  } else {
                     this.tAsVoid();
                  }
               } else {
                  this.tAsVoid();
               }
            }
         }
      }
   }

   private class_1309 eAsLivingEntity(class_746 arg1, class_3966 arg2, class_1309 arg3) {
      if (!(arg2 != null && arg2.method_17782() instanceof class_1309 class_1309)) {
         return null;
      } else if (!this.Q.getValue() && class_1309 != arg3) {
         return null;
      } else {
         return PlayerActionHandler.FAsBoolean(arg1, class_1309) && (class_1309 instanceof class_1657 || this.H.getValue()) ? class_1309 : null;
      }
   }

   private void pAsVoid(String arg1, class_746 arg2, class_1309 arg3) {
      if (!arg1.equals(this.B)) {
         this.B = arg1;
         ClientLog.GenericVoidOps(
            "Mace",
            "Smash held: {}; fall {}, speed {}{}",
            arg1,
            IAsString(arg2.field_6017),
            IAsString(arg2.method_18798().field_1351),
            arg3 == null ? "" : ", Silent Aim target " + xAsString(arg3) + " AtEStateHelper " + IAsString(BoxOptionalMath.lAsDouble(arg2.method_33571(), arg3.method_5829()))
         );
      }
   }

   private void hAsVoid(class_310 arg1, class_746 arg2, class_3966 arg3, class_1309 arg4, class_1309 arg5, boolean arg6) {
      this.B = "";
      ActionOwnership.Type_s actionownership$type_s = ActionOwnership.iAsO3_Type_s(
         this.y.getValue(), PlayerActionHandler.PAsBoolean(arg4, arg2), PlayerActionHandler.NAsBoolean(arg4), PlayerActionHandler.JAsInt(arg2) >= 0, this.fAsInt(arg2, arg4) >= 0
      );
      if ((actionownership$type_s != ActionOwnership.Type_s.NEXT_TICK || !PAsBoolean(arg2, arg4))
         && actionownership$type_s != ActionOwnership.Type_s.BREAK_ONLY) {
         if (actionownership$type_s == ActionOwnership.Type_s.NONE && PlayerActionHandler.PAsBoolean(arg4, arg2) && !PlayerActionHandler.NAsBoolean(arg4)) {
            this.pAsVoid("raised shield and no axe in the hotbar", arg2, arg5);
         } else if (this.jAsBoolean(arg2, arg4)) {
            this.z = true;
            this.R = arg2;
            this.h = arg1.field_1687;
            this.l = arg2.field_6012;
            arg2.method_5728(false);
            PlayerActionHandler.uAsVoid(arg1, Math.max(PlayerActionHandler.kAsInt(arg1), 1));
            this.s = "Delaying smash";
            if (!arg6) {
               ClientLog.XVoidOps("Mace", "Delaying smash while the predicted next step remains in reach");
            }
         } else if (actionownership$type_s != ActionOwnership.Type_s.NONE) {
            this.TextStyleHelper(arg1, arg2, arg4, actionownership$type_s);
         } else {
            int i = this.fAsInt(arg2, arg4);
            if (i == arg2.method_31548().method_67532() || this.S.uAsBoolean(arg2, i)) {
               if (PlayerActionHandler.MAsBoolean(arg1, arg3)) {
                  this.dAsVoid(arg2, arg4);
                  PlayerActionHandler.DAsVoid(arg1);
                  ClientLog.GenericVoidOps(
                     "Mace",
                     "Smash sent on {}: fall {}, speed {}, silent={}",
                     xAsString(arg4),
                     IAsString(arg2.field_6017),
                     IAsString(arg2.method_18798().field_1351),
                     arg4 == arg5
                  );
               } else {
                  ClientLog.GenericVoidOps("Mace", "Smash attack refused by the client gate on {}", xAsString(arg4));
               }
            }
         }
      } else {
         this.TextStyleHelper(arg1, arg2, arg4, actionownership$type_s);
      }
   }

   private void TextStyleHelper(class_310 arg1, class_746 arg2, class_1309 arg3, ActionOwnership.Type_s arg4) {
      int i = PlayerActionHandler.JAsInt(arg2);
      int j = this.fAsInt(arg2, arg3);
      if (this.S.uAsBoolean(arg2, i)) {
         int k = arg4 == ActionOwnership.Type_s.SAME_TICK ? 1 : 0;
         boolean flag = b_.WAsBoolean(this, arg3, () -> {
            arg1.field_1761.method_2918(arg2, arg3);
            arg2.method_6104(class_1268.field_5808);
            PlayerActionHandler.wAsVoid(arg3);
            if (k != 0 && this.S.uAsBoolean(arg2, j)) {
               arg1.field_1761.method_2918(arg2, arg3);
               arg2.method_6104(class_1268.field_5808);
            }
         });
         if (!flag) {
            this.S.vAsVoid(arg1, true);
            ClientLog.GenericVoidOps("Mace", "Stun Slam refused: this tick's attack belongs to another owner");
         } else {
            PlayerActionHandler.DAsVoid(arg1);
            if (k != 0) {
               this.dAsVoid(arg2, arg3);
               this.s = "Stun Slam";
               ClientLog.GenericVoidOps(
                  "Mace", "Stun Slam on {}: axe slot {} then mace slot {} in one tick, fall {}", xAsString(arg3), i + 1, j + 1, IAsString(arg2.field_6017)
               );
            } else if (arg4 == ActionOwnership.Type_s.NEXT_TICK) {
               this.T = arg3;
               this.n = arg2.field_6012;
               this.p = false;
               this.s = "Stun Slam";
               ClientLog.GenericVoidOps("Mace", "Stun Slam on {}: axe slot {} now, smash next tick", xAsString(arg3), i + 1);
            } else {
               this.s = "Shield break hit";
               ClientLog.GenericVoidOps("Mace", "Shield break hit on {} with axe slot {}; no mace for the smash", xAsString(arg3), i + 1);
            }
         }
      }
   }

   private void JDoubleOps(class_310 arg1) {
      class_746 class_746 = arg1.field_1724;
      class_1309 class_1309 = this.T;
      if (class_746 != null && class_746.field_6012 == this.n + 1) {
         this.T = null;
         class_3966 class_3966 = PlayerActionHandler.CAsEntityHitResult(arg1);
         if (class_3966 != null && class_3966.method_17782() == class_1309 && class_9362.method_58659(class_746) && !class_746.method_24828()) {
            int i = this.fAsInt(class_746, class_1309);
            if (i >= 0 && this.S.uAsBoolean(class_746, i)) {
               boolean flag = b_.WAsBoolean(this, class_1309, () -> {
                  arg1.field_1761.method_2918(class_746, class_1309);
                  class_746.method_6104(class_1268.field_5808);
               });
               if (flag) {
                  this.dAsVoid(class_746, class_1309);
                  PlayerActionHandler.DAsVoid(arg1);
                  ClientLog.GenericVoidOps("Mace", "Stun Slam smash on {} one tick after the axe: fall {}", xAsString(class_1309), IAsString(class_746.field_6017));
               } else {
                  ClientLog.GenericVoidOps("Mace", "Next Tick smash on {} refused: this tick's attack belongs to another owner", xAsString(class_1309));
               }
            } else {
               this.S.vAsVoid(arg1, this.m.getValue());
            }
         } else {
            ClientLog.GenericVoidOps(
               "Mace",
               "Next Tick smash on {} skipped: {}",
               xAsString(class_1309),
               class_746.method_24828() ? "landed" : (!class_9362.method_58659(class_746) ? "fall ended" : "facing left the target")
            );
            this.S.vAsVoid(arg1, this.m.getValue());
         }
      } else if (class_746 == null || class_746.field_6012 > this.n + 1) {
         this.T = null;
         this.S.vAsVoid(arg1, this.m.getValue());
      }
   }

   private void dAsVoid(class_746 arg1, class_1309 arg2) {
      this.e = this.E = true;
      this.a = arg2;
      this.b = arg1.field_6012;
      this.X = arg2.field_6235;
      this.d = arg1.method_18798().field_1351;
      this.s = "Waiting for the server";
   }

   private void bAsVoid(class_746 arg1) {
      if (this.E && this.a != null) {
         if (ActionOwnership.tAsBoolean(this.d, arg1.method_18798().field_1351, this.X, this.a.field_6235)) {
            this.E = false;
            ClientLog.GenericVoidOps("Mace", "Smash confirmed on {} after {} ticks", xAsString(this.a), arg1.field_6012 - this.b);
         } else if (arg1.field_6012 - this.b >= ActionOwnership.Obf_fb0f88b2(this.xAsInt(arg1))) {
            this.E = false;
            if (this.j < 1 && !arg1.method_24828() && class_9362.method_58659(arg1)) {
               this.j++;
               this.e = false;
               ClientLog.GenericVoidOps(
                  "Mace", "No server confirmation for the smash on {} after {} ticks; retrying once this fall", xAsString(this.a), arg1.field_6012 - this.b
               );
            } else {
               ClientLog.GenericVoidOps(
                  "Mace", "No server confirmation for the smash on {}; not retrying ({})", xAsString(this.a), this.j >= 1 ? "already retried" : "fall ended"
               );
            }
         }
      }
   }

   private int xAsInt(class_746 arg1) {
      class_634 class_634 = getMc().method_1562();
      class_640 class_640 = class_634 == null ? null : class_634.method_2871(arg1.method_5667());
      return class_640 == null ? 0 : Math.round(class_640.method_2959() / 50.0F);
   }

   private class_1309 YAsLivingEntity(class_310 arg1) {
      class_746 class_746 = arg1.field_1724;
      if (class_746 != null
         && arg1.field_1687 != null
         && (!this.e || this.E)
         && !class_746.method_24828()
         && !(class_746.method_18798().field_1351 >= 0.0)
         && AuraCombatState.fAsBoolean(AuraCombatState.Type_u.MACE)) {
         if (this.Z != null && this.nAsBoolean(class_746, this.Z, this.DoubleFormatter(class_746, this.Z))) {
            return this.Z;
         } else {
            class_243 class_243 = class_746.method_33571();
            double d0 = 16.0;
            class_1309 class_1309 = null;
            double PDoubleOps = 1.7976931348623157E308;

            for (class_1297 class_1297 : arg1.field_1687
               .method_8333(class_746, class_746.method_5829().method_1014(Math.max(this.o.getValue(), d0)), arg0 -> arg0 instanceof class_1309)) {
               class_1309 class_1309x = (class_1309)class_1297;
               double d2 = BoxOptionalMath.lAsDouble(class_243, class_1309x.method_5829());
               if (d2 < PDoubleOps && this.nAsBoolean(class_746, class_1309x, this.DoubleFormatter(class_746, class_1309x))) {
                  class_1309 = class_1309x;
                  PDoubleOps = d2;
               }
            }

            return class_1309;
         }
      } else {
         return null;
      }
   }

   private double DoubleFormatter(class_746 arg1, class_1309 arg2) {
      RotationAngles rotationangles = new RotationAngles(arg1.method_36454(), arg1.method_36455());
      int i = this.nAsH().ticksToReach(rotationangles, Lk.XAsL6(eAsVec3d(arg1, arg2)));
      return ActionOwnership.lAsDouble(this.o.getValue(), this.x.getValue(), -arg1.method_18798().field_1351, i, arg1.method_55755());
   }

   public double YAsDouble(class_746 arg1) {
      if (this.isEnabled() && true) {
         if (!this.isRuntimeActive() || !this.Y.getValue() || arg1 == null || this.D.pAsBoolean("Off") || this.D.pAsBoolean("In Air") && arg1.method_24828()) {
            return 0.0;
         } else {
            RotationAngles rotationangles = new RotationAngles(arg1.method_36454(), arg1.method_36455());
            int i = this.nAsH().ticksToReach(rotationangles, new RotationAngles(arg1.method_36454(), 90.0F));
            return ActionOwnership.lAsDouble(this.o.getValue(), this.x.getValue(), -arg1.method_18798().field_1351, i, arg1.method_55755());
         }
      } else {
         return 0.0;
      }
   }

   public class_1309 JAsLivingEntity() {
      if (this.isEnabled() && true) {
         return this.G.getValue() && this.rAsBoolean() ? this.Z : null;
      } else {
         return null;
      }
   }

   private boolean nAsBoolean(class_746 arg1, class_1309 arg2, double arg3) {
      class_243 class_243 = arg1.method_33571();
      return PlayerActionHandler.FAsBoolean(arg1, arg2)
         && (arg2 instanceof class_1657 || this.H.getValue())
         && BoxOptionalMath.lAsDouble(class_243, arg2.method_5829()) <= arg3
         && this.aAsBoolean(arg1, arg2)
         && PlayerActionHandler.WAsBoolean(arg1, class_243, eAsVec3d(arg1, arg2));
   }

   private static class_243 eAsVec3d(class_746 arg0, class_1309 arg1) {
      class_238 class_238 = arg1.method_5829();
      class_243 class_243 = arg0.method_33571();
      class_238 class_238x = class_238.method_35580(
         Math.min(0.1, class_238.method_17939() * 0.25), Math.min(0.1, class_238.method_17940() * 0.25), Math.min(0.1, class_238.method_17941() * 0.25)
      );
      class_243 class_243x = new class_243(
         Math.clamp(class_243.field_1352, class_238x.field_1323, class_238x.field_1320),
         Math.clamp(class_243.field_1351, class_238x.field_1322, class_238x.field_1325),
         Math.clamp(class_243.field_1350, class_238x.field_1321, class_238x.field_1324)
      );
      class_243 class_243xx = new class_243(
         class_238.method_1005().field_1352, class_238.field_1322 + class_238.method_17940() * 0.6, class_238.method_1005().field_1350
      );
      return b_.nAsOptional(arg1, arg0.method_55755(), class_243xx, lol.lunexsolutions.PetSpriteBatch.sAsVec3d(class_238, class_243x)).orElse(class_243xx);
   }

   private h nAsH() {
      String sx = this.V.getValue();

      return (h)(switch (sx) {
         case "FunTime" -> this.N;
         case "Polar" -> this.g;
         case "Matrix" -> this.A;
         case "Legit" -> this.k;
         default -> this.f;
      });
   }

   private void EmptyActionMarker(class_310 arg1, class_1309 arg2) {
      class_746 class_746 = arg1.field_1724;
      if (!b_.nAsBoolean(this)) {
         this.tAsVoid();
      } else {
         h h = this.nAsH();
         if (h != this.I) {
            if (this.I != null) {
               this.I.reset();
            }

            this.I = h;
         }

         class_238 class_238 = arg2.method_5829();
         if (arg2 != this.Z) {
            this.I.targetChanged(arg2);
            ClientLog.GenericVoidOps(
               "Mace",
               "Silent Aim target {} AtEStateHelper {} blocks, falling {} blocks/tick, rotation={}",
               xAsString(arg2),
               IAsString(BoxOptionalMath.lAsDouble(class_746.method_33571(), class_238)),
               IAsString(-class_746.method_18798().field_1351),
               this.V.getValue()
            );
         }

         this.Z = arg2;
         AuraCombatState.jAsVoid(AuraCombatState.Type_u.MACE);
         if (AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.MACE) {
            this.Z = null;
         } else {
            RotationAngles rotationangles = new RotationAngles(class_746.method_36454(), class_746.method_36455());
            double d0 = class_746.method_55755();
            int i = BoxOptionalMath.lAsDouble(class_746.method_33571(), class_238) <= d0 ? 1 : 0;
            ClientPlayerEntityAccessor clientplayerentityaccessor = (ClientPlayerEntityAccessor)class_746;
            boolean flag = lol.lunexsolutions.module.ModuleYawLock.BAsBoolean(
               class_746,
               class_238.method_1014(arg2.method_5871()),
               clientplayerentityaccessor.yRotLast(),
               clientplayerentityaccessor.xRotLast(),
               d0 + 1.0,
               false
            );
            RotationAngles rotationangles1 = this.I.rotate(rotationangles, Lk.XAsL6(eAsVec3d(class_746, arg2)), arg2, i != 0, flag);
            float[] afloat = lol.lunexsolutions.PetTrailSpline.JAsFloatArray(rotationangles.n, rotationangles.m, rotationangles1.n, rotationangles1.m, this.c.getValue());
            rotationangles1 = new RotationAngles(afloat[0], afloat[1]);
            rotationangles1 = this.I == this.k ? this.k.vAsL6(rotationangles, rotationangles1) : Lk.UAsL6(rotationangles, rotationangles1);
            PlayerStateCheck.RAsVoid(this, PlayerStateCheck.Type_s.MACE, rotationangles1.n, rotationangles1.m, 1.0);
            if (!PlayerStateCheck.CAsBoolean(PlayerStateCheck.Type_s.MACE)) {
               ClientLog.XVoidOps("Mace", "Silent Aim yielded to a higher rotation owner");
               this.tAsVoid();
            } else if (!this.z) {
               this.s = "Silent aim";
            }
         }
      }
   }

   private void tAsVoid() {
      if (this.Z != null && this.I != null) {
         this.I.reset();
      }

      this.Z = null;
      AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.MACE);
   }

   public float UAsFloat(float arg1, float arg2) {
      if (this.isEnabled() && true) {
         return this.rAsBoolean() ? Aura.WAsFloat(arg1, arg2, 35.0F, 0.25F) : arg1;
      } else {
         return arg1;
      }
   }

   public boolean rAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive() && this.Y.getValue() && this.Z != null && this.Z.method_5805() && !this.Z.method_31481() && b_.fAsBoolean(this)
         : false;
   }

   public void jAsVoid() {
      if (this.isEnabled() && true) {
         this.e = true;
         this.s = "Smash used this fall";
      }
   }

   public boolean aAsBoolean(class_746 arg1, class_1309 arg2) {
      if (this.isEnabled() && true) {
         boolean flag = arg1.method_6047().method_31574(class_1802.field_49814);
         int i = !flag
               && this.W.getValue()
               && this.isRuntimeActive()
               && !this.e
               && class_9362.method_58659(arg1)
               && arg1.field_6017 >= this.i.getValue()
               && this.IntBitOperations(arg1, arg2, true) >= 0
            ? 1
            : 0;
         return ActionOwnership.TAsBoolean(
            this.isRuntimeActive(), this.e, class_9362.method_58659(arg1), arg1.field_6017, this.i.getValue(), flag, this.W.getValue(), i != 0
         );
      } else {
         return false;
      }
   }

   public boolean jAsBoolean(class_746 arg1, class_1309 arg2) {
      return this.isEnabled() && true
         ? ActionOwnership.wAsBoolean(
            PAsBoolean(arg1, arg2), this.F.pAsBoolean("Delayed"), PlayerActionHandler.jAsFloat(arg1), arg1.method_7261(1.5F), arg2.field_6235, arg1.method_5624()
         )
         : false;
   }

   private static boolean PAsBoolean(class_746 arg0, class_1309 arg1) {
      class_243 class_243 = arg0.method_18798();
      return ActionOwnership.bAsBoolean(
         arg0.method_73183().method_8587(arg0, arg0.method_5829().method_997(class_243)),
         arg0.method_55755(),
         arg0.method_33571(),
         class_243,
         arg1.method_5829(),
         arg1.method_73189().method_1023(arg1.field_6014, arg1.field_6036, arg1.field_5969),
         arg1.method_5871(),
         arg0.method_5828(1.0F),
         (var1x, var2x) -> PlayerActionHandler.WAsBoolean(arg0, var1x, var2x)
      );
   }

   public static boolean uAsBoolean() {
      if (t != null && t.isEnabled() && true) {
         Mace mace = t;
         if (mace != null && mace.isRuntimeActive() && mace.yAsBoolean()) {
            class_310 class_310 = getMc();
            if (class_310.field_1724 == null) {
               return false;
            } else {
               return AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.MACE
                  ? true
                  : class_310.field_1724 == mace.R
                     && class_310.field_1687 == mace.h
                     && class_310.field_1755 == null
                     && class_310.field_1724.field_6012 >= mace.l
                     && (long)class_310.field_1724.field_6012 - mace.l <= 1L;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static class_10185 TAsPlayerInput(class_746 arg0, class_10185 arg1) {
      if (t != null && t.isEnabled() && true) {
         Mace mace = t;
         if (mace != null && mace.isRuntimeActive() && arg0 != null && arg0 == getMc().field_1724 && AuraCombatState.AuraCombatState() == AuraCombatState.Type_u.MACE) {
            if (arg0.method_5624()) {
               arg0.method_5728(false);
               ClientLog.XVoidOps("Mace", "Silent Aim lock released sprint");
            }

            return PlayerActionHandler.cAsPlayerInput(arg1);
         } else {
            return arg1;
         }
      } else {
         return arg1;
      }
   }

   private void uAsVoid() {
      this.e = this.E = false;
      this.z = false;
      this.a = null;
      this.j = 0;
      this.T = null;
      this.B = "";
      this.R = null;
      this.h = null;
      this.l = -2147483648;
      this.s = "Waiting";
   }

   private static String xAsString(class_1297 arg0) {
      return arg0 == null ? "?" : arg0.method_5477().getString();
   }

   private static String IAsString(double arg0) {
      return String.format(Locale.ROOT, "%.2f", arg0);
   }

   private static BooleanSetting pAsBooleanSetting(String arg0, String arg1, String arg2, boolean arg3) {
      return new BooleanSetting(arg0, arg2, arg3) {
         @Override
         public String getDisplayName() {
            return arg1;
         }
      };
   }

   private static NumberSetting DAsNumberSetting(String arg0, String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return new NumberSetting(arg0, arg2, arg3, arg5, arg7, arg9) {
         @Override
         public String getDisplayName() {
            return arg1;
         }
      };
   }

   private static ModeSetting QAsModeSetting(String arg0, String arg1, String arg2, String arg3, String... arg4) {
      return new ModeSetting(arg0, arg2, arg3, arg4) {
         @Override
         public String getDisplayName() {
            return arg1;
         }
      };
   }
}

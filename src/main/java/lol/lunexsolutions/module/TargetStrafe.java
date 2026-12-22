package lol.lunexsolutions.module;

import lol.lunexsolutions.AutoTunnel;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.ModuleKeyBinding;
import java.util.Set;
import net.minecraft.class_10185;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class TargetStrafe extends Module {
   private static TargetStrafe f;
   private final NumberSetting Y = this.addSetting(new NumberSetting("Speed", "Horizontal orbit speed in blocks per tick", 1.0, 0.1, 1.2, 0.1));
   private final NumberSetting R = this.addSetting(
      new NumberSetting("Radius", "Distance from the target center, capped inside actual attack reach", 1.0, 1.0, 3.0, 0.1)
   );
   private final ModeSetting H = this.addSetting(
      new ModeSetting("Direction", "Starting orbit direction; reverse when the path is blocked", "Clockwise", "Clockwise", "Counterclockwise")
   );
   private final BooleanSetting d = this.addSetting(new BooleanSetting("Auto Jump", "Jump while orbiting when grounded with clear headroom", false));
   private final BooleanSetting r = this.addSetting(
      new BooleanSetting("Avoid Edges", "Require ground below the orbit path; sneak pauses automatic movement", true)
   );
   private class_746 n;
   private class_746 Q;
   private class_638 O;
   private class_1309 N;
   private long i;
   private boolean x;
   private int V = 1;
   private int I;
   private long j;
   private String W = "";
   private String m = "Waiting for Kill Aura";
   private class_10185 w;
   private class_10185 u;
   private class_241 D;
   private class_241 z;

   public TargetStrafe() {
      super("Target Strafe", "Automatically circle Kill Aura's target AtEStateHelper an adjustable speed", Category.MOVEMENT, -1);
      f = this;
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
      return this.isRuntimeActive() ? this.m : "Inactive";
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.RenderKStage();
         this.I = 0;
         this.ItemStackHelper("Waiting for Kill Aura");
         ClientLog.XVoidOps(
            "TargetStrafe",
            "Enabled: speed={} blocks/tick, radius={}, auto jump={}, edge checks={}",
            this.Y.getValue(),
            this.R.getValue(),
            this.d.getValue(),
            this.r.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.RenderKStage();
      this.I = 0;
      this.ItemStackHelper("Inactive");
   }

   private void RenderKStage() {
      this.yAsVoid();
      this.n = null;
      this.O = null;
      this.N = null;
      this.x = false;
      this.W = "";
   }

   private void ItemStackHelper(String arg1) {
      if (!this.m.equals(arg1)) {
         this.jAsVoid(arg1);
      }

      this.m = arg1;
   }

   private void jAsVoid(String arg1) {
      long i = System.nanoTime();
      if (i - this.j >= 1000000000L) {
         ClientLog.XVoidOps("TargetStrafe", "{}", arg1);
         this.j = i;
      }
   }

   @Override
   public void onTick() {
      if (true) {
         this.yAsVoid();
         this.x = false;
         if (((this.I) <= 0 ? 1 : 0) == 0) {
            this.I = ((this.I) - (1));
            this.RenderKStage();
            this.ItemStackHelper("Recovering after position correction");
         } else {
            class_1309 class_1309 = this.ZAsLivingEntity();
            if (class_1309 == null) {
               this.RenderKStage();
            } else {
               if (class_1309 != this.N || ((this.H.getValue().equals(this.W)) != 0 ? 1 : 0) == 0) {
                  this.V = ((this.H.pAsBoolean("Clockwise")) == 0 ? 1 : 0) == 0 ? 1 : -1;
                  this.W = this.H.getValue();
                  this.jAsVoid("Orbit target acquired: entity=" + class_1309.method_5628());
               }

               this.n = Lunexheadles.field_1724;
               this.O = Lunexheadles.field_1687;
               this.i = Lunexheadles.field_1687.method_75260();
               this.N = class_1309;
            }
         }
      }
   }

   private class_1309 ZAsLivingEntity() {
      if (this.isInGame() && ModuleKeyBinding.VAsBoolean() && Lunexheadles.method_1569() && Lunexheadles.field_1755 == null && !Lunexheadles.method_1493()) {
         class_746 class_746 = Lunexheadles.field_1724;
         Fly fly = Fly.bAsFly();
         AirStuck airstuck = AirStuck.zAsAirStuck();
         ElytraMotion elytramotion = ElytraMotion.vAsElytraMotion();
         if ((fly == null || !fly.vAsBoolean())
            && (airstuck == null || !airstuck.wAsBoolean())
            && (elytramotion == null || !elytramotion.ZAsBoolean())
            && AutoTunnel.SAsVec2f() == null
            && AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.AUTOTRAP
            && AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.AUTOWEB
            && AuraCombatState.AuraCombatState() != AuraCombatState.Type_u.AUTOANCHOR) {
            if (class_746.method_5765()
               || class_746.method_7325()
               || class_746.method_31549().field_7479
               || class_746.method_6128()
               || class_746.method_5799()
               || class_746.method_5771()
               || class_746.method_6101()
               || class_746.method_6113()
               || class_746.method_74025()
               || class_746.field_5960
               || class_746.method_6115()
               || class_746.method_18276()
               || class_746.method_5715()
               || Lunexheadles.field_1690.field_1832.method_1434()) {
               this.ItemStackHelper("Paused for player movement or item use");
               return null;
            } else if (class_746.field_6235 > 0) {
               this.ItemStackHelper("Paused for knockback");
               return null;
            } else {
               Aura aura = Aura.fAsAura();
               class_1309 class_1309 = aura == null ? null : aura.hAsLivingEntity();
               if (class_1309 == null) {
                  this.ItemStackHelper("Waiting for Kill Aura target");
                  return null;
               } else if (ZAsDouble(class_746.method_33571(), class_1309.method_5829(), this.R.getValue(), aura.uAsDouble()) <= 0.0) {
                  this.ItemStackHelper("Target is outside vertical attack reach");
                  return null;
               } else {
                  return class_1309;
               }
            }
         } else {
            this.ItemStackHelper("Paused for another movement controller");
            return null;
         }
      } else {
         this.ItemStackHelper("Waiting for gameplay");
         return null;
      }
   }

   private boolean RAsBoolean(class_746 arg1) {
      return this.isRuntimeActive()
         && this.I == 0
         && arg1 != null
         && arg1 == this.n
         && arg1 == getMc().field_1724
         && this.O == Lunexheadles.field_1687
         && this.i == Lunexheadles.field_1687.method_75260()
         && this.N != null
         && this.ZAsLivingEntity() == this.N;
   }

   public static boolean HAsBoolean() {
      if (f != null && f.isEnabled() && true) {
         TargetStrafe targetstrafe = f;
         if (targetstrafe == null) {
            return false;
         } else {
            try {
               return targetstrafe.RAsBoolean(getMc().field_1724);
            } catch (RuntimeException runtimeexception) {
               targetstrafe.ItemStackHelper("movement ownership", runtimeexception);
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public static class_10185 HAsPlayerInput(class_746 arg0, class_10185 arg1) {
      if (f != null && f.isEnabled() && true) {
         TargetStrafe targetstrafe = f;
         if (targetstrafe == null) {
            return arg1;
         } else {
            try {
               if (!targetstrafe.RAsBoolean(arg0)) {
                  return arg1;
               } else if (arg1.comp_3164()) {
                  targetstrafe.RenderKStage();
                  targetstrafe.ItemStackHelper("Paused for sneak input");
                  return arg1;
               } else {
                  class_243 class_243 = targetstrafe.EAsVec3d();
                  class_241 class_241 = HAsVec2f(class_243, arg0.method_36454());
                  int i = class_243.method_1027() > 0.0
                        && targetstrafe.d.getValue()
                        && arg0.method_24828()
                        && arg0.method_18798().field_1351 <= 0.0
                        && !arg0.method_31549().field_7478
                        && Lunexheadles.field_1687.method_8587(arg0, arg0.method_5829().method_1012(0.0, 1.3, 0.0))
                     ? 1
                     : 0;
                  targetstrafe.Q = arg0;
                  targetstrafe.w = arg1;
                  targetstrafe.D = arg0.field_3913.field_55868;
                  targetstrafe.z = class_241;
                  arg0.field_3913.field_55868 = class_241;
                  targetstrafe.u = new class_10185(
                     class_241.field_1342 > 0.1F,
                     class_241.field_1342 < -0.1F,
                     class_241.field_1343 > 0.1F,
                     class_241.field_1343 < -0.1F,
                     arg1.comp_3163() || i != 0,
                     arg1.comp_3164(),
                     arg1.comp_3165()
                  );
                  return targetstrafe.u;
               }
            } catch (RuntimeException runtimeexception) {
               targetstrafe.ItemStackHelper("input", runtimeexception);
               return arg1;
            }
         }
      } else {
         return arg1;
      }
   }

   public static boolean yAsBoolean() {
      if (f != null && f.isEnabled() && true) {
         TargetStrafe targetstrafe = f;
         return targetstrafe != null
            && targetstrafe.Q != null
            && targetstrafe.Q == getMc().field_1724
            && targetstrafe.O == Lunexheadles.field_1687
            && targetstrafe.i == Lunexheadles.field_1687.method_75260()
            && targetstrafe.Q.field_3913.field_55868 == targetstrafe.z;
      } else {
         return false;
      }
   }

   private void yAsVoid() {
      if (this.Q != null && this.Q == getMc().field_1724 && this.O == Lunexheadles.field_1687 && this.i == Lunexheadles.field_1687.method_75260()) {
         if (this.Q.field_3913.field_54155 == this.u) {
            this.Q.field_3913.field_54155 = this.w;
         }

         if (this.Q.field_3913.field_55868 == this.z) {
            this.Q.field_3913.field_55868 = this.D;
         }
      }

      this.Q = null;
      this.w = this.u = null;
      this.D = this.z = null;
   }

   public static class_243 qAsVec3d(class_746 arg0, class_243 arg1) {
      if (f != null && f.isEnabled() && true) {
         TargetStrafe targetstrafe = f;
         if (targetstrafe != null && !targetstrafe.x) {
            try {
               if (!targetstrafe.RAsBoolean(arg0)) {
                  targetstrafe.yAsVoid();
                  return arg1;
               } else {
                  targetstrafe.x = true;
                  class_243 class_243 = targetstrafe.EAsVec3d();
                  class_243 class_243x = new class_243(class_243.field_1352, arg1.field_1351, class_243.field_1350);
                  arg0.method_18799(class_243x);
                  return class_243x;
               }
            } catch (RuntimeException runtimeexception) {
               targetstrafe.ItemStackHelper("movement", runtimeexception);
               return arg1;
            }
         } else {
            return arg1;
         }
      } else {
         return arg1;
      }
   }

   private void ItemStackHelper(String arg1, RuntimeException arg2) {
      ClientLog.lAsVoid("TargetStrafe", "Failed during " + arg1 + "; disabling and releasing orbit input", arg2);
      this.disable();
   }

   public static void LAsVoid(class_746 arg0) {
      TargetStrafe targetstrafe = f;
      if (targetstrafe != null && targetstrafe.isRuntimeActive() && arg0 == getMc().field_1724) {
         targetstrafe.RenderKStage();
         targetstrafe.I = 20;
         targetstrafe.ItemStackHelper("Recovering after position correction");
      }
   }

   private class_243 EAsVec3d() {
      class_746 class_746 = Lunexheadles.field_1724;
      double d0 = ZAsDouble(class_746.method_33571(), this.N.method_5829(), this.R.getValue(), Aura.fAsAura().uAsDouble());
      if (d0 <= 0.0) {
         return class_243.field_1353;
      } else {
         class_243 class_243 = this.N.method_5829().method_1005();
         class_243 class_243x = AAsVec3d(class_746.method_73189(), class_243, d0, this.Y.getValue(), this.V, class_746.method_36454());
         if (this.zAsBoolean(class_243x)) {
            this.ItemStackHelper("Orbiting");
            return class_243x;
         } else {
            class_243 class_243xx = AAsVec3d(class_746.method_73189(), class_243, d0, this.Y.getValue(), -this.V, class_746.method_36454());
            if (this.zAsBoolean(class_243xx)) {
               this.V = -this.V;
               this.jAsVoid("Reversed orbit AtEStateHelper blocked path or edge");
               this.ItemStackHelper("Orbiting");
               return class_243xx;
            } else {
               this.ItemStackHelper("Orbit blocked by terrain or edge");
               return class_243.field_1353;
            }
         }
      }
   }

   private boolean zAsBoolean(class_243 arg1) {
      class_746 class_746 = Lunexheadles.field_1724;
      class_238 class_238 = class_746.method_5829().method_1011(0.001);
      if (!Lunexheadles.field_1687.method_8587(class_746, class_238.method_1012(arg1.field_1352, Math.max(0.0, class_746.method_18798().field_1351), arg1.field_1350))) {
         return false;
      } else {
         int i = Math.max(1, (int)Math.ceil(arg1.method_37267() / 0.25));
         double d0 = class_746.method_24828() ? 0.6 : 2.0;

         for (int j = 1; j <= i; j++) {
            double PDoubleOps = class_746.method_23317() + arg1.field_1352 * j / i;
            double d2 = class_746.method_23321() + arg1.field_1350 * j / i;
            if (!Lunexheadles.field_1687.method_22340(class_2338.method_49637(PDoubleOps, class_746.method_23318(), d2))) {
               return false;
            }

            if (this.r.getValue()
               && Lunexheadles.field_1687.method_52569(class_746, new class_238(PDoubleOps - 0.1, class_238.field_1322 - d0, d2 - 0.1, PDoubleOps + 0.1, class_238.field_1322, d2 + 0.1))
               )
             {
               return false;
            }
         }

         return true;
      }
   }

   public static class_243 AAsVec3d(class_243 arg0, class_243 arg1, double arg2, double arg4, int arg6, float arg7) {
      if (Double.isFinite(arg2)
         && Double.isFinite(arg4)
         && !(arg2 <= 0.0)
         && !(arg4 <= 0.0)
         && Double.isFinite(arg0.field_1352)
         && Double.isFinite(arg0.field_1350)
         && Double.isFinite(arg1.field_1352)
         && Double.isFinite(arg1.field_1350)
         && Float.isFinite(arg7)) {
         double d0 = arg0.field_1352 - arg1.field_1352;
         double PDoubleOps = arg0.field_1350 - arg1.field_1350;
         double d2 = d0 * d0 + PDoubleOps * PDoubleOps < 1.0E-8 ? Math.toRadians(arg7) : Math.atan2(PDoubleOps, d0);
         d2 += (arg6 >= 0 ? 1 : -1) * 2 * Math.asin(Math.min(1.0, arg4 / (2.0 * arg2)));
         class_243 class_243 = new class_243(
            arg1.field_1352 + Math.cos(d2) * arg2 - arg0.field_1352, 0.0, arg1.field_1350 + Math.sin(d2) * arg2 - arg0.field_1350
         );
         double d3 = class_243.method_1033();
         return d3 > arg4 ? class_243.method_1021(arg4 / d3) : class_243;
      } else {
         return class_243.field_1353;
      }
   }

   public static double ZAsDouble(class_243 arg0, class_238 arg1, double arg2, double arg4) {
      double d0 = Math.max(arg1.field_1322 - arg0.field_1351, Math.max(0.0, arg0.field_1351 - arg1.field_1325));
      double PDoubleOps = Math.max(0.0, arg4 - 0.25);
      double d2 = PDoubleOps * PDoubleOps - d0 * d0;
      return Double.isFinite(d2) && !(d2 <= 0.0)
         ? Math.max(0.0, Math.min(arg2, Math.sqrt(d2) + Math.min(arg1.method_17939(), arg1.method_17941()) / 2.0))
         : 0.0;
   }

   public static class_241 HAsVec2f(class_243 arg0, float arg1) {
      if (arg0.method_37268() < 1.0E-8) {
         return class_241.field_1340;
      } else {
         class_243 class_243 = arg0.method_1029();
         double d0 = Math.toRadians(arg1);
         double PDoubleOps = Math.cos(d0);
         double d2 = Math.sin(d0);
         return new class_241((float)(PDoubleOps * class_243.field_1352 + d2 * class_243.field_1350), (float)(-d2 * class_243.field_1352 + PDoubleOps * class_243.field_1350));
      }
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.AutoTunnel;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.r6;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_10185;
import net.minecraft.class_10255;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1309;
import net.minecraft.class_1420;
import net.minecraft.class_1453;
import net.minecraft.class_1531;
import net.minecraft.class_1688;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class GrimSpeed extends Module {
   private static GrimSpeed f;
   private final NumberSetting H = this.addSetting(
      new NumberSetting("Collision Boost", "Horizontal impulse per colliding entity, up to 0.08 total", 0.02, 0.01, 0.06, 0.01) {
         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, "%.2f", this.getValue());
         }
      }
   );
   private final NumberSetting O = this.addSetting(new NumberSetting("Collision Limit", "Maximum contributing entities", 1.0, 1.0, 3.0, 1.0));
   private final BooleanSetting Q = this.addSetting(
      new BooleanSetting("Sprint Jump", "Sprint and jump normally while moving forward, including in open space", true)
   );
   private int k;
   private String B = "Waiting for collision";
   private class_746 h;
   private class_638 w;
   private int z = -1;
   private class_238 M;
   private boolean x;

   public GrimSpeed() {
      super("Grim Speed", "Native sprint jumps with an experimental entity collision boost", Category.MOVEMENT, -1);
      f = this;
   }

   public static double NAsDouble(double arg0, int arg2) {
      return !Double.isFinite(arg0) ? 0.0 : Math.min(0.08, Math.max(0.0, arg0) * Math.max(0, arg2));
   }

   public static class_238 yAsBox(class_238 arg0, class_238 arg1) {
      return arg0.method_991(arg1).method_1014(0.19);
   }

   public static class_243 sAsVec3d(float arg0, float arg1, float arg2) {
      if (Float.isFinite(arg0) && Float.isFinite(arg1) && Float.isFinite(arg2)) {
         double d0 = Math.toRadians(arg2);
         return new class_243(Math.cos(d0) * arg0 - Math.sin(d0) * arg1, 0.0, Math.cos(d0) * arg1 + Math.sin(d0) * arg0).method_1029();
      } else {
         return class_243.field_1353;
      }
   }

   public static boolean zAsBoolean(class_1297 arg0) {
      return (arg0 instanceof class_1309 || arg0 instanceof class_10255 || arg0 instanceof class_1688)
         && !(arg0 instanceof class_1531)
         && !(arg0 instanceof class_1420)
         && !(arg0 instanceof class_1453)
         && !arg0.field_5960
         && arg0.method_5805()
         && !arg0.method_7325()
         && !arg0.method_5765()
         && arg0.method_5810();
   }

   public static void PAsVoid(class_746 arg0) {
      if (f != null && f.isRuntimeActive() && arg0 == getMc().field_1724) {
         if (f.k == 0) {
            ClientLog.XAsVoid("GrimSpeed", "Position correction: suspending sprint assistance and collision boost for 20 ticks");
         }

         f.k = 20;
         f.AAsVoid();
         f.B = "Recovering after correction";
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(434) != 1435734200) {
         throw new AuthorizationChangedException();
      } else {
         this.onDisable();
         ClientLog.XAsVoid(
            "GrimSpeed",
            "Enabled: sprint jump={}, collision boost={}, limit={}, total collision cap=0.08",
            this.Q.getValue(),
            this.H.getValue(),
            this.O.getValue().intValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.k = 0;
      this.x = false;
      this.AAsVoid();
      this.B = "Waiting for collision";
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(lol.lunexsolutions.module.k.SERVER_STATE_MODIFYING);
   }

   @Override
   public String getStatus() {
      return this.isRuntimeActive() ? this.B : "Inactive";
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(435) == 376862620) {
         this.x = false;
         this.AAsVoid();
         if (RecoveredRuntimeOperations.m4(this.k, 0, 1034421624) == 0) {
            if (RecoveredRuntimeOperations.m4(this.k = RecoveredRuntimeOperations.m4(this.k, 1, 892400873), 0, 1450349454) == 0) {
               ClientLog.XAsVoid("GrimSpeed", "Correction recovery complete; checking contact next tick");
            }

            this.B = "Recovering after correction";
         } else if (RecoveredRuntimeOperations.m4(this.yAsBoolean(), 0, 250152683) != 0) {
            this.B = "Waiting for collision";
            this.h = mc.field_1724;
            this.w = mc.field_1687;
            this.z = this.h.field_6012;
            this.M = this.h.method_5829();
         }
      }
   }

   private void AAsVoid() {
      this.h = null;
      this.w = null;
      this.z = -1;
      this.M = null;
   }

   private boolean yAsBoolean() {
      if (!this.isInGame() || !r6.VAsBoolean()) {
         this.B = "Movement unavailable";
         return false;
      } else if (TargetStrafe.HAsBoolean()) {
         this.B = "Pause: Target Strafe is orbiting";
         return false;
      } else if (r6.NAsBoolean("Speed")) {
         this.B = "Pause: Speed is enabled";
         return false;
      } else {
         Fly fly = Fly.bAsFly();
         if (fly != null && fly.vAsBoolean()) {
            this.B = "Pause: Fly is enabled";
            return false;
         } else {
            AirStuck airstuck = AirStuck.zAsAirStuck();
            if (airstuck != null && airstuck.wAsBoolean()) {
               this.B = "Pause: AirStuck is enabled";
               return false;
            } else {
               ElytraMotion elytramotion = ElytraMotion.vAsElytraMotion();
               if (elytramotion != null && elytramotion.ZAsBoolean()) {
                  this.B = "Pause: ElytraMotion is holding";
                  return false;
               } else {
                  class_746 class_746 = mc.field_1724;
                  if (mc.field_1755 != null
                     || class_746.method_5799()
                     || class_746.method_5771()
                     || class_746.method_6101()
                     || class_746.method_5765()
                     || class_746.method_7325()
                     || class_746.method_31549().field_7479
                     || class_746.method_6128()
                     || class_746.method_18276()
                     || class_746.method_5715()
                     || class_746.method_6113()
                     || class_746.method_74025()
                     || class_746.field_5960
                     || class_746.field_6235 > 0) {
                     this.B = "Waiting for normal movement";
                     return false;
                  } else if (class_746.method_6115()) {
                     this.B = "Pause: using item";
                     return false;
                  } else {
                     return true;
                  }
               }
            }
         }
      }
   }

   public static class_10185 xAsPlayerInput(class_746 arg0, class_10185 arg1) {
      if (f != null && f.isEnabled() && RecoveredRuntimeOperations.m2(436) == 1275004671) {
         GrimSpeed grimspeed = f;
         if (arg0 != null
            && grimspeed != null
            && grimspeed.isRuntimeActive()
            && grimspeed.Q.getValue()
            && grimspeed.h == arg0
            && arg0 == getMc().field_1724
            && grimspeed.w == mc.field_1687
            && grimspeed.z == arg0.field_6012) {
            try {
               if (!grimspeed.yAsBoolean()
                  || !arg1.comp_3159()
                  || arg1.comp_3160()
                  || arg1.comp_3164()
                  || arg0.method_7344().method_7586() <= 6
                  || AutoTunnel.SAsVec2f() != null) {
                  return arg1;
               } else if (Aura.rAsBoolean()) {
                  return arg1;
               } else {
                  int i = arg0.method_5624()
                        && arg0.method_24828()
                        && !arg0.field_5976
                        && !arg0.method_31549().field_7478
                        && arg0.method_18798().field_1351 <= 0.0
                        && mc.field_1687.method_8587(arg0, arg0.method_5829().method_1012(0.0, 1.3, 0.0))
                     ? 1
                     : 0;
                  grimspeed.x = true;
                  return new class_10185(
                     arg1.comp_3159(), arg1.comp_3160(), arg1.comp_3161(), arg1.comp_3162(), arg1.comp_3163() || i != 0, arg1.comp_3164(), true
                  );
               }
            } catch (RuntimeException runtimeexception) {
               ClientLog.lAsVoid("GrimSpeed", "Input assistance failed; disabling and keeping native input", runtimeexception);
               grimspeed.disable();
               return arg1;
            }
         } else {
            return arg1;
         }
      } else {
         return arg1;
      }
   }

   public static void yAsVoid(class_746 arg0) {
      if (f != null && f.isEnabled() && RecoveredRuntimeOperations.m2(437) == 2661436) {
         GrimSpeed grimspeed = f;
         if (arg0 != null && grimspeed != null && grimspeed.isRuntimeActive() && grimspeed.h == arg0) {
            try {
               grimspeed.mAsVoid(arg0);
            } catch (RuntimeException runtimeexception) {
               ClientLog.lAsVoid("GrimSpeed", "Collision phase failed; disabling and clearing pending boost", runtimeexception);
               grimspeed.disable();
            }
         }
      }
   }

   private void mAsVoid(class_746 arg1) {
      class_238 class_238 = this.M;
      int i = arg1 == mc.field_1724 && this.w == mc.field_1687 && this.z == arg1.field_6012 ? 1 : 0;
      this.AAsVoid();
      if (i == 0 || class_238 == null) {
         this.B = "Movement unavailable";
      } else if (this.yAsBoolean()) {
         class_243 class_243 = sAsVec3d(arg1.field_6212, arg1.field_6250, arg1.method_36454());
         if (class_243.method_1027() == 0.0) {
            this.B = "Waiting for movement input";
         } else {
            int j = 0;

            for (class_1297 class_1297 : mc.field_1687.method_8333(arg1, yAsBox(class_238, arg1.method_5829()), GrimSpeed::zAsBoolean)) {
               if (class_1301.method_5911(class_1297).test(arg1)) {
                  if (++j >= this.O.getValue().intValue()) {
                     break;
                  }
               }
            }

            if (j == 0) {
               this.B = this.x ? "Sprint assist" : "Waiting for collision";
            } else {
               class_243 class_243x = arg1.method_18798();
               double d0 = NAsDouble(this.H.getValue(), j);
               arg1.method_18800(class_243x.field_1352 + class_243.field_1352 * d0, class_243x.field_1351, class_243x.field_1350 + class_243.field_1350 * d0);
               this.B = String.format(Locale.ROOT, "Boosting: %d %s (+%.2f)", j, j == 1 ? "entity" : "entities", d0);
            }
         }
      }
   }
}

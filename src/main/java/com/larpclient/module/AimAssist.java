package com.larpclient.module;

import com.larpclient.ClientLog;
import com.larpclient.LarpClient;
import com.larpclient.AimAngleHelper;
import com.larpclient.ConfigJsonHelper;
import com.larpclient.FreecamCamera;
import com.larpclient.WeaponRenderHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class AimAssist extends Module {
   private static AimAssist U;
   private final NumberSetting W = this.addSetting(new NumberSetting("Anubis Range", "Maximum eye-to-hitbox acquisition distance", 4.0, 3.0, 6.0, 0.1) {
      @Override
      public String getDisplayName() {
         return "Range";
      }
   });
   private final NumberSetting P = this.addSetting(new NumberSetting("Anubis FOV", "Total acquisition width around the crosshair", 60.0, 10.0, 180.0, 5.0) {
      @Override
      public String getDisplayName() {
         return "FOV";
      }
   });
   private final NumberSetting g = this.addSetting(
      new NumberSetting("Anubis Speed", "Maximum correction in degrees per second, varied slightly for each target", 60.0, 10.0, 180.0, 5.0) {
         @Override
         public String getDisplayName() {
            return "Speed";
         }
      }
   );
   private final BooleanSetting K = this.addSetting(new BooleanSetting("Anubis Weapons Only", "Require a sword, axe, spear, mace or trident", true) {
      @Override
      public String getDisplayName() {
         return "Weapons Only";
      }
   });
   private final BooleanSetting F = this.addSetting(new BooleanSetting("Anubis Vertical", "Also ease pitch toward the target's core", true) {
      @Override
      public String getDisplayName() {
         return "Vertical";
      }
   });
   private final WeaponRenderHelper.Type_p z = new WeaponRenderHelper.Type_p();
   private class_1657 b;
   private class_1657 q;
   private long C;
   private long M;
   private double e = 1.0;
   private class_746 n;
   private Object D;
   private String B = "Waiting for input";

   public AimAssist() {
      super("Aim Assist", "Smooth visible aim correction while you actively aim", Category.COMBAT, -1);
      U = this;

      for (Setting setting : this.getSettings()) {
         setting.onChanged(arg1 -> this.zAsVoid("Settings changed"));
      }

      this.HAsVoid();
   }

   private void HAsVoid() {
      for (Setting setting : List.of(
         new BooleanSetting("Require Attack", "Retired profile value", true),
         new BooleanSetting("Weapons Only", "Retired profile value", true),
         new BooleanSetting("Players Only", "Retired profile value", true),
         new BooleanSetting("Vertical Assistance", "Retired profile value", false),
         new NumberSetting("Range", "Retired profile value", 3.0, 0.5, 6.0, 0.25),
         new NumberSetting("Aim Cone", "Retired profile value", 60.0, 10.0, 180.0, 5.0),
         new NumberSetting("Correction Speed", "Retired profile value", 60.0, 5.0, 180.0, 5.0)
      )) {
         this.addSetting(setting).visibleWhen(() -> false);
      }
   }

   private String NAsString() {
      class_310 class_310 = getMc();
      if (class_310.field_1724 == null || class_310.field_1687 == null || class_310.field_1761 == null) {
         return "Waiting for world";
      } else if (!class_310.field_1724.method_5805() || class_310.field_1724.method_7325() || class_310.field_1724.method_6113()) {
         return "Paused: player unavailable";
      } else if (class_310.field_1755 != null || class_310.method_18506() != null) {
         return "Paused: menu open";
      } else if (class_310.method_1569() && class_310.field_1729.method_1613()) {
         if (class_310.method_1560() != class_310.field_1724 || FreecamCamera.NAsP5_Type_u() != FreecamCamera.Type_u.NONE || AimAngleHelper.YAsBoolean()) {
            return "Paused: rotation owned";
         } else if (!class_310.field_1724.method_6115() && !class_310.field_1690.field_1904.method_1434()) {
            return this.K.getValue() && !oAsBoolean(class_310.field_1724) ? "Waiting for a melee weapon" : null;
         } else {
            return "Paused: using an item";
         }
      } else {
         return "Paused: mouse not captured";
      }
   }

   private static boolean oAsBoolean(class_1657 arg0) {
      class_1799 class_1799 = arg0.method_6047();
      return class_1799.method_31573(class_3489.field_42611)
         || class_1799.method_31573(class_3489.field_42612)
         || class_1799.method_31573(class_3489.field_63257)
         || class_1799.method_31574(class_1802.field_49814)
         || class_1799.method_31574(class_1802.field_8547);
   }

   public static void dAsVoid(class_1657 arg0, class_1297 arg1) {
      if (U != null && U.isEnabled() && true) {
         AimAssist aimassist = U;
         class_310 class_310 = getMc();
         if (aimassist != null
            && arg0 == class_310.field_1724
            && arg1 instanceof class_1657 class_1657
            && class_1657.method_5805()
            && !class_1657.method_31481()
            && class_1657.method_73183() == class_310.field_1687) {
            aimassist.q = class_1657;
            aimassist.C = System.nanoTime() / 1000000L;
         }
      }
   }

   public static WeaponRenderHelper.Type_h OAsW7_Type_h(class_746 arg0, double arg1, double arg3, double arg5) {
      if (U != null && U.isEnabled() && true) {
         AimAssist aimassist = U;
         if (aimassist != null && aimassist.isRuntimeActive()) {
            try {
               return aimassist.tAsW7_Type_h(arg0, arg1, arg3, arg5);
            } catch (RuntimeException runtimeexception) {
               aimassist.zAsVoid("Paused: aim correction failed");
               ClientLog.lAsVoid("AimAssist", "Mouse correction failed; disabling and retaining native input", runtimeexception);
               aimassist.disable();
               return WeaponRenderHelper.Type_h.STILL;
            }
         } else {
            return WeaponRenderHelper.Type_h.STILL;
         }
      } else {
         return WeaponRenderHelper.Type_h.STILL;
      }
   }

   private WeaponRenderHelper.Type_h tAsW7_Type_h(class_746 arg1, double arg2, double arg4, double arg6) {
      String s = this.NAsString();
      if (s == null && arg1 == mc.field_1724) {
         this.rAsVoid(arg1);
         long i = System.nanoTime() / 1000000L;
         int j = arg2 == 0.0 && arg4 == 0.0 && !this.z.qAsBoolean(i) ? 0 : 1;
         if (j == 0) {
            this.z.BAsVoid();
            this.WAsVoid("Waiting for mouse movement");
            return WeaponRenderHelper.Type_h.STILL;
         } else {
            float[] afloat = WeaponRenderHelper.kAsFloatArray(arg1.method_36454(), arg1.method_36455(), arg2, arg4);
            class_243 class_243 = net.minecraft.class_243.method_1030(afloat[1], afloat[0]);
            this.nAsVoid(this.wAsPlayerEntity(arg1, i, afloat[0], afloat[1], class_243));
            float[] afloat1 = this.b == null ? null : WeaponRenderHelper.AAsFloatArray(arg1.method_33571(), class_243, WeaponRenderHelper.YAsBox(this.b.method_5829()), this.W.getValue());
            double d0 = afloat1 == null ? 0.0 : ConfigJsonHelper.iAsDouble(afloat1[0] - afloat[0]);
            double d1 = afloat1 == null ? 0.0 : afloat1[1] - afloat[1];
            double d2 = WeaponRenderHelper.KAsDouble((Double)mc.field_1690.method_42495().method_41753(), mc.field_1690.method_31044().method_31034(), arg1.method_31550());
            WeaponRenderHelper.Type_h w7$type_h = this.z.iAsW7_Type_h(arg2, arg4, d0, d1, afloat1 != null, this.F.getValue(), arg6, this.g.getValue(), this.e, d2, i);
            if (this.b == null) {
               this.WAsVoid("No eligible target");
            } else if (afloat1 == null) {
               this.WAsVoid("On target");
            } else if (this.z.DAsBoolean(d0, d1, this.F.getValue())) {
               this.WAsVoid("Following your mouse direction");
            } else {
               this.WAsVoid("Assisting " + this.b.method_5477().getString());
            }

            return w7$type_h;
         }
      } else {
         this.zAsVoid(s == null ? "Waiting for input" : s);
         return WeaponRenderHelper.Type_h.STILL;
      }
   }

   private void rAsVoid(class_746 arg1) {
      if (this.n != arg1 || this.D != mc.field_1687) {
         if (this.n != null || this.q != null && this.q.method_73183() != mc.field_1687) {
            this.q = null;
         }

         this.zAsVoid("Waiting for input");
         this.n = arg1;
         this.D = mc.field_1687;
      }
   }

   private class_1657 wAsPlayerEntity(class_746 arg1, long arg2, float arg4, float arg5, class_243 arg6) {
      ArrayList arraylist = new ArrayList(2);
      long i = arg2 - this.C;
      if (i >= 0L && i <= 1500L) {
         WeaponRenderHelper.Type_c w7$type_c = this.nAsW7_Type_c(this.q, arg4, arg5, arg6);
         if (w7$type_c != null) {
            arraylist.add(w7$type_c);
         }
      }

      WeaponRenderHelper.Type_c w7$type_c = this.nAsW7_Type_c(this.b, arg4, arg5, arg6);
      if (w7$type_c != null) {
         arraylist.add(w7$type_c);
      }

      class_1657 class_1657 = WeaponRenderHelper.aAsObject(arraylist, this.q, i, this.b, this.W.getValue(), this.P.getValue());
      if (class_1657 != null) {
         return class_1657;
      } else {
         ArrayList arraylist1 = new ArrayList();

         for (class_1657 class_1657x : mc.field_1687.method_18467(class_1657.class, arg1.method_5829().method_1014(this.W.getValue() + 0.5))) {
            WeaponRenderHelper.Type_c w7$type_cx = this.nAsW7_Type_c(class_1657x, arg4, arg5, arg6);
            if (w7$type_cx != null) {
               arraylist1.add(w7$type_cx);
            }
         }

         return WeaponRenderHelper.aAsObject(arraylist1, this.q, arg2 - this.C, this.b, this.W.getValue(), this.P.getValue());
      }
   }

   private void nAsVoid(class_1657 arg1) {
      if (this.b != arg1) {
         this.b = arg1;
         this.e = ThreadLocalRandom.current().nextDouble(0.85, 1.15);
         this.z.sAsVoid();
      }
   }

   private WeaponRenderHelper.Type_c<class_1657> nAsW7_Type_c(class_1657 arg1, float arg2, float arg3, class_243 arg4) {
      if (arg1 != null
         && arg1 != mc.field_1724
         && arg1.method_5805()
         && !arg1.method_31481()
         && arg1.method_73183() == mc.field_1687
         && !arg1.method_7325()
         && !arg1.method_68878()
         && arg1.method_5732()
         && !arg1.method_5767()
         && mc.field_1724.method_5854() != arg1
         && mc.field_1724.method_7256(arg1)
         && mc.field_1724.field_3944.method_2871(arg1.method_5667()) != null) {
         LarpClient lunexsolutions = LarpClient.CAsLarpClient();
         MCFriend mcfriend = lunexsolutions != null && lunexsolutions.mAsF() != null ? lunexsolutions.mAsF().EAsModule(MCFriend.class) : null;
         if (mcfriend != null && mcfriend.SAsBoolean(arg1.method_5477().getString())) {
            return null;
         } else {
            class_243 class_243 = mc.field_1724.method_33571();
            double d0 = class_243.method_1022(WeaponRenderHelper.gAsVec3d(class_243, arg1.method_5829()));
            if (d0 > this.W.getValue() + 0.5) {
               return null;
            } else {
               class_238 class_238 = WeaponRenderHelper.YAsBox(arg1.method_5829());
               float[] afloat = WeaponRenderHelper.AAsFloatArray(class_243, arg4, class_238, this.W.getValue());
               double d1 = WeaponRenderHelper.oAsDouble(arg2, arg3, afloat);
               if (d1 > this.P.getValue() / 2.0 * 1.3) {
                  return null;
               } else {
                  class_243 class_243x = WeaponRenderHelper.JAsVec3d(class_243, arg4, class_238, this.W.getValue());
                  class_3965 class_3965 = mc.field_1687
                     .method_17742(new class_3959(class_243, class_243x, class_3960.field_17558, class_242.field_1348, mc.field_1724));
                  return class_3965.method_17783() != class_240.field_1333
                        && class_3965.method_17784().method_1025(class_243) < class_243x.method_1025(class_243) - 0.001
                     ? null
                     : new WeaponRenderHelper.Type_c<>(arg1, d0, d1);
               }
            }
         }
      } else {
         return null;
      }
   }

   private void WAsVoid(String arg1) {
      if (!this.B.equals(arg1)) {
         this.B = arg1;
         long i = System.nanoTime() / 1000000L;
         if (i - this.M >= 1000L) {
            this.M = i;
            ClientLog.XAsVoid("AimAssist", "{}", arg1);
         }
      }
   }

   private void zAsVoid(String arg1) {
      this.z.BAsVoid();
      this.b = null;
      this.WAsVoid(arg1);
   }

   public static void fAsVoid(class_746 arg0) {
      AimAssist aimassist = U;
      if (aimassist != null && aimassist.n == arg0) {
         aimassist.zAsVoid("Waiting for input");
      }
   }

   public static void aAsVoid() {
      AimAssist aimassist = U;
      if (aimassist != null) {
         class_310 class_310 = getMc();
         if (aimassist.q != null
            && (
               !aimassist.q.method_5805()
                  || aimassist.q.method_31481()
                  || aimassist.q.method_73183() != class_310.field_1687
                  || System.nanoTime() / 1000000L - aimassist.C > 30000L
            )) {
            aimassist.q = null;
         }

         if (!aimassist.isRuntimeActive()) {
            aimassist.zAsVoid("Waiting for input");
         } else {
            String s = aimassist.NAsString();
            if (s != null || aimassist.n != class_310.field_1724 || aimassist.D != class_310.field_1687) {
               aimassist.zAsVoid(s == null ? "Waiting for input" : s);
            }
         }
      }
   }

   @Override
   public void onTick() {
      if (true) {
         aAsVoid();
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.zAsVoid("Waiting for input");
         ClientLog.XAsVoid(
            "AimAssist",
            "Aim assistance active; range={}, FOV={}, speed={}, weapons={}, vertical={}",
            this.W.getValue(),
            this.P.getValue(),
            this.g.getValue(),
            this.K.getValue(),
            this.F.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.zAsVoid("Waiting for input");
      this.n = null;
      this.D = null;
   }

   @Override
   public Set<ReachHelper> getNetworkImpacts() {
      return Set.of(ReachHelper.VANILLA_INPUT);
   }

   @Override
   public String getStatus() {
      return this.B;
   }
}

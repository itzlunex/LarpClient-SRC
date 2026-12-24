package lol.lunexsolutions;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.BooleanSetting;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NoWeather;
import lol.lunexsolutions.module.NumberSetting;
import lol.lunexsolutions.module.Removals;
import java.nio.ByteBuffer;
import net.minecraft.class_12075;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2902.class_2903;

public final class SnowGround extends Module {
   private static SnowGround l;
   public final NumberSetting I = this.fAsNumberSetting("Coverage", "Snow coverage on exposed ground and roofs, percent", 100.0, 0.0, 100.0, 5.0);
   public final NumberSetting j = this.fAsNumberSetting("Depth", "Soft drift relief and snow along upper edges, percent", 75.0, 0.0, 100.0, 5.0);
   public final NumberSetting G = this.fAsNumberSetting("Sparkle", "Small sunlit ice crystals, percent", 30.0, 0.0, 100.0, 5.0);
   public final BooleanSetting a = this.addSetting(new BooleanSetting("Snowfall", "Falling snow even in clear server weather", true));
   public final NumberSetting R = this.fAsNumberSetting("Density", "Falling snow density, percent", 85.0, 0.0, 100.0, 5.0);
   public final NumberSetting S = this.fAsNumberSetting("Wind", "Sideways drift and rolling gusts, percent", 35.0, 0.0, 100.0, 5.0);
   public final NumberSetting o = this.fAsNumberSetting("Radius", "Snowfall radius around the camera in blocks", 24.0, 12.0, 40.0, 2.0);
   public final ModeSetting P = this.addSetting(new ModeSetting("Quality", "Snow detail and bounded flake count", "High", "Low", "Medium", "High"));
   public final BooleanSetting Q = this.addSetting(new BooleanSetting("Footsteps", "Clear powder beneath you and leave a soft walking trail", true));
   public final NumberSetting Y = this.fAsNumberSetting("Trail Time", "Seconds before walking trails fill back in", 12.0, 2.0, 30.0, 1.0);
   private final wd X = new wd();
   private class_243 i = class_243.field_1353;
   private final SnowOptions T = new SnowOptions();
   private Object z;
   private Object g;
   private int t = -1;
   private int F = -1;

   private NumberSetting fAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   public SnowGround() {
      super("Snow Ground", "Deep powder, wind-shaped snow drifts and dense falling snow", Category.RENDER, -1);
      l = this;
      this.R.visibleWhen(this.a::getValue);
      this.S.visibleWhen(this.a::getValue);
      this.o.visibleWhen(this.a::getValue);
      this.Y.visibleWhen(this.Q::getValue);
      this.Q.onChanged(arg1 -> this.X.TAsVoid());
      this.a.onChanged(arg1 -> this.T.yAsVoid());
      this.P.onChanged(arg1 -> {
         this.T.yAsVoid();
         WetReflectionEffect.TAsVoid();
      });
      this.o.onChanged(arg1 -> this.T.yAsVoid());
   }

   public static boolean hAsBoolean() {
      return l != null && l.isEnabled() && RecoveredRuntimeOperations.m2(515) == 46380887 ? l != null && l.isRuntimeActive() : false;
   }

   public static SnowGround vAsSnowGround() {
      return l;
   }

   public int pAsInt() {
      return this.P.pAsBoolean("High") ? 2 : (this.P.pAsBoolean("Medium") ? 1 : 0);
   }

   public static int xAsInt(int arg0) {
      return arg0 >= 2 ? 3200 : (arg0 == 1 ? 1600 : 800);
   }

   public static boolean rAsBoolean() {
      if (l != null && l.isEnabled() && RecoveredRuntimeOperations.m2(516) == 954862945) {
         SnowGround snowground = l;
         return snowground != null
            && hAsBoolean()
            && snowground.t != BloomQuality.J
            && snowground.a.getValue()
            && snowground.R.getValue() > 0.0
            && !NoWeather.iAsBoolean()
            && !Removals.xAsBoolean("weather");
      } else {
         return false;
      }
   }

   public SnowOptions kAsQp() {
      return this.T;
   }

   public void wAsVoid() {
      this.T.yAsVoid();
      this.X.TAsVoid();
      this.i = class_243.field_1353;
      this.z = this.g = null;
   }

   public wd WAsWd() {
      return this.X;
   }

   public void DAsVoid(ByteBuffer arg1, class_243 arg2, double arg3, boolean arg5) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(517) == 918965624) {
         this.X
            .DAsVoid(
               arg1, arg2, this.i, arg3, this.Y.getValue(), arg5 && hAsBoolean() && this.Q.getValue() && this.z == mc.field_1687 && this.g == mc.field_1724
            );
      }
   }

   public void MAsVoid() {
      this.wAsVoid();
      this.t = BloomQuality.J;
   }

   public static boolean FAsBoolean() {
      return l != null && l.isEnabled() && RecoveredRuntimeOperations.m2(518) == 1817752440 ? rAsBoolean() && l.T.cAsInt() > 0 : false;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(519) != 1469229682) {
         throw new AuthorizationChangedException();
      } else {
         this.wAsVoid();
         WetReflectionEffect.gAsVoid();
         WetReflectionEffect.TAsVoid();
         ClientLog.GAsVoid(
            "SnowGround",
            "Enabled powder and snowfall; quality={}, flake cap={}, radius={} blocks, footsteps={}, trail={} seconds",
            this.P.getValue(),
            xAsInt(this.pAsInt()),
            this.o.getValue(),
            this.Q.getValue(),
            this.Y.getValue()
         );
         WetReflectionEffect.FAsVoid(this.pAsInt());
         boolean flag = NoWeather.iAsBoolean();
         if (this.a.getValue() && (flag || Removals.xAsBoolean("weather"))) {
            ClientLog.GAsVoid("SnowGround", "Snowfall hidden while {} removes weather; powder and footsteps still draw", flag ? "NoWeather" : "Removals");
         }
      }
   }

   @Override
   public void onDisable() {
      this.wAsVoid();
      WetReflectionEffect.TAsVoid();
      WetReflectionEffect.OAsVoid();
   }

   @Override
   public String getStatus() {
      return this.isRuntimeActive() && WetReflectionEffect.fAsBoolean() ? "Material fallback" : "";
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(520) == 1190776241) {
         if (RecoveredRuntimeOperations.m4(this.F, BloomQuality.J, 293292632) == 0) {
            this.wAsVoid();
            this.F = BloomQuality.J;
         }

         if (!this.isInGame()) {
            this.wAsVoid();
         } else {
            if (this.z != mc.field_1687 || this.g != mc.field_1724) {
               this.wAsVoid();
               this.z = mc.field_1687;
               this.g = mc.field_1724;
            }

            if (!mc.method_1493()) {
               class_243 class_243 = new class_243(mc.field_1724.method_23317(), mc.field_1724.method_5829().field_1322, mc.field_1724.method_23321());
               this.i = class_243;
               if (RecoveredRuntimeOperations.m4(this.Q.getValue(), 0, 442947710) != 0) {
                  this.X.TAsVoid();
               } else {
                  this.X
                     .vAsVoid(
                        class_243,
                        mc.field_1724.method_24828()
                           && !mc.field_1724.method_5765()
                           && !mc.field_1724.method_7325()
                           && RecoveredRuntimeOperations.m4(mc.field_1724.method_5799(), 0, 1627339457) == 0
                           && RecoveredRuntimeOperations.m4(mc.field_1724.method_31549().field_7479, 0, 1487755296) == 0,
                        mb.dAsDouble(),
                        this.Y.getValue()
                     );
               }

               if (!rAsBoolean()) {
                  this.T.yAsVoid();
               } else {
                  this.T
                     .ZAsVoid(
                        mc.field_1773.method_19418().method_71156(),
                        new SnowOptions.Type_k(this.o.getValue(), this.R.getValue() / 100.0, this.S.getValue() / 100.0, xAsInt(this.pAsInt())),
                        (arg0, var1x) -> {
                           if (!mc.field_1687.method_8393(arg0 >> 4, var1x >> 4)) {
                              return SnowOptions.Type_t.UNAVAILABLE;
                           } else {
                              int i = mc.field_1687.method_8624(class_2903.field_13197, arg0, var1x) - 1;
                              class_2338 class_2338 = new class_2338(arg0, i, var1x);
                              class_2680 class_2680 = mc.field_1687.method_8320(class_2338);
                              class_265 class_265 = class_2680.method_26220(mc.field_1687, class_2338);
                              double d0 = i
                                 + (!class_265.method_1110() && class_2680.method_26227().method_15769() ? class_265.method_1105(class_2351.field_11052) : 1.0);
                              int j = mc.field_1687.method_22339(class_2338.method_10084());
                              return new SnowOptions.Type_t(d0, j / 15.0);
                           }
                        }
                     );
               }
            }
         }
      }
   }

   public void EAsVoid(float arg1, class_12075 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(521) == 1537262464) {
         if (hAsBoolean() && this.z == mc.field_1687 && this.g == mc.field_1724) {
            this.i = mc.field_1724.method_5836(arg1).method_1023(0.0, mc.field_1724.method_5751(), 0.0);
            if (!rAsBoolean()) {
               this.T.yAsVoid();
            } else {
               this.T.WAsVoid(arg2.field_63078, arg1);
            }
         } else {
            this.wAsVoid();
         }
      }
   }

   public void NAsVoid(EffectGeometryRenderer arg1) {
      if (this.isEnabled()
         && RecoveredRuntimeOperations.m2(522) == 1907430256
         && hAsBoolean()
         && rAsBoolean()
         && this.z == mc.field_1687
         && this.g == mc.field_1724) {
         this.T.lAsVoid(arg1);
      }
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.HandledScreenHooksAccessor;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.AuraCombatState;
import lol.lunexsolutions.W2;
import lol.lunexsolutions.TypeSxt;
import java.util.Locale;
import net.minecraft.class_10042;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_481;
import net.minecraft.class_490;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class Module3DUI extends Module {
   private static Module3DUI l;
   private final ModeSetting o = this.addSetting(new ModeSetting("Screens", "Which menus open in 3D", "Inventory", "Inventory", "All Containers"));
   private final ModeSetting s = this.addSetting(
      new ModeSetting("Side", "Screen side for the menu; the camera moves over the opposite shoulder", "Right", "Right", "Left")
   );
   private final NumberSetting M = this.addSetting(
      new NumberSetting("Menu Angle", "Degrees the menu turns toward the center of the view", 14.0, 0.0, 45.0, 1.0)
   );
   private final NumberSetting k = this.addSetting(
      new NumberSetting("Menu Screen Height", "On-screen menu height, tabs included, as a percent of the screen", 76.0, 30.0, 90.0, 1.0)
   );
   private final NumberSetting j = this.addSetting(new NumberSetting("Camera Distance", "Camera distance behind the player in blocks", 1.1, 0.6, 4.0, 0.1));
   private final NumberSetting F = this.addSetting(new NumberSetting("Camera Offset", "Sideways camera offset in blocks", 0.5, 0.0, 1.5, 0.05));
   private final NumberSetting u = this.addSetting(new NumberSetting("Camera Height", "Camera height relative to the torso in blocks", 0.1, -0.6, 0.6, 0.05));
   private final NumberSetting T = this.addSetting(new NumberSetting("Camera Pitch", "Camera pitch in degrees; positive looks down", 3.0, -15.0, 40.0, 1.0));
   private final NumberSetting D = this.addSetting(new NumberSetting("Transition", "Camera and menu transition in milliseconds", 320.0, 0.0, 800.0, 10.0));
   private final BooleanSetting d = this.addSetting(new BooleanSetting("Dim Background", "Keep the vanilla darkened backdrop behind the menu", false));
   private final BooleanSetting p = this.addSetting(new BooleanSetting("Show HUD", "Keep the hotbar and HUD visible while a 3D menu is open", true));
   private final ModeSetting q = this.addSetting(
      new ModeSetting(
         "Player Facing",
         "Where your player turns while a 3D menu is open: its own way, around to look AtEStateHelper you, or by Player Turn. Only you see it",
         "Forward",
         "Forward",
         "Camera",
         "Custom"
      )
   );
   private final NumberSetting r = this.addSetting(
      new NumberSetting("Player Turn", "Degrees your player turns from its own facing; 180 faces the camera", 180.0, -180.0, 180.0, 5.0)
   );
   private final W2 R = new W2(0.0);
   private class_5498 I;
   private boolean C;
   private static final double x = 3.5;

   public Module3DUI() {
      super("3D UI", "Third person shoulder view with your inventory in 3D beside you", Category.RENDER, -1);
      l = this;
      this.r.visibleWhen(() -> this.q.pAsBoolean("Custom"));
   }

   public static Module3DUI VAsModule3DUI() {
      return l;
   }

   private boolean KAsBoolean() {
      class_310 class_310 = getMc();
      class_746 class_746 = class_310.field_1724;
      return this.isRuntimeActive()
         && class_746 != null
         && class_310.field_1687 != null
         && class_746.method_5805()
         && !class_746.method_6113()
         && !class_746.method_7325()
         && !AuraCombatState.oAsBoolean()
         && !Freelook.HAsBoolean();
   }

   public boolean rAsBoolean(class_437 arg1) {
      if (this.isEnabled() && true) {
         return arg1 instanceof class_465 && this.KAsBoolean()
            ? this.o.pAsBoolean("All Containers") || arg1 instanceof class_490 || arg1 instanceof class_481
            : false;
      } else {
         return false;
      }
   }

   private double qAsDouble() {
      boolean flag = this.rAsBoolean(getMc().field_1755);
      double d0 = this.R.YAsDouble(flag ? 1.0 : 0.0, this.D.getValue().intValue(), W2.Type_e.CUBIC_OUT);
      return Math.clamp(d0, 0.0, 1.0);
   }

   public static void xAsVoid() {
      Module3DUI module3dui = l;
      if (module3dui != null) {
         module3dui.QuaternionDoubleMath();
      }
   }

   private void QuaternionDoubleMath() {
      if (!this.KAsBoolean()) {
         this.VAsVoid("view unavailable");
         this.R.aAsVoid(0.0);
      } else {
         double d0 = this.qAsDouble();
         if (d0 <= 0.001 && !this.rAsBoolean(getMc().field_1755)) {
            this.VAsVoid("closed");
         } else {
            class_315 class_315 = getMc().field_1690;
            if (this.I == null) {
               this.I = class_315.method_31044();
               ClientLog.XVoidOps("Camera", "3D UI view engaged from {}", this.I);
            } else if (class_315.method_31044() != class_5498.field_26665) {
               ClientLog.XVoidOps("Camera", "3D UI view yielded to perspective {}", class_315.method_31044());
               this.I = null;
               this.R.aAsVoid(0.0);
               return;
            }

            if (class_315.method_31044() != class_5498.field_26665) {
               class_315.method_31043(class_5498.field_26665);
            }
         }
      }
   }

   private void VAsVoid(String arg1) {
      if (this.I != null) {
         class_315 class_315 = getMc().field_1690;
         if (class_315.method_31044() == class_5498.field_26665) {
            class_315.method_31043(this.I);
         }

         ClientLog.XVoidOps("Camera", "3D UI view released ({}), perspective {}", arg1, class_315.method_31044());
         this.I = null;
      }
   }

   public Module3DUI.Type_u GAsModule3DUI_Type_u(class_243 arg1, float arg2, float arg3, class_1297 arg4, float arg5, float arg6) {
      if (!this.isEnabled() || false) {
         return null;
      } else if (this.I != null && arg4 != null) {
         double d0 = this.qAsDouble();
         if (d0 <= 0.001) {
            return null;
         } else {
            class_243 class_243 = arg4.method_30950(arg5);
            class_243 class_243x = this.I.method_31034() ? class_243.method_1031(0.0, arg6, 0.0) : arg1;
            float f = arg4 instanceof class_1309 class_1309 ? class_1309.method_55693() : 1.0F;
            float f2 = arg4.method_5705(arg5);
            float f1 = this.T.getValue().floatValue();
            double PDoubleOps = Math.toRadians(f2);
            double d2 = Math.toRadians(f1);
            class_243 class_243xx = new class_243(-Math.sin(PDoubleOps) * Math.cos(d2), -Math.sin(d2), Math.cos(PDoubleOps) * Math.cos(d2));
            class_243 class_243xxx = new class_243(-Math.cos(PDoubleOps), 0.0, -Math.sin(PDoubleOps));
            class_243 class_243xxxx = class_243.method_1031(0.0, arg4.method_17682() * 0.6 + this.u.getValue() * f, 0.0);
            double d3 = (this.s.pAsBoolean("Right") ? 1 : -1) * this.F.getValue() * f;
            class_243 class_243xxxxx = class_243xxxx.method_1020(class_243xx.method_1021(this.j.getValue() * f)).method_1019(class_243xxx.method_1021(d3));
            class_3965 class_3965 = arg4.method_73183()
               .method_17742(new class_3959(class_243xxxx, class_243xxxxx, class_3960.field_23142, class_242.field_1348, arg4));
            if (class_3965.method_17783() != class_240.field_1333) {
               class_243 class_243xxxxxx = class_3965.method_17784().method_1020(class_243xxxx);
               double VoidPredicate3 = class_243xxxxxx.method_1033();
               class_243xxxxx = VoidPredicate3 < 1.0E-4 ? class_243xxxx : class_243xxxx.method_1019(class_243xxxxxx.method_1021(Math.max(0.0, VoidPredicate3 - 0.2) / VoidPredicate3));
            }

            float f3 = (float)d0;
            class_243 class_243xxxxxx = class_243x.method_35590(class_243xxxxx, f3);
            return new Module3DUI.Type_u(
               class_243xxxxxx.field_1352,
               class_243xxxxxx.field_1351,
               class_243xxxxxx.field_1350,
               arg2 + class_3532.method_15393(f2 - arg2) * f3,
               class_3532.method_16439(f3, arg3, f1)
            );
         }
      } else {
         return null;
      }
   }

   private Module3DUI.Type_t nAsModule3DUI_Type_t(class_1297 arg1, float arg2) {
      if (this.I != null && !this.q.pAsBoolean("Forward") && arg1 != null && arg1 == getMc().field_1724) {
         float f = (float)this.qAsDouble();
         if (f <= 0.001) {
            return null;
         } else if (this.q.pAsBoolean("Custom")) {
            return new Module3DUI.Type_t(arg1.method_5705(arg2) + this.r.getValue().floatValue(), 0.0F / 0.0F, f);
         } else {
            class_243 class_243 = getMc().field_1773.method_19418().method_71156();
            class_243 class_243x = arg1.method_5836(arg2);
            double d0 = class_243.field_1352 - class_243x.field_1352;
            double PDoubleOps = class_243.field_1351 - class_243x.field_1351;
            double d2 = class_243.field_1350 - class_243x.field_1350;
            return new Module3DUI.Type_t((float)Math.toDegrees(Math.atan2(-d0, d2)), (float)(-Math.toDegrees(Math.atan2(PDoubleOps, Math.hypot(d0, d2)))), f);
         }
      } else {
         return null;
      }
   }

   public static void nAsVoid(class_1297 arg0, class_10042 arg1, float arg2) {
      if (l != null && JumpFX.isEnabled() && true) {
         Module3DUI module3dui = l;
         Module3DUI.Type_t module3dui$type_t = module3dui == null ? null : module3dui.nAsModule3DUI_Type_t(arg0, arg2);
         if (module3dui$type_t != null) {
            float f = arg1.field_53446;
            float f1 = f + arg1.field_53447;
            float f2 = module3dui$type_t.weight();
            float f3 = f + class_3532.method_15393(module3dui$type_t.yaw() - f) * f2;
            float f4 = f1 + class_3532.method_15393(module3dui$type_t.yaw() - f1) * f2;
            arg1.field_53446 = f3;
            arg1.field_53447 = class_3532.method_15393(f4 - f3);
            if (!Float.isNaN(module3dui$type_t.pitch())) {
               arg1.field_53448 = class_3532.method_16439(f2, arg1.field_53448, module3dui$type_t.pitch());
            }
         }
      }
   }

   public static float PAsFloat(class_1297 arg0, float arg1, float arg2) {
      if (l != null && JumpFX.isEnabled() && true) {
         Module3DUI module3dui = l;
         Module3DUI.Type_t module3dui$type_t = module3dui == null ? null : module3dui.nAsModule3DUI_Type_t(arg0, arg2);
         return module3dui$type_t == null ? arg1 : arg1 + class_3532.method_15393(module3dui$type_t.yaw() - arg1) * module3dui$type_t.weight();
      } else {
         return arg1;
      }
   }

   public static TypeSxt.Type_n jAsXt_Type_n(class_437 arg0) {
      Module3DUI module3dui = l;
      TypeSxt.Type_n TypeSxt$type_n = module3dui == null ? null : module3dui.OAsXt_Type_n(arg0);
      TypeSxt.LAsVoid(arg0, TypeSxt$type_n);
      return TypeSxt$type_n;
   }

   private TypeSxt.Type_n OAsXt_Type_n(class_437 arg1) {
      if (this.I != null && this.rAsBoolean(arg1)) {
         double d0 = this.qAsDouble();
         if (d0 <= 0.001) {
            return null;
         } else {
            double[] adouble = TypeSxt.vAsDoubleArray2(arg1);
            if (adouble == null) {
               HandledScreenHooksAccessor handledscreenhooksaccessor = (HandledScreenHooksAccessor)arg1;
               adouble = new double[]{
                  handledscreenhooksaccessor.leftPos(),
                  handledscreenhooksaccessor.topPos(),
                  handledscreenhooksaccessor.leftPos() + handledscreenhooksaccessor.imageWidth(),
                  handledscreenhooksaccessor.topPos() + handledscreenhooksaccessor.imageHeight()
               };
            }

            double d16 = adouble[0];
            double PDoubleOps = adouble[1];
            double d2 = adouble[2];
            double d3 = adouble[3];
            double VoidPredicate3 = (d16 + d2) / 2.0;
            double Obf_37bd83b7 = (PDoubleOps + d3) / 2.0;
            int i = this.s.pAsBoolean("Right") ? 1 : -1;
            double d6 = -i * Math.toRadians(this.M.getValue());
            double Obf_e9a65e8b = 3.5 * Math.max(1.0, (d2 - d16) / 2.0);
            double[] adouble1 = TypeSxt.Type_n.ofAsXt_Type_n(VoidPredicate3, Obf_37bd83b7, 0.0, 0.0, 1.0, d6, Obf_e9a65e8b).bounds(d16, PDoubleOps, d2, d3);
            double d8 = 8.0;
            double d9 = arg1.field_22789;
            double d10 = arg1.field_22790;
            double d11 = Math.min(
               Math.min(this.k.getValue() / 100.0 * d10, d10 - 2.0 * d8) / (adouble1[3] - adouble1[1]), (d9 * 0.5 - d8) / (adouble1[2] - adouble1[0])
            );
            double d12 = i > 0 ? d9 * 0.71 : d9 * 0.29;
            double d13 = d12 - d11 * (adouble1[0] + adouble1[2]) / 2.0;
            d13 = i > 0 ? Math.min(d13, d9 - d8 - d11 * adouble1[2]) : Math.max(d13, d8 - d11 * adouble1[0]);
            double d14 = d10 / 2.0 - d11 * (adouble1[1] + adouble1[3]) / 2.0;
            if (d0 >= 0.999 && !this.C) {
               this.C = true;
               ClientLog.XVoidOps(
                  "GUI",
                  "3D UI menu settled: {} content {}..{} x {}..{} (measured={}), scale {}, target {} {} in {}x{}",
                  arg1.getClass().getSimpleName(),
                  Math.round(d16),
                  Math.round(d2),
                  Math.round(PDoubleOps),
                  Math.round(d3),
                  TypeSxt.vAsDoubleArray2(arg1) != null,
                  String.format(Locale.ROOT, "%.2f", d11),
                  Math.round(d13),
                  Math.round(d14),
                  arg1.field_22789,
                  arg1.field_22790
               );
            } else if (d0 < 0.5) {
               this.C = false;
            }

            double d15 = class_3532.method_16436(d0, 1.0, d11);
            return TypeSxt.Type_n.ofAsXt_Type_n(VoidPredicate3, Obf_37bd83b7, class_3532.method_16436(d0, VoidPredicate3, d13), class_3532.method_16436(d0, Obf_37bd83b7, d14), d15, d6 * d0, Obf_e9a65e8b * d15);
         }
      } else {
         return null;
      }
   }

   public static void QuaternionDoubleMath(class_332 arg0, int arg1, int arg2) {
      Module3DUI module3dui = l;
      if (module3dui != null) {
         float f = module3dui.d.getValue() ? 1.0F : (float)(1.0 - module3dui.qAsDouble());
         if (!(f <= 0.01F)) {
            arg0.method_25296(0, 0, arg1, arg2, OAsInt(-1072689136, f), OAsInt(-804253680, f));
         }
      }
   }

   private static int OAsInt(int arg0, float arg1) {
      return Math.round((arg0 >>> 24) * arg1) << 24 | arg0 & 16777215;
   }

   public static boolean WAsBoolean() {
      if (l != null && JumpFX.isEnabled() && true) {
         Module3DUI module3dui = l;
         return module3dui != null && !module3dui.p.getValue() && module3dui.I != null && module3dui.rAsBoolean(getMc().field_1755);
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         ClientLog.XVoidOps(
            "Camera",
            "3D UI active: screens={}, side={}, player facing={}{}",
            this.o.getValue(),
            this.s.getValue(),
            this.q.getValue(),
            this.q.pAsBoolean("Custom") ? " " + this.r.getValue().intValue() + " degrees" : ""
         );
      }
   }

   @Override
   public void onDisable() {
      this.VAsVoid("module inactive");
      this.R.aAsVoid(0.0);
      TypeSxt.LAsVoid(null, null);
   }

   private record Type_t(float yaw, float pitch, float weight) {
   }

   public record Type_u(double x, double y, double z, float yaw, float pitch) {
   }
}

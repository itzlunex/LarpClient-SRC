package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.p5;
import lol.lunexsolutions.w2;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1735;
import net.minecraft.class_5498;

public final class GUIAnimation extends Module {
   private static GUIAnimation H;
   private final BooleanSetting f = this.BAsBooleanSetting("Player List", "Slide the player list in and out", true);
   private final BooleanSetting E = this.BAsBooleanSetting("Inventory", "Animate container entrances with aligned input", true);
   private final BooleanSetting c = this.BAsBooleanSetting("Camera Zoom", "Smooth changes in camera field of view", false);
   private final BooleanSetting o = this.addSetting(
      new BooleanSetting("Chunk Update", "Keep vanilla chunk appearance; turn off to animate newly visible chunks", true) {
         @Override
         public String getDisplayName() {
            return "Native Chunks";
         }
      }
   );
   private final BooleanSetting O = this.BAsBooleanSetting("Perspective Change", "Ease camera distance when switching perspective", false);
   private final BooleanSetting v = this.BAsBooleanSetting("Chat Messages", "Ease received chat, typed chat and client search text into view", true);
   private final BooleanSetting F = this.BAsBooleanSetting("Items", "Animate hovered inventory items", true);
   private final ModeSetting K = this.addSetting(new ModeSetting("Chunk Animation", "Curve for chunk appearance", "Quart", "Quart", "Circ", "Sine", "Cubic"));
   private final NumberSetting s = this.addSetting(
      new NumberSetting("Speed", "Inventory and chunk entrance duration in tenths of a second", 6.0, 2.0, 10.0, 1.0) {
         @Override
         public String getDisplayName() {
            return "Duration";
         }

         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, "%.1f s", this.getValue() / 10.0);
         }

         @Override
         public String getEditValueAsString() {
            return BigDecimal.valueOf(this.getValue() / 10.0).stripTrailingZeros().toPlainString();
         }

         @Override
         public void setFromEditString(String arg1) {
            super.setFromEditString(Double.toString(Double.parseDouble(arg1.strip().replace("s", "")) * 10.0));
         }
      }
   );
   private final w2 P = new w2(0.0);
   private final w2 U = new w2(0.0);
   private final Map<class_1735, GUIAnimation.Type_v> A = new WeakHashMap<>();
   private Object I;
   private float Y = 0.0F / 0.0F;
   private long e;

   public GUIAnimation() {
      super("GUI Animation", "Animate menus, chat, camera changes and chunks", Category.RENDER, -1);
      H = this;
      this.K.visibleWhen(() -> !this.o.getValue());
      this.s.visibleWhen(() -> !this.o.getValue() || this.E.getValue());
   }

   private BooleanSetting BAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
   }

   public static GUIAnimation kAsGUIAnimation() {
      return H;
   }

   public List<Setting<?>> vAsList() {
      return List.of(this.f, this.E, this.v, this.F);
   }

   public List<Setting<?>> XAsList() {
      return List.of(this.c, this.O);
   }

   public List<Setting<?>> qAsList() {
      return List.of(this.o, this.K, this.s);
   }

   public boolean XAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(400) == 365837156 ? this.isRuntimeActive() && this.E.getValue() : false;
   }

   public boolean WAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(401) == 1767869274 ? this.isRuntimeActive() && this.F.getValue() : false;
   }

   public boolean HAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(402) == 1230479689 ? this.isRuntimeActive() && this.v.getValue() : false;
   }

   public boolean ZAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(403) == 142508750 ? this.isRuntimeActive() && !this.o.getValue() : false;
   }

   public boolean xAsBoolean() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(404) == 936643314) {
         SmoothCamera smoothcamera = SmoothCamera.XAsSmoothCamera();
         return this.isRuntimeActive() && this.O.getValue() && p5.NAsP5_Type_u() == p5.Type_u.NONE && (smoothcamera == null || !smoothcamera.isRuntimeActive());
      } else {
         return false;
      }
   }

   public float aAsFloat() {
      if (this.isRuntimeActive() && this.f.getValue()) {
         boolean flag = getMc().field_1690.field_1907.method_1434();
         return (float)Math.clamp(this.P.bAsDouble(flag ? 1.0 : 0.0, flag ? 240 : 190), 0.0, 1.0);
      } else {
         return getMc().field_1690.field_1907.method_1434() ? 1.0F : 0.0F;
      }
   }

   public boolean pAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(405) == 648186203 ? this.isRuntimeActive() && this.f.getValue() : false;
   }

   public long LAsLong() {
      return Math.round(this.s.getValue() * 100.0);
   }

   public float wAsFloat(long arg1) {
      if (!this.isEnabled() || RecoveredRuntimeOperations.m2(406) != 662079597) {
         return 1.0F;
      } else if (!this.XAsBoolean()) {
         return 1.0F;
      } else {
         double d0 = Math.clamp((System.nanoTime() - arg1) / (this.LAsLong() * 1000000.0), 0.0, 1.0);
         return (float)(0.86 + 0.14 * w2.Type_e.BACK_OUT.zAsDouble(d0));
      }
   }

   public double uAsDouble(double arg1, double arg3, float arg5) {
      return arg3 + (arg1 - arg3) / Math.max(0.01F, arg5);
   }

   public float MAsFloat(class_1735 arg1, boolean arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(407) == 1409723825) {
         long i = System.nanoTime();
         GUIAnimation.Type_v guianimation$type_v = this.A.get(arg1);
         float f = guianimation$type_v == null ? 1.0F : guianimation$type_v.scale;
         double d0 = guianimation$type_v == null ? 0.0 : Math.clamp((i - guianimation$type_v.time) * 1.0E-9, 0.0, 0.1);
         float f1 = (float)(f + ((arg2 ? 1.12 : 1.0) - f) * (1.0 - Math.exp(-(arg2 ? 6.5 : 5.0) * d0)));
         this.A.put(arg1, new GUIAnimation.Type_v(f1, i));
         return f1;
      } else {
         return 1.0F;
      }
   }

   public double yAsDouble(double arg1) {
      arg1 = Math.clamp(arg1, 0.0, 1.0);
      String sx = this.K.getValue();

      return switch (sx) {
         case "Circ" -> Math.sqrt(1.0 - (arg1 - 1.0) * (arg1 - 1.0));
         case "Sine" -> Math.sin(arg1 * 3.141592653589793 / 2.0);
         case "Cubic" -> 1.0 - Math.pow(1.0 - arg1, 3.0);
         default -> 1.0 - Math.pow(1.0 - arg1, 4.0);
      };
   }

   public float LAsFloat(boolean arg1) {
      class_5498 class_5498 = getMc().field_1690.method_31044();
      if (!this.xAsBoolean()) {
         this.I = class_5498;
         this.U.aAsVoid(arg1 ? 1.0 : 0.0);
         return arg1 ? 1.0F : 0.0F;
      } else {
         if (this.I == null) {
            this.U.aAsVoid(arg1 ? 1.0 : 0.0);
         } else if (this.I != class_5498 && arg1 && this.I != class_5498.field_26664) {
            this.U.aAsVoid(0.0);
         }

         this.I = class_5498;
         return (float)this.U.bAsDouble(arg1 ? 1.0 : 0.0, 320);
      }
   }

   public float qAsFloat(float arg1) {
      if (!this.isEnabled() || RecoveredRuntimeOperations.m2(408) != 1962496470) {
         return arg1;
      } else if (this.isRuntimeActive() && this.c.getValue() && p5.NAsP5_Type_u() == p5.Type_u.NONE) {
         long i = System.nanoTime();
         if (Float.isNaN(this.Y)) {
            this.Y = arg1;
         } else {
            this.Y = this.Y + (arg1 - this.Y) * (float)(1.0 - Math.exp(-12.0 * Math.clamp((i - this.e) * 1.0E-9, 0.0, 0.1)));
         }

         this.e = i;
         return this.Y;
      } else {
         this.Y = 0.0F / 0.0F;
         return arg1;
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(409) != 1766383853) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.XAsVoid("GUI", "GUI Animation active: chat and typed input={}, native editing remains immediate", this.v.getValue());
      }
   }

   @Override
   public void onDisable() {
      ClientLog.XAsVoid("GUI", "GUI Animation inactive; text motion settles on the next extraction");
      this.P.aAsVoid(0.0);
      this.U.aAsVoid(0.0);
      this.A.clear();
      this.I = null;
      this.Y = 0.0F / 0.0F;
      this.e = 0L;
   }

   private record Type_v(float scale, long time) {
   }
}

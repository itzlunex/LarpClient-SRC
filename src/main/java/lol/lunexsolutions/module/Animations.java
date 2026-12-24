package lol.lunexsolutions.module;

import com.google.gson.JsonObject;
import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.ProfileManager;
import lol.lunexsolutions.dx;
import lol.lunexsolutions.mb;
import lol.lunexsolutions.pq;
import java.util.List;
import net.minecraft.class_1306;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;

public class Animations extends Module {
   private final ModeSetting G = this.addSetting(new ModeSetting("Swing", "Swing preset", "Module 6", dx.N) {
      @Override
      public String getDisplayName() {
         return "Mode";
      }

      @Override
      public void setValue(String arg1) {
         super.setValue(Animations.KAsString(arg1));
      }
   });
   private final BooleanSetting W = this.JAsBooleanSetting("Only with aura", "Use swing presets while Kill Aura has a target", false);
   private final NumberSetting U = this.aAsNumberSetting("Legacy Strength", "Classic preset strength", 20.0, 20.0, 75.0, 0.1);
   private final NumberSetting V = this.aAsNumberSetting("Swing Strength", "Preset movement strength", 8.0, 1.0, 10.0, 0.1);
   private final NumberSetting I = this.aAsNumberSetting("Angle", "Module 2 and Module 4 angle", 100.0, 0.0, 360.0, 1.0);
   private final NumberSetting B = this.aAsNumberSetting("Turn", "Shift and Break turn", 0.0, -90.0, 90.0, 0.5);
   private final NumberSetting p = this.aAsNumberSetting("Down Strength", "Additional downward swing movement", 0.0, 0.0, 1.0, 0.05);
   private final NumberSetting e = this.aAsNumberSetting("Distance", "Preset depth", 0.25, 0.0, 0.8, 0.01);
   private final BooleanSetting a = this.JAsBooleanSetting("Smooth Motion", "Ease swing progress", true);
   private final NumberSetting m = this.aAsNumberSetting("Smooth Amount", "Blend cubic easing", 0.65, 0.0, 1.0, 0.05);
   private final NumberSetting t = this.aAsNumberSetting("Motion Curve", "Progress curve exponent", 1.0, 0.45, 2.5, 0.05);
   private final BooleanSetting w = this.JAsBooleanSetting("Item 360", "Continuously rotate held items", false);
   private final ModeSetting Y = this.addSetting(new ModeSetting("Spin Axis", "Continuous spin axis", "X", "X", "Y", "Z"));
   private final NumberSetting K = this.aAsNumberSetting("Spin Speed", "Continuous spin speed", 3.6, 0.2, 12.0, 0.1);
   private final BooleanSetting A = this.JAsBooleanSetting("Slow", "Override local hand swing duration", false);
   private final NumberSetting i = this.aAsNumberSetting("Speed", "Swing duration in ticks", 12.0, 1.0, 50.0, 1.0);
   private final dx.Type_r y = new dx.Type_r();
   private Object Z;
   private Object H;
   private final pq L = new pq();
   private static Animations R;
   public static int d;
   private static final String[] b = new String[]{
      "Mode 4", "Mode 2", "None", "Mode 1", "Swipe", "Twist", "Module 6", "Mode 5", "Mode 3", "Default", "Spin", "Smooth 2", "Smooth", "Old", "Normal"
   };

   public Animations() {
      super("Animations", "Customize swing presets and held-item spin", Category.VISUALS, -1);
      R = this;
      this.U.visibleWhen(() -> this.G.pAsBoolean("Mode 2") || this.G.pAsBoolean("Mode 3") || this.G.pAsBoolean("Mode 4"));
      this.V.visibleWhen(() -> {
         String s = this.G.getValue();

         return switch (s) {
            case "Module 1", "Module 2", "Module 3", "Module 4", "Module 6", "Module 7", "Shift", "Break", "Lunge", "Spear", "Jelly", "Shake" -> true;
            default -> false;
         };
      });
      this.p.visibleWhen(() -> {
         String s = this.G.getValue();

         return switch (s) {
            case "Mode 1", "Mode 2", "Mode 3", "Mode 4", "Mode 5", "Module 8" -> false;
            default -> true;
         };
      });
      this.e.visibleWhen(() -> {
         String s = this.G.getValue();

         return switch (s) {
            case "Module 2", "Module 4", "Slant", "Triangle", "Shift", "Break", "Lunge", "Spear", "Down", "Jelly", "Shake" -> true;
            default -> false;
         };
      });
      this.I.visibleWhen(() -> this.G.pAsBoolean("Module 2") || this.G.pAsBoolean("Module 4"));
      this.B.visibleWhen(() -> this.G.pAsBoolean("Shift") || this.G.pAsBoolean("Break"));
      this.m.visibleWhen(this.a::getValue);
      this.Y.visibleWhen(this.w::getValue);
      this.K.visibleWhen(this.w::getValue);
      this.i.visibleWhen(this.A::getValue);
      this.G.onChanged(arg1 -> this.y.EAsVoid());
      this.aAsNumberSetting("Duration", "Retained legacy value", 1.0, 0.25, 3.0, 0.05).visibleWhen(() -> false);
      this.aAsNumberSetting("Strength", "Retained legacy value", 1.0, 0.0, 3.0, 0.05).visibleWhen(() -> false);
      this.JAsBooleanSetting("Only During Swing", "Retained legacy value", false).visibleWhen(() -> false);
      this.JAsBooleanSetting("Equip Motion", "Retained legacy value", false).visibleWhen(() -> false);
      this.JAsBooleanSetting("Animate Offhand", "Retained legacy value", false).visibleWhen(() -> false);
   }

   private NumberSetting aAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   private BooleanSetting JAsBooleanSetting(String arg1, String arg2, boolean arg3) {
      return this.addSetting(new BooleanSetting(arg1, arg2, arg3));
   }

   public static Animations oAsAnimations() {
      return R;
   }

   public List<Setting<?>> JAsList() {
      return List.of(this.G, this.W, this.U, this.V, this.I, this.B, this.p, this.e, this.a, this.A, this.i);
   }

   public List<Setting<?>> SAsList() {
      return List.of(this.m, this.t, this.w, this.Y, this.K);
   }

   @Override
   public String getDisplayName() {
      return "SwingAnimation";
   }

   public String XAsString() {
      return this.G.getValue();
   }

   private boolean BAsBoolean() {
      Aura aura = Aura.fAsAura();
      return aura != null && aura.hAsLivingEntity() != null;
   }

   public boolean UAsBoolean(class_1306 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(393) == 1496589807) {
         class_746 class_746 = getMc().field_1724;
         return this.isRuntimeActive() && class_746 != null && class_746.method_6068() == arg1;
      } else {
         return false;
      }
   }

   public boolean KAsBoolean(class_1306 arg1) {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(394) == 753992072 ? this.UAsBoolean(arg1) && (!this.W.getValue() || this.BAsBoolean()) : false;
   }

   public boolean qAsBoolean() {
      return false;
   }

   public boolean CAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(395) == 912529518 ? this.A.getValue() : false;
   }

   public int vAsInt(int arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(396) == 1450467228) {
         return this.A.getValue() ? this.i.getValue().intValue() : arg1;
      } else {
         return arg1;
      }
   }

   private void BAsVoid() {
      class_310 class_310 = getMc();
      if (this.Z != class_310.field_1724 || this.H != class_310.field_1687) {
         this.y.EAsVoid();
         this.L.nAsVoid();
         this.Z = class_310.field_1724;
         this.H = class_310.field_1687;
      }
   }

   public void sAsVoid(class_4587 arg1, class_1306 arg2, float arg3) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(397) == 172725971) {
         this.BAsVoid();
         dx.kAsVoid(
            arg1,
            this.G.getValue(),
            arg2 == class_1306.field_6182,
            arg3,
            new dx.Type_j(
               this.U.getValue().floatValue(),
               this.V.getValue().floatValue(),
               this.I.getValue().floatValue(),
               this.B.getValue().floatValue(),
               this.p.getValue().floatValue(),
               this.e.getValue().floatValue(),
               this.a.getValue(),
               this.m.getValue().floatValue(),
               this.t.getValue().floatValue()
            ),
            this.y
         );
      }
   }

   public void xAsVoid(class_4587 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(398) == 527315960 && this.isRuntimeActive() && this.w.getValue()) {
         this.BAsVoid();
         float f = (float)Math.toDegrees(this.L.uAsDouble(mb.RAsDouble(), this.K.getValue() / 4.0) % 6.283185307179586);
         String s = this.Y.getValue();

         arg1.method_22907(switch (s) {
            case "Y" -> class_7833.field_40716.rotationDegrees(f);
            case "Z" -> class_7833.field_40718.rotationDegrees(f);
            default -> class_7833.field_40714.rotationDegrees(f);
         });
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(399) != 881092045) {
         throw new AuthorizationChangedException();
      } else {
         this.oAsVoid();
         ClientLog.GAsVoid("SwingAnimation", "Activated preset {}", this.G.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.oAsVoid();
      ClientLog.GAsVoid("SwingAnimation", "Cleared swing cycle and item spin state");
   }

   private void oAsVoid() {
      this.y.EAsVoid();
      this.Z = this.H = null;
      this.L.nAsVoid();
   }

   public static String KAsString(String arg0) {
      byte b0 = -1;
      boolean flag = Emotes.B;
      switch (arg0.hashCode()) {
         case -1955878649:
            String[] astring = b;
            if (!arg0.equals(astring[14])) {
               break;
            }

            b0 = 0;
            if (!flag) {
               break;
            }

            int i = ProfileManager.sm;
            ProfileManager.sm = ++i;
         case -1085510111:
            String[] astring1 = b;
            if (!arg0.equals(astring1[9])) {
               break;
            }

            b0 = 1;
            if (!flag) {
               break;
            }
         case 2433880:
            String[] astring2 = b;
            if (!arg0.equals(astring2[2])) {
               break;
            }

            b0 = 2;
            if (!flag) {
               break;
            }
         case 80301850:
            String[] astring3 = b;
            if (!arg0.equals(astring3[4])) {
               break;
            }

            b0 = 3;
            if (!flag) {
               break;
            }
         case -1814666802:
            String[] astring4 = b;
            if (!arg0.equals(astring4[12])) {
               break;
            }

            b0 = 4;
            if (!flag) {
               break;
            }
         case 79367:
            String[] astring5 = b;
            if (!arg0.equals(astring5[13])) {
               break;
            }

            b0 = 5;
            if (!flag) {
               break;
            }
         case -138073504:
            String[] astring6 = b;
            if (!arg0.equals(astring6[11])) {
               break;
            }

            b0 = 6;
            if (!flag) {
               break;
            }
         case 81225479:
            String[] astring7 = b;
            if (!arg0.equals(astring7[5])) {
               break;
            }

            b0 = 7;
            if (!flag) {
               break;
            }
         case 2583650:
            String[] astring8 = b;
            if (arg0.equals(astring8[10])) {
               b0 = 8;
            }
      }
      return switch (b0) {
         case 0, 1, 2 -> {
            String[] astring13 = b;
            yield astring13[3];
         }
         case 3 -> {
            String[] astring12 = b;
            yield astring12[1];
         }
         case 4, 5 -> {
            String[] astring11 = b;
            yield astring11[6];
         }
         case 6 -> {
            String[] astring10 = b;
            yield astring10[8];
         }
         case 7 -> {
            String[] astring9 = b;
            yield astring9[0];
         }
         case 8 -> b[7];
         default -> arg0;
      };
   }

   public static void QAsVoid(JsonObject arg0) {
      if (arg0.has("Swing") && arg0.get("Swing").isJsonPrimitive() && arg0.getAsJsonPrimitive("Swing").isString()) {
         arg0.addProperty("Swing", KAsString(arg0.get("Swing").getAsString()));
      }

      if (arg0.has("Swing Speed")) {
         if (!arg0.has("Duration")) {
            try {
               double d0 = arg0.get("Swing Speed").getAsDouble();
               if (Double.isFinite(d0)) {
                  arg0.addProperty("Duration", Math.clamp(d0 / 6.0, 0.25, 3.0));
               }
            } catch (RuntimeException runtimeexception) {
            }
         }

         arg0.remove("Swing Speed");
      }
   }
}

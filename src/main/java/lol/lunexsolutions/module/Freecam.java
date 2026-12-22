package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.q240a4660874b1b31.ClientPlayNetworkHandlerAccessor;
import lol.lunexsolutions.obf.q240a4660874b1b31.WorldRendererAccessor;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.KeybindNames;
import lol.lunexsolutions.SessionManager;
import lol.lunexsolutions.MovementInputVec;
import lol.lunexsolutions.AuraCombatState;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_10185;
import net.minecraft.class_1923;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_631;
import net.minecraft.class_638;
import net.minecraft.class_746;

public class Freecam extends Module {
   private final NumberSetting C = this.addSetting(new NumberSetting("Speed", "Detached camera speed", 1.0, 0.1, 50.0, 0.1));
   private final NumberSetting d = this.addSetting(new NumberSetting("Vertical", "Vertical speed multiplier", 1.0, 0.2, 5.0, 0.05) {
      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, "%.2f", this.getValue());
      }
   });
   private final BooleanSetting F = this.addSetting(new BooleanSetting("Smooth", "Use smooth half-speed camera travel", true));
   private final BooleanSetting q = this.addSetting(new BooleanSetting("Body", "Show your body from the detached camera", true));
   private final BooleanSetting V = this.addSetting(new BooleanSetting("Hands", "Show first-person hands while detached", true));
   private final BooleanSetting T = this.addSetting(new BooleanSetting("Keys Move Body", "Also steer your body with movement keys", false));
   private final BooleanSetting i = this.addSetting(new BooleanSetting("Keep Walking", "Carry movement held when Freecam starts", true));
   private final BooleanSetting x = this.addSetting(new BooleanSetting("Scroll Speed", "Adjust camera speed with the mouse wheel", true));
   private final BooleanSetting t = this.addSetting(new BooleanSetting("Reset Scroll Speed", "Keep wheel changes temporary until Freecam ends", true));
   private final NumberSetting Y = this.addSetting(
      new NumberSetting("Chunks", "Client chunk-view radius, within server-provided terrain", 12.0, 2.0, 32.0, 1.0)
   );
   private final ModeSetting H = this.addSetting(
      new ModeSetting("Activation", "Toggle the module key or keep it held to use Freecam", "Toggle", "Toggle", "Hold")
   );
   private final MovementInputVec M = new MovementInputVec();
   private static Freecam E;
   private class_746 B;
   private class_638 A;
   private MovementInputVec.Type_s K;
   private boolean g;
   private boolean Q;
   private boolean P;

   @Override
   public Module.Type_s getTickPhase() {
      return Module.Type_s.CAMERA;
   }

   @Override
   public Set<k> getNetworkImpacts() {
      return Set.of(k.VANILLA_INPUT);
   }

   public Freecam() {
      super("Freecam", "Explore with a detached camera", Category.PLAYER, -1);
      E = this;
      this.t.visibleWhen(this.x::getValue);
      this.C.onChanged(arg1 -> this.M.sAsVoid());
      this.i.onChanged(arg1 -> {
         if (!arg1) {
            this.M.EmptyActionMarker();
         }
      });
      this.H.onChanged(arg1 -> {
         if (this.eAsBoolean() || this.P) {
            this.setEnabled(false);
         }
      });
   }

   public boolean eAsBoolean() {
      return this.H.pAsBoolean("Hold");
   }

   private boolean OAsBoolean() {
      return KeybindNames.sAsBoolean(getMc().method_22683().method_4490(), this.getKeyBind());
   }

   public boolean IAsBoolean() {
      if (!this.isEnabled() || false) {
         return false;
      } else if (this.eAsBoolean() && this.OAsBoolean()) {
         this.P = true;
         this.enable();
         return this.isEnabled();
      } else {
         return false;
      }
   }

   @Override
   public void enable() {
      if (!this.eAsBoolean() || this.P) {
         super.enable();
      }
   }

   @Override
   public void disable() {
      this.P = false;
      super.disable();
   }

   @Override
   public void suspendForDisconnect() {
      if (this.eAsBoolean()) {
         this.disable();
      } else {
         super.suspendForDisconnect();
      }
   }

   public static void XVoidOps() {
      Freecam freecam = E;
      if (freecam != null && freecam.eAsBoolean() && freecam.isEnabled()) {
         class_310 class_310 = getMc();
         if (class_310 == null
            || class_310.field_1724 == null
            || class_310.field_1687 == null
            || !class_310.field_1724.method_5805()
            || class_310.field_1755 != null
            || class_310.method_18506() != null
            || !class_310.method_1569()
            || !SessionManager.HAsBoolean()
            || freecam.B != null && (freecam.B != class_310.field_1724 || freecam.A != class_310.field_1687)
            || !freecam.OAsBoolean()) {
            freecam.setEnabled(false);
         }
      }
   }

   @Override
   public void setKeyBind(int arg1) {
      if (this.eAsBoolean() && arg1 != this.getKeyBind()) {
         this.setEnabled(false);
      }

      super.setKeyBind(arg1);
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         class_310 class_310 = getMc();
         this.B = class_310.field_1724;
         this.A = class_310.field_1687;
         AuraCombatState.jAsVoid(AuraCombatState.Type_u.FREECAM);
         this.M.PlayerActionHandler(MovementInputVec.tAsPlayerInput(xAsPlayerInput(), this.B.field_3913.field_54155), this.B.method_5715(), this.i.getValue());
         this.TextStyleHelper(true);
         this.VAsVoid();
         this.mAsVoid();
         ClientLog.GenericVoidOps(
            "Freecam",
            "Detached camera acquired; activation={}, speed={}, smooth={}, carry={}, body keys={}",
            this.H.getValue(),
            this.C.getValue(),
            this.F.getValue(),
            this.i.getValue(),
            this.T.getValue()
         );
         ClientLog.XVoidOps("Freecam", "Terrain visibility starts from loaded columns in view, including across unloaded camera chunks");
      }
   }

   @Override
   public void onDisable() {
      class_310 class_310 = getMc();

      try {
         if (this.A != null && this.B != null) {
            class_1923 class_1923 = this.B.method_31476();
            this.A.method_2935().method_20317(class_1923.field_9181, class_1923.field_9180);
            this.A.method_2935().method_20180(this.GAsInt());
         }

         if (this.B == class_310.field_1724 && this.A == class_310.field_1687 && this.B != null && this.B.method_5805()) {
            if (this.g && this.B.method_31549().field_7478 && !this.B.method_31549().field_7479) {
               this.B.method_31549().field_7479 = this.Q;
            }

            this.B.field_3913.field_54155 = class_10185.field_54098;
         }
      } finally {
         this.P = false;
         this.g = false;
         this.B = null;
         this.A = null;
         this.K = null;
         this.M.DAsVoid();
         AuraCombatState.GenericVoidOps(AuraCombatState.Type_u.FREECAM);
         if (class_310.field_1687 != null) {
            ((WorldRendererAccessor)class_310.field_1769).occlusionGraph().method_52817();
         }

         ClientLog.GenericVoidOps("Freecam", "Released camera, body input and chunk view");
      }
   }

   @Override
   public void onTick() {
      if (true) {
         XVoidOps();
         if (this.isRuntimeActive()) {
            AuraCombatState.jAsVoid(AuraCombatState.Type_u.FREECAM);
            this.TextStyleHelper(false);
            this.VAsVoid();
            AuraCombatState.DAsVoid(this.M.bAsDouble(this.C.getValue(), this.t.getValue()), this.d.getValue(), this.F.getValue());
            this.mAsVoid();
         }
      }
   }

   public static boolean yAsBoolean() {
      return E != null && PetAnimationController.isEnabled() && true ? AuraCombatState.oAsBoolean() : false;
   }

   public static boolean bAsBoolean() {
      return E != null && PetAnimationController.isEnabled() && true ? E != null && E.q.getValue() : false;
   }

   public static boolean oAsBoolean() {
      return E != null && PetAnimationController.isEnabled() && true ? E != null && E.V.getValue() : false;
   }

   public static class_10185 yAsPlayerInput(class_10185 arg0) {
      if (E != null && PetAnimationController.isEnabled() && true) {
         Freecam freecam = E;
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return freecam != null && class_310.field_1755 == null && class_310.method_1569()
            ? freecam.M.pAsPlayerInput(arg0, freecam.T.getValue())
            : class_10185.field_54098;
      } else {
         return arg0;
      }
   }

   public static class_10185 xAsPlayerInput() {
      class_315 class_315 = class_310.method_1551().field_1690;
      return new class_10185(
         class_315.field_1894.method_1434(),
         class_315.field_1881.method_1434(),
         class_315.field_1913.method_1434(),
         class_315.field_1849.method_1434(),
         class_315.field_1903.method_1434(),
         class_315.field_1832.method_1434(),
         class_315.field_1867.method_1434()
      );
   }

   private void TextStyleHelper(boolean arg1) {
      if (this.B != null) {
         this.M
            .jAsVoid(
               MovementInputVec.tAsPlayerInput(xAsPlayerInput(), this.B.field_3913.field_54155),
               this.i.getValue(),
               this.T.getValue(),
               this.B.method_5715(),
               new class_241(this.B.field_6212, this.B.field_6250),
               this.B.method_18798(),
               this.B.method_36454(),
               arg1
            );
      }
   }

   private void VAsVoid() {
      if (this.B != null && this.B.method_31549().field_7478) {
         if (!this.g) {
            this.Q = this.B.method_31549().field_7479;
            this.g = true;
         }

         this.B.method_31549().field_7479 = false;
      }
   }

   public static void QuaternionDoubleMath() {
      if (E != null) {
         E.g = false;
      }
   }

   private void mAsVoid() {
      if (this.A != null && this.B != null) {
         class_1923 class_1923 = this.B.method_31476();
         MovementInputVec.Type_s MovementInputVec$type_s = MovementInputVec.yAsOt_Type_s(AuraCombatState.dAsVec3d(1.0F), class_1923.field_9181, class_1923.field_9180, this.Y.getValue().intValue(), this.GAsInt());
         class_631 class_631 = this.A.method_2935();
         class_631.method_20317(MovementInputVec$type_s.x(), MovementInputVec$type_s.z());
         class_631.method_20180(MovementInputVec$type_s.radius());
         if (!MovementInputVec$type_s.equals(this.K)) {
            ((WorldRendererAccessor)getMc().field_1769).occlusionGraph().method_52817();
            this.K = MovementInputVec$type_s;
         }
      }
   }

   private int GAsInt() {
      return this.B == null ? getMc().field_1690.method_38521() : ((ClientPlayNetworkHandlerAccessor)this.B.field_3944).serverChunkRadius();
   }

   public static boolean QAsBoolean(double arg0) {
      if (E != null && PetAnimationController.isEnabled() && true) {
         Freecam freecam = E;
         class_310 class_310 = net.minecraft.class_310.method_1551();
         if (freecam != null
            && AuraCombatState.oAsBoolean()
            && freecam.x.getValue()
            && class_310.field_1755 == null
            && class_310.method_18506() == null
            && class_310.method_1569()) {
            if (!freecam.M.uAsBoolean(arg0, freecam.C.getValue(), freecam.t.getValue())) {
               return false;
            } else {
               if (!freecam.t.getValue()) {
                  freecam.C.setClampedValue(freecam.C.getValue() * (arg0 > 0.0 ? 1.2 : 0.8333333333333334));
               }

               ClientLog.XVoidOps("Freecam", "Wheel camera speed={}", freecam.M.bAsDouble(freecam.C.getValue(), freecam.t.getValue()));
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}

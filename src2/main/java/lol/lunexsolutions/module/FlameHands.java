package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.FlameParticles;
import java.util.List;
import java.util.Locale;

public final class FlameHands extends Module {
   private static FlameHands x;
   public final ModeSetting u = this.addSetting(new ModeSetting("Hands", "Hands that emit flames", "Both", "Both", "Main Only", "Off Only"));
   public final ModeSetting t = this.addSetting(new ModeSetting("Render Mode", "Reference particle texture", "Bloom", "Bloom", "Glow"));
   public final ModeSetting b = this.addSetting(new ModeSetting("Color Mode", "Particle color animation", "Static", "Static", "Gradient", "Rainbow"));
   public final ColorSetting T = this.addSetting(new ColorSetting("Primary Color", "Color at emission", -45036));
   public final ColorSetting s = this.addSetting(new ColorSetting("Secondary Color", "Gradient destination", -14336));
   public final NumberSetting c = this.addSetting(UAsNumberSetting("Size", "Particle diameter", 0.25, 0.05, 0.8, 0.01));
   public final NumberSetting z = this.addSetting(UAsNumberSetting("Density", "Particles emitted per second per hand", 100.0, 10.0, 300.0, 5.0));
   public final NumberSetting B = this.addSetting(UAsNumberSetting("Lifetime", "Particle life in seconds", 0.35, 0.1, 2.0, 0.05));
   public final NumberSetting C = this.addSetting(UAsNumberSetting("Buoyancy", "Upward acceleration", 0.5, 0.0, 2.0, 0.05));
   public final NumberSetting U = this.addSetting(UAsNumberSetting("Turbulence", "Random swirling motion", 0.3, 0.0, 1.0, 0.05));
   public final NumberSetting i = this.addSetting(UAsNumberSetting("Inertia Lag", "Response to camera and player movement", 0.5, 0.0, 1.0, 0.05));
   public final BooleanSetting r = this.addSetting(new BooleanSetting("Only When Holding", "Emit only from hands holding an item", false));

   private static NumberSetting UAsNumberSetting(String arg0, String arg1, double arg2, double arg4, double arg6, double arg8) {
      return new NumberSetting(arg0, arg1, arg2, arg4, arg6, arg8) {
         @Override
         public String getDisplayName() {
            return arg0.equals("Inertia Lag") ? "Inertia/Lag" : arg0;
         }

         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, arg8 >= 1.0 ? "%.0f" : "%.2f", this.getValue());
         }
      };
   }

   public FlameHands() {
      super("Flame Hands", "Animated flames attached to first-person hands", Category.VISUALS, -1);
      x = this;
      this.T.visibleWhen(() -> !this.b.pAsBoolean("Rainbow"));
      this.s.visibleWhen(() -> this.b.pAsBoolean("Gradient"));
      this.u.onChanged(arg0 -> FlameParticles.UAsVoid());
      this.r.onChanged(arg0 -> FlameParticles.UAsVoid());
   }

   public static FlameHands pAsFlameHands() {
      return x;
   }

   public List<Setting<?>> MAsList() {
      return List.of(this.u, this.r, this.t, this.c, this.z, this.B);
   }

   public List<Setting<?>> iAsList() {
      return List.of(this.b, this.T, this.s);
   }

   public List<Setting<?>> UAsList() {
      return List.of(this.C, this.U, this.i);
   }

   public boolean hAsBoolean(boolean arg1, boolean arg2) {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(332) == 1650590
         ? (!this.r.getValue() || arg2) && (!this.u.pAsBoolean("Main Only") || arg1) && (!this.u.pAsBoolean("Off Only") || !arg1)
         : false;
   }

   public FlameParticles.Type_z nAsLh_Type_z() {
      return new FlameParticles.Type_z(
         this.c.getValue().floatValue(),
         this.z.getValue().floatValue(),
         this.B.getValue().floatValue(),
         this.C.getValue().floatValue(),
         this.U.getValue().floatValue(),
         this.i.getValue().floatValue(),
         this.T.getValue(),
         this.s.getValue(),
         this.b.getValue()
      );
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(333) != 508505052) {
         throw new AuthorizationChangedException();
      } else {
         FlameParticles.UAsVoid();
         ClientLog.XAsVoid("FlameHands", "Activated hand-attached reference particles");
      }
   }

   @Override
   public void onDisable() {
      FlameParticles.UAsVoid();
      ClientLog.XAsVoid("FlameHands", "Cleared both hand particle histories");
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(334) == 169031706) {
         FlameParticles.bAsVoid();
      }
   }
}

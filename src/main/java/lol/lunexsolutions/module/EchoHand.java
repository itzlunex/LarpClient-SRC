package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.HandEffectRenderer;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.mb;
import java.awt.Color;
import java.util.List;
import java.util.Locale;

public final class EchoHand extends Module {
   private static EchoHand Q;
   public final ModeSetting L = this.addSetting(new ModeSetting("Mode", "History material", "Echo Trail", "Echo Trail", "Flame"));
   public final BooleanSetting t = this.addSetting(new BooleanSetting("Echo Trail", "Enable the echo trail material", true));
   public final NumberSetting a = this.qAsNumberSetting("Strength", 0.75, 0.05, 1.5, 0.05, false);
   public final NumberSetting K = this.qAsNumberSetting("Radius", 11.0, 2.0, 28.0, 0.5, false);
   public final NumberSetting E = this.qAsNumberSetting("Trail", 0.84, 0.55, 0.96, 0.01, false);
   public final NumberSetting R = this.qAsNumberSetting("Lag", 1.15, 0.0, 3.0, 0.05, false);
   public final ColorSetting l = this.addSetting(new ColorSetting("Color", "Echo color and opacity", -924394030));
   public final BooleanSetting U = this.addSetting(new BooleanSetting("Outside Only", "Keep echoes outside the current hand silhouette", true));
   public final ModeSetting I = this.addSetting(new ModeSetting("Flame Color", "Flame color source", "Custom", "Custom", "Client", "Rainbow"));
   public final ColorSetting p = this.addSetting(new ColorSetting("Flame Color Value", "Flame color and opacity", -419430401));
   public final NumberSetting k = this.qAsNumberSetting("Flame Strength", 0.85, 0.0, 2.0, 0.05, true);
   public final NumberSetting b = this.qAsNumberSetting("Rise Speed", 0.0, 0.0, 2.0, 0.05, true);
   public final NumberSetting B = this.qAsNumberSetting("Wobble", 0.65, 0.0, 2.0, 0.05, true);
   public final NumberSetting c = this.qAsNumberSetting("Length", 0.95, 0.1, 2.5, 0.05, true);
   public final NumberSetting r = this.qAsNumberSetting("Flame Brightness", 0.9, 0.0, 2.0, 0.05, true);
   public final NumberSetting o = this.qAsNumberSetting("Width", 1.0, 0.1, 3.0, 0.05, true);
   public final NumberSetting y = this.qAsNumberSetting("Fire", 1.0, 0.0, 3.0, 0.05, true);
   public final NumberSetting S = this.qAsNumberSetting("Turbulence", 1.0, 0.0, 3.0, 0.05, true);
   public final BooleanSetting D = this.addSetting(new BooleanSetting("Only Items", "Require an item in either hand for the flame material", false));

   public EchoHand() {
      super("EchoHand", "Colored motion history around first-person hands and items", Category.RENDER, -1);
      Q = this;
      this.t.visibleWhen(() -> !this.oAsBoolean());

      for (Setting setting : List.of(this.a, this.K, this.E, this.R, this.l, this.U)) {
         setting.visibleWhen(() -> !this.oAsBoolean() && this.t.getValue());
      }

      this.I.visibleWhen(this::oAsBoolean);
      this.p.visibleWhen(() -> this.oAsBoolean() && this.I.getValue().equals("Custom"));
      this.D.visibleWhen(this::oAsBoolean);
      this.L.onChanged(arg0 -> HandEffectRenderer.KAsVoid());
      this.t.onChanged(arg0 -> HandEffectRenderer.KAsVoid());
   }

   private NumberSetting qAsNumberSetting(String arg1, double arg2, double arg4, double arg6, double arg8, boolean arg10) {
      NumberSetting numbersetting = this.addSetting(new NumberSetting(arg1, arg1 + " of the history material", arg2, arg4, arg6, arg8) {
         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, arg8 >= 0.5 ? "%.1f" : "%.2f", this.getValue());
         }
      });
      numbersetting.visibleWhen(() -> this.oAsBoolean() == arg10);
      return numbersetting;
   }

   public boolean oAsBoolean() {
      return this.L.getValue().equals("Flame");
   }

   public List<Setting<?>> QAsList() {
      return List.of(this.L, this.t, this.D);
   }

   public List<Setting<?>> pAsList() {
      return List.of(this.a, this.l, this.U, this.I, this.p, this.k, this.r, this.c, this.o);
   }

   public List<Setting<?>> RAsList() {
      return List.of(this.K, this.E, this.R, this.b, this.B, this.y, this.S);
   }

   public static EchoHand OAsEchoHand() {
      return Q;
   }

   public int LAsInt() {
      if (!this.oAsBoolean()) {
         return this.l.getValue();
      } else {
         String s = this.I.getValue();

         return switch (s) {
            case "Client" -> -436207616 | bd.w & 16777215;
            case "Rainbow" -> -436207616 | Color.HSBtoRGB((float)(mb.RAsDouble() / 4.0 % 1.0), 0.72F, 1.0F) & 16777215;
            default -> this.p.getValue();
         };
      }
   }

   @Override
   public void onDisable() {
      HandEffectRenderer.KAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(269) == 697248471) {
         HandEffectRenderer.hAsVoid();
      }
   }
}

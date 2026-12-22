package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.b9;
import lol.lunexsolutions.bd;

public final class AmbientParticles extends Module {
   private static AmbientParticles Z;
   public final ModeSetting g = this.addSetting(new ModeSetting("Style", "Flying world ambience", "Both", "Both", "Sparkles", "Comets"));
   public final NumberSetting H = this.DAsNumberSetting("Radius", "Spawn region in blocks", 12.0, 4.0, 32.0, 1.0);
   public final NumberSetting x = this.DAsNumberSetting("Height", "Spawn region height in blocks", 10.0, 2.0, 24.0, 1.0);
   public final NumberSetting W = this.DAsNumberSetting("Density", "Sparkles per second; fills the region on enable", 160.0, 0.0, 512.0, 1.0);
   public final NumberSetting v = this.DAsNumberSetting("Lifetime", "Sparkle lifetime in seconds", 5.0, 1.0, 8.0, 0.25);
   public final NumberSetting G = this.DAsNumberSetting("Speed", "Motion multiplier; zero freezes flight", 1.5, 0.0, 6.0, 0.1);
   public final NumberSetting E = this.DAsNumberSetting("Vertical Travel", "Peak-to-peak rise and fall in blocks", 3.0, 0.0, 8.0, 0.25);
   public final NumberSetting N = this.DAsNumberSetting("Sideways Travel", "Peak-to-peak sideways motion in blocks", 2.5, 0.0, 8.0, 0.25);
   public final NumberSetting z = this.DAsNumberSetting("Motion Period", "Seconds per rise and fall at Speed 1", 5.0, 1.0, 12.0, 0.25);
   public final NumberSetting C = this.DAsNumberSetting("Maximum Particles", "Hard ambient sprite limit, independent of combat", 1536.0, 128.0, 2048.0, 64.0);
   public final NumberSetting h = this.DAsNumberSetting("Size", "Sparkle radius in blocks", 0.05, 0.015, 0.15, 0.005);
   public final NumberSetting Q = this.DAsNumberSetting("Comet Count", "Maximum simultaneous flying comets", 12.0, 0.0, 32.0, 1.0);
   public final NumberSetting O = this.DAsNumberSetting("Trail Length", "Comet history in seconds", 0.8, 0.2, 2.0, 0.1);
   public final NumberSetting T = this.DAsNumberSetting("Trail Width", "Comet ribbon width in blocks", 0.025, 0.01, 0.08, 0.005);
   public final BooleanSetting k = this.addSetting(new BooleanSetting("Theme Colors", "Use the current theme palette", true));
   public final ColorSetting o = this.addSetting(new ColorSetting("Color", "Sparkles and comet heads", -1517057));
   public final ColorSetting X = this.addSetting(new ColorSetting("Tail Color", "Custom comet tails and sparkle fade", -6794006));
   public final NumberSetting J = this.DAsNumberSetting("Opacity", "Ambient effect strength", 0.7, 0.1, 1.0, 0.05);
   public final BooleanSetting d = this.addSetting(new BooleanSetting("Bloom", "Shared world glow", true));
   private final b9 V = new b9();

   private NumberSetting DAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   public AmbientParticles() {
      super("Ambient Particles", "Add sparkles and comets around you", Category.VISUALS, -1);
      Z = this;
      this.W.visibleWhen(() -> !this.g.pAsBoolean("Comets"));
      this.v.visibleWhen(() -> !this.g.pAsBoolean("Comets"));

      for (Setting setting : new Setting[]{this.Q, this.O, this.T}) {
         setting.visibleWhen(() -> !this.g.pAsBoolean("Sparkles"));
      }

      this.z.visibleWhen(() -> this.E.getValue() > 0.0 || this.N.getValue() > 0.0);
      this.o.visibleWhen(() -> !this.k.getValue());
      this.X.visibleWhen(() -> !this.k.getValue());
      this.k.onChanged(arg0 -> ClientLog.GAsVoid("Ambient Particles", "Theme colors: {}", arg0));
      this.g.onChanged(arg1 -> this.pAsVoid());
   }

   public b9.Type_d qAsB9_Type_d() {
      return new b9.Type_d(
         !this.g.pAsBoolean("Comets"),
         !this.g.pAsBoolean("Sparkles"),
         this.H.getValue(),
         this.x.getValue(),
         this.W.getValue(),
         this.v.getValue(),
         this.G.getValue(),
         this.h.getValue(),
         this.Q.getValue().intValue(),
         this.O.getValue(),
         this.T.getValue(),
         this.k.getValue() ? bd.w : this.o.getValue(),
         this.k.getValue() ? bd.Q : this.X.getValue(),
         this.J.getValue(),
         this.d.getValue(),
         this.E.getValue(),
         this.N.getValue(),
         this.z.getValue(),
         this.C.getValue().intValue()
      );
   }

   public static AmbientParticles CAsAmbientParticles() {
      return Z;
   }

   public b9 OAsB9() {
      return this.V;
   }

   public void pAsVoid() {
      this.V.eAsVoid();
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(340) == 1902970984 && this.isInGame() && RecoveredRuntimeOperations.m4(mc.method_1493(), 0, 957250534) == 0) {
         this.V.GAsVoid(mc.field_1773.method_19418().method_71156(), this.qAsB9_Type_d());
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(341) != 1620252475) {
         throw new AuthorizationChangedException();
      } else {
         this.pAsVoid();
         ClientLog.GAsVoid(
            "Ambient Particles",
            "Enabled {}; density={}/s; sprite limit={}; comets={}; vertical travel={} blocks",
            this.g.getValue(),
            this.W.getValue(),
            this.C.getValue(),
            this.Q.getValue(),
            this.E.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.pAsVoid();
   }
}

package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.la;
import lol.lunexsolutions.ms;
import net.minecraft.class_11890;
import net.minecraft.class_1657;
import net.minecraft.class_310;

public final class HeadlessKorblox extends Module {
   public static final int G = -14935272;
   public static final int n = -10178636;
   private static HeadlessKorblox q;
   public final BooleanSetting i = this.addSetting(new BooleanSetting("Self", "Wear it on your own player", true));
   public final BooleanSetting O = this.addSetting(new BooleanSetting("Other Players", "Local preview on nearby players; only you see it", false));
   public final BooleanSetting T = this.addSetting(new BooleanSetting("Headless", "Hide the head and hat layer like Roblox's Headless Horseman", true));
   public final BooleanSetting D = this.addSetting(
      new BooleanSetting("Hide Helmets", "Also hide helmets, carved pumpkins and skulls so no head shows; off lets them float like Roblox hats", true)
   );
   public final BooleanSetting a = this.addSetting(new BooleanSetting("Korblox", "Swap a leg for the Korblox Deathspeaker bone spike", true));
   public final ModeSetting V = this.addSetting(
      new ModeSetting("Leg", "Which leg becomes the bone spike; Roblox's is the right", "Right", "Right", "Left", "Both")
   );
   public final NumberSetting u = this.addSetting(
      new NumberSetting(
         "Length", "Spike length; 1 matches the Roblox leg, the longest reaches the foot", 1.0, 0.6, Math.floor(ms.fAsDouble() * 20.0) / 20.0, 0.05
      )
   );
   public final NumberSetting P = this.addSetting(new NumberSetting("Thickness", "Spike and hip knob width", 1.0, 0.6, 1.5, 0.05));
   public final ColorSetting s = this.addSetting(new ColorSetting("Hip Color", "Color at the hip knob", -14935272));
   public final ColorSetting K = this.addSetting(new ColorSetting("Tip Color", "Color the bone fades to at its point", -10178636));
   public final NumberSetting Q = this.addSetting(new NumberSetting("Tip Glow", "How brightly the point glows in the dark", 0.3, 0.0, 1.0, 0.05));
   private la U;

   public HeadlessKorblox() {
      super("Headless Korblox", "Go headless and swap a leg for the Korblox bone spike, like the Roblox combo", Category.VISUALS, -1);
      q = this;
      this.D.visibleWhen(this.T::getValue);

      for (Setting setting : new Setting[]{this.V, this.u, this.P, this.s, this.K, this.Q}) {
         setting.visibleWhen(this.a::getValue);
      }

      this.T.onChanged(arg0 -> ClientLog.GAsVoid("Headless", "Headless={}", arg0));
      this.D.onChanged(arg0 -> ClientLog.GAsVoid("Headless", "Hide Helmets={}", arg0));
      this.a.onChanged(arg0 -> ClientLog.GAsVoid("Korblox", "Korblox={}", arg0));
   }

   public static HeadlessKorblox lAsHeadlessKorblox() {
      return q;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(308) != 845901999) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid(
            "Headless",
            "Enabled; headless={}, hideHelmets={}, korblox={}, leg={}, self={}, others={}",
            this.T.getValue(),
            this.D.getValue(),
            this.a.getValue(),
            this.V.getValue(),
            this.i.getValue(),
            this.O.getValue()
         );
      }
   }

   public int MAsInt(class_11890 arg1) {
      if (!this.isEnabled() || RecoveredRuntimeOperations.m2(309) != 1988243762) {
         return 0;
      } else if (this.isRuntimeActive() && this.T.getValue() && this.uAsBoolean(arg1)) {
         return this.D.getValue() ? 2 : 1;
      } else {
         return 0;
      }
   }

   public la kAsLa(class_11890 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(310) == 478255172) {
         return this.isRuntimeActive() && this.a.getValue() && this.uAsBoolean(arg1) ? this.WAsLa() : null;
      } else {
         return null;
      }
   }

   public boolean AAsBoolean() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(311) == 1162942548 ? this.isOperational() && this.i.getValue() && this.T.getValue() : false;
   }

   public la uAsLa() {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(312) == 593552700) {
         return this.isOperational() && this.i.getValue() && this.a.getValue() ? this.WAsLa() : null;
      } else {
         return null;
      }
   }

   private boolean uAsBoolean(class_11890 arg1) {
      class_310 class_310 = getMc();
      return class_310 != null && arg1 == class_310.field_1724
         ? this.i.getValue()
         : this.O.getValue() && arg1 instanceof class_1657 class_1657 && !class_1657.method_7325();
   }

   private la WAsLa() {
      int i = this.V.pAsBoolean("Both") ? 3 : (this.V.pAsBoolean("Left") ? 2 : 1);
      int j = this.s.getValue();
      int k = this.K.getValue();
      float f = this.Q.getValue().floatValue();
      float f1 = this.u.getValue().floatValue();
      float f2 = this.P.getValue().floatValue();
      la la = this.U;
      if (la == null || la.legs() != i || la.hip() != j || la.tip() != k || la.glow() != f || la.length() != f1 || la.thickness() != f2) {
         this.U = la = new la(i, j, k, f, f1, f2);
      }

      return la;
   }
}

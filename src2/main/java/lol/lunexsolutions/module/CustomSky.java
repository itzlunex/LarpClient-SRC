package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.SkyEffectManager;
import lol.lunexsolutions.ThemePreset;
import lol.lunexsolutions.mb;
import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_5636;
import net.minecraft.class_2874.class_12326;

public class CustomSky extends Module {
   private static CustomSky v;
   private final ModeSetting L = this.addSetting(new ModeSetting("Sky Style", "World sky effect", "Nebula", "Nebula", "Ocean", "Israel Flag"));
   private final NumberSetting N = this.addSetting(new NumberSetting("Animation Speed", "Effect motion speed; zero freezes it", 0.5, 0.0, 2.0, 0.1));
   private final BooleanSetting f = this.addSetting(new BooleanSetting("Stars", "Keep a star field visible in the custom sky", true));
   private final NumberSetting K = this.addSetting(new NumberSetting("Star Brightness", "Star field brightness", 0.65, 0.0, 1.0, 0.05));
   private final BooleanSetting B = this.addSetting(new BooleanSetting("Clouds", "Show vanilla clouds", false));
   private final BooleanSetting s = this.addSetting(new BooleanSetting("Match Fog", "Blend atmospheric fog into the horizon", true));
   private final NumberSetting T = this.addSetting(new NumberSetting("Fog Distance", "Multiplier of vanilla atmospheric distance", 1.0, 0.1, 10.0, 0.1));
   private final NumberSetting F = this.addSetting(new NumberSetting("Nebula Brightness", "Overall nebula exposure", 1.0, 0.2, 2.0, 0.05));
   private final NumberSetting u = this.addSetting(new NumberSetting("Nebula Saturation", "Nebula color richness", 0.9, 0.0, 1.5, 0.05));
   private final NumberSetting d = this.addSetting(new NumberSetting("Nebula Intensity", "Cloud and highlight strength", 0.85, 0.0, 1.5, 0.05));
   private final NumberSetting I = this.addSetting(
      new NumberSetting("Nebula Animation Speed", "Cloud motion multiplier; zero freezes cloud motion", 1.0, 0.0, 3.0, 0.1)
   );
   private final ModeSetting Q = this.addSetting(new ModeSetting("Nebula Motion", "Flowing clouds or the original slow drift", "Flow", "Flow", "Classic"));
   private final NumberSetting Y = this.eAsNumberSetting("Nebula Flow Strength", "Cloud deformation", 0.35, 0.0, 1.0, 0.05);
   private final NumberSetting E = this.eAsNumberSetting("Nebula Scale", "Cloud pattern scale", 1.0, 0.5, 2.0, 0.05);
   private final ColorSetting O = this.addSetting(new ColorSetting("Nebula Color", "Cloud artwork tint", -1));
   private final NumberSetting U = this.addSetting(new NumberSetting("Star Density", "Procedural star field density", 0.45, 0.0, 1.0, 0.05));
   private final NumberSetting j = this.addSetting(new NumberSetting("Nebula Rotation Speed", "Degrees per second; zero stops rotation", 0.02, 0.0, 0.15, 0.01));
   private final BooleanSetting X = this.addSetting(new BooleanSetting("Show Vanilla Sun", "Show Minecraft's sun", false));
   private final BooleanSetting k = this.addSetting(new BooleanSetting("Show Vanilla Moon", "Show Minecraft's moon", false));
   private final BooleanSetting M = this.addSetting(new BooleanSetting("Horizon Blend", "Subtle fade into the fog palette", true));
   private final NumberSetting C = this.eAsNumberSetting("Exposure", "Sky brightness", 1.0, 0.25, 2.0, 0.05);
   private final NumberSetting a = this.eAsNumberSetting("Rotation Speed", "Degrees per second", 0.02, -0.2, 0.2, 0.01);
   private final ModeSetting c = this.addSetting(
      new ModeSetting("Sky Quality", "Procedural noise and caustic detail", "High", "Low", "Medium", "High", "Ultra")
   );
   private final NumberSetting g = this.eAsNumberSetting("Caustic Scale", "Size of the fluid light cells", 5.0, 2.0, 10.0, 0.25);
   private final NumberSetting l = this.eAsNumberSetting("Caustic Intensity", "Brightness of converging light", 0.65, 0.0, 1.5, 0.05);
   private final NumberSetting D = this.eAsNumberSetting("Caustic Distortion", "Fluid warping strength", 0.8, 0.0, 2.0, 0.1);
   private final ColorSetting A = this.addSetting(new ColorSetting("Ocean Base Color", "Deep water color", -16635057));
   private final ColorSetting W = this.addSetting(new ColorSetting("Ocean Highlight Color", "Caustic light color", -12133155));
   private ThemePreset y;

   private NumberSetting eAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   public ModeSetting YAsModeSetting() {
      return this.L;
   }

   public List<Setting<?>> bAsList() {
      String sx = this.ZAsString();

      return switch (sx) {
         case "Nebula" -> List.of(this.F, this.u, this.d, this.Q, this.I, this.Y, this.E, this.O, this.j);
         case "Ocean" -> List.of(this.g, this.l, this.D, this.A, this.W);
         default -> List.of();
      };
   }

   public List<Setting<?>> EAsList() {
      return List.of(this.F, this.u, this.d, this.O, this.l, this.A, this.W, this.C);
   }

   public List<Setting<?>> yAsList() {
      return List.of(this.N, this.Q, this.I, this.j, this.a);
   }

   public List<Setting<?>> TAsList() {
      return List.of(this.f, this.K, this.U, this.B, this.X, this.k, this.M, this.s, this.T);
   }

   public List<Setting<?>> PAsList() {
      return List.of(this.Y, this.E, this.g, this.D, this.c);
   }

   public String ZAsString() {
      return this.L.getValue();
   }

   public float FAsFloat() {
      return this.N.getValue().floatValue();
   }

   public float DAsFloat() {
      return this.a.getValue().floatValue();
   }

   public float tAsFloat() {
      return this.C.getValue().floatValue();
   }

   public boolean RAsBoolean() {
      return this.M.getValue();
   }

   public float AAsFloat() {
      return this.c.getModes().indexOf(this.c.getValue());
   }

   public float EAsFloat() {
      return this.g.getValue().floatValue();
   }

   public float zAsFloat() {
      return this.l.getValue().floatValue();
   }

   public float SAsFloat() {
      return this.D.getValue().floatValue();
   }

   public int aAsInt() {
      return this.A.getValue();
   }

   public int qAsInt() {
      return this.W.getValue();
   }

   public boolean EAsBoolean() {
      return this.X.getValue();
   }

   public boolean UAsBoolean() {
      return this.k.getValue();
   }

   public boolean uAsBoolean() {
      return !this.L.pAsBoolean("Israel Flag");
   }

   public boolean AAsBoolean() {
      return this.L.pAsBoolean("Nebula");
   }

   public float VAsFloat() {
      return this.F.getValue().floatValue();
   }

   public float ZAsFloat() {
      return this.u.getValue().floatValue();
   }

   public float kAsFloat() {
      return this.d.getValue().floatValue();
   }

   public float eAsFloat() {
      return this.U.getValue().floatValue();
   }

   public float vAsFloat() {
      return this.I.getValue().floatValue();
   }

   public float YAsFloat() {
      return this.j.getValue().floatValue();
   }

   public boolean XAsBoolean() {
      return this.Q.pAsBoolean("Flow");
   }

   public float yAsFloat() {
      return this.Y.getValue().floatValue();
   }

   public float xAsFloat() {
      return this.E.getValue().floatValue();
   }

   public int OAsInt() {
      return this.O.getValue();
   }

   public CustomSky() {
      super("CustomSky", "Use animated custom skies", Category.VISUALS, -1);
      v = this;

      for (Setting setting : new Setting[]{this.F, this.u, this.d, this.I, this.j, this.Q, this.Y, this.E, this.O}) {
         setting.visibleWhen(this::AAsBoolean);
      }

      this.Y.visibleWhen(() -> this.AAsBoolean() && this.XAsBoolean());

      for (Setting setting1 : new Setting[]{this.g, this.l, this.D, this.A, this.W}) {
         setting1.visibleWhen(() -> this.L.pAsBoolean("Ocean"));
      }

      this.N.visibleWhen(() -> this.L.pAsBoolean("Ocean"));
      this.a.visibleWhen(() -> !this.AAsBoolean());
      this.C.visibleWhen(() -> !this.AAsBoolean());
      this.M.visibleWhen(() -> !this.AAsBoolean());
      this.c.visibleWhen(() -> this.L.pAsBoolean("Ocean"));
      this.f.visibleWhen(this::AAsBoolean);
      this.K.visibleWhen(() -> this.f.isVisible() && this.f.getValue());
      this.U.visibleWhen(this.K::isVisible);
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(410) != 26562817) {
         throw new AuthorizationChangedException();
      } else {
         SkyEffectManager.KAsVoid();
      }
   }

   public static CustomSky NAsCustomSky() {
      return v;
   }

   public static boolean yAsBoolean() {
      if (v != null && v.isEnabled() && RecoveredRuntimeOperations.m2(411) == 2045643796) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return v != null
            && v.isOperational()
            && SkyEffectManager.gAsBoolean(v.ZAsString())
            && class_310.field_1687 != null
            && class_310.field_1687.method_8597().comp_5220() == class_12326.field_64386
            && class_310.field_1773.method_19418().method_19334() == class_5636.field_27888;
      } else {
         return false;
      }
   }

   private ThemePreset lAsNv(int arg1, int arg2) {
      if (this.y == null || this.y.zenith() != arg1 || this.y.horizon() != arg2) {
         this.y = new ThemePreset(arg1, arg2);
      }

      return this.y;
   }

   public ThemePreset YAsNv() {
      if (this.L.pAsBoolean("Ocean")) {
         return this.lAsNv(this.A.getValue(), this.A.getValue());
      } else {
         return this.L.pAsBoolean("Israel Flag") ? this.lAsNv(-1, -1) : this.lAsNv(this.GAsInt(-16251885), this.GAsInt(-15265755));
      }
   }

   private int GAsInt(int arg1) {
      float f = arg1 >> 16 & 0xFF;
      float f1 = arg1 >> 8 & 0xFF;
      float f2 = arg1 & 0xFF;
      float f3 = f * 0.2126F + f1 * 0.7152F + f2 * 0.0722F;
      float f4 = this.ZAsFloat();
      float f5 = this.VAsFloat();
      int i = (int)Math.clamp((f3 + (f - f3) * f4) * f5, 0.0F, 255.0F);
      int j = (int)Math.clamp((f3 + (f1 - f3) * f4) * f5, 0.0F, 255.0F);
      int k = (int)Math.clamp((f3 + (f2 - f3) * f4) * f5, 0.0F, 255.0F);
      return 0xFF000000 | i << 16 | j << 8 | k;
   }

   public float fAsFloat() {
      return (float)(mb.RAsDouble() * this.N.getValue());
   }

   public float KAsFloat() {
      return !this.L.pAsBoolean("Israel Flag") && this.f.getValue() ? this.K.getValue().floatValue() : 0.0F;
   }

   public boolean wAsBoolean() {
      return this.B.getValue();
   }

   public boolean fAsBoolean() {
      return this.s.getValue();
   }

   public float OAsFloat() {
      return this.T.getValue().floatValue();
   }
}

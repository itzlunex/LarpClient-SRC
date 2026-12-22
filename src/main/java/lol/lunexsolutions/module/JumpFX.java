package lol.lunexsolutions.module;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.JumpRingRenderer;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.ParticleEffectPreset;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.BoxListHelper;
import lol.lunexsolutions.JDoubleOps;
import lol.lunexsolutions.MdStateHelper;
import lol.lunexsolutions.ParticleEmitterConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2394;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_746;

public final class JumpFX extends Module {
   private static JumpFX Y;
   private final ModeSetting Z = this.addSetting(
      new ModeSetting(
         "Mode",
         "Terrain outlines, stars and Clarity jump effects",
         "Star of David",
         "Terrain",
         "Star of David",
         "Ripple",
         "Shockwave",
         "Rune",
         "Bloom",
         "Corona",
         "Vortex",
         "Spectrum",
         "Cloud",
         "End Rod",
         "Crit",
         "Flame",
         "Soul Flame",
         "Happy Villager"
      )
   );
   private final ModeSetting e = this.addSetting(new ModeSetting("Trigger", "Movement transition", "Land", "Jump", "Land", "Both"));
   private final NumberSetting s = this.addSetting(new NumberSetting("Maximum Radius", "Blocks", 1.0, 1.0, 8.0, 0.25));
   private final NumberSetting F = this.addSetting(new NumberSetting("Pulse Duration", "Seconds", 1.0, 0.3, 3.0, 0.05));
   private final NumberSetting C = this.addSetting(new NumberSetting("Wave Width", "Soft wave band in blocks", 0.9, 0.5, 3.0, 0.05));
   private final NumberSetting a = this.addSetting(new NumberSetting("Outline Thickness", "World-space stroke width", 0.04, 0.005, 0.08, 0.005) {
      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, "%.3f", this.getValue());
      }
   });
   private final ModeSetting L = this.addSetting(new ModeSetting("Color Theme", "Theme gradient, white or custom color", "Custom", "Theme", "White", "Custom"));
   private final ColorSetting O = this.addSetting(new ColorSetting("Color", "Custom outline color", -15204097));
   private final NumberSetting D = this.addSetting(new NumberSetting("Opacity", "Outline opacity", 0.35, 0.05, 1.0, 0.05));
   private final NumberSetting J = this.addSetting(new NumberSetting("Glow Intensity", "Soft strokes and quality-controlled bloom", 2.0, 0.0, 2.0, 0.05));
   private final ColorSetting h = this.addSetting(new ColorSetting("Circle Colour", "Primary circle color", -9452545));
   private final ColorSetting q = this.addSetting(new ColorSetting("Circle Colour 2", "Secondary circle color", -3703297));
   private final NumberSetting i = this.addSetting(new NumberSetting("Circle Size", "Circle scale in blocks", 1.6, 0.5, 6.0, 0.1));
   private final NumberSetting m = this.addSetting(new NumberSetting("Circle Duration", "Seconds", 0.9, 0.2, 3.0, 0.1));
   private final BooleanSetting v = this.addSetting(new BooleanSetting("Circle Through Walls", "Show circles through terrain", false));
   private final NumberSetting X = this.addSetting(new NumberSetting("Radius", "Particle ring radius in blocks", 0.6, 0.1, 3.0, 0.1));
   private final NumberSetting o = this.addSetting(new NumberSetting("Points", "Particles per jump or landing", 16.0, 4.0, 64.0, 1.0));
   private final BooleanSetting y = this.addSetting(new BooleanSetting("Only Sprinting", "Emit Clarity effects only while sprinting", false));
   private final ParticleEffectPreset.Type_o K = new ParticleEffectPreset.Type_o();
   private final ArrayList<class_703> c = new ArrayList<>();
   private JumpFX.Type_j H;
   private final MdStateHelper d = new MdStateHelper();
   private final lol.lunexsolutions.PetTextureAtlas B = new lol.lunexsolutions.PetTextureAtlas();
   private Object W;
   private Object N;

   public JumpFX() {
      super("JumpFX", "Show glowing effects on jumps and landings", Category.VISUALS, -1);
      Y = this;
      this.O.visibleWhen(() -> this.AAsBoolean() && this.L.pAsBoolean("Custom"));

      for (Setting setting : List.of(this.s, this.F, this.a, this.L, this.D)) {
         setting.visibleWhen(this::AAsBoolean);
      }

      for (Setting setting1 : List.of(this.h, this.q, this.i, this.m, this.v)) {
         setting1.visibleWhen(() -> ParticleEffectPreset.JAsInt(this.Z.getValue()) >= 0);
      }

      for (NumberSetting numbersetting : List.of(this.X, this.o)) {
         numbersetting.visibleWhen(() -> ParticleEffectPreset.hAsBoolean(this.Z.getValue()));
      }

      this.y.visibleWhen(() -> ParticleEffectPreset.MAsBoolean(this.Z.getValue()));
      this.J.visibleWhen(() -> this.AAsBoolean() || ParticleEffectPreset.JAsInt(this.Z.getValue()) >= 0);
      this.C.visibleWhen(() -> this.Z.pAsBoolean("Terrain"));
      this.Z.onChanged(arg1 -> {
         this.oAsVoid();
         ClientLog.GenericVoidOps("JumpFX", "Mode changed: {}; active pulses cleared", arg1);
      });
   }

   public Setting<?> FAsSetting() {
      return this.Z;
   }

   public List<Setting<?>> gAsList() {
      return List.of(this.Z, this.e, this.y);
   }

   public List<Setting<?>> RAsList() {
      return List.of(this.s, this.F, this.C, this.a, this.i, this.m, this.v, this.X, this.o);
   }

   public List<Setting<?>> zAsList() {
      return List.of(this.L, this.O, this.D, this.J, this.h, this.q);
   }

   public static JumpFX JAsJumpFX() {
      return Y;
   }

   @Override
   public void onEnable() {
      if (false) {
         throw new IllegalStateException();
      } else {
         this.TextStyleHelper();
         ClientLog.GenericVoidOps("JumpFX", "Enabled; mode={}, trigger={}, bounded world effects and native particles", this.Z.getValue(), this.e.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.TextStyleHelper();
   }

   private boolean AAsBoolean() {
      return this.Z.pAsBoolean("Terrain") || this.Z.pAsBoolean("Star of David");
   }

   private void oAsVoid() {
      this.B.bAsVoid();
      this.K.pAsVoid();
      this.H = null;

      for (class_703 class_703 : this.c) {
         class_703.method_3085();
      }

      this.c.clear();
      JumpRingRenderer.HAsVoid();
   }

   public void TextStyleHelper() {
      this.d.xAsVoid();
      this.oAsVoid();
      this.W = this.N = null;
   }

   public void QAsVoid() {
      if (this.isEnabled() && true) {
         this.H = null;
         int i = ParticleEffectPreset.JAsInt(this.Z.getValue());
         if (this.isRuntimeActive() && i >= 0 && !this.K.lAsList().isEmpty()) {
            this.H = new JumpFX.Type_j(
               i, this.h.getValue(), this.i.getValue(), this.m.getValue(), this.v.getValue(), this.J.getValue().floatValue(), JDoubleOps.RDoubleOps()
            );
            JumpRingRenderer.Obf_863015af(this.q.getValue());
         }
      }
   }

   private boolean MAsBoolean() {
      class_746 class_746 = this.getPlayer();
      Module module = LunexSolutions.CAsLunexSolutions().mAsF().TAsModule("Fly");
      Module module1 = LunexSolutions.CAsLunexSolutions().mAsF().TAsModule("Freecam");
      return class_746 != null
         && class_746.method_5805()
         && !class_746.method_7325()
         && !class_746.method_5799()
         && !class_746.method_5771()
         && !class_746.method_6101()
         && !class_746.method_5765()
         && !class_746.method_6128()
         && !class_746.method_31549().field_7479
         && (module == null || !module.isOperational())
         && (module1 == null || !module1.isOperational());
   }

   private MdStateHelper.Type_a qAsMd_Type_a() {
      class_746 class_746 = this.getPlayer();
      if (this.W != getMc().field_1687 || this.N != class_746) {
         this.TextStyleHelper();
         this.W = getMc().field_1687;
         this.N = class_746;
      }

      return new MdStateHelper.Type_a(this.W, class_746, class_746.method_73189(), class_746.method_24828(), this.MAsBoolean());
   }

   public void PlayerActionHandler() {
      if (this.isEnabled() && true && this.isRuntimeActive() && this.isInGame()) {
         this.qAsVoid(this.d.MdStateHelper(this.qAsMd_Type_a()));
      }
   }

   public void ItemStackHelper() {
      if (this.isEnabled() && true) {
         if (this.isRuntimeActive() && this.isInGame()) {
            this.B.gAsVoid(JDoubleOps.dAsDouble());
            this.K.nAsVoid(JDoubleOps.dAsDouble(), this.m.getValue());
            this.c.removeIf(arg0 -> !arg0.method_3086());
            this.qAsVoid(this.d.MAsMd_Type_u(this.qAsMd_Type_a()));
         } else {
            this.TextStyleHelper();
         }
      }
   }

   private void qAsVoid(MdStateHelper.Type_u arg1) {
      if (MdStateHelper.vAsBoolean(this.e.getValue(), arg1.event())) {
         if (!this.AAsBoolean()) {
            if (!this.y.getValue() || this.getPlayer().method_5624()) {
               int i = ParticleEffectPreset.JAsInt(this.Z.getValue());
               if (i >= 0) {
                  this.K.AAsVoid(new ParticleEffectPreset.Type_z(arg1.source(), JDoubleOps.dAsDouble(), ThreadLocalRandom.current().nextFloat()));
               } else {
                  class_2394 class_2394 = ParticleEffectPreset.iAsParticleEffect(this.Z.getValue());
                  if (class_2394 == null) {
                     return;
                  }

                  for (class_243 class_243 : ParticleEffectPreset.RAsList(arg1.source(), this.X.getValue(), this.o.getValue().intValue())) {
                     if (this.c.size() == 384) {
                        this.c.removeFirst().method_3085();
                     }

                     class_703 class_703 = getMc()
                        .field_1713
                        .method_3056(class_2394, class_243.field_1352, class_243.field_1351, class_243.field_1350, 0.0, 0.02, 0.0);
                     if (class_703 != null) {
                        this.c.add(class_703);
                     }
                  }
               }
            }
         } else {
            lol.lunexsolutions.PetTextureAtlas.Type_t l$type_t = this.XAsL_Type_t(
               arg1.source(), JDoubleOps.dAsDouble(), this.Z.pAsBoolean("Terrain") ? this.uAsLc_Type_x(arg1.source().field_1351) : null
            );
            if (l$type_t != null) {
               this.B.NAsVoid(l$type_t);
            }
         }
      }
   }

   public lol.lunexsolutions.PetTextureAtlas.Type_t XAsL_Type_t(class_243 arg1, double arg2, BoxListHelper.Type_x arg4) {
      if (!this.isEnabled() || false) {
         return null;
      } else if (!this.AAsBoolean()) {
         return null;
      } else {
         boolean flag = this.Z.pAsBoolean("Star of David");
         List list = flag ? lol.lunexsolutions.PetTintBlender.d : BoxListHelper.BoxListHelper(arg1, this.s.getValue(), arg4);
         if (list.isEmpty()) {
            return null;
         } else {
            int i = this.L.pAsBoolean("Theme") ? AutoCloseableResource.w : (this.L.pAsBoolean("White") ? -1 : this.O.getValue());
            int j = this.L.pAsBoolean("Theme") ? AutoCloseableResource.Q : i;
            return new lol.lunexsolutions.PetTextureAtlas.Type_t(
               arg1,
               arg2,
               this.s.getValue(),
               this.F.getValue(),
               this.C.getValue(),
               this.a.getValue(),
               i,
               j,
               this.D.getValue(),
               this.J.getValue(),
               list,
               flag ? lol.lunexsolutions.PetTextureAtlas.Type_g.STAR_OF_DAVID : lol.lunexsolutions.PetTextureAtlas.Type_g.TERRAIN
            );
         }
      }
   }

   private BoxListHelper.Type_x uAsLc_Type_x(double arg1) {
      class_638 class_638 = getMc().field_1687;
      class_3726 class_3726 = net.minecraft.class_3726.method_16195(this.getPlayer());
      return (var4xx, arg5) -> {
         ArrayList arraylist = new ArrayList();
         int i = (int)Math.floor(arg1);

         for (int j = i - 3; j <= i + 3; j++) {
            class_2338 class_2338 = new class_2338(var4xx, j, arg5);
            if (class_638.method_22340(class_2338)) {
               class_2680 class_2680 = class_638.method_8320(class_2338);
               if (class_2680.method_26227().method_15769()) {
                  for (class_238 class_238 : class_2680.method_26194(class_638, class_2338, class_3726).method_1090()) {
                     arraylist.add(class_238.method_989(var4xx, j, arg5));
                     if (arraylist.size() > 32) {
                        return arraylist;
                     }
                  }
               }
            }
         }

         return arraylist;
      };
   }

   public boolean NAsBoolean() {
      return this.isEnabled() && true
         ? this.isRuntimeActive() && (this.H != null && this.H.glow() > 0.0F || this.B.zAsList().stream().anyMatch(arg0 -> arg0.glow() > 0.0))
         : false;
   }

   public void EAsVoid(EffectGeometryRenderer arg1, boolean arg2) {
      if (this.isEnabled() && true && this.isRuntimeActive()) {
         if (this.H != null) {
            JumpFX.Type_j jumpfx$type_j = this.H;
            float f = arg2 ? Math.clamp(jumpfx$type_j.glow() * 0.2F, 0.0F, 1.0F) : 1.0F;
            if (f > 0.0F) {
               for (ParticleEffectPreset.Type_z particleeffectpreset$type_z : this.K.lAsList()) {
                  float f1 = (float)((jumpfx$type_j.now() - particleeffectpreset$type_z.born()) / jumpfx$type_j.duration());
                  if (f1 >= 0.0F && f1 < 1.0F) {
                     arg1.PlayerActionHandler(
                        particleeffectpreset$type_z.source(),
                        jumpfx$type_j.size(),
                        f1,
                        particleeffectpreset$type_z.seed(),
                        jumpfx$type_j.primary(),
                        jumpfx$type_j.style(),
                        jumpfx$type_j.walls(),
                        f
                     );
                  }
               }
            }
         }

         arg1.blend(ParticleEmitterConfig.Type_g.ADDITIVE);
         double d8 = JDoubleOps.RDoubleOps();

         for (lol.lunexsolutions.PetTextureAtlas.Type_t l$type_t : this.B.zAsList()) {
            if (!arg2 || !(l$type_t.glow() <= 0.0)) {
               double d9 = Math.clamp((d8 - l$type_t.born()) / l$type_t.duration(), 0.0, 1.0);
               int i = Obf_fb0f88b2.xAsInt(l$type_t.from(), l$type_t.to(), d9);
               int j = l$type_t.style() == lol.lunexsolutions.PetTextureAtlas.Type_g.STAR_OF_DAVID ? 1 : 0;
               double d0 = j != 0 ? lol.lunexsolutions.PetTextureAtlas.zAsDouble(l$type_t, d8) : 1.0;

               for (BoxListHelper.Type_w BoxListHelper$type_w : l$type_t.edges()) {
                  double PDoubleOps = (j != 0 ? lol.lunexsolutions.PetTextureAtlas.lAsDouble(l$type_t, d8) : lol.lunexsolutions.PetTextureAtlas.AAsDouble(l$type_t, BoxListHelper$type_w.distance(), d8))
                     * l$type_t.opacity();
                  if (!(PDoubleOps < 0.003)) {
                     class_243 class_243 = BoxListHelper$type_w.from();
                     class_243 class_243x = BoxListHelper$type_w.to();
                     double d2 = class_243.field_1352;
                     double d3 = class_243.field_1351;
                     double VoidPredicate3 = class_243.field_1350;
                     double Obf_37bd83b7 = class_243x.field_1352;
                     double d6 = class_243x.field_1351;
                     double Obf_e9a65e8b = class_243x.field_1350;
                     if (j != 0) {
                        d2 = lol.lunexsolutions.PetTintBlender.kAsDouble(l$type_t.source().field_1352, d2, d0);
                        VoidPredicate3 = lol.lunexsolutions.PetTintBlender.kAsDouble(l$type_t.source().field_1350, VoidPredicate3, d0);
                        Obf_37bd83b7 = lol.lunexsolutions.PetTintBlender.kAsDouble(l$type_t.source().field_1352, Obf_37bd83b7, d0);
                        Obf_e9a65e8b = lol.lunexsolutions.PetTintBlender.kAsDouble(l$type_t.source().field_1350, Obf_e9a65e8b, d0);
                        d3 = d6 = l$type_t.source().field_1351 + 0.012;
                     }

                     fAsVoid(arg1, l$type_t, arg2, i, PDoubleOps, d2, d3, VoidPredicate3, Obf_37bd83b7, d6, Obf_e9a65e8b);
                  }
               }
            }
         }

         arg1.blend(ParticleEmitterConfig.Type_g.ALPHA);
      }
   }

   private static void fAsVoid(
      EffectGeometryRenderer arg0,
      lol.lunexsolutions.PetTextureAtlas.Type_t arg1,
      boolean arg2,
      int arg3,
      double arg4,
      double arg6,
      double arg8,
      double arg10,
      double arg12,
      double arg14,
      double arg16
   ) {
      if (arg2) {
         int i = Obf_fb0f88b2.pAsInt(arg3, arg4 * arg1.glow() * 0.2);
         arg0.ZAsVoid(arg6, arg8, arg10, arg12, arg14, arg16, arg1.thickness() * 2.0, arg1.thickness() * 2.0, i, i);
      } else {
         for (int k = 0; k < 3 && arg1.glow() > 0.0; k++) {
            double d0 = arg1.thickness() * (2.0 + k * 1.5);
            int j = Obf_fb0f88b2.pAsInt(arg3, arg4 * arg1.glow() * 0.065 / (k + 1));
            arg0.ZAsVoid(arg6, arg8, arg10, arg12, arg14, arg16, d0, d0, j, j);
         }

         int l = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(arg3, arg3 & 0xFF000000 | 16777215, 0.4), arg4);
         arg0.ZAsVoid(arg6, arg8, arg10, arg12, arg14, arg16, arg1.thickness(), arg1.thickness(), l, l);
      }
   }

   private record Type_j(int style, int primary, double size, double duration, boolean walls, float glow, double now) {
   }
}

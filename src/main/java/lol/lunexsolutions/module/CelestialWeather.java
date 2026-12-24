package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.CelestialEffectEngine;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.lq;
import lol.lunexsolutions.qn;
import lol.lunexsolutions.w3;
import lol.lunexsolutions.x9;
import java.util.List;
import net.minecraft.class_12075;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_2874.class_12326;

public final class CelestialWeather extends Module implements qn {
   private static CelestialWeather A;
   public final ModeSetting Z = this.addSetting(
      new ModeSetting("Style", "Local celestial atmosphere", "Meteor Shower", "Meteor Shower", "Stardust", "Astral Rain")
   );
   public final NumberSetting D = this.LAsNumberSetting("Density", "Emission strength within the weather budget", 1.0, 0.1, 4.0, 0.1);
   public final NumberSetting z = this.LAsNumberSetting("Speed", "Flight and floating motion", 1.0, 0.0, 3.0, 0.1);
   public final NumberSetting p = this.LAsNumberSetting("Size", "Meteor cores, dust and droplet width", 1.0, 0.4, 2.5, 0.1);
   public final BooleanSetting t = this.addSetting(new BooleanSetting("Theme Colors", "Use the current theme palette", true));
   public final ColorSetting k = this.addSetting(new ColorSetting("Color", "Celestial cores and dust", -2561281));
   public final ColorSetting I = this.addSetting(new ColorSetting("Secondary Color", "Celestial tails and contact glow", -6059009));
   public final BooleanSetting V = this.addSetting(new BooleanSetting("Bloom", "Use shared world glow", true));
   public final NumberSetting R = this.LAsNumberSetting("Radius", "World-space emission region in blocks", 28.0, 8.0, 48.0, 1.0);
   public final NumberSetting s = this.LAsNumberSetting("Wind Strength", "Coherent horizontal drift", 0.8, 0.0, 6.0, 0.1);
   public final BooleanSetting S = this.addSetting(new BooleanSetting("Surface Impacts", "Selected nearby flights contact actual block surfaces", true));
   public final NumberSetting f = this.LAsNumberSetting("Render Distance", "Fade celestial weather beyond this distance", 80.0, 24.0, 128.0, 4.0);
   public final ModeSetting X = this.addSetting(new ModeSetting("Dimension Filter", "Choose where local weather appears", "Overworld", "Overworld", "All"));
   public final ModeSetting H = this.addSetting(new ModeSetting("Indoors", "Fade weather when the camera is sheltered", "Fade", "Fade", "Allow"));
   private final CelestialEffectEngine b = new CelestialEffectEngine();
   private Object u;
   private Object T;
   private class_243 E;
   private int a;
   private boolean C;
   private boolean x;

   public CelestialWeather() {
      super("Celestial Weather", "Meteor showers, floating stardust and luminous rain", Category.VISUALS, -1);
      A = this;
      this.k.visibleWhen(() -> !this.t.getValue());
      this.I.visibleWhen(() -> !this.t.getValue());
      this.S.visibleWhen(() -> !this.Z.pAsBoolean("Stardust"));
      this.Z.onChanged(arg1 -> this.clear());
      this.X.onChanged(arg1 -> this.clear());
   }

   private NumberSetting LAsNumberSetting(String arg1, String arg2, double arg3, double arg5, double arg7, double arg9) {
      return this.addSetting(new NumberSetting(arg1, arg2, arg3, arg5, arg7, arg9));
   }

   public List<Setting<?>> XAsList() {
      return List.of(this.Z, this.D, this.z, this.p);
   }

   public List<Setting<?>> BAsList() {
      return List.of(this.t, this.k, this.I, this.V);
   }

   public List<Setting<?>> NAsList() {
      return List.of(this.R, this.s, this.S, this.f, this.X, this.H);
   }

   public static CelestialWeather IAsCelestialWeather() {
      return A;
   }

   public CelestialEffectEngine MAsQd() {
      return this.b;
   }

   public CelestialEffectEngine.Type_i tAsQd_Type_i() {
      CelestialEffectEngine.Type_z celestialeffectengine$type_z = this.Z.pAsBoolean("Stardust")
         ? CelestialEffectEngine.Type_z.STARDUST
         : (this.Z.pAsBoolean("Astral Rain") ? CelestialEffectEngine.Type_z.ASTRAL_RAIN : CelestialEffectEngine.Type_z.METEOR_SHOWER);
      return new CelestialEffectEngine.Type_i(
         celestialeffectengine$type_z,
         this.D.getValue(),
         this.R.getValue(),
         this.z.getValue(),
         this.p.getValue(),
         this.s.getValue(),
         this.f.getValue(),
         this.t.getValue() ? bd.w : this.k.getValue(),
         this.t.getValue() ? bd.Q : this.I.getValue(),
         this.V.getValue(),
         this.S.getValue(),
         x9.jAsInt(256)
      );
   }

   @Override
   public String effectName() {
      return "Celestial Weather";
   }

   @Override
   public void tick(class_310 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(388) == 850826763) {
         if (this.isRuntimeActive() && arg1.field_1687 != null && arg1.field_1724 != null && arg1.field_1724.method_5805()) {
            this.x = arg1.method_1493();
            if (!this.x) {
               class_243 class_243 = arg1.field_1773.method_19418().method_71156();
               if (this.u != arg1.field_1687 || this.T != arg1.field_1724 || this.E != null && this.E.method_1025(class_243) > 4096.0) {
                  this.clear();
                  this.u = arg1.field_1687;
                  this.T = arg1.field_1724;
                  ClientLog.XAsVoid(
                     this.effectName(),
                     "World field initialized; style={}; max flights={}; max sprites={}; max terrain queries/tick={}",
                     this.Z.getValue(),
                     256,
                     1024,
                     4
                  );
               }

               this.E = class_243;
               if (this.X.pAsBoolean("Overworld") && arg1.field_1687.method_8597().comp_5220() != class_12326.field_64386) {
                  this.b.ZAsVoid();
               } else {
                  if (this.a++ % 5 == 0) {
                     class_2338 class_2338 = net.minecraft.class_2338.method_49638(class_243);
                     int i = !this.H.pAsBoolean("Allow") && (!arg1.field_1687.method_22340(class_2338) || !arg1.field_1687.method_8311(class_2338)) ? 0 : 1;
                     if (i != (this.C ? 1 : 0)) {
                        ClientLog.XAsVoid(this.effectName(), "Exposure changed: {}; doorway fade active", i != 0 ? "outdoors" : "sheltered");
                     }

                     this.C = i != 0;
                  }

                  this.b.mAsVoid(class_243, this.tAsQd_Type_i(), this.C, (var1xx, var2x) -> lq.AAsLq_Type_l(arg1.field_1687, var1xx, var2x));
               }
            }
         } else {
            this.clear();
         }
      }
   }

   @Override
   public void prepare(float arg1, class_12075 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(389) == 1048359740) {
         if (!this.isRuntimeActive()) {
            this.b.ZAsVoid();
         } else {
            this.b.aAsVoid(arg2.field_63078, this.x ? 1.0F : arg1, w3.BAsFrustum());
         }
      }
   }

   @Override
   public void render(EffectGeometryRenderer arg1, boolean arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(390) == 348127511) {
         this.b.EAsVoid(arg1, arg2);
      }
   }

   @Override
   public boolean glowing() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(391) == 28795084 ? this.b.lAsBoolean() : false;
   }

   @Override
   public boolean soft() {
      return this.b.aAsBoolean();
   }

   @Override
   public void clear() {
      this.b.ZAsVoid();
      this.u = this.T = null;
      this.E = null;
      this.a = 0;
      this.C = this.x = false;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(392) != 1865885690) {
         throw new AuthorizationChangedException();
      } else {
         this.clear();
         ClientLog.GAsVoid(this.effectName(), "Enabled {}; isolated weather pool; terrain queries capped at {}/tick", this.Z.getValue(), 4);
      }
   }

   @Override
   public void onDisable() {
      this.clear();
   }
}

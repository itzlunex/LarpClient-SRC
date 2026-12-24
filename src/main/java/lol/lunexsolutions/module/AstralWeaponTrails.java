package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.BloomQuality;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.WeaponTrailRenderer;
import lol.lunexsolutions.bd;
import lol.lunexsolutions.dc;
import lol.lunexsolutions.mb;
import lol.lunexsolutions.qn;
import lol.lunexsolutions.x9;
import java.util.List;
import net.minecraft.class_12075;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_310;

public final class AstralWeaponTrails extends Module implements qn {
   private static AstralWeaponTrails O;
   private final ModeSetting Q = this.addSetting(new ModeSetting("Style", "Energy ribbon appearance", "Astral", "Astral", "Prismatic", "Void"));
   private final NumberSetting B = this.addSetting(new NumberSetting("Trail Duration", "Seconds of recent blade motion", 0.28, 0.1, 0.7, 0.02));
   private final NumberSetting c = this.addSetting(new NumberSetting("Width", "Ribbon span along the actual blade", 0.65, 0.15, 1.0, 0.05));
   private final NumberSetting R = this.addSetting(new NumberSetting("Intensity", "Body and leading edge brightness", 1.0, 0.2, 2.0, 0.1));
   private final BooleanSetting n = this.addSetting(new BooleanSetting("Theme Colors", "Use the current theme palette", true));
   private final ColorSetting N = this.addSetting(new ColorSetting("Primary Color", "Leading energy color", -8790017));
   private final ColorSetting w = this.addSetting(new ColorSetting("Secondary Color", "Fading wake color", -9142785));
   private final BooleanSetting U = this.addSetting(new BooleanSetting("Bloom", "Soft emissive halo on the native hand ribbon", true));
   private final BooleanSetting K = this.addSetting(new BooleanSetting("Sparks", "Small streaks separating from the swing", true));
   private final BooleanSetting z = this.addSetting(new BooleanSetting("First Person", "Show trails on the local rendered weapon", true));
   private final BooleanSetting k = this.addSetting(new BooleanSetting("Motion Smoothing", "Curve between captured blade poses", true));
   private Object f;
   private Object x;
   private class_243 I;
   private int q = -1;
   private int G = -1;
   private boolean s;

   public AstralWeaponTrails() {
      super("Astral Weapon Trails", "Luminous ribbons following the rendered sword or knife", Category.VISUALS, -1);
      O = this;
      this.N.visibleWhen(() -> !this.n.getValue());
      this.w.visibleWhen(() -> !this.n.getValue());
      this.Q.onChanged(arg0 -> {
         WeaponTrailRenderer.LAsVoid();
         ClientLog.XAsVoid("WeaponTrails", "Style changed to {}; history reset", arg0);
      });
      this.z.onChanged(arg0 -> WeaponTrailRenderer.LAsVoid());
   }

   public static AstralWeaponTrails JAsAstralWeaponTrails() {
      return O;
   }

   public List<Setting<?>> rAsList() {
      return List.of(this.Q, this.B, this.c, this.R);
   }

   public List<Setting<?>> JAsList() {
      return List.of(this.n, this.N, this.w, this.U);
   }

   public List<Setting<?>> CAsList() {
      return List.of(this.K, this.z, this.k);
   }

   public int lAsInt() {
      return Math.max(16, x9.jAsInt(64));
   }

   public dc.Type_c vAsDc_Type_c() {
      return new dc.Type_c(
         this.Q.getValue(),
         this.B.getValue(),
         this.c.getValue(),
         this.R.getValue(),
         this.n.getValue() ? bd.w : this.N.getValue(),
         this.n.getValue() ? bd.Q : this.w.getValue(),
         this.U.getValue() && x9.K != BloomQuality.Type_w.Off,
         this.K.getValue(),
         this.k.getValue(),
         x9.kAsBoolean() ? 3 : 2
      );
   }

   public boolean JAsBoolean(class_1799 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(296) == 179834750) {
         class_310 class_310 = getMc();
         return this.isRuntimeActive()
            && this.z.getValue()
            && SwordModels.PAsBoolean(arg1)
            && class_310.field_1724 != null
            && class_310.field_1687 != null
            && class_310.field_1724.method_5805()
            && !class_310.field_1724.method_31550()
            && class_310.field_1690.method_31044().method_31034();
      } else {
         return false;
      }
   }

   @Override
   public String effectName() {
      return "WeaponTrails";
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(297) != 1959260483) {
         throw new AuthorizationChangedException();
      } else {
         this.clear();
         ClientLog.GAsVoid(
            "WeaponTrails", "Enabled {}; native sword layer and articulated knife blade capture, two hands, at most 128 retained samples", this.Q.getValue()
         );
      }
   }

   @Override
   public void onDisable() {
      this.clear();
   }

   @Override
   public void tick(class_310 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(298) == 1563112088 && !Halloween.bAsBoolean()) {
         if (!this.isRuntimeActive()) {
            this.clear();
         } else {
            boolean flag = arg1.field_1690.method_31044().method_31034();
            if (this.f != arg1.field_1687 || this.x != arg1.field_1724 || this.s != flag || this.q != BloomQuality.J) {
               this.clear();
               this.f = arg1.field_1687;
               this.x = arg1.field_1724;
               this.s = flag;
               this.q = BloomQuality.J;
            }

            if (arg1.field_1724 != null && arg1.field_1687 != null && arg1.field_1724.method_5805() && flag) {
               class_243 class_243 = arg1.field_1724.method_73189();
               if (this.I != null && this.I.method_1025(class_243) > 64.0) {
                  WeaponTrailRenderer.LAsVoid();
                  ClientLog.XAsVoid("WeaponTrails", "Cleared blade history after player relocation");
               }

               this.I = class_243;
               int i = arg1.field_1724.method_31548().method_67532();
               if (this.G != i) {
                  WeaponTrailRenderer.TAsVoid(class_1268.field_5808);
               }

               this.G = i;
               if (!SwordModels.PAsBoolean(arg1.field_1724.method_6047())) {
                  WeaponTrailRenderer.TAsVoid(class_1268.field_5808);
               }

               if (!SwordModels.PAsBoolean(arg1.field_1724.method_6079())) {
                  WeaponTrailRenderer.TAsVoid(class_1268.field_5810);
               }

               WeaponTrailRenderer.PAsVoid(mb.dAsDouble(), this.B.getValue());
            } else {
               WeaponTrailRenderer.LAsVoid();
            }
         }
      }
   }

   @Override
   public void prepare(float arg1, class_12075 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(299) != 619471805) {
      }
   }

   @Override
   public void render(EffectGeometryRenderer arg1, boolean arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(300) != 996097572) {
      }
   }

   @Override
   public boolean glowing() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(301) == 1333293093 ? false : false;
   }

   @Override
   public void clear() {
      WeaponTrailRenderer.LAsVoid();
      this.f = this.x = null;
      this.I = null;
      this.G = -1;
   }
}

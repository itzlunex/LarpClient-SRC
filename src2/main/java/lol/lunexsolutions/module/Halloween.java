package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.CinematicQuality;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.HalloweenWorldEffects;
import lol.lunexsolutions.SharedRenderEffects;
import lol.lunexsolutions.SkyEffectManager;
import lol.lunexsolutions.WeaponTrailRenderer;
import lol.lunexsolutions.qn;
import java.util.List;
import net.minecraft.class_12075;
import net.minecraft.class_310;
import net.minecraft.class_5636;
import net.minecraft.class_8143;
import net.minecraft.class_2874.class_12326;

public final class Halloween extends Module implements qn {
   private static Halloween C;
   private final ModeSetting K = this.addSetting(new ModeSetting("Intensity", "A coordinated After Dark preset", "Balanced", "Subtle", "Balanced", "Cinematic"));
   private final BooleanSetting A = this.cAsBooleanSetting("Harvest Moon", "Amber moon and midnight atmosphere");
   private final BooleanSetting k = this.cAsBooleanSetting("Cinderfall", "Sparse drifting ash and embers outdoors");
   private final BooleanSetting R = this.cAsBooleanSetting("Haunted Combat", "Spectral hit accents and native weapon trails");
   private final BooleanSetting f = this.cAsBooleanSetting("Soul Harvest", "An intact pumpkin flattens the defeated player and sends out a ground shockwave");
   private final BooleanSetting X = this.addSetting(new BooleanSetting("After Dark Menu", "Use the Halloween logo in menus and ClickGUI", true) {
      @Override
      public String getDisplayName() {
         return "Menu Logo";
      }
   });
   private HalloweenWorldEffects v;

   public Halloween() {
      super("Halloween", "After Dark: harvest moon, drifting cinders and spectral combat", Category.VISUALS, -1);
      C = this;
      this.K.onChanged(arg1 -> {
         this.clear();
         if (this.isRuntimeActive() && this.R.getValue()) {
            cAsVoid();
         }

         ClientLog.GAsVoid("Halloween", "Intensity changed: {}", arg1);
      });
      this.k.onChanged(arg1 -> {
         if (this.v != null) {
            this.v.xAsVoid();
         }
      });
      this.R.onChanged(arg1 -> {
         if (this.v != null) {
            this.v.hAsVoid();
         }

         if (this.isRuntimeActive()) {
            cAsVoid();
         }
      });
      this.f.onChanged(arg1 -> {
         if (this.isRuntimeActive()) {
            TAsVoid();
         }
      });
      this.A.onChanged(arg1 -> {
         if (this.isRuntimeActive()) {
            SkyEffectManager.KAsVoid();
         }
      });
   }

   private BooleanSetting cAsBooleanSetting(String arg1, String arg2) {
      return this.addSetting(new BooleanSetting(arg1, arg2, true));
   }

   public static Halloween HAsHalloween() {
      return C;
   }

   public CinematicQuality fAsM7() {
      return CinematicQuality.xAsM7(this.K.getValue());
   }

   public List<Setting<?>> MAsList() {
      return List.of(this.K);
   }

   public List<Setting<?>> VAsList() {
      return List.of(this.A, this.k, this.R, this.f, this.X);
   }

   public static boolean bAsBoolean() {
      return C != null && C.isEnabled() && RecoveredRuntimeOperations.m2(367) == 1432322355
         ? C != null && C.isRuntimeActive() && C.R.getValue() && SharedRenderEffects.ZAsBoolean("Halloween")
         : false;
   }

   public static boolean RAsBoolean() {
      return C != null && C.isEnabled() && RecoveredRuntimeOperations.m2(368) == 83768262 ? C != null && C.isRuntimeActive() && C.f.getValue() : false;
   }

   public static boolean vAsBoolean() {
      return C != null && C.isEnabled() && RecoveredRuntimeOperations.m2(369) == 1699731083 ? C != null && C.isOperational() && C.X.getValue() : false;
   }

   public static boolean OAsBoolean() {
      if (C == null || !C.isEnabled() || RecoveredRuntimeOperations.m2(370) != 507830260) {
         return false;
      } else if (C != null && C.isRuntimeActive() && C.A.getValue()) {
         class_310 class_310 = getMc();
         return class_310.field_1687 != null
            && class_310.field_1724 != null
            && class_310.field_1687.method_8597().comp_5220() == class_12326.field_64386
            && class_310.field_1773.method_19418().method_19334() == class_5636.field_27888;
      } else {
         return false;
      }
   }

   public void kAsVoid(class_8143 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(371) == 448716321 && bAsBoolean()) {
         this.ZAsR7().fAsVoid(getMc(), arg1, this.fAsM7());
      }
   }

   private HalloweenWorldEffects ZAsR7() {
      if (this.v == null) {
         this.v = new HalloweenWorldEffects();
      }

      return this.v;
   }

   @Override
   public String effectName() {
      return "Halloween";
   }

   @Override
   public void tick(class_310 arg1) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(372) == 2136678507) {
         this.ZAsR7().aAsVoid(arg1, this.fAsM7(), this.k.getValue(), bAsBoolean());
      }
   }

   @Override
   public void prepare(float arg1, class_12075 arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(373) == 1589345074 && this.v != null) {
         this.v.EAsVoid(arg1, arg2, this.k.getValue(), bAsBoolean());
      }
   }

   @Override
   public void render(EffectGeometryRenderer arg1, boolean arg2) {
      if (this.isEnabled() && RecoveredRuntimeOperations.m2(374) == 1568633968 && this.v != null) {
         this.v.SAsVoid(arg1, arg2, this.k.getValue(), bAsBoolean());
      }
   }

   @Override
   public boolean glowing() {
      return this.isEnabled() && RecoveredRuntimeOperations.m2(375) == 285299032 ? this.v != null && this.v.pAsBoolean(this.k.getValue(), bAsBoolean()) : false;
   }

   @Override
   public boolean soft() {
      return this.v != null && this.v.uAsBoolean(this.k.getValue(), bAsBoolean());
   }

   private static void cAsVoid() {
      WeaponTrailRenderer.LAsVoid();
   }

   private static void TAsVoid() {
      KillFX killfx = KillFX.aAsKillFX();
      if (killfx != null) {
         killfx.lAsVoid();
      }
   }

   @Override
   public void clear() {
      if (this.v != null) {
         this.v.bAsVoid();
      }
   }

   public void wAsVoid(boolean arg1) {
      this.clear();
      if (this.isRuntimeActive()) {
         this.PAsVoid();
      }

      if (!arg1) {
         this.disable();

         for (Setting setting : this.getSettings()) {
            setting.reset();
         }

         this.setKeyBind(-1);
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(376) != 1241748221) {
         throw new AuthorizationChangedException();
      } else {
         this.clear();
         this.PAsVoid();
         ClientLog.GAsVoid("Halloween", "After Dark enabled: {}; sky, hit and finisher ownership is temporary", this.K.getValue());
      }
   }

   @Override
   public void onDisable() {
      this.clear();
      this.PAsVoid();
      ClientLog.GAsVoid("Halloween", "After Dark disabled; seasonal state cleared, saved cosmetics retained");
   }

   private void PAsVoid() {
      if (this.f.getValue()) {
         TAsVoid();
      }

      if (this.R.getValue()) {
         cAsVoid();
      }

      if (this.A.getValue()) {
         SkyEffectManager.KAsVoid();
      }
   }
}

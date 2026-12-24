package lol.lunexsolutions.module;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.VanillaEffectFilters;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class Removals extends Module {
   private static Removals b;
   private final Map<String, BooleanSetting> L = new LinkedHashMap<>();

   public Removals() {
      super("Removals", "Hide screen effects and mute ambient sounds", Category.VISUALS, -1);
      b = this;
      this.VAsVoid("hurtCam", "Hurt Cam", "Hide hurt camera shake", true);
      this.VAsVoid("scoreboard", "Scoreboard", "Hide the sidebar scoreboard", false);
      this.VAsVoid("bossBar", "Boss Bar", "Hide boss health bars", false);
      this.VAsVoid("portal", "Portal", "Hide the portal screen overlay", false);
      this.VAsVoid("fire", "Fire", "Hide the first-person fire overlay", false);
      this.VAsVoid("clip", "Clip", "Hide the in-wall overlay and third-person camera collision", false);
      this.VAsVoid("water", "Water", "Hide the underwater overlay and water fog", false);
      this.VAsVoid("nausea", "Nausea", "Hide nausea distortion and status-effect fog", false);
      this.VAsVoid("blindness", "Blindness", "Hide status-effect fog and nausea distortion", false);
      this.VAsVoid("darkness", "Darkness", "Hide status-effect fog and nausea distortion", false);
      this.VAsVoid("pumpkin", "Pumpkin", "Hide the carved pumpkin overlay", false);
      this.VAsVoid("fov", "FOV", "Hide dynamic field-of-view changes", false);
      this.VAsVoid("breakParticles", "Break Particles", "Hide block breaking and hit particles", false);
      this.VAsVoid("weather", "Weather", "Hide precipitation and rain splash particles", false);
      this.VAsVoid("glowing", "Glowing", "Hide vanilla glowing outlines", false);
      this.VAsVoid("lava", "Lava", "Hide lava fog", false);
      this.VAsVoid("beacon", "Beacon", "Mute beacon sounds", false);
      this.VAsVoid("weatherSound", "Weather Sound", "Mute rain and thunder sounds", false);
      this.VAsVoid("phantoms", "Phantoms", "Mute phantom sounds and parrot phantom imitations", false);
      this.VAsVoid("waterSound", "Water Sound", "Mute ambient underwater sounds", false);
      this.VAsVoid("lavaSound", "Lava Sound", "Mute lava bubbling and popping", false);
   }

   private void VAsVoid(String arg1, String arg2, String arg3, boolean arg4) {
      this.L.put(arg1, this.addSetting(new BooleanSetting(arg1, arg3, arg4) {
         @Override
         public String getDisplayName() {
            return arg2;
         }
      }));
   }

   public List<Setting<?>> QAsList() {
      return VanillaEffectFilters.V.stream().<Setting<?>>map(this.L::get).toList();
   }

   public List<Setting<?>> dAsList() {
      return VanillaEffectFilters.T.stream().<Setting<?>>map(this.L::get).toList();
   }

   public static Removals KAsRemovals() {
      return b;
   }

   public static boolean xAsBoolean(String arg0) {
      if (b == null || !b.isEnabled() || RecoveredRuntimeOperations.m2(98) != 317325532) {
         return false;
      } else if (b != null && b.isRuntimeActive()) {
         BooleanSetting booleansetting = b.L.get(arg0);
         return booleansetting != null && booleansetting.getValue();
      } else {
         return false;
      }
   }

   public static boolean fAsBoolean() {
      return b != null && b.isEnabled() && RecoveredRuntimeOperations.m2(99) == 85547729 ? VanillaEffectFilters.GAsBoolean(Removals::xAsBoolean) : false;
   }

   public static boolean KAsBoolean() {
      return b != null && b.isEnabled() && RecoveredRuntimeOperations.m2(100) == 2124464116 ? VanillaEffectFilters.PAsBoolean(Removals::xAsBoolean) : false;
   }

   public static boolean uAsBoolean(String arg0) {
      return b != null && b.isEnabled() && RecoveredRuntimeOperations.m2(101) == 1735631204
         ? VanillaEffectFilters.aAsBoolean(arg0, Removals::xAsBoolean)
         : false;
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(102) != 468491139) {
         throw new AuthorizationChangedException();
      } else {
         ClientLog.GAsVoid(
            "Removals",
            "Enabled; selected={}; existing camera and weather preferences retained",
            this.L.entrySet().stream().filter(arg0 -> arg0.getValue().getValue()).map(Entry::getKey).toList()
         );
      }
   }

   @Override
   public void onDisable() {
      ClientLog.GAsVoid("Removals", "Disabled; native visual and sound decisions restored");
   }
}

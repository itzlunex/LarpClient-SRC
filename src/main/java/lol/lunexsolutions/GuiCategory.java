package lol.lunexsolutions;

import lol.lunexsolutions.module.FakePay;
import lol.lunexsolutions.module.FakeSpawner;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.Performance;
import lol.lunexsolutions.module.StorageESP;
import lol.lunexsolutions.module.ModuleNumberSeting;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public enum GuiCategory {
   FAVORITES("Favorites", "star"),
   COMBAT("Combat", "swords"),
   MOVEMENT("Movement", "footprints"),
   PLAYER("Player", "user"),
   VISUALS("Visuals", "eye"),
   COSMETICS("Cosmetics", "paintbrush"),
   BASE_FINDING("Base Finding", "search"),
   MISC("Misc", "list");

   public final String J;
   public final String n;
   private static final Set<String> v = Set.of("AutoArmor", "AutoGap", "Fake Lag");
   private static final Set<String> X = Set.of("IgnoreEntity");
   private static final Set<String> u = Set.of("Freecam", "SmoothCamera", "TargetHUD", "CustomCrosshair", "Damage Markers", "Stretched Res");
   private static final Set<String> V = Set.of("Light Debug", "Motion Scanner", "Prime Chunk Finder", "Holes ESP");
   private static final Set<String> S = Set.of(
      "Animations",
      "ViewModel",
      "Sword Models",
      "Player Trail",
      "HitFX",
      "Hit Sounds",
      "Click Pulse",
      "JumpFX",
      "TargetAura",
      "SelfVisuals",
      "CustomSky",
      "Sky Shader",
      "China Hat",
      "Wings",
      "Headless Korblox",
      "Ambient Particles",
      "Item Physic",
      "EchoHand",
      "Hand Chams",
      "Flame Hands",
      "Player Model",
      "Skin Changer",
      "Capes",
      "Crystal Chams",
      "Walk Style",
      "Emotes",
      "Pets",
      "Crypto Pets",
      "Astral Weapon Trails",
      "Celestial Weather",
      "WorldLyrics",
      "KillFX",
      "GUI Animation",
      "3D UI",
      "World Menu",
      "Line Glyphs",
      "Pearl Particles",
      "No Block Rotation",
      "TimeChanger",
      "WorldColor",
      "Motion Blur",
      "Realistic Water",
      "Waving Foliage",
      "Wet Ground",
      "Snow Ground"
   );

   private GuiCategory(String arg3, String arg4) {
      this.J = arg3;
      this.n = arg4;
   }

   public boolean LAsBoolean(GuiCategory arg1, Runnable arg2) {
      if (this == arg1) {
         return false;
      } else {
         arg2.run();
         return true;
      }
   }

   public static GuiCategory SAsAk(Module arg0) {
      if (arg0.getName().equals("lunex") || arg0.getName().equals("Name Changer") || arg0 instanceof Performance) {
         return MISC;
      } else if (FontPreset.contains(arg0.getName())) {
         return COMBAT;
      } else if (X.contains(arg0.getName())) {
         return PLAYER;
      } else if (PetUniformBinder.contains(arg0.getName())) {
         return VISUALS;
      } else if (S.contains(arg0.getName())) {
         return COSMETICS;
      } else if (FontPreset.contains(arg0.getName()) || arg0 instanceof ModuleNumberSeting || arg0 instanceof StorageESP) {
         return BASE_FINDING;
      } else if (!(arg0 instanceof FakeSpawner) && !(arg0 instanceof FakePay)) {
         return switch (arg0.getCategory()) {
            case COMBAT -> COMBAT;
            case MOVEMENT -> MOVEMENT;
            case PLAYER -> PLAYER;
            case RENDER, VISUALS -> VISUALS;
         };
      } else {
         return MISC;
      }
   }

   public boolean GAsBoolean(Module arg1, String arg2, ClientPreferences arg3) {
      if (!arg2.isBlank()) {
         return SkyShaderSettings.GAsInt(arg1, arg2) != 2147483647;
      } else {
         return this == FAVORITES ? arg3.yAsBoolean(arg1.getName()) : SAsAk(arg1) == this;
      }
   }

   public List<Module> nAsList(List<Module> arg1, String arg2, ClientPreferences arg3) {
      return ModuleNk.sAsList(arg1, arg3)
         .stream()
         .filter(var3xx -> this.GAsBoolean(var3xx, arg2, arg3))
         .sorted(
            Comparator.<Module, Boolean>comparing(var1x -> !arg3.yAsBoolean(var1x.getName()))
               .thenComparing(Module::getDisplayName, String.CASE_INSENSITIVE_ORDER)
               .thenComparing(Module::getName)
         )
         .toList();
   }

   public static GuiCategory hAsAk(String arg0) {
      if (arg0 == null) {
         return VISUALS;
      } else if (!arg0.equals("RENDER") && !arg0.equals("WORLD")) {
         try {
            return valueOf(arg0);
         } catch (IllegalArgumentException illegalargumentexception) {
            return VISUALS;
         }
      } else {
         return VISUALS;
      }
   }
}

package lol.lunexsolutions;

import java.util.List;
import java.util.function.Predicate;

public final class VanillaEffectFilters {
   public static final List<String> V = List.of(
      "hurtCam",
      "scoreboard",
      "bossBar",
      "portal",
      "fire",
      "clip",
      "water",
      "nausea",
      "blindness",
      "darkness",
      "pumpkin",
      "fov",
      "breakParticles",
      "weather",
      "glowing",
      "lava"
   );
   public static final List<String> T = List.of("beacon", "weatherSound", "phantoms", "waterSound", "lavaSound");

   private VanillaEffectFilters() {
   }

   public static boolean GAsBoolean(Predicate<String> arg0) {
      return arg0.test("nausea") || arg0.test("blindness") || arg0.test("darkness");
   }

   public static boolean PAsBoolean(Predicate<String> arg0) {
      return GAsBoolean(arg0);
   }

   public static boolean aAsBoolean(String arg0, Predicate<String> arg1) {
      if (arg0 == null) {
         return false;
      } else {
         int i = arg0.indexOf(58);
         String s;
         if (i < 0) {
            s = arg0;
         } else {
            if (!arg0.substring(0, i).equals("minecraft")) {
               return false;
            }

            s = arg0.substring(i + 1);
         }
         return switch (s) {
            case "block.beacon.activate", "block.beacon.ambient", "block.beacon.power_select", "block.beacon.deactivate" -> arg1.test("beacon");
            case "weather.rain", "weather.rain.above", "entity.lightning_bolt.thunder" -> arg1.test("weatherSound");
            case "entity.parrot.imitate.phantom", "entity.phantom.ambient", "entity.phantom.bite", "entity.phantom.flap", "entity.phantom.death", "entity.phantom.hurt", "entity.phantom.swoop" -> arg1.test(
               "phantoms"
            );
            case "ambient.underwater.enter", "ambient.underwater.exit", "ambient.underwater.loop", "ambient.underwater.loop.additions", "ambient.underwater.loop.additions.rare", "ambient.underwater.loop.additions.ultra_rare" -> arg1.test(
               "waterSound"
            );
            case "block.lava.ambient", "block.lava.pop" -> arg1.test("lavaSound");
            default -> false;
         };
      }
   }
}

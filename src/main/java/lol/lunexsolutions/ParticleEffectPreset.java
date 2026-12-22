package lol.lunexsolutions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_243;

public final class ParticleEffectPreset {
   public static final List<String> a = List.of(
      "Ripple", "Shockwave", "Rune", "Bloom", "Corona", "Vortex", "Spectrum", "Cloud", "End Rod", "Crit", "Flame", "Soul Flame", "Happy Villager"
   );

   public static int JAsInt(String arg0) {
      int i = ModuleArmorHud.indexOf(arg0);
      return i >= 0 && i < 7 ? i : -1;
   }

   public static boolean hAsBoolean(String arg0) {
      return ModuleArmorHud.indexOf(arg0) >= 7;
   }

   public static boolean MAsBoolean(String arg0) {
      return ModuleArmorHud.contains(arg0);
   }

   public static class_2394 iAsParticleEffect(String arg0) {
      return switch (arg0) {
         case "Cloud" -> class_2398.field_11204;
         case "End Rod" -> class_2398.field_11207;
         case "Crit" -> class_2398.field_11205;
         case "Flame" -> class_2398.field_11240;
         case "Soul Flame" -> class_2398.field_22246;
         case "Happy Villager" -> class_2398.field_11211;
         default -> null;
      };
   }

   public static List<class_243> RAsList(class_243 arg0, double arg1, int arg3) {
      int i = Math.clamp((long)arg3, 4, 64);
      ArrayList arraylist = new ArrayList(i);

      for (int j = 0; j < i; j++) {
         double d0 = 6.283185307179586 * j / i;
         arraylist.add(arg0.method_1031(Math.cos(d0) * arg1, 0.05, Math.sin(d0) * arg1));
      }

      return List.copyOf(arraylist);
   }

   private ParticleEffectPreset() {
   }

   public static final class Type_o {
      private final ArrayList<ParticleEffectPreset.Type_z> r = new ArrayList<>();

      public void AAsVoid(ParticleEffectPreset.Type_z arg1) {
         if (this.r.size() == 6) {
            this.r.removeFirst();
         }

         this.r.add(arg1);
      }

      public void nAsVoid(double arg1, double arg3) {
         this.r.removeIf(arg4 -> arg1 - arg4.born() >= arg3);
      }

      public List<ParticleEffectPreset.Type_z> lAsList() {
         return Collections.unmodifiableList(this.r);
      }

      public void pAsVoid() {
         this.r.clear();
      }
   }

   public record Type_z(class_243 source, double born, float seed) {
   }
}

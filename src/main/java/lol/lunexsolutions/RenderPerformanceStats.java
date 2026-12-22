package lol.lunexsolutions;

import lol.lunexsolutions.module.Module;
import java.util.List;
import net.minecraft.class_12075;
import net.minecraft.class_310;

final class RenderPerformanceStats {
   private static List<EfectName> P = List.of();

   static void QuaternionDoubleMath(List<Module> arg0) {
      P = arg0.stream().filter(var0x -> var0x instanceof EfectName).map(var0x -> (EfectName)var0x).toList();
   }

   static void PAsVoid(class_310 arg0) {
      for (EfectName EfectName : P) {
         if (dAsBoolean(EfectName)) {
            SharedRenderEffects.EAsVoid(EfectName.effectName(), () -> EfectName.tick(arg0));
         }
      }
   }

   static void qAsVoid(float arg0, class_12075 arg1) {
      for (EfectName EfectName : P) {
         if (dAsBoolean(EfectName)) {
            SharedRenderEffects.EAsVoid(EfectName.effectName(), () -> {
               long i = Obf_258fd3b6.RAsLong();

               try {
                  EfectName.prepare(arg0, arg1);
               } finally {
                  Obf_258fd3b6.aAsVoid(EfectName.effectName() + " preparation CPU", i);
               }
            });
         }
      }
   }

   static void fAsVoid(EffectGeometryRenderer arg0, boolean arg1) {
      if (!arg1 || BooleanIntCounter.K != BloomQuality.Type_w.Off) {
         for (EfectName EfectName : P) {
            if (dAsBoolean(EfectName)) {
               SharedRenderEffects.EAsVoid(EfectName.effectName(), () -> {
                  long i = Obf_258fd3b6.RAsLong();

                  try {
                     EfectName.render(arg0, arg1);
                  } finally {
                     arg0.QAsVoid(false);
                     arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);
                     Obf_258fd3b6.aAsVoid(EfectName.effectName() + (arg1 ? " glow CPU" : " base CPU"), i);
                  }
               });
            }
         }
      }
   }

   private static boolean dAsBoolean(EfectName arg0) {
      return !(arg0 instanceof Module module && !module.isRuntimeActive());
   }

   static boolean ZAsBoolean() {
      return BooleanIntCounter.K != BloomQuality.Type_w.Off
         && P.stream().anyMatch(arg0 -> dAsBoolean(arg0) && !SharedRenderEffects.OAsBoolean(arg0.effectName()) && arg0.glowing());
   }

   static boolean AAsBoolean() {
      return BooleanIntCounter.K != BloomQuality.Type_w.Off
         && P.stream().anyMatch(arg0 -> dAsBoolean(arg0) && !SharedRenderEffects.OAsBoolean(arg0.effectName()) && arg0.soft());
   }

   static void nAsVoid() {
      for (EfectName EfectName : P) {
         pAsVoid(EfectName.effectName());
      }
   }

   static void pAsVoid(String arg0) {
      for (EfectName EfectName : P) {
         if (EfectName.effectName().equals(arg0)) {
            try {
               EfectName.clear();
            } catch (RuntimeException runtimeexception) {
               ClientLog.hAsVoid("Render", "Effect cleanup failed: " + arg0, runtimeexception);
            }
         }
      }
   }

   private RenderPerformanceStats() {
   }
}

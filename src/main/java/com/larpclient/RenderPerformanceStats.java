package com.larpclient;

import com.larpclient.module.Module;
import java.util.List;
import net.minecraft.class_12075;
import net.minecraft.class_310;

final class RenderPerformanceStats {
   private static List<NameProtectHelper> P = List.of();

   static void BAsVoid(List<Module> arg0) {
      P = arg0.stream().filter(var0x -> var0x instanceof NameProtectHelper).map(var0x -> (NameProtectHelper)var0x).toList();
   }

   static void PAsVoid(class_310 arg0) {
      for (NameProtectHelper qn : P) {
         if (dAsBoolean(qn)) {
            SharedRenderEffects.EAsVoid(qn.effectName(), () -> qn.tick(arg0));
         }
      }
   }

   static void qAsVoid(float arg0, class_12075 arg1) {
      for (NameProtectHelper qn : P) {
         if (dAsBoolean(qn)) {
            SharedRenderEffects.EAsVoid(qn.effectName(), () -> {
               long i = RenderProfiler.RAsLong();

               try {
                  qn.prepare(arg0, arg1);
               } finally {
                  RenderProfiler.aAsVoid(qn.effectName() + " preparation CPU", i);
               }
            });
         }
      }
   }

   static void fAsVoid(EffectGeometryRenderer arg0, boolean arg1) {
      if (!arg1 || ScreenInputHelper.K != BloomQuality.Type_w.Off) {
         for (NameProtectHelper qn : P) {
            if (dAsBoolean(qn)) {
               SharedRenderEffects.EAsVoid(qn.effectName(), () -> {
                  long i = RenderProfiler.RAsLong();

                  try {
                     qn.render(arg0, arg1);
                  } finally {
                     arg0.QAsVoid(false);
                     arg0.blend(BlendMode.Type_g.ALPHA);
                     RenderProfiler.aAsVoid(qn.effectName() + (arg1 ? " glow CPU" : " base CPU"), i);
                  }
               });
            }
         }
      }
   }

   private static boolean dAsBoolean(NameProtectHelper arg0) {
      return !(arg0 instanceof Module module && !module.isRuntimeActive());
   }

   static boolean ZAsBoolean() {
      return ScreenInputHelper.K != BloomQuality.Type_w.Off
         && P.stream().anyMatch(arg0 -> dAsBoolean(arg0) && !SharedRenderEffects.OAsBoolean(arg0.effectName()) && arg0.glowing());
   }

   static boolean AAsBoolean() {
      return ScreenInputHelper.K != BloomQuality.Type_w.Off
         && P.stream().anyMatch(arg0 -> dAsBoolean(arg0) && !SharedRenderEffects.OAsBoolean(arg0.effectName()) && arg0.soft());
   }

   static void nAsVoid() {
      for (NameProtectHelper qn : P) {
         pAsVoid(qn.effectName());
      }
   }

   static void pAsVoid(String arg0) {
      for (NameProtectHelper qn : P) {
         if (qn.effectName().equals(arg0)) {
            try {
               qn.clear();
            } catch (RuntimeException runtimeexception) {
               ClientLog.hAsVoid("Render", "Effect cleanup failed: " + arg0, runtimeexception);
            }
         }
      }
   }

   private RenderPerformanceStats() {
   }
}

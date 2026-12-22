package lol.lunexsolutions.module;

import lol.lunexsolutions.EffectGeometryRenderer;
import lol.lunexsolutions.ParticleEmitterEngine;
import lol.lunexsolutions.AutoCloseableResource;
import lol.lunexsolutions.Obf_fb0f88b2;
import lol.lunexsolutions.JDoubleOps;
import lol.lunexsolutions.BoxCastHelper;
import lol.lunexsolutions.ParticleEmitterConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.class_12178;
import net.minecraft.class_12180;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;

public final class AttackRaycast {
   private static Object A;
   private static int D;
   private static long m = -9223372036854775808L;
   private static class_238 d;
   private static double R;
   private static double J;
   private static boolean O;
   private static BoxCastHelper.Type_e G;
   private static int v;
   private static class_243 F;

   public static void kAsVoid() {
      WorldRenderEvents.BEFORE_DEBUG_RENDER.register(AttackRaycast::JDoubleOps);
   }

   private static void JDoubleOps(WorldRenderContext arg0) {
      Aura aura = Aura.fAsAura();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (aura != null && aura.isOperational() && class_310.field_1724 != null && class_310.field_1755 == null && !class_310.field_1690.field_1842) {
         float f = class_310.method_61966().method_60637(false);
         if (aura.XAsBoolean()) {
            class_243 class_243 = class_310.field_1724.method_30950(f).method_1031(0.0, 0.12, 0.0);
            double d0 = class_310.field_1724.method_36454() - aura.zAsDouble() / 2.0;
            int i = Math.max(8, (int)Math.ceil(aura.zAsDouble() / 6.0));

            for (int j = 0; j < i; j++) {
               pAsVoid(
                  aura,
                  Vec3dBuilder(class_243, d0 + aura.zAsDouble() * j / i, aura.uAsDouble()),
                  Vec3dBuilder(class_243, d0 + aura.zAsDouble() * (j + 1) / i, aura.uAsDouble()),
                  Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -1, 0.3),
                  aura.JAsFloat()
               );
            }

            if (aura.zAsDouble() < 360.0) {
               pAsVoid(aura, class_243, Vec3dBuilder(class_243, d0, aura.uAsDouble()), Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -1, 0.3), aura.JAsFloat());
               pAsVoid(aura, class_243, Vec3dBuilder(class_243, d0 + aura.zAsDouble(), aura.uAsDouble()), Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -1, 0.3), aura.JAsFloat());
            }
         }
      }
   }

   public static void ZAsVoid() {
      Aura aura = Aura.fAsAura();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (aura != null
         && aura.qAsBoolean()
         && class_310.field_1687 != null
         && class_310.field_1724 != null
         && class_310.field_1755 == null
         && !class_310.field_1690.field_1842) {
         xAsVoid(aura, class_310);
         String s = aura.SAsString();
         int i = s.equals("Valid attack ray")
            ? Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -8327246, 0.35)
            : (s.equals("Outside reach") ? Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -1277295, 0.55) : Obf_fb0f88b2.xAsInt(AutoCloseableResource.w, -12672, 0.5));
         v = v == 0 ? i : Obf_fb0f88b2.xAsInt(v, i, 1.0 - Math.exp(-JDoubleOps.YAsDouble() * 9.0));
      } else {
         G = null;
         A = null;
         v = 0;
      }
   }

   private static void xAsVoid(Aura arg0, class_310 arg1) {
      class_1309 class_1309 = arg0.hAsLivingEntity();
      class_238 class_238 = class_1309.method_5829();
      double d0 = arg0.uAsDouble();
      double PDoubleOps = arg1.field_1724.method_5751();
      long i = arg1.field_1687.method_75260();
      if (G == null || A != arg1.field_1687 || D != class_1309.method_5628() || m != i || !class_238.equals(d) || R != d0 || J != PDoubleOps || O != arg0.TAsBoolean()) {
         HashMap<Long, List<class_238>> hashmap = new HashMap<>();
         double d2 = class_1309.method_23318();
         class_3726 class_3726 = net.minecraft.class_3726.method_16195(arg1.field_1724);
         BoxCastHelper.Type_u BoxCastHelper$type_u = (arg5, arg7) -> {
            int j = (int)Math.floor(arg5);
            int k = (int)Math.floor(arg7);
            long l = class_2338.method_10064(j, 0, k);
            List list = hashmap.computeIfAbsent(l, var6x -> {
               ArrayList arraylist = new ArrayList();

               for (int i1 = (int)Math.floor(d2 - 2.5); i1 <= Math.ceil(d2 + 3.1); i1++) {
                  class_2338 class_2338 = new class_2338(j, i1, k);
                  if (arg1.field_1687.method_22340(class_2338)) {
                     for (class_238 class_238x : arg1.field_1687.method_8320(class_2338).method_26194(arg1.field_1687, class_2338, class_3726).method_1090()) {
                        arraylist.add(class_238x.method_989(j, i1, k));
                     }
                  }
               }

               return arraylist;
            });
            return BoxCastHelper.XAsNg_Type_n(list, arg5, arg7, d2);
         };
         G = BoxCastHelper.BoxCastHelper(class_238, d0, PDoubleOps, BoxCastHelper$type_u, arg0.TAsBoolean());
         if (A != arg1.field_1687 || D != class_1309.method_5628()) {
            v = 0;
         }

         A = arg1.field_1687;
         D = class_1309.method_5628();
         m = i;
         d = class_238;
         R = d0;
         J = PDoubleOps;
         O = arg0.TAsBoolean();
      }

      F = class_238.method_1005();
   }

   public static boolean YAsBoolean() {
      Aura aura = Aura.fAsAura();
      return G != null && !PetOrbitPath.outline().isEmpty() && aura != null && aura.LAsBoolean();
   }

   public static void yAsVoid(EffectGeometryRenderer arg0, boolean arg1) {
      Aura aura = Aura.fAsAura();
      if (G != null && aura != null && (!arg1 || aura.LAsBoolean())) {
         double d0 = aura.sAsDouble() * (arg1 ? 0.65 : 1.0);
         double PDoubleOps = aura.GAsFloat() * 0.035;
         double d2 = aura.pAsBoolean() ? JDoubleOps.RDoubleOps() : 0.0;
         arg0.blend(ParticleEmitterConfig.Type_g.ADDITIVE);

         for (BoxCastHelper.Type_p BoxCastHelper$type_p : PetOrbitPath.outline()) {
            class_243 class_243 = BoxCastHelper$type_p.from();
            class_243 class_243x = BoxCastHelper$type_p.to();
            int i = bAsInt(class_243, d2, d0, aura.pAsBoolean());
            int j = bAsInt(class_243x, d2, d0, aura.pAsBoolean());
            arg0.zAsVoid(
               class_243.field_1352,
               class_243.field_1351,
               class_243.field_1350,
               class_243x.field_1352,
               class_243x.field_1351,
               class_243x.field_1350,
               PDoubleOps,
               PDoubleOps,
               i,
               j
            );
         }

         if (aura.pAsBoolean()) {
            for (int k = 0; k < 3; k++) {
               double d13 = d2 * 0.55 + k * 3.141592653589793 * 2.0 / 3.0;
               double d14 = Math.cos(d13);
               double d15 = Math.sin(d13);
               double d3 = 1.0 / 0.0;
               class_243 class_243 = null;

               for (BoxCastHelper.Type_p BoxCastHelper$type_p : PetOrbitPath.outline()) {
                  class_243 class_243x = BoxCastHelper$type_p.from();
                  class_243 class_243xx = BoxCastHelper$type_p.to();
                  double VoidPredicate3 = class_243x.field_1352 - F.field_1352;
                  double Obf_37bd83b7 = class_243x.field_1350 - F.field_1350;
                  double d6 = class_243xx.field_1352 - class_243x.field_1352;
                  double Obf_e9a65e8b = class_243xx.field_1350 - class_243x.field_1350;
                  double d8 = d6 * d15 - Obf_e9a65e8b * d14;
                  double d9 = Math.abs(d8) < 1.0E-8 ? 0.5 : Math.clamp((Obf_37bd83b7 * d14 - VoidPredicate3 * d15) / d8, 0.0, 1.0);
                  class_243 class_243xxx = class_243x.method_35590(class_243xx, d9);
                  double d10 = class_243xxx.field_1352 - F.field_1352;
                  double d11 = class_243xxx.field_1350 - F.field_1350;
                  if (!(d10 * d14 + d11 * d15 <= 0.0)) {
                     double d12 = Math.abs(d10 * d15 - d11 * d14);
                     if (d12 < d3) {
                        d3 = d12;
                        class_243 = class_243xxx;
                     }
                  }
               }

               if (class_243 != null && d3 < 0.08) {
                  int i1 = Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(v, -1, 0.65), d0);
                  arg0.cAsVoid(
                     class_243.field_1352,
                     class_243.field_1351 + 0.018,
                     class_243.field_1350,
                     PDoubleOps * 1.6,
                     d2 * 0.6,
                     Obf_fb0f88b2.pAsInt(i1, 0.45),
                     ParticleEmitterEngine.Type_a.Glow,
                     0.0,
                     0.0,
                     0.0
                  );
                  arg0.QuaternionDoubleMath(class_243.field_1352, class_243.field_1351 + 0.018, class_243.field_1350, PDoubleOps * 0.6, d2 * 0.6, i1);
               }
            }
         }

         arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);
         if (!arg1) {
            int l = Obf_fb0f88b2.pAsInt(v, d0 * 0.065);

            for (BoxCastHelper.Type_d BoxCastHelper$type_d : PetOrbitPath.fill()) {
               cAsVoid(arg0, BoxCastHelper$type_d.a(), l);
               cAsVoid(arg0, BoxCastHelper$type_d.b(), l);
               cAsVoid(arg0, BoxCastHelper$type_d.c(), l);
               cAsVoid(arg0, BoxCastHelper$type_d.c(), l);
            }
         }
      }
   }

   private static void cAsVoid(EffectGeometryRenderer arg0, class_243 arg1, int arg2) {
      arg0.vertex(arg1.field_1352, arg1.field_1351, arg1.field_1350, arg2);
   }

   private static int bAsInt(class_243 arg0, double arg1, double arg3, boolean arg5) {
      double d0 = Math.atan2(arg0.field_1350 - F.field_1350, arg0.field_1352 - F.field_1352);
      double PDoubleOps = arg5 ? Math.pow(0.5 + 0.5 * Math.cos(d0 * 3.0 - arg1 * 1.65), 12.0) : 0.0;
      return Obf_fb0f88b2.pAsInt(Obf_fb0f88b2.xAsInt(v, -1, 0.15 + PDoubleOps * 0.55), arg3 * (0.65 + PDoubleOps * 0.35));
   }

   private static void pAsVoid(Aura arg0, class_243 arg1, class_243 arg2, int arg3, float arg4) {
      class_12178 class_12178 = class_12180.method_75546(arg1, arg2, arg3 | 0xFF000000, arg4);
      if (arg0.eAsBoolean()) {
         class_12178.method_75533();
      }
   }

   private static class_243 Vec3dBuilder(class_243 arg0, double arg1, double arg3) {
      double d0 = Math.toRadians(arg1);
      return arg0.method_1031(-Math.sin(d0) * arg3, 0.0, Math.cos(d0) * arg3);
   }

   private AttackRaycast() {
   }
}

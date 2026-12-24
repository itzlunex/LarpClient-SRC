package com.larpclient;

import com.larpclient.module.AstralWeaponTrails;
import com.larpclient.module.Halloween;
import com.larpclient.module.SwordModels;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.class_10444;
import net.minecraft.class_10799;
import net.minecraft.class_11659;
import net.minecraft.class_12247;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4587.class_4665;
import org.joml.Vector3fc;

public final class WeaponTrailRenderer {
   private static final CosmeticMeshHelper[] R = new CosmeticMeshHelper[]{new CosmeticMeshHelper(), new CosmeticMeshHelper()};
   private static final MixinReflectionBridge[] y = new MixinReflectionBridge[]{new MixinReflectionBridge(), new MixinReflectionBridge()};
   private static final LinkedHashMap<class_777, ChatOverlayHelper.Type_c> x = new LinkedHashMap<>();
   private static final IdentityHashMap<float[], ChatOverlayHelper.Type_c> X = new IdentityHashMap<>();
   private static int F = -1;
   private static boolean d;
   private static boolean s;

   public static void LAsVoid() {
      for (CosmeticMeshHelper lb : R) {
         lb.XAsVoid();
      }

      for (MixinReflectionBridge ac : y) {
         ac.FAsVoid();
      }

      x.clear();
      X.clear();
      s = false;
      d = false;
   }

   public static void TAsVoid(class_1268 arg0) {
      int i = arg0 == class_1268.field_5808 ? 0 : 1;
      R[i].XAsVoid();
      y[i].FAsVoid();
   }

   public static int lAsInt() {
      return R[0].HAsInt() + R[1].HAsInt();
   }

   public static void PAsVoid(double arg0, double arg2) {
      for (CosmeticMeshHelper lb : R) {
         lb.HAsVoid(arg0, arg2);
      }
   }

   private static boolean lAsBoolean(class_1799 arg0) {
      if (!Halloween.bAsBoolean()) {
         AstralWeaponTrails astralweapontrails = AstralWeaponTrails.JAsAstralWeaponTrails();
         return astralweapontrails != null && astralweapontrails.JAsBoolean(arg0);
      } else {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         return SwordModels.PAsBoolean(arg0)
            && class_310.field_1687 != null
            && class_310.field_1724 != null
            && class_310.field_1724.method_5805()
            && !class_310.field_1724.method_31550()
            && class_310.field_1690.method_31044().method_31034();
      }
   }

   public static NetworkPacketHelper.Type_c VAsDc_Type_c() {
      CinematicQuality cinematicquality = Halloween.HAsHalloween().fAsM7();
      return new NetworkPacketHelper.Type_c(
         "Astral",
         0.22,
         0.44,
         cinematicquality.n * 0.75,
         -7026494,
         -3046331,
         cinematicquality.dAsBoolean(),
         false,
         true,
         cinematicquality == CinematicQuality.CINEMATIC ? 3 : 2
      );
   }

   public static void oAsVoid(
      class_10444 arg0,
      class_4587 arg1,
      class_11659 arg2,
      class_11659 arg3,
      class_1799 arg4,
      class_811 arg5,
      class_1268 arg6,
      float arg7,
      float arg8,
      int arg9,
      int arg10,
      int arg11
   ) {
      if (lAsBoolean(arg4) && arg5.method_29998() && !d) {
         WeaponTrailRenderer.Type_r weapontrailrenderer$type_r = new WeaponTrailRenderer.Type_r();
         class_11659 class_11659 = (class_11659)Proxy.newProxyInstance(
            class_11659.class.getClassLoader(), new Class[]{class_11659.class}, (var2xx, var3x, var4x) -> {
               if (var3x.getName().equals("submitItem")) {
                  try {
                     List list = (List)var4x[6];
                     weapontrailrenderer$type_r.EAsVoid((class_4587)var4x[0], list);
                  } catch (RuntimeException runtimeexception) {
                     SAsVoid(runtimeexception);
                  }
               }

               try {
                  return var3x.invoke(arg2, var4x);
               } catch (InvocationTargetException invocationtargetexception) {
                  throw invocationtargetexception.getCause();
               }
            }
         );
         arg0.method_65604(arg1, class_11659, arg9, arg10, arg11);
         if (weapontrailrenderer$type_r.Z != null) {
            HAsVoid(arg6, arg4, weapontrailrenderer$type_r.E, weapontrailrenderer$type_r.Z, arg7, arg7 > 0.0F, arg3);
         } else if (!s) {
            s = true;
            ClientLog.XAsVoid("WeaponTrails", "No usable native sword blade quads; this model keeps ordinary rendering without a guessed trail attachment");
         }
      } else {
         arg0.method_65604(arg1, arg2, arg9, arg10, arg11);
      }
   }

   public static void lAsVoid(class_1268 arg0, class_1799 arg1, float[] arg2, int arg3, class_4587 arg4, float arg5, boolean arg6, class_11659 arg7) {
      if (lAsBoolean(arg1) && !d) {
         try {
            ChatOverlayHelper.Type_c e$type_c = X.get(arg2);
            if (e$type_c == null) {
               e$type_c = ChatOverlayHelper.dAsE_Type_c(arg2);
               if (e$type_c == null) {
                  return;
               }

               if (X.size() >= 12) {
                  X.clear();
               }

               X.put(arg2, e$type_c);
            }

            HAsVoid(arg0, arg1, e$type_c, e$type_c.transform(arg4.method_23760().method_23761(), arg3), arg5, arg6, arg7);
         } catch (RuntimeException runtimeexception) {
            SAsVoid(runtimeexception);
         }
      }
   }

   private static void HAsVoid(class_1268 arg0, class_1799 arg1, ChatOverlayHelper.Type_c arg2, ChatOverlayHelper.Type_c arg3, float arg4, boolean arg5, class_11659 arg6) {
      AstralWeaponTrails astralweapontrails = AstralWeaponTrails.JAsAstralWeaponTrails();
      if (lAsBoolean(arg1) && !d) {
         long i = RenderProfiler.RAsLong();

         try {
            if (F != BloomQuality.J) {
               LAsVoid();
               F = BloomQuality.J;
            }

            int j = arg0 == class_1268.field_5808 ? 0 : 1;
            CosmeticMeshHelper lb = R[j];
            NetworkPacketHelper.Type_c dc$type_c = Halloween.bAsBoolean() ? VAsDc_Type_c() : astralweapontrails.vAsDc_Type_c();
            RenderProfiler.FAsVoid("Weapon trail blade captures", 1L);
            RenderProfiler.FAsVoid("Weapon trail active captures", arg5 && arg4 > 0.0F ? 1L : 0L);
            RenderProfiler.YAsVoid(j == 0 ? "Weapon trail main swing (milli)" : "Weapon trail offhand swing (milli)", Math.round(arg4 * 1000.0F));
            lb.MAsBoolean(
               y[j].ZAsObject(arg1, arg2),
               arg3.root(),
               arg3.tip(),
               HighResClock.RAsDouble(),
               arg4,
               arg5,
               dc$type_c.duration(),
               Halloween.bAsBoolean() ? ScreenInputHelper.jAsInt(48) : astralweapontrails.lAsInt()
            );
            NetworkPacketHelper.Type_g dc$type_g = NetworkPacketHelper.iAsDc_Type_g(lb.eAsList(), HighResClock.RAsDouble(), dc$type_c);
            RenderProfiler.YAsVoid("Weapon trail history", lAsInt());
            RenderProfiler.FAsVoid("Weapon trail vertices", dc$type_g.vertices());
            if (dc$type_g.vertices() == 0) {
               return;
            }

            WeaponTrailRenderer.Type_x.lAsVoid();
            if (!dc$type_g.body().AAsBoolean()) {
               gAsVoid(arg6, dc$type_g.body(), false);
            }

            if (!dc$type_g.light().AAsBoolean()) {
               gAsVoid(arg6, dc$type_g.light(), true);
            }

            return;
         } catch (RuntimeException runtimeexception) {
            SAsVoid(runtimeexception);
         } finally {
            RenderProfiler.aAsVoid("Weapon trails", i);
         }
      }
   }

   private static void gAsVoid(class_11659 arg0, NetworkPacketHelper.Type_l arg1, boolean arg2) {
      arg0.method_73529(arg2 ? 3 : 2).method_73483(new class_4587(), WeaponTrailRenderer.Type_x.oAsRenderLayer(arg2), (var1xx, var2x) -> {
         try {
            for (int i = 0; i < arg1.DAsInt(); i++) {
               var2x.method_56824(var1xx, arg1.NAsFloat(i), arg1.ZAsFloat(i), arg1.JAsFloat(i)).method_39415(arg1.BAsInt(i));
            }
         } catch (RuntimeException runtimeexception) {
            SAsVoid(runtimeexception);
         }
      });
   }

   private static void SAsVoid(RuntimeException arg0) {
      for (CosmeticMeshHelper lb : R) {
         lb.XAsVoid();
      }

      if (!d) {
         ClientLog.lAsVoid("WeaponTrails", "Native blade capture/submission failed; trails suspended until toggle or resource reload", arg0);
      }

      d = true;
   }

   private WeaponTrailRenderer() {
   }

   private static final class Type_r {
      ChatOverlayHelper.Type_c Z;
      ChatOverlayHelper.Type_c E;

      void EAsVoid(class_4587 arg1, List<class_777> arg2) {
         if (!arg2.isEmpty()) {
            class_777 class_777 = arg2.getFirst();
            ChatOverlayHelper.Type_c e$type_c = WeaponTrailRenderer.x.get(class_777);
            if (e$type_c == null) {
               ArrayList arraylist = new ArrayList(Math.min(4096, arg2.size() * 4));

               for (class_777 class_777x : arg2) {
                  if (class_777x.comp_3723().method_10166() != class_2351.field_11051) {
                     for (int i = 0; i < 4 && arraylist.size() < 4096; i++) {
                        Vector3fc vector3fc = class_777x.method_76648(i);
                        arraylist.add(new class_243(vector3fc.x(), vector3fc.y(), vector3fc.z()));
                     }
                  }
               }

               if (arraylist.size() < 4) {
                  for (class_777 class_777xx : arg2) {
                     for (int j = 0; j < 4 && arraylist.size() < 4096; j++) {
                        Vector3fc vector3fc1 = class_777xx.method_76648(j);
                        arraylist.add(new class_243(vector3fc1.x(), vector3fc1.y(), vector3fc1.z()));
                     }
                  }
               }

               e$type_c = ChatOverlayHelper.LAsE_Type_c(arraylist);
               if (e$type_c == null) {
                  return;
               }

               if (WeaponTrailRenderer.x.size() >= 32) {
                  WeaponTrailRenderer.x.remove(WeaponTrailRenderer.x.keySet().iterator().next());
               }

               WeaponTrailRenderer.x.put(class_777, e$type_c);
            }

            ChatOverlayHelper.Type_c e$type_cx = e$type_c.transform(arg1.method_23760().method_23761(), 1);
            if (this.Z == null || e$type_cx.length() > this.Z.length()) {
               this.Z = e$type_cx;
               this.E = e$type_c;
            }
         }
      }
   }

   private static final class Type_x {
      private static final class_1921 F = FAsRenderLayer(false);
      private static final class_1921 u = FAsRenderLayer(true);
      private static int f = -1;

      private static class_1921 FAsRenderLayer(boolean arg0) {
         RenderPipeline renderpipeline = RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
            .withLocation(class_2960.method_60655("lunexsolutions", arg0 ? "weapon_trail_light" : "weapon_trail_body"))
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withBlend(arg0 ? BlendFunction.LIGHTNING : BlendFunction.TRANSLUCENT)
            .withCull(false)
            .build();
         return class_1921.method_75940(
            arg0 ? "larp_weapon_trail_light" : "larp_weapon_trail_body", class_12247.method_75927(renderpipeline).method_75937().method_75938()
         );
      }

      static class_1921 oAsRenderLayer(boolean arg0) {
         return arg0 ? u : F;
      }

      static void lAsVoid() {
         if (f != BloomQuality.J) {
            WorldLabelLayout.DAsVoid(F.method_73243());
            WorldLabelLayout.DAsVoid(u.method_73243());
            f = BloomQuality.J;
            ClientLog.XAsVoid("WeaponTrails", "Native depth-tested hand ribbon materials validated for generation {}", f);
         }
      }
   }
}

package lol.lunexsolutions;

import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.SelfVisuals;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_10799;
import net.minecraft.class_11659;
import net.minecraft.class_11785;
import net.minecraft.class_12075;
import net.minecraft.class_12247;
import net.minecraft.class_1297;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_9950;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_12247.class_12338;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;

public final class CosmeticSubmissionHandler implements InvocationHandler {
   private static final Map<CosmeticSubmissionHandler.Type_t, class_1921> f = new LinkedHashMap<>();
   private static final Map<CosmeticSubmissionHandler.Type_p, RenderPipeline> b = new HashMap<>();
   private static final CosmeticSubmissionHandler x = new CosmeticSubmissionHandler();
   private final class_11659 O = (class_11659)Proxy.newProxyInstance(class_11659.class.getClassLoader(), new Class[]{class_11659.class}, this);
   private final class_4587 m = new class_4587();
   private final class_12075 v = new class_12075();
   private EffectDrawBuffers H;
   private CosmeticSubmissionHandler.Type_n q;
   private int h;
   private double L;
   private double j;
   private double z;
   private boolean r;
   private boolean n;
   private boolean c;
   private SelfVisuals u;
   private int M = -1;
   private boolean t;
   private boolean l;
   private boolean P;
   private boolean R;
   private class_4665 p;
   private static final EnumSet<CosmeticSubmissionHandler.Type_n> F = EnumSet.range(
      CosmeticSubmissionHandler.Type_n.CHAMS_SOLID, CosmeticSubmissionHandler.Type_n.CHAMS_GHOST
   );

   public static class_10017 oAsEntityRenderState(class_1297 arg0, float arg1) {
      return class_310.method_1551().method_1561().method_72977(arg0, arg1);
   }

   public static boolean bAsBoolean() {
      return x.H != null || x.t;
   }

   public static Matrix4f dAsMatrix4f(class_10017 arg0, class_4587 arg1) {
      class_4665 class_4665 = kAsMatrixStack_Entry(arg0, arg1, false);
      if (class_4665 == null && !x.P) {
         x.P = true;
         ClientLog.oAsVoid(
            "ChinaHat",
            "Native head attachment unavailable for this renderer; cone uses upright fallback and cap is skipped, retry after world/resource cleanup"
         );
      }

      return class_4665 == null ? null : new Matrix4f(class_4665.method_23761());
   }

   public static class_4665 JAsMatrixStack_Entry(class_10017 arg0, class_4587 arg1) {
      class_4665 class_4665 = kAsMatrixStack_Entry(arg0, arg1, true);
      if (class_4665 == null && !x.R) {
         x.R = true;
         ClientLog.oAsVoid(
            "Wings",
            "Native body attachment unavailable for this renderer; Luminous uses its upright fallback and Ender Dragon is skipped, retry after world/resource cleanup"
         );
      }

      return class_4665;
   }

   private static class_4665 kAsMatrixStack_Entry(class_10017 arg0, class_4587 arg1, boolean arg2) {
      CosmeticSubmissionHandler cosmeticsubmissionhandler = x;
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_243 class_243 = class_310.field_1773.method_19418().method_71156();
      cosmeticsubmissionhandler.v.field_63078 = class_243;
      cosmeticsubmissionhandler.v.field_63081.set(class_310.field_1773.method_19418().method_23767());
      cosmeticsubmissionhandler.m.method_23760().method_66521(arg1.method_23760());
      cosmeticsubmissionhandler.t = true;
      cosmeticsubmissionhandler.l = arg2;
      cosmeticsubmissionhandler.p = null;

      class_4665 class_4665;
      try {
         class_310.method_1561()
            .method_72976(
               arg0,
               cosmeticsubmissionhandler.v,
               arg0.field_53325 - class_243.field_1352,
               arg0.field_53326 - class_243.field_1351,
               arg0.field_53327 - class_243.field_1350,
               cosmeticsubmissionhandler.m,
               cosmeticsubmissionhandler.O
            );
         class_4665 = cosmeticsubmissionhandler.p;
      } finally {
         cosmeticsubmissionhandler.t = false;
         cosmeticsubmissionhandler.p = null;

         while (!cosmeticsubmissionhandler.m.method_67795()) {
            cosmeticsubmissionhandler.m.method_22909();
         }
      }

      return class_4665;
   }

   public static void XAsVoid() {
      x.P = false;
      x.R = false;
      f.clear();
      b.clear();
   }

   public static void TAsVoid(class_630 arg0, class_4587 arg1, EffectDrawBuffers arg2, class_2960 arg3, int arg4, double arg5, double arg7, boolean arg9) {
      if (RecoveredRuntimeOperations.m2(556) == 883306959) {
         if (x.M != BloomQuality.J) {
            XAsVoid();
            x.M = BloomQuality.J;
         }

         CosmeticSubmissionHandler.Type_n cosmeticsubmissionhandler$type_n = arg7 > 0.0
            ? (arg9 ? CosmeticSubmissionHandler.Type_n.DISSOLVE_GLOW : CosmeticSubmissionHandler.Type_n.DISSOLVE)
            : CosmeticSubmissionHandler.Type_n.ORIGINAL;
         if (!arg9 || !(arg7 <= 0.0)) {
            CosmeticSubmissionHandler.Type_r cosmeticsubmissionhandler$type_r = new CosmeticSubmissionHandler.Type_r(
               arg2.XAsVertexConsumer(LAsRenderLayer(arg3, cosmeticsubmissionhandler$type_n, false)),
               cosmeticsubmissionhandler$type_n,
               arg4,
               arg5,
               0.0,
               0.0,
               null
            );
            cosmeticsubmissionhandler$type_r.s = (int)(Math.clamp(arg7, 0.0, 1.0) * 4096.0);
            arg0.method_22698(arg1, cosmeticsubmissionhandler$type_r, 15728880, class_4608.field_21444);
         }
      }
   }

   public static void AAsVoid(
      class_10017 arg0, class_4587 arg1, EffectDrawBuffers arg2, CosmeticSubmissionHandler.Type_n arg3, int arg4, double arg5, boolean arg7
   ) {
      if (RecoveredRuntimeOperations.m2(557) == 1229582452) {
         xAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg7, true);
      }
   }

   public static void xAsVoid(
      class_10017 arg0, class_4587 arg1, EffectDrawBuffers arg2, CosmeticSubmissionHandler.Type_n arg3, int arg4, double arg5, boolean arg7, boolean arg8
   ) {
      if (RecoveredRuntimeOperations.m2(558) == 1217235105) {
         x.fAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg7, arg8);
      }
   }

   private void fAsVoid(
      class_10017 arg1, class_4587 arg2, EffectDrawBuffers arg3, CosmeticSubmissionHandler.Type_n arg4, int arg5, double arg6, boolean arg8, boolean arg9
   ) {
      if (this.M != BloomQuality.J) {
         XAsVoid();
         this.M = BloomQuality.J;
      }

      this.H = arg3;
      this.q = arg4;
      this.h = arg5;
      this.L = arg6;
      this.r = arg8;
      this.c = arg9;
      this.n = arg4 == CosmeticSubmissionHandler.Type_n.MASK;
      this.u = arg8 ? SelfVisuals.zAsSelfVisuals() : null;
      class_310 class_310 = net.minecraft.class_310.method_1551();
      class_243 class_243 = class_310.field_1773.method_19418().method_71156();
      this.j = arg1.field_53326 - class_243.field_1351;
      this.z = arg1.field_53325 - class_243.field_1352;
      this.v.field_63078 = class_243;
      this.v.field_63081.set(class_310.field_1773.method_19418().method_23767());
      this.m.method_23760().method_66521(arg2.method_23760());

      try {
         class_310.method_1561()
            .method_72976(
               arg1,
               this.v,
               arg1.field_53325 - class_243.field_1352,
               arg1.field_53326 - class_243.field_1351,
               arg1.field_53327 - class_243.field_1350,
               this.m,
               this.O
            );
      } catch (RuntimeException runtimeexception) {
         throw new IllegalStateException(
            "ModelVisualRenderer stage=vanilla layer submission material=" + arg4 + " entity=" + arg1.field_58171, runtimeexception
         );
      } finally {
         while (!this.m.method_67795()) {
            this.m.method_22909();
         }

         this.H = null;
         this.u = null;
      }
   }

   @Override
   public Object invoke(Object arg1, Method arg2, Object[] arg3) throws Throwable {
      if (arg2.isDefault()) {
         return InvocationHandler.invokeDefault(arg1, arg2, arg3);
      } else {
         String s = iAsString(arg2);
         if (this.t && arg2.getDeclaringClass() != Object.class && !s.equals("submitModel") && !s.equals("order")) {
            return null;
         } else {
            switch (s) {
               case "order":
                  return this.O;
               case "submitModel":
                  class_3879 class_3879 = (class_3879)arg3[0];
                  Object object = arg3[1];
                  class_4587 class_4587 = (class_4587)arg3[2];
                  if (this.t) {
                     if (this.p == null && class_3879 instanceof class_591 class_591) {
                        class_3879.method_2819(object);
                        class_4587.method_22903();

                        try {
                           (this.l ? class_591.field_3391 : class_591.field_3398).method_22703(class_4587);
                           this.p = class_4587.method_23760().method_56822();
                        } finally {
                           class_4587.method_22909();
                        }
                     }

                     return null;
                  } else {
                     class_1921 class_1921 = (class_1921)arg3[3];
                     boolean flag = class_3879 instanceof class_591;
                     if (this.r && class_3879 instanceof class_9950) {
                        if (EAsBoolean(this.q) || this.u == null || !this.u.KAsBoolean()) {
                           return null;
                        }
                     } else if (this.r
                        && !this.n
                        && !flag
                        && (this.u == null || (EAsBoolean(this.q) ? !EntityMaterialRenderer.kAsBoolean() : !this.u.p.getValue()))) {
                        return null;
                     }

                     class_4588 class_4588 = this.sAsVertexConsumer(class_1921);
                     if (class_4588 == null) {
                        return null;
                     }

                     if (arg3[7] instanceof class_1058 class_1058) {
                        class_4588 = class_1058.method_24108(class_4588);
                     }

                     class_3879.method_2819(object);
                     class_3879.method_62100(class_4587, class_4588, (Integer)arg3[4], (Integer)arg3[5], (Integer)arg3[6]);
                     return null;
                  }
               case "submitItem":
                  if (!this.r || this.n || this.u != null && !this.u.YAsBoolean() && this.u.f.getValue()) {
                     class_4587 ms = (class_4587)arg3[0];
                     int[] aint = (int[])arg3[5];
                     class_1921 class_1921 = (class_1921)arg3[7];
                     class_12338 class_12338 = (class_12338)class_1921.field_64013.field_63987.get("Sampler0");
                     if (class_12338 == null) {
                        return null;
                     }

                     class_4588 class_4588 = this.KAsVertexConsumer(class_12338.comp_5228());

                     for (Object o777 : (List<?>)arg3[6]) {
                        class_777 class_777 = (class_777)o777;
                        int i = class_777.comp_3722();
                        iAsVoid(class_4588, ms.method_23760(), class_777, i >= 0 && i < aint.length ? aint[i] : -1, (Integer)arg3[2], (Integer)arg3[3]);
                     }

                     return null;
                  }

                  return null;
               case "submitCustomGeometry":
                  if (!this.r || this.n || this.u != null && !this.u.YAsBoolean() && this.u.f.getValue()) {
                     class_1921 class_1921 = (class_1921)arg3[1];
                     class_4588 class_4588 = this.sAsVertexConsumer(class_1921);
                     if (class_4588 != null) {
                        ((class_11660)arg3[2]).render(((class_4587)arg3[0]).method_23760(), class_4588);
                     }

                     return null;
                  }

                  return null;
               case "toString":
                  return "Larp visual model collector";
               case "hashCode":
                  return System.identityHashCode(this);
               case "equals":
                  return arg1 == arg3[0];
               default:
                  return null;
            }
         }
      }
   }

   private static String iAsString(Method arg0) {
      if (arg0.getDeclaringClass() == Object.class) {
         return arg0.getName();
      } else {
         Class[] aclass = arg0.getParameterTypes();
         if (aclass.length == 1 && aclass[0] == int.class && arg0.getReturnType() == class_11785.class) {
            return "order";
         } else if (aclass.length == 10 && aclass[0] == class_3879.class) {
            return "submitModel";
         } else if (aclass.length == 9 && aclass[0] == class_4587.class && aclass[1] == class_811.class) {
            return "submitItem";
         } else {
            return aclass.length == 3 && aclass[0] == class_4587.class && aclass[1] == class_1921.class && aclass[2] == class_11660.class
               ? "submitCustomGeometry"
               : "";
         }
      }
   }

   private static void iAsVoid(class_4588 arg0, class_4665 arg1, class_777 arg2, int arg3, int arg4, int arg5) {
      arg0.method_22919(
         arg1, arg2, (arg3 >> 16 & 0xFF) / 255.0F, (arg3 >> 8 & 0xFF) / 255.0F, (arg3 & 0xFF) / 255.0F, (arg3 >>> 24 & 0xFF) / 255.0F, arg4, arg5
      );
   }

   public static class_11659 sAsOrderedRenderCommandQueue(class_11659 arg0) {
      if (RecoveredRuntimeOperations.m2(559) != 137466891) {
         return arg0;
      } else {
         SelfVisuals selfvisuals = SelfVisuals.zAsSelfVisuals();
         if (selfvisuals != null && selfvisuals.isOperational() && selfvisuals.VAsBoolean() && !selfvisuals.YAsBoolean() && selfvisuals.f.getValue()) {
            CosmeticSubmissionHandler.Type_n cosmeticsubmissionhandler$type_n = selfvisuals.rAsO0_Type_n();
            return cosmeticsubmissionhandler$type_n == null ? arg0 : (class_11659)oAsObject(arg0, selfvisuals, cosmeticsubmissionhandler$type_n, true);
         } else {
            return arg0;
         }
      }
   }

   private static Object oAsObject(class_11785 arg0, SelfVisuals arg1, CosmeticSubmissionHandler.Type_n arg2, boolean arg3) {
      Class<?> oclass = arg3 ? class_11659.class : class_11785.class;
      return Proxy.newProxyInstance(
         oclass.getClassLoader(),
         new Class[]{oclass},
         (var3x, var4x, arg5) -> {
            if (var4x.isDefault()) {
               return InvocationHandler.invokeDefault(var3x, var4x, arg5);
            } else {
               String s = iAsString(var4x);
               if (s.equals("order")) {
                  return oAsObject(((class_11659)arg0).method_73529((Integer)arg5[0]), arg1, arg2, false);
               } else if (!s.equals("submitItem")) {
                  try {
                     return var4x.invoke(arg0, arg5);
                  } catch (InvocationTargetException invocationtargetexception) {
                     throw invocationtargetexception.getCause();
                  }
               } else {
                  class_4587 class_4587 = (class_4587)arg5[0];
                  int i = (Integer)arg5[2];
                  int j = (Integer)arg5[3];
                  int[] aint = (int[])((int[])arg5[5]).clone();
                  List list = List.copyOf((List)arg5[6]);
                  LinkedHashMap<Object, ArrayList<Object>> linkedhashmap = new LinkedHashMap<>();

                  for (Object o777 : list) {
                     class_777 class_777 = (class_777)o777;
                     class_12338 class_12338 = (class_12338)((class_1921)arg5[7]).field_64013.field_63987.get("Sampler0");
                     if (class_12338 == null) {
                        return var4x.invoke(arg0, arg5);
                     }

                     linkedhashmap.computeIfAbsent(class_12338.comp_5228(), var0xx -> new ArrayList<>()).add(class_777);
                  }

                  double d1 = class_4587.method_23760().method_23761().m30();
                  double d2 = class_4587.method_23760().method_23761().m31();
                  double d0 = arg1.r.getValue();

                  for (Entry entry : linkedhashmap.entrySet()) {
                     List list1 = List.copyOf((Collection)entry.getValue());
                     arg0.method_73483(
                        class_4587,
                        LAsRenderLayer((class_2960)entry.getKey(), arg2, true),
                        (var12x, arg13) -> {
                           CosmeticSubmissionHandler.Type_r cosmeticsubmissionhandler$type_r = new CosmeticSubmissionHandler.Type_r(
                              arg13, arg2, bd.w, d0, d1, d2, arg1
                           );

                           for (Object o777 : list1) {
                              class_777 class_777 = (class_777)o777;
                              int k = class_777.comp_3722();
                              iAsVoid(cosmeticsubmissionhandler$type_r, var12x, class_777, k >= 0 && k < aint.length ? aint[k] : -1, i, j);
                           }
                        }
                     );
                  }

                  return null;
               }
            }
         }
      );
   }

   public static boolean TAsBoolean(class_630 arg0, class_4587 arg1, class_11659 arg2, class_1921 arg3, int arg4, int arg5, class_1058 arg6) {
      if (RecoveredRuntimeOperations.m2(560) != 25817567) {
         return false;
      } else {
         SelfVisuals selfvisuals = SelfVisuals.zAsSelfVisuals();
         if (selfvisuals != null
            && selfvisuals.isOperational()
            && selfvisuals.VAsBoolean()
            && selfvisuals.F.getValue()
            && (!selfvisuals.YAsBoolean() || EntityMaterialRenderer.YAsBoolean())) {
            class_12338 class_12338 = (class_12338)arg3.field_64013.field_63987.get("Sampler0");
            if (class_12338 == null) {
               return false;
            } else {
               CosmeticSubmissionHandler.Type_n cosmeticsubmissionhandler$type_n = selfvisuals.rAsO0_Type_n() == null
                  ? CosmeticSubmissionHandler.Type_n.TINT
                  : selfvisuals.rAsO0_Type_n();
               double d0 = arg1.method_23760().method_23761().m31();
               double d1 = arg1.method_23760().method_23761().m30();
               arg2.method_73483(
                  arg1,
                  LAsRenderLayer(class_12338.comp_5228(), cosmeticsubmissionhandler$type_n, true),
                  (var10xx, arg11) -> {
                     long i = op.RAsLong();
                     class_4587 class_4587 = new class_4587();
                     class_4587.method_23760().method_66521(var10xx);
                     class_4588 class_4588 = new CosmeticSubmissionHandler.Type_r(
                        arg11, cosmeticsubmissionhandler$type_n, bd.w, selfvisuals.hAsDouble(), d1, d0, selfvisuals
                     );
                     if (arg6 != null) {
                        class_4588 = arg6.method_24108(class_4588);
                     }

                     try {
                        arg0.method_22698(class_4587, class_4588, arg4, arg5);
                     } catch (RuntimeException runtimeexception) {
                        ClientLog.hAsVoid(
                           "SelfVisuals", "First-person arm stage=geometry shader=model/material failed; restoring vanilla on next frame", runtimeexception
                        );
                        if (selfvisuals.YAsBoolean()) {
                           EntityMaterialRenderer.sAsVoid(runtimeexception);
                        } else {
                           selfvisuals.disable();
                        }
                     } finally {
                        op.aAsVoid("SelfVisuals", i);
                     }
                  }
               );
               return true;
            }
         } else {
            return false;
         }
      }
   }

   public static void fAsVoid() {
      LAsRenderLayer(class_2960.method_60655("minecraft", "textures/entity/player/wide/steve.png"), CosmeticSubmissionHandler.Type_n.GLASS, true);
   }

   public static boolean EAsBoolean(CosmeticSubmissionHandler.Type_n arg0) {
      return arg0 == CosmeticSubmissionHandler.Type_n.GLASS
         || arg0 == CosmeticSubmissionHandler.Type_n.GLASS_MASK
         || arg0 == CosmeticSubmissionHandler.Type_n.GLASS_GLOW;
   }

   public static boolean NAsBoolean(CosmeticSubmissionHandler.Type_n arg0) {
      return F.contains(arg0);
   }

   private class_4588 KAsVertexConsumer(class_2960 arg1) {
      return new CosmeticSubmissionHandler.Type_r(
         this.H
            .XAsVertexConsumer(
               LAsRenderLayer(
                  arg1,
                  this.q,
                  this.q == CosmeticSubmissionHandler.Type_n.CHAMS_SURFACE
                     || this.r && !this.n && this.q != CosmeticSubmissionHandler.Type_n.GLASS_MASK && this.q != CosmeticSubmissionHandler.Type_n.GLASS_GLOW
               )
            ),
         this.q,
         this.h,
         this.L,
         this.z,
         this.j,
         this.u
      );
   }

   static boolean BAsBoolean(CosmeticSubmissionHandler.Type_n arg0, boolean arg1, boolean arg2) {
      return arg1
         && arg2
         && (
            arg0 == CosmeticSubmissionHandler.Type_n.RAINBOW
               || arg0 == CosmeticSubmissionHandler.Type_n.HOLOGRAM
               || arg0 == CosmeticSubmissionHandler.Type_n.TINT
               || arg0 == CosmeticSubmissionHandler.Type_n.ORIGINAL
               || arg0 == CosmeticSubmissionHandler.Type_n.GLASS
               || NAsBoolean(arg0) && arg0 != CosmeticSubmissionHandler.Type_n.CHAMS_GHOST
         );
   }

   private class_4588 sAsVertexConsumer(class_1921 arg1) {
      if (arg1.method_73243() == class_10799.field_56816) {
         return BAsBoolean(this.q, this.r, this.c) ? this.H.XAsVertexConsumer(arg1) : null;
      } else {
         class_12338 class_12338 = (class_12338)arg1.field_64013.field_63987.get("Sampler0");
         return class_12338 == null ? null : this.KAsVertexConsumer(class_12338.comp_5228());
      }
   }

   private static class_1921 LAsRenderLayer(class_2960 arg0, CosmeticSubmissionHandler.Type_n arg1, boolean arg2) {
      CosmeticSubmissionHandler.Type_t cosmeticsubmissionhandler$type_t = new CosmeticSubmissionHandler.Type_t(arg0, arg1, arg2);
      class_1921 class_1921 = f.get(cosmeticsubmissionhandler$type_t);
      if (class_1921 != null) {
         return class_1921;
      } else {
         if (f.size() >= 256) {
            f.clear();
         }

         CosmeticSubmissionHandler.Type_p cosmeticsubmissionhandler$type_p = new CosmeticSubmissionHandler.Type_p(arg1, arg2);
         RenderPipeline renderpipeline = b.get(cosmeticsubmissionhandler$type_p);
         if (renderpipeline == null) {
            Builder builder = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
               .withLocation(class_2960.method_60655("lunexsolutions", "model_" + arg1.name().toLowerCase(Locale.ROOT) + (arg2 ? "_solid" : "_transparent")))
               .withFragmentShader(class_2960.method_60655("lunexsolutions", "model/material"))
               .withVertexShader(class_2960.method_60655("lunexsolutions", "model/material"))
               .withVertexFormat(class_290.field_1580, class_5596.field_27382)
               .withDepthTestFunction(
                  arg1 == CosmeticSubmissionHandler.Type_n.CHAMS_HIDDEN ? DepthTestFunction.GREATER_DEPTH_TEST : DepthTestFunction.LEQUAL_DEPTH_TEST
               )
               .withDepthWrite(arg2)
               .withCull(arg1 != CosmeticSubmissionHandler.Type_n.MASK && arg1 != CosmeticSubmissionHandler.Type_n.CHAMS_SURFACE);
            if (arg1 == CosmeticSubmissionHandler.Type_n.CHAMS_SURFACE) {
               builder.withoutBlend();
               builder.withShaderDefine("CHAMS_SURFACE");
            }

            if (EAsBoolean(arg1)) {
               builder.withShaderDefine("LIQUID_GLASS");
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.GLASS_MASK) {
               builder.withShaderDefine("GLASS_MASK");
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.GLASS_GLOW) {
               builder.withShaderDefine("GLASS_GLOW");
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.GLASS_MASK) {
               builder.withoutBlend();
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.RAINBOW) {
               builder.withShaderDefine("RAINBOW");
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.MASK
               || arg1 == CosmeticSubmissionHandler.Type_n.SILHOUETTE
               || arg1 == CosmeticSubmissionHandler.Type_n.CHAMS_VISIBLE
               || arg1 == CosmeticSubmissionHandler.Type_n.CHAMS_HIDDEN) {
               builder.withShaderDefine("SILHOUETTE");
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.HOLOGRAM) {
               builder.withShaderDefine("HOLOGRAM");
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.MASK) {
               builder.withShaderDefine("DEPTH_BIAS");
            }

            if (NAsBoolean(arg1)) {
               builder.withShaderDefine("CHAMS_STYLE");
               builder.withShaderDefine("STYLE_" + arg1.name().substring("CHAMS_".length()));
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.CHAMS_VISIBLE || arg1 == CosmeticSubmissionHandler.Type_n.CHAMS_HIDDEN) {
               builder.withShaderDefine("CHAMS");
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.DISSOLVE || arg1 == CosmeticSubmissionHandler.Type_n.DISSOLVE_GLOW) {
               builder.withShaderDefine("DISSOLVE");
            }

            if (arg1 == CosmeticSubmissionHandler.Type_n.DISSOLVE_GLOW) {
               builder.withShaderDefine("DISSOLVE_GLOW");
            }

            renderpipeline = builder.build();
            WorldLabelLayout.DAsVoid(renderpipeline);
            b.put(cosmeticsubmissionhandler$type_p, renderpipeline);
            ClientLog.GAsVoid("Shader", "Player material initialized: {} shader=model/material", arg1);
         }

         class_1921 class_1921x = class_1921.method_75940(
            "larp_model_" + arg1, class_12247.method_75927(renderpipeline).method_75934("Sampler0", arg0).method_75937().method_75938()
         );
         f.put(cosmeticsubmissionhandler$type_t, class_1921x);
         return class_1921x;
      }
   }

   public static enum Type_n {
      ORIGINAL,
      TINT,
      HOLOGRAM,
      SILHOUETTE,
      RAINBOW,
      MASK,
      CHAMS_VISIBLE,
      CHAMS_HIDDEN,
      DISSOLVE,
      DISSOLVE_GLOW,
      GLASS,
      GLASS_MASK,
      GLASS_GLOW,
      CHAMS_SURFACE,
      CHAMS_SOLID,
      CHAMS_GLOW,
      CHAMS_METALLIC,
      CHAMS_CAMO,
      CHAMS_MARBLE,
      CHAMS_GLITTER,
      CHAMS_GHOST;
   }

   private record Type_p(CosmeticSubmissionHandler.Type_n material, boolean depthWrite) {
   }

   static final class Type_r implements class_4588 {
      private final class_4588 d;
      private final CosmeticSubmissionHandler.Type_n B;
      private final int H;
      private final double X;
      private final double D;
      private final double p;
      private final boolean m;
      private final boolean h;
      private final boolean o;
      private final boolean P;
      private final boolean W;
      private final int v;
      private final int A;
      private final int O;
      private final int l;
      private final int Q;
      private final double y;
      private final double x;
      private final double K;
      private final int c;
      private float T;
      private float M;
      private int s;
      private int k = -1;

      Type_r(class_4588 arg1, CosmeticSubmissionHandler.Type_n arg2, int arg3, double arg4, double arg6, double arg8, SelfVisuals arg10) {
         this.d = arg1;
         this.B = arg2;
         this.H = arg3;
         this.X = arg4;
         this.D = arg6;
         this.p = arg8;
         this.P = CosmeticSubmissionHandler.EAsBoolean(arg2) && arg10 != null;
         this.v = EntityMaterialRenderer.IAsInt();
         this.A = EntityMaterialRenderer.YAsInt();
         this.y = this.P ? EntityMaterialRenderer.qAsDouble(arg10) : 0.0;
         this.W = CosmeticSubmissionHandler.NAsBoolean(arg2) && arg10 != null;
         int i = this.W ? arg10.gAsInt() : 0;
         this.O = i >> 8 & 65535;
         this.l = this.W ? i & 0xFF | (int)Math.round(arg10.V.getValue() * 255.0) << 8 : 0;
         this.Q = this.W ? (int)Math.round(arg10.u.getValue() * 256.0) : 0;
         this.m = arg2 == CosmeticSubmissionHandler.Type_n.RAINBOW && arg10 != null;
         this.h = this.m && arg10.U.pAsBoolean("Horizontal");
         this.x = this.m ? arg10.M.getValue() : 0.0;
         this.K = this.W
            ? mb.RAsDouble() * arg10.X.getValue() % 1.0
            : (this.m && !arg10.U.pAsBoolean("Static") ? mb.RAsDouble() * arg10.Y.getValue() * (arg10.U.pAsBoolean("Upward") ? -1 : 1) % 1.0 : 0.0);
         this.o = this.m
            || this.P
            || this.W
            || arg2 == CosmeticSubmissionHandler.Type_n.MASK
            || arg2 == CosmeticSubmissionHandler.Type_n.SILHOUETTE
            || arg2 == CosmeticSubmissionHandler.Type_n.CHAMS_VISIBLE
            || arg2 == CosmeticSubmissionHandler.Type_n.CHAMS_SURFACE
            || arg2 == CosmeticSubmissionHandler.Type_n.CHAMS_HIDDEN;
         int j = this.m
            ? 0xFF000000 | (int)(arg10.n.getValue() * 255.0) << 16 | (int)(arg10.K.getValue() * 255.0) << 8
            : (this.P ? EntityMaterialRenderer.rAsInt(arg10, 1.0) : (this.W ? arg10.pAsInt() : arg3));
         this.c = bg.pAsInt(j, arg4);
      }

      public class_4588 method_22912(float arg1, float arg2, float arg3) {
         this.T = arg1;
         this.M = arg2;
         if (this.P) {
            this.k++;
         }

         this.d.method_22912(arg1, arg2, arg3);
         return this;
      }

      public class_4588 method_1336(int arg1, int arg2, int arg3, int arg4) {
         return this.method_39415(arg4 << 24 | arg1 << 16 | arg2 << 8 | arg3);
      }

      public class_4588 method_39415(int arg1) {
         int i = this.s;
         if (this.P) {
            i = (int)(this.y * 4096.0);
         } else if (this.W) {
            i = (int)(this.K * 4096.0);
         } else if (this.m) {
            double d0 = this.h ? this.T - this.D : this.M - this.p;
            double d1 = d0 * this.x + this.K;
            i = Math.clamp(Math.round(d1 * 4096.0), -32768, 32767);
         }

         int j = this.k & 3;
         this.d.method_22921(i, this.P ? (j == 2 ? 3 : (j == 3 ? 2 : j)) : (this.W ? this.Q : 0));
         this.d.method_39415(this.o ? this.c : bg.pAsInt(this.B == CosmeticSubmissionHandler.Type_n.ORIGINAL ? arg1 : bg.xAsInt(arg1, this.H, 0.85), this.X));
         return this;
      }

      public class_4588 method_22913(float arg1, float arg2) {
         this.d.method_22913(arg1, arg2);
         return this;
      }

      public class_4588 method_60796(int arg1, int arg2) {
         this.d.method_60796(this.P ? this.v : (this.W ? this.O : arg1), this.P ? this.A : (this.W ? this.l : arg2));
         return this;
      }

      public class_4588 method_22921(int arg1, int arg2) {
         return this;
      }

      public class_4588 method_22914(float arg1, float arg2, float arg3) {
         this.d.method_22914(arg1, arg2, arg3);
         return this;
      }

      public class_4588 method_75298(float arg1) {
         return this;
      }
   }

   private record Type_t(class_2960 texture, CosmeticSubmissionHandler.Type_n material, boolean depthWrite) {
   }
}

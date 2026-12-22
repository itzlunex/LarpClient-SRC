package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class RoundedShapePipeline {
   private static boolean A;
   private static boolean g;
   private static boolean z;
   private static boolean S;
   private static boolean p;
   private static boolean R;
   public static final int F = 2;
   private static final VertexFormat K = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .add("UV1", VertexFormatElement.UV1)
      .build();
   private static final VertexFormat q = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("Color", VertexFormatElement.COLOR)
      .add("UV0", VertexFormatElement.UV0)
      .add("UV2", VertexFormatElement.UV2)
      .add("UV1", VertexFormatElement.UV1)
      .build();
   private static final VertexFormat L = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .add("UV1", VertexFormatElement.UV1)
      .add("UV2", VertexFormatElement.UV2)
      .build();
   private static boolean G;
   private static boolean C;
   private static boolean w;
   public static final float f = 64.0F;
   private static boolean Q;
   private static boolean W;
   private static boolean N;
   private static boolean X;
   private static boolean c;

   private RoundedShapePipeline() {
   }

   public static boolean PAsBoolean(RenderPipeline arg0) {
      return arg0 == RoundedShapePipeline.Type_j.q
         || arg0 == RoundedShapePipeline.Type_j.r
         || arg0 == RoundedShapePipeline.Type_j.G
         || arg0 == RoundedShapePipeline.Type_j.V
         || arg0 == RoundedShapePipeline.Type_j.m
         || arg0 == RoundedShapePipeline.Type_j.O;
   }

   public static RenderPipeline RAsRenderPipeline(RenderPipeline arg0) {
      if (PAsBoolean(arg0) && arg0 != RoundedShapePipeline.Type_j.O) {
         Q = true;
         if (arg0 == RoundedShapePipeline.Type_j.m) {
            return X ? RoundedShapePipeline.Type_j.K : null;
         } else if (!W) {
            return null;
         } else {
            return arg0 == RoundedShapePipeline.Type_j.q
               ? RoundedShapePipeline.Type_j.j
               : (
                  arg0 == RoundedShapePipeline.Type_j.r
                     ? RoundedShapePipeline.Type_j.v
                     : (arg0 == RoundedShapePipeline.Type_j.G ? RoundedShapePipeline.Type_j.N : RoundedShapePipeline.Type_j.S)
               );
         }
      } else {
         return null;
      }
   }

   public static void EAsVoid() {
      if (A && !g && !z) {
         try {
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.q);
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.r);
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.G);
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.V);
            g = true;
            ClientLog.GenericVoidOps("UI", "Smooth GUI/HUD fills, one-pixel rims, focus rings and soft glows ready; native batching and clipping retained");
         } catch (RuntimeException runtimeexception4) {
            z = true;
            ClientLog.lAsVoid("UI", "Rounded shape pipeline unavailable; smooth texture fallback until resource reload", runtimeexception4);
         }
      }

      if (S && g && !p && !R) {
         try {
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.m);
            p = true;
            ClientLog.GenericVoidOps("UI", "Selected-card contour light ready");
         } catch (RuntimeException runtimeexception3) {
            R = true;
            ClientLog.lAsVoid("UI", "Contour light pipeline unavailable; the selected card keeps its accent contour until resource reload", runtimeexception3);
         }
      }

      if (G && g && !C && !w) {
         try {
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.O);
            C = true;
            ClientLog.GenericVoidOps("UI", "Rounded click ripples ready");
         } catch (RuntimeException runtimeexception2) {
            w = true;
            ClientLog.lAsVoid("UI", "Ripple pipeline unavailable; module cards show no click ripple until resource reload", runtimeexception2);
         }
      }

      if (Q && g && !W && !N) {
         try {
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.j);
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.v);
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.N);
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.S);
            W = true;
            ClientLog.GenericVoidOps("UI", "World Menu rounded shapes ready: split and clipped exactly on the panel");
         } catch (RuntimeException runtimeexception1) {
            N = true;
            ClientLog.lAsVoid("UI", "World Menu shape pipeline unavailable; panel shapes keep their four corners until resource reload", runtimeexception1);
         }
      }

      if (Q && W && p && !X && !c) {
         try {
            WorldLabelLayout.DAsVoid(RoundedShapePipeline.Type_j.K);
            X = true;
         } catch (RuntimeException runtimeexception) {
            c = true;
            ClientLog.lAsVoid("UI", "World Menu contour light pipeline unavailable; it keeps its four corners until resource reload", runtimeexception);
         }
      }
   }

   public static void qAsVoid() {
      w = false;
      C = false;
      R = false;
      p = false;
      z = false;
      g = false;
      c = false;
      X = false;
      N = false;
      W = false;
   }

   public static void nAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6) {
      if (!(arg3 <= 0.0F) && !(arg4 <= 0.0F)) {
         float f = Math.clamp(arg5, 0.0F, Math.min(arg3, arg4) * 0.5F);
         if (f == 0.0F && arg1 == (int)arg1 && arg2 == (int)arg2 && arg3 == (int)arg3 && arg4 == (int)arg4) {
            GuiTextureDrawing.EmptyActionMarker(arg0, (int)arg1, (int)arg2, (int)arg3, (int)arg4, arg6);
         } else {
            A = true;
            if (!g) {
               GuiDrawing.RenderKStage(arg0, Math.round(arg1), Math.round(arg2), Math.round(arg3), Math.round(arg4), Math.max(1, Math.round(f)), arg6);
            } else {
               int i = AutoCloseableQg.iAsInt(arg6);
               if (i >>> 24 != 0) {
                  arg0.field_59826
                     .method_70919(
                        new RoundedShapePipeline.Type_n(
                           arg0.method_51448(), arg1, arg2, arg3, arg4, mAsFloat(f, arg3, arg4), i, arg0.field_44659.method_70863()
                        )
                     );
               }
            }
         }
      }
   }

   private static float mAsFloat(float arg0, float arg1, float arg2) {
      return Math.min(Math.max(arg0, Math.max(0.5F, Math.max(arg1, arg2) / 1000.0F)), Math.min(arg1, arg2) * 0.5F);
   }

   public static void tAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6, int arg7) {
      if (!(arg3 <= 0.0F) && !(arg4 <= 0.0F)) {
         if (arg6 == arg7) {
            nAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg6);
         } else {
            float f = Math.clamp(arg5, 0.0F, Math.min(arg3, arg4) * 0.5F);
            if (f == 0.0F && arg1 == (int)arg1 && arg2 == (int)arg2 && arg3 == (int)arg3 && arg4 == (int)arg4) {
               GuiTextureDrawing.mAsVoid(arg0, (int)arg1, (int)arg2, (int)arg3, (int)arg4, arg6, arg7);
            } else {
               f = mAsFloat(f, arg3, arg4);
               A = true;
               if (!g) {
                  GuiDrawing.RenderKStage(
                     arg0, Math.round(arg1), Math.round(arg2), Math.round(arg3), Math.round(arg4), Math.max(1, Math.round(f)), Obf_fb0f88b2.xAsInt(arg6, arg7, 0.5)
                  );
               } else {
                  arg6 = AutoCloseableQg.iAsInt(arg6);
                  arg7 = AutoCloseableQg.iAsInt(arg7);
                  if (arg6 >>> 24 != 0 || arg7 >>> 24 != 0) {
                     arg0.field_59826
                        .method_70919(
                           new RoundedShapePipeline.Type_n(arg0.method_51448(), arg1, arg2, arg3, arg4, f, arg6, arg7, arg0.field_44659.method_70863())
                        );
                  }
               }
            }
         }
      }
   }

   public static void gAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6, int arg7) {
      if (!(arg3 <= 0.0F) && !(arg4 <= 0.0F)) {
         arg0.method_51448().pushMatrix();

         try {
            arg0.method_51448().translate(arg1, arg2 + arg4).rotate(-1.5707964F);
            tAsVoid(arg0, 0.0F, 0.0F, arg4, arg3, arg5, arg6, arg7);
         } finally {
            arg0.method_51448().popMatrix();
         }
      }
   }

   public static void TextStyleHelper(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6, int arg7) {
      if (!(arg3 <= 0.0F) && !(arg4 <= 0.0F)) {
         float f = Math.clamp(arg5, 0.5F, Math.max(0.5F, Math.min(arg3, arg4) * 0.5F));
         A = true;
         if (!g) {
            GuiDrawing.WAsVoid(arg0, Math.round(arg1), Math.round(arg2), Math.round(arg3), Math.round(arg4), Math.max(1, Math.round(f)), arg6);
         } else {
            arg6 = AutoCloseableQg.iAsInt(arg6);
            arg7 = AutoCloseableQg.iAsInt(arg7);
            if (arg6 >>> 24 != 0 || arg7 >>> 24 != 0) {
               arg0.field_59826
                  .method_70919(
                     new RoundedShapePipeline.Type_n(arg0.method_51448(), arg1, arg2, arg3, arg4, f, arg6, arg7, true, arg0.field_44659.method_70863())
                  );
            }
         }
      }
   }

   public static void cAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6) {
      if (!(arg3 <= 0.0F) && !(arg4 <= 0.0F)) {
         float f = Math.clamp(arg5, 0.5F, Math.max(0.5F, Math.min(arg3, arg4) * 0.5F));
         A = true;
         if (!g) {
            GuiDrawing.WAsVoid(arg0, Math.round(arg1), Math.round(arg2), Math.round(arg3), Math.round(arg4), Math.max(1, Math.round(f)), arg6);
         } else {
            arg6 = AutoCloseableQg.iAsInt(arg6);
            if (arg6 >>> 24 != 0) {
               arg0.field_59826
                  .method_70919(
                     new RoundedShapePipeline.Type_n(
                        new Matrix3x2f(arg0.method_51448()),
                        arg1,
                        arg2,
                        arg3,
                        arg4,
                        f,
                        arg6,
                        arg6,
                        true,
                        true,
                        arg0.field_44659.method_70863(),
                        RoundedShapePipeline.Type_n.bounds(arg0.method_51448(), arg1, arg2, arg3, arg4, arg0.field_44659.method_70863())
                     )
                  );
            }
         }
      }
   }

   public static void EmptyActionMarker(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, int arg7, int arg8) {
      if (!(arg3 <= 0.0F) && !(arg4 <= 0.0F) && !(arg6 <= 0.0F)) {
         float f = Math.clamp(arg5, 0.5F, Math.max(0.5F, Math.min(arg3, arg4) * 0.5F));
         A = true;
         if (g) {
            arg7 = AutoCloseableQg.iAsInt(arg7);
            arg8 = AutoCloseableQg.iAsInt(arg8);
            if (arg7 >>> 24 != 0 || arg8 >>> 24 != 0) {
               float f1 = arg6 + 1.0F;
               arg0.field_59826
                  .method_70919(
                     new RoundedShapePipeline.Type_n(
                        new Matrix3x2f(arg0.method_51448()),
                        arg1,
                        arg2,
                        arg3,
                        arg4,
                        f,
                        arg7,
                        arg8,
                        false,
                        false,
                        f1,
                        arg0.field_44659.method_70863(),
                        RoundedShapePipeline.Type_n.bounds(arg0.method_51448(), arg1, arg2, arg3, arg4, f1, arg0.field_44659.method_70863())
                     )
                  );
            }
         }
      }
   }

   public static void tAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, double arg7, int arg9) {
      if (!(arg3 <= 0.0F) && !(arg4 <= 0.0F)) {
         float f = Math.clamp(arg5, 0.5F, Math.max(0.5F, Math.min(arg3, arg4) * 0.5F));
         A = true;
         S = true;
         if (p) {
            arg9 = AutoCloseableQg.iAsInt(arg9);
            if (arg9 >>> 24 != 0) {
               float f1 = Math.max(0.0F, arg6) + 1.0F;
               arg0.field_59826
                  .method_70919(
                     new RoundedShapePipeline.Type_n(
                        new Matrix3x2f(arg0.method_51448()),
                        arg1,
                        arg2,
                        arg3,
                        arg4,
                        f,
                        arg9,
                        arg9,
                        false,
                        false,
                        f1,
                        (float)(arg7 - Math.floor(arg7)),
                        arg0.field_44659.method_70863(),
                        RoundedShapePipeline.Type_n.bounds(arg0.method_51448(), arg1, arg2, arg3, arg4, f1, arg0.field_44659.method_70863())
                     )
                  );
            }
         }
      }
   }

   public static void pAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8, int arg9) {
      if (!(arg3 <= 0.0F) && !(arg4 <= 0.0F) && !(arg8 <= 0.0F)) {
         float f = mAsFloat(Math.clamp(arg5, 0.0F, Math.min(arg3, arg4) * 0.5F), arg3, arg4);
         A = true;
         G = true;
         if (C) {
            arg9 = AutoCloseableQg.iAsInt(arg9);
            if (arg9 >>> 24 != 0) {
               arg0.field_59826
                  .method_70919(
                     new RoundedShapePipeline.Type_d(
                        new Matrix3x2f(arg0.method_51448()),
                        arg1,
                        arg2,
                        arg3,
                        arg4,
                        f,
                        (arg6 - arg1 - arg3 / 2.0F) / f,
                        (arg7 - arg2 - arg4 / 2.0F) / f,
                        arg8 / f,
                        arg9,
                        arg0.field_44659.method_70863(),
                        RoundedShapePipeline.Type_n.bounds(arg0.method_51448(), arg1, arg2, arg3, arg4, arg0.field_44659.method_70863())
                     )
                  );
            }
         }
      }
   }

   public record Type_d(
      Matrix3x2fc pose,
      float x,
      float y,
      float width,
      float height,
      float radius,
      float circleX,
      float circleY,
      float circle,
      int color,
      class_8030 scissorArea,
      class_8030 bounds
   ) implements class_11244 {
      public RenderPipeline comp_4055() {
         return RoundedShapePipeline.Type_j.O;
      }

      public class_11231 comp_4056() {
         return class_11231.method_70899();
      }

      public void method_70917(class_4588 arg1) {
         float f = 1.0F;
         float f1 = (this.width * 0.5F + f) / this.radius;
         float f2 = (this.height * 0.5F + f) / this.radius;
         this.vertex(arg1, this.x - f, this.y - f, -f1, -f2);
         this.vertex(arg1, this.x - f, this.y + this.height + f, -f1, f2);
         this.vertex(arg1, this.x + this.width + f, this.y + this.height + f, f1, f2);
         this.vertex(arg1, this.x + this.width + f, this.y - f, f1, -f2);
      }

      private void vertex(class_4588 arg1, float arg2, float arg3, float arg4, float arg5) {
         arg1.method_22912(
               this.pose.m00() * arg2 + this.pose.m10() * arg3 + this.pose.m20(),
               this.pose.m01() * arg2 + this.pose.m11() * arg3 + this.pose.m21(),
               1.0F / this.radius
            )
            .method_22913(arg4, arg5)
            .method_39415(this.color)
            .method_60796(fixed(this.circleX), fixed(this.circleY))
            .method_22921(fixed(this.circle), 0);
      }

      private static int fixed(float arg0) {
         return Math.clamp((long)Math.round(arg0 * 64.0F), -32768, 32767);
      }

      public class_8030 comp_4069() {
         return this.scissorArea;
      }

      public class_8030 comp_4274() {
         return this.bounds;
      }
   }

   private static final class Type_j {
      static final RenderPipeline q = iAsRenderPipeline(0, false);
      static final RenderPipeline r = iAsRenderPipeline(1, false);
      static final RenderPipeline G = iAsRenderPipeline(2, false);
      static final RenderPipeline V = iAsRenderPipeline(-1, false);
      static final RenderPipeline m = fAsRenderPipeline(false);
      static final RenderPipeline O = RenderPipeline.builder(new Snippet[]{class_10799.field_56863})
         .withLocation(class_2960.method_60655("lunexsolutions", "gui_rounded_ripple"))
         .withVertexShader(class_2960.method_60655("lunexsolutions", "gui/rounded"))
         .withFragmentShader(class_2960.method_60655("lunexsolutions", "gui/rounded"))
         .withVertexFormat(RoundedShapePipeline.L, class_5596.field_27382)
         .withShaderDefine("LUNEX_UI_RIPPLE")
         .build();
      static final RenderPipeline j = iAsRenderPipeline(0, true);
      static final RenderPipeline v = iAsRenderPipeline(1, true);
      static final RenderPipeline N = iAsRenderPipeline(2, true);
      static final RenderPipeline S = iAsRenderPipeline(-1, true);
      static final RenderPipeline K = fAsRenderPipeline(true);

      private static RenderPipeline fAsRenderPipeline(boolean arg0) {
         Builder builder = RenderPipeline.builder(new Snippet[]{class_10799.field_56863})
            .withLocation(class_2960.method_60655("lunexsolutions", arg0 ? "gui_rounded_sweep_sized" : "gui_rounded_sweep"))
            .withVertexShader(class_2960.method_60655("lunexsolutions", "gui/rounded"))
            .withFragmentShader(class_2960.method_60655("lunexsolutions", "gui/rounded"))
            .withVertexFormat(arg0 ? RoundedShapePipeline.q : class_290.field_20888, class_5596.field_27382)
            .withShaderDefine("LUNEX_UI_SWEEP");
         if (arg0) {
            builder.withShaderDefine("LUNEX_UI_SIZED");
         }

         return builder.build();
      }

      private static RenderPipeline iAsRenderPipeline(int arg0, boolean arg1) {
         String s = arg0 < 0 ? "gui_rounded_glow" : (arg0 == 0 ? "gui_rounded" : (arg0 == 1 ? "gui_rounded_rim" : "gui_rounded_ring"));
         Builder builder = RenderPipeline.builder(new Snippet[]{class_10799.field_56863})
            .withLocation(class_2960.method_60655("lunexsolutions", arg1 ? s + "_sized" : s))
            .withVertexShader(class_2960.method_60655("lunexsolutions", "gui/rounded"))
            .withFragmentShader(class_2960.method_60655("lunexsolutions", "gui/rounded"))
            .withVertexFormat(arg1 ? RoundedShapePipeline.K : class_290.field_1575, class_5596.field_27382);
         if (arg0 < 0) {
            builder.withShaderDefine("LUNEX_UI_GLOW");
         }

         if (arg0 > 0) {
            builder.withShaderDefine("LUNEX_UI_RIM");
         }

         if (arg0 > 1) {
            builder.withShaderDefine("LUNEX_UI_RIM_WIDTH", arg0);
         }

         if (arg1) {
            builder.withShaderDefine("LUNEX_UI_SIZED");
         }

         return builder.build();
      }
   }

   public record Type_n(
      Matrix3x2fc pose,
      float x,
      float y,
      float width,
      float height,
      float radius,
      int color,
      int bottomColor,
      boolean rim,
      boolean ring,
      float padding,
      float sweep,
      class_8030 scissorArea,
      class_8030 bounds
   ) implements class_11244 {
      public Type_n(
         Matrix3x2fc arg1,
         float arg2,
         float arg3,
         float arg4,
         float arg5,
         float arg6,
         int arg7,
         int arg8,
         boolean arg9,
         boolean arg10,
         float arg11,
         class_8030 arg12,
         class_8030 arg13
      ) {
         this(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, -1.0F, arg12, arg13);
      }

      public Type_n(
         Matrix3x2fc arg1,
         float arg2,
         float arg3,
         float arg4,
         float arg5,
         float arg6,
         int arg7,
         int arg8,
         boolean arg9,
         boolean arg10,
         class_8030 arg11,
         class_8030 arg12
      ) {
         this(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, 1.0F, arg11, arg12);
      }

      public Type_n(Matrix3x2fc arg1, float arg2, float arg3, float arg4, float arg5, float arg6, int arg7, class_8030 arg8) {
         this(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg7, arg8);
      }

      public Type_n(Matrix3x2fc arg1, float arg2, float arg3, float arg4, float arg5, float arg6, int arg7, int arg8, class_8030 arg9) {
         this(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, false, arg9);
      }

      public Type_n(Matrix3x2fc arg1, float arg2, float arg3, float arg4, float arg5, float arg6, int arg7, int arg8, boolean arg9, class_8030 arg10) {
         this(new Matrix3x2f(arg1), arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, false, arg10, bounds(arg1, arg2, arg3, arg4, arg5, arg10));
      }

      static class_8030 bounds(Matrix3x2fc arg0, float arg1, float arg2, float arg3, float arg4, class_8030 arg5) {
         return bounds(arg0, arg1, arg2, arg3, arg4, 1.0F, arg5);
      }

      static class_8030 bounds(Matrix3x2fc arg0, float arg1, float arg2, float arg3, float arg4, float arg5, class_8030 arg6) {
         int i = (int)Math.floor(arg1 - arg5);
         int j = (int)Math.floor(arg2 - arg5);
         int k = (int)Math.ceil(arg1 + arg3 + arg5);
         int l = (int)Math.ceil(arg2 + arg4 + arg5);
         class_8030 class_8030 = new class_8030(i, j, k - i, l - j).method_71523(arg0);
         return arg6 == null ? class_8030 : arg6.method_49701(class_8030);
      }

      public boolean glow() {
         return this.padding > 1.0F;
      }

      public boolean contourLight() {
         return this.sweep >= 0.0F;
      }

      public RenderPipeline comp_4055() {
         return this.contourLight()
            ? RoundedShapePipeline.Type_j.m
            : (
               this.glow()
                  ? RoundedShapePipeline.Type_j.V
                  : (this.ring ? RoundedShapePipeline.Type_j.G : (this.rim ? RoundedShapePipeline.Type_j.r : RoundedShapePipeline.Type_j.q))
            );
      }

      public class_11231 comp_4056() {
         return class_11231.method_70899();
      }

      public void method_70917(class_4588 arg1) {
         float f = this.padding;
         float f1 = (this.width * 0.5F + f) / this.radius;
         float f2 = (this.height * 0.5F + f) / this.radius;
         this.vertex(arg1, this.x - f, this.y - f, -f1, -f2, this.color);
         this.vertex(arg1, this.x - f, this.y + this.height + f, -f1, f2, this.bottomColor);
         this.vertex(arg1, this.x + this.width + f, this.y + this.height + f, f1, f2, this.bottomColor);
         this.vertex(arg1, this.x + this.width + f, this.y - f, f1, -f2, this.color);
      }

      private void vertex(class_4588 arg1, float arg2, float arg3, float arg4, float arg5, int arg6) {
         class_4588 class_4588 = arg1.method_22912(
               this.pose.m00() * arg2 + this.pose.m10() * arg3 + this.pose.m20(),
               this.pose.m01() * arg2 + this.pose.m11() * arg3 + this.pose.m21(),
               this.padding / this.radius
            )
            .method_22913(arg4, arg5)
            .method_39415(arg6);
         if (this.contourLight()) {
            class_4588.method_22921(Math.round(this.sweep * 32768.0F) & 32767, this.glow() ? 1 : 0);
         }
      }

      public class_8030 comp_4069() {
         return this.scissorArea;
      }

      public class_8030 comp_4274() {
         return this.bounds;
      }
   }
}

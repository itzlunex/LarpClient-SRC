package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import net.minecraft.class_1041;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_276;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_6367;
import net.minecraft.class_8030;

public final class ColoredGeometryPipeline {
   private static final VertexFormat Q = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .add("UV1", VertexFormatElement.UV1)
      .add("UV2", VertexFormatElement.UV2)
      .build();
   private static final RenderPipeline b = RenderPipeline.builder(new Snippet[]{class_10799.field_56863})
      .withLocation(class_2960.method_60655("lunexsolutions", "gui_exit_snapshot"))
      .withVertexShader(class_2960.method_60655("lunexsolutions", "gui/snapshot"))
      .withFragmentShader(class_2960.method_60655("lunexsolutions", "gui/snapshot"))
      .withSampler("Sampler0")
      .withVertexFormat(Q, class_5596.field_27382)
      .build();
   static final double M = 2.0;
   static final double o = 1.6;
   private static class_6367 c;
   private static boolean U;
   private static int A = -1;
   private final String h;
   private final long v;
   private final double j;
   private final List<ColoredGeometryPipeline.Type_i> V;
   private final List<ColoredGeometryPipeline.Type_c> t = new ArrayList<>();
   private boolean d;

   private ColoredGeometryPipeline(String arg1, List<ColoredGeometryPipeline.Type_i> arg2, int arg3) {
      this.h = arg1;
      this.V = List.copyOf(arg2);
      this.v = System.nanoTime();
      this.j = arg3 * (arg1.equals("CRT") ? 1.6 : 2.0) * 1000000.0;
      Random random = new Random(this.v);

      for (int i = 0; i < arg2.size(); i++) {
         this.AAsVoid(i, arg2.get(i), random);
      }
   }

   static ColoredGeometryPipeline YAsQ1(String arg0, List<ColoredGeometryPipeline.Type_i> arg1, int arg2) {
      if (!arg1.isEmpty() && mAsBoolean()) {
         ClientLog.GenericVoidOps("GUI", "{} close effect over {} window(s), {} Ms", arg0, arg1.size(), Math.round(arg2 * (arg0.equals("CRT") ? 1.6 : 2.0)));
         return new ColoredGeometryPipeline(arg0, arg1, arg2);
      } else {
         return null;
      }
   }

   private static boolean mAsBoolean() {
      if (A != BloomQuality.J) {
         IAsVoid();
         A = BloomQuality.J;
         U = false;
      }

      if (U) {
         return false;
      } else {
         try {
            class_276 class_276 = class_310.method_1551().method_1522();
            if (c == null || c.field_1482 != class_276.field_1482 || c.field_1481 != class_276.field_1481) {
               IAsVoid();
               WorldLabelLayout.DAsVoid(b);
               c = new class_6367("lunex ClickGUI exit", class_276.field_1482, class_276.field_1481, false);
            }

            BloomQuality.ZAsVoid(c);
            return true;
         } catch (RuntimeException runtimeexception) {
            U = true;
            IAsVoid();
            ClientLog.lAsVoid("GUI", "Close effect unavailable; ClickGUI plays its reverse motion until resource reload", runtimeexception);
            return false;
         }
      }
   }

   double BowChargeMath() {
      return Math.clamp((System.nanoTime() - this.v) / this.j, 0.0, 1.0);
   }

   boolean fAsBoolean() {
      return this.BowChargeMath() >= 1.0;
   }

   public static void IAsVoid() {
      if (c != null) {
         c.method_1238();
         c = null;
      }
   }

   void kAsVoid(class_332 arg1) {
      if (c != null) {
         double d0 = this.BowChargeMath();
         class_1041 class_1041 = class_310.method_1551().method_22683();
         float f = class_1041.method_4495();
         float f1 = c.field_1482;
         float f2 = c.field_1481;
         class_11231 class_11231 = net.minecraft.class_11231.method_70900(c.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
         ArrayList arraylist = new ArrayList();
         float f3 = 3.4028235E38F;
         float f4 = 3.4028235E38F;
         float f5 = -3.4028235E38F;
         float f6 = -3.4028235E38F;

         for (ColoredGeometryPipeline.Type_c coloredgeometrypipeline$type_c : this.t) {
            float[] afloat = coloredgeometrypipeline$type_c.atAsFloatArray(this, d0);
            if (afloat != null) {
               ColoredGeometryPipeline.Type_i coloredgeometrypipeline$type_i = this.V.get(coloredgeometrypipeline$type_c.window);
               float f7 = coloredgeometrypipeline$type_i.x + coloredgeometrypipeline$type_i.width / 2.0F;
               float f8 = coloredgeometrypipeline$type_i.y + coloredgeometrypipeline$type_i.height / 2.0F;
               ColoredGeometryPipeline.Type_r coloredgeometrypipeline$type_r = new ColoredGeometryPipeline.Type_r(
                  new float[16], afloat[8], coloredgeometrypipeline$type_i
               );

               for (int i = 0; i < 4; i++) {
                  coloredgeometrypipeline$type_r.data[i * 4] = afloat[i * 2];
                  coloredgeometrypipeline$type_r.data[i * 4 + 1] = afloat[i * 2 + 1];
                  coloredgeometrypipeline$type_r.data[i * 4 + 2] = coloredgeometrypipeline$type_c.Atmosphere[i] - f7;
                  coloredgeometrypipeline$type_r.data[i * 4 + 3] = coloredgeometrypipeline$type_c.ys[i] - f8;
                  f3 = Math.min(f3, afloat[i * 2]);
                  f4 = Math.min(f4, afloat[i * 2 + 1]);
                  f5 = Math.max(f5, afloat[i * 2]);
                  f6 = Math.max(f6, afloat[i * 2 + 1]);
               }

               arraylist.add(coloredgeometrypipeline$type_r);
            }
         }

         if (!this.d) {
            this.d = true;
            ClientLog.XVoidOps(
               "GUI", "{} close effect drawing {} of {} pieces AtEStateHelper {}", this.h, arraylist.size(), this.t.size(), String.format(Locale.ROOT, "%.2f", d0)
            );
         }

         if (!arraylist.isEmpty()) {
            int j = (int)Math.floor(f3);
            int k = (int)Math.floor(f4);
            class_8030 class_8030 = new class_8030(j, k, (int)Math.ceil(f5) - j + 1, (int)Math.ceil(f6) - k + 1);
            arg1.field_59826.method_70919(new ColoredGeometryPipeline.Type_u(class_11231, List.copyOf(arraylist), f, f1, f2, class_8030));
         }

         if (this.h.equals("CRT")) {
            this.xAsVoid(arg1, d0);
         }
      }
   }

   private void xAsVoid(class_332 arg1, double arg2) {
      double d0 = Math.min(1.0, arg2 / 0.55);
      double PDoubleOps = 0.9 * d0 * (1.0 - nAsDouble(0.85, 1.0, arg2));
      if (!(PDoubleOps < 0.01)) {
         for (ColoredGeometryPipeline.Type_i coloredgeometrypipeline$type_i : this.V) {
            float[] afloat = fAsFloatArray(arg2);
            float f = coloredgeometrypipeline$type_i.x + coloredgeometrypipeline$type_i.width / 2.0F;
            float f1 = coloredgeometrypipeline$type_i.y + coloredgeometrypipeline$type_i.height / 2.0F;
            float f2 = coloredgeometrypipeline$type_i.width * afloat[0];
            float f3 = Math.max(1.0F, coloredgeometrypipeline$type_i.height * afloat[1]);
            RoundedShapePipeline.nAsVoid(
               arg1, f - f2 / 2.0F, f1 - f3 / 2.0F, f2, f3, Math.min(coloredgeometrypipeline$type_i.radius, Math.min(f2, f3) / 2.0F), Obf_fb0f88b2.Obf_fb0f88b2(-1, PDoubleOps)
            );
         }
      }
   }

   private static float[] fAsFloatArray(double arg0) {
      double d0 = Math.min(1.0, arg0 / 0.55);
      float f = (float)(1.0 - W2.Type_e.CUBIC_IN.zAsDouble(d0) * 0.99);
      float f1 = arg0 < 0.55 ? 1.0F : (float)Math.max(0.003, 1.0 - W2.Type_e.CUBIC_IN.zAsDouble((arg0 - 0.55) / 0.45));
      return new float[]{f1, f};
   }

   private static double nAsDouble(double arg0, double arg2, double arg4) {
      double d0 = Math.clamp((arg4 - arg0) / (arg2 - arg0), 0.0, 1.0);
      return d0 * d0 * (3.0 - 2.0 * d0);
   }

   private void AAsVoid(int arg1, ColoredGeometryPipeline.Type_i arg2, Random arg3) {
      String s = this.h;
      switch (s) {
         case "Shatter":
            this.cAsVoid(arg1, arg2, arg3);
            break;
         case "Slice":
            byte AuraEffectDispatcher = 7;

            for (int i1 = 0; i1 < AuraEffectDispatcher; i1++) {
               float f6 = arg2.y + arg2.height * i1 / AuraEffectDispatcher;
               float f7 = arg2.y + arg2.height * (i1 + 1) / AuraEffectDispatcher;
               this.t
                  .add(
                     new ColoredGeometryPipeline.Type_c(
                        arg1,
                        new float[]{arg2.x, arg2.x, arg2.x + arg2.width, arg2.x + arg2.width},
                        new float[]{f6, f7, f7, f6},
                        i1 % 2 == 0 ? -1.0F : 1.0F,
                        i1 - (AuraEffectDispatcher - 1) / 2.0F,
                        0.0F,
                        0.06F * i1,
                        arg3.nextFloat()
                     )
                  );
            }
            break;
         case "Crumble":
         case "Implode":
            float f = Math.max(18.0F, Math.min(arg2.width, arg2.height) / (this.h.equals("Crumble") ? 9 : 6));
            int i = Math.max(2, Math.round(arg2.width / f));
            int j = Math.max(2, Math.round(arg2.height / f));

            for (int k = 0; k < j; k++) {
               for (int l = 0; l < i; l++) {
                  float f1 = arg2.x + arg2.width * l / i;
                  float f2 = arg2.x + arg2.width * (l + 1) / i;
                  float f3 = arg2.y + arg2.height * k / j;
                  float f4 = arg2.y + arg2.height * (k + 1) / j;
                  float f5 = this.h.equals("Crumble") ? 0.42F * (1.0F - (k + 0.5F) / j) + 0.12F * arg3.nextFloat() : 0.22F * arg3.nextFloat();
                  this.t
                     .add(
                        new ColoredGeometryPipeline.Type_c(
                           arg1,
                           new float[]{f1, f1, f2, f2},
                           new float[]{f3, f4, f4, f3},
                           arg3.nextFloat() - 0.5F,
                           arg3.nextFloat() - 0.5F,
                           arg3.nextFloat() * 2.0F - 1.0F,
                           f5,
                           arg3.nextFloat()
                        )
                     );
               }
            }
            break;
         default:
            this.t
               .add(
                  new ColoredGeometryPipeline.Type_c(
                     arg1,
                     new float[]{arg2.x, arg2.x, arg2.x + arg2.width, arg2.x + arg2.width},
                     new float[]{arg2.y, arg2.y + arg2.height, arg2.y + arg2.height, arg2.y},
                     0.0F,
                     0.0F,
                     0.0F,
                     0.0F,
                     0.0F
                  )
               );
      }
   }

   private void cAsVoid(int arg1, ColoredGeometryPipeline.Type_i arg2, Random arg3) {
      int i = Math.clamp((long)Math.round(5.0F * arg2.width / Math.max(1.0F, arg2.height)), 3, 9);
      byte AuraEffectDispatcher = 5;
      float[][] afloat = new float[AuraEffectDispatcher + 1][i + 1];
      float[][] afloat1 = new float[AuraEffectDispatcher + 1][i + 1];
      float f = arg2.width / i;
      float f1 = arg2.height / AuraEffectDispatcher;

      for (int j = 0; j <= AuraEffectDispatcher; j++) {
         for (int k = 0; k <= i; k++) {
            int l = j > 0 && j < AuraEffectDispatcher && k > 0 && k < i ? 1 : 0;
            afloat[j][k] = arg2.x + k * f + (l != 0 ? (arg3.nextFloat() - 0.5F) * 0.64F * f : 0.0F);
            afloat1[j][k] = arg2.y + j * f1 + (l != 0 ? (arg3.nextFloat() - 0.5F) * 0.64F * f1 : 0.0F);
         }
      }

      float f7 = arg2.x + arg2.width * (0.4F + 0.2F * arg3.nextFloat());
      float f8 = arg2.y + arg2.height * (0.4F + 0.2F * arg3.nextFloat());
      float f9 = (float)Math.hypot(arg2.width, arg2.height) / 2.0F;

      for (int i1 = 0; i1 < AuraEffectDispatcher; i1++) {
         for (int j1 = 0; j1 < i; j1++) {
            float[][] afloat2 = new float[][]{
               {afloat[i1][j1], afloat1[i1][j1]},
               {afloat[i1 + 1][j1], afloat1[i1 + 1][j1]},
               {afloat[i1 + 1][j1 + 1], afloat1[i1 + 1][j1 + 1]},
               {afloat[i1][j1 + 1], afloat1[i1][j1 + 1]}
            };
            int[][] aint = arg3.nextBoolean() ? new int[][]{{0, 1, 2}, {0, 2, 3}} : new int[][]{{0, 1, 3}, {1, 2, 3}};

            for (int[] aint1 : aint) {
               float[] afloat3 = new float[]{afloat2[aint1[0]][0], afloat2[aint1[1]][0], afloat2[aint1[2]][0], afloat2[aint1[2]][0]};
               float[] afloat4 = new float[]{afloat2[aint1[0]][1], afloat2[aint1[1]][1], afloat2[aint1[2]][1], afloat2[aint1[2]][1]};
               float f2 = (afloat3[0] + afloat3[1] + afloat3[2]) / 3.0F;
               float f3 = (afloat4[0] + afloat4[1] + afloat4[2]) / 3.0F;
               float f4 = f2 - f7;
               float f5 = f3 - f8;
               float f6 = (float)Math.hypot(f4, f5);
               if (f6 < 0.001F) {
                  f4 = arg3.nextFloat() - 0.5F;
                  f5 = -0.5F;
                  f6 = (float)Math.hypot(f4, f5);
               }

               this.t
                  .add(
                     new ColoredGeometryPipeline.Type_c(
                        arg1, afloat3, afloat4, f4 / f6, f5 / f6, arg3.nextFloat() * 2.0F - 1.0F, 0.18F * Math.min(1.0F, f6 / f9), arg3.nextFloat()
                     )
                  );
            }
         }
      }
   }

   private record Type_c(int window, float[] Atmosphere, float[] ys, float dirX, float dirY, float spin, float delay, float speed) {
      float[] atAsFloatArray(ColoredGeometryPipeline arg1, double arg2) {
         double d0 = Math.clamp((arg2 - this.delay) / Math.max(0.001, (double)(1.0F - this.delay)), 0.0, 1.0);
         ColoredGeometryPipeline.Type_i coloredgeometrypipeline$type_i = arg1.V.get(this.window);
         float f = 0.0F;
         float f1 = 0.0F;
         int i = this.Atmosphere[2] == this.Atmosphere[3] && this.ys[2] == this.ys[3] ? 3 : 4;

         for (int j = 0; j < i; j++) {
            f += this.Atmosphere[j] / i;
            f1 += this.ys[j] / i;
         }

         float f16 = 0.0F;
         float f2 = 0.0F;
         float f3 = 0.0F;
         float f4 = 1.0F;
         double PDoubleOps = 1.0;
         float f5 = Math.max(coloredgeometrypipeline$type_i.width, coloredgeometrypipeline$type_i.height);
         String arg33 = arg1.h;
         switch (arg33) {
            case "Shatter":
               float f6 = (float)(W2.Type_e.CUBIC_OUT.zAsDouble(d0) * (0.35 + 0.45 * this.speed) * f5 * 0.9);
               f16 = this.dirX * f6;
               f2 = this.dirY * f6 + (float)(d0 * d0 * coloredgeometrypipeline$type_i.height * 0.9);
               f3 = (float)(this.spin * 2.4 * d0);
               f4 = (float)(1.0 - 0.25 * d0);
               PDoubleOps = 1.0 - ColoredGeometryPipeline.nAsDouble(0.55, 1.0, d0);
               break;
            case "Crumble":
               double d2 = d0 * d0;
               f16 = (float)(this.dirX * 1.2 * (this.Atmosphere[3] - this.Atmosphere[0]) * d0);
               f2 = (float)(d2 * (coloredgeometrypipeline$type_i.height * 0.9 + 60.0));
               f3 = (float)(this.spin * 1.4 * d0);
               PDoubleOps = 1.0 - ColoredGeometryPipeline.nAsDouble(0.6, 1.0, d0);
               break;
            case "Slice":
               f16 = (float)(this.dirX * W2.Type_e.CUBIC_IN.zAsDouble(d0) * coloredgeometrypipeline$type_i.width * 0.75);
               f2 = (float)(this.dirY * 4.0F * d0);
               PDoubleOps = 1.0 - ColoredGeometryPipeline.nAsDouble(0.35, 1.0, d0);
               break;
            case "Implode":
               double d3 = W2.Type_e.CUBIC_IN.zAsDouble(d0);
               float f8 = coloredgeometrypipeline$type_i.x + coloredgeometrypipeline$type_i.width / 2.0F;
               float f9 = coloredgeometrypipeline$type_i.y + coloredgeometrypipeline$type_i.height / 2.0F;
               double VoidPredicate3 = d3 * 1.6;
               float f10 = (float)((f - f8) * (1.0 - d3));
               float f11 = (float)((f1 - f9) * (1.0 - d3));
               float f12 = (float)(f10 * Math.cos(VoidPredicate3) - f11 * Math.sin(VoidPredicate3));
               float f13 = (float)(f10 * Math.sin(VoidPredicate3) + f11 * Math.cos(VoidPredicate3));
               f16 = f8 + f12 - f;
               f2 = f9 + f13 - f1;
               f3 = (float)(VoidPredicate3 + this.spin * 0.6 * d3);
               f4 = (float)(1.0 - d3);
               PDoubleOps = 1.0 - ColoredGeometryPipeline.nAsDouble(0.5, 1.0, d0);
               break;
            default:
               float[] afloat = ColoredGeometryPipeline.fAsFloatArray(arg2);
               float f14 = coloredgeometrypipeline$type_i.x + coloredgeometrypipeline$type_i.width / 2.0F;
               float f15 = coloredgeometrypipeline$type_i.y + coloredgeometrypipeline$type_i.height / 2.0F;
               float[] afloat1 = new float[9];

               for (int k = 0; k < 4; k++) {
                  afloat1[k * 2] = f14 + (this.Atmosphere[k] - f14) * afloat[0];
                  afloat1[k * 2 + 1] = f15 + (this.ys[k] - f15) * afloat[1];
               }

               afloat1[8] = (float)(1.0 - ColoredGeometryPipeline.nAsDouble(0.85, 1.0, arg2));
               return afloat1[8] <= 0.002F ? null : afloat1;
         }

         if (!(PDoubleOps <= 0.002) && !(f4 <= 0.002F)) {
            float f17 = (float)Math.cos(f3);
            float f18 = (float)Math.sin(f3);
            float[] afloat2 = new float[9];

            for (int l = 0; l < 4; l++) {
               float f7 = (this.Atmosphere[l] - f) * f4;
               float f19 = (this.ys[l] - f1) * f4;
               afloat2[l * 2] = f + f16 + f7 * f17 - f19 * f18;
               afloat2[l * 2 + 1] = f1 + f2 + f7 * f18 + f19 * f17;
            }

            afloat2[8] = (float)PDoubleOps;
            return afloat2;
         } else {
            return null;
         }
      }
   }

   record Type_i(float x, float y, float width, float height, float radius) {
   }

   private record Type_r(float[] data, float alpha, ColoredGeometryPipeline.Type_i window) {
   }

   private record Type_u(
      class_11231 textureSetup, List<ColoredGeometryPipeline.Type_r> quads, float guiScale, float textureWidth, float textureHeight, class_8030 bounds
   ) implements class_11244 {
      public RenderPipeline comp_4055() {
         return ColoredGeometryPipeline.b;
      }

      public class_8030 comp_4069() {
         return null;
      }

      public void method_70917(class_4588 arg1) {
         for (ColoredGeometryPipeline.Type_r coloredgeometrypipeline$type_r : this.quads) {
            ColoredGeometryPipeline.Type_i coloredgeometrypipeline$type_i = coloredgeometrypipeline$type_r.window;
            float f = coloredgeometrypipeline$type_i.x() + coloredgeometrypipeline$type_i.width() / 2.0F;
            float f1 = coloredgeometrypipeline$type_i.y() + coloredgeometrypipeline$type_i.height() / 2.0F;
            int i = Math.clamp((long)Math.round(coloredgeometrypipeline$type_r.alpha * 255.0F), 0, 255) << 24 | 16777215;

            for (int j = 0; j < 4; j++) {
               float f2 = coloredgeometrypipeline$type_r.data[j * 4 + 2];
               float f3 = coloredgeometrypipeline$type_r.data[j * 4 + 3];
               float f4 = (f + f2) * this.guiScale / this.textureWidth;
               float f5 = 1.0F - (f1 + f3) * this.guiScale / this.textureHeight;
               arg1.method_22912(
                     coloredgeometrypipeline$type_r.data[j * 4], coloredgeometrypipeline$type_r.data[j * 4 + 1], coloredgeometrypipeline$type_i.radius()
                  )
                  .method_22913(f4, f5)
                  .method_39415(i)
                  .method_60796(fixed(f2), fixed(f3))
                  .method_22921(fixed(coloredgeometrypipeline$type_i.width() / 2.0F), fixed(coloredgeometrypipeline$type_i.height() / 2.0F));
            }
         }
      }

      private static int fixed(float arg0) {
         return Math.clamp((long)Math.round(arg0 * 16.0F), -32768, 32767);
      }

      public class_11231 comp_4056() {
         return this.textureSetup;
      }

      public class_8030 comp_4274() {
         return this.bounds;
      }
   }
}

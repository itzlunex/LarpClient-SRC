package com.larpclient;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import net.minecraft.class_10799;
import net.minecraft.class_11767;
import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_8030;
import net.minecraft.class_11767.class_12238;
import net.minecraft.class_327.class_11464;
import net.minecraft.class_327.class_11465;
import net.minecraft.class_327.class_6415;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

public final class WorldTextRenderer implements AutoCloseable, class_11464 {
   private static final double j = 0.55;
   private static final int V = 15728880;
   private static final int C = 256;
   private static final Comparator<WorldTextRenderer.Type_k> B = Comparator.<WorldTextRenderer.Type_k>comparingDouble(arg0 -> arg0.K).reversed();
   private final WorldTextRenderer.Type_k[] x = new WorldTextRenderer.Type_k[256];
   private final WorldTextRenderer.Type_k[] c = new WorldTextRenderer.Type_k[256];
   private int R;
   private static final double m = 0.01890625;
   private final LinkedHashMap<String, WorldTextRenderer.Type_o> W = new LinkedHashMap<>(64, 0.75F, true);
   private final Matrix4f X = new Matrix4f();
   private final Matrix4f t = new Matrix4f();
   private WorldTextRenderer.Type_c K;
   private int p;
   private int v;
   private float H;
   private boolean d;
   private final Quaternionf z = new Quaternionf();
   private final Vector3f A = new Vector3f();
   private final TransformingVertexConsumer U = new TransformingVertexConsumer();
   private final WorldTextParticle[] n = new WorldTextParticle[96];
   private final double[] f = new double[96];
   private final RenderPipeline[][] P = new RenderPipeline[3][2];
   private EffectDrawBuffers L;
   private class_327 a;
   private int s = -1;
   private int T = -1;
   private int e;
   private boolean i;
   private int l;

   public void TAsVoid(WorldTextEngine arg1, class_12075 arg2) {
      this.l = this.GAsInt(arg1, arg2);
   }

   public void nAsVoid(List<WorldTextRenderer.Type_d> arg1, class_12075 arg2) {
      this.AAsVoid();
      if (!this.i || this.T != BloomQuality.J) {
         try {
            this.UAsVoid();
            this.vAsVoid(arg1, arg2);
         } catch (RuntimeException runtimeexception) {
            this.ZAsVoid(runtimeexception);
         }
      }
   }

   private void vAsVoid(List<WorldTextRenderer.Type_d> arg1, class_12075 arg2) {
      for (WorldTextRenderer.Type_d worldtextrenderer$type_d : arg1) {
         if (this.R == 256) {
            break;
         }

         if (worldtextrenderer$type_d != null
            && worldtextrenderer$type_d.text() != null
            && !worldtextrenderer$type_d.text().isBlank()
            && Double.isFinite(worldtextrenderer$type_d.x())
            && Double.isFinite(worldtextrenderer$type_d.y())
            && Double.isFinite(worldtextrenderer$type_d.z())
            && Double.isFinite(worldtextrenderer$type_d.scale())
            && !(worldtextrenderer$type_d.scale() <= 0.0)
            && worldtextrenderer$type_d.color() >>> 24 != 0
            && (
               !worldtextrenderer$type_d.worldAligned()
                  || Float.isFinite(worldtextrenderer$type_d.qx())
                     && Float.isFinite(worldtextrenderer$type_d.qy())
                     && Float.isFinite(worldtextrenderer$type_d.qz())
                     && Float.isFinite(worldtextrenderer$type_d.qw())
                     && !(
                        worldtextrenderer$type_d.qx() * worldtextrenderer$type_d.qx()
                              + worldtextrenderer$type_d.qy() * worldtextrenderer$type_d.qy()
                              + worldtextrenderer$type_d.qz() * worldtextrenderer$type_d.qz()
                              + worldtextrenderer$type_d.qw() * worldtextrenderer$type_d.qw()
                           < 1.0E-4F
                     )
            )) {
            WorldTextRenderer.Type_o worldtextrenderer$type_o = this.LAsR9_Type_o(worldtextrenderer$type_d.text());
            WorldTextRenderer.Type_k worldtextrenderer$type_k = this.x[this.R];
            if (worldtextrenderer$type_k == null) {
               this.x[this.R] = worldtextrenderer$type_k = new WorldTextRenderer.Type_k();
            }

            worldtextrenderer$type_k.T = worldtextrenderer$type_d;
            worldtextrenderer$type_k.t = worldtextrenderer$type_o;
            double d0 = worldtextrenderer$type_d.x() - arg2.field_63078.field_1352;
            double d1 = worldtextrenderer$type_d.y() - arg2.field_63078.field_1351;
            double d2 = worldtextrenderer$type_d.z() - arg2.field_63078.field_1350;
            worldtextrenderer$type_k.K = d0 * d0 + d1 * d1 + d2 * d2;
            this.c[this.R++] = worldtextrenderer$type_k;
         }
      }

      Arrays.sort(this.c, 0, this.R, B);
   }

   private void AAsVoid() {
      for (int i = 0; i < this.R; i++) {
         this.c[i].T = null;
         this.c[i].t = null;
         this.c[i] = null;
      }

      this.R = 0;
   }

   public void IAsVoid(class_4587 arg1, class_12075 arg2, boolean arg3) {
      this.CAsVoid(arg1, arg2, arg3, true, 1.0);
   }

   public void CAsVoid(class_4587 arg1, class_12075 arg2, boolean arg3, boolean arg4, double arg5) {
      if (this.R != 0 && !this.i && this.L != null) {
         try {
            this.e = arg3 ? 1 : 0;
            this.A.set(0.0F, 0.0F, -1.0F).rotate(arg2.field_63081);

            for (int i = 0; i < this.R; i++) {
               WorldTextRenderer.Type_k worldtextrenderer$type_k = this.c[i];
               WorldTextRenderer.Type_d worldtextrenderer$type_d = worldtextrenderer$type_k.T;
               WorldTextRenderer.Type_o worldtextrenderer$type_o = worldtextrenderer$type_k.t;
               double d0 = worldtextrenderer$type_d.x() - arg2.field_63078.field_1352;
               double d1 = worldtextrenderer$type_d.y() - arg2.field_63078.field_1351;
               double d2 = worldtextrenderer$type_d.z() - arg2.field_63078.field_1350;
               double d3 = Math.hypot(worldtextrenderer$type_o.width + 12, worldtextrenderer$type_o.height + 8) * 0.01890625 * worldtextrenderer$type_d.scale();
               if (!(d0 * this.A.x + d1 * this.A.y + d2 * this.A.z < -d3)) {
                  this.X.set(arg1.method_23760().method_23761()).translate((float)d0, (float)d1, (float)d2);
                  this.mAsVoid(worldtextrenderer$type_d, arg2.field_63081);
                  float f = (float)(0.01890625 * Math.min(32.0, worldtextrenderer$type_d.scale()));
                  this.X.scale(f, -f, f).translate(0.0F, -worldtextrenderer$type_o.centerY, 0.0F);
                  this.K = worldtextrenderer$type_d.motion();
                  this.v = worldtextrenderer$type_o.width;
                  this.H = worldtextrenderer$type_o.height / 9.0F;
                  if (arg4) {
                     this.X.translate(1.0F, 1.0F, -0.03F);
                     this.U.o = this.p = ColorMath.XAsInt(-15724520, (worldtextrenderer$type_d.color() >>> 24) / 255.0 * 0.65 * arg5);
                     this.d = true;
                     worldtextrenderer$type_o.text.method_71801(this);
                     this.X.translate(-1.0F, -1.0F, 0.03F);
                  }

                  this.U.o = this.p = ColorMath.XAsInt(worldtextrenderer$type_d.color(), (worldtextrenderer$type_d.color() >>> 24) / 255.0 * arg5);
                  this.d = false;
                  worldtextrenderer$type_o.text.method_71801(this);
               }
            }

            this.L.NAsVoid(this::jAsPw);
         } catch (RuntimeException runtimeexception) {
            this.ZAsVoid(runtimeexception);
         } finally {
            this.U.U = null;
            this.K = null;
         }
      }
   }

   private boolean xAsBoolean(class_11767 arg1) {
      WorldTextRenderer.Type_c worldtextrenderer$type_c = this.K;
      float f = (arg1.method_71829() + arg1.method_71831()) * 0.5F;
      float f1 = (arg1.method_71830() + arg1.method_71832()) * 0.5F;
      double d0 = this.v <= 0 ? 0.0 : Math.clamp((f + this.v * 0.5) / this.v, 0.0, 1.0);
      double d1 = 1.0;
      double d2 = 0.0;
      double d3 = 0.0;
      double d4 = 0.0;
      double d5 = 0.0;
      double d6 = 1.0;
      double d7 = this.H;
      if (worldtextrenderer$type_c.kind() != 0) {
         d1 = Math.clamp((worldtextrenderer$type_c.reveal() - d0 * 0.55) / 0.44999999999999996, 0.0, 1.0);
         d2 = Math.clamp((worldtextrenderer$type_c.exit() - d0 * 0.4) / 0.6, 0.0, 1.0);
         double d8 = 1.0 - Math.pow(1.0 - d1, 3.0);
         if (worldtextrenderer$type_c.kind() == 1) {
            double d9 = 1.0 + 2.2 * Math.pow(d1 - 1.0, 3.0) + 1.2 * Math.pow(d1 - 1.0, 2.0);
            d4 = d7 * (7.0 * (1.0 - d8) + 0.7 * Math.sin(worldtextrenderer$type_c.time() * 2.4 - d0 * 6.0) * d8 - 10.0 * d2 * d2);
            d3 = d7 * (d0 - 0.5) * 8.0 * d2 * d2;
            d5 = (d0 - 0.5) * 0.6 * d2;
            d6 = (0.4 + 0.6 * d9) * (1.0 - 0.3 * d2);
         } else {
            d3 = d7 * -6.0 * (1.0 - d8);
            d4 = d7 * (1.4 * Math.sin(worldtextrenderer$type_c.time() * 3.0 - d0 * 7.0) * d8 + 7.0 * d2 * d2);
         }
      }

      double d11 = WorldTextMotion.OAsDouble(d1) * (1.0 - WorldTextMotion.OAsDouble(d2));
      if (d11 < 0.00392156862745098) {
         return false;
      } else {
         int i = this.p;
         if (!this.d && worldtextrenderer$type_c.accent() >>> 24 != 0) {
            double d10 = 0.5 - 0.5 * Math.cos(d0 * 2.4 - worldtextrenderer$type_c.time() * 1.2);
            i = ColorMath.xAsInt(i, worldtextrenderer$type_c.accent() & 16777215 | i & 0xFF000000, d10 * 0.85);
         }

         this.U.o = ColorMath.pAsInt(i, d11);
         this.t.set(this.X).translate(f + (float)d3, f1 + (float)d4, 0.0F).rotateZ((float)d5).scale((float)d6).translate(-f, -f1, 0.0F);
         return true;
      }
   }

   private void mAsVoid(WorldTextRenderer.Type_d arg1, Quaternionfc arg2) {
      this.X.rotate((Quaternionfc)(arg1.worldAligned() ? this.z.set(arg1.qx(), arg1.qy(), arg1.qz(), arg1.qw()).normalize() : arg2));
   }

   private void ZAsVoid(RuntimeException arg1) {
      this.i = true;
      this.AAsVoid();
      this.W.clear();
      if (this.L != null) {
         this.L.close();
         this.L = null;
      }

      ClientLog.lAsVoid("WorldText", "World label stage failed; isolated until resource reload or re-enable", arg1);
   }

   private void UAsVoid() {
      class_327 class_327 = class_310.method_1551().field_1772;
      if (this.a != class_327 || this.s != TextDrawing.lAsInt()) {
         this.W.clear();
         this.a = class_327;
         this.s = TextDrawing.lAsInt();
      }

      if (this.T != BloomQuality.J) {
         this.W.clear();
         this.i = false;
         this.T = BloomQuality.J;

         for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
               Builder builder = WorldLabelLayout.GAsRenderPipeline_Builder(j == 1 ? class_10799.field_56820 : class_10799.field_56818)
                  .withLocation(class_2960.method_60655("lunexsolutions", "world_text_" + i + "_" + j))
                  .withVertexShader(class_10799.field_56818.getVertexShader())
                  .withFragmentShader(class_2960.method_60655("lunexsolutions", "world_text"))
                  .withCull(false)
                  .withDepthBias(0.0F, 0.0F)
                  .withDepthTestFunction(
                     i == 1 ? DepthTestFunction.NO_DEPTH_TEST : (i == 2 ? DepthTestFunction.GREATER_DEPTH_TEST : DepthTestFunction.LEQUAL_DEPTH_TEST)
                  )
                  .withDepthWrite(false);
               if (j == 1) {
                  builder.withShaderDefine("IS_GRAYSCALE");
               }

               this.P[i][j] = builder.build();
               WorldLabelLayout.DAsVoid(this.P[i][j]);
            }
         }

         ClientLog.GAsVoid("WorldText", "World glyph pipelines ready: normal, through walls, soft occlusion");
      }

      if (this.L == null) {
         this.L = new EffectDrawBuffers();
      }
   }

   private WorldTextRenderer.Type_o LAsR9_Type_o(String arg1) {
      WorldTextRenderer.Type_o worldtextrenderer$type_o = this.W.get(arg1);
      if (worldtextrenderer$type_o != null) {
         return worldtextrenderer$type_o;
      } else {
         class_2561 class_2561 = TextDrawing.UAsText(arg1);
         int i = this.a.method_27525(class_2561);
         class_11465 class_11465 = this.a.method_71795(class_2561.method_30937(), -i / 2.0F, 0.0F, -1, false, false, 0);
         class_8030 class_8030 = class_11465.method_71800();
         WorldTextRenderer.Type_o worldtextrenderer$type_o1 = new WorldTextRenderer.Type_o(
            class_11465,
            i,
            class_8030 == null ? 32 : class_8030.comp_1197(),
            class_8030 == null ? 16.0F : class_8030.method_49618() + class_8030.comp_1197() / 2.0F
         );
         if (this.W.size() >= 256) {
            this.W.remove(this.W.keySet().iterator().next());
         }

         this.W.put(arg1, worldtextrenderer$type_o1);
         return worldtextrenderer$type_o1;
      }
   }

   public boolean TAsBoolean() {
      return !this.i;
   }

   public int mAsInt(String arg1) {
      if (arg1.isEmpty()) {
         return 0;
      } else {
         this.UAsVoid();
         return this.LAsR9_Type_o(arg1).width;
      }
   }

   public void jAsVoid(class_4587 arg1, class_12075 arg2, WorldTextEngine arg3, WorldTextStyle arg4, boolean arg5) {
      if ((!this.i || this.T != BloomQuality.J) && (!arg5 || arg4.H && !(arg4.A <= 0.0))) {
         long i = RenderProfiler.RAsLong();

         try {
            this.UAsVoid();
            int j = this.l;
            if (arg4.a == WorldTextStyle.Type_f.SOFT_OCCLUSION) {
               this.e = 2;
               this.oAsVoid(arg1, arg2, arg3, arg4, arg5, j, 0.18);
            }

            this.e = arg4.a == WorldTextStyle.Type_f.THROUGH_WALLS ? 1 : 0;
            this.oAsVoid(arg1, arg2, arg3, arg4, arg5, j, 1.0);
         } catch (RuntimeException runtimeexception) {
            this.i = true;
            if (this.L != null) {
               this.L.close();
               this.L = null;
            }

            this.W.clear();
            ClientLog.lAsVoid("WorldText", "World text render failed; isolated until resource reload or re-enable", runtimeexception);
         } finally {
            this.U.U = null;
            RenderProfiler.aAsVoid("WorldText", i);
         }
      }
   }

   private int GAsInt(WorldTextEngine arg1, class_12075 arg2) {
      int i = 0;
      double d0 = Math.sin(arg1.O);
      double d1 = Math.cos(arg1.O);
      class_243 class_243 = arg2.field_63078;

      for (WorldTextParticle dv : arg1.cAsDvArray()) {
         if (dv.T && !(dv.m < 0.00392156862745098)) {
            double d2 = dv.M + dv.B;
            double d3 = dv.N + dv.U;
            double d4 = arg1.P + d2 * d1 + d3 * d0 - class_243.field_1352;
            double d5 = arg1.g + dv.A + dv.f - class_243.field_1351;
            double d6 = arg1.V + d3 * d1 - d2 * d0 - class_243.field_1350;
            double d7 = d4 * d4 + d5 * d5 + d6 * d6;

            int j;
            for (j = i++; j > 0 && this.f[j - 1] < d7; j--) {
               this.f[j] = this.f[j - 1];
               this.n[j] = this.n[j - 1];
            }

            this.f[j] = d7;
            this.n[j] = dv;
         }
      }

      return i;
   }

   private void oAsVoid(class_4587 arg1, class_12075 arg2, WorldTextEngine arg3, WorldTextStyle arg4, boolean arg5, int arg6, double arg7) {
      double d0 = Math.sin(arg3.O);
      double d1 = Math.cos(arg3.O);
      class_243 class_243 = arg2.field_63078;
      this.A.set(0.0F, 0.0F, -1.0F).rotate(arg2.field_63081);

      for (int i = 0; i < arg6; i++) {
         WorldTextParticle dv = this.n[i];
         double d2 = Math.sqrt(this.f[i]);
         if (!(d2 >= arg4.b)) {
            double d3 = dv.m * arg4.Y * arg7;
            if (arg4.N) {
               double d4 = Math.min(arg4.I, arg4.b - 0.1);
               d3 *= 1.0 - WorldTextMotion.OAsDouble((d2 - d4) / (arg4.b - d4));
            }

            d3 *= WorldTextMotion.OAsDouble(d2 / 0.8);
            if (arg5) {
               d3 *= arg4.A;
            }
            int j = switch (arg4.M) {
               case STATIC -> arg4.x;
               case GRADIENT -> ColorMath.xAsInt(arg4.x, arg4.O, (Math.sin(dv.j) + 1.0) * 0.5);
               case RAINBOW -> ColorMath.sAsInt((float)((arg3.HAsDouble() * 0.035 + dv.j / 6.283185307179586) % 1.0), 0.45F, 1.0F);
            };
            j = ColorMath.pAsInt(j, d3);
            if (j >>> 24 >= 1) {
               WorldTextRenderer.Type_o worldtextrenderer$type_o = this.LAsR9_Type_o(dv.V);
               double d5 = dv.M + dv.B;
               double d6 = dv.N + dv.U;
               double d7 = arg3.P + d5 * d1 + d6 * d0 - class_243.field_1352;
               double d8 = arg3.g + dv.A + dv.f - class_243.field_1351;
               double d9 = arg3.V + d6 * d1 - d5 * d0 - class_243.field_1350;
               double d10 = Math.hypot(worldtextrenderer$type_o.width + 12, worldtextrenderer$type_o.height + 8)
                  * 0.01890625
                  * arg4.C
                  * (1.0 + dv.E * arg4.P)
                  * dv.F
                  * 0.5;
               if (!(d7 * this.A.x + d8 * this.A.y + d9 * this.A.z < -d10)) {
                  this.X.set(arg1.method_23760().method_23761()).translate((float)d7, (float)d8, (float)d9);
                  switch (arg4.E) {
                     case BILLBOARD:
                        this.X.rotate(arg2.field_63081);
                        break;
                     case Y_AXIS_BILLBOARD:
                        this.X.rotateY((float)Math.atan2(-d7, -d9));
                        break;
                     case FIXED:
                        this.X.rotateY((float)dv.h).rotateX((float)dv.Y);
                  }

                  double d11 = arg4.p == com.larpclient.WorldTextStyle.Type_q.STATIC ? 0.0 : dv.x;
                  this.X.rotateZ((float)(dv.L + d11));
                  float f = (float)(0.01890625 * arg4.C * (1.0 + dv.E * arg4.P) * dv.F);
                  this.X.scale(f, -f, f).translate(0.0F, -worldtextrenderer$type_o.centerY, 0.0F);
                  if (arg4.h && !arg5) {
                     this.X.translate(2.0F, 2.0F, -0.03F);
                     this.U.o = ColorMath.XAsInt(-15724520, (j >>> 24) / 255.0 * 0.5);
                     worldtextrenderer$type_o.text.method_71801(this);
                     this.X.translate(-2.0F, -2.0F, 0.03F);
                  }

                  this.U.o = j;
                  worldtextrenderer$type_o.text.method_71801(this);
               }
            }
         }
      }

      this.L.NAsVoid(this::jAsPw);
   }

   private ImmediateMaterialState jAsPw(ImmediateMaterialState arg1) {
      int i = arg1.pipeline() == class_10799.field_56820 ? 1 : 0;
      return new ImmediateMaterialState(this.P[this.e][i], arg1.outputTarget(), arg1.dynamicTransforms(), arg1.scissorState(), arg1.textures());
   }

   public void method_71797(class_12238 arg1) {
      this.yAsVoid(arg1);
   }

   public void method_71798(class_11767 arg1) {
      this.yAsVoid(arg1);
   }

   private void yAsVoid(class_11767 arg1) {
      this.U.U = this.L.XAsVertexConsumer(arg1.method_73401(class_6415.field_33993));
      if (this.K == null) {
         arg1.method_73403(this.X, this.U, 15728880, false);
      } else if (this.xAsBoolean(arg1)) {
         arg1.method_73403(this.t, this.U, 15728880, false);
      }
   }

   public void GAsVoid() {
      if (this.L != null) {
         this.L.hAsVoid();
      }
   }

   @Override
   public void close() {
      this.W.clear();
      this.AAsVoid();
      Arrays.fill(this.n, null);
      if (this.L != null) {
         this.L.close();
         this.L = null;
      }

      this.i = false;
      this.T = -1;
   }

   public record Type_c(int kind, double reveal, double exit, double time, int accent) {
      public static final int FADE = 0;
      public static final int POP = 1;
      public static final int WAVE = 2;
   }

   public record Type_d(
      String text,
      double x,
      double y,
      double z,
      double scale,
      int color,
      float qx,
      float qy,
      float qz,
      float qw,
      boolean worldAligned,
      WorldTextRenderer.Type_c motion
   ) {
      public Type_d(String arg1, double arg2, double arg4, double arg6, double arg8, int arg10) {
         this(arg1, arg2, arg4, arg6, arg8, arg10, 0.0F, 0.0F, 0.0F, 1.0F, false);
      }

      public Type_d(
         String arg1, double arg2, double arg4, double arg6, double arg8, int arg10, float arg11, float arg12, float arg13, float arg14, boolean arg15
      ) {
         this(arg1, arg2, arg4, arg6, arg8, arg10, arg11, arg12, arg13, arg14, arg15, null);
      }
   }

   private static final class Type_k {
      WorldTextRenderer.Type_d T;
      WorldTextRenderer.Type_o t;
      double K;
   }

   private record Type_o(class_11465 text, int width, int height, float centerY) {
   }
}

package lol.lunexsolutions;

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
   private final EmptyActionMarker[] n = new EmptyActionMarker[96];
   private final double[] f = new double[96];
   private final RenderPipeline[][] P = new RenderPipeline[3][2];
   private EffectDrawBuffers L;
   private class_327 a;
   private int s = -1;
   private int T = -1;
   private int e;
   private boolean i;
   private int l;

   public void Obf_863015af(r_ arg1, class_12075 arg2) {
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
                     && Float.isFinite(worldtextrenderer$type_d.MatrixStackHelper())
                     && Float.isFinite(worldtextrenderer$type_d.qz())
                     && Float.isFinite(worldtextrenderer$type_d.qw())
                     && !(
                        worldtextrenderer$type_d.qx() * worldtextrenderer$type_d.qx()
                              + worldtextrenderer$type_d.MatrixStackHelper() * worldtextrenderer$type_d.MatrixStackHelper()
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
            double PDoubleOps = worldtextrenderer$type_d.y() - arg2.field_63078.field_1351;
            double d2 = worldtextrenderer$type_d.z() - arg2.field_63078.field_1350;
            worldtextrenderer$type_k.K = d0 * d0 + PDoubleOps * PDoubleOps + d2 * d2;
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
      this.EmptyActionMarker(arg1, arg2, arg3, true, 1.0);
   }

   public void EmptyActionMarker(class_4587 arg1, class_12075 arg2, boolean arg3, boolean arg4, double arg5) {
      if (this.R != 0 && !this.i && this.L != null) {
         try {
            this.e = arg3 ? 1 : 0;
            this.A.set(0.0F, 0.0F, -1.0F).rotate(arg2.field_63081);

            for (int i = 0; i < this.R; i++) {
               WorldTextRenderer.Type_k worldtextrenderer$type_k = this.c[i];
               WorldTextRenderer.Type_d worldtextrenderer$type_d = worldtextrenderer$type_k.T;
               WorldTextRenderer.Type_o worldtextrenderer$type_o = worldtextrenderer$type_k.t;
               double d0 = worldtextrenderer$type_d.x() - arg2.field_63078.field_1352;
               double PDoubleOps = worldtextrenderer$type_d.y() - arg2.field_63078.field_1351;
               double d2 = worldtextrenderer$type_d.z() - arg2.field_63078.field_1350;
               double d3 = Math.hypot(worldtextrenderer$type_o.width + 12, worldtextrenderer$type_o.height + 8) * 0.01890625 * worldtextrenderer$type_d.scale();
               if (!(d0 * this.A.x + PDoubleOps * this.A.y + d2 * this.A.z < -d3)) {
                  this.X.set(arg1.method_23760().method_23761()).translate((float)d0, (float)PDoubleOps, (float)d2);
                  this.mAsVoid(worldtextrenderer$type_d, arg2.field_63081);
                  float f = (float)(0.01890625 * Math.min(32.0, worldtextrenderer$type_d.scale()));
                  this.X.scale(f, -f, f).translate(0.0F, -worldtextrenderer$type_o.centerY, 0.0F);
                  this.K = worldtextrenderer$type_d.motion();
                  this.v = worldtextrenderer$type_o.width;
                  this.H = worldtextrenderer$type_o.height / 9.0F;
                  if (arg4) {
                     this.X.translate(1.0F, 1.0F, -0.03F);
                     this.U.o = this.p = Obf_fb0f88b2.Obf_fb0f88b2(-15724520, (worldtextrenderer$type_d.color() >>> 24) / 255.0 * 0.65 * arg5);
                     this.d = true;
                     worldtextrenderer$type_o.text.method_71801(this);
                     this.X.translate(-1.0F, -1.0F, 0.03F);
                  }

                  this.U.o = this.p = Obf_fb0f88b2.Obf_fb0f88b2(worldtextrenderer$type_d.color(), (worldtextrenderer$type_d.color() >>> 24) / 255.0 * arg5);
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
      double PDoubleOps = 1.0;
      double d2 = 0.0;
      double d3 = 0.0;
      double VoidPredicate3 = 0.0;
      double Obf_37bd83b7 = 0.0;
      double d6 = 1.0;
      double Obf_e9a65e8b = this.H;
      if (worldtextrenderer$type_c.kind() != 0) {
         PDoubleOps = Math.clamp((worldtextrenderer$type_c.reveal() - d0 * 0.55) / 0.44999999999999996, 0.0, 1.0);
         d2 = Math.clamp((worldtextrenderer$type_c.exit() - d0 * 0.4) / 0.6, 0.0, 1.0);
         double d8 = 1.0 - Math.pow(1.0 - PDoubleOps, 3.0);
         if (worldtextrenderer$type_c.kind() == 1) {
            double d9 = 1.0 + 2.2 * Math.pow(PDoubleOps - 1.0, 3.0) + 1.2 * Math.pow(PDoubleOps - 1.0, 2.0);
            VoidPredicate3 = Obf_e9a65e8b * (7.0 * (1.0 - d8) + 0.7 * Math.sin(worldtextrenderer$type_c.time() * 2.4 - d0 * 6.0) * d8 - 10.0 * d2 * d2);
            d3 = Obf_e9a65e8b * (d0 - 0.5) * 8.0 * d2 * d2;
            Obf_37bd83b7 = (d0 - 0.5) * 0.6 * d2;
            d6 = (0.4 + 0.6 * d9) * (1.0 - 0.3 * d2);
         } else {
            d3 = Obf_e9a65e8b * -6.0 * (1.0 - d8);
            VoidPredicate3 = Obf_e9a65e8b * (1.4 * Math.sin(worldtextrenderer$type_c.time() * 3.0 - d0 * 7.0) * d8 + 7.0 * d2 * d2);
         }
      }

      double d11 = ODoubleOps.ODoubleOps(PDoubleOps) * (1.0 - ODoubleOps.ODoubleOps(d2));
      if (d11 < 0.00392156862745098) {
         return false;
      } else {
         int i = this.p;
         if (!this.d && worldtextrenderer$type_c.accent() >>> 24 != 0) {
            double d10 = 0.5 - 0.5 * Math.cos(d0 * 2.4 - worldtextrenderer$type_c.time() * 1.2);
            i = Obf_fb0f88b2.xAsInt(i, worldtextrenderer$type_c.accent() & 16777215 | i & 0xFF000000, d10 * 0.85);
         }

         this.U.o = Obf_fb0f88b2.pAsInt(i, d11);
         this.t.set(this.X).translate(f + (float)d3, f1 + (float)VoidPredicate3, 0.0F).rotateZ((float)Obf_37bd83b7).scale((float)d6).translate(-f, -f1, 0.0F);
         return true;
      }
   }

   private void mAsVoid(WorldTextRenderer.Type_d arg1, Quaternionfc arg2) {
      this.X.rotate((Quaternionfc)(arg1.worldAligned() ? this.z.set(arg1.qx(), arg1.MatrixStackHelper(), arg1.qz(), arg1.qw()).normalize() : arg2));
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

         ClientLog.GenericVoidOps("WorldText", "World glyph pipelines ready: normal, through walls, soft occlusion");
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

   public void jAsVoid(class_4587 arg1, class_12075 arg2, r_ arg3, PDoubleOps arg4, boolean arg5) {
      if ((!this.i || this.T != BloomQuality.J) && (!arg5 || arg4.H && !(arg4.A <= 0.0))) {
         long i = Obf_258fd3b6.RAsLong();

         try {
            this.UAsVoid();
            int j = this.l;
            if (arg4.a == PDoubleOps.Type_f.SOFT_OCCLUSION) {
               this.e = 2;
               this.oAsVoid(arg1, arg2, arg3, arg4, arg5, j, 0.18);
            }

            this.e = arg4.a == PDoubleOps.Type_f.THROUGH_WALLS ? 1 : 0;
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
            Obf_258fd3b6.aAsVoid("WorldText", i);
         }
      }
   }

   private int GAsInt(r_ arg1, class_12075 arg2) {
      int i = 0;
      double d0 = Math.sin(arg1.O);
      double PDoubleOps = Math.cos(arg1.O);
      class_243 class_243 = arg2.field_63078;

      for (EmptyActionMarker EmptyActionMarker : arg1.cAsDvArray()) {
         if (EmptyActionMarker.T && !(EmptyActionMarker.m < 0.00392156862745098)) {
            double d2 = EmptyActionMarker.M + EmptyActionMarker.B;
            double d3 = EmptyActionMarker.N + EmptyActionMarker.U;
            double VoidPredicate3 = arg1.P + d2 * PDoubleOps + d3 * d0 - class_243.field_1352;
            double Obf_37bd83b7 = arg1.g + EmptyActionMarker.A + EmptyActionMarker.f - class_243.field_1351;
            double d6 = arg1.V + d3 * PDoubleOps - d2 * d0 - class_243.field_1350;
            double Obf_e9a65e8b = VoidPredicate3 * VoidPredicate3 + Obf_37bd83b7 * Obf_37bd83b7 + d6 * d6;

            int j;
            for (j = i++; j > 0 && this.f[j - 1] < Obf_e9a65e8b; j--) {
               this.f[j] = this.f[j - 1];
               this.n[j] = this.n[j - 1];
            }

            this.f[j] = Obf_e9a65e8b;
            this.n[j] = EmptyActionMarker;
         }
      }

      return i;
   }

   private void oAsVoid(class_4587 arg1, class_12075 arg2, r_ arg3, PDoubleOps arg4, boolean arg5, int arg6, double arg7) {
      double d0 = Math.sin(arg3.O);
      double PDoubleOps = Math.cos(arg3.O);
      class_243 class_243 = arg2.field_63078;
      this.A.set(0.0F, 0.0F, -1.0F).rotate(arg2.field_63081);

      for (int i = 0; i < arg6; i++) {
         EmptyActionMarker EmptyActionMarker = this.n[i];
         double d2 = Math.sqrt(this.f[i]);
         if (!(d2 >= arg4.b)) {
            double d3 = EmptyActionMarker.m * arg4.Y * arg7;
            if (arg4.N) {
               double VoidPredicate3 = Math.min(arg4.I, arg4.b - 0.1);
               d3 *= 1.0 - ODoubleOps.ODoubleOps((d2 - VoidPredicate3) / (arg4.b - VoidPredicate3));
            }

            d3 *= ODoubleOps.ODoubleOps(d2 / 0.8);
            if (arg5) {
               d3 *= arg4.A;
            }
            int j = switch (arg4.M) {
               case STATIC -> arg4.x;
               case GRADIENT -> Obf_fb0f88b2.xAsInt(arg4.x, arg4.O, (Math.sin(EmptyActionMarker.j) + 1.0) * 0.5);
               case RAINBOW -> Obf_fb0f88b2.sAsInt((float)((arg3.HAsDouble() * 0.035 + EmptyActionMarker.j / 6.283185307179586) % 1.0), 0.45F, 1.0F);
            };
            j = Obf_fb0f88b2.pAsInt(j, d3);
            if (j >>> 24 >= 1) {
               WorldTextRenderer.Type_o worldtextrenderer$type_o = this.LAsR9_Type_o(EmptyActionMarker.V);
               double Obf_37bd83b7 = EmptyActionMarker.M + EmptyActionMarker.B;
               double d6 = EmptyActionMarker.N + EmptyActionMarker.U;
               double Obf_e9a65e8b = arg3.P + Obf_37bd83b7 * PDoubleOps + d6 * d0 - class_243.field_1352;
               double d8 = arg3.g + EmptyActionMarker.A + EmptyActionMarker.f - class_243.field_1351;
               double d9 = arg3.V + d6 * PDoubleOps - Obf_37bd83b7 * d0 - class_243.field_1350;
               double d10 = Math.hypot(worldtextrenderer$type_o.width + 12, worldtextrenderer$type_o.height + 8)
                  * 0.01890625
                  * arg4.C
                  * (1.0 + EmptyActionMarker.E * arg4.P)
                  * EmptyActionMarker.F
                  * 0.5;
               if (!(Obf_e9a65e8b * this.A.x + d8 * this.A.y + d9 * this.A.z < -d10)) {
                  this.X.set(arg1.method_23760().method_23761()).translate((float)Obf_e9a65e8b, (float)d8, (float)d9);
                  switch (arg4.E) {
                     case BILLBOARD:
                        this.X.rotate(arg2.field_63081);
                        break;
                     case Y_AXIS_BILLBOARD:
                        this.X.rotateY((float)Math.atan2(-Obf_e9a65e8b, -d9));
                        break;
                     case FIXED:
                        this.X.rotateY((float)EmptyActionMarker.h).rotateX((float)EmptyActionMarker.Y);
                  }

                  double d11 = arg4.p == lol.lunexsolutions.PDoubleOps.Type_q.STATIC ? 0.0 : EmptyActionMarker.x;
                  this.X.rotateZ((float)(EmptyActionMarker.L + d11));
                  float f = (float)(0.01890625 * arg4.C * (1.0 + EmptyActionMarker.E * arg4.P) * EmptyActionMarker.F);
                  this.X.scale(f, -f, f).translate(0.0F, -worldtextrenderer$type_o.centerY, 0.0F);
                  if (arg4.h && !arg5) {
                     this.X.translate(2.0F, 2.0F, -0.03F);
                     this.U.o = Obf_fb0f88b2.Obf_fb0f88b2(-15724520, (j >>> 24) / 255.0 * 0.5);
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

   public void GenericVoidOps() {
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
      float MatrixStackHelper,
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

package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_10017;
import net.minecraft.class_10799;
import net.minecraft.class_12075;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import org.joml.Vector3f;

public final class EffectGeometryRenderer implements o_ {
   public static final class_1921 x = class_1921.method_75940("lunex_effects", class_12247.method_75927(WorldLabelLayout.g).method_75937().method_75938());
   private static final class_1921[][] I = new class_1921[ParticleEmitterConfig.Type_i.values().length][3];
   private static final class_1921[][] j = new class_1921[ParticleEmitterConfig.Type_i.values().length][3];
   private static final class_1921 m;
   private static final double[] c = new double[60];
   private final double[] Q = new double[18];
   private static final class_1921[] f = new class_1921[3];
   private static final class_1921 O = class_1921.method_75940(
      "lunex_geometry_solid",
      class_12247.method_75927(
            RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
               .withLocation(class_2960.method_60655("lunexsolutions", "geometry_solid"))
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(true)
               .withoutBlend()
               .withCull(false)
               .build()
         )
         .method_75938()
   );
   private boolean C;
   private ParticleEmitterConfig.Type_g B = ParticleEmitterConfig.Type_g.ALPHA;
   private boolean W;
   private final EffectDrawBuffers u;
   private final class_4587 e;
   private final Vector3f D;
   private final Vector3f h;
   private final Matrix4f H;
   private final class_243 K;
   private static final double[] E;
   private static final double[] i;

   public void PlayerActionHandler(class_243 arg1, double arg2, float arg4, float arg5, int arg6, int arg7, boolean arg8, float arg9) {
      class_4588 class_4588 = this.u.XAsVertexConsumer(JumpRingRenderer.YAsRenderLayer(arg7, arg8));
      int i = Float.floatToRawIntBits(arg4);
      int j = Float.floatToRawIntBits(arg5);
      int k = Math.clamp((long)Math.round(arg9 * 255.0F), 0, 255) << 24 | arg6 & 16777215;

      for (int l = 0; l < 4; l++) {
         float f = l != 0 && l != 3 ? 1.25F : -1.25F;
         float f1 = l < 2 ? -1.25F : 1.25F;
         class_4588.method_22918(
               this.H,
               (float)(arg1.field_1352 + f * arg2 - this.K.field_1352),
               (float)(arg1.field_1351 + 0.02 - this.K.field_1351),
               (float)(arg1.field_1350 + f1 * arg2 - this.K.field_1350)
            )
            .method_39415(k)
            .method_22913(f, f1)
            .method_60796(i & 65535, i >>> 16)
            .method_22921(j & 65535, j >>> 16)
            .method_22914(0.0F, 1.0F, 0.0F);
      }
   }

   public void QAsVoid(boolean arg1) {
      this.C = arg1 && SoftParticlePipeline.UAsBoolean();
   }

   public void EmptyActionMarker() {
      this.u.EmptyActionMarker();
   }

   @Override
   public void blend(ParticleEmitterConfig.Type_g arg1) {
      this.B = arg1;
   }

   @Override
   public void solid(boolean arg1) {
      this.W = arg1;
   }

   public static class_1921 fAsRenderLayer(ParticleEmitterConfig.Type_g arg0) {
      return f[arg0.ordinal()];
   }

   public static class_1921 pAsRenderLayer() {
      return O;
   }

   public static void Obf_5819aee9() {
      for (class_1921 class_1921 : I[ParticleEmitterConfig.Type_i.ParticleEmitterConfig.ordinal()]) {
         WorldLabelLayout.DAsVoid(class_1921.method_73243());
      }

      for (class_1921 class_1921 : f) {
         WorldLabelLayout.DAsVoid(class_1921.method_73243());
      }

      WorldLabelLayout.DAsVoid(O.method_73243());
      WorldLabelLayout.DAsVoid(PetShadowBaker.method_73243());
   }

   static ImmediateMaterialState aAsPw(ImmediateMaterialState arg0) {
      for (int i = 0; i < 3; i++) {
         if (arg0.pipeline() == j[0][i].method_73243()) {
            return new ImmediateMaterialState(I[0][i].method_73243(), arg0.outputTarget(), arg0.dynamicTransforms(), arg0.scissorState(), arg0.textures());
         }
      }

      throw new IllegalArgumentException("Unknown soft particle pipeline");
   }

   public static void aAsVoid() {
      for (class_1921 class_1921 : j[ParticleEmitterConfig.Type_i.ParticleEmitterConfig.ordinal()]) {
         WorldLabelLayout.DAsVoid(class_1921.method_73243());
      }
   }

   public EffectGeometryRenderer(class_4587 arg1, EffectDrawBuffers arg2) {
      this(arg1, arg2, class_310.method_1551().field_1773.method_19418().method_71156(), class_310.method_1551().field_1773.method_19418().method_23767());
   }

   public EffectGeometryRenderer(class_4587 arg1, EffectDrawBuffers arg2, class_12075 arg3) {
      this(arg1, arg2, arg3.field_63078, arg3.field_63081);
   }

   private EffectGeometryRenderer(class_4587 arg1, EffectDrawBuffers arg2, class_243 arg3, Quaternionfc arg4) {
      this.u = arg2;
      this.e = arg1;
      this.D = new Vector3f(1.0F, 0.0F, 0.0F).rotate(arg4);
      this.h = new Vector3f(0.0F, 1.0F, 0.0F).rotate(arg4);
      this.H = arg1.method_23760().method_23761();
      this.K = arg3;
   }

   public void dAsVoid(class_10017 arg1, double arg2, double arg4, double arg6, int arg8, int arg9, boolean arg10) {
      Matrix4f matrix4f = CosmeticSubmissionHandler.dAsMatrix4f(arg1, this.e);
      if (matrix4f != null) {
         Matrix4fTransformHelper.Obf_5819aee9(this, matrix4f, arg2, arg4, arg6, arg8, arg9, arg10);
      }
   }

   public void QAsVoid(class_10017 arg1, HatMeshLoader.Type_l arg2, double arg3, double arg5) {
      Matrix4f matrix4f = CosmeticSubmissionHandler.dAsMatrix4f(arg1, this.e);
      if (matrix4f != null) {
         List list = HatMeshLoader.aAsList(arg2);
         int i = !list.isEmpty() && BitcoinPetMesh.nAsBoolean("ChinaHat") ? 1 : 0;
         HatMeshLoader.gAsVoid(this, matrix4f, arg2, arg3, arg5, i == 0);
         if (i != 0) {
            Matrix4f matrix4f1 = new Matrix4f();

            for (Object oTypeA : list) {
               HatMeshLoader.Type_a hatmeshloader$type_a = (HatMeshLoader.Type_a)oTypeA;
               BitcoinPetMesh.rAsVoid(
                  this, BitcoinPetMesh.h.get(hatmeshloader$type_a.coin()), HatMeshLoader.kAsMatrix4f(matrix4f, hatmeshloader$type_a, arg3, matrix4f1)
               );
            }
         }
      }
   }

   public Matrix4f zAsMatrix4f(class_10017 arg1, double arg2) {
      HornsMeshRenderer.Type_s hornsmeshrenderer$type_s = HornsMeshRenderer.RAsM5_Type_s();
      if (hornsmeshrenderer$type_s == null) {
         return null;
      } else {
         Matrix4f matrix4f = CosmeticSubmissionHandler.dAsMatrix4f(arg1, this.e);
         if (matrix4f == null) {
            return null;
         } else {
            HornsMeshRenderer.sAsVoid(this.u.XAsVertexConsumer(HornsMeshRenderer.oAsRenderLayer()), matrix4f, hornsmeshrenderer$type_s, arg2);
            return matrix4f;
         }
      }
   }

   public void ZAsVoid(Matrix4f arg1, double arg2) {
      HornsMeshRenderer.Type_s hornsmeshrenderer$type_s = HornsMeshRenderer.RAsM5_Type_s();
      if (hornsmeshrenderer$type_s != null) {
         HornsMeshRenderer.vAsVoid(this.u.XAsVertexConsumer(HornsMeshRenderer.oAsRenderLayer()), arg1, hornsmeshrenderer$type_s, arg2);
      }
   }

   public void zAsVoid(ChinaHatFireRenderer arg1, Matrix4f arg2, double arg3, double arg5, double arg7, int arg9, int arg10, double arg11) {
      HornsMeshRenderer.Type_s hornsmeshrenderer$type_s = HornsMeshRenderer.RAsM5_Type_s();
      if (hornsmeshrenderer$type_s != null) {
         Vector3f vector3f = new Matrix4f(this.H)
            .invert()
            .mul(arg2)
            .transformPosition(0.0F, -0.5F, hornsmeshrenderer$type_s.centerZ() * (float)arg3, new Vector3f());
         arg1.IAsVoid(
            arg11,
            this.K.field_1352 + vector3f.x,
            this.K.field_1351 + vector3f.y + 0.23999999463558197 * arg3,
            this.K.field_1350 + vector3f.z,
            0.0,
            1.0,
            0.0,
            arg3 * arg5,
            arg7
         );
         this.pAsVoid(arg1, arg9, arg10, 1.0);
         Obf_258fd3b6.Obf_5819aee9("China Hat fire particles", arg1.aAsInt());
      }
   }

   public void pAsVoid(ChinaHatFireRenderer arg1, int arg2, int arg3, double arg4) {
      class_1921 class_1921 = ChinaHatFireRenderer.UAsRenderLayer();
      arg1.RAsVoid(
         (var2x, var4x, var6xx, arg8, arg10, arg12, arg14) -> this.Obf_863015af(class_1921, var2x, var4x, var6xx, arg8, arg10, arg12, arg14), arg2, arg3, arg4
      );
   }

   private void Obf_863015af(class_1921 arg1, double arg2, double arg4, double arg6, double arg8, double arg10, double arg12, int arg14) {
      class_4588 class_4588 = this.u.XAsVertexConsumer(arg1);
      double d0 = Math.cos(arg12);
      double PDoubleOps = Math.sin(arg12);

      for (int i = 0; i < 4; i++) {
         double d2 = i != 0 && i != 3 ? 1.0 : -1.0;
         double d3 = i < 2 ? -1.0 : 1.0;
         double VoidPredicate3 = (d2 * d0 - d3 * arg10 * PDoubleOps) * arg8;
         double Obf_37bd83b7 = (d2 * PDoubleOps + d3 * arg10 * d0) * arg8;
         class_4588.method_22918(
               this.H,
               (float)(arg2 - this.K.field_1352 + this.D.x * VoidPredicate3 + this.h.x * Obf_37bd83b7),
               (float)(arg4 - this.K.field_1351 + this.D.y * VoidPredicate3 + this.h.y * Obf_37bd83b7),
               (float)(arg6 - this.K.field_1350 + this.D.z * VoidPredicate3 + this.h.z * Obf_37bd83b7)
            )
            .method_22913((float)((d2 + 1.0) * 0.5), (float)((d3 + 1.0) * 0.5))
            .method_39415(arg14);
      }
   }

   public void TextStyleHelper(class_1921 arg1, Matrix4f arg2, float[] arg3, int[] arg4) {
      GenericVoidOps(this.u, arg1, arg2, arg3, arg4);
   }

   public void TextStyleHelper(class_10017 arg1, CosmeticSubmissionHandler.Type_n arg2, int arg3, double arg4) {
      CosmeticSubmissionHandler.AAsVoid(arg1, this.e, this.u, arg2, arg3, arg4, false);
   }

   @Override
   public void modelVertex(Matrix4f arg1, float arg2, float arg3, float arg4, int arg5) {
      this.u.XAsVertexConsumer(this.W ? O : f[this.B.ordinal()]).method_22918(arg1, arg2, arg3, arg4).method_39415(arg5);
   }

   public void oAsVoid(class_1921 arg1, class_243 arg2, Quaternionfc arg3, float arg4, float[] arg5, int[] arg6) {
      Matrix4f matrix4f = new Matrix4f(this.H)
         .translate((float)(arg2.field_1352 - this.K.field_1352), (float)(arg2.field_1351 - this.K.field_1351), (float)(arg2.field_1350 - this.K.field_1350))
         .rotate(arg3)
         .scale(arg4);
      GenericVoidOps(this.u, arg1, matrix4f, arg5, arg6);
   }

   public static void GenericVoidOps(EffectDrawBuffers arg0, class_1921 arg1, Matrix4f arg2, float[] arg3, int[] arg4) {
      class_4588 class_4588 = arg0.XAsVertexConsumer(arg1);

      for (int i = 0; i < arg4.length; i++) {
         int j = i * 5;
         class_4588.method_22918(arg2, arg3[j], arg3[j + 1], arg3[j + 2]).method_22913(arg3[j + 3], arg3[j + 4]).method_39415(arg4[i]);
      }
   }

   @Override
   public void vertex(double arg1, double arg3, double arg5, int arg7) {
      this.u
         .XAsVertexConsumer(f[this.B.ordinal()])
         .method_22918(this.H, (float)(arg1 - this.K.field_1352), (float)(arg3 - this.K.field_1351), (float)(arg5 - this.K.field_1350))
         .method_39415(this.B == ParticleEmitterConfig.Type_g.PREMULTIPLIED_ALPHA ? JAsInt(arg7) : arg7);
   }

   private void DAsVoid(class_4588 arg1, double arg2, double arg4, double arg6, int arg8) {
      arg1.method_22918(this.H, (float)(arg2 - this.K.field_1352), (float)(arg4 - this.K.field_1351), (float)(arg6 - this.K.field_1350)).method_39415(arg8);
   }

   @Override
   public void ribbon(class_243 arg1, class_243 arg2, double arg3, int arg5, int arg6) {
      this.ZAsVoid(arg1.field_1352, arg1.field_1351, arg1.field_1350, arg2.field_1352, arg2.field_1351, arg2.field_1350, arg3, arg3, arg5, arg6);
   }

   public void ZAsVoid(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, double arg13, double arg15, int arg17, int arg18) {
      double d0 = arg7 - arg1;
      double PDoubleOps = arg9 - arg3;
      double d2 = arg11 - arg5;
      if (!(d0 * d0 + PDoubleOps * PDoubleOps + d2 * d2 < 1.0E-10)) {
         double d3 = this.K.field_1352 - arg1;
         double VoidPredicate3 = this.K.field_1351 - arg3;
         double Obf_37bd83b7 = this.K.field_1350 - arg5;
         double d6 = PDoubleOps * Obf_37bd83b7 - d2 * VoidPredicate3;
         double Obf_e9a65e8b = d2 * d3 - d0 * Obf_37bd83b7;
         double d8 = d0 * VoidPredicate3 - PDoubleOps * d3;
         double d9 = Math.sqrt(d6 * d6 + Obf_e9a65e8b * Obf_e9a65e8b + d8 * d8);
         if (d9 < 1.0E-8) {
            d6 = this.D.x;
            Obf_e9a65e8b = this.D.y;
            d8 = this.D.z;
            d9 = 1.0;
         }

         d6 /= d9 * 2.0;
         Obf_e9a65e8b /= d9 * 2.0;
         d8 /= d9 * 2.0;
         this.vertex(arg1 + d6 * arg13, arg3 + Obf_e9a65e8b * arg13, arg5 + d8 * arg13, arg17);
         this.vertex(arg7 + d6 * arg15, arg9 + Obf_e9a65e8b * arg15, arg11 + d8 * arg15, arg18);
         this.vertex(arg7 - d6 * arg15, arg9 - Obf_e9a65e8b * arg15, arg11 - d8 * arg15, arg18);
         this.vertex(arg1 - d6 * arg13, arg3 - Obf_e9a65e8b * arg13, arg5 - d8 * arg13, arg17);
      }
   }

   public void zAsVoid(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, double arg13, double arg15, int arg17, int arg18) {
      this.ZAsVoid(arg1, arg3, arg5, arg7, arg9, arg11, arg13 * 2.5, arg15 * 2.5, Obf_fb0f88b2.pAsInt(arg17, 0.07), Obf_fb0f88b2.pAsInt(arg18, 0.07));
      this.ZAsVoid(arg1, arg3, arg5, arg7, arg9, arg11, arg13 * 1.25, arg15 * 1.25, Obf_fb0f88b2.pAsInt(arg17, 0.3), Obf_fb0f88b2.pAsInt(arg18, 0.3));
      this.ZAsVoid(
         arg1,
         arg3,
         arg5,
         arg7,
         arg9,
         arg11,
         arg13 * 0.23,
         arg15 * 0.23,
         Obf_fb0f88b2.xAsInt(arg17, arg17 & 0xFF000000 | 16777215, 0.48),
         Obf_fb0f88b2.xAsInt(arg18, arg18 & 0xFF000000 | 16777215, 0.48)
      );
   }

   public void hAsVoid(RibbonCapacity.Type_v arg1, boolean arg2) {
      for (int i = 0; i < (arg2 ? 3 : 1); i++) {
         double d0 = !arg2 ? 1.0 : (i == 0 ? 2.5 : (i == 1 ? 1.25 : 0.23));

         for (int j = 1; j < arg1.B; j++) {
            class_243 class_243 = arg1.W[j - 1];
            class_243 class_243x = arg1.W[j];
            if (!(class_243.method_1025(this.K) > arg1.i) && !(class_243.method_1025(class_243x) < 1.0E-10)) {
               class_243 class_243xx = arg1.Q[j - 1];
               class_243 class_243xxx = arg1.Q[j];
               double PDoubleOps = class_243xx.field_1352 * d0;
               double d2 = class_243xx.field_1351 * d0;
               double d3 = class_243xx.field_1350 * d0;
               double VoidPredicate3 = class_243xxx.field_1352 * d0;
               double Obf_37bd83b7 = class_243xxx.field_1351 * d0;
               double d6 = class_243xxx.field_1350 * d0;
               int k = IntBitOperations(arg1.O[j - 1], i, arg2);
               int l = IntBitOperations(arg1.O[j], i, arg2);
               this.vertex(class_243.field_1352 + PDoubleOps, class_243.field_1351 + d2, class_243.field_1350 + d3, k);
               this.vertex(class_243x.field_1352 + VoidPredicate3, class_243x.field_1351 + Obf_37bd83b7, class_243x.field_1350 + d6, l);
               this.vertex(class_243x.field_1352 - VoidPredicate3, class_243x.field_1351 - Obf_37bd83b7, class_243x.field_1350 - d6, l);
               this.vertex(class_243.field_1352 - PDoubleOps, class_243.field_1351 - d2, class_243.field_1350 - d3, k);
            }
         }
      }
   }

   public void ChunkRegionHelper(RibbonCapacity.Type_v arg1, double arg2) {
      arg2 = Math.clamp(arg2, 0.0, 0.95);

      for (int i = 1; i < arg1.B; i++) {
         class_243 class_243 = arg1.W[i - 1];
         class_243 class_243x = arg1.W[i];
         if (!(class_243.method_1025(this.K) > arg1.i) && !(class_243.method_1025(class_243x) < 1.0E-10)) {
            class_243 class_243xx = arg1.Q[i - 1];
            class_243 class_243xxx = arg1.Q[i];
            int j = arg1.O[i - 1];
            int k = arg1.O[i];
            if (j >>> 24 != 0 || k >>> 24 != 0) {
               int l = j & 16777215;
               int i1 = k & 16777215;
               if (arg2 > 0.0) {
                  this.vertex(
                     class_243.field_1352 + class_243xx.field_1352 * arg2,
                     class_243.field_1351 + class_243xx.field_1351 * arg2,
                     class_243.field_1350 + class_243xx.field_1350 * arg2,
                     j
                  );
                  this.vertex(
                     class_243x.field_1352 + class_243xxx.field_1352 * arg2,
                     class_243x.field_1351 + class_243xxx.field_1351 * arg2,
                     class_243x.field_1350 + class_243xxx.field_1350 * arg2,
                     k
                  );
                  this.vertex(
                     class_243x.field_1352 - class_243xxx.field_1352 * arg2,
                     class_243x.field_1351 - class_243xxx.field_1351 * arg2,
                     class_243x.field_1350 - class_243xxx.field_1350 * arg2,
                     k
                  );
                  this.vertex(
                     class_243.field_1352 - class_243xx.field_1352 * arg2,
                     class_243.field_1351 - class_243xx.field_1351 * arg2,
                     class_243.field_1350 - class_243xx.field_1350 * arg2,
                     j
                  );
               }

               for (int j1 = -1; j1 <= 1; j1 += 2) {
                  double d0 = arg2 * j1;
                  this.vertex(
                     class_243.field_1352 + class_243xx.field_1352 * d0,
                     class_243.field_1351 + class_243xx.field_1351 * d0,
                     class_243.field_1350 + class_243xx.field_1350 * d0,
                     j
                  );
                  this.vertex(
                     class_243x.field_1352 + class_243xxx.field_1352 * d0,
                     class_243x.field_1351 + class_243xxx.field_1351 * d0,
                     class_243x.field_1350 + class_243xxx.field_1350 * d0,
                     k
                  );
                  this.vertex(
                     class_243x.field_1352 + class_243xxx.field_1352 * j1,
                     class_243x.field_1351 + class_243xxx.field_1351 * j1,
                     class_243x.field_1350 + class_243xxx.field_1350 * j1,
                     i1
                  );
                  this.vertex(
                     class_243.field_1352 + class_243xx.field_1352 * j1,
                     class_243.field_1351 + class_243xx.field_1351 * j1,
                     class_243.field_1350 + class_243xx.field_1350 * j1,
                     l
                  );
               }
            }
         }
      }
   }

   private static int IntBitOperations(int arg0, int arg1, boolean arg2) {
      if (!arg2) {
         return arg0;
      } else {
         return arg1 < 2 ? Obf_fb0f88b2.pAsInt(arg0, arg1 == 0 ? 0.07 : 0.3) : Obf_fb0f88b2.xAsInt(arg0, arg0 & 0xFF000000 | 16777215, 0.48);
      }
   }

   public void UAsVoid(class_10017 arg1, class_243 arg2, double arg3, double arg5, double arg7, int arg9, int arg10, boolean arg11) {
      Matrix4f matrix4f = CosmeticSubmissionHandler.dAsMatrix4f(arg1, this.e);
      if (matrix4f != null) {
         MatrixOpsBasic.JDoubleOps(this, matrix4f, arg3, arg5, arg7, arg9, arg10, arg11);
      } else {
         this.bAsVoid(arg2, arg3, arg5, arg9, arg10, arg11);
      }
   }

   public void bAsVoid(class_243 arg1, double arg2, double arg4, int arg6, int arg7, boolean arg8) {
      for (int idx = 0; idx < 64; idx++) {
         this.vertex(arg1.field_1352, arg1.field_1351 + arg4, arg1.field_1350, arg6);
         this.vertex(arg1.field_1352 + E[idx + 1] * arg2, arg1.field_1351, arg1.field_1350 + i[idx + 1] * arg2, arg7);
         this.vertex(arg1.field_1352 + E[idx] * arg2, arg1.field_1351, arg1.field_1350 + i[idx] * arg2, arg7);
         this.vertex(arg1.field_1352, arg1.field_1351 + arg4, arg1.field_1350, arg6);
      }

      if (arg8) {
         this.oAsVoid(arg1, arg2, 0.009, Obf_fb0f88b2.xAsInt(arg7, arg7 & 0xFF000000 | 16777215, 0.4));
      }
   }

   public void oAsVoid(class_243 arg1, double arg2, double arg4, int arg6) {
      this.bAsVoid(arg1.field_1352, arg1.field_1351, arg1.field_1350, arg2, arg4, arg6);
   }

   public void bAsVoid(double arg1, double arg3, double arg5, double arg7, double arg9, int arg11) {
      this.TextStyleHelper(arg1, arg3, arg5, arg7, arg9, arg11, 0.0, 1.0, 0.0);
   }

   public void TextStyleHelper(double arg1, double arg3, double arg5, double arg7, double arg9, int arg11, double arg12, double arg14, double arg16) {
      double d0 = Math.sqrt(arg12 * arg12 + arg14 * arg14 + arg16 * arg16);
      if (d0 < 1.0E-8) {
         arg12 = 0.0;
         arg14 = 1.0;
         arg16 = 0.0;
      } else {
         arg12 /= d0;
         arg14 /= d0;
         arg16 /= d0;
      }

      double PDoubleOps = Math.abs(arg14) > 0.95 ? 1.0 : -arg16;
      double d2 = 0.0;
      double d3 = Math.abs(arg14) > 0.95 ? 0.0 : arg12;
      double VoidPredicate3 = PDoubleOps * arg12 + d2 * arg14 + d3 * arg16;
      PDoubleOps -= arg12 * VoidPredicate3;
      d2 -= arg14 * VoidPredicate3;
      d3 -= arg16 * VoidPredicate3;
      double Obf_37bd83b7 = Math.sqrt(PDoubleOps * PDoubleOps + d2 * d2 + d3 * d3);
      PDoubleOps /= Obf_37bd83b7;
      d2 /= Obf_37bd83b7;
      d3 /= Obf_37bd83b7;
      double d6 = d2 * arg16 - d3 * arg14;
      double Obf_e9a65e8b = d3 * arg12 - PDoubleOps * arg16;
      double d8 = PDoubleOps * arg14 - d2 * arg12;
      class_4588 class_4588 = this.u.XAsVertexConsumer(f[this.B.ordinal()]);
      int premul = this.B == ParticleEmitterConfig.Type_g.PREMULTIPLIED_ALPHA ? 1 : 0;

      for (int j = 0; j < 4; j++) {
         double d9 = Math.max(0.0, arg7 + (j / 2.0 - 1.0) * arg9);
         double d10 = Math.max(0.0, arg7 + ((j + 1) / 2.0 - 1.0) * arg9);
         double d11 = j == 0 ? 0.0 : (j == 2 ? 1.0 : 0.22);
         double d12 = j == 3 ? 0.0 : (j == 1 ? 1.0 : 0.22);
         int k = Obf_fb0f88b2.pAsInt(arg11, d11);
         int l = Obf_fb0f88b2.pAsInt(arg11, d12);
         if (premul != 0) {
            k = JAsInt(k);
            l = JAsInt(l);
         }

         for (int i1 = 0; i1 < 64; i1++) {
            double d13 = PDoubleOps * E[i1] + d6 * i[i1];
            double d14 = d2 * E[i1] + Obf_e9a65e8b * i[i1];
            double d15 = d3 * E[i1] + d8 * i[i1];
            double d16 = PDoubleOps * E[i1 + 1] + d6 * i[i1 + 1];
            double d17 = d2 * E[i1 + 1] + Obf_e9a65e8b * i[i1 + 1];
            double d18 = d3 * E[i1 + 1] + d8 * i[i1 + 1];
            this.DAsVoid(class_4588, arg1 + d13 * d9, arg3 + d14 * d9, arg5 + d15 * d9, k);
            this.DAsVoid(class_4588, arg1 + d16 * d9, arg3 + d17 * d9, arg5 + d18 * d9, k);
            this.DAsVoid(class_4588, arg1 + d16 * d10, arg3 + d17 * d10, arg5 + d18 * d10, l);
            this.DAsVoid(class_4588, arg1 + d13 * d10, arg3 + d14 * d10, arg5 + d15 * d10, l);
         }
      }
   }

   public void IAsVoid(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, double arg13, int arg15) {
      IntBitOperations.XVoidOps(this.Q, arg7, arg9, arg11, arg13);

      for (int i = 0; i < IntBitOperations.uAsInt(); i++) {
         int j = IntBitOperations.lAsInt(this.Q, i, arg15);

         for (int k = 0; k < 4; k++) {
            int l = IntBitOperations.IntBitOperations(i, k) * 3;
            this.vertex(arg1 + this.Q[l], arg3 + this.Q[l + 1], arg5 + this.Q[l + 2], j);
         }
      }
   }

   public void Obf_863015af(double arg1, double arg3, double arg5, double arg7, double arg9, int arg11, int arg12, boolean arg13) {
      int i = arg13 ? arg12 * 2 : arg12;

      for (int j = 0; j < i; j++) {
         double d0 = arg9 + j * 3.141592653589793 * 2.0 / i;
         double PDoubleOps = arg9 + (j + 1) * 3.141592653589793 * 2.0 / i;
         double d2 = arg7 * (arg13 && j % 2 == 1 ? 0.4 : 1.0);
         double d3 = arg7 * (arg13 && (j + 1) % 2 == 1 ? 0.4 : 1.0);
         this.vertex(arg1, arg3, arg5, arg11);
         this.vertex(
            arg1 + this.D.x * Math.cos(d0) * d2 + this.h.x * Math.sin(d0) * d2,
            arg3 + this.D.y * Math.cos(d0) * d2 + this.h.y * Math.sin(d0) * d2,
            arg5 + this.D.z * Math.cos(d0) * d2 + this.h.z * Math.sin(d0) * d2,
            arg11
         );
         this.vertex(
            arg1 + this.D.x * Math.cos(PDoubleOps) * d3 + this.h.x * Math.sin(PDoubleOps) * d3,
            arg3 + this.D.y * Math.cos(PDoubleOps) * d3 + this.h.y * Math.sin(PDoubleOps) * d3,
            arg5 + this.D.z * Math.cos(PDoubleOps) * d3 + this.h.z * Math.sin(PDoubleOps) * d3,
            arg11
         );
         this.vertex(arg1, arg3, arg5, arg11);
      }
   }

   private static int JAsInt(int arg0) {
      double d0 = (arg0 >>> 24) / 255.0;
      return arg0 & 0xFF000000 | (int)((arg0 >> 16 & 0xFF) * d0) << 16 | (int)((arg0 >> 8 & 0xFF) * d0) << 8 | (int)((arg0 & 0xFF) * d0);
   }

   public void NAsVoid(class_1921 arg1, double arg2, double arg4, double arg6, double arg8, double arg10, int arg12) {
      class_4588 class_4588 = this.u.XAsVertexConsumer(arg1);
      double d0 = Math.cos(arg10);
      double PDoubleOps = Math.sin(arg10);

      for (int i = 0; i < 4; i++) {
         double d2 = i != 0 && i != 3 ? 1.0 : -1.0;
         double d3 = i < 2 ? -1.0 : 1.0;
         double VoidPredicate3 = (d2 * d0 - d3 * PDoubleOps) * arg8;
         double Obf_37bd83b7 = (d2 * PDoubleOps + d3 * d0) * arg8;
         class_4588.method_22918(
               this.H,
               (float)(arg2 - this.K.field_1352 + this.D.x * VoidPredicate3 + this.h.x * Obf_37bd83b7),
               (float)(arg4 - this.K.field_1351 + this.D.y * VoidPredicate3 + this.h.y * Obf_37bd83b7),
               (float)(arg6 - this.K.field_1350 + this.D.z * VoidPredicate3 + this.h.z * Obf_37bd83b7)
            )
            .method_22913((float)((d2 + 1.0) * 0.5), (float)((d3 + 1.0) * 0.5))
            .method_39415(arg12);
      }
   }

   public void QuaternionDoubleMath(double arg1, double arg3, double arg5, double arg7, double arg9, int arg11) {
      this.cAsVoid(arg1, arg3, arg5, arg7, arg9, arg11, ParticleEmitterEngine.Type_a.Star, 0.0, 0.0, 0.0);
   }

   public void cAsVoid(
      double arg1, double arg3, double arg5, double arg7, double arg9, int arg11, ParticleEmitterEngine.Type_a arg12, double arg13, double arg15, double arg17
   ) {
      this.hAsVoid(arg1, arg3, arg5, arg7, arg9, arg11, arg12, arg13, arg15, arg17, ParticleEmitterConfig.Type_i.ParticleEmitterConfig);
   }

   public void hAsVoid(
      double arg1,
      double arg3,
      double arg5,
      double arg7,
      double arg9,
      int arg11,
      ParticleEmitterEngine.Type_a arg12,
      double arg13,
      double arg15,
      double arg17,
      ParticleEmitterConfig.Type_i arg19
   ) {
      byte AuraEffectDispatcher = switch (arg12) {
         case Glow -> 0;
         case Circle -> 1;
         case Spark -> 2;
         case Star, Textured -> 3;
         case Diamond -> 4;
         case Shard, Triangle -> 5;
         case Petal -> 6;
         case Smoke -> 7;
         default -> 8;
      };
      double d0 = 1.0;
      if (arg12 == ParticleEmitterEngine.Type_a.Streak || arg12 == ParticleEmitterEngine.Type_a.Spark) {
         arg9 = Math.atan2(arg13 * this.h.x + arg15 * this.h.y + arg17 * this.h.z, arg13 * this.D.x + arg15 * this.D.y + arg17 * this.D.z);
         d0 = arg12 == ParticleEmitterEngine.Type_a.Streak ? 3.0 : 1.6;
      }

      class_4588 class_4588 = this.u.XAsVertexConsumer((this.C ? j : I)[arg19.ordinal()][this.B.ordinal()]);
      double PDoubleOps = Math.cos(arg9);
      double d2 = Math.sin(arg9);

      for (int i = 0; i < 4; i++) {
         double d3 = i != 0 && i != 3 ? 1.0 : -1.0;
         double VoidPredicate3 = i < 2 ? -1.0 : 1.0;
         double Obf_37bd83b7 = (d3 * d0 * PDoubleOps - VoidPredicate3 * d2) * arg7;
         double d6 = (d3 * d0 * d2 + VoidPredicate3 * PDoubleOps) * arg7;
         class_4588.method_22918(
               this.H,
               (float)(arg1 - this.K.field_1352 + this.D.x * Obf_37bd83b7 + this.h.x * d6),
               (float)(arg3 - this.K.field_1351 + this.D.y * Obf_37bd83b7 + this.h.y * d6),
               (float)(arg5 - this.K.field_1350 + this.D.z * Obf_37bd83b7 + this.h.z * d6)
            )
            .method_22913((float)((AuraEffectDispatcher + (d3 + 1.0) * 0.5) / 9.0), (float)((VoidPredicate3 + 1.0) * 0.5))
            .method_39415(arg11);
      }
   }

   public void gAsVoid(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, double arg13, double arg15, int arg17) {
      Ol.cAsVoid(c, arg7, arg9, arg11, arg13, arg15);
      class_4588 class_4588 = this.u.XAsVertexConsumer(m);

      for (int i = 0; i < 18; i++) {
         int j = Ol.UAsInt(c, i, arg17);

         for (int k = 0; k < 4; k++) {
            int l = Ol.LAsInt(i, k) * 3;
            class_4588.method_22918(
                  this.H, (float)(arg1 - this.K.field_1352 + c[l]), (float)(arg3 - this.K.field_1351 + c[l + 1]), (float)(arg5 - this.K.field_1350 + c[l + 2])
               )
               .method_22913((float)Ol.IAsDouble(i, k), (float)Ol.wAsDouble(i, k))
               .method_39415(j);
         }
      }
   }

   public void rAsVoid(class_243 arg1, double arg2, double arg4, double arg6, double arg8, int arg10, int arg11, double arg12) {
      int i = Math.clamp((long)((int)Math.ceil(Math.abs(arg8 - arg6) * 12.0)), 4, 96);

      for (int j = 0; j < i; j++) {
         double d0 = (double)j / i;
         double PDoubleOps = (double)(j + 1) / i;
         double d2 = arg6 + (arg8 - arg6) * d0;
         double d3 = arg6 + (arg8 - arg6) * PDoubleOps;
         int k = Obf_fb0f88b2.xAsInt(arg10, arg11, d0);
         int l = Obf_fb0f88b2.xAsInt(arg10, arg11, PDoubleOps);
         double VoidPredicate3 = arg1.field_1351 + Math.sin(d2 * 2.0) * arg12;
         double Obf_37bd83b7 = arg1.field_1351 + Math.sin(d3 * 2.0) * arg12;
         this.vertex(arg1.field_1352 + Math.cos(d2) * arg2, VoidPredicate3, arg1.field_1350 + Math.sin(d2) * arg2, k);
         this.vertex(arg1.field_1352 + Math.cos(d3) * arg2, Obf_37bd83b7, arg1.field_1350 + Math.sin(d3) * arg2, l);
         this.vertex(arg1.field_1352 + Math.cos(d3) * (arg2 + arg4), Obf_37bd83b7, arg1.field_1350 + Math.sin(d3) * (arg2 + arg4), Obf_fb0f88b2.pAsInt(l, 0.15));
         this.vertex(arg1.field_1352 + Math.cos(d2) * (arg2 + arg4), VoidPredicate3, arg1.field_1350 + Math.sin(d2) * (arg2 + arg4), Obf_fb0f88b2.pAsInt(k, 0.15));
      }
   }

   public void RenderKStage(class_243 arg1, double arg2, double arg4, int arg6) {
      for (int i = 0; i < 40; i++) {
         double d0 = i * 3.141592653589793 / 20.0;
         double PDoubleOps = (i + 1) * 3.141592653589793 / 20.0;
         this.vertex(arg1.field_1352 + Math.cos(d0) * arg2, arg1.field_1351, arg1.field_1350 + Math.sin(d0) * arg2, arg6);
         this.vertex(arg1.field_1352 + Math.cos(PDoubleOps) * arg2, arg1.field_1351, arg1.field_1350 + Math.sin(PDoubleOps) * arg2, arg6);
         this.vertex(arg1.field_1352 + Math.cos(PDoubleOps) * (arg2 + arg4), arg1.field_1351, arg1.field_1350 + Math.sin(PDoubleOps) * (arg2 + arg4), arg6);
         this.vertex(arg1.field_1352 + Math.cos(d0) * (arg2 + arg4), arg1.field_1351, arg1.field_1350 + Math.sin(d0) * (arg2 + arg4), arg6);
      }
   }

   static {
      RenderPipeline renderpipeline = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
         .withLocation(class_2960.method_60655("lunexsolutions", "cash"))
         .withFragmentShader(class_2960.method_60655("lunexsolutions", "particle/sprite"))
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withCull(true)
         .build();
      m = class_1921.method_75940(
         "lunex_cash",
         class_12247.method_75927(renderpipeline)
            .method_75934("Sampler0", class_2960.method_60655("lunexsolutions", "textures/particles/cash.png"))
            .method_75937()
            .method_75938()
      );

      for (ParticleEmitterConfig.Type_g ParticleEmitterConfig$type_g : ParticleEmitterConfig.Type_g.values()) {
         BlendFunction blendfunction = switch (ParticleEmitterConfig$type_g) {
            case ALPHA -> BlendFunction.TRANSLUCENT;
            case ADDITIVE -> BlendFunction.LIGHTNING;
            case PREMULTIPLIED_ALPHA -> BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA;
         };
         Builder builder = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
            .withLocation(class_2960.method_60655("lunexsolutions", "sprites_" + ParticleEmitterConfig$type_g.name().toLowerCase(Locale.ROOT)))
            .withFragmentShader(class_2960.method_60655("lunexsolutions", "particle/sprite"))
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withBlend(blendfunction)
            .withCull(false);
         if (ParticleEmitterConfig$type_g == ParticleEmitterConfig.Type_g.PREMULTIPLIED_ALPHA) {
            builder.withShaderDefine("PREMULTIPLIED");
         }

         RenderPipeline renderpipeline1 = builder.build();
         SoftParticlePipeline.WAsVoid(builder);
         RenderPipeline renderpipeline2 = builder.withLocation(
               class_2960.method_60655("lunexsolutions", "soft_sprites_" + ParticleEmitterConfig$type_g.name().toLowerCase(Locale.ROOT))
            )
            .build();

         for (ParticleEmitterConfig.Type_i ParticleEmitterConfig$type_i : ParticleEmitterConfig.Type_i.values()) {
            I[ParticleEmitterConfig$type_i.ordinal()][ParticleEmitterConfig$type_g.ordinal()] = class_1921.method_75940(
               "lunex_sprites_" + ParticleEmitterConfig$type_i + "_" + ParticleEmitterConfig$type_g,
               class_12247.method_75927(renderpipeline1)
                  .method_75934("Sampler0", class_2960.method_60655("lunexsolutions", "textures/particles/" + ParticleEmitterConfig$type_i.k))
                  .method_75937()
                  .method_75938()
            );
         }

         for (ParticleEmitterConfig.Type_i ParticleEmitterConfig$type_i : ParticleEmitterConfig.Type_i.values()) {
            j[ParticleEmitterConfig$type_i.ordinal()][ParticleEmitterConfig$type_g.ordinal()] = class_1921.method_75940(
               "lunex_soft_sprites_" + ParticleEmitterConfig$type_i + "_" + ParticleEmitterConfig$type_g,
               class_12247.method_75927(renderpipeline2)
                  .method_75934("Sampler0", class_2960.method_60655("lunexsolutions", "textures/particles/" + ParticleEmitterConfig$type_i.k))
                  .method_75937()
                  .method_75938()
            );
         }

         f[ParticleEmitterConfig$type_g.ordinal()] = class_1921.method_75940(
            "lunex_geometry_" + ParticleEmitterConfig$type_g,
            class_12247.method_75927(
                  RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
                     .withLocation(class_2960.method_60655("lunexsolutions", "geometry_" + ParticleEmitterConfig$type_g.name().toLowerCase(Locale.ROOT)))
                     .withBlend(blendfunction)
                     .withCull(false)
                     .build()
               )
               .method_75937()
               .method_75938()
         );
      }

      E = new double[65];
      i = new double[65];

      for (int idx = 0; idx <= 64; idx++) {
         E[idx] = Math.cos(idx * 3.141592653589793 / 32.0);
         i[idx] = Math.sin(idx * 3.141592653589793 / 32.0);
      }
   }
}

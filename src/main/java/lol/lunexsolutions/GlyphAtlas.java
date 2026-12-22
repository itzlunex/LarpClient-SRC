package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import net.minecraft.class_10799;
import net.minecraft.class_12075;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class GlyphAtlas {
   private static final class_1921 h = class_1921.method_75940(
      "lunex_glyphs",
      class_12247.method_75927(
            RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
               .withLocation(class_2960.method_60655("lunexsolutions", "lunex/glyphs"))
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .withCull(false)
               .build()
         )
         .method_75938()
   );
   private static final class_1921 b = class_1921.method_75940(
      "lunex_pearls",
      class_12247.method_75927(
            RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
               .withLocation(class_2960.method_60655("lunexsolutions", "lunex/pearls"))
               .withFragmentShader(class_2960.method_60655("lunexsolutions", "lunex/pearl"))
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.LIGHTNING)
               .withCull(false)
               .build()
         )
         .method_75934("Sampler0", class_2960.method_60655("lunexsolutions", "shaders/lunex/pearl_bloom.png"))
         .method_75938()
   );
   private static final int[] S = new int[]{-1, 1, 1, -1};
   private static final int[] V = new int[]{1, 1, -1, -1};
   private static int M = -1;
   private final EffectDrawBuffers R;
   private final Matrix4f r;
   private final class_243 l;
   private final Vector3f j;
   private final Vector3f X;

   public GlyphAtlas(class_4587 arg1, EffectDrawBuffers arg2, class_12075 arg3) {
      if (M != BloomQuality.J) {
         WorldLabelLayout.DAsVoid(h.method_73243());
         WorldLabelLayout.DAsVoid(PetGeometryBuilder.method_73243());
         M = BloomQuality.J;
      }

      this.R = arg2;
      this.r = arg1.method_23760().method_23761();
      this.l = arg3.field_63078;
      this.j = new Vector3f(1.0F, 0.0F, 0.0F).rotate(arg3.field_63081);
      this.X = new Vector3f(0.0F, 1.0F, 0.0F).rotate(arg3.field_63081);
   }

   private void ItemStackHelper(class_4588 arg1, double arg2, double arg4, double arg6, int arg8) {
      arg1.method_22918(this.r, (float)(arg2 - this.l.field_1352), (float)(arg4 - this.l.field_1351), (float)(arg6 - this.l.field_1350)).method_39415(arg8);
   }

   public void aAsVoid(class_243 arg1, class_243 arg2, double arg3, int arg5, int arg6) {
      double d0 = arg2.field_1352 + -arg1.field_1352;
      double PDoubleOps = arg2.field_1351 + -arg1.field_1351;
      double d2 = arg2.field_1350 + -arg1.field_1350;
      if (!(d0 * d0 + PDoubleOps * PDoubleOps + d2 * d2 < 1.0E-10)) {
         double d3 = this.l.field_1352 + -arg1.field_1352;
         double VoidPredicate3 = this.l.field_1351 + -arg1.field_1351;
         double Obf_37bd83b7 = this.l.field_1350 + -arg1.field_1350;
         double d6 = PDoubleOps * Obf_37bd83b7 - d2 * VoidPredicate3;
         double Obf_e9a65e8b = d2 * d3 - d0 * Obf_37bd83b7;
         double d8 = d0 * VoidPredicate3 - PDoubleOps * d3;
         if (d6 * d6 + Obf_e9a65e8b * Obf_e9a65e8b + d8 * d8 < 1.0E-10) {
            d6 = this.j.x;
            Obf_e9a65e8b = this.j.y;
            d8 = this.j.z;
         }

         double d9 = Math.sqrt(d6 * d6 + Obf_e9a65e8b * Obf_e9a65e8b + d8 * d8);
         if (d9 < 9.999999747378752E-6) {
            d8 = 0.0;
            Obf_e9a65e8b = 0.0;
            d6 = 0.0;
         } else {
            d6 /= d9;
            Obf_e9a65e8b /= d9;
            d8 /= d9;
         }

         double d10 = arg3 * 0.5;
         d6 *= d10;
         Obf_e9a65e8b *= d10;
         d8 *= d10;
         class_4588 class_4588 = this.R.XAsVertexConsumer(h);
         this.ItemStackHelper(class_4588, arg1.field_1352 + d6, arg1.field_1351 + Obf_e9a65e8b, arg1.field_1350 + d8, arg5);
         this.ItemStackHelper(class_4588, arg2.field_1352 + d6, arg2.field_1351 + Obf_e9a65e8b, arg2.field_1350 + d8, arg6);
         this.ItemStackHelper(class_4588, arg2.field_1352 + -d6, arg2.field_1351 + -Obf_e9a65e8b, arg2.field_1350 + -d8, arg6);
         this.ItemStackHelper(class_4588, arg1.field_1352 + -d6, arg1.field_1351 + -Obf_e9a65e8b, arg1.field_1350 + -d8, arg5);
      }
   }

   public void aAsVoid(class_243 arg1, double arg2, int arg4) {
      class_4588 class_4588 = this.R.XAsVertexConsumer(b);
      float f = (float)(arg2 * 0.5);

      for (int i = 0; i < 4; i++) {
         float f1 = (float)(arg1.field_1352 - this.l.field_1352) + (this.j.x * S[i] + this.X.x * V[i]) * f;
         float f2 = (float)(arg1.field_1351 - this.l.field_1351) + (this.j.y * S[i] + this.X.y * V[i]) * f;
         float f3 = (float)(arg1.field_1350 - this.l.field_1350) + (this.j.z * S[i] + this.X.z * V[i]) * f;
         class_4588.method_22918(this.r, f1, f2, f3).method_22913(S[i] < 0 ? 0.0F : 1.0F, V[i] < 0 ? 0.0F : 1.0F).method_39415(arg4);
      }
   }
}

package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_2960;

public final class SnowflakeRenderer {
   private static int v = -1;
   private static final class_1921 N = class_1921.method_75940(
      "lunex_snowflakes",
      class_12247.method_75927(
            RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
               .withLocation(class_2960.method_60655("lunexsolutions", "snowflakes"))
               .withFragmentShader(class_2960.method_60655("lunexsolutions", "particle/snow"))
               .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthWrite(false)
               .withBlend(BlendFunction.TRANSLUCENT)
               .withCull(false)
               .build()
         )
         .method_75934("Sampler0", class_2960.method_60655("lunexsolutions", "textures/particles/effects.png"))
         .method_75937()
         .method_75938()
   );

   public static class_1921 VAsRenderLayer() {
      if (v != BloomQuality.J) {
         WorldLabelLayout.DAsVoid(Aura.method_73243());
         v = BloomQuality.J;
      }

      return N;
   }

   private SnowflakeRenderer() {
   }
}

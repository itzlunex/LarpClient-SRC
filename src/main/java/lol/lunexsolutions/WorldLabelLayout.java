package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_290;
import net.minecraft.class_2960;

public final class WorldLabelLayout {
   public static final RenderPipeline g = RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
      .withLocation(class_2960.method_60655("lunexsolutions", "world"))
      .build();
   public static final RenderPipeline c = BAsRenderPipeline("horizontal", "blur_h", false);
   public static final RenderPipeline B = BAsRenderPipeline("vertical", "blur_v", false);
   public static final RenderPipeline u = BAsRenderPipeline("copy", "copy", false);
   public static final RenderPipeline N = BAsRenderPipeline("composite", "bloom", true);

   private static RenderPipeline BAsRenderPipeline(String arg0, String arg1, boolean arg2) {
      Builder builder = RenderPipeline.builder(new Snippet[0]).withSampler("Source");
      if (!arg1.equals("copy")) {
         builder.withUniform("PostParameters", class_10789.field_60031);
      }

      if (arg2) {
         builder.withBlend(BlendFunction.ADDITIVE);
      }

      return builder.withLocation(class_2960.method_60655("lunexsolutions", arg0))
         .withVertexShader(class_2960.method_60655("lunexsolutions", "post/fullscreen"))
         .withFragmentShader(class_2960.method_60655("lunexsolutions", "post/" + arg1))
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
   }

   public static Builder GAsRenderPipeline_Builder(RenderPipeline arg0) {
      Builder builder = RenderPipeline.builder(new Snippet[0])
         .withVertexShader(arg0.getVertexShader())
         .withFragmentShader(arg0.getFragmentShader())
         .withVertexFormat(arg0.getVertexFormat(), arg0.getVertexFormatMode())
         .withDepthTestFunction(arg0.getDepthTestFunction())
         .withDepthWrite(arg0.isWriteDepth())
         .withColorWrite(arg0.isWriteColor(), arg0.isWriteAlpha())
         .withCull(arg0.isCull())
         .withPolygonMode(arg0.getPolygonMode())
         .withColorLogic(arg0.getColorLogic())
         .withDepthBias(arg0.getDepthBiasScaleFactor(), arg0.getDepthBiasConstant());
      arg0.getBlendFunction().ifPresentOrElse(builder::withBlend, builder::withoutBlend);
      arg0.getSamplers().forEach(builder::withSampler);

      for (UniformDescription uniformdescription : arg0.getUniforms()) {
         if (uniformdescription.textureFormat() == null) {
            builder.withUniform(uniformdescription.name(), uniformdescription.type());
         } else {
            builder.withUniform(uniformdescription.name(), uniformdescription.type(), uniformdescription.textureFormat());
         }
      }

      arg0.getShaderDefines().comp_3104().forEach(builder::withShaderDefine);
      arg0.getShaderDefines().comp_3103().forEach((var1xx, arg2) -> builder.withShaderDefine(var1xx, Float.parseFloat(arg2)));
      return builder;
   }

   public static void DAsVoid(RenderPipeline arg0) {
      if (!RenderSystem.getDevice().precompilePipeline(arg0).isValid()) {
         throw new IllegalStateException(
            "Pipeline "
               + arg0.getLocation()
               + " failed; shader="
               + arg0.getFragmentShader()
               + "; diagnostics="
               + RenderSystem.getDevice().getLastDebugMessages()
         );
      }
   }
}

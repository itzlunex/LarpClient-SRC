package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class PumpkinRenderer {
   private static final String d = "models/halloween/pumpkin/";
   private static final class_1921 V = DAsRenderLayer(false);
   private static final class_1921 x = DAsRenderLayer(true);
   private static PumpkinMeshReader.Type_u Q;
   private static long s = -1L;

   private static class_2960 oAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   private static class_1921 DAsRenderLayer(boolean arg0) {
      RenderPipeline renderpipeline = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
         .withLocation(oAsIdentifier(arg0 ? "pumpkin_emission" : "pumpkin"))
         .withFragmentShader(oAsIdentifier("particle/sprite"))
         .withShaderDefine("DITHER_FADE")
         .withVertexFormat(class_290.field_1575, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(!arg0)
         .withBlend(arg0 ? BlendFunction.LIGHTNING : BlendFunction.TRANSLUCENT)
         .withCull(true)
         .build();
      return class_1921.method_75940(
         arg0 ? "lunex_pumpkin_emission" : "lunex_pumpkin",
         class_12247.method_75927(renderpipeline)
            .method_75934("Sampler0", oAsIdentifier("models/halloween/pumpkin/" + (arg0 ? "emission.png" : "albedo.png")))
            .method_75938()
      );
   }

   public static void GenericVoidOps() {
      if (Q == null || s != BloomQuality.J) {
         Q = null;

         try (InputStream inputstream = class_310.method_1551()
               .method_1478()
               .getResourceOrThrow(oAsIdentifier("models/halloween/pumpkin/mesh.bin"))
               .method_14482()) {
            class_3300 class_3300 = class_310.method_1551().method_1478();
            class_3300.getResourceOrThrow(oAsIdentifier("models/halloween/pumpkin/albedo.png"));
            class_3300.getResourceOrThrow(oAsIdentifier("models/halloween/pumpkin/emission.png"));
            PumpkinMeshReader.Type_u pumpkinmeshreader$type_u = PumpkinMeshReader.XAsA7_Type_u(inputstream);
            WorldLabelLayout.DAsVoid(FontPreset.method_73243());
            WorldLabelLayout.DAsVoid(x.method_73243());
            Q = pumpkinmeshreader$type_u;
            s = BloomQuality.J;
            ClientLog.XVoidOps(
               "Halloween",
               "Intact pumpkin ready: {} original triangles, {} static mesh groups, generation={}",
               pumpkinmeshreader$type_u.triangles(),
               pumpkinmeshreader$type_u.chunks().size(),
               s
            );
         } catch (IOException ioexception) {
            throw new IllegalStateException("Halloween pumpkin asset failed; existing cosmetic quarantine retries after resource reload", ioexception);
         }
      }
   }

   public static void gAsVoid(class_4587 arg0, EffectDrawBuffers arg1, HalloweenShockwaveGeometry.Type_k arg2, class_243 arg3, boolean arg4) {
      if (Q != null && s == BloomQuality.J && arg2.pumpkin() != null) {
         if (!arg4) {
            VAsVoid(arg0, arg1, arg2, arg3, false);
         }

         VAsVoid(arg0, arg1, arg2, arg3, true);
      }
   }

   private static void VAsVoid(class_4587 arg0, EffectDrawBuffers arg1, HalloweenShockwaveGeometry.Type_k arg2, class_243 arg3, boolean arg4) {
      class_4588 class_4588 = arg1.XAsVertexConsumer(arg4 ? x : V);
      Matrix4f matrix4f = new Matrix4f(arg0.method_23760().method_23761()).mul(HalloweenShockwaveGeometry.JAsMatrix4f(arg2, arg3));

      for (int i = 0; i < Q.chunks().size(); i++) {
         PumpkinMeshReader.Type_l pumpkinmeshreader$type_l = Q.chunks().get(i);
         float[] afloat = pumpkinmeshreader$type_l.vertices();
         int[] aint = pumpkinmeshreader$type_l.colors();

         for (int j = 0; j < aint.length; j++) {
            int k = j * 5;
            int l = Obf_fb0f88b2.Obf_fb0f88b2(arg4 ? -9416661 : aint[j], arg2.pumpkin().alpha());
            class_4588.method_22918(matrix4f, afloat[k], afloat[k + 1], afloat[k + 2]).method_22913(afloat[k + 3], afloat[k + 4]).method_39415(l);
         }

         Obf_258fd3b6.ItemStackHelper(arg4 ? "Halloween pumpkin emission triangles" : "Halloween pumpkin triangles", pumpkinmeshreader$type_l.triangles());
      }
   }

   private PumpkinRenderer() {
   }
}

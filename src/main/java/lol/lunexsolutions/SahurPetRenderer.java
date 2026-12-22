package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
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
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;

public final class SahurPetRenderer {
   public static final String y = "Tung Tung Tung Sahur";
   private static final class_2960 X = class_2960.method_60655("lunexsolutions", "models/pets/sahur/mesh.bin");
   private static final class_1921 K = QAsRenderLayer(false);
   private static final class_1921 m = QAsRenderLayer(true);
   private static SahurMeshReader.Type_u g;
   private static long t = -1L;
   private static long N = -1L;

   private static class_1921 QAsRenderLayer(boolean arg0) {
      Builder builder = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
         .withLocation(class_2960.method_60655("lunexsolutions", arg0 ? "sahur_strike" : "sahur_pet"))
         .withFragmentShader(class_2960.method_60655("lunexsolutions", "particle/sprite"))
         .withVertexFormat(class_290.field_1575, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withoutBlend()
         .withCull(true);
      if (arg0) {
         builder.withShaderDefine("DITHER_FADE");
      }

      return class_1921.method_75940(
         arg0 ? "lunex_sahur_strike" : "lunex_sahur_pet",
         class_12247.method_75927(builder.build())
            .method_75934("Sampler0", class_2960.method_60655("lunexsolutions", "models/pets/sahur/albedo.png"))
            .method_75938()
      );
   }

   public static boolean SAsBoolean() {
      return g != null && t == BloomQuality.J;
   }

   public static SahurMeshReader.Type_u TAsAo_Type_u() {
      if (!SAsBoolean()) {
         throw new IllegalStateException("Sahur asset is not prepared");
      } else {
         return g;
      }
   }

   public static void bAsVoid() {
      if (g == null || t != BloomQuality.J) {
         g = null;

         try (InputStream inputstream = class_310.method_1551().method_1478().getResourceOrThrow(X).method_14482()) {
            SahurMeshReader.Type_u sahurmeshreader$type_u = SahurMeshReader.sAsAo_Type_u(inputstream);
            WorldLabelLayout.DAsVoid(K.method_73243());
            g = sahurmeshreader$type_u;
            t = BloomQuality.J;
            ClientLog.XVoidOps("Sahur", "Static mesh ready: {} triangles, resource generation {}", PetOrbitPath.triangles(), t);
         } catch (IOException ioexception) {
            throw new IllegalStateException("Sahur asset load failed; reload resources to retry", ioexception);
         }
      }
   }

   public static void PlayerActionHandler() {
      bAsVoid();
      if (N != BloomQuality.J) {
         WorldLabelLayout.DAsVoid(PetShadowBaker.method_73243());
         N = BloomQuality.J;
      }
   }

   public static void AAsVoid(EffectGeometryRenderer arg0, class_243 arg1, Quaternionfc arg2, float arg3) {
      if (SAsBoolean()) {
         arg0.oAsVoid(K, arg1, arg2, arg3, PetOrbitPath.vertices(), PetOrbitPath.colors());
         Obf_258fd3b6.ItemStackHelper("Sahur triangles", PetOrbitPath.triangles());
      }
   }

   public static void JDoubleOps(class_4587 arg0, EffectDrawBuffers arg1, Matrix4f arg2) {
      if (SAsBoolean()) {
         Matrix4f matrix4f = new Matrix4f(arg0.method_23760().method_23761()).mul(arg2);
         EffectGeometryRenderer.GenericVoidOps(arg1, K, matrix4f, PetOrbitPath.vertices(), PetOrbitPath.colors());
         Obf_258fd3b6.ItemStackHelper("Sahur triangles", PetOrbitPath.triangles());
      }
   }

   public static void qAsVoid(class_4587 arg0, EffectDrawBuffers arg1, Matrix4f arg2, float[] arg3, int[] arg4) {
      if (SAsBoolean()) {
         Matrix4f matrix4f = new Matrix4f(arg0.method_23760().method_23761()).mul(arg2);
         EffectGeometryRenderer.GenericVoidOps(arg1, K, matrix4f, arg3, arg4);
         Obf_258fd3b6.ItemStackHelper("Sahur triangles", arg4.length / 3);
      }
   }

   public static void QAsVoid(class_4587 arg0, EffectDrawBuffers arg1, Matrix4f arg2, float[] arg3, int[] arg4, double arg5) {
      if (SAsBoolean() && !(arg5 <= 0.001)) {
         Matrix4f matrix4f = new Matrix4f(arg0.method_23760().method_23761()).mul(arg2);
         class_4588 class_4588 = arg1.XAsVertexConsumer(m);

         for (int i = 0; i < arg4.length; i++) {
            int j = i * 5;
            class_4588.method_22918(matrix4f, arg3[j], arg3[j + 1], arg3[j + 2]).method_22913(arg3[j + 3], arg3[j + 4]).method_39415(Obf_fb0f88b2.pAsInt(arg4[i], arg5));
         }

         Obf_258fd3b6.ItemStackHelper("Sahur triangles", arg4.length / 3);
      }
   }

   private SahurPetRenderer() {
   }
}

package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;

public final class BitcoinPetMesh {
   public static final String J = "Bitcoin";
   public static final double z = 0.6;
   public static final double R = 1.6;
   public static final int K = -552166;
   private static final String v = "models/pets/";
   private static final RenderPipeline T = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
      .withLocation(KAsIdentifier("bitcoin_pet"))
      .withFragmentShader(KAsIdentifier("particle/sprite"))
      .withVertexFormat(class_290.field_1575, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withoutBlend()
      .withCull(true)
      .build();
   public static final List<BitcoinPetMesh.Type_w> h = List.of(
      gAsBy_Type_w("Bitcoin", "bitcoin", 0.6, -552166),
      gAsBy_Type_w("Solana", "solana", 0.6, -6732289),
      gAsBy_Type_w("Ethereum", "ethereum", 0.6, -10322198),
      gAsBy_Type_w("Litecoin", "litecoin", 0.6, -13345379)
   );
   private static BitcoinMeshReader.Type_g V;
   private static long I = -1L;
   private static long N = -1L;

   private static class_2960 KAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   private static BitcoinPetMesh.Type_w gAsBy_Type_w(String arg0, String arg1, double arg2, int arg4) {
      return new BitcoinPetMesh.Type_w(
         arg0,
         arg1,
         arg2,
         arg4,
         class_1921.method_75940(
            "lunex_" + arg1 + "_pet", class_12247.method_75927(T).method_75934("Sampler0", KAsIdentifier("models/pets/" + arg1 + "/albedo.png")).method_75938()
         ),
         arg0 + " triangles"
      );
   }

   public static BitcoinPetMesh.Type_w AAsBy_Type_w(String arg0) {
      for (BitcoinPetMesh.Type_w bitcoinpetmesh$type_w : h) {
         if (bitcoinpetmesh$type_w.style().equals(arg0)) {
            return bitcoinpetmesh$type_w;
         }
      }

      return null;
   }

   public static boolean NAsBoolean() {
      return V != null && I == BloomQuality.J;
   }

   public static void hAsVoid() {
      if (!NAsBoolean()) {
         V = null;
         class_3300 class_3300 = class_310.method_1551().method_1478();

         try (InputStream inputstream = class_3300.getResourceOrThrow(KAsIdentifier("models/pets/bitcoin/mesh.bin")).method_14482()) {
            for (BitcoinPetMesh.Type_w bitcoinpetmesh$type_w : h) {
               class_3300.getResourceOrThrow(KAsIdentifier("models/pets/" + bitcoinpetmesh$type_w.folder() + "/albedo.png"));
            }

            BitcoinMeshReader.Type_g bitcoinmeshreader$type_g = BitcoinMeshReader.SAsQ6_Type_g(inputstream);
            WorldLabelLayout.DAsVoid(T);
            V = bitcoinmeshreader$type_g;
            I = BloomQuality.J;
            ClientLog.XVoidOps("Pets", "Crypto coins ready: {} faces, {} triangles, resource generation {}", h.size(), FontPreset.triangles(), I);
         } catch (IOException ioexception) {
            throw new IllegalStateException("Crypto coin asset load failed; reload resources to retry", ioexception);
         }
      }
   }

   public static boolean nAsBoolean(String arg0) {
      if (NAsBoolean()) {
         return true;
      } else if (N == BloomQuality.J) {
         return false;
      } else {
         try {
            hAsVoid();
            return true;
         } catch (RuntimeException runtimeexception) {
            N = BloomQuality.J;
            ClientLog.lAsVoid(arg0, "Crypto coins unavailable; using fallback until resource reload", runtimeexception);
            return false;
         }
      }
   }

   public static BitcoinMeshReader.Type_g TAsQ6_Type_g() {
      return NAsBoolean() ? V : null;
   }

   public static void rAsVoid(EffectGeometryRenderer arg0, BitcoinPetMesh.Type_w arg1, Matrix4f arg2) {
      if (NAsBoolean()) {
         arg0.TextStyleHelper(arg1.type(), arg2, FontPreset.vertices(), FontPreset.colors());
         Obf_258fd3b6.ItemStackHelper(arg1.profile(), FontPreset.triangles());
      }
   }

   public static void uAsVoid(EffectGeometryRenderer arg0, BitcoinPetMesh.Type_w arg1, class_243 arg2, Quaternionfc arg3, float arg4) {
      if (NAsBoolean()) {
         arg0.oAsVoid(arg1.type(), arg2, arg3, arg4, FontPreset.vertices(), FontPreset.colors());
         Obf_258fd3b6.ItemStackHelper(arg1.profile(), FontPreset.triangles());
      }
   }

   private BitcoinPetMesh() {
   }

   public record Type_w(String style, String folder, double scale, int spark, class_1921 type, String profile) {
   }
}

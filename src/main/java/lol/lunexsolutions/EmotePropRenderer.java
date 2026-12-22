package lol.lunexsolutions;

import lol.lunexsolutions.module.Emotes;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_638;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class EmotePropRenderer {
   private static final String Y = "models/emotes/";
   private static final float z = 0.86F;
   private static final float f = 2.25F;
   private static final float t = 0.05F;
   private static final int l = 9;
   private static final RenderPipeline L = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
      .withLocation(AAsIdentifier("emote_prop"))
      .withFragmentShader(AAsIdentifier("particle/sprite"))
      .withVertexFormat(class_290.field_1575, class_5596.field_27379)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withoutBlend()
      .withCull(true)
      .build();
   private static final Map<String, EmotePropRenderer.Type_w> g = new HashMap<>();
   private static final Map<String, class_1921> V = new HashMap<>();
   private static EmotePropRenderer.Type_z N;

   private static class_2960 AAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   private EmotePropRenderer() {
   }

   public static void lAsVoid() {
      N = null;
   }

   private static EmotePropRenderer.Type_w mAsBs_Type_w(String arg0) {
      EmotePropRenderer.Type_w emoteproprenderer$type_w = PetOrbitPath.get(arg0);
      if (emoteproprenderer$type_w != null && emoteproprenderer$type_w.V == BloomQuality.J) {
         return emoteproprenderer$type_w;
      } else {
         class_3300 class_3300 = class_310.method_1551().method_1478();
         class_2960 class_2960 = AAsIdentifier("models/emotes/" + arg0 + "/albedo.png");

         try {
            EmotePropRenderer.Type_w emoteproprenderer$type_w1;
            try (InputStream inputstream = class_3300.getResourceOrThrow(AAsIdentifier("models/emotes/" + arg0 + "/mesh.bin")).method_14482()) {
               class_3300.getResourceOrThrow(class_2960);
               PropMeshReader.Type_a propmeshreader$type_a = PropMeshReader.dAsNj_Type_a(inputstream);
               if (propmeshreader$type_a.parts().size() != 2) {
                  throw new IOException("Prop needs a body and a wheel part");
               }

               WorldLabelLayout.DAsVoid(L);
               class_1921 class_1921 = FontPreset.computeIfAbsent(
                  arg0,
                  var1x -> net.minecraft.class_1921.method_75940("lunex_emote_prop_" + var1x, class_12247.method_75927(L).method_75934("Sampler0", class_2960).method_75938())
               );
               emoteproprenderer$type_w = new EmotePropRenderer.Type_w(propmeshreader$type_a, class_1921, BloomQuality.J);
               PetOrbitPath.put(arg0, emoteproprenderer$type_w);
               ClientLog.GenericVoidOps(
                  "Emotes", "Prop {} ready: {} triangles, resource generation {}", arg0, propmeshreader$type_a.triangles(), emoteproprenderer$type_w.V
               );
               emoteproprenderer$type_w1 = emoteproprenderer$type_w;
            }

            return emoteproprenderer$type_w1;
         } catch (IOException ioexception) {
            throw new IllegalStateException("Emote prop " + arg0 + " failed to load; reload resources to retry", ioexception);
         }
      }
   }

   public static void iAsVoid(float arg0) {
      N = null;
      Emotes.Type_d emotes$type_d = Emotes.rAsEmotes_Type_d(arg0);
      if (emotes$type_d != null) {
         float f = emotes$type_d.track()[6] * emotes$type_d.fade() * emotes$type_d.avatarScale();
         float f1 = Math.min(1.0F, emotes$type_d.age() / 9.0F);
         float f2 = emotes$type_d.stopping() ? Math.min(1.0F, emotes$type_d.stopAge() / 4.0F) : f1;
         float f3 = emotes$type_d.stopping() ? (1.0F - f2) * 0.45F : (f1 < 1.0F ? (1.0F - f1) * (1.0F - f1) * 0.55F : 0.0F);
         if (!(f < 0.001F) || !(f3 <= 0.0F)) {
            EmotePropRenderer.Type_w emoteproprenderer$type_w = mAsBs_Type_w(emotes$type_d.prop());
            float[] afloat = emotes$type_d.track();
            Quaternionf quaternionf = new Quaternionf().rotationY((float)Math.toRadians(180.0F - emotes$type_d.facing()));
            Quaternionf quaternionf1 = new Quaternionf(quaternionf).rotateY(afloat[4]);
            Quaternionf quaternionf2 = new Quaternionf(quaternionf1).rotateZ(afloat[5]).rotateX(afloat[3]);
            Vector3f vector3f = quaternionf.transform(new Vector3f(afloat[0] * f, 0.0F, afloat[2] * f));
            class_243 class_243 = emotes$type_d.feet().method_1031(vector3f.x, vector3f.y, vector3f.z);
            Vector3f vector3f1 = quaternionf1.transform(new Vector3f(0.0F, afloat[1] * f, 0.0F));
            class_638 class_638 = class_310.method_1551().field_1687;
            int i = 15;
            if (class_638 != null) {
               class_2338 class_2338 = net.minecraft.class_2338.method_49637(class_243.field_1352, class_243.field_1351 + 1.2, class_243.field_1350);
               i = class_638.method_22335(class_2338, class_638.method_8594());
            }

            yAsVoid(emoteproprenderer$type_w, i);
            N = new EmotePropRenderer.Type_z(
               emoteproprenderer$type_w,
               class_243,
               quaternionf1,
               quaternionf2,
               class_243.method_1031(vector3f1.x, vector3f1.y, vector3f1.z),
               f,
               Math.clamp(0.42F - afloat[1] * 0.9F, 0.0F, 0.5F) * Math.min(1.0F, f),
               0.55F + 1.9F * f2,
               f3
            );
         }
      }
   }

   private static void yAsVoid(EmotePropRenderer.Type_w arg0, int arg1) {
      if (arg0.N != arg1) {
         float f = 0.22F + 0.78F * (float)Math.pow(arg1 / 15.0, 1.3);

         for (int i = 0; i < arg0.S.length; i++) {
            int[] aint = arg0.Z.parts().get(i).colors();
            int[] aint1 = arg0.S[i];

            for (int j = 0; j < aint.length; j++) {
               int k = Math.round((aint[j] & 0xFF) * f);
               aint1[j] = 0xFF000000 | k << 16 | k << 8 | k;
            }
         }

         arg0.N = arg1;
      }
   }

   public static void AAsVoid(EffectGeometryRenderer arg0, boolean arg1) {
      EmotePropRenderer.Type_z emoteproprenderer$type_z = N;
      if (emoteproprenderer$type_z != null && !arg1) {
         if (emoteproprenderer$type_z.puffAlpha > 0.0F) {
            arg0.bAsVoid(
               emoteproprenderer$type_z.ground.field_1352,
               emoteproprenderer$type_z.ground.field_1351 + 0.02,
               emoteproprenderer$type_z.ground.field_1350,
               1.1 * emoteproprenderer$type_z.puff,
               0.5 + 0.4 * emoteproprenderer$type_z.puff,
               Obf_fb0f88b2.Obf_fb0f88b2(-1446155, emoteproprenderer$type_z.puffAlpha)
            );
            arg0.bAsVoid(
               emoteproprenderer$type_z.ground.field_1352,
               emoteproprenderer$type_z.ground.field_1351 + 0.03,
               emoteproprenderer$type_z.ground.field_1350,
               0.6 * emoteproprenderer$type_z.puff,
               0.35,
               Obf_fb0f88b2.Obf_fb0f88b2(-1, emoteproprenderer$type_z.puffAlpha * 0.7)
            );
         }

         if (!(emoteproprenderer$type_z.scale < 0.001F)) {
            if (emoteproprenderer$type_z.shadow > 0.0F) {
               mAsVoid(arg0, emoteproprenderer$type_z);
            }

            List list = emoteproprenderer$type_z.prop.Z.parts();
            arg0.oAsVoid(
               emoteproprenderer$type_z.prop.y,
               emoteproprenderer$type_z.bodyOrigin,
               emoteproprenderer$type_z.bodyRotation,
               emoteproprenderer$type_z.scale,
               ((PropMeshReader.Type_h)list.get(0)).vertices(),
               emoteproprenderer$type_z.prop.S[0]
            );
            arg0.oAsVoid(
               emoteproprenderer$type_z.prop.y,
               emoteproprenderer$type_z.ground,
               emoteproprenderer$type_z.carRotation,
               emoteproprenderer$type_z.scale,
               ((PropMeshReader.Type_h)list.get(1)).vertices(),
               emoteproprenderer$type_z.prop.S[1]
            );
            Obf_258fd3b6.ItemStackHelper("Emote prop triangles", emoteproprenderer$type_z.prop.Z.triangles());
         }
      }
   }

   private static void mAsVoid(EffectGeometryRenderer arg0, EmotePropRenderer.Type_z arg1) {
      float f = 0.32F * arg1.scale;
      float f1 = 0.86F * arg1.scale;
      float f2 = 2.25F * arg1.scale;
      float f3 = 0.05F * arg1.scale;
      int i = Obf_fb0f88b2.Obf_fb0f88b2(-16777216, arg1.shadow);
      byte AuraEffectDispatcher = 0;
      float[][] afloat = new float[][]{{-f1, f3 - f2}, {f1, f3 - f2}, {f1, f3 + f2}, {-f1, f3 + f2}};
      float[][] afloat1 = new float[][]{{-f1 - f, f3 - f2 - f}, {f1 + f, f3 - f2 - f}, {f1 + f, f3 + f2 + f}, {-f1 - f, f3 + f2 + f}};
      pAsVoid(arg0, arg1, afloat[3], i, afloat[2], i, afloat[1], i, afloat[0], i);

      for (int j = 0; j < 4; j++) {
         int k = (j + 1) % 4;
         pAsVoid(arg0, arg1, afloat1[j], AuraEffectDispatcher, afloat1[k], AuraEffectDispatcher, afloat[k], i, afloat[j], i);
      }
   }

   private static void pAsVoid(
      EffectGeometryRenderer arg0,
      EmotePropRenderer.Type_z arg1,
      float[] arg2,
      int arg3,
      float[] arg4,
      int arg5,
      float[] arg6,
      int arg7,
      float[] arg8,
      int arg9
   ) {
      EmptyActionMarker(arg0, arg1, arg2, arg3);
      EmptyActionMarker(arg0, arg1, arg4, arg5);
      EmptyActionMarker(arg0, arg1, arg6, arg7);
      EmptyActionMarker(arg0, arg1, arg8, arg9);
   }

   private static void EmptyActionMarker(EffectGeometryRenderer arg0, EmotePropRenderer.Type_z arg1, float[] arg2, int arg3) {
      Vector3f vector3f = arg1.carRotation.transform(new Vector3f(arg2[0], 0.0F, arg2[1]));
      arg0.vertex(arg1.ground.field_1352 + vector3f.x, arg1.ground.field_1351 + 0.015, arg1.ground.field_1350 + vector3f.z, arg3);
   }

   private static final class Type_w {
      final PropMeshReader.Type_a Z;
      final class_1921 y;
      final long V;
      final int[][] S;
      int N = -1;

      Type_w(PropMeshReader.Type_a arg1, class_1921 arg2, long arg3) {
         this.Z = arg1;
         this.y = arg2;
         this.V = arg3;
         this.S = new int[arg1.parts().size()][];

         for (int i = 0; i < this.S.length; i++) {
            this.S[i] = new int[arg1.parts().get(i).colors().length];
         }
      }
   }

   private record Type_z(
      EmotePropRenderer.Type_w prop,
      class_243 ground,
      Quaternionf carRotation,
      Quaternionf bodyRotation,
      class_243 bodyOrigin,
      float scale,
      float shadow,
      float puff,
      float puffAlpha
   ) {
   }
}

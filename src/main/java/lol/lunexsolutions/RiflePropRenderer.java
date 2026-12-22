package lol.lunexsolutions;

import lol.lunexsolutions.module.PlayerModel;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1306;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_591;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix3f;
import org.joml.Vector3f;

public final class RiflePropRenderer {
   private static final class_2960 f = zAsIdentifier("models/emotes/ak47/mesh.bin");
   private static final class_2960 Y = zAsIdentifier("models/emotes/ak47/albedo.png");
   private static final int R = 15728880;
   private static float[] y;
   private static long D = -1L;
   private static long J = -1L;

   private RiflePropRenderer() {
   }

   private static class_2960 zAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   public static boolean vAsBoolean(class_591 arg0, class_10055 arg1, class_4587 arg2, class_11659 arg3, int arg4) {
      LunexemoteSample LunexemoteSample = (LunexemoteSample)arg1;
      float f = LunexemoteSample.lunex$emoteWeight();
      if (!(f <= 0.0F) && "ak47".equals(LunexemoteSample.lunex$emoteProp())) {
         PlayerModel playermodel = PlayerModel.hAsPlayerModel();
         if (playermodel != null && playermodel.FAsBoolean(arg1)) {
            return false;
         } else if (!rAsBoolean()) {
            return false;
         } else {
            float[] afloat = LunexemoteSample.lunex$emoteSample();
            int i = EmotecraftJsonReader.Type_r.PROP.ordinal() * 10;
            double d0 = qAsDouble(afloat[i + 7], 1.0) * f;
            if (d0 < 0.001) {
               return true;
            } else {
               int j = qAsDouble(afloat[i + 9], 0.0) >= 0.5 ? 1 : 0;
               arg2.method_22903();

               try {
                  if (j != 0) {
                     arg0.method_72859(arg1, class_1306.field_6183, arg2);
                  } else {
                     arg0.method_63512().method_22703(arg2);
                     arg0.field_3391.method_22703(arg2);
                  }

                  RifleMeshConstraints.uAsVoid(arg2, j != 0, qAsDouble(afloat[i + 3], 0.0), qAsDouble(afloat[i + 4], 0.0), qAsDouble(afloat[i + 5], 0.0), d0);
                  float[] afloat1 = y;
                  arg3.method_73483(arg2, class_12249.method_75982(Y), (var2x, var3x) -> DAsVoid(afloat1, var2x, var3x, arg4));
                  Obf_258fd3b6.Obf_5819aee9("Rifle quads", afloat1.length / 8 / 4);
                  if (j != 0 && f >= 0.999F) {
                     ChunkRegionHelper(arg2, arg3, arg4, LunexemoteSample.lunex$emoteCycle());
                  }
               } finally {
                  arg2.method_22909();
               }

               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static void ChunkRegionHelper(class_4587 arg0, class_11659 arg1, int arg2, float arg3) {
      float[] afloat = RifleMeshConstraints.pAsFloatArray(arg3);
      if (afloat.length > 0) {
         arg1.method_73529(1).method_73483(arg0, class_12249.method_76014(Y), (var1x, var2x) -> DAsVoid(afloat, var1x, var2x, 15728880));
      }

      Vector3f vector3f = new Matrix3f(arg0.method_23760().method_23762()).invert().transform(new Vector3f(0.0F, -1.0F, 0.0F));
      if (vector3f.lengthSquared() > 1.0E-8F) {
         float[] afloat1 = RifleMeshConstraints.rAsFloatArray(arg3, vector3f.normalize());
         if (afloat1.length > 0) {
            arg1.method_73483(arg0, class_12249.method_75982(Y), (var2xx, var3x) -> DAsVoid(afloat1, var2xx, var3x, arg2));
         }
      }
   }

   private static double qAsDouble(float arg0, double arg1) {
      return Float.isNaN(arg0) ? arg1 : arg0;
   }

   private static void DAsVoid(float[] arg0, class_4665 arg1, class_4588 arg2, int arg3) {
      for (int i = 0; i < arg0.length; i += 8) {
         arg2.method_56824(arg1, arg0[i], arg0[i + 1], arg0[i + 2])
            .method_39415(-1)
            .method_22913(arg0[i + 3], arg0[i + 4])
            .method_22922(class_4608.field_21444)
            .method_60803(arg3)
            .method_60831(arg1, arg0[i + 5], arg0[i + 6], arg0[i + 7]);
      }
   }

   private static boolean rAsBoolean() {
      if (J == BloomQuality.J) {
         return false;
      } else if (y != null && D == BloomQuality.J) {
         return true;
      } else {
         try {
            boolean flag;
            try (InputStream inputstream = class_310.method_1551().method_1478().getResourceOrThrow(f).method_14482()) {
               class_310.method_1551().method_1478().getResourceOrThrow(Y);
               y = RifleMeshConstraints.FAsFloatArray(PropMeshReader.dAsNj_Type_a(inputstream));
               D = BloomQuality.J;
               ClientLog.GenericVoidOps("Emotes", "Rifle ready: {} quads, resource generation {}", y.length / 8 / 4, D);
               flag = true;
            }

            return flag;
         } catch (RuntimeException | IOException ioexception) {
            J = BloomQuality.J;
            y = null;
            ClientLog.lAsVoid("Emotes", "Rifle model unavailable; AK Spray shows held items until resource reload", ioexception);
            return false;
         }
      }
   }
}

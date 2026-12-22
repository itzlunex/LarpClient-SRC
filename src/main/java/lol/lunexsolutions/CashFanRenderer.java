package lol.lunexsolutions;

import lol.lunexsolutions.module.PlayerModel;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.class_10055;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_11659;
import net.minecraft.class_12247;
import net.minecraft.class_1306;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_591;
import net.minecraft.class_12247.class_4750;
import net.minecraft.class_4587.class_4665;

public final class CashFanRenderer {
   private static final class_2960 S = mAsIdentifier("textures/particles/cash.png");
   private static final class_2960 b = mAsIdentifier("dynamic/cash_fan");
   public static final int Z = 4;
   private static class_1043 o;
   private static long H = -1L;
   private static long G = -1L;

   private CashFanRenderer() {
   }

   private static class_2960 mAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   public static boolean WAsBoolean(class_591 arg0, class_10055 arg1, class_4587 arg2, class_11659 arg3, int arg4) {
      LunexemoteSample LunexemoteSample = (LunexemoteSample)arg1;
      float f = LunexemoteSample.lunex$emoteWeight();
      if (!(f <= 0.0F) && "cash_fans".equals(LunexemoteSample.lunex$emoteProp())) {
         PlayerModel playermodel = PlayerModel.hAsPlayerModel();
         if (playermodel != null && playermodel.FAsBoolean(arg1)) {
            return false;
         } else {
            float[] afloat = LunexemoteSample.lunex$emoteSample();
            int i = EmotecraftJsonReader.Type_r.PROP.ordinal() * 10;
            double d0 = dAsDouble(afloat[i + 7], 1.0) * f;
            if (!fAsBoolean()) {
               return false;
            } else if (d0 < 0.001) {
               return true;
            } else {
               double PDoubleOps = dAsDouble(afloat[i + 3], 0.0);
               double d2 = dAsDouble(afloat[i + 4], 0.0);
               double d3 = dAsDouble(afloat[i + 5], 0.0);
               double VoidPredicate3 = dAsDouble(afloat[i + 8], 0.0);

               for (class_1306 class_1306 : class_1306.values()) {
                  float[] afloat1 = Pf.mAsFloatArray(class_1306 == class_1306.field_6183, PDoubleOps, d2, d3, VoidPredicate3, d0, LunexemoteSample.lunex$emoteCycle());
                  arg2.method_22903();

                  try {
                     arg0.method_72859(arg1, class_1306, arg2);
                     arg3.method_73483(arg2, CashFanRenderer.Type_m.A, (var2x, var3x) -> QuaternionDoubleMath(afloat1, var2x, var3x, arg4));
                  } finally {
                     arg2.method_22909();
                  }
               }

               Obf_258fd3b6.Obf_5819aee9("Cash fan bills", 14L);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private static double dAsDouble(float arg0, double arg1) {
      return Float.isNaN(arg0) ? arg1 : arg0;
   }

   private static void QuaternionDoubleMath(float[] arg0, class_4665 arg1, class_4588 arg2, int arg3) {
      for (int i = 0; i < arg0.length; i += 9) {
         int j = Math.round(Math.clamp(arg0[i + 8], 0.0F, 1.0F) * 255.0F);
         arg2.method_56824(arg1, arg0[i], arg0[i + 1], arg0[i + 2])
            .method_39415(0xFF000000 | j * 65793)
            .method_22913(arg0[i + 3], arg0[i + 4])
            .method_22922(class_4608.field_21444)
            .method_60803(arg3)
            .method_60831(arg1, arg0[i + 5], arg0[i + 6], arg0[i + 7]);
      }
   }

   private static boolean fAsBoolean() {
      if (G == BloomQuality.J) {
         return false;
      } else if (o != null && H == BloomQuality.J) {
         return true;
      } else {
         try {
            RenderKStage();
            return true;
         } catch (RuntimeException | IOException ioexception) {
            G = BloomQuality.J;
            o = null;
            ClientLog.lAsVoid("Emotes", "Cash fan atlas unavailable; Money Spread shows held items until resource reload", ioexception);
            return false;
         }
      }
   }

   private static void RenderKStage() throws IOException {
      class_3300 class_3300 = class_310.method_1551().method_1478();

      int[] aint;
      int i;
      int j;
      try (InputStream inputstream = class_3300.getResourceOrThrow(S).method_14482()) {
         class_1011 class_1011 = net.minecraft.class_1011.method_4309(inputstream);

         try {
            i = class_1011.method_4307() / 4;
            j = class_1011.method_4323() / 4;
            if (i * 4 != class_1011.method_4307() || j * 4 != class_1011.method_4323()) {
               throw new IOException("Cash atlas size " + class_1011.method_4307() + "x" + class_1011.method_4323() + " is not a multiple of 4");
            }

            aint = jAsIntArray(class_1011.method_61942(), class_1011.method_4307(), class_1011.method_4323(), 4);
         } catch (Throwable throwable1) {
            if (class_1011 != null) {
               try {
                  class_1011.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }
            }

            throw throwable1;
         }

         if (class_1011 != null) {
            class_1011.close();
         }
      }

      class_1011 class_1011 = new class_1011(i, j, false);

      class_1043 class_1043;
      try {
         for (int k = 0; k < aint.length; k++) {
            class_1011.method_61941(k % i, k / i, aint[k]);
         }

         class_1043 = new class_1043(() -> "AppearanceSync cash fan", class_1011);
      } catch (RuntimeException runtimeexception1) {
         class_1011.close();
         throw runtimeexception1;
      }

      try {
         class_310.method_1551().method_1531().method_4616(b, class_1043);
      } catch (RuntimeException runtimeexception) {
         class_1043.close();
         throw runtimeexception;
      }

      o = class_1043;
      H = BloomQuality.J;
      ClientLog.GenericVoidOps("Emotes", "Cash fan atlas ready: {}x{}, resource generation {}", i, j, H);
   }

   public static int[] jAsIntArray(int[] arg0, int arg1, int arg2, int arg3) {
      int i = arg1 / arg3;
      int j = arg2 / arg3;
      int[] aint = new int[i * j];

      for (int k = 0; k < j; k++) {
         for (int l = 0; l < i; l++) {
            long i1 = 0L;
            long k1 = 0L;
            long l1 = 0L;
            long i2 = 0L;

            for (int j2 = 0; j2 < arg3; j2++) {
               for (int k2 = 0; k2 < arg3; k2++) {
                  int l2 = arg0[(k * arg3 + j2) * arg1 + l * arg3 + k2];
                  int i3 = l2 >>> 24;
                  i1 += i3;
                  k1 += (l2 >> 16 & 0xFF) * i3;
                  l1 += (l2 >> 8 & 0xFF) * i3;
                  i2 += (l2 & 0xFF) * i3;
               }
            }

            if (i1 != 0L) {
               int i5 = (int)Math.round((double)i1 / (arg3 * arg3));
               aint[k * i + l] = i5 << 24 | (int)Math.round((double)k1 / i1) << 16 | (int)Math.round((double)l1 / i1) << 8 | (int)Math.round((double)i2 / i1);
            }
         }
      }

      for (int l3 = 0; l3 < 2; l3++) {
         int[] aint1 = (int[])aint.clone();

         for (int i4 = 0; i4 < j; i4++) {
            for (int j1 = 0; j1 < i; j1++) {
               if (aint[i4 * i + j1] >>> 24 == 0) {
                  long j4 = 0L;
                  long k4 = 0L;
                  long l4 = 0L;
                  int j5 = 0;

                  for (int k5 = -1; k5 <= 1; k5++) {
                     for (int L5 = -1; L5 <= 1; L5++) {
                        int i6 = j1 + L5;
                        int j3 = i4 + k5;
                        if (i6 >= 0 && j3 >= 0 && i6 < i && j3 < j) {
                           int k3 = aint[j3 * i + i6];
                           if (k3 >>> 24 >= 128) {
                              j4 += k3 >> 16 & 0xFF;
                              k4 += k3 >> 8 & 0xFF;
                              l4 += k3 & 0xFF;
                              j5++;
                           }
                        }
                     }
                  }

                  if (j5 > 0) {
                     aint1[i4 * i + j1] = 0xFF000000 | (int)(j4 / j5) << 16 | (int)(k4 / j5) << 8 | (int)(l4 / j5);
                  }
               }
            }
         }

         aint = aint1;
      }

      return aint;
   }

   private static final class Type_m {
      static final class_1921 A = class_1921.method_75940(
         "lunex_cash_fan",
         class_12247.method_75927(class_10799.field_56903)
            .method_76560("Sampler0", CashFanRenderer.b, () -> RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR))
            .method_75928()
            .method_75935()
            .method_75936()
            .method_75932(class_4750.field_21855)
            .method_75938()
      );
   }
}

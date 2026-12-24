package com.larpclient;

import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_11785;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_630;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_4597.class_4598;

public final class KorbloxLegRenderer {
   private static final class_2960 v = class_2960.method_60655("lunexsolutions", "dynamic/korblox_leg");
   private static final int r = 15728880;
   private static final int S = 64;
   private static int m = -1;
   private static int P = -1;

   private KorbloxLegRenderer() {
   }

   public static boolean DAsBoolean() {
      int i = BloomQuality.J;
      if (m == i) {
         return true;
      } else if (P == i) {
         return false;
      } else {
         try {
            class_1043 class_1043 = new class_1043(() -> "Lunex Korblox leg", 64, 64, false);

            try {
               int[] aint = MeshVertexHelper.sAsIntArray();
               class_1011 class_1011 = class_1043.method_4525();

               for (int j = 0; j < aint.length; j++) {
                  class_1011.method_61941(j % 64, j / 64, aint[j]);
               }

               class_1043.method_4524();
               class_310.method_1551().method_1531().method_4616(v, class_1043);
            } catch (RuntimeException runtimeexception) {
               class_1043.close();
               throw runtimeexception;
            }

            m = i;
            ClientLog.GAsVoid("Korblox", "Leg ready: {} faces, generated {}x{} texture, resource generation {}", MeshVertexHelper.ZAsMs_Type_w().faces(), 64, 64, i);
            return true;
         } catch (RuntimeException runtimeexception1) {
            P = i;
            ClientLog.lAsVoid("Korblox", "Leg texture unavailable; native legs stay until resource reload", runtimeexception1);
            return false;
         }
      }
   }

   public static void JAsVoid(class_4587 arg0, class_11785 arg1, class_630 arg2, KorbloxData arg3, int arg4, int arg5, boolean arg6) {
      arg0.method_22903();

      try {
         arg2.method_22703(arg0);
         arg1.method_73483(arg0, KorbloxLegRenderer.Type_c.g, (var4xx, var5xx) -> aAsVoid(var4xx, var5xx, arg3, arg4, arg5, arg6, false));
         if (arg3.glow() > 0.0F) {
            arg1.method_73483(arg0, KorbloxLegRenderer.Type_c.p, (var2x, var3xx) -> aAsVoid(var2x, var3xx, arg3, 15728880, class_4608.field_21444, arg6, true));
         }
      } finally {
         arg0.method_22909();
      }
   }

   public static void xAsVoid(class_4587 arg0, class_4598 arg1, class_630 arg2, KorbloxData arg3, int arg4, int arg5, boolean arg6) {
      arg0.method_22903();

      try {
         arg2.method_22703(arg0);
         aAsVoid(arg0.method_23760(), arg1.method_73477(KorbloxLegRenderer.Type_c.g), arg3, arg4, arg5, arg6, false);
         if (arg3.glow() > 0.0F) {
            aAsVoid(arg0.method_23760(), arg1.method_73477(KorbloxLegRenderer.Type_c.p), arg3, 15728880, class_4608.field_21444, arg6, true);
         }

         arg1.method_22993();
      } finally {
         arg0.method_22909();
      }
   }

   static void aAsVoid(class_4665 arg0, class_4588 arg1, KorbloxData arg2, int arg3, int arg4, boolean arg5, boolean arg6) {
      long i = RenderProfiler.RAsLong();
      MeshVertexHelper.Type_w ms$type_w = MeshVertexHelper.ZAsMs_Type_w();
      float[] afloat = ms$type_w.uvs();
      float[] afloat1 = ms$type_w.gradient();
      float[] afloat2 = new float[6];
      int[] aint = ms$type_w.quads();
      float f = arg6 ? 0.5F : 0.0F;

      for (int j = 0; j < ms$type_w.faces(); j++) {
         for (int k = 0; k < 4; k++) {
            int l = aint[j * 4 + (arg5 ? (4 - k) % 4 : k)];
            MeshVertexHelper.dAsVoid(ms$type_w, l, arg2.length(), arg2.thickness(), arg5, afloat2);
            int i1 = arg6 ? MeshVertexHelper.xAsInt(arg2.tip(), arg2.glow(), afloat1[l]) : MeshVertexHelper.EAsInt(arg2.hip(), arg2.tip(), afloat1[l]);
            arg1.method_56824(arg0, afloat2[0] / 16.0F, afloat2[1] / 16.0F, afloat2[2] / 16.0F)
               .method_39415(i1)
               .method_22913(afloat[l * 2] + f, afloat[l * 2 + 1])
               .method_22922(arg4)
               .method_60803(arg3)
               .method_60831(arg0, afloat2[3], afloat2[4], afloat2[5]);
         }
      }

      RenderProfiler.aAsVoid("Korblox", i);
   }

   private static final class Type_c {
      static final class_1921 g = class_12249.method_75990(KorbloxLegRenderer.v);
      static final class_1921 p = class_12249.method_76014(KorbloxLegRenderer.v);
   }
}

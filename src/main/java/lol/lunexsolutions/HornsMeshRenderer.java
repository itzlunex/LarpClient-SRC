package lol.lunexsolutions;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4588;
import org.joml.Matrix4f;

public final class HornsMeshRenderer {
   static final int a = 827216456;
   static final int G = 65535;
   static final int d = 8192;
   public static final int c = -61184;
   public static final int i = -42752;
   public static final int q = -2304;
   private static HornsMeshRenderer.Type_s U;
   private static boolean X;
   private static final class_2960 v = class_2960.method_60655("lunexsolutions", "dynamic/china_hat_horns");
   private static class_1043 I;
   private static int[] n;
   private static int[] j;
   private static long w = -1L;
   private static long p = -1L;
   private static int L;
   private static int h;
   private static int A;

   private HornsMeshRenderer() {
   }

   public static HornsMeshRenderer.Type_s RAsM5_Type_s() {
      if (U == null && !X) {
         try (InputStream inputstream = HornsMeshRenderer.class.getResourceAsStream("/assets/lunexsolutions/models/hats/horns.bin")) {
            if (inputstream == null) {
               throw new IOException("missing resource");
            }

            U = yAsM5_Type_s(inputstream.readAllBytes());
            ClientLog.GenericVoidOps(
               "ChinaHat",
               "Horns mesh loaded; {} triangles ({} glowing), {} vertices, {} blocks tall",
               PetUniformBinder.triangles(),
               PetUniformBinder.glowTriangles().length,
               PetUniformBinder.vertices(),
               String.format(Locale.ROOT, "%.3f", PetUniformBinder.rise())
            );
         } catch (RuntimeException | IOException ioexception) {
            X = true;
            ClientLog.lAsVoid("ChinaHat", "Horns mesh unavailable; horns hidden until restart", ioexception);
         }

         return U;
      } else {
         return U;
      }
   }

   public static HornsMeshRenderer.Type_s yAsM5_Type_s(byte[] arg0) {
      ByteBuffer bytebuffer = ByteBuffer.wrap(arg0).order(ByteOrder.LITTLE_ENDIAN);
      if (arg0.length >= 12 && bytebuffer.getInt() == 827216456) {
         int i = bytebuffer.getInt();
         int j = bytebuffer.getInt();
         if (i > 0 && i <= 65535 && j > 0 && j <= 8192 && arg0.length == 12L + i * 22L + j * 6L) {
            float[] afloat = new float[i * 3];
            float[] afloat1 = new float[i * 2];
            int[] aint = new int[i];
            int[] aint1 = new int[i];
            boolean[] aboolean = new boolean[i];
            float f = 0.0F;
            float f1 = 0.0F;

            for (int k = 0; k < i; k++) {
               for (int l = 0; l < 5; l++) {
                  float f2 = bytebuffer.getFloat();
                  if (!Float.isFinite(f2) || Math.abs(f2) > 2.0F) {
                     throw new IllegalArgumentException("Invalid HRN1 vertex");
                  }

                  if (l < 3) {
                     afloat[k * 3 + l] = f2;
                  } else {
                     afloat1[k * 2 + l - 3] = f2;
                  }
               }

               float f3 = (bytebuffer.get() & 255) / 255.0F;
               float f4 = (bytebuffer.get() & 255) / 255.0F;
               aint[k] = rAsInt(f3 + (1.0F - f3) * f4);
               aint1[k] = rAsInt((float)Math.pow(f4, 1.2) * 0.9F);
               aboolean[k] = f4 > 0.0F;
               f = Math.max(f, afloat[k * 3 + 1]);
               f1 += afloat[k * 3 + 2];
            }

            int[] aint2 = new int[j * 3];
            int k1 = 0;

            for (int l1 = 0; l1 < j; l1++) {
               byte AuraEffectDispatcher = 0;

               for (int i1 = 0; i1 < 3; i1++) {
                  int j1 = bytebuffer.getShort() & '\uffff';
                  if (j1 >= i) {
                     throw new IllegalArgumentException("Invalid HRN1 index");
                  }

                  aint2[l1 * 3 + i1] = j1;
                  AuraEffectDispatcher |= (byte)(aboolean[j1] ? 1 : 0);
               }

               if (AuraEffectDispatcher != 0) {
                  k1++;
               }
            }

            if (k1 == 0) {
               throw new IllegalArgumentException("HRN1 mesh has no glowing tips");
            } else {
               int[] aint3 = new int[k1];
               int i2 = 0;

               for (int j2 = 0; i2 < j; i2++) {
                  if (aboolean[aint2[i2 * 3]] || aboolean[aint2[i2 * 3 + 1]] || aboolean[aint2[i2 * 3 + 2]]) {
                     aint3[j2++] = i2;
                  }
               }

               return new HornsMeshRenderer.Type_s(afloat, afloat1, aint, aint1, aint2, aint3, f, f1 / i);
            }
         } else {
            throw new IllegalArgumentException("Invalid HRN1 counts " + i + "/" + j);
         }
      } else {
         throw new IllegalArgumentException("Not an HRN1 mesh");
      }
   }

   public static double XAsDouble(double arg0) {
      HornsMeshRenderer.Type_s hornsmeshrenderer$type_s = RAsM5_Type_s();
      return hornsmeshrenderer$type_s == null ? 0.0 : hornsmeshrenderer$type_s.rise() * arg0;
   }

   static float tAsFloat(float arg0, float arg1, float arg2) {
      float f = Math.clamp((arg2 - arg0) / (arg1 - arg0), 0.0F, 1.0F);
      return f * f * (3.0F - 2.0F * f);
   }

   public static int lAsInt(int arg0) {
      return Obf_fb0f88b2.xAsInt(arg0, -1, 0.45);
   }

   public static int ZAsInt(int arg0, int arg1, int arg2, int arg3) {
      float f = (arg0 >> 16 & 0xFF) / 255.0F;
      float f1 = (arg0 >> 8 & 0xFF) / 255.0F;
      float f2 = (arg0 & 0xFF) / 255.0F;
      float f3 = Math.max(f, Math.max(f1, f2));
      float f4 = Math.min(f, Math.min(f1, f2));
      if (f3 <= 0.0F) {
         return arg0;
      } else {
         float f5 = (f3 - f4) / f3;
         float f6 = tAsFloat(0.34F, 0.55F, f5);
         if (f6 <= 0.0F) {
            return arg0;
         } else {
            float f7 = Math.max(f3 - f4, 1.0E-6F);
            float f8 = f3 == f ? ((f1 - f2) / f7 % 6.0F + 6.0F) % 6.0F : (f3 == f1 ? (f2 - f) / f7 + 2.0F : (f - f1) / f7 + 4.0F);
            f8 *= 60.0F;
            if (f8 > 300.0F) {
               f8 -= 360.0F;
            }

            float f9 = tAsFloat(9.0F, 20.0F, f8);
            float f10 = tAsFloat(18.0F, 60.0F, f8);
            int i = arg0 & 0xFF000000;

            for (int j = 16; j >= 0; j -= 8) {
               float f11 = (arg0 >> j & 0xFF) / 255.0F;
               float f12 = (arg1 >> j & 0xFF) / 255.0F;
               float f13 = ((arg2 >> j & 0xFF) + ((arg3 >> j & 0xFF) - (arg2 >> j & 0xFF)) * f10) / 255.0F;
               float f14 = f12 + (f13 - f12) * f9;
               float f15 = f3 * (1.0F - f5 + f5 * f14);
               int k = Math.round(Math.clamp(f11 + (f15 - f11) * f6, 0.0F, 1.0F) * 255.0F);
               i |= k << j;
            }

            return i;
         }
      }
   }

   public static void WAsVoid(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
      for (int i = 0; i < arg0.length; i++) {
         arg1[i] = ZAsInt(arg0[i], arg2, arg3, arg4);
      }
   }

   public static boolean XAsBoolean(int arg0, int arg1, int arg2) {
      if (p == BloomQuality.J) {
         return false;
      } else {
         try {
            if (RAsM5_Type_s() == null) {
               return false;
            } else {
               if (I == null || w != BloomQuality.J) {
                  QuaternionDoubleMath();
                  L = ~arg0;
               }

               if (arg0 != L || arg1 != h || arg2 != A) {
                  WAsVoid(n, j, arg0, arg1, arg2);
                  class_1011 class_1011 = I.method_4525();
                  int i = class_1011.method_4307();

                  for (int idx = 0; idx < j.length; idx++) {
                     class_1011.method_61941(idx % i, idx / i, j[idx]);
                  }

                  I.method_4524();
                  L = arg0;
                  h = arg1;
                  A = arg2;
                  ClientLog.XVoidOps(
                     "ChinaHat",
                     "Horns recolored: horn #{}, fire #{}, core #{}",
                     Integer.toHexString(arg0),
                     Integer.toHexString(arg1),
                     Integer.toHexString(arg2)
                  );
               }

               return true;
            }
         } catch (RuntimeException | IOException ioexception) {
            p = BloomQuality.J;
            I = null;
            ClientLog.lAsVoid("ChinaHat", "Horns texture unavailable; horns hidden until resource reload", ioexception);
            return false;
         }
      }
   }

   private static void QuaternionDoubleMath() throws IOException {
      try (InputStream inputstream = HornsMeshRenderer.class.getResourceAsStream("/assets/lunexsolutions/models/hats/horns.png")) {
         if (inputstream == null) {
            throw new IOException("missing horns.png");
         }

         class_1011 class_1011 = net.minecraft.class_1011.method_4309(inputstream);

         class_1043 class_1043;
         try {
            n = class_1011.method_61942();
            j = new int[n.length];
            class_1043 = new class_1043(() -> "AppearanceSync China Hat horns", class_1011);
         } catch (RuntimeException runtimeexception1) {
            class_1011.close();
            throw runtimeexception1;
         }

         try {
            class_310.method_1551().method_1531().method_4616(v, class_1043);
         } catch (RuntimeException runtimeexception) {
            class_1043.close();
            throw runtimeexception;
         }

         WorldLabelLayout.DAsVoid(HornsMeshRenderer.Type_i.C);
         I = class_1043;
         w = BloomQuality.J;
      }
   }

   public static class_1921 oAsRenderLayer() {
      return HornsMeshRenderer.Type_i.J;
   }

   public static void sAsVoid(class_4588 arg0, Matrix4f arg1, HornsMeshRenderer.Type_s arg2, double arg3) {
      float f = (float)arg3;
      float[] afloat = arg2.points;
      float[] afloat1 = arg2.uvs;

      for (int i : arg2.indices) {
         arg0.method_22918(arg1, afloat[i * 3] * f, -0.5F - afloat[i * 3 + 1] * f, afloat[i * 3 + 2] * f)
            .method_22913(afloat1[i * 2], afloat1[i * 2 + 1])
            .method_39415(arg2.colors[i]);
      }

      Obf_258fd3b6.ItemStackHelper("China Hat horns triangles", arg2.triangles());
   }

   public static void vAsVoid(class_4588 arg0, Matrix4f arg1, HornsMeshRenderer.Type_s arg2, double arg3) {
      float f = (float)arg3;
      float[] afloat = arg2.points;
      float[] afloat1 = arg2.uvs;

      for (int i : arg2.glowTriangles) {
         for (int j = 0; j < 3; j++) {
            int k = arg2.indices[i * 3 + j];
            arg0.method_22918(arg1, afloat[k * 3] * f, -0.5F - afloat[k * 3 + 1] * f, afloat[k * 3 + 2] * f)
               .method_22913(afloat1[k * 2], afloat1[k * 2 + 1])
               .method_39415(arg2.glow[k]);
         }
      }
   }

   static int rAsInt(float arg0) {
      int i = Math.round(Math.clamp(arg0, 0.0F, 1.0F) * 255.0F);
      return 0xFF000000 | i << 16 | i << 8 | i;
   }

   private static final class Type_i {
      static final RenderPipeline C = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
         .withLocation(class_2960.method_60655("lunexsolutions", "china_hat_horns"))
         .withFragmentShader(class_2960.method_60655("lunexsolutions", "particle/sprite"))
         .withVertexFormat(class_290.field_1575, class_5596.field_27379)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withoutBlend()
         .withCull(true)
         .build();
      static final class_1921 J = class_1921.method_75940(
         "lunex_china_hat_horns", class_12247.method_75927(C).method_75934("Sampler0", HornsMeshRenderer.v).method_75938()
      );
   }

   public record Type_s(float[] points, float[] uvs, int[] colors, int[] glow, int[] indices, int[] glowTriangles, float rise, float centerZ) {
      public int vertices() {
         return this.colors.length;
      }

      public int triangles() {
         return this.indices.length / 3;
      }
   }
}

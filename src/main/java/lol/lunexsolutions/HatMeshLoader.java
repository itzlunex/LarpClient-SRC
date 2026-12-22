package lol.lunexsolutions;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import org.joml.Matrix4f;

public final class HatMeshLoader {
   public static final double p = 0.995;
   public static final float F = 0.13F;
   public static final float B = 0.21666665F;
   private static final int[] g = new int[]{0, 1, 3, 2, 0, 1, 3, 2};
   private static final List<HatMeshLoader.Type_a> E = BAsList(0.37F, 0.072F);
   static final int o = 827149390;
   static final int m = 8192;
   static final float r = 0.065F;
   static final float u = 4.0F;
   private static final EnumMap<HatMeshLoader.Type_l, HatMeshLoader.Type_y> A = new EnumMap<>(HatMeshLoader.Type_l.class);
   private static final EnumMap<HatMeshLoader.Type_l, Boolean> k = new EnumMap<>(HatMeshLoader.Type_l.class);

   private static List<HatMeshLoader.Type_a> BAsList(float arg0, float arg1) {
      ArrayList arraylist = new ArrayList();

      for (int i = 0; i < g.length; i++) {
         float f = (float)Math.toRadians(22.5 + 45 * i);
         arraylist.add(new HatMeshLoader.Type_a(g[i], arg0 * (float)Math.sin(f), arg1, -arg0 * (float)Math.cos(f), f));
      }

      return List.copyOf(arraylist);
   }

   public static List<HatMeshLoader.Type_a> aAsList(HatMeshLoader.Type_l arg0) {
      return arg0 == HatMeshLoader.Type_l.CROWN ? E : List.of();
   }

   public static Matrix4f kAsMatrix4f(Matrix4f arg0, HatMeshLoader.Type_a arg1, double arg2, Matrix4f arg4) {
      float f = (float)arg2;
      return arg4.set(arg0)
         .translate(arg1.x() * f, -0.5F - arg1.rise() * f, arg1.z() * f)
         .rotateY(3.1415927F - arg1.angle())
         .rotateZ(3.1415927F)
         .scale(0.21666665F * f);
   }

   private HatMeshLoader() {
   }

   public static HatMeshLoader.Type_y tAsNu_Type_y(HatMeshLoader.Type_l arg0) {
      HatMeshLoader.Type_y hatmeshloader$type_y = ModuleArmorHud.get(arg0);
      if (hatmeshloader$type_y == null && !k.containsKey(arg0)) {
         try (InputStream inputstream = HatMeshLoader.class.getResourceAsStream("/assets/lunexsolutions/models/hats/" + arg0.v + ".bin")) {
            if (inputstream == null) {
               throw new IOException("missing resource");
            }

            hatmeshloader$type_y = bAsNu_Type_y(inputstream.readAllBytes(), arg0);
            ModuleArmorHud.put(arg0, hatmeshloader$type_y);
            ClientLog.GenericVoidOps(
               "ChinaHat",
               "{} mesh loaded; {} triangles, {} blocks tall",
               arg0.m,
               hatmeshloader$type_y.triangles(),
               String.format(Locale.ROOT, "%.3f", hatmeshloader$type_y.rise())
            );
         } catch (RuntimeException | IOException ioexception) {
            k.put(arg0, true);
            ClientLog.lAsVoid("ChinaHat", arg0.m + " mesh unavailable; accessory hidden until restart", ioexception);
         }

         return hatmeshloader$type_y;
      } else {
         return hatmeshloader$type_y;
      }
   }

   public static HatMeshLoader.Type_y bAsNu_Type_y(byte[] arg0, HatMeshLoader.Type_l arg1) {
      HatMeshLoader.Type_y hatmeshloader$type_y = zAsNu_Type_y(arg0);
      if (arg1.w == 1.0F) {
         return hatmeshloader$type_y;
      } else {
         float[] afloat = (float[])hatmeshloader$type_y.points.clone();
         float f = 3.4028235E38F;
         float f1 = -3.4028235E38F;

         for (int i = 1; i < afloat.length; i += 3) {
            f = Math.min(f, afloat[i]);
            f1 = Math.max(f1, afloat[i]);
         }

         float f3 = (f + f1) / 2.0F;
         float f2 = 0.0F;

         for (int j = 0; j < afloat.length; j += 3) {
            afloat[j] *= arg1.w;
            afloat[j + 2] = afloat[j + 2] * arg1.w;
            afloat[j + 1] = arg1.o + (afloat[j + 1] - f3) * arg1.w;
            f2 = Math.max(f2, afloat[j + 1]);
         }

         return new HatMeshLoader.Type_y(afloat, hatmeshloader$type_y.colors, hatmeshloader$type_y.emissive, f2);
      }
   }

   public static HatMeshLoader.Type_y zAsNu_Type_y(byte[] arg0) {
      ByteBuffer bytebuffer = ByteBuffer.wrap(arg0).order(ByteOrder.LITTLE_ENDIAN);
      if (arg0.length >= 8 && bytebuffer.getInt() == 827149390) {
         int i = bytebuffer.getInt();
         if (i > 0 && i <= 8192 && arg0.length == 8L + i * 56L) {
            float[] afloat = new float[i * 9];
            int[] aint = new int[i];
            boolean[] aboolean = new boolean[i];
            float f = 0.0F;

            for (int j = 0; j < i; j++) {
               for (int k = 0; k < 3; k++) {
                  float f1 = bytebuffer.getFloat();
                  float f2 = bytebuffer.getFloat();
                  float f3 = bytebuffer.getFloat();
                  if (!Float.isFinite(f1) || !Float.isFinite(f2) || !Float.isFinite(f3) || Math.abs(f1) > 64.0F || Math.abs(f2) > 64.0F || Math.abs(f3) > 64.0F
                     )
                   {
                     throw new IllegalArgumentException("Invalid NLM1 vertex");
                  }

                  float f4 = (f2 + 4.0F) * 0.065F - 0.5F;
                  afloat[j * 9 + k * 3] = f1 * 0.065F;
                  afloat[j * 9 + k * 3 + 1] = f4;
                  afloat[j * 9 + k * 3 + 2] = -f3 * 0.065F;
                  f = Math.max(f, f4);
               }

               float f5 = bytebuffer.getFloat();
               float f6 = bytebuffer.getFloat();
               float f7 = bytebuffer.getFloat();
               int l = bytebuffer.getInt() & 16777215;
               aboolean[j] = bytebuffer.getInt() != 0;
               aint[j] = aboolean[j] ? l : MatrixOpsBasic.wAsInt(0xFF000000 | l, kAsDouble(f5, f6, f7)) & 16777215;
            }

            return new HatMeshLoader.Type_y(afloat, aint, aboolean, f);
         } else {
            throw new IllegalArgumentException("Invalid NLM1 triangle count " + i);
         }
      } else {
         throw new IllegalArgumentException("Not an NLM1 mesh");
      }
   }

   static double kAsDouble(float arg0, float arg1, float arg2) {
      double d0 = Math.sqrt(arg0 * arg0 + arg1 * arg1 + arg2 * arg2);
      if (!(d0 > 1.0E-6)) {
         return 0.8;
      } else {
         double PDoubleOps = arg0 / d0;
         double d2 = arg1 / d0;
         double d3 = arg2 / d0;
         return Math.clamp(PDoubleOps * PDoubleOps * 0.6 + d3 * d3 * 0.8 + d2 * d2 * (d2 > 0.0 ? 1.0 : 0.5), 0.5, 1.0);
      }
   }

   public static double LAsDouble(HatMeshLoader.Type_l arg0, double arg1) {
      HatMeshLoader.Type_y hatmeshloader$type_y = tAsNu_Type_y(arg0);
      return hatmeshloader$type_y == null ? 0.0 : hatmeshloader$type_y.rise() * arg1;
   }

   public static void gAsVoid(o_ arg0, Matrix4f arg1, HatMeshLoader.Type_l arg2, double arg3, double arg5, boolean arg7) {
      HatMeshLoader.Type_y hatmeshloader$type_y = tAsNu_Type_y(arg2);
      if (hatmeshloader$type_y != null) {
         float f = (float)arg3;
         int i = (int)(Math.clamp(arg5, 0.0, 1.0) * 255.0) << 24;
         float[] afloat = hatmeshloader$type_y.points;
         arg0.blend(ParticleEmitterConfig.Type_g.ALPHA);
         arg0.solid(arg5 >= 0.995);

         try {
            int j = !arg7 && !aAsList(arg2).isEmpty() ? 1 : 0;
            int k = 0;

            for (int l = hatmeshloader$type_y.colors.length; k < l; k++) {
               if (j == 0 || !hatmeshloader$type_y.emissive[k]) {
                  int i1 = i | hatmeshloader$type_y.colors[k];
                  int j1 = k * 9;

                  for (int k1 = 0; k1 < 4; k1++) {
                     int l1 = j1 + Math.min(k1, 2) * 3;
                     arg0.modelVertex(arg1, afloat[l1] * f, -0.5F - afloat[l1 + 1] * f, afloat[l1 + 2] * f, i1);
                  }
               }
            }
         } finally {
            arg0.solid(false);
         }
      }
   }

   public record Type_a(int coin, float x, float rise, float z, float angle) {
   }

   public static enum Type_l {
      CROWN("Crown", "crown", 1.0F, 0.0F / 0.0F),
      HALO("Halo", "halo", 1.6F, 0.3F);

      public final String m;
      final String v;
      final float w;
      final float o;

      private Type_l(String arg3, String arg4, float arg5, float arg6) {
         this.m = arg3;
         this.v = arg4;
         this.w = arg5;
         this.o = arg6;
      }
   }

   public record Type_y(float[] points, int[] colors, boolean[] emissive, float rise) {
      public int triangles() {
         return this.colors.length;
      }
   }
}

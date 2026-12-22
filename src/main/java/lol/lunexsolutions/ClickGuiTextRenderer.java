package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_1011;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.lwjgl.CLongBuffer;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Bitmap;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FT_GlyphSlot;
import org.lwjgl.util.freetype.FT_Vector;
import org.lwjgl.util.freetype.FreeType;

public final class ClickGuiTextRenderer {
   private static final int O = 65544;
   private static final int C = 512;
   private static final int Z = 6;
   private static final int e = 4;
   private static long L;
   private static final List<ByteBuffer> F = new ArrayList<>();
   private static final Map<TextDrawing.Type_x, ClickGuiTextRenderer.Type_g> b = new EnumMap<>(TextDrawing.Type_x.class);
   private static final Map<Long, ClickGuiTextRenderer.Type_l> K = new HashMap<>();
   private static final Map<Long, Float> y = new HashMap<>();
   private static final Map<Long, Boolean> P = new HashMap<>();
   private static final List<GpuTexture> I = new ArrayList<>();
   private static final List<GpuTextureView> V = new ArrayList<>();
   private static int H;
   private static int M;
   private static int J;
   private static final Map<Long, Integer> D = new HashMap<>();
   private static int q = -1;
   private static boolean a;
   private static boolean U;

   private ClickGuiTextRenderer() {
   }

   static boolean QAsBoolean(TextDrawing.Type_x arg0, String arg1) {
      if (arg0.name().startsWith("CLICK_") && class_310.method_1551() != null) {
         if (XAsBoolean() && !arg1.isEmpty() && arg1.indexOf(167) < 0) {
            ClickGuiTextRenderer.Type_g clickguitextrenderer$type_g = PetGeometryBuilder.get(arg0);
            if (clickguitextrenderer$type_g == null) {
               return false;
            } else {
               int i = 0;

               while (i < arg1.length()) {
                  int j = arg1.codePointAt(i);
                  i += Character.charCount(j);
                  if (nAsInt(clickguitextrenderer$type_g, j) == 0) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static int IntTableOps(String arg0, TextDrawing.Type_x arg1) {
      ClickGuiTextRenderer.Type_g clickguitextrenderer$type_g = PetGeometryBuilder.get(arg1);
      float f = 0.0F;
      int i = 0;

      while (i < arg0.length()) {
         int j = arg0.codePointAt(i);
         i += Character.charCount(j);
         f += IAsFloat(clickguitextrenderer$type_g, j);
      }

      return (int)Math.ceil(f);
   }

   static boolean kAsBoolean(class_332 arg0, String arg1, int arg2, int arg3, int arg4, TextDrawing.Type_x arg5) {
      if (!QAsBoolean(arg5, arg1)) {
         return false;
      } else {
         try {
            return OAsBoolean(arg0, arg1, arg2, arg3, arg4, PetGeometryBuilder.get(arg5));
         } catch (RuntimeException runtimeexception) {
            nAsVoid("Exact-size ClickGUI text failed; native text until resource reload", runtimeexception);
            return false;
         }
      }
   }

   private static boolean OAsBoolean(class_332 arg0, String arg1, int arg2, int arg3, int arg4, ClickGuiTextRenderer.Type_g arg5) {
      if (U) {
         GenericVoidOps();
      }

      Matrix3x2fStack matrix3x2fstack = arg0.method_51448();
      float f = class_310.method_1551().method_22683().method_4495();
      int i = matrix3x2fstack.m01() == 0.0F
            && matrix3x2fstack.m10() == 0.0F
            && matrix3x2fstack.m00() > 0.0F
            && Math.abs(matrix3x2fstack.m00() - matrix3x2fstack.m11()) < 1.0E-4F
            && !TypeSxt.zAsBoolean()
         ? 1
         : 0;
      float f1 = i != 0
         ? matrix3x2fstack.m00()
         : (float)Math.sqrt(Math.abs(matrix3x2fstack.m00() * matrix3x2fstack.m11() - matrix3x2fstack.m01() * matrix3x2fstack.m10()));
      float f2 = f1 * f;
      int j = Math.max(64, i != 0 ? Math.round(arg5.size * f2 * 4.0F) * 16 : Math.round(arg5.size * f2) * 64);
      float f3 = j / 64.0F / arg5.size;
      HashMap<Integer, ArrayList<float[]>> hashmap = new HashMap<>();
      if (i != 0) {
         float f4 = (matrix3x2fstack.m00() * (arg2 + arg5.shiftX) + matrix3x2fstack.m20()) * f;
         float f5 = Math.round((matrix3x2fstack.m11() * (arg3 + 7 + arg5.shiftY) + matrix3x2fstack.m21()) * f);
         int k = 0;

         while (k < arg1.length()) {
            int l = arg1.codePointAt(k);
            k += Character.charCount(l);
            float f6 = (float)Math.floor(f4);
            int i1 = Math.min(3, (int)((f4 - f6) * 4.0F));
            ClickGuiTextRenderer.Type_l clickguitextrenderer$type_l = yAsNp_Type_l(arg5, j, l, i1);
            if (clickguitextrenderer$type_l == null) {
               return false;
            }

            if (!clickguitextrenderer$type_l.empty()) {
               float f7 = (f6 + clickguitextrenderer$type_l.left) / f;
               float f8 = (f5 - clickguitextrenderer$type_l.top) / f;
               float f9 = f7 + clickguitextrenderer$type_l.width / f;
               float f10 = f8 + clickguitextrenderer$type_l.height / f;
               hashmap.computeIfAbsent(clickguitextrenderer$type_l.page, var0x -> new ArrayList<>())
                  .add(aAsFloatArray(clickguitextrenderer$type_l, f7, f8, f7, f10, f9, f10, f9, f8));
            }

            f4 += IAsFloat(arg5, l) * f3;
         }
      } else {
         float f11 = arg2 + arg5.shiftX;
         float f12 = arg3 + 7 + arg5.shiftY;
         int j1 = 0;

         while (j1 < arg1.length()) {
            int k1 = arg1.codePointAt(j1);
            j1 += Character.charCount(k1);
            ClickGuiTextRenderer.Type_l clickguitextrenderer$type_l1 = yAsNp_Type_l(arg5, j, k1, 0);
            if (clickguitextrenderer$type_l1 == null) {
               return false;
            }

            if (!clickguitextrenderer$type_l1.empty()) {
               float f15 = f11 + clickguitextrenderer$type_l1.left / f3;
               float f17 = f12 - clickguitextrenderer$type_l1.top / f3;
               float f19 = f15 + clickguitextrenderer$type_l1.width / f3;
               float f20 = f17 + clickguitextrenderer$type_l1.height / f3;
               hashmap.computeIfAbsent(clickguitextrenderer$type_l1.page, var0x -> new ArrayList<>())
                  .add(
                     aAsFloatArray(
                        clickguitextrenderer$type_l1,
                        WAsFloat(matrix3x2fstack, f15, f17),
                        iAsFloat(matrix3x2fstack, f15, f17),
                        WAsFloat(matrix3x2fstack, f15, f20),
                        iAsFloat(matrix3x2fstack, f15, f20),
                        WAsFloat(matrix3x2fstack, f19, f20),
                        iAsFloat(matrix3x2fstack, f19, f20),
                        WAsFloat(matrix3x2fstack, f19, f17),
                        iAsFloat(matrix3x2fstack, f19, f17)
                     )
                  );
            }

            f11 += IAsFloat(arg5, k1);
         }
      }

      class_12137 class_12137 = RenderSystem.getSamplerCache().method_75294(i != 0 ? FilterMode.NEAREST : FilterMode.LINEAR);

      for (Entry entry : hashmap.entrySet()) {
         float f13 = 3.4028235E38F;
         float f14 = 3.4028235E38F;
         float f16 = -3.4028235E38F;
         float f18 = -3.4028235E38F;

         for (Object _o : (List)entry.getValue()) {
            float[] afloat = (float[])_o;
            for (int j2 = 0; j2 < 4; j2++) {
               f13 = Math.min(f13, afloat[j2 * 2]);
               f16 = Math.max(f16, afloat[j2 * 2]);
               f14 = Math.min(f14, afloat[j2 * 2 + 1]);
               f18 = Math.max(f18, afloat[j2 * 2 + 1]);
            }
         }

         int l1 = (int)Math.floor(f13);
         int i2 = (int)Math.floor(f14);
         class_8030 class_8030 = new class_8030(l1, i2, (int)Math.ceil(f16) - l1 + 1, (int)Math.ceil(f18) - i2 + 1);
         class_8030 class_8030x = arg0.field_44659.method_70863();
         arg0.field_59826
            .method_70919(
               new ClickGuiTextRenderer.Type_r(
                  class_11231.method_70900(FontPreset.get((Integer)entry.getKey()), class_12137),
                  List.copyOf((Collection<? extends float[]>)entry.getValue()),
                  arg4,
                  class_8030x,
                  class_8030x == null ? class_8030 : class_8030x.method_49701(class_8030)
               )
            );
      }

      return true;
   }

   private static float WAsFloat(Matrix3x2fc arg0, float arg1, float arg2) {
      return arg0.m00() * arg1 + arg0.m10() * arg2 + arg0.m20();
   }

   private static float iAsFloat(Matrix3x2fc arg0, float arg1, float arg2) {
      return arg0.m01() * arg1 + arg0.m11() * arg2 + arg0.m21();
   }

   private static float[] aAsFloatArray(
      ClickGuiTextRenderer.Type_l arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, float arg8
   ) {
      return new float[]{
         arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg0.u / 512.0F, arg0.v / 512.0F, (arg0.u + arg0.width) / 512.0F, (arg0.v + arg0.height) / 512.0F
      };
   }

   private static int nAsInt(ClickGuiTextRenderer.Type_g arg0, int arg1) {
      long i = (long)arg0.index << 32 | arg1;
      Boolean obool = P.get(i);
      if (obool != null) {
         return obool ? 1 : 0;
      } else {
         int j = FreeType.FT_Get_Char_Index(arg0.face, arg1) != 0 ? 1 : 0;
         P.put(i, j != 0);
         return j != 0 ? 1 : 0;
      }
   }

   private static float IAsFloat(ClickGuiTextRenderer.Type_g arg0, int arg1) {
      long i = (long)arg0.index << 32 | arg1;
      Float f = y.get(i);
      if (f != null) {
         return f;
      } else {
         MemoryStack memorystack = MemoryStack.stackPush();

         float f1;
         try {
            CLongBuffer clongbuffer = memorystack.mallocCLong(1);
            int j = FreeType.FT_Get_Char_Index(arg0.face, arg1);
            oAsVoid(FreeType.FT_Get_Advance(arg0.face, j, 1, clongbuffer), "advance");
            f1 = (float)clongbuffer.get(0) * arg0.size / arg0.unitsPerEm;
         } catch (Throwable throwable1) {
            if (memorystack != null) {
               try {
                  memorystack.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }
            }

            throw throwable1;
         }

         if (memorystack != null) {
            memorystack.close();
         }

         y.put(i, f1);
         return f1;
      }
   }

   private static ClickGuiTextRenderer.Type_l yAsNp_Type_l(ClickGuiTextRenderer.Type_g arg0, int arg1, int arg2, int arg3) {
      long i = (long)arg0.index << 60 | (long)(arg1 & 1048575) << 32 | (long)arg3 << 24 | arg2;
      ClickGuiTextRenderer.Type_l clickguitextrenderer$type_l = K.get(i);
      if (clickguitextrenderer$type_l != null) {
         return clickguitextrenderer$type_l;
      } else {
         Integer integer = PetParticleEmitter.get(arg0.face.address());
         if (integer == null || integer != arg1) {
            oAsVoid(FreeType.FT_Set_Char_Size(arg0.face, 0L, arg1, 72, 72), "size");
            PetParticleEmitter.put(arg0.face.address(), arg1);
         }

         MemoryStack memorystack = MemoryStack.stackPush();

         Object object;
         label96: {
            ClickGuiTextRenderer.Type_l clickguitextrenderer$type_l1;
            try {
               FT_Vector ft_vector = FT_Vector.malloc(memorystack).x(arg3 * 64 / 4).y(0L);
               FreeType.FT_Set_Transform(arg0.face, null, ft_vector);
               oAsVoid(FreeType.FT_Load_Glyph(arg0.face, FreeType.FT_Get_Char_Index(arg0.face, arg2), 65544), "load");
               FT_GlyphSlot ft_glyphslot = arg0.face.glyph();
               oAsVoid(FreeType.FT_Render_Glyph(ft_glyphslot, 1), "render");
               FT_Bitmap ft_bitmap = ft_glyphslot.bitmap();
               int j = ft_bitmap.width();
               int k = ft_bitmap.rows();
               if (j != 0 && k != 0) {
                  int[] aint = SAsIntArray(j + 2, k + 2);
                  if (aint == null) {
                     U = true;
                     object = null;
                     break label96;
                  }

                  int l = ft_bitmap.pitch();
                  ByteBuffer bytebuffer = ft_bitmap.buffer(Math.abs(l) * k);
                  class_1011 class_1011 = new class_1011(class_1012.field_4997, j + 2, k + 2, true);

                  try {
                     for (int i1 = 0; i1 < k; i1++) {
                        for (int j1 = 0; j1 < j; j1++) {
                           int k1 = bytebuffer.get(i1 * l + j1) & 255;
                           class_1011.method_61941(j1 + 1, i1 + 1, k1 << 24 | 16777215);
                        }
                     }

                     RenderSystem.getDevice()
                        .createCommandEncoder()
                        .writeToTexture(I.get(aint[0]), class_1011, 0, 0, aint[1], aint[2], class_1011.method_4307(), class_1011.method_4323(), 0, 0);
                  } catch (Throwable throwable2) {
                     try {
                        class_1011.close();
                     } catch (Throwable throwable1) {
                        throwable2.addSuppressed(throwable1);
                     }

                     throw throwable2;
                  }

                  class_1011.close();
                  clickguitextrenderer$type_l1 = new ClickGuiTextRenderer.Type_l(
                     aint[0], aint[1] + 1, aint[2] + 1, j, k, ft_glyphslot.bitmap_left(), ft_glyphslot.bitmap_top()
                  );
               } else {
                  clickguitextrenderer$type_l1 = new ClickGuiTextRenderer.Type_l(0, 0, 0, 0, 0, 0, 0);
               }
            } catch (Throwable throwable3) {
               if (memorystack != null) {
                  try {
                     memorystack.close();
                  } catch (Throwable throwable) {
                     throwable3.addSuppressed(throwable);
                  }
               }

               throw throwable3;
            }

            if (memorystack != null) {
               memorystack.close();
            }

            K.put(i, clickguitextrenderer$type_l1);
            return clickguitextrenderer$type_l1;
         }

         if (memorystack != null) {
            memorystack.close();
         }

         return (ClickGuiTextRenderer.Type_l)object;
      }
   }

   private static int[] SAsIntArray(int arg0, int arg1) {
      if (I.isEmpty()) {
         LAsVoid();
      }

      if (J + arg0 > 512) {
         H = H + M;
         J = 0;
         M = 0;
      }

      if (H + arg1 > 512) {
         if (I.size() >= 6) {
            return null;
         }

         LAsVoid();
      }

      int[] aint = new int[]{I.size() - 1, J, H};
      J += arg0;
      M = Math.max(M, arg1);
      return aint;
   }

   private static void LAsVoid() {
      GpuDevice gpudevice = RenderSystem.getDevice();
      GpuTexture gputexture = gpudevice.createTexture(() -> "lunex ClickGUI text " + I.size(), 5, TextureFormat.RGBA8, 512, 512, 1, 1);
      I.add(gputexture);
      FontPreset.add(gpudevice.createTextureView(gputexture));
      M = 0;
      H = 0;
      J = 0;
      ClientLog.XVoidOps("Font", "Exact-size ClickGUI text page {} opened", I.size());
   }

   private static void GenericVoidOps() {
      U = false;
      K.clear();

      for (GpuTextureView gputextureview : V) {
         gputextureview.close();
      }

      for (GpuTexture gputexture : I) {
         gputexture.close();
      }

      FontPreset.clear();
      I.clear();
      M = 0;
      H = 0;
      J = 0;
      ClientLog.XVoidOps("Font", "Exact-size ClickGUI text pages full; glyphs will be rasterized again");
   }

   private static boolean XAsBoolean() {
      if (q != BloomQuality.J) {
         uAsVoid();
         q = BloomQuality.J;
         a = false;

         try {
            DAsVoid();
         } catch (IOException | RuntimeException runtimeexception) {
            nAsVoid("Exact-size ClickGUI text unavailable; native text until resource reload", runtimeexception);
         }
      }

      return !a && !PetGeometryBuilder.isEmpty();
   }

   private static void DAsVoid() throws IOException {
      class_3300 class_3300 = class_310.method_1551().method_1478();
      MemoryStack memorystack = MemoryStack.stackPush();

      try {
         PointerBuffer pointerbuffer = memorystack.mallocPointer(1);
         oAsVoid(FreeType.FT_Init_FreeType(pointerbuffer), "init");
         L = pointerbuffer.get(0);
      } catch (Throwable throwable6) {
         if (memorystack != null) {
            try {
               memorystack.close();
            } catch (Throwable throwable2) {
               throwable6.addSuppressed(throwable2);
            }
         }

         throw throwable6;
      }

      if (memorystack != null) {
         memorystack.close();
      }

      HashMap hashmap = new HashMap();

      for (TextDrawing.Type_x textdrawing$type_x : TextDrawing.Type_x.values()) {
         if (textdrawing$type_x.name().startsWith("CLICK_")) {
            String s = textdrawing$type_x.name().toLowerCase(Locale.ROOT);
            class_3298 class_3298 = class_3300.getResourceOrThrow(class_2960.method_60655("lunexsolutions", "font/" + s + ".json"));
            InputStreamReader inputstreamreader = new InputStreamReader(class_3298.method_14482(), StandardCharsets.UTF_8);

            JsonObject jsonobject;
            try {
               jsonobject = JsonParser.parseReader(inputstreamreader).getAsJsonObject().getAsJsonArray("providers").get(0).getAsJsonObject();
            } catch (Throwable throwable3) {
               try {
                  inputstreamreader.close();
               } catch (Throwable throwable1) {
                  throwable3.addSuppressed(throwable1);
               }

               throw throwable3;
            }

            inputstreamreader.close();
            class_2960 class_2960 = net.minecraft.class_2960.method_60654(jsonobject.get("file").getAsString());
            FT_Face ft_face = (FT_Face)hashmap.get(class_2960.toString());
            if (ft_face == null) {
               byte[] abyte;
               try (InputStream inputstream = class_3300.getResourceOrThrow(class_2960.method_45138("font/")).method_14482()) {
                  abyte = inputstream.readAllBytes();
               }

               ByteBuffer bytebuffer = MemoryUtil.memAlloc(abyte.length).put(abyte).flip();
               F.add(bytebuffer);
               MemoryStack memorystack1 = MemoryStack.stackPush();

               try {
                  PointerBuffer pointerbuffer1 = memorystack1.mallocPointer(1);
                  oAsVoid(FreeType.FT_New_Memory_Face(L, bytebuffer, 0L, pointerbuffer1), "face " + class_2960);
                  ft_face = FT_Face.create(pointerbuffer1.get(0));
               } catch (Throwable throwable4) {
                  if (memorystack1 != null) {
                     try {
                        memorystack1.close();
                     } catch (Throwable throwable) {
                        throwable4.addSuppressed(throwable);
                     }
                  }

                  throw throwable4;
               }

               if (memorystack1 != null) {
                  memorystack1.close();
               }

               hashmap.put(class_2960.toString(), ft_face);
            }

            JsonArray jsonarray = jsonobject.getAsJsonArray("shift");
            int i = PetGeometryBuilder.size();
            PetGeometryBuilder.put(
               textdrawing$type_x,
               new ClickGuiTextRenderer.Type_g(
                  i,
                  ft_face,
                  jsonobject.get("size").getAsFloat(),
                  jsonarray == null ? 0.0F : jsonarray.get(0).getAsFloat(),
                  jsonarray == null ? 0.0F : jsonarray.get(1).getAsFloat(),
                  ft_face.units_per_EM()
               )
            );
         }
      }

      ClientLog.GenericVoidOps(
         "Font", "Exact-size ClickGUI text ready: {} faces from {} files, rasterized by FreeType AtEStateHelper the on-screen pixel size", PetGeometryBuilder.size(), hashmap.size()
      );
   }

   private static void oAsVoid(int arg0, String arg1) {
      if (arg0 != 0) {
         throw new IllegalStateException("FreeType " + arg1 + " failed with error " + arg0);
      }
   }

   private static void nAsVoid(String arg0, Exception arg1) {
      a = true;
      ClientLog.lAsVoid("Font", arg0, arg1);
      uAsVoid();
   }

   public static void uAsVoid() {
      for (GpuTextureView gputextureview : V) {
         gputextureview.close();
      }

      for (GpuTexture gputexture : I) {
         gputexture.close();
      }

      FontPreset.clear();
      I.clear();
      K.clear();
      y.clear();
      P.clear();
      PetParticleEmitter.clear();
      M = 0;
      H = 0;
      J = 0;
      HashSet hashset = new HashSet();

      for (ClickGuiTextRenderer.Type_g clickguitextrenderer$type_g : PetGeometryBuilder.values()) {
         if (hashset.add(clickguitextrenderer$type_g.face.address())) {
            FreeType.FT_Done_Face(clickguitextrenderer$type_g.face);
         }
      }

      PetGeometryBuilder.clear();
      if (L != 0L) {
         FreeType.FT_Done_FreeType(L);
         L = 0L;
      }

      for (ByteBuffer bytebuffer : F) {
         MemoryUtil.memFree(bytebuffer);
      }

      F.clear();
   }

   private record Type_g(int index, FT_Face face, float size, float shiftX, float shiftY, int unitsPerEm) {
   }

   private record Type_l(int page, int u, int v, int width, int height, int left, int top) {
      boolean empty() {
         return this.width == 0 || this.height == 0;
      }
   }

   private record Type_r(class_11231 textureSetup, List<float[]> quads, int color, class_8030 scissorArea, class_8030 bounds) implements class_11244 {
      public RenderPipeline comp_4055() {
         return class_10799.field_56883;
      }

      public void method_70917(class_4588 arg1) {
         for (float[] afloat : this.quads) {
            arg1.method_22912(afloat[0], afloat[1], 0.0F).method_22913(afloat[8], afloat[9]).method_39415(this.color);
            arg1.method_22912(afloat[2], afloat[3], 0.0F).method_22913(afloat[8], afloat[11]).method_39415(this.color);
            arg1.method_22912(afloat[4], afloat[5], 0.0F).method_22913(afloat[10], afloat[11]).method_39415(this.color);
            arg1.method_22912(afloat[6], afloat[7], 0.0F).method_22913(afloat[10], afloat[9]).method_39415(this.color);
         }
      }

      public class_11231 comp_4056() {
         return this.textureSetup;
      }

      public class_8030 comp_4069() {
         return this.scissorArea;
      }

      public class_8030 comp_4274() {
         return this.bounds;
      }
   }
}

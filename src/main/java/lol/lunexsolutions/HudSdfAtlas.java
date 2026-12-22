package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1044;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class HudSdfAtlas {
   public static final class_2960 r = HAsIdentifier("textures/gui/hud_sdf.png");
   public static final class_2960 F = HAsIdentifier("textures/gui/hud_sdf.json");
   public static final float l = 0.72727275F;
   private static final int M = 8704;
   private static boolean k;
   private static boolean z;
   private static boolean G;
   private static HudSdfAtlas.Type_l L;

   private HudSdfAtlas() {
   }

   private static class_2960 HAsIdentifier(String arg0) {
      return class_2960.method_60655("lunexsolutions", arg0);
   }

   public static void ItemStackHelper() {
      if (k && !z && !G) {
         try {
            WorldLabelLayout.DAsVoid(HudSdfAtlas.Type_t.J);
            if (class_310.method_1551().method_1478().method_14486(r).isEmpty()) {
               throw new IllegalStateException("Missing " + r);
            }

            try (InputStreamReader inputstreamreader = new InputStreamReader(class_310.method_1551().method_1478().open(F), StandardCharsets.UTF_8)) {
               L = HudSdfAtlas.Type_l.parse(JsonParser.parseReader(inputstreamreader).getAsJsonObject());
            }

            z = true;
            TextDrawing.XVoidOps();
            ClientLog.GenericVoidOps("HUD", "Distance-field HUD text and icons ready; native Inter remains the fallback");
         } catch (Exception exception) {
            G = true;
            L = null;
            ClientLog.lAsVoid("HUD", "Distance-field HUD text unavailable; native Inter text and icon textures until resource reload", exception);
         }
      }
   }

   public static void hAsVoid() {
      boolean flag = z;
      G = false;
      z = false;
      L = null;
      if (flag) {
         TextDrawing.XVoidOps();
      }
   }

   private static HudSdfAtlas.Type_l PAsOa_Type_l() {
      k = true;
      return z && FontPreset.wAsV_Type_x() == TextDrawing.Type_x.MEDIUM ? L : null;
   }

   public static float jAsFloat(String arg0, double arg1) {
      HudSdfAtlas.Type_l hudsdfatlas$type_l = PAsOa_Type_l();
      if (hudsdfatlas$type_l == null) {
         return FontPreset.cAsInt(arg0, arg1);
      } else {
         float f = 0.0F;
         int i = -1;
         int j = 0;

         while (j < arg0.length()) {
            int k = arg0.codePointAt(j);
            HudSdfAtlas.Type_a hudsdfatlas$type_a = hudsdfatlas$type_l.glyph(k);
            if (hudsdfatlas$type_a == null) {
               if (i < 0) {
                  i = j;
               }
            } else {
               if (i >= 0) {
                  f += UAsFloat(arg0.substring(i, j)) * (float)(arg1 / 11.0);
                  i = -1;
               }

               f += hudsdfatlas$type_a.advance() * (float)arg1;
            }

            j += Character.charCount(k);
         }

         if (i >= 0) {
            f += UAsFloat(arg0.substring(i)) * (float)(arg1 / 11.0);
         }

         return f;
      }
   }

   private static float UAsFloat(String arg0) {
      return TextDrawing.qAsInt(arg0, TextDrawing.Type_x.MEDIUM);
   }

   public static String bAsString(String arg0, double arg1, double arg3) {
      if (jAsFloat(arg0, arg3) <= arg1) {
         return arg0;
      } else {
         int i = arg0.length();

         while (i > 0 && jAsFloat(arg0.substring(0, i) + "…", arg3) > arg1) {
            i = arg0.offsetByCodePoints(i, -1);
         }

         return i == 0 ? "" : arg0.substring(0, i) + "…";
      }
   }

   public static void DAsVoid(class_332 arg0, String arg1, double arg2, double arg4, double arg6, int arg8) {
      final int color = AutoCloseableQg.iAsInt(arg8);
      if (color >>> 24 >= 4 && !arg1.isEmpty()) {
         HudSdfAtlas.Type_l hudsdfatlas$type_l = PAsOa_Type_l();
         if (hudsdfatlas$type_l == null) {
            dAsVoid(arg0, arg1, arg2, arg4, arg6, color);
         } else {
            float[] afloat = new float[arg1.length() * 16];
            int i = UAsInt(hudsdfatlas$type_l, arg1, (float)arg2, (float)arg4, (float)arg6, afloat, (var6xx, arg7) -> {
               dAsVoid(arg0, var6xx, arg7, arg4, arg6, color);
               return UAsFloat(var6xx) * (float)(arg6 / 11.0);
            });
            EmptyActionMarker(arg0, afloat, i, color);
         }
      }
   }

   public static int UAsInt(HudSdfAtlas.Type_l arg0, String arg1, float arg2, float arg3, float arg4, float[] arg5, HudSdfAtlas.Type_y arg6) {
      int i = 0;
      int j = -1;
      float f = arg2;
      float f1 = arg3 + arg4 * 0.72727275F;
      int k = 0;

      while (k < arg1.length()) {
         int l = arg1.codePointAt(k);
         HudSdfAtlas.Type_a hudsdfatlas$type_a = arg0.glyph(l);
         if (hudsdfatlas$type_a == null) {
            if (j < 0) {
               j = k;
            }
         } else {
            if (j >= 0) {
               f += arg6.NAsFloat(arg1.substring(j, k), f);
               j = -1;
            }

            if (hudsdfatlas$type_a.visible()) {
               i = jAsInt(
                  arg5,
                  i,
                  f + hudsdfatlas$type_a.left() * arg4,
                  f1 - hudsdfatlas$type_a.top() * arg4,
                  f + hudsdfatlas$type_a.right() * arg4,
                  f1 - hudsdfatlas$type_a.bottom() * arg4,
                  hudsdfatlas$type_a
               );
            }

            f += hudsdfatlas$type_a.advance() * arg4;
         }

         k += Character.charCount(l);
      }

      if (j >= 0) {
         arg6.NAsFloat(arg1.substring(j), f);
      }

      return i;
   }

   private static void dAsVoid(class_332 arg0, String arg1, double arg2, double arg4, double arg6, int arg8) {
      float f = (float)(arg6 / FontPreset.rAsDouble());
      arg0.method_51448().pushMatrix();
      arg0.method_51448().translate((float)arg2, (float)arg4).scale(f, f);
      TextDrawing.oAsVoid(arg0, arg1, 0, 0, arg8, FontPreset.wAsV_Type_x());
      arg0.method_51448().popMatrix();
   }

   public static boolean NAsBoolean(class_332 arg0, String arg1, double arg2, double arg4, double arg6, int arg8) {
      HudSdfAtlas.Type_l hudsdfatlas$type_l = PAsOa_Type_l();
      HudSdfAtlas.Type_a hudsdfatlas$type_a = hudsdfatlas$type_l == null ? null : hudsdfatlas$type_l.icons().get(arg1);
      if (hudsdfatlas$type_a == null) {
         return false;
      } else {
         arg8 = AutoCloseableQg.iAsInt(arg8);
         if (arg8 >>> 24 < 4) {
            return true;
         } else {
            float[] afloat = new float[16];
            EmptyActionMarker(arg0, afloat, QAsInt(hudsdfatlas$type_a, (float)arg2, (float)arg4, (float)arg6, afloat), arg8);
            return true;
         }
      }
   }

   public static int QAsInt(HudSdfAtlas.Type_a arg0, float arg1, float arg2, float arg3, float[] arg4) {
      return jAsInt(arg4, 0, arg1 + arg0.left() * arg3, arg2 + arg0.top() * arg3, arg1 + arg0.right() * arg3, arg2 + arg0.bottom() * arg3, arg0);
   }

   private static int jAsInt(float[] arg0, int arg1, float arg2, float arg3, float arg4, float arg5, HudSdfAtlas.Type_a arg6) {
      int i = arg1 * 16;
      arg0[i] = arg2;
      arg0[i + 1] = arg3;
      arg0[i + 2] = arg6.u0();
      arg0[i + 3] = arg6.v0();
      arg0[i + 4] = arg2;
      arg0[i + 5] = arg5;
      arg0[i + 6] = arg6.u0();
      arg0[i + 7] = arg6.v1();
      arg0[i + 8] = arg4;
      arg0[i + 9] = arg5;
      arg0[i + 10] = arg6.u1();
      arg0[i + 11] = arg6.v1();
      arg0[i + 12] = arg4;
      arg0[i + 13] = arg3;
      arg0[i + 14] = arg6.u1();
      arg0[i + 15] = arg6.v0();
      return arg1 + 1;
   }

   private static void EmptyActionMarker(class_332 arg0, float[] arg1, int arg2, int arg3) {
      if (arg2 != 0) {
         class_1044 class_1044 = class_310.method_1551().method_1531().method_4619(r);
         class_11231 class_11231 = net.minecraft.class_11231.method_70900(class_1044.method_71659(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
         arg0.field_59826
            .method_70919(new HudSdfAtlas.Type_v(arg0.method_51448(), Arrays.copyOf(arg1, arg2 * 16), arg3, class_11231, arg0.field_44659.method_70863()));
      }
   }

   public record Type_a(float advance, float left, float top, float right, float bottom, float u0, float v0, float u1, float v1) {
      boolean visible() {
         return this.u1 > this.u0;
      }
   }

   public record Type_l(HudSdfAtlas.Type_a[] direct, Map<Integer, HudSdfAtlas.Type_a> extended, Map<String, HudSdfAtlas.Type_a> icons) {
      public HudSdfAtlas.Type_a glyph(int arg1) {
         return arg1 >= 0 && arg1 < this.direct.length ? this.direct[arg1] : this.extended.get(arg1);
      }

      public static HudSdfAtlas.Type_l parse(JsonObject arg0) {
         JsonObject jsonobject = arg0.getAsJsonObject("atlas");
         float f = jsonobject.get("width").getAsFloat();
         float f1 = jsonobject.get("height").getAsFloat();
         HudSdfAtlas.Type_a[] ahudsdfatlas$type_a = new HudSdfAtlas.Type_a[8704];
         HashMap hashmap = new HashMap();

         for (JsonElement jsonelement : arg0.getAsJsonArray("glyphs")) {
            HudSdfAtlas.Type_a hudsdfatlas$type_a = glyph(jsonelement.getAsJsonObject(), f, f1);
            int i = jsonelement.getAsJsonObject().get("unicode").getAsInt();
            if (i < 8704) {
               ahudsdfatlas$type_a[i] = hudsdfatlas$type_a;
            } else {
               hashmap.put(i, hudsdfatlas$type_a);
            }
         }

         HashMap hashmap1 = new HashMap();

         for (JsonElement jsonelement1 : arg0.getAsJsonArray("icons")) {
            hashmap1.put(jsonelement1.getAsJsonObject().get("name").getAsString(), glyph(jsonelement1.getAsJsonObject(), f, f1));
         }

         return new HudSdfAtlas.Type_l(ahudsdfatlas$type_a, Map.copyOf(hashmap), Map.copyOf(hashmap1));
      }

      private static HudSdfAtlas.Type_a glyph(JsonObject arg0, float arg1, float arg2) {
         float f = arg0.has("advance") ? arg0.get("advance").getAsFloat() : 0.0F;
         if (!arg0.has("plane")) {
            return new HudSdfAtlas.Type_a(f, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            JsonArray jsonarray = arg0.getAsJsonArray("plane");
            JsonArray jsonarray1 = arg0.getAsJsonArray("atlas");
            float f1 = jsonarray1.get(0).getAsFloat();
            float f2 = jsonarray1.get(1).getAsFloat();
            return new HudSdfAtlas.Type_a(
               f,
               jsonarray.get(0).getAsFloat(),
               jsonarray.get(1).getAsFloat(),
               jsonarray.get(2).getAsFloat(),
               jsonarray.get(3).getAsFloat(),
               f1 / arg1,
               f2 / arg2,
               (f1 + jsonarray1.get(2).getAsFloat()) / arg1,
               (f2 + jsonarray1.get(3).getAsFloat()) / arg2
            );
         }
      }
   }

   private static final class Type_t {
      static final RenderPipeline J = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
         .withLocation(HudSdfAtlas.HAsIdentifier("gui_sdf"))
         .withFragmentShader(HudSdfAtlas.HAsIdentifier("gui/sdf"))
         .build();
   }

   public record Type_v(Matrix3x2fc pose, float[] vertices, int color, class_11231 textureSetup, class_8030 scissorArea, class_8030 bounds)
      implements class_11244 {
      public Type_v(Matrix3x2fc arg1, float[] arg2, int arg3, class_11231 arg4, class_8030 arg5) {
         this(new Matrix3x2f(arg1), arg2, arg3, arg4, arg5, bounds(arg1, arg2, arg5));
      }

      public RenderPipeline comp_4055() {
         return HudSdfAtlas.Type_t.J;
      }

      public void method_70917(class_4588 arg1) {
         for (int i = 0; i < this.vertices.length; i += 4) {
            float f = this.vertices[i];
            float f1 = this.vertices[i + 1];
            arg1.method_22912(this.pose.m00() * f + this.pose.m10() * f1 + this.pose.m20(), this.pose.m01() * f + this.pose.m11() * f1 + this.pose.m21(), 0.0F)
               .method_22913(this.vertices[i + 2], this.vertices[i + 3])
               .method_39415(this.color);
         }
      }

      static class_8030 bounds(Matrix3x2fc arg0, float[] arg1, class_8030 arg2) {
         float f = 3.4028235E38F;
         float f1 = 3.4028235E38F;
         float f2 = -3.4028235E38F;
         float f3 = -3.4028235E38F;

         for (int i = 0; i < arg1.length; i += 4) {
            f = Math.min(f, arg1[i]);
            f2 = Math.max(f2, arg1[i]);
            f1 = Math.min(f1, arg1[i + 1]);
            f3 = Math.max(f3, arg1[i + 1]);
         }

         int k = (int)Math.floor(f);
         int j = (int)Math.floor(f1);
         class_8030 class_8030 = new class_8030(k, j, (int)Math.ceil(f2) - k, (int)Math.ceil(f3) - j).method_71523(arg0);
         return arg2 == null ? class_8030 : arg2.method_49701(class_8030);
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

   public interface Type_y {
      float NAsFloat(String arg1, float arg2);
   }
}

package lol.lunexsolutions;

import net.minecraft.class_2960;
import net.minecraft.class_332;

public final class IslandLyricsPreview {
   public static final int K = 300;
   public static final int C = 20;
   static final int F = 44;
   static final int U = 10;
   static final int p = 13;
   static final long n = 380000000L;
   static final long X = 520000000L;
   static final double S = 1.6;
   private static final int e = -1250068;
   private static final int b = -4671294;
   private static final int w = 805306368;
   private static final class_2960 z = class_2960.method_60655("lunexsolutions", "textures/gui/logo.png");
   private static final IslandLyricsPreview.Type_a T = new IslandLyricsPreview.Type_a(
      IslandLyricsPreview.Type_m.LYRIC, "Island Lyrics preview line", "sample", true, 0.0
   );
   private final IslandLyricsPreview.Type_i d = new IslandLyricsPreview.Type_i(44.0F, 170.0F, 19.0F);
   private final IslandLyricsPreview.Type_i I = new IslandLyricsPreview.Type_i(14.0F, 170.0F, 19.0F);
   private final IslandLyricsPreview.Type_i t = new IslandLyricsPreview.Type_i(0.0F, 90.0F, 18.0F);
   private final IslandLyricsPreview.Type_i Y = new IslandLyricsPreview.Type_i(0.0F, 120.0F, 20.0F);
   private IslandLyricsPreview.Type_a L = IslandLyricsPreview.Type_a.IDLE;
   private IslandLyricsPreview.Type_a E = IslandLyricsPreview.Type_a.IDLE;
   private long O;
   private long s;
   private double j;

   static IslandLyricsPreview.Type_a zAsOb_Type_a(LyricsController.Type_r arg0, long arg1) {
      MediaSessionMetadata mediasessionmetadata = arg0 == null ? null : arg0.playback();
      if (mediasessionmetadata != null && arg1 - mediasessionmetadata.observedAt() <= 4000000000L) {
         String s = mediasessionmetadata.key();
         TimedLyricsParser timedlyricsparser = arg0.lyrics() == null ? null : arg0.lyrics().timed();
         double d0 = mediasessionmetadata.positionAt(arg1);
         if (timedlyricsparser != null && mediasessionmetadata.playing()) {
            int i = timedlyricsparser.hAsInt(d0);
            String s1 = timedlyricsparser.yAsString(i, d0);
            if (!s1.isBlank()) {
               double PDoubleOps = timedlyricsparser.wAsList().get(i).seconds();
               double d2 = i + 1 < timedlyricsparser.wAsList().size() ? timedlyricsparser.wAsList().get(i + 1).seconds() : mediasessionmetadata.duration();
               double d3 = Math.clamp((d0 - PDoubleOps) / Math.clamp(d2 - PDoubleOps, 0.2, 18.0), 0.0, 1.0);
               return new IslandLyricsPreview.Type_a(IslandLyricsPreview.Type_m.LYRIC, s1, "l" + s + "\u001f" + i, true, d3);
            }
         }

         String s2 = mediasessionmetadata.artist().isBlank()
            ? mediasessionmetadata.title()
            : mediasessionmetadata.title() + "  ·  " + mediasessionmetadata.artist();
         return new IslandLyricsPreview.Type_a(IslandLyricsPreview.Type_m.SONG, s2, "s" + s, mediasessionmetadata.playing(), 0.0);
      } else {
         return IslandLyricsPreview.Type_a.IDLE;
      }
   }

   public boolean oAsBoolean(LyricsController.Type_r arg1, long arg2) {
      return zAsOb_Type_a(arg1, arg2).kind != IslandLyricsPreview.Type_m.IDLE || this.Y.h >= 0.02F;
   }

   public void ChunkRegionHelper() {
      this.L = this.E = IslandLyricsPreview.Type_a.IDLE;
      this.d.EmptyActionMarker(44.0F);
      this.I.EmptyActionMarker(14.0F);
      this.t.EmptyActionMarker(0.0F);
      this.Y.EmptyActionMarker(0.0F);
      this.O = this.s = 0L;
      this.j = 0.0;
   }

   public void Obf_863015af(class_332 arg1, int arg2, int arg3, int arg4, LyricsController.Type_r arg5, long arg6) {
      float f = this.s == 0L ? 0.0F : Math.min(0.05F, (float)(arg6 - this.s) / 1.0E9F);
      this.s = arg6;
      IslandLyricsPreview.Type_a islandlyricspreview$type_a = zAsOb_Type_a(arg5, arg6);
      if (!islandlyricspreview$type_a.key.equals(this.L.key)) {
         this.E = this.L;
         this.L = islandlyricspreview$type_a;
         this.O = arg6;
         if (islandlyricspreview$type_a.kind == IslandLyricsPreview.Type_m.LYRIC) {
            this.t.EmptyActionMarker(0.0F);
         }
      } else {
         this.L = islandlyricspreview$type_a;
      }

      if (this.L.playing) {
         this.j = (this.j + f * 1.6 * 3.141592653589793 * 2.0) % 6.283185307179586;
      }

      float f1 = this.L.kind == IslandLyricsPreview.Type_m.IDLE ? 44.0F : eAsFloat(this.L, arg4);
      float f2 = this.Y.kAsFloat(this.L.kind == IslandLyricsPreview.Type_m.IDLE ? 0.0F : 1.0F, f);
      float f3 = this.d.kAsFloat(f1, f);
      float f4 = this.I.kAsFloat(this.L.kind == IslandLyricsPreview.Type_m.IDLE ? 14.0F : 20.0F, f);
      if (!(f2 < 0.02F)) {
         float f5 = GAsFloat(Math.clamp((float)(arg6 - this.O) / 3.8E8F, 0.0F, 1.0F));
         float f6 = 0.0F;
         if (this.L.kind == IslandLyricsPreview.Type_m.LYRIC) {
            float f7 = HudSdfAtlas.jAsFloat(this.L.text, 10.0) - (Math.round(f3) - 50);
            f6 = this.t.kAsFloat(f7 <= 0.0F ? 0.0F : (float)Math.clamp(this.L.progress * (f7 + 30.0F) - 15.0, 0.0, (double)f7), f);
         }

         float f8 = Math.clamp((float)(arg6 - this.O) / 5.2E8F, 0.0F, 1.0F);
         this.IAsVoid(arg1, arg2, arg3, arg4, Math.max(12, Math.round(f3)), Math.max(8, Math.round(f4)), f2, f5, f8, f6, arg6);
      }
   }

   public void NAsVoid(class_332 arg1, int arg2, int arg3, int arg4, long arg5) {
      IslandLyricsPreview.Type_a islandlyricspreview$type_a = this.L;
      this.L = T;

      try {
         this.IAsVoid(arg1, arg2, arg3, arg4, Math.round(eAsFloat(T, arg4)), 20, 1.0F, 1.0F, 1.0F, 0.0F, arg5);
      } finally {
         this.L = islandlyricspreview$type_a;
      }
   }

   private static float eAsFloat(IslandLyricsPreview.Type_a arg0, int arg1) {
      return Math.clamp(HudSdfAtlas.jAsFloat(arg0.text, 10.0) + 62.0F, 110.0F, (float)Math.max(110, arg1));
   }

   private void IAsVoid(class_332 arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float arg7, float arg8, float arg9, float arg10, long arg11) {
      int i = arg2 + (arg4 - arg5) / 2;
      int j = arg3 + (20 - arg6) / 2;
      int k = arg6 / 2;

      try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(Math.clamp(arg7, 0.0F, 1.0F))) {
         RoundedShapePipeline.EmptyActionMarker(arg1, i, j, arg5, arg6, k, 3.0F, 805306368, 805306368);
         RoundedShapePipeline.nAsVoid(arg1, i, j, arg5, arg6, k, MenuLogoLayout.zAsInt());
         arg1.method_44379(i + 2, j, i + arg5 - 2, j + arg6);

         try {
            if (arg8 < 1.0F && this.E.kind != IslandLyricsPreview.Type_m.IDLE) {
               try (AutoCloseableQg qgx = AutoCloseableQg.nAsQg((1.0F - arg8) * 0.5)) {
                  int l = Math.round(arg8 * 3.0F);
                  this.kAsVoid(arg1, this.E, i - l, j, arg5, arg6, arg11, 0.0F, 1.0F);
                  this.kAsVoid(arg1, this.E, i + l, j, arg5, arg6, arg11, 0.0F, 1.0F);
               }
            }

            try (AutoCloseableQg qgx = AutoCloseableQg.nAsQg(arg8)) {
               if (this.L.kind == IslandLyricsPreview.Type_m.IDLE) {
                  double d0 = 0.5 + 0.5 * Math.sin(arg11 / 9.0E8);
                  PAsVoid(arg1, i + arg5 / 2.0F, j + arg6 / 2.0F, 2.2F, Obf_fb0f88b2.pAsInt(AutoCloseableResource.w, 0.55 + 0.35 * d0));
               } else {
                  this.kAsVoid(arg1, this.L, i, j, arg5, arg6, arg11, arg10, arg9);
               }
            }
         } finally {
            arg1.method_44380();
         }
      }
   }

   private void kAsVoid(class_332 arg1, IslandLyricsPreview.Type_a arg2, int arg3, int arg4, int arg5, int arg6, long arg7, float arg9, float arg10) {
      float f = arg4 + arg6 / 2.0F;
      this.tAsVoid(arg1, arg3 + 12, f);
      fAsVoid(arg1, arg3 + arg5 - 22, f, arg2.playing, arg7);
      int i = arg3 + 23;
      int j = arg5 - 50;
      double d0 = arg4 + (arg6 - 10) / 2.0;
      if (arg2.kind == IslandLyricsPreview.Type_m.LYRIC) {
         arg1.method_44379(i - 1, arg4, i + j + 1, arg4 + arg6);

         try {
            if (arg10 < 1.0F) {
               EAsVoid(arg1, arg2.text, i - arg9, d0, arg10);
            } else {
               HudRenderer.fAsVoid(arg1, arg2.text, i - arg9, d0, 10.0, -1250068);
            }
         } finally {
            arg1.method_44380();
         }
      } else {
         HudRenderer.fAsVoid(arg1, HudSdfAtlas.bAsString(arg2.text, j, 10.0), i, d0, 10.0, -4671294);
      }
   }

   private static void EAsVoid(class_332 arg0, String arg1, double arg2, double arg4, float arg6) {
      float f = Math.max(1.0F, HudSdfAtlas.jAsFloat(arg1, 10.0));
      float f1 = 0.0F;
      int i = 0;

      while (i < arg1.length()) {
         int j = arg1.codePointAt(i);
         String s = new String(Character.toChars(j));
         float f2 = HudSdfAtlas.jAsFloat(s, 10.0);
         float f3 = Math.clamp((arg6 - (f1 + f2 / 2.0F) / f * 0.5F) / 0.5F, 0.0F, 1.0F);
         if (f3 > 0.0F && !Character.isWhitespace(j)) {
            try (AutoCloseableQg AutoCloseableQg = lol.lunexsolutions.AutoCloseableQg.nAsQg(f3)) {
               HudRenderer.fAsVoid(arg0, s, arg2 + f1, arg4 + 4.0F * (1.0F - GAsFloat(f3)), 10.0, -1250068);
            }
         }

         f1 += f2;
         i += Character.charCount(j);
      }
   }

   private void tAsVoid(class_332 arg1, float arg2, float arg3) {
      arg1.method_51448().pushMatrix();

      try {
         arg1.method_51448().translate(arg2, arg3).rotate((float)this.j);
         if (!HudSdfAtlas.NAsBoolean(arg1, "logo", -6.5, -6.5, 13.0, -1)) {
            GuiTextureDrawing.AAsVoid(arg1, z, -6, -6, 13, 13, 64, 64);
         }
      } finally {
         arg1.method_51448().popMatrix();
      }
   }

   private static void fAsVoid(class_332 arg0, int arg1, float arg2, boolean arg3, long arg4) {
      double d0 = arg4 / 1.0E9;

      for (int i = 0; i < 4; i++) {
         float f = arg3 ? (float)(3.0 + 5.0 * Math.abs(Math.sin(d0 * (2.6 + i * 1.1) + i * 1.7))) : 2.5F;
         arg0.method_51448().pushMatrix();

         try {
            arg0.method_51448().translate(arg1 + i * 3.5F, arg2 - f / 2.0F);
            RoundedShapePipeline.nAsVoid(arg0, 0.0F, 0.0F, 2.0F, Math.max(2, Math.round(f)), 1.0F, Obf_fb0f88b2.pAsInt(AutoCloseableResource.w, 0.95));
         } finally {
            arg0.method_51448().popMatrix();
         }
      }
   }

   private static void PAsVoid(class_332 arg0, float arg1, float arg2, float arg3, int arg4) {
      arg0.method_51448().pushMatrix();

      try {
         arg0.method_51448().translate(arg1, arg2).scale(arg3 / 8.0F, arg3 / 8.0F);
         RoundedShapePipeline.nAsVoid(arg0, -8.0F, -8.0F, 16.0F, 16.0F, 8.0F, arg4);
      } finally {
         arg0.method_51448().popMatrix();
      }
   }

   static float GAsFloat(float arg0) {
      float f = 1.0F - arg0;
      return 1.0F - f * f * f;
   }

   record Type_a(IslandLyricsPreview.Type_m kind, String text, String key, boolean playing, double progress) {
      static final IslandLyricsPreview.Type_a IDLE = new IslandLyricsPreview.Type_a(IslandLyricsPreview.Type_m.IDLE, "", "i", false, 0.0);
   }

   static final class Type_i {
      float h;
      float G;
      final float D;
      final float L;

      Type_i(float arg1, float arg2, float arg3) {
         this.h = arg1;
         this.D = arg2;
         this.L = arg3;
      }

      float kAsFloat(float arg1, float arg2) {
         int i = Math.max(1, (int)Math.ceil(arg2 / 0.008F));
         float f = arg2 / i;

         for (int j = 0; j < i; j++) {
            float f1 = this.D * (arg1 - this.h) - this.L * this.G;
            this.G += f1 * f;
            this.h = this.h + this.G * f;
         }

         return this.h;
      }

      void EmptyActionMarker(float arg1) {
         this.h = arg1;
         this.G = 0.0F;
      }
   }

   static enum Type_m {
      IDLE,
      SONG,
      LYRIC;
   }
}

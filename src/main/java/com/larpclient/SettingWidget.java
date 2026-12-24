package com.larpclient;

import com.larpclient.module.BooleanSetting;
import com.larpclient.module.ColorSetting;
import com.larpclient.module.FakeSpawner;
import com.larpclient.module.KeybindSetting;
import com.larpclient.module.ModeSetting;
import com.larpclient.module.Module;
import com.larpclient.module.NumberSetting;
import com.larpclient.module.Setting;
import com.larpclient.module.TextSetting;
import java.awt.Color;
import java.math.BigDecimal;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;

public final class SettingWidget extends GuiWidget {
   private final Setting<?> t;
   private final boolean e;
   private boolean O;
   private boolean z;
   private boolean p;
   private boolean w;
   private boolean P;
   private boolean E;
   private boolean a;
   private Module m;
   private boolean I;
   private String s = "";
   private long h;
   private long K;
   private String q;
   private final SmoothValue d = new SmoothValue(0.0);
   private final SmoothValue A = new SmoothValue(0.0);
   private final SmoothValue N;
   private final SmoothValue b;
   private final SmoothValue D;
   private int R = 1;
   private int u = -1;
   private int X;
   private int M;
   private int C;
   private int L;
   private int o;
   private int n;
   private int S;
   private int c;
   private final TextInputWidget l;
   private final TextInputWidget g;
   private boolean r;
   private List<String> Z = List.of();
   private int G;

   public SettingWidget(Setting<?> arg1) {
      this(arg1, false);
   }

   public SettingWidget(Setting<?> arg1, boolean arg2) {
      this.e = arg2;
      this.t = arg1;
      this.l = arg1 instanceof ModeSetting modesetting && modesetting.isSearchable()
         ? new TextInputWidget("Search options...", var1x -> this.SAsVoid(), 96)
         : null;
      this.g = arg1 instanceof TextSetting textsetting ? new TextInputWidget(textsetting.NAsString(), arg0 -> {}, 128).MAsQq(this::OAsVoid) : null;
      if (arg1 instanceof ModeSetting modesetting1) {
         this.Z = modesetting1.getVisibleModes();
      }

      this.N = new SmoothValue(arg1 instanceof BooleanSetting booleansetting && booleansetting.getValue() ? 1 : 0);
      this.b = new SmoothValue(arg1 instanceof NumberSetting numbersetting ? numbersetting.getNormalizedValue() : 0.0);
      this.D = new SmoothValue(this.qAsNumberSetting() != null ? this.qAsNumberSetting().getNormalizedValue() : 0.0);
      this.F = this.eAsBoolean() ? 38 : 26;
   }

   public boolean vAsBoolean() {
      return this.e || this.t.isVisible();
   }

   public static SettingWidget LAsQf(Setting<?> arg0) {
      if (!(arg0 instanceof BooleanSetting)) {
         throw new IllegalArgumentException("Toggle chips require boolean settings");
      } else {
         SettingWidget settingwidget = new SettingWidget(arg0);
         settingwidget.O = true;
         settingwidget.F = 24;
         return settingwidget;
      }
   }

   public boolean LAsBoolean() {
      return this.O;
   }

   public int GAsInt() {
      String s = this.LAsString();
      return TextDrawing.UAsInt(this.t.getDisplayName()) + 20 + (s == null ? 0 : jAsInt(s) + 4);
   }

   public String SAsString() {
      if (this.cAsModule() == null) {
         return this.t.getDescription();
      } else {
         int i = this.tAsInt();
         String s = this.t instanceof BooleanSetting ? "toggle" : "cycle";
         String s1 = i == -1
            ? "Middle click to bind a key or mouse button that " + s + "s this."
            : "Shortcut: " + KeybindNames.eAsString(i) + ". Middle click to change, then Escape/Delete to clear.";
         return this.t.getDescription() + " " + s1;
      }
   }

   private Module cAsModule() {
      if (!this.I) {
         this.I = true;
         LarpClient lunexsolutions = LarpClient.CAsLarpClient();
         if (lunexsolutions != null && lunexsolutions.mAsF() != null && SettingShortcuts.lAsBoolean(this.t)) {
            this.m = SettingShortcuts.aAsModule(lunexsolutions.mAsF().NAsList(), this.t);
         }
      }

      return this.m;
   }

   private int tAsInt() {
      Module module = this.cAsModule();
      return module == null ? -1 : LarpClient.CAsLarpClient().fAsBo().yAsN7().k.KAsInt(module, this.t);
   }

   private void DAsVoid(int arg1) {
      Module module = this.cAsModule();
      if (module != null && LarpClient.CAsLarpClient().fAsBo().BAsBoolean(module, this.t, arg1)) {
         GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
      }
   }

   private String LAsString() {
      if (this.P) {
         return "Press key…";
      } else {
         int i = this.tAsInt();
         return i == -1 ? null : KeybindNames.eAsString(i);
      }
   }

   private static int jAsInt(String arg0) {
      return TextDrawing.jAsInt(arg0, TextDrawing.Type_s.HELP) + 8;
   }

   private void ZAsVoid(class_332 arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      String s = this.LAsString();
      if (s == null) {
         TextDrawing.UAsVoid(arg1, TextDrawing.HAsString(this.t.getDisplayName(), arg2), arg3, arg4, arg5);
      } else {
         int i = Math.min(jAsInt(s), Math.max(1, arg2 / 2));
         String s1 = TextDrawing.HAsString(this.t.getDisplayName(), Math.max(1, arg2 - i - 4));
         TextDrawing.UAsVoid(arg1, s1, arg3, arg4, arg5);
         int j = arg3 + TextDrawing.UAsInt(s1) + 4;
         GuiDrawing.CAsVoid(arg1, j, arg4 - 2, i, 13, 3, ColorMath.XAsInt(arg5, 0.08));
         TextDrawing.NAsVoid(
            arg1, TextDrawing.zAsString(s, i - 8, TextDrawing.Type_s.HELP), j + 4, arg4, this.P ? arg6 : ColorMath.XAsInt(arg5, 0.7), TextDrawing.Type_s.HELP
         );
      }
   }

   public boolean yAsBoolean() {
      return this.z && this.Y;
   }

   public void BAsVoid() {
      this.z = false;
      this.p = false;
      this.A.aAsVoid(0.0);
      if (this.l != null) {
         this.l.hAsVoid();
      }
   }

   private int SAsInt() {
      return this.l == null ? 0 : Math.min(24, this.o);
   }

   private int KAsInt() {
      return Math.max(0, (this.o - this.SAsInt()) / 20);
   }

   private void SAsVoid() {
      this.Z = ((ModeSetting)this.t).EAsList(this.l.W);
      this.n = this.G = 0;
      this.fAsVoid(this.S, this.c);
   }

   private int xAsInt() {
      return Math.min(148, this.V / 2 - 4);
   }

   private int VAsInt() {
      return this.k + this.V - this.xAsInt() - 4;
   }

   private boolean eAsBoolean() {
      return this.t instanceof NumberSetting numbersetting && (numbersetting.PAsBoolean() || numbersetting.OAsNumberSetting() != null);
   }

   private int zAsInt() {
      return this.eAsBoolean() ? this.k + 6 : this.VAsInt();
   }

   private int JAsInt() {
      return this.eAsBoolean() ? this.x + 29 : this.x + 11;
   }

   private int QAsInt() {
      return Math.max(1, this.eAsBoolean() ? this.V - 12 : this.xAsInt() - this.TAsInt() - 14);
   }

   private NumberSetting qAsNumberSetting() {
      return this.t instanceof NumberSetting numbersetting ? numbersetting.OAsNumberSetting() : null;
   }

   private int TAsInt() {
      if (!this.eAsBoolean()) {
         return 44;
      } else if (class_310.method_1551() == null) {
         return 44;
      } else {
         if (this.u < 0) {
            this.u = Math.clamp((long)(TextDrawing.UAsInt(((NumberSetting)this.t).JAsString()) + 10), 44, 96);
         }

         return this.u;
      }
   }

   private int wAsInt() {
      return this.k + this.V - 4 - this.TAsInt();
   }

   private String MAsString() {
      if (this.t instanceof NumberSetting numbersetting) {
         NumberSetting numbersetting1 = numbersetting.OAsNumberSetting();
         long j = Double.doubleToLongBits(numbersetting.getValue());
         long i = numbersetting1 == null ? 0L : Double.doubleToLongBits(numbersetting1.getValue());
         if (this.q == null || this.h != j || this.K != i) {
            this.q = !numbersetting.PAsBoolean() && numbersetting1 == null
               ? BigDecimal.valueOf(numbersetting.getValue()).stripTrailingZeros().toPlainString()
               : numbersetting.XAsString();
            this.h = j;
            this.K = i;
         }

         return this.q;
      } else if (this.t instanceof KeybindSetting keybindsetting) {
         return KeybindNames.eAsString(keybindsetting.getValue());
      } else {
         return this.t instanceof ModeSetting modesetting ? modesetting.getModeLabel(modesetting.getValue()) : this.t.getValueAsString();
      }
   }

   public void fAsVoid(int arg1, int arg2) {
      if (this.l == null && this.t instanceof ModeSetting modesetting) {
         this.Z = modesetting.getVisibleModes();
      }

      this.S = arg1;
      this.c = arg2;
      this.M = this.t instanceof ModeSetting ? this.VAsInt() : this.k;
      this.L = this.t instanceof ModeSetting ? this.xAsInt() : this.V;
      int i = this.t instanceof ModeSetting ? (this.l == null ? 0 : 24) + Math.max(1, Math.min(8, this.Z.size())) * 20 : 80;
      this.o = Math.min(i, Math.max(0, arg2 - arg1));
      int j = (int)Math.round((1.0 - this.A.bAsDouble(this.z ? 1.0 : 0.0, 160)) * 4.0);
      this.C = Math.clamp((long)(this.x + this.F + j), arg1, Math.max(arg1, arg2 - this.o));
      if (this.t instanceof ModeSetting) {
         this.n = Math.clamp((long)this.n, 0, Math.max(0, this.Z.size() - Math.max(1, this.KAsInt())));
      }

      if (this.l != null) {
         this.l.k = this.M + 3;
         this.l.x = this.C + 2;
         this.l.V = Math.max(1, this.L - 6);
         this.l.F = Math.max(0, this.SAsInt() - 4);
      }
   }

   public boolean uAsBoolean(double arg1, double arg3) {
      return this.yAsBoolean() && GuiTextureDrawing.ZAsBoolean(arg1, arg3, this.M, this.C, this.L, this.o);
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      if (this.Y) {
         boolean flag = this.contains(arg2, arg3);
         double d0 = this.d.bAsDouble(!flag && !this.y ? 0.0 : 1.0, 150);
         int i = TickSchedulerHelper.readableAccent(ShaderOverlayStyle.tAsInt(this.k), ShaderOverlayStyle.m);
         if (this.O && this.t instanceof BooleanSetting booleansetting) {
            double d3 = this.N.bAsDouble(booleansetting.getValue() ? 1.0 : 0.0, 150);
            int i1 = TickSchedulerHelper.readableAccent(ShaderOverlayStyle.tAsInt(this.k), ShaderOverlayStyle.M | 0xFF000000);
            int k1 = ColorMath.xAsInt(ShaderOverlayStyle._Z | 0xFF000000, ShaderOverlayStyle.h | 0xFF000000, d0);
            int i2 = ColorMath.xAsInt(k1, i1, d3);
            int j2 = ShaderOverlayStyle.hAsBoolean() ? this.F / 2 : 7;
            if (d3 > 0.01) {
               GuiDrawing.HAsVoid(arg1, this.k, this.x, this.V, this.F, j2, 5.0F, ColorMath.XAsInt(i1, 0.22 * d3));
            }

            GuiDrawing.CAsVoid(arg1, this.k, this.x, this.V, this.F, j2, i2);
            GuiDrawing.wAsVoid(arg1, this.k, this.x, this.V, this.F, j2, ColorMath.xAsInt(ShaderOverlayStyle.A, i1, d3));
            if (this.y && this.Q) {
               GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, j2);
            }

            this.ZAsVoid(arg1, this.V - 16, this.k + 8, this.x + (this.F - 9) / 2, TickSchedulerHelper.controlInk(i2), i);
         } else {
            if (d0 > 0.001 && ShaderOverlayStyle.hAsBoolean()) {
               GuiDrawing.CAsVoid(arg1, this.k, this.x, this.V, this.F, ShaderOverlayStyle.T + 1, ColorMath.XAsInt(ShaderOverlayStyle.u, 0.028 * d0));
            }

            this.ZAsVoid(
               arg1,
               this.t instanceof BooleanSetting ? this.V - 42 : (this.eAsBoolean() ? this.V - this.TAsInt() - 16 : this.V / 2 - 12),
               this.k + 4,
               this.x + 7,
               ShaderOverlayStyle.u,
               i
            );
            int l = this.y && this.Q ? 1 : 0;
            if (this.t instanceof BooleanSetting booleansetting1) {
               if (l != 0) {
                  GuiDrawing.dAsVoid(arg1, this.k + this.V - 28, this.x + 6, 24, 13, 6);
               }

               GuiDrawing.uAsVoid(arg1, this.k + this.V - 28, this.x + 6, this.N.bAsDouble(booleansetting1.getValue() ? 1.0 : 0.0, 180));
            } else if (this.t instanceof NumberSetting numbersetting) {
               GuiDrawing.TAsVoid(arg1, this.wAsInt(), this.x + 3, this.TAsInt(), 20, !this.E && l == 0 ? d0 * 0.3 : 1.0);
               String s = TextDrawing.HAsString(this.E ? this.s + "_" : this.MAsString(), this.TAsInt() - 10);
               TextDrawing.UAsVoid(arg1, s, this.wAsInt() + this.TAsInt() - 6 - TextDrawing.UAsInt(s), this.x + 7, this.E ? ShaderOverlayStyle.u : ColorMath.xAsInt(ShaderOverlayStyle.e, ShaderOverlayStyle.u, d0));
               if (this.p) {
                  this.b.aAsVoid(numbersetting.getNormalizedValue());
               }

               double d1 = this.b.bAsDouble(numbersetting.getNormalizedValue(), 160);
               NumberSetting numbersetting1 = this.qAsNumberSetting();
               if (ShaderOverlayStyle.hAsBoolean()) {
                  double d4 = -1.0;
                  if (numbersetting1 != null) {
                     if (this.p) {
                        this.D.aAsVoid(numbersetting1.getNormalizedValue());
                     }

                     d4 = this.D.bAsDouble(numbersetting1.getNormalizedValue(), 160);
                  }

                  this.NAsVoid(arg1, d1, d4, Math.max(d0, this.p ? 1.0 : 0.0), i);
                  return;
               }

               GuiDrawing.CAsVoid(arg1, this.zAsInt(), this.JAsInt() + 1, this.QAsInt(), 2, 1, ShaderOverlayStyle.A);
               if (numbersetting1 == null) {
                  GuiDrawing.CAsVoid(arg1, this.zAsInt(), this.JAsInt() + 1, (int)(this.QAsInt() * d1), 2, 1, i);
                  bAsVoid(arg1, this.zAsInt() + (int)(this.QAsInt() * d1), this.JAsInt() + 2, d0);
               } else {
                  if (this.p) {
                     this.D.aAsVoid(numbersetting1.getNormalizedValue());
                  }

                  double d2 = this.D.bAsDouble(numbersetting1.getNormalizedValue(), 160);
                  int j = (int)(this.QAsInt() * d1);
                  int k = (int)(this.QAsInt() * d2);
                  GuiDrawing.CAsVoid(arg1, this.zAsInt() + j, this.JAsInt() + 1, Math.max(0, k - j), 2, 1, i);
                  bAsVoid(arg1, this.zAsInt() + j, this.JAsInt() + 2, d0);
                  bAsVoid(arg1, this.zAsInt() + k, this.JAsInt() + 2, d0);
               }
            } else {
               int j1 = this.VAsInt();
               int l1 = this.xAsInt();
               GuiDrawing.TAsVoid(arg1, j1, this.x + 2, l1, 20, !this.z && !this.w && l == 0 ? d0 * 0.3 : 1.0);
               if (this.t instanceof TextSetting) {
                  this.g.bounds(j1, this.x + 2, l1);
                  this.g.F = 20;
                  if (!this.r) {
                     this.g.W = this.MAsString();
                  }

                  this.g.render(arg1, arg2, arg3);
               } else if (this.t instanceof ColorSetting colorsetting) {
                  TextDrawing.UAsVoid(arg1, TextDrawing.HAsString(String.format("#%08X", colorsetting.getValue()), l1 - 28), j1 + 6, this.x + 6, ShaderOverlayStyle.e);
                  GuiDrawing.CAsVoid(arg1, this.k + this.V - 23, this.x + 6, 14, 12, 3, colorsetting.getValue());
                  RoundedShapePipeline.SAsVoid(arg1, this.k + this.V - 23, this.x + 6, 14.0F, 12.0F, 3.0F, ColorMath.pAsInt(ShaderOverlayStyle.I, 2.0), ColorMath.pAsInt(ShaderOverlayStyle.a, 2.5));
               } else {
                  int k2 = this.t instanceof ModeSetting modesetting ? VAsInt(arg1, modesetting, modesetting.getValue(), j1 + 6, this.x + 4) : 0;
                  int l2 = this.t instanceof KeybindSetting keybindsetting && keybindsetting.getValue() < 0 ? 1 : 0;
                  TextDrawing.UAsVoid(
                     arg1,
                     TextDrawing.HAsString(this.w ? "Press key…" : this.MAsString(), l1 - 22 - k2),
                     j1 + 6 + k2,
                     this.x + 6,
                     this.w ? i : (l2 != 0 ? ShaderOverlayStyle.e : ShaderOverlayStyle.u)
                  );
                  if (this.t instanceof ModeSetting) {
                     GuiIcons.aAsVoid(arg1, this.z ? GuiIcons.S : GuiIcons.C, this.k + this.V - 20, this.x + 5, 14, ShaderOverlayStyle.e);
                  }
               }
            }
         }
      }
   }

   private void NAsVoid(class_332 arg1, double arg2, double arg4, double arg6, int arg8) {
      String sx = ShaderOverlayStyle.yAsBd_Type_p().slider();
      switch (sx) {
         case "Minimal":
         case "Classic":
            this.KAsVoid(arg1, arg2, arg4, arg6, arg8, ShaderOverlayStyle.yAsBd_Type_p().slider().equals("Classic"));
            return;
         default:
            float f = this.JAsInt() + 2;
            float f1 = this.QAsInt();
            float f2 = this.zAsInt();
            float f3 = 6.0F + (float)arg6;
            float f4 = f3 / 2.0F;
            float f5 = f - f4;
            int i = arg4 >= 0.0 ? 1 : 0;
            RoundedShapePipeline.nAsVoid(arg1, f2, f5, f1, f3, f4, ColorMath.XAsInt(ShaderOverlayStyle.u, 0.1));
            RoundedShapePipeline.SAsVoid(arg1, f2, f5, f1, f3, f4, ColorMath.XAsInt(ShaderOverlayStyle.A, 0.5), ColorMath.XAsInt(ShaderOverlayStyle.A, 0.5));
            float f6 = i != 0 ? (float)(f1 * Math.min(arg2, arg4)) : 0.0F;
            float f7 = (float)(f1 * (i != 0 ? Math.max(arg2, arg4) : arg2));
            float f8 = f2 + Math.max(0.0F, Math.min(f6 - f4, f1 - f3));
            float f9 = f2 + Math.min(f1, Math.max(f7 + f4, f6 + f3));
            float f10 = Math.max(f3, f9 - f8);
            int j = ColorMath.xAsInt(arg8, ShaderOverlayStyle.Q | 0xFF000000, 0.6);
            if (arg6 > 0.01) {
               GuiDrawing.HAsVoid(arg1, f8, f5, f10, f3, f4, 5.0F, ColorMath.XAsInt(arg8, 0.35 * arg6));
            }

            RoundedShapePipeline.gAsVoid(arg1, f8, f5, f10, f3, f4, j, arg8);
            RoundedShapePipeline.tAsVoid(arg1, f8, f5, f10, f3 / 2.0F, f4, 956301311, 16777215);
            float f11 = f3 - 2.5F;
            if (i != 0) {
               NAsVoid(arg1, f8 + f4, f, f11, this.p && this.R == 1 ? 1.0 : 0.0, arg8);
               NAsVoid(arg1, f8 + f10 - f4, f, f11, this.p && this.R == 2 ? 1.0 : 0.0, arg8);
            } else {
               NAsVoid(arg1, f8 + f10 - f4, f, f11, this.p ? 1.0 : 0.0, arg8);
            }
      }
   }

   private void KAsVoid(class_332 arg1, double arg2, double arg4, double arg6, int arg8, boolean arg9) {
      float f = this.JAsInt() + 2;
      float f1 = this.QAsInt();
      float f2 = this.zAsInt();
      float f3 = arg9 ? 4.0F : 2.5F + (float)arg6;
      float f4 = f - f3 / 2.0F;
      int i = arg4 >= 0.0 ? 1 : 0;
      RoundedShapePipeline.nAsVoid(arg1, f2, f4, f1, f3, f3 / 2.0F, ColorMath.XAsInt(ShaderOverlayStyle.u, arg9 ? 0.14 : 0.16));
      float f5 = i != 0 ? (float)(f1 * Math.min(arg2, arg4)) : 0.0F;
      float f6 = (float)(f1 * (i != 0 ? Math.max(arg2, arg4) : arg2));
      float f7 = Math.max(f3, f6 - f5);
      if (arg9) {
         if (arg6 > 0.01) {
            GuiDrawing.HAsVoid(arg1, f2 + f5, f4, f7, f3, f3 / 2.0F, 5.0F, ColorMath.XAsInt(arg8, 0.4 * arg6));
         }

         RoundedShapePipeline.gAsVoid(arg1, f2 + f5, f4, f7, f3, f3 / 2.0F, ColorMath.xAsInt(arg8, ShaderOverlayStyle.Q | 0xFF000000, 0.6), arg8);
      } else {
         RoundedShapePipeline.nAsVoid(arg1, f2 + f5, f4, f7, f3, f3 / 2.0F, arg8);
      }

      float f8 = (arg9 ? 7 : 6) + 2.0F * (float)arg6;
      if (i != 0) {
         GAsVoid(arg1, f2 + f5, f, f8, arg8, arg9);
      }

      GAsVoid(arg1, f2 + f6, f, f8, arg8, arg9);
   }

   private static void GAsVoid(class_332 arg0, float arg1, float arg2, float arg3, int arg4, boolean arg5) {
      float f = arg1 - arg3 / 2.0F;
      float f1 = arg2 - arg3 / 2.0F;
      RoundedShapePipeline.CAsVoid(arg0, f, f1, arg3, arg3, arg3 / 2.0F, 1.5F, 1073741824, 1342177280);
      RoundedShapePipeline.nAsVoid(arg0, f, f1, arg3, arg3, arg3 / 2.0F, arg5 ? -1 : ShaderOverlayStyle.m | 0xFF000000);
      RoundedShapePipeline.cAsVoid(arg0, f, f1, arg3, arg3, arg3 / 2.0F, arg4);
   }

   private static void NAsVoid(class_332 arg0, float arg1, float arg2, float arg3, double arg4, int arg6) {
      float f = arg1 - arg3 / 2.0F;
      float f1 = arg2 - arg3 / 2.0F;
      RoundedShapePipeline.CAsVoid(arg0, f, f1, arg3, arg3, arg3 / 2.0F, 1.5F, 1174405120, 1375731712);
      if (arg4 > 0.01) {
         GuiDrawing.HAsVoid(arg0, f, f1, arg3, arg3, arg3 / 2.0F, 5.0F, ColorMath.XAsInt(arg6, 0.45 * arg4));
      }

      RoundedShapePipeline.nAsVoid(arg0, f, f1, arg3, arg3, arg3 / 2.0F, -1);
   }

   private static void bAsVoid(class_332 arg0, int arg1, int arg2, double arg3) {
      int i = 8 + (int)Math.round(arg3);
      RoundedShapePipeline.nAsVoid(arg0, arg1 - i / 2 - 1, arg2 - i / 2 - 1, i + 2, i + 2, i / 2.0F + 1.0F, 855638016);
      RoundedShapePipeline.nAsVoid(arg0, arg1 - i / 2, arg2 - i / 2, i, i, i / 2.0F, -723722);
   }

   public void oAsVoid(class_332 arg1, int arg2, int arg3) {
      if (this.yAsBoolean()) {
         try (AlphaScope qg = com.larpclient.AlphaScope.nAsQg(this.A.bAsDouble(1.0, 160))) {
            boolean flag = ShaderOverlayStyle.hAsBoolean();
            if (flag) {
               GuiDrawing.PAsVoid(arg1, this.M, this.C, this.L, this.o, ShaderOverlayStyle.p, ShaderOverlayStyle.V, 1.0);
            } else {
               GuiDrawing.bAsVoid(arg1, this.M, this.C, this.L, this.o);
               GuiDrawing.OAsVoid(arg1, this.M, this.C, this.L, this.o, ShaderOverlayStyle.T, ShaderOverlayStyle.V, 1.0);
            }

            arg1.method_44379(this.M, this.C, this.M + this.L, this.C + this.o);

            try {
               if (this.t instanceof ModeSetting modesetting) {
                  if (this.l != null) {
                     this.l.render(arg1, arg2, arg3);
                  }

                  int k1 = this.C + this.SAsInt();
                  int l1 = Math.min(this.Z.size() - this.n, this.KAsInt());
                  if (this.Z.isEmpty() && this.KAsInt() > 0) {
                     TextDrawing.UAsVoid(arg1, "No matching blocks", this.M + 8, k1 + 6, ShaderOverlayStyle.e);
                  }

                  for (int i2 = 0; i2 < l1; i2++) {
                     String s = this.Z.get(i2 + this.n);
                     int j2 = k1 + i2 * 20;
                     boolean flag1 = GuiTextureDrawing.ZAsBoolean(arg2, arg3, this.M, j2, this.L, 20);
                     boolean flag2 = modesetting.pAsBoolean(s);
                     int k2 = flag1 || this.l != null && this.G == i2 + this.n ? 1 : 0;
                     if (flag && flag2) {
                        GuiDrawing.CAsVoid(arg1, this.M + 2, j2 + 1, this.L - 4, 18, ShaderOverlayStyle.T, ShaderOverlayStyle.RAsInt(this.M, k2 != 0 ? 1.3 : 1.0));
                     } else if (k2 != 0 || flag2) {
                        GuiDrawing.CAsVoid(arg1, this.M + 2, j2 + 1, this.L - 4, 18, ShaderOverlayStyle.T, flag ? ColorMath.XAsInt(ShaderOverlayStyle.u, 0.08) : ShaderOverlayStyle.h);
                     }

                     int j1 = VAsInt(arg1, modesetting, s, this.M + 8, j2 + 2);
                     TextDrawing.UAsVoid(
                        arg1,
                        TextDrawing.HAsString(modesetting.getModeLabel(s), this.L - 16 - j1),
                        this.M + 8 + j1,
                        j2 + 6,
                        !flag2 && !flag1 ? ColorMath.xAsInt(ShaderOverlayStyle.e, ShaderOverlayStyle.u, 0.5) : ShaderOverlayStyle.u
                     );
                  }

                  GuiDrawing.aAsVoid(arg1, this.M + this.L - 3, k1, this.KAsInt() * 20, this.Z.size() * 20, this.n * 20);
               } else if (this.t instanceof ColorSetting colorsetting) {
                  float[] afloat = Color.RGBtoHSB(
                     colorsetting.getValue() >> 16 & 0xFF, colorsetting.getValue() >> 8 & 0xFF, colorsetting.getValue() & 0xFF, null
                  );
                  String[] astring = new String[]{"H", "S", "V", "A"};
                  int i = Math.max(1, this.L - 28);

                  for (int j = 0; j < 4; j++) {
                     int k = this.C + 6 + j * 18;
                     TextDrawing.UAsVoid(arg1, astring[j], this.M + 5, k, ShaderOverlayStyle.e);

                     for (int l = 0; l < i; l += 3) {
                        float f = (float)l / i;

                        int i1 = switch (j) {
                           case 0 -> ColorMath.sAsInt(f, 1.0F, 1.0F);
                           case 1 -> ColorMath.sAsInt(afloat[0], f, afloat[2]);
                           case 2 -> ColorMath.sAsInt(afloat[0], afloat[1], f);
                           default -> ColorMath.xAsInt(ShaderOverlayStyle.d, colorsetting.getValue() | 0xFF000000, f);
                        };
                        GuiTextureDrawing.CAsVoid(arg1, this.M + 20 + l, k, Math.min(3, i - l), 10, i1);
                     }

                     float f1 = j < 3 ? afloat[j] : (colorsetting.getValue() >>> 24) / 255.0F;
                     GuiTextureDrawing.pAsVoid(arg1, this.M + 19 + (int)(f1 * i), k - 1, 3, 12, ShaderOverlayStyle.u);
                  }
               }
            } finally {
               arg1.method_44380();
            }

            if (!flag) {
               RoundedShapePipeline.SAsVoid(arg1, this.M, this.C, this.L, this.o, ShaderOverlayStyle.T, ColorMath.pAsInt(ShaderOverlayStyle.I, 1.5), ColorMath.pAsInt(ShaderOverlayStyle.a, 1.5));
            }
         }
      }
   }

   private static int VAsInt(class_332 arg0, ModeSetting arg1, String arg2, int arg3, int arg4) {
      int i = arg1.drawModeIcon(arg0, arg2, arg3, arg4);
      if (i > 0) {
         return i;
      } else {
         class_1799 class_1799 = arg1.getModeIcon(arg2);
         if (class_1799.method_7960()) {
            return 0;
         } else {
            arg0.method_51427(class_1799, arg3, arg4);
            return 18;
         }
      }
   }

   public boolean oAsBoolean(double arg1, double arg3, int arg5) {
      if (!this.uAsBoolean(arg1, arg3)) {
         return false;
      } else if (arg5 != 0) {
         return true;
      } else {
         if (this.t instanceof ModeSetting modesetting) {
            if (this.l != null && arg3 < this.C + this.SAsInt()) {
               this.l.click(arg1, arg3, arg5);
               return true;
            }

            int i = (int)(arg3 - this.C - this.SAsInt()) / 20;
            if (i < 0 || i >= this.KAsInt() || i + this.n >= this.Z.size()) {
               return true;
            }

            this.TAsVoid(modesetting, this.Z.get(i + this.n));
            this.BAsVoid();
            GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
         } else if (this.t instanceof ColorSetting) {
            this.X = Math.clamp((long)((int)(arg3 - this.C - 6.0) / 18), 0, 3);
            this.p = true;
            this.drag(arg1, arg3);
         }

         return true;
      }
   }

   private void TAsVoid(ModeSetting arg1, String arg2) {
      try {
         arg1.setValue(arg2);
      } catch (IllegalArgumentException illegalargumentexception) {
         FakeSpawner fakespawner = FakeSpawner.kAsFakeSpawner();
         if (fakespawner == null || !fakespawner.RAsList().contains(arg1)) {
            throw illegalargumentexception;
         }

         ChatMessages.RAsVoid(class_2561.method_43470(illegalargumentexception.getMessage()), true);
      }
   }

   public void OAsVoid(double arg1) {
      if (this.t instanceof ModeSetting) {
         this.n -= (int)arg1;
         this.fAsVoid(this.S, this.c);
      }
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      if (!this.contains(arg1, arg3)) {
         return false;
      } else {
         this.y = true;
         if (arg5 == 2 && this.cAsModule() != null && !this.P) {
            this.E = false;
            this.r = false;
            this.w = false;
            this.BAsVoid();
            if (this.g != null) {
               this.g.hAsVoid();
            }

            this.P = true;
            GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
            return true;
         } else if (arg5 == 1) {
            this.E = false;
            this.r = false;
            this.w = false;
            this.P = false;
            if (this.g != null) {
               this.g.hAsVoid();
            }

            if (this.t instanceof ModeSetting modesetting1) {
               this.TAsVoid(modesetting1, modesetting1.getDefaultValue());
            } else {
               this.t.reset();
            }

            if (this.qAsNumberSetting() != null) {
               this.qAsNumberSetting().reset();
            }

            GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
            return true;
         } else if (arg5 != 0) {
            return false;
         } else if (this.P) {
            this.P = false;
            return true;
         } else {
            if (this.t instanceof BooleanSetting booleansetting) {
               booleansetting.toggle();
               GuiSounds.rAsVoid(booleansetting.getValue() ? GuiSounds.Type_o.ON : GuiSounds.Type_o.OFF);
            } else if (this.t instanceof NumberSetting numbersetting) {
               if (this.qAsNumberSetting() != null) {
                  if (arg3 >= this.x + 22) {
                     double d0 = this.xAsDouble(arg1);
                     this.R = Math.abs(d0 - numbersetting.getValue()) > Math.abs(d0 - this.qAsNumberSetting().getValue()) ? 2 : 1;
                     this.p = true;
                     this.drag(arg1, arg3);
                  }
               } else if (this.eAsBoolean() ? !(arg3 < this.x + 24) || !(arg1 >= this.wAsInt() - 4) : !(arg1 >= this.wAsInt() - 4)) {
                  if (this.eAsBoolean() ? arg3 >= this.x + 22 : arg1 >= this.VAsInt() - 4) {
                     this.mAsVoid();
                     this.p = true;
                     this.drag(arg1, arg3);
                  }
               } else {
                  this.s = numbersetting.getEditValueAsString();
                  this.E = true;
                  this.a = true;
               }
            } else if (this.t instanceof ModeSetting modesetting) {
               this.z = !this.z;
               GuiSounds.rAsVoid(this.z ? GuiSounds.Type_o.SETTINGS_OPEN : GuiSounds.Type_o.SETTINGS_CLOSE);
               if (this.l != null) {
                  this.l.W = "";
                  this.l.y = this.z;
               }

               this.Z = modesetting.getVisibleModes();
               this.G = Math.max(0, this.Z.indexOf(modesetting.getValue()));
               this.n = Math.max(0, this.G - 2);
               this.fAsVoid(this.S, this.c);
            } else if (this.t instanceof ColorSetting) {
               this.z = !this.z;
               GuiSounds.rAsVoid(this.z ? GuiSounds.Type_o.SETTINGS_OPEN : GuiSounds.Type_o.SETTINGS_CLOSE);
            } else if (this.t instanceof TextSetting) {
               this.g.bounds(this.VAsInt(), this.x + 2, this.xAsInt());
               this.g.F = 20;
               this.g.W = this.MAsString();
               this.r = true;
               this.g.click(this.VAsInt() + 2, this.x + 4, 0);
               this.g.UAsVoid();
            } else if (this.t instanceof KeybindSetting) {
               this.w = true;
               GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
            }

            return true;
         }
      }
   }

   @Override
   public void drag(double arg1, double arg3) {
      if (this.p) {
         if (this.qAsNumberSetting() != null) {
            if (this.uAsBoolean(this.xAsDouble(arg1))) {
               GuiSounds.rAsVoid(GuiSounds.Type_o.SLIDER);
            }
         } else if (this.t instanceof NumberSetting numbersetting) {
            double d0 = numbersetting.getValue();
            numbersetting.vAsVoid((arg1 - this.zAsInt()) / this.QAsInt());
            if (d0 != numbersetting.getValue()) {
               GuiSounds.rAsVoid(GuiSounds.Type_o.SLIDER);
            }
         }

         if (this.t instanceof ColorSetting colorsetting) {
            double d1 = Math.clamp((arg1 - this.M - 20.0) / Math.max(1, this.L - 28), 0.0, 1.0);
            int i = colorsetting.getValue();
            float[] afloat = Color.RGBtoHSB(i >> 16 & 0xFF, i >> 8 & 0xFF, i & 0xFF, null);
            if (this.X < 3) {
               afloat[this.X] = (float)d1;
            }

            int j = this.X == 3 ? (int)(d1 * 255.0) : i >>> 24;
            colorsetting.setValue(ColorMath.sAsInt(afloat[0], afloat[1], afloat[2]) & 16777215 | j << 24);
            if (i != colorsetting.getValue()) {
               GuiSounds.rAsVoid(GuiSounds.Type_o.SLIDER);
            }
         }
      }
   }

   private double xAsDouble(double arg1) {
      NumberSetting numbersetting = (NumberSetting)this.t;
      return numbersetting.getMin() + Math.clamp((arg1 - this.zAsInt()) / this.QAsInt(), 0.0, 1.0) * (numbersetting.getMax() - numbersetting.getMin());
   }

   private boolean uAsBoolean(double arg1) {
      NumberSetting numbersetting = (NumberSetting)this.t;
      NumberSetting numbersetting1 = this.qAsNumberSetting();
      double d0 = numbersetting.getValue();
      double d1 = numbersetting1.getValue();
      if (this.R == 1) {
         numbersetting.setClampedValue(Math.min(arg1, numbersetting1.getValue()));
      } else {
         numbersetting1.setClampedValue(Math.max(arg1, numbersetting.getValue()));
      }

      return d0 != numbersetting.getValue() || d1 != numbersetting1.getValue();
   }

   private void mAsVoid() {
      if (this.E) {
         try {
            ((NumberSetting)this.t).setFromEditString(this.s);
         } catch (IllegalArgumentException illegalargumentexception) {
         }

         this.E = false;
      }
   }

   private void OAsVoid() {
      if (this.r && this.t instanceof TextSetting textsetting) {
         try {
            textsetting.dAsVoid(this.g.W);
         } catch (IllegalArgumentException illegalargumentexception) {
         }

         this.r = false;
         this.g.hAsVoid();
      }
   }

   @Override
   public void release() {
      this.p = false;
   }

   public void blur() {
      super.hAsVoid();
      this.w = false;
      this.P = false;
      this.BAsVoid();
      this.mAsVoid();
      this.OAsVoid();
   }

   public boolean xAsBoolean() {
      return this.y && (this.E || this.r || this.w || this.P || this.z && this.l != null);
   }

   public boolean captureMouse(int arg1) {
      if (this.y && KeybindNames.RAsBoolean(arg1)) {
         int i = KeybindNames.ZAsInt(arg1);
         if (this.w && this.t instanceof KeybindSetting keybindsetting) {
            keybindsetting.lAsVoid(i);
            this.w = false;
            GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
            return true;
         } else if (this.P) {
            this.P = false;
            this.DAsVoid(i);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean character(int arg1) {
      if (this.y && this.r) {
         return this.g.character(arg1);
      } else if (this.y && this.z && this.l != null) {
         return this.l.character(arg1);
      } else if (this.y && this.E && "0123456789.-+eE".indexOf(arg1) >= 0) {
         if (this.a) {
            this.s = "";
            this.a = false;
         }

         if (this.s.length() < 24) {
            this.s = this.s + (char)arg1;
            GuiSounds.rAsVoid(GuiSounds.Type_o.TYPING);
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean key(int arg1) {
      if (!this.y) {
         return false;
      } else if (this.r) {
         if (arg1 == 256) {
            this.r = false;
            this.g.hAsVoid();
            return true;
         } else if (arg1 != 257 && arg1 != 335) {
            return this.g.key(arg1);
         } else {
            this.OAsVoid();
            return true;
         }
      } else if (this.w && this.t instanceof KeybindSetting keybindsetting) {
         keybindsetting.lAsVoid(arg1 != 256 && arg1 != 261 ? arg1 : -1);
         this.w = false;
         return true;
      } else if (this.P) {
         this.P = false;
         this.DAsVoid(arg1 != 256 && arg1 != 261 ? arg1 : -1);
         return true;
      } else if (this.E) {
         if (arg1 == 256) {
            this.E = false;
         } else if (arg1 == 257) {
            this.mAsVoid();
         } else if (arg1 == 259) {
            this.s = !this.a && !this.s.isEmpty() ? this.s.substring(0, this.s.length() - 1) : "";
            this.a = false;
         }

         return true;
      } else if (this.z && arg1 == 256) {
         this.BAsVoid();
         return true;
      } else if (this.z && this.l != null && this.t instanceof ModeSetting modesetting) {
         if (arg1 == 264 || arg1 == 265) {
            this.G = Math.clamp((long)(this.G + (arg1 == 264 ? 1 : -1)), 0, Math.max(0, this.Z.size() - 1));
            if (this.G < this.n) {
               this.n = this.G;
            } else if (this.G >= this.n + Math.max(1, this.KAsInt())) {
               this.n = this.G - Math.max(1, this.KAsInt()) + 1;
            }

            this.fAsVoid(this.S, this.c);
            return true;
         } else if (arg1 != 257 && arg1 != 335) {
            return this.l.key(arg1);
         } else {
            if (!this.Z.isEmpty()) {
               this.TAsVoid(modesetting, this.Z.get(this.G));
               this.BAsVoid();
               GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
            }

            return true;
         }
      } else if (this.t instanceof ModeSetting modesetting1 && this.z && (arg1 == 264 || arg1 == 265)) {
         List list = modesetting1.getVisibleModes();
         int i = Math.clamp((long)(list.indexOf(modesetting1.getValue()) + (arg1 == 264 ? 1 : -1)), 0, list.size() - 1);
         this.TAsVoid(modesetting1, (String)list.get(i));
         this.n = Math.max(0, i - 2);
         this.fAsVoid(this.S, this.c);
         return true;
      } else if (this.t instanceof NumberSetting numbersetting && this.qAsNumberSetting() != null && (arg1 == 262 || arg1 == 263)) {
         double d1 = this.R == 1 ? numbersetting.getValue() : this.qAsNumberSetting().getValue();
         if (this.uAsBoolean(d1 + (arg1 == 262 ? 1 : -1) * numbersetting.getStep())) {
            GuiSounds.rAsVoid(GuiSounds.Type_o.SLIDER);
         }

         return true;
      } else if (!(this.t instanceof NumberSetting numbersetting1 && (arg1 == 262 || arg1 == 263))) {
         return arg1 != 257 && arg1 != 32 ? false : this.click(this.O ? this.k + this.V / 2.0 : this.k + 2, this.x + 2, 0);
      } else {
         double d0 = numbersetting1.getValue();
         numbersetting1.setClampedValue(d0 + (arg1 == 262 ? 1 : -1) * numbersetting1.getStep());
         if (d0 != numbersetting1.getValue()) {
            GuiSounds.rAsVoid(GuiSounds.Type_o.SLIDER);
         }

         return true;
      }
   }
}

package com.larpclient;

import net.minecraft.class_11908;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class MenuAtmospherePanel extends WorkspacePanel {
   private final SoundHelper D;
   private final SmoothValue q;
   private final SmoothValue[] u = new SmoothValue[]{new SmoothValue(0.0), new SmoothValue(0.0), new SmoothValue(0.0)};
   private final double[] M = new double[3];
   private String Y = "";
   private long x;
   private long v;
   private HudThemeHelper o;
   private HudThemeHelper C;
   private HudThemeHelper O;
   private WindowSizeHelper B;
   private final HudThemeHelper[] A = new HudThemeHelper[3];

   public MenuAtmospherePanel(class_437 arg1) {
      super("Menu atmosphere", arg1);
      this.D = new SoundHelper(LarpClient.CAsLarpClient().fAsBo().yAsN7().Jf);
      this.q = new SmoothValue(this.D.VAsB4().ordinal());
   }

   @Override
   public SkyPreset atmosphere() {
      return this.D.VAsB4();
   }

   public void method_25426() {
      this.yAsVoid();
      this.B = WindowSizeHelper.calculate(this.field_22789, this.field_22790);
      this.CAsVoid(this.B.width(), this.B.height());
      this.v = System.nanoTime();

      for (int i = 0; i < this.A.length; i++) {
         int j = i;
         SkyPreset b4 = com.larpclient.SkyPreset.values()[i];
         MenuLayout.Type_c menulayout$type_c = this.B.card(i);
         HudThemeHelper qh = this.A[i] = this.AAsQh(b4.O, () -> this.D.lAsVoid(j), menulayout$type_c.x(), menulayout$type_c.y(), menulayout$type_c.width());
         qh.F = menulayout$type_c.height();
         qh.z = true;
         qh.b = var3xx -> this.WAsVoid(var3xx, j, b4);
      }

      this.o = this.AAsQh("‹", () -> this.D.fAsVoid(-1), this.S + 16, this.B.statusY() - 3, 24);
      this.C = this.AAsQh("›", () -> this.D.fAsVoid(1), this.S + this.r - 40, this.B.statusY() - 3, 24);
      this.o.F = this.C.F = 20;
      this.O = this.LAsQh("", this::hAsVoid, this.B.motion());
      this.LAsQh("Back", this::method_25419, this.B.back());
      this.LAsQh("Apply", this::XAsVoid, this.B.apply());
      this.O.b = var1x -> TextDrawing.uAsVoid(
         var1x,
         TextDrawing.LAsString("Motion: " + (this.MAsBoolean() ? "On" : "Reduced"), this.O.V - 12),
         this.O.k + this.O.V / 2,
         this.O.x + 8,
         ColorMath.pAsInt(ShaderOverlayStyle.u, this.O.c)
      );
   }

   private HudThemeHelper LAsQh(String arg1, Runnable arg2, MenuLayout.Type_c arg3) {
      HudThemeHelper qh = this.AAsQh(arg1, arg2, arg3.x(), arg3.y(), arg3.width());
      qh.z = true;
      return qh;
   }

   private boolean MAsBoolean() {
      return LarpClient.CAsLarpClient().fAsBo().yAsN7().Z;
   }

   private void hAsVoid() {
      ProfileManager profilemanager = LarpClient.CAsLarpClient().fAsBo();
      ClientPreferences clientpreferences = profilemanager.yAsN7();
      clientpreferences.Z = !clientpreferences.Z;
      if (!profilemanager.jAsBoolean()) {
         clientpreferences.Z = !clientpreferences.Z;
         this.Y = "Could not save motion preference.";
      }
   }

   private void WAsVoid(class_332 arg1, int arg2, SkyPreset arg3) {
      HudThemeHelper qh = this.A[arg2];
      double d0 = this.MAsBoolean() ? this.u[arg2].bAsDouble(qh.P ? 1.0 : 0.0, 280) : (qh.P ? 1.0 : 0.0);
      int i = qh.F - 28;
      MenuNebulaRenderer.MAsVoid(arg1, arg3, qh.k + 3, qh.x + 3, qh.V - 6, i, qh.c, false);
      TextDrawing.uAsVoid(arg1, TextDrawing.LAsString(arg3.O, qh.V - 12), qh.k + qh.V / 2, qh.x + qh.F - 17, ColorMath.pAsInt(ShaderOverlayStyle.u, qh.c));
      if (arg3 == this.D.wAsB4() && i >= 24) {
         GuiDrawing.CAsVoid(arg1, qh.k + 7, qh.x + 7, 38, 16, 3, ColorMath.pAsInt(-535485155, qh.c));
         TextDrawing.CAsVoid(arg1, "Saved", qh.k + 12, qh.x + 11, ColorMath.pAsInt(-7873104, qh.c));
      }

      if (d0 > 0.01) {
         int j = Math.max(1, (int)((qh.V - 16) * d0));
         GuiDrawing.CAsVoid(arg1, qh.k + (qh.V - j) / 2, qh.x + qh.F - 3, j, 2, 1, ColorMath.pAsInt(ShaderOverlayStyle.w, d0 * qh.c));
      }
   }

   private void XAsVoid() {
      ProfileManager profilemanager = LarpClient.CAsLarpClient().fAsBo();
      ClientPreferences clientpreferences = profilemanager.yAsN7();
      SkyPreset b4 = clientpreferences.Jf;
      boolean flag = clientpreferences.N;
      clientpreferences.Jf = this.D.tAsB4();
      clientpreferences.N = false;
      if (!profilemanager.jAsBoolean()) {
         clientpreferences.Jf = b4;
         clientpreferences.N = flag;
         this.Y = "Could not save background.";
      } else {
         ClientLog.GAsVoid("Menu", "Applied atmosphere {}", clientpreferences.Jf.O);
         this.method_25419();
      }
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      this.fAsVoid(arg1);
      arg3 = this.qAsInt(arg3);

      try {
         boolean flag = this.MAsBoolean();
         double d0 = (System.nanoTime() - this.v) / 1000000.0;
         double d1 = this.ZAsDouble();
         TextDrawing.uAsVoid(arg1, "Menu atmosphere", this.field_22789 / 2, this.L + 16, ColorMath.pAsInt(ShaderOverlayStyle.u, d1));
         if (this.R >= 220) {
            TextDrawing.uAsVoid(arg1, "Preview a scene, then apply it.", this.field_22789 / 2, this.L + 35, ColorMath.pAsInt(ShaderOverlayStyle.e, d1));
         }

         for (int i = 0; i < this.A.length; i++) {
            HudThemeHelper qh = this.A[i];
            this.M[i] = MenuPopupLayout.ZAsDouble(d0, 60 + i * 65, 380.0, flag);
            qh.P = i == this.D.VAsB4().ordinal();
            qh.e = (1.0 - this.M[i]) * 7.0;
            qh.B = !this.LAsBoolean() && this.M[i] > 0.85;
         }

         this.o.B = !this.LAsBoolean() && this.D.VAsB4().ordinal() > 0;
         this.C.B = !this.LAsBoolean() && this.D.VAsB4().ordinal() < 2;
         String s = this.Y.isEmpty() ? "Saved: " + this.D.wAsB4().O : this.Y;
         TextDrawing.uAsVoid(
            arg1, TextDrawing.LAsString(s, this.r - 104), this.field_22789 / 2, this.B.statusY(), ColorMath.pAsInt(this.Y.isEmpty() ? ShaderOverlayStyle.e : -24915, d1)
         );
         double d2 = flag ? this.q.bAsDouble(this.D.VAsB4().ordinal(), 320) : this.D.VAsB4().ordinal();

         for (int j = 0; j < 3; j++) {
            GuiTextureDrawing.RAsVoid(arg1, this.field_22789 / 2 + (j - 1) * 10, this.B.statusY() + 16, 1, ColorMath.pAsInt(ShaderOverlayStyle.W, d1));
         }

         GuiTextureDrawing.RAsVoid(arg1, this.field_22789 / 2 + (int)Math.round((d2 - 1.0) * 10.0), this.B.statusY() + 16, 2, ColorMath.pAsInt(ShaderOverlayStyle.w, d1));
         this.drawControls(arg1, arg2, arg3);
      } finally {
         this.QAsVoid(arg1);
      }
   }

   @Override
   protected void drawControls(class_332 arg1, int arg2, int arg3) {
      for (GuiWidget guiwidget : this.Q) {
         HudThemeHelper qh = (HudThemeHelper)guiwidget;
         double d0 = 1.0;

         for (int i = 0; i < this.A.length; i++) {
            if (qh == this.A[i]) {
               d0 = this.M[i];
            }
         }

         qh.c = this.ZAsDouble() * d0;
         if (this.LAsBoolean()) {
            qh.B = false;
         }

         qh.render(arg1, arg2, arg3);
      }
   }

   @Override
   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      if (!this.LAsBoolean() && !(this.ZAsDouble() <= 0.15)) {
         long i = System.nanoTime();
         if (arg7 != 0.0 && i - this.x >= 150000000L) {
            this.x = i;
            this.D.fAsVoid(arg7 > 0.0 ? -1 : 1);
         }

         return true;
      } else {
         return true;
      }
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      if (this.LAsBoolean() || this.ZAsDouble() <= 0.15) {
         return true;
      } else if (arg1.comp_4795() != 263 && arg1.comp_4795() != 262) {
         return super.method_25404(arg1);
      } else {
         this.D.fAsVoid(arg1.comp_4795() == 263 ? -1 : 1);
         return true;
      }
   }
}

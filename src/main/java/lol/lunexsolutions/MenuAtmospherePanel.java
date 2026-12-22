package lol.lunexsolutions;

import net.minecraft.class_11908;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class MenuAtmospherePanel extends WorkspacePanel {
   private final Dh D;
   private final W2 q;
   private final W2[] u = new W2[]{new W2(0.0), new W2(0.0), new W2(0.0)};
   private final double[] M = new double[3];
   private String Y = "";
   private long x;
   private long v;
   private GuiWidgetQh o;
   private GuiWidgetQh C;
   private GuiWidgetQh O;
   private Wi B;
   private final GuiWidgetQh[] A = new GuiWidgetQh[3];

   public MenuAtmospherePanel(class_437 arg1) {
      super("Menu atmosphere", arg1);
      this.D = new Dh(LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Jf);
      this.q = new W2(this.D.VAsB4().ordinal());
   }

   @Override
   public NEBULA atmosphere() {
      return this.D.VAsB4();
   }

   protected void method_25426() {
      this.yAsVoid();
      this.B = Wi.calculate(this.field_22789, this.field_22790);
      this.EmptyActionMarker(this.B.width(), this.B.height());
      this.v = System.nanoTime();

      for (int i = 0; i < this.A.length; i++) {
         int j = i;
         NEBULA NEBULA = lol.lunexsolutions.NEBULA.values()[i];
         MenuLayout.Type_c menulayout$type_c = this.B.card(i);
         GuiWidgetQh GuiWidgetQh = this.A[i] = this.AAsQh(NEBULA.O, () -> this.D.lAsVoid(j), menulayout$type_c.x(), menulayout$type_c.y(), menulayout$type_c.width());
         GuiWidgetQh.F = menulayout$type_c.height();
         GuiWidgetQh.z = true;
         GuiWidgetQh.b = var3xx -> this.WAsVoid(var3xx, j, NEBULA);
      }

      this.o = this.AAsQh("‹", () -> this.D.fAsVoid(-1), this.S + 16, this.B.statusY() - 3, 24);
      this.C = this.AAsQh("›", () -> this.D.fAsVoid(1), this.S + this.r - 40, this.B.statusY() - 3, 24);
      this.o.F = this.C.F = 20;
      this.O = this.LAsQh("", this::hAsVoid, this.B.motion());
      this.LAsQh("Back", this::method_25419, this.B.back());
      this.LAsQh("Apply", this::XVoidOps, this.B.apply());
      this.O.b = var1x -> TextDrawing.uAsVoid(
         var1x,
         TextDrawing.LAsString("Motion: " + (this.MAsBoolean() ? "On" : "Reduced"), this.O.V - 12),
         this.O.k + this.O.V / 2,
         this.O.x + 8,
         Obf_fb0f88b2.pAsInt(AutoCloseableResource.u, this.O.c)
      );
   }

   private GuiWidgetQh LAsQh(String arg1, Runnable arg2, MenuLayout.Type_c arg3) {
      GuiWidgetQh GuiWidgetQh = this.AAsQh(arg1, arg2, arg3.x(), arg3.y(), arg3.width());
      GuiWidgetQh.z = true;
      return GuiWidgetQh;
   }

   private boolean MAsBoolean() {
      return LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Z;
   }

   private void hAsVoid() {
      ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
      ClientPreferences clientpreferences = profilemanager.yAsN7();
      clientpreferences.Z = !clientpreferences.Z;
      if (!profilemanager.jAsBoolean()) {
         clientpreferences.Z = !clientpreferences.Z;
         this.Y = "Could not save motion preference.";
      }
   }

   private void WAsVoid(class_332 arg1, int arg2, NEBULA arg3) {
      GuiWidgetQh GuiWidgetQh = this.A[arg2];
      double d0 = this.MAsBoolean() ? this.u[arg2].bAsDouble(GuiWidgetQh.P ? 1.0 : 0.0, 280) : (GuiWidgetQh.P ? 1.0 : 0.0);
      int i = GuiWidgetQh.F - 28;
      MenuNebulaRenderer.ChunkRegionHelper(arg1, arg3, GuiWidgetQh.k + 3, GuiWidgetQh.x + 3, GuiWidgetQh.V - 6, i, GuiWidgetQh.c, false);
      TextDrawing.uAsVoid(arg1, TextDrawing.LAsString(arg3.O, GuiWidgetQh.V - 12), GuiWidgetQh.k + GuiWidgetQh.V / 2, GuiWidgetQh.x + GuiWidgetQh.F - 17, Obf_fb0f88b2.pAsInt(AutoCloseableResource.u, GuiWidgetQh.c));
      if (arg3 == this.D.wAsB4() && i >= 24) {
         GuiDrawing.EmptyActionMarker(arg1, GuiWidgetQh.k + 7, GuiWidgetQh.x + 7, 38, 16, 3, Obf_fb0f88b2.pAsInt(-535485155, GuiWidgetQh.c));
         TextDrawing.EmptyActionMarker(arg1, "Saved", GuiWidgetQh.k + 12, GuiWidgetQh.x + 11, Obf_fb0f88b2.pAsInt(-7873104, GuiWidgetQh.c));
      }

      if (d0 > 0.01) {
         int j = Math.max(1, (int)((GuiWidgetQh.V - 16) * d0));
         GuiDrawing.EmptyActionMarker(arg1, GuiWidgetQh.k + (GuiWidgetQh.V - j) / 2, GuiWidgetQh.x + GuiWidgetQh.F - 3, j, 2, 1, Obf_fb0f88b2.pAsInt(AutoCloseableResource.w, d0 * GuiWidgetQh.c));
      }
   }

   private void XVoidOps() {
      ProfileManager profilemanager = LunexSolutions.CAsLunexSolutions().fAsBo();
      ClientPreferences clientpreferences = profilemanager.yAsN7();
      NEBULA NEBULA = clientpreferences.Jf;
      boolean flag = clientpreferences.N;
      clientpreferences.Jf = this.D.tAsB4();
      clientpreferences.N = false;
      if (!profilemanager.jAsBoolean()) {
         clientpreferences.Jf = NEBULA;
         clientpreferences.N = flag;
         this.Y = "Could not save background.";
      } else {
         ClientLog.GenericVoidOps("Menu", "Applied atmosphere {}", clientpreferences.Jf.O);
         this.method_25419();
      }
   }

   public void method_25394(class_332 arg1, int arg2, int arg3, float arg4) {
      this.fAsVoid(arg1);
      arg3 = this.qAsInt(arg3);

      try {
         boolean flag = this.MAsBoolean();
         double d0 = (System.nanoTime() - this.v) / 1000000.0;
         double PDoubleOps = this.ZAsDouble();
         TextDrawing.uAsVoid(arg1, "Menu atmosphere", this.field_22789 / 2, this.L + 16, Obf_fb0f88b2.pAsInt(AutoCloseableResource.u, PDoubleOps));
         if (this.R >= 220) {
            TextDrawing.uAsVoid(arg1, "Preview a scene, then apply it.", this.field_22789 / 2, this.L + 35, Obf_fb0f88b2.pAsInt(AutoCloseableResource.e, PDoubleOps));
         }

         for (int i = 0; i < this.A.length; i++) {
            GuiWidgetQh GuiWidgetQh = this.A[i];
            this.M[i] = AnimationStateTracker.ZAsDouble(d0, 60 + i * 65, 380.0, flag);
            GuiWidgetQh.P = i == this.D.VAsB4().ordinal();
            GuiWidgetQh.e = (1.0 - this.M[i]) * 7.0;
            GuiWidgetQh.B = !this.LAsBoolean() && this.M[i] > 0.85;
         }

         this.o.B = !this.LAsBoolean() && this.D.VAsB4().ordinal() > 0;
         this.C.B = !this.LAsBoolean() && this.D.VAsB4().ordinal() < 2;
         String s = this.Y.isEmpty() ? "Saved: " + this.D.wAsB4().O : this.Y;
         TextDrawing.uAsVoid(
            arg1, TextDrawing.LAsString(s, this.r - 104), this.field_22789 / 2, this.B.statusY(), Obf_fb0f88b2.pAsInt(this.Y.isEmpty() ? AutoCloseableResource.e : -24915, PDoubleOps)
         );
         double d2 = flag ? this.q.bAsDouble(this.D.VAsB4().ordinal(), 320) : this.D.VAsB4().ordinal();

         for (int j = 0; j < 3; j++) {
            GuiTextureDrawing.RAsVoid(arg1, this.field_22789 / 2 + (j - 1) * 10, this.B.statusY() + 16, 1, Obf_fb0f88b2.pAsInt(AutoCloseableResource.W, PDoubleOps));
         }

         GuiTextureDrawing.RAsVoid(arg1, this.field_22789 / 2 + (int)Math.round((d2 - 1.0) * 10.0), this.B.statusY() + 16, 2, Obf_fb0f88b2.pAsInt(AutoCloseableResource.w, PDoubleOps));
         this.drawControls(arg1, arg2, arg3);
      } finally {
         this.QAsVoid(arg1);
      }
   }

   @Override
   protected void drawControls(class_332 arg1, int arg2, int arg3) {
      for (GuiWidget guiwidget : this.Q) {
         GuiWidgetQh GuiWidgetQh = (GuiWidgetQh)guiwidget;
         double d0 = 1.0;

         for (int i = 0; i < this.A.length; i++) {
            if (GuiWidgetQh == this.A[i]) {
               d0 = this.M[i];
            }
         }

         GuiWidgetQh.c = this.ZAsDouble() * d0;
         if (this.LAsBoolean()) {
            GuiWidgetQh.B = false;
         }

         GuiWidgetQh.render(arg1, arg2, arg3);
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

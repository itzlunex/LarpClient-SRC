package lol.lunexsolutions;

import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_332;
import net.minecraft.class_437;

public abstract class WorkspacePanel extends GuiPanel implements Atmosphere {
   protected final class_437 e;
   protected int S;
   protected int L;
   protected int r;
   protected int R;
   private final W2 J = new W2(0.0);
   private boolean j;
   private boolean F;
   private long K;
   private double g = 1.0;
   private double W;
   private double s = 1.0;

   protected WorkspacePanel(String arg1, class_437 arg2) {
      super(arg1);
      this.e = arg2;
   }

   @Override
   public boolean dimAtmosphere() {
      return true;
   }

   protected GuiWidgetQh AAsQh(String arg1, Runnable arg2, int arg3, int arg4, int arg5) {
      GuiWidgetQh GuiWidgetQh = new GuiWidgetQh(arg1, "", arg2);
      GuiWidgetQh.bounds(arg3, arg4, arg5);
      GuiWidgetQh.F = 24;
      this.Q.add(GuiWidgetQh);
      return GuiWidgetQh;
   }

   protected void EmptyActionMarker(int arg1, int arg2) {
      this.r = Math.min(arg1, this.field_22789 - 24);
      this.R = Math.min(arg2, this.field_22790 - 24);
      this.S = (this.field_22789 - this.r) / 2;
      this.L = (this.field_22790 - this.R) / 2;
   }

   protected void fAsVoid(class_332 arg1) {
      if (!this.j) {
         this.j = true;
         this.J.aAsVoid(0.0);
      }

      double d0 = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Z ? this.J.bAsDouble(1.0, 260) : 1.0;
      if (this.F) {
         d0 = this.s * (1.0 - W2.Type_e.CUBIC_IN.zAsDouble((System.nanoTime() - this.K) / 1.6E8));
      }

      this.g = d0;
      this.W = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Z ? (1.0 - d0) * 12.0 : 0.0;
      arg1.method_51448().pushMatrix();
      arg1.method_51448().translate(0.0F, (float)this.W);
      GuiDrawing.bAsVoid(arg1, this.S, this.L, this.r, this.R);
      GuiDrawing.EmptyActionMarker(arg1, this.S, this.L, this.r, this.R, 7, Obf_fb0f88b2.pAsInt(-451076058, d0));
   }

   protected void drawControls(class_332 arg1, int arg2, int arg3) {
      for (GuiWidget guiwidget : this.Q) {
         if (guiwidget.Y) {
            if (guiwidget instanceof GuiWidgetQh GuiWidgetQh) {
               GuiWidgetQh.c = this.g;
            }

            if (this.F) {
               guiwidget.B = false;
            }

            guiwidget.render(arg1, arg2, arg3);
         }
      }
   }

   public void method_25419() {
      if (!this.F) {
         if (!LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7().Z) {
            this.field_22787.method_1507(this.e);
         } else {
            this.F = true;
            this.s = this.g;
            this.K = System.nanoTime();

            for (GuiWidget guiwidget : this.Q) {
               guiwidget.B = false;
            }
         }
      }
   }

   public void method_25393() {
      if (this.F && System.nanoTime() - this.K >= 160000000L) {
         this.field_22787.method_1507(this.e);
      }
   }

   @Override
   public boolean method_25404(class_11908 arg1) {
      return !this.j || this.g <= 0.15 || this.F || super.method_25404(arg1);
   }

   @Override
   public boolean method_25400(class_11905 arg1) {
      return !this.j || this.g <= 0.15 || this.F || super.method_25400(arg1);
   }

   private class_11909 PAsClick(class_11909 arg1) {
      return new class_11909(arg1.comp_4798(), arg1.comp_4799() - this.W, arg1.comp_4800());
   }

   @Override
   public boolean method_25402(class_11909 arg1, boolean arg2) {
      return !this.j || this.g <= 0.15 || this.F || super.method_25402(this.PAsClick(arg1), arg2);
   }

   @Override
   public boolean method_25403(class_11909 arg1, double arg2, double arg4) {
      return this.F || super.method_25403(this.PAsClick(arg1), arg2, arg4);
   }

   @Override
   public boolean method_25406(class_11909 arg1) {
      return super.method_25406(this.PAsClick(arg1));
   }

   protected int qAsInt(int arg1) {
      return (int)Math.round(arg1 - this.W);
   }

   protected double IAsDouble(double arg1) {
      return arg1 - this.W;
   }

   protected void QAsVoid(class_332 arg1) {
      arg1.method_51448().popMatrix();
   }

   public boolean method_25401(double arg1, double arg3, double arg5, double arg7) {
      return this.F;
   }

   protected boolean LAsBoolean() {
      return this.F;
   }

   protected double ZAsDouble() {
      return this.g;
   }
}

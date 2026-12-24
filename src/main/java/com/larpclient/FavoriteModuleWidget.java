package com.larpclient;

import java.util.function.BooleanSupplier;
import net.minecraft.class_332;

public final class FavoriteModuleWidget extends GuiWidget {
   private final BooleanSupplier L;
   private final Runnable H;
   private final SmoothValue q;
   private final SmoothValue T = new SmoothValue(0.0);
   private final SmoothValue R = new SmoothValue(0.0);
   private long h;
   private ActionButton t;

   public FavoriteModuleWidget(BooleanSupplier arg1, Runnable arg2) {
      this.L = arg1;
      this.H = arg2;
      this.q = new SmoothValue(arg1.getAsBoolean() ? 1.0 : 0.0);
   }

   public void cAsVoid(ActionButton arg1) {
      this.t = arg1;
      this.bounds(arg1.k + arg1.V - 62, arg1.x + (arg1.F - 22) / 2, 22);
      this.F = 22;
      this.Y = arg1.Y;
      this.B = arg1.B;
   }

   public String OAsString() {
      return this.L.getAsBoolean() ? "Remove from favorites" : "Add to favorites";
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      if (this.Y) {
         double d0 = this.q.bAsDouble(this.L.getAsBoolean() ? 1.0 : 0.0, 160);
         double d1 = this.T.bAsDouble(this.contains(arg2, arg3) || this.y && this.Q ? 1.0 : 0.0, 160);
         double d2 = this.R.bAsDouble(System.nanoTime() < this.h ? 1.0 : 0.0, 100);
         TickSchedulerHelper mi = this.t == null ? com.larpclient.TickSchedulerHelper.atAsMi(0.0, 0.0, ShaderOverlayStyle.w) : this.t.IAsMi();
         float f = this.t == null ? 0.0F : this.t.JAsFloat();
         arg1.method_51448().pushMatrix();

         try {
            arg1.method_51448().translate(0.0F, -f);
            if (d1 > 0.001 || d2 > 0.001) {
               GuiDrawing.CAsVoid(arg1, this.k, this.x, this.V, this.F, ShaderOverlayStyle.T, ColorMath.XAsInt(mi.title(), d1 * 0.07 + d2 * 0.07));
            }

            int i = this.k + (this.V - 11) / 2;
            int j = this.x + (this.F - 11) / 2;
            int k = ColorMath.xAsInt(mi.subtitle(), mi.title(), d1 * 0.5);
            GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier("star"), i, j, 11, k);
            if (d0 > 0.001 && TickSchedulerHelper.contrast(ShaderOverlayStyle.w, mi.background()) < 3.0) {
               GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier("star"), i - 1, j - 1, 13, k);
            }

            if (d0 > 0.001) {
               GuiIcons.aAsVoid(arg1, GuiIcons.PAsIdentifier("star-filled"), i, j, 11, ColorMath.pAsInt(ShaderOverlayStyle.w | 0xFF000000, d0));
            }

            if (this.y && this.Q) {
               GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, 4);
            }
         } finally {
            arg1.method_51448().popMatrix();
         }
      }
   }

   public void cAsVoid(class_332 arg1, int arg2, int arg3) {
      String s = TextDrawing.HAsString(this.OAsString(), arg2 - 22);
      int i = TextDrawing.UAsInt(s) + 14;
      int j = Math.clamp((long)(this.k + this.V / 2 - i / 2), 4, Math.max(4, arg2 - i - 4));
      int k = Math.clamp((long)(this.x - 23), 4, Math.max(4, arg3 - 23));
      GuiDrawing.CAsVoid(arg1, j, k, i, 19, 4, ShaderOverlayStyle.m);
      TextDrawing.UAsVoid(arg1, s, j + 7, k + 5, ShaderOverlayStyle.u);
   }

   private void cAsVoid() {
      this.h = System.nanoTime() + 110000000L;
      this.H.run();
      GuiSounds.rAsVoid(GuiSounds.Type_o.CLICK);
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      if (this.contains(arg1, arg3) && arg5 == 0) {
         this.cAsVoid();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean key(int arg1) {
      if (!this.Y || !this.B || !this.y || arg1 != 257 && arg1 != 32) {
         return false;
      } else {
         this.cAsVoid();
         return true;
      }
   }
}

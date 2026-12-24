package com.larpclient;

import com.larpclient.module.ModeSetting;
import net.minecraft.class_332;

public final class RenderQuadHelper extends GuiWidget {
   private final ModeSetting j;

   public RenderQuadHelper(ModeSetting arg1) {
      this.j = arg1;
      this.F = 20;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      int i = Math.max(1, this.V / this.j.getModes().size());

      for (int j = 0; j < this.j.getModes().size(); j++) {
         String s = this.j.getModes().get(j);
         boolean flag = this.j.pAsBoolean(s);
         int k = this.k + j * i;
         int l = Math.max(1, i - 3);
         int i1 = flag ? TickSchedulerHelper.readableAccent(ShaderOverlayStyle.tAsInt(k), ShaderOverlayStyle.M | 0xFF000000) : ShaderOverlayStyle._Z | 0xFF000000;
         int j1 = ShaderOverlayStyle.hAsBoolean() ? 7 : 5;
         if (flag) {
            GuiDrawing.HAsVoid(arg1, k, this.x, l, this.F, j1, 5.0F, ColorMath.XAsInt(i1, 0.22));
         }

         GuiDrawing.CAsVoid(arg1, k, this.x, l, this.F, j1, i1);
         GuiDrawing.wAsVoid(arg1, k, this.x, l, this.F, j1, flag ? i1 : ShaderOverlayStyle.A);
         TextDrawing.NAsVoid(arg1, TextDrawing.zAsString(s, i - 9, TextDrawing.Type_s.HELP), k + 4, this.x + 6, TickSchedulerHelper.controlInk(i1), TextDrawing.Type_s.HELP);
      }

      if (this.y && this.Q) {
         GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, ShaderOverlayStyle.hAsBoolean() ? 7 : 5);
      }
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      if (arg5 == 0 && this.contains(arg1, arg3)) {
         int i = Math.max(1, this.V / this.j.getModes().size());
         this.j.setValue(this.j.getModes().get(Math.clamp((long)((int)(arg1 - this.k) / i), 0, this.j.getModes().size() - 1)));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean key(int arg1) {
      if (arg1 != 263 && arg1 != 262 && arg1 != 32 && arg1 != 257) {
         return false;
      } else {
         int i = this.j.getModes().indexOf(this.j.getValue());
         this.j.setValue(this.j.getModes().get(Math.floorMod(i + (arg1 == 263 ? -1 : 1), this.j.getModes().size())));
         return true;
      }
   }
}

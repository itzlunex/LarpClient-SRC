package com.larpclient;

import com.larpclient.module.Module;
import net.minecraft.class_332;

final class ModuleToggleWidget extends GuiWidget {
   private final String D;
   private final Module w;
   private final SmoothValue b;

   ModuleToggleWidget(String arg1, Module arg2) {
      this.D = arg1;
      this.w = arg2;
      this.F = 26;
      this.b = new SmoothValue(arg2.isEnabled() ? 1.0 : 0.0);
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      String s = this.D.isEmpty() ? (this.w.isEnabled() ? "Enabled" : "Disabled") : this.D;
      double d0 = this.b.bAsDouble(this.w.isEnabled() ? 1.0 : 0.0, 180);
      int i = ColorMath.xAsInt(ShaderOverlayStyle.W, TickSchedulerHelper.readableAccent(ShaderOverlayStyle.tAsInt(this.k), ShaderOverlayStyle.m), d0);
      TextDrawing.Type_s textdrawing$type_s = TextDrawing.Type_s.HELP;
      TextDrawing.NAsVoid(
         arg1,
         TextDrawing.zAsString(s, this.V - 38, textdrawing$type_s),
         this.k + 4,
         this.x + (this.F - textdrawing$type_s.zAsInt()) / 2,
         i,
         textdrawing$type_s
      );
      GuiDrawing.uAsVoid(arg1, this.k + this.V - 28, this.x + (this.F - 13) / 2, d0);
      if (this.y && this.Q) {
         GuiDrawing.dAsVoid(arg1, this.k + this.V - 28, this.x + (this.F - 13) / 2, 24, 13, 6);
      }
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      if (arg5 == 0 && this.contains(arg1, arg3)) {
         this.RAsVoid();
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
         this.RAsVoid();
         return true;
      }
   }

   private void RAsVoid() {
      this.w.toggle();
      GuiSounds.rAsVoid(this.w.isEnabled() ? GuiSounds.Type_o.ON : GuiSounds.Type_o.OFF);
   }
}

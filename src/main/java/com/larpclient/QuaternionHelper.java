package com.larpclient;

import net.minecraft.class_332;

public final class QuaternionHelper extends GuiWidget {
   private final String R;
   private final String z;

   public QuaternionHelper(String arg1, String arg2) {
      this.R = arg1;
      this.z = arg2;
      this.B = false;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      if (ShaderOverlayStyle.hAsBoolean()) {
         GuiDrawing.PAsVoid(arg1, this.k, this.x, this.V, this.F, ShaderOverlayStyle.E, ShaderOverlayStyle.M, 0.6);
      } else {
         GuiDrawing.OAsVoid(arg1, this.k, this.x, this.V, this.F, 6, ShaderOverlayStyle.M, 0.3);
      }

      TextDrawing.NAsVoid(arg1, TextDrawing.zAsString(this.R, this.V - 20, TextDrawing.Type_s.MODULE), this.k + 10, this.x + 8, ShaderOverlayStyle.u, TextDrawing.Type_s.MODULE);
      TextDrawing.NAsVoid(arg1, TextDrawing.zAsString(this.z, this.V - 20, TextDrawing.Type_s.HELP), this.k + 10, this.x + 21, ShaderOverlayStyle.e, TextDrawing.Type_s.HELP);
   }
}

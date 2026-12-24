package lol.lunexsolutions;

import net.minecraft.class_332;

public final class q5 extends GuiWidget {
   private final String R;
   private final String z;

   public q5(String arg1, String arg2) {
      this.R = arg1;
      this.z = arg2;
      this.B = false;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      if (bd.hAsBoolean()) {
         GuiDrawing.PAsVoid(arg1, this.k, this.x, this.V, this.F, bd.E, bd.M, 0.6);
      } else {
         GuiDrawing.OAsVoid(arg1, this.k, this.x, this.V, this.F, 6, bd.M, 0.3);
      }

      TextDrawing.NAsVoid(arg1, TextDrawing.zAsString(this.R, this.V - 20, TextDrawing.Type_s.MODULE), this.k + 10, this.x + 8, bd.u, TextDrawing.Type_s.MODULE);
      TextDrawing.NAsVoid(arg1, TextDrawing.zAsString(this.z, this.V - 20, TextDrawing.Type_s.HELP), this.k + 10, this.x + 21, bd.e, TextDrawing.Type_s.HELP);
   }
}

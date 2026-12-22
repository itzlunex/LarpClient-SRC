package lol.lunexsolutions;

import net.minecraft.class_332;

public final class GuiWidgetQ5 extends GuiWidget {
   private final String R;
   private final String z;

   public GuiWidgetQ5(String arg1, String arg2) {
      this.R = arg1;
      this.z = arg2;
      this.B = false;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      if (AutoCloseableResource.hAsBoolean()) {
         GuiDrawing.PAsVoid(arg1, this.k, this.x, this.V, this.F, AutoCloseableResource.E, AutoCloseableResource.M, 0.6);
      } else {
         GuiDrawing.PlayerActionHandler(arg1, this.k, this.x, this.V, this.F, 6, AutoCloseableResource.M, 0.3);
      }

      TextDrawing.NAsVoid(arg1, TextDrawing.zAsString(this.R, this.V - 20, TextDrawing.Type_s.MODULE), this.k + 10, this.x + 8, AutoCloseableResource.u, TextDrawing.Type_s.MODULE);
      TextDrawing.NAsVoid(arg1, TextDrawing.zAsString(this.z, this.V - 20, TextDrawing.Type_s.HELP), this.k + 10, this.x + 21, AutoCloseableResource.e, TextDrawing.Type_s.HELP);
   }
}

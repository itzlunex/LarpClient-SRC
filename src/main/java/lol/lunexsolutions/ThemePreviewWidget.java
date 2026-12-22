package lol.lunexsolutions;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_332;

public final class ThemePreviewWidget extends GuiWidget {
   private final BooleanSupplier L;
   private final Consumer<Boolean> o;

   public ThemePreviewWidget(BooleanSupplier arg1, Consumer<Boolean> arg2) {
      this.L = arg1;
      this.o = arg2;
      this.F = 52;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      int i = Math.max(1, (this.V - 6) / 2);

      for (int j = 0; j < 2; j++) {
         int k = j == 0 ? 1 : 0;
         int l = this.k + j * (i + 6);
         int i1 = k != 0 ? -131587 : -15724526;
         int j1 = k != 0 ? -1776409 : -14408664;
         GuiDrawing.EmptyActionMarker(arg1, l, this.x, i, 36, 6, i1);
         GuiDrawing.wAsVoid(arg1, l, this.x, i, 36, 6, AutoCloseableResource.A);
         GuiDrawing.EmptyActionMarker(arg1, l + 5, this.x + 4, 8, 28, 2, k != 0 ? -723723 : -15132387);

         for (int k1 = 0; k1 < 3; k1++) {
            GuiDrawing.EmptyActionMarker(arg1, l + 16, this.x + 7 + k1 * 7, Math.max(1, i - 22), 4, 2, j1);
         }

         TextDrawing.NAsVoid(arg1, k != 0 ? "Light" : "Dark", l + 4, this.x + 40, k == (this.L.getAsBoolean() ? 1 : 0) ? AutoCloseableResource.u : AutoCloseableResource.e, TextDrawing.Type_s.HELP);
      }

      if (this.y && this.Q) {
         GuiDrawing.dAsVoid(arg1, this.k, this.x, this.V, this.F, 6);
      }
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      if (arg5 == 0 && this.contains(arg1, arg3)) {
         this.o.accept(arg1 < this.k + this.V / 2.0);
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
         this.o.accept(arg1 == 263 || arg1 != 262 && !this.L.getAsBoolean());
         return true;
      }
   }
}

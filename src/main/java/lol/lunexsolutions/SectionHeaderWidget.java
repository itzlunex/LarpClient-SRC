package lol.lunexsolutions;

import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.class_332;

public final class SectionHeaderWidget extends GuiWidget {
   private final String P;
   private final BooleanSupplier s;
   private final boolean j;

   public SectionHeaderWidget(String arg1) {
      this(arg1, () -> true);
   }

   public SectionHeaderWidget(String arg1, BooleanSupplier arg2) {
      this(arg1, arg2, false);
   }

   public SectionHeaderWidget(String arg1, BooleanSupplier arg2, boolean arg3) {
      this.P = arg1;
      this.s = arg2;
      this.j = arg3;
      this.F = arg3 ? 16 : 22;
      this.B = false;
   }

   public boolean nAsBoolean() {
      return this.s.getAsBoolean();
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      if (this.Y) {
         if (this.j) {
            TextDrawing.NAsVoid(arg1, TextDrawing.zAsString(this.P, this.V, TextDrawing.Type_s.SECTION), this.k, this.x + 3, AutoCloseableResource.u, TextDrawing.Type_s.SECTION);
         } else {
            TextDrawing.Type_s textdrawing$type_s = TextDrawing.Type_s.EYEBROW;
            String s = TextDrawing.zAsString(this.P.toUpperCase(Locale.ROOT), this.V - 8, textdrawing$type_s);
            int i = this.x + this.F - textdrawing$type_s.zAsInt() - 2;
            TextDrawing.NAsVoid(arg1, s, this.k + 4, i, AutoCloseableResource.W, textdrawing$type_s);
            if (AutoCloseableResource.hAsBoolean()) {
               int j = this.k + 4 + TextDrawing.jAsInt(s, textdrawing$type_s) + 6;
               GuiTextureDrawing.oAsVoid(arg1, j, i + textdrawing$type_s.zAsInt() / 2, this.k + this.V - 4 - j, false, AutoCloseableResource.I);
            }
         }
      }
   }
}

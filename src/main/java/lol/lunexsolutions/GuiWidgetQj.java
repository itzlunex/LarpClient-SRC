package lol.lunexsolutions;

import java.util.function.IntConsumer;
import net.minecraft.class_332;

public final class GuiWidgetQj extends GuiWidget {
   private static final int[] f = new int[]{-15198181, -1096636, -429290, -1395960, -14498466, -16337196, -12877066, -5745161, -1292135};
   private final IntConsumer U;
   private int a;

   public GuiWidgetQj(IntConsumer arg1) {
      this.U = arg1;
      this.F = 18;
   }

   @Override
   public void render(class_332 arg1, int arg2, int arg3) {
      int i = Math.max(1, this.V / f.length);
      int j = Math.min(12, i - 1);

      for (int k = 0; k < f.length; k++) {
         int l = this.k + k * i;
         GuiDrawing.EmptyActionMarker(arg1, l, this.x + 2, j, j, 4, f[k]);
         RoundedShapePipeline.TextStyleHelper(arg1, l, this.x + 2, j, j, 4.0F, Obf_fb0f88b2.pAsInt(AutoCloseableResource.I, 1.6), Obf_fb0f88b2.pAsInt(AutoCloseableResource.a, 2.0));
         if (AutoCloseableResource.w == f[k]) {
            RoundedShapePipeline.cAsVoid(arg1, l - 2, this.x, j + 4, j + 4, 6.0F, Obf_fb0f88b2.Obf_fb0f88b2(AutoCloseableResource.u, 0.8));
         }

         if (this.y && this.Q && this.a == k) {
            GuiDrawing.dAsVoid(arg1, l - 2, this.x, j + 4, j + 4, 6);
         }
      }
   }

   @Override
   public boolean click(double arg1, double arg3, int arg5) {
      if (arg5 == 0 && this.contains(arg1, arg3)) {
         this.a = Math.clamp((long)((int)(arg1 - this.k) / Math.max(1, this.V / f.length)), 0, f.length - 1);
         this.U.accept(f[this.a]);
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
         this.a = Math.floorMod(this.a + (arg1 == 263 ? -1 : (arg1 == 262 ? 1 : 0)), f.length);
         this.U.accept(f[this.a]);
         return true;
      }
   }
}

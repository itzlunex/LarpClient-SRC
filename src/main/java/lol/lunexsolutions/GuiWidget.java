package lol.lunexsolutions;

import net.minecraft.class_332;

public abstract class GuiWidget {
   public int k;
   public int x;
   public int V;
   public int F = 24;
   public boolean Y = true;
   public boolean B = true;
   public boolean y;
   public boolean Q;

   public void bounds(int arg1, int arg2, int arg3) {
      this.k = arg1;
      this.x = arg2;
      this.V = arg3;
   }

   public boolean contains(double arg1, double arg3) {
      return this.Y && this.B && GuiTextureDrawing.ZAsBoolean(arg1, arg3, this.k, this.x, this.V, this.F);
   }

   public abstract void render(class_332 arg1, int arg2, int arg3);

   public boolean click(double arg1, double arg3, int arg5) {
      return false;
   }

   public void drag(double arg1, double arg3) {
   }

   public void release() {
   }

   public boolean key(int arg1) {
      return false;
   }

   public boolean character(int arg1) {
      return false;
   }

   public boolean pAsBoolean(int arg1) {
      return false;
   }

   public void hAsVoid() {
      this.y = false;
      this.Q = false;
      this.release();
   }
}

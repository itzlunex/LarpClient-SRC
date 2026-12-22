package lol.lunexsolutions;

public record MenuLayout(int width, int height, int dockX, int dockY, int cell, int columns, int cardY, int cardWidth, int clockY, float clockScale) {
   public static MenuLayout calculate(int arg0, int arg1) {
      int i = arg0 < 280 ? 26 : 30;
      int j = Math.min(7, Math.max(1, (arg0 - 24) / i));
      int k = (7 + j - 1) / j;
      int l = arg1 - 22 - k * i;
      int i1 = Math.min(170, Math.max(76, (arg0 - 32) / 2));
      int j1 = arg0 >= j * i + 2 * i1 + 48 ? 1 : 0;
      int k1 = j1 != 0 ? l : l - 42;
      int l1 = Math.max(24, Math.min((int)(arg1 * 0.35), k1 - 80));
      float f = (float)Math.clamp(Math.min(arg0 / 110.0, arg1 / 68.0), 1.7, 4.0);
      return new MenuLayout(arg0, arg1, (arg0 - j * i) / 2, l, i, j, k1, i1, l1, f);
   }

   public MenuLayout.Type_c dock(int arg1) {
      return new MenuLayout.Type_c(this.dockX + arg1 % this.columns * this.cell, this.dockY + arg1 / this.columns * this.cell, this.cell, this.cell);
   }

   public MenuLayout.Type_c backgroundCard() {
      return new MenuLayout.Type_c(12, this.cardY, this.cardWidth, 34);
   }

   public MenuLayout.Type_c identityCard() {
      return new MenuLayout.Type_c(this.width - 12 - this.cardWidth, this.cardY, this.cardWidth, 34);
   }

   public record Type_c(int x, int y, int width, int height) {
      public boolean intersects(MenuLayout.Type_c arg1) {
         return this.x < arg1.x + arg1.width && this.x + this.width > arg1.x && this.y < arg1.y + arg1.height && this.y + this.height > arg1.y;
      }
   }
}

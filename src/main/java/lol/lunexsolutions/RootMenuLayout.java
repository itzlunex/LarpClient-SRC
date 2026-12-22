package lol.lunexsolutions;

public record RootMenuLayout(int width, int height, int rowHeight, int menuWidth, int menuY, int logoSize, int wordmarkWidth) {
   public static final int WORDMARK_WIDTH = 57;

   public static RootMenuLayout calculate(int arg0, int arg1) {
      return calculate(arg0, arg1, 57);
   }

   public static RootMenuLayout calculate(int arg0, int arg1, int arg2) {
      int i = arg1 < 220 ? 20 : (arg1 < 300 ? 22 : 28);
      int j = arg1 < 220 ? 16 : (arg1 < 300 ? 22 : (arg1 < 360 ? 30 : 38));
      int k = utilityHeight(arg1);
      int l = gap(arg1);
      int i1 = groupGap(arg1);
      int j1 = j + brandGap(arg1);
      int k1 = j1 + i * 2 + l + i1 + k * 2 + l + quitGap(arg1) + quitHeight(arg1);
      int l1 = Math.max(34, (arg1 - k1) / 2 - 4);
      return new RootMenuLayout(arg0, arg1, i, Math.min(208, arg0 - 40), l1 + j1, j, Math.max(1, arg2));
   }

   private static int gap(int arg0) {
      return arg0 < 220 ? 2 : 4;
   }

   private static int groupGap(int arg0) {
      return arg0 < 220 ? 5 : (arg0 < 300 ? 8 : 12);
   }

   private static int utilityHeight(int arg0) {
      return arg0 < 220 ? 20 : (arg0 < 300 ? 22 : 28);
   }

   private static int quitGap(int arg0) {
      return arg0 < 220 ? 4 : (arg0 < 300 ? 8 : 12);
   }

   private static int quitHeight(int arg0) {
      return arg0 < 220 ? 14 : 18;
   }

   private static int brandGap(int arg0) {
      return arg0 < 220 ? 8 : (arg0 < 300 ? 12 : 24);
   }

   public float brandScale() {
      return this.height < 220 ? 1.0F : (this.height < 300 ? 1.25F : 1.75F);
   }

   public int lockupGap() {
      return Math.round(this.logoSize * 0.26F);
   }

   public MenuLayout.Type_c navigation(int arg1) {
      int i = (this.width - this.menuWidth) / 2;
      int j = this.menuY + this.rowHeight * 2 + gap(this.height) + groupGap(this.height);

      return switch (arg1) {
         case 0, 1 -> new MenuLayout.Type_c(i, this.menuY + arg1 * (this.rowHeight + gap(this.height)), this.menuWidth, this.rowHeight);
         case 2, 3 -> new MenuLayout.Type_c(i, j + (arg1 - 2) * (utilityHeight(this.height) + gap(this.height)), this.menuWidth, utilityHeight(this.height));
         case 4 -> new MenuLayout.Type_c(
            this.width / 2 - 50, j + utilityHeight(this.height) * 2 + gap(this.height) + quitGap(this.height), 100, quitHeight(this.height)
         );
         default -> throw new IllegalArgumentException("Unknown root menu action");
      };
   }

   public MenuLayout.Type_c logo() {
      int i = (int)Math.ceil(this.wordmarkWidth * this.brandScale());
      return new MenuLayout.Type_c(
         (this.width - this.logoSize - this.lockupGap() - i) / 2, this.menuY - brandGap(this.height) - this.logoSize, this.logoSize, this.logoSize
      );
   }

   public MenuLayout.Type_c title() {
      MenuLayout.Type_c menulayout$type_c = this.logo();
      int i = (int)Math.ceil(this.wordmarkWidth * this.brandScale());
      int j = (int)Math.ceil(9.0F * this.brandScale());
      return new MenuLayout.Type_c(menulayout$type_c.x() + this.logoSize + this.lockupGap(), menulayout$type_c.y() + (this.logoSize - j) / 2, i, j);
   }

   public MenuLayout.Type_c account() {
      return new MenuLayout.Type_c(12, 10, Math.min(140, (this.width - 32) / 2), 22);
   }
}

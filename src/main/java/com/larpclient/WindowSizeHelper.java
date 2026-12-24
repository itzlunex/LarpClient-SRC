package com.larpclient;

public record WindowSizeHelper(int left, int top, int width, int height, int cardY, int cardWidth, int cardHeight, int statusY, int footerY) {
   public static WindowSizeHelper calculate(int arg0, int arg1) {
      int i = Math.min(560, arg0 - 24);
      int j = Math.min(292, arg1 - 24);
      int k = (arg0 - i) / 2;
      int l = (arg1 - j) / 2;
      int i1 = l + (j >= 220 ? 64 : 44);
      int j1 = l + j - 36;
      int k1 = j1 - 28;
      int l1 = (i - 48) / 3;
      return new WindowSizeHelper(k, l, i, j, i1, l1, k1 - 12 - i1, k1, j1);
   }

   public MenuLayout.Type_c card(int arg1) {
      return new MenuLayout.Type_c(this.left + 16 + arg1 * (this.cardWidth + 8), this.cardY, this.cardWidth, this.cardHeight);
   }

   public MenuLayout.Type_c motion() {
      return new MenuLayout.Type_c(this.left + 16, this.footerY, Math.min(112, this.width - 160), 24);
   }

   public MenuLayout.Type_c back() {
      return new MenuLayout.Type_c(this.left + this.width - 140, this.footerY, 58, 24);
   }

   public MenuLayout.Type_c apply() {
      return new MenuLayout.Type_c(this.left + this.width - 74, this.footerY, 58, 24);
   }
}

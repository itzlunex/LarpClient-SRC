package com.larpclient;

public record ProfileGridLayout(int columns, int cardWidth, int height) {
   public static final int CARD_HEIGHT = 48;
   public static final int GAP = 8;

   public static ProfileGridLayout calculate(int arg0, int arg1) {
      int i = Math.clamp((long)((arg0 + 8) / 200), 1, 3);
      int j = Math.max(1, (arg0 - 8 * (i - 1)) / i);
      int k = (arg1 + i - 1) / i;
      return new ProfileGridLayout(i, j, Math.max(0, k * 56 - 8));
   }

   public int xAsInt(int arg1) {
      return arg1 % this.columns * (this.cardWidth + 8);
   }

   public int yAsInt(int arg1) {
      return arg1 / this.columns * 56;
   }
}

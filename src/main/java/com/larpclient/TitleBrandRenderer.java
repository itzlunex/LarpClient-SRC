package com.larpclient;

public final class TitleBrandRenderer {
   public static final String I = "LarpClient";
   public static final int z = 512;
   public static final int s = 96;
   public static final int B = 256;
   public static final int a = ("LarpClient".length() + 1) * 96;
   public static final int m = a + 256;

   private TitleBrandRenderer() {
   }

   public static TitleBrandRenderer.Type_t TAsB3_Type_t(int arg0, int arg1) {
      int i = Math.max(12, Math.min(Math.min(104, arg1 / 5), arg0 / 3));
      int j = Math.max(1, Math.min(256, arg0 - 32));
      int k = Math.max(1, j * 96 / 512);
      int l = Math.max(8, i / 6);
      int i1 = (arg1 - i - l - k) / 2;
      int j1 = Math.min(Math.min(arg0, arg1), i * 2);
      MenuLayout.Type_c menulayout$type_c = new MenuLayout.Type_c((arg0 - i) / 2, i1, i, i);
      return new TitleBrandRenderer.Type_t(
         menulayout$type_c, new MenuLayout.Type_c((arg0 - j) / 2, i1 + i + l, j, k), new MenuLayout.Type_c((arg0 - j1) / 2, i1 + (i - j1) / 2, j1, j1)
      );
   }

   public record Type_t(MenuLayout.Type_c logo, MenuLayout.Type_c title, MenuLayout.Type_c glow) {
   }
}

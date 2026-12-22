package lol.lunexsolutions.update;

import lol.lunexsolutions.MenuLayout;
import lol.lunexsolutions.RootMenuLayout;

public final class UpdateLayout {
   private UpdateLayout() {
   }

   public static UpdateLayout.Notice notice(int arg0, int arg1) {
      RootMenuLayout rootmenulayout = RootMenuLayout.calculate(arg0, arg1);
      int i = rootmenulayout.navigation(0).x() - 24;
      if (i >= 180 && arg1 >= 300) {
         int k = Math.min(208, i);
         int l = arg1 - 84;
         return new UpdateLayout.Notice(
            new MenuLayout.Type_c(12, l, k, 72), new MenuLayout.Type_c(20, l + 44, k - 80, 22), new MenuLayout.Type_c(12 + k - 64, l + 44, 56, 22), false
         );
      } else {
         int j = Math.max(1, Math.min(144, (arg0 - 40) / 2));
         MenuLayout.Type_c menulayout$type_c = new MenuLayout.Type_c(arg0 - 12 - j, 10, j, 22);
         return new UpdateLayout.Notice(menulayout$type_c, menulayout$type_c, new MenuLayout.Type_c(0, 0, 0, 0), true);
      }
   }

   public static UpdateLayout.Dialog dialog(int arg0, int arg1) {
      int i = Math.max(1, Math.min(440, arg0 - 24));
      int j = Math.max(1, Math.min(358, arg1 - 16));
      int k = (arg0 - i) / 2;
      int l = (arg1 - j) / 2;
      return new UpdateLayout.Dialog(k, l, i, j, l + 56, l + j - 92, l + j - 82);
   }

   public record Dialog(int x, int y, int width, int height, int textTop, int textBottom, int actionsY) {
      public int textHeight() {
         return Math.max(1, this.textBottom - this.textTop);
      }
   }

   public record Notice(MenuLayout.Type_c surface, MenuLayout.Type_c open, MenuLayout.Type_c later, boolean compact) {
   }
}

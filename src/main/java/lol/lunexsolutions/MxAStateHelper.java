package lol.lunexsolutions;

public final class MxAStateHelper {
   public static MxAStateHelper.Type_a rAsMx_Type_a(int arg0, boolean arg1, int arg2, boolean arg3, boolean arg4, int arg5, boolean arg6) {
      if (arg0 < 0 || !arg1 || arg2 == 40) {
         return null;
      } else if (!arg3) {
         return new MxAStateHelper.Type_a(arg0, 40);
      } else if (arg4 && arg5 >= 1 && arg5 <= 9 && !arg6) {
         int i = arg5 - 1;
         return arg2 == i ? null : new MxAStateHelper.Type_a(arg0, i);
      } else {
         return null;
      }
   }

   public static boolean uAsBoolean(boolean arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) {
      return !arg0 && !arg1 && !arg2 && !arg3 && !arg4 && !arg5 && !arg6;
   }

   private MxAStateHelper() {
   }

   public record Type_a(int menuSlot, int button) {
   }
}

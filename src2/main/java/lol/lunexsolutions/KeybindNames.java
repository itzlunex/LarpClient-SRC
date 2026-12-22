package lol.lunexsolutions;

import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class KeybindNames {
   public static final int G = -1;
   private static final int o = 1;
   private static final int B = 8;

   public static boolean KAsBoolean(int arg0) {
      return arg0 >= 1 && arg0 < 9;
   }

   public static boolean jAsBoolean(int arg0) {
      return arg0 >= 32 && arg0 <= 348;
   }

   public static boolean hAsBoolean(int arg0) {
      return KAsBoolean(arg0) || jAsBoolean(arg0);
   }

   public static int ZAsInt(int arg0) {
      return arg0 >= 0 && arg0 < 8 ? 1 + arg0 : -1;
   }

   public static int hAsInt(int arg0) {
      return KAsBoolean(arg0) ? arg0 - 1 : -1;
   }

   public static boolean RAsBoolean(int arg0) {
      return arg0 >= 2 && arg0 < 8;
   }

   public static boolean sAsBoolean(long arg0, int arg2) {
      return KAsBoolean(arg2) ? GLFW.glfwGetMouseButton(arg0, hAsInt(arg2)) == 1 : jAsBoolean(arg2) && GLFW.glfwGetKey(arg0, arg2) == 1;
   }

   public static String pAsString(int arg0) {
      return switch (hAsInt(arg0)) {
         case 0 -> "Left Mouse";
         case 1 -> "Right Mouse";
         case 2 -> "Middle Mouse";
         default -> "Mouse " + (hAsInt(arg0) + 1);
      };
   }

   public static String eAsString(int arg0) {
      if (KAsBoolean(arg0)) {
         return pAsString(arg0);
      } else {
         return !jAsBoolean(arg0) ? "Unbound" : class_307.field_1668.method_1447(arg0).method_27445().getString();
      }
   }

   private KeybindNames() {
   }
}

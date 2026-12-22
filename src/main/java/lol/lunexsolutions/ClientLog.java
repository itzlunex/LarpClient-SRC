package lol.lunexsolutions;

import java.util.HashSet;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ClientLog {
   private static final Logger z = LoggerFactory.getLogger("lunex");
   private static final Set<String> H = new HashSet<>();

   public static void GenericVoidOps(String arg0, String arg1, Object... arg2) {
      NotificationCategory.RenderKStage(arg0, "Info", null);
      z.info("[lunex/" + arg0 + "] " + arg1, arg2);
   }

   public static void XVoidOps(String arg0, String arg1, Object... arg2) {
      if (Boolean.getBoolean("lunex.debug")) {
         GenericVoidOps(arg0, arg1, arg2);
      } else {
         z.debug("[lunex/" + arg0 + "] " + arg1, arg2);
      }
   }

   public static void oAsVoid(String arg0, String arg1, Object... arg2) {
      NotificationCategory.RenderKStage(arg0, "Warning", null);
      z.warn("[lunex/" + arg0 + "] " + arg1, arg2);
   }

   public static void lAsVoid(String arg0, String arg1, Throwable arg2) {
      NotificationCategory.RenderKStage(arg0, "Error", arg2);
      z.error("[lunex/" + arg0 + "] " + arg1, arg2);
   }

   public static void hAsVoid(String arg0, String arg1, Throwable arg2) {
      if (H.add(arg0 + arg1)) {
         lAsVoid(arg0, arg1, arg2);
      }
   }
}

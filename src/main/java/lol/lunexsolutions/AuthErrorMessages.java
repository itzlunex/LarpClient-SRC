package lol.lunexsolutions;

import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.file.FileSystemException;
import javax.net.ssl.SSLException;

public final class AuthErrorMessages {
   private AuthErrorMessages() {
   }

   public static String oAsString(Exception arg0) {
      if (arg0 instanceof FileSystemException) {
         return "Cannot access local license files; check .config/lunexsolutions permissions and retry";
      } else if (arg0 instanceof UnknownHostException) {
         return "Auth server address not found (DNS)";
      } else if (arg0 instanceof SocketTimeoutException) {
         return "Auth server timed out; retry shortly";
      } else {
         return arg0 instanceof SSLException ? "Secure auth connection failed (TLS)" : "Cannot reach auth server; check connection";
      }
   }

   public static String oAsString(int arg0) {
      return switch (arg0) {
         case 401, 403 -> "Auth server rejected client credentials";
         case 404 -> "Auth endpoint not found; check server setup";
         case 429 -> "Too many auth requests; retry shortly";
         default -> arg0 >= 500 ? "Auth service unavailable (HTTP " + arg0 + ")" : "Auth request rejected (HTTP " + arg0 + ")";
      };
   }
}

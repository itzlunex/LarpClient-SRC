package lol.lunexsolutions;

public final class AuthException extends RuntimeException {
   private final int I;
   private final String b;

   public AuthException(int arg1, String arg2) {
      super(wAsString(arg1, arg2));
      this.I = arg1;
      this.b = arg2;
   }

   public int vAsInt() {
      return this.I;
   }

   public String GAsString() {
      return this.b;
   }

   private static String wAsString(int arg0, String arg1) {
      if (arg1.equals("TIMEOUT")) {
         return "lunex took too long to respond. Try again shortly.";
      } else if (arg1.equals("NETWORK")) {
         return "Could not reach lunex. Check your connection and try again.";
      } else if (arg1.equals("INVALID_RESPONSE")) {
         return "lunex returned an invalid response. No changes were applied.";
      } else {
         return switch (arg0) {
            case 400 -> "This data is not supported by the platform. Its module manifest or profile schema may need updating.";
            case 401 -> "Your lunex session is no longer valid. Re-authenticate from the lunex login screen.";
            case 403 -> "You do not have access to this feature.";
            case 404 -> "No item was found. The share code may be invalid or revoked.";
            case 409 -> arg1.equals("REVISION_CONFLICT")
               ? "This cloud item changed. It has been refreshed; review it before trying again."
               : (
                  arg1.equals("DISCORD_LIMIT")
                     ? "You already have the most configs posted in Discord. Turn one off first, or use Share to just copy the code."
                     : "The operation conflicts with a server limit or the item's current state."
               );
            case 413 -> "The config or report is too large.";
            case 429 -> "Too many requests. Try again shortly.";
            case 503 -> "lunex authentication is temporarily unavailable.";
            case 507 -> "lunex's storage is full. Try again later.";
            default -> "lunex's service could not complete the request.";
         };
      }
   }

   public static AuthException rAsAh() {
      return new AuthException(0, "INVALID_RESPONSE");
   }
}

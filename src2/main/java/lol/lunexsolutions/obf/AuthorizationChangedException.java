package lol.lunexsolutions.obf;

public final class AuthorizationChangedException extends RuntimeException {
   public AuthorizationChangedException() {
      super("Authorization changed before module activation", null, false, false);
   }
}

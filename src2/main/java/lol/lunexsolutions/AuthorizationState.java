package lol.lunexsolutions;

import lol.lunexsolutions.obf.RuntimeAdmission;

public final class AuthorizationState {
   private static volatile AuthorizationClaims.Type_l E;

   private AuthorizationState() {
   }

   static void uAsVoid(AuthorizationClaims.Type_l arg0) {
      if (arg0 == null) {
         RuntimeAdmission.m3();
      }

      E = arg0;
   }

   static AuthorizationClaims.Type_l rAsOc_Type_l() {
      return E;
   }

   public static boolean ZAsBoolean() {
      return true;
   }
}

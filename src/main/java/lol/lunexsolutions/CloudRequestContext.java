package lol.lunexsolutions;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest.Builder;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Locale;

public final class CloudRequestContext {
   private final String h;
   private final String N;
   private final String H;

   public CloudRequestContext(String arg1, String arg2, String arg3) {
      if (arg1 != null
         && arg1.matches("[a-fA-F0-9]{64}")
         && arg2 != null
         && arg2.matches("[A-Za-z0-9_-]{8,128}")
         && arg3 != null
         && arg3.matches("[A-Za-z0-9_]{3,16}")) {
         this.h = arg1;
         this.N = arg2;
         this.H = arg3;
      } else {
         throw new AuthException(401, "UNAUTHENTICATED");
      }
   }

   void gAsVoid(Builder arg1) {
      arg1.header("Authorization", "Bearer " + this.h).header("x-lunex-hwid", this.N).header("x-minecraft-username", this.H);
   }

   void yAsVoid(Builder arg1, String arg2, URI arg3, byte[] arg4) {
      this.gAsVoid(arg1);

      try {
         String s = Long.toString(System.currentTimeMillis() / 1000L);
         String s1 = DeviceIdentityStore.fAsString();
         String s2 = String.join(
            "\n",
            "lunex-api-v1",
            arg2.toUpperCase(Locale.ROOT),
            arg3.getRawPath() + (arg3.getRawQuery() == null ? "" : "?" + arg3.getRawQuery()),
            DeviceIdentityStore.yAsString(this.h),
            this.N,
            this.H.toLowerCase(Locale.ROOT),
            HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(arg4)),
            s,
            s1
         );
         arg1.header("x-lunex-timestamp", s).header("x-lunex-nonce", s1).header("x-lunex-signature", DeviceIdentityStore.FAsW1().zAsString(s2));
      } catch (GeneralSecurityException | IOException ioexception) {
         throw new AuthException(401, "UNAUTHENTICATED");
      }
   }

   public String CAsString() {
      return QAsString(this.h, this.H);
   }

   public static String QAsString(String arg0, String arg1) {
      try {
         return HexFormat.of()
            .formatHex(MessageDigest.getInstance("SHA-256").digest((arg0 + ":" + arg1.toLowerCase(Locale.ROOT)).getBytes(StandardCharsets.UTF_8)));
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new IllegalStateException(nosuchalgorithmexception);
      }
   }

   @Override
   public String toString() {
      return "PlatformAuth[redacted]";
   }
}

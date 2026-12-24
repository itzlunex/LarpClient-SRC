package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lol.lunexsolutions.obf.RuntimeAdmission;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class AuthorizationClaims {
   public static final long b = 600L;

   private AuthorizationClaims() {
   }

   public static AuthorizationClaims.Type_y FAsOc_Type_y(boolean arg0, String arg1, String arg2, String arg3, DeviceIdentityStore arg4, long arg5) throws IOException {
      return wAsOc_Type_y(arg0, arg1, arg2, arg3, arg4, arg5, RuntimeAdmission.m2());
   }

   static AuthorizationClaims.Type_y wAsOc_Type_y(boolean arg0, String arg1, String arg2, String arg3, DeviceIdentityStore arg4, long arg5, String arg7) throws IOException {
      if (!arg7.isEmpty() && !arg7.matches("[a-f0-9]{32}")) {
         throw new IOException("Invalid protected release identifier");
      } else {
         String s = arg0 ? "activate" : "session";
         String s1 = DeviceIdentityStore.fAsString();
         JsonObject jsonobject = AuthHttpExchange.SAsJsonObject(arg0 ? "key" : "token", arg1, arg2, arg3);
         jsonobject.addProperty("protectionVersion", arg7.isEmpty() ? 1 : 2);
         if (!arg7.isEmpty()) {
            jsonobject.addProperty("release", arg7);
         }

         jsonobject.addProperty("challenge", s1);
         jsonobject.addProperty("deviceKey", arg4.WAsString());
         jsonobject.addProperty("timestamp", arg5);
         String s2 = QAsString(s, arg1, arg2, arg3, s1, arg4.WAsString(), arg5, arg7);
         jsonobject.addProperty("deviceSignature", arg4.zAsString(s2));
         return new AuthorizationClaims.Type_y(jsonobject, s1, arg4.ZAsString(), s, arg2, arg3, arg7);
      }
   }

   static String fAsString(String arg0, String arg1, String arg2, String arg3, String arg4, String arg5, long arg6) {
      return QAsString(arg0, arg1, arg2, arg3, arg4, arg5, arg6, "");
   }

   static String QAsString(String arg0, String arg1, String arg2, String arg3, String arg4, String arg5, long arg6, String arg8) {
      String s = String.join(
         "\n",
         arg8.isEmpty() ? "larp-auth-v1" : "larp-auth-v2",
         arg0,
         DeviceIdentityStore.yAsString(arg1),
         arg2,
         arg3.toLowerCase(Locale.ROOT),
         arg4,
         arg5,
         Long.toString(arg6)
      );
      return arg8.isEmpty() ? s : s + "\n" + arg8;
   }

   public static AuthorizationClaims.Type_l KAsOc_Type_l(AuthHttpExchange.Type_h arg0, AuthorizationClaims.Type_y arg1, String arg2, long arg3, long arg5) throws IOException {
      return QAsOc_Type_l(arg0.grant(), arg1, arg2, arg3, arg5, nAsMap());
   }

   static AuthorizationClaims.Type_l QAsOc_Type_l(String arg0, AuthorizationClaims.Type_y arg1, String arg2, long arg3, long arg5, Map<String, PublicKey> arg7) throws IOException {
      try {
         if (arg0.length() > 4096) {
            throw new GeneralSecurityException();
         } else {
            String[] astring = arg0.split("\\.", -1);
            if (astring.length == 3 && astring[0].matches("[A-Za-z0-9_-]{1,32}")) {
               PublicKey publickey = arg7.get(astring[0]);
               if (publickey == null) {
                  throw new GeneralSecurityException();
               } else {
                  Signature signature = Signature.getInstance("Ed25519");
                  signature.initVerify(publickey);
                  signature.update((astring[0] + "." + astring[1]).getBytes(StandardCharsets.UTF_8));
                  if (!signature.verify(DeviceIdentityStore.BAsByteArray(astring[2]))) {
                     throw new GeneralSecurityException();
                  } else {
                     JsonObject jsonobject = JsonParser.parseString(new String(DeviceIdentityStore.BAsByteArray(astring[1]), StandardCharsets.UTF_8))
                        .getAsJsonObject();
                     long i = XAsLong(jsonobject, "iat");
                     long j = XAsLong(jsonobject, "exp");
                     if (i <= arg3 + 30L
                        && i >= arg3 - 60L
                        && j > arg3
                        && j > i
                        && j - i <= 600L
                        && MAsString(jsonobject, "iss").equals("https://lunexsolutions.com")
                        && MAsString(jsonobject, "aud").equals("lunexsolutions")
                        && !MAsString(jsonobject, "sub").isBlank()
                        && MAsString(jsonobject, "operation").equals(arg1.operation())
                        && MAsString(jsonobject, "challenge").equals(arg1.challenge())
                        && MAsString(jsonobject, "device").equals(arg1.device())
                        && MAsString(jsonobject, "hwid").equals(arg1.hwid())
                        && MAsString(jsonobject, "player").equalsIgnoreCase(arg1.player())
                        && arg2.matches("[a-f0-9]{64}")
                        && MAsString(jsonobject, "tokenHash").equals(DeviceIdentityStore.yAsString(arg2))) {
                        if (!arg1.release().isEmpty()
                           && (!MAsString(jsonobject, "release").equals(arg1.release()) || !MAsString(jsonobject, "codeKey").matches("[a-f0-9]{32}"))) {
                           throw new GeneralSecurityException();
                        } else {
                           long k = Math.min(j - arg3, 600L);
                           return new AuthorizationClaims.Type_l(arg1.player(), DeviceIdentityStore.yAsString(arg2), j, arg5 + k * 1000000000L);
                        }
                     } else {
                        throw new GeneralSecurityException();
                     }
                  }
               }
            } else {
               throw new GeneralSecurityException();
            }
         }
      } catch (GeneralSecurityException | RuntimeException runtimeexception) {
         throw new IOException("Invalid signed authorization; update the client or retry activation", runtimeexception);
      }
   }

   private static String MAsString(JsonObject arg0, String arg1) {
      JsonElement jsonelement = arg0.get(arg1);
      if (jsonelement != null && jsonelement.isJsonPrimitive() && jsonelement.getAsJsonPrimitive().isString()) {
         return jsonelement.getAsString();
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static long XAsLong(JsonObject arg0, String arg1) {
      JsonElement jsonelement = arg0.get(arg1);
      if (jsonelement != null
         && jsonelement.isJsonPrimitive()
         && jsonelement.getAsJsonPrimitive().isNumber()
         && jsonelement.getAsString().matches("[0-9]{1,12}")) {
         return jsonelement.getAsLong();
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static Map<String, PublicKey> nAsMap() {
      return AuthorizationClaims.Type_x.V;
   }

   public record Type_l(String player, String tokenHash, long expiresAt, long deadlineNanos) {
      public boolean active(long arg1, long arg3, String arg5) {
         return arg1 < this.expiresAt && arg3 - this.deadlineNanos < 0L && this.player.equalsIgnoreCase(arg5);
      }
   }

   private static final class Type_x {
      static final Map<String, PublicKey> V = EAsMap();

      static Map<String, PublicKey> EAsMap() {
         try {
            Map map;
            try (InputStream inputstream = AuthorizationClaims.class.getResourceAsStream("/assets/lunexsolutions/auth/trust.json")) {
               if (inputstream == null) {
                  throw new IOException("Missing authorization trust keys");
               }

               JsonObject jsonobject = JsonParser.parseString(new String(inputstream.readNBytes(8192), StandardCharsets.UTF_8)).getAsJsonObject();
               HashMap hashmap = new HashMap();
               KeyFactory keyfactory = KeyFactory.getInstance("Ed25519");

               for (Entry entry : jsonobject.entrySet()) {
                  hashmap.put(
                     (String)entry.getKey(),
                     keyfactory.generatePublic(new X509EncodedKeySpec(DeviceIdentityStore.BAsByteArray(((JsonElement)entry.getValue()).getAsString())))
                  );
               }

               map = Map.copyOf(hashmap);
            }

            return map;
         } catch (GeneralSecurityException | RuntimeException | IOException ioexception) {
            throw new IllegalStateException("Authorization trust unavailable", ioexception);
         }
      }
   }

   public record Type_y(JsonObject body, String challenge, String device, String operation, String hwid, String player, String release) {
      public Type_y(JsonObject arg1, String arg2, String arg3, String arg4, String arg5, String arg6) {
         this(arg1, arg2, arg3, arg4, arg5, arg6, "");
      }
   }
}

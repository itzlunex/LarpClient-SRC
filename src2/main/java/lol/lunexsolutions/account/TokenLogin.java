package lol.lunexsolutions.account;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.util.UndashedUuid;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.UUID;

public final class TokenLogin {
   static final URI PROFILE = URI.create("https://api.minecraftservices.com/minecraft/profile");
   static final String KIND = "larpToken";
   public static final int MAX_LENGTH = 8192;

   private TokenLogin() {
   }

   public static String normalize(String arg0) {
      String s = arg0 == null ? "" : arg0.strip();
      if (s.regionMatches(true, 0, "Authorization:", 0, 14)) {
         s = s.substring(14).strip();
      }

      if (s.regionMatches(true, 0, "Bearer ", 0, 7)) {
         s = s.substring(7).strip();
      }

      if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) {
         s = s.substring(1, s.length() - 1).strip();
      }

      if (s.isEmpty()) {
         throw new IllegalArgumentException("Paste a Minecraft access token first.");
      } else if (s.length() >= 32 && s.length() <= 8192 && s.matches("[A-Za-z0-9._~+/=-]+")) {
         return s;
      } else {
         throw new IllegalArgumentException("That does not look like a Minecraft access token.");
      }
   }

   public static Instant expiry(String arg0) {
      String[] astring = arg0.split("\\.", -1);
      if (astring.length != 3) {
         return null;
      } else {
         try {
            JsonObject jsonobject = JsonParser.parseString(new String(Base64.getUrlDecoder().decode(astring[1]), StandardCharsets.UTF_8)).getAsJsonObject();
            return jsonobject.has("exp") && jsonobject.get("exp").isJsonPrimitive() ? Instant.ofEpochSecond(jsonobject.get("exp").getAsLong()) : null;
         } catch (RuntimeException runtimeexception) {
            return null;
         }
      }
   }

   static JsonObject state(String arg0, Instant arg1) {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("accessToken", arg0);
      if (arg1 != null) {
         jsonobject.addProperty("expiresAt", arg1.getEpochSecond());
      }

      JsonObject jsonobject1 = new JsonObject();
      jsonobject1.add("larpToken", jsonobject);
      return jsonobject1;
   }

   public static boolean saved(JsonObject arg0) {
      return arg0.has("larpToken") && arg0.get("larpToken").isJsonObject();
   }

   static String token(JsonObject arg0) {
      return arg0.getAsJsonObject("larpToken").get("accessToken").getAsString();
   }

   public static Instant expiresAt(JsonObject arg0) {
      if (!saved(arg0)) {
         return null;
      } else {
         JsonObject jsonobject = arg0.getAsJsonObject("larpToken");
         return jsonobject.has("expiresAt") ? Instant.ofEpochSecond(jsonobject.get("expiresAt").getAsLong()) : null;
      }
   }

   static TokenLogin.Profile profile(String arg0, Proxy arg1) throws IOException {
      HttpURLConnection httpurlconnection = (HttpURLConnection)PROFILE.toURL().openConnection(arg1);
      httpurlconnection.setConnectTimeout(10000);
      httpurlconnection.setReadTimeout(15000);
      httpurlconnection.setInstanceFollowRedirects(false);
      httpurlconnection.setUseCaches(false);
      httpurlconnection.setRequestProperty("Authorization", "Bearer " + arg0);
      httpurlconnection.setRequestProperty("Accept", "application/json");

      TokenLogin.Profile tokenlogin$profile;
      try {
         int i = httpurlconnection.getResponseCode();
         if (i == 401 || i == 403) {
            throw new AccountVault.Failure("Minecraft rejected this token. It may have expired; get a new one and try again.");
         }

         if (i == 404) {
            throw new AccountVault.Failure("This token's account does not own Minecraft: Java Edition or has no profile yet.");
         }

         if (i == 429) {
            throw new AccountVault.Failure("Minecraft is limiting token checks. Wait a minute and retry.");
         }

         if (i != 200) {
            throw new AccountVault.Failure("Minecraft could not check this token right now (HTTP " + i + "). Retry later.");
         }

         byte[] abyte;
         try (InputStream inputstream = httpurlconnection.getInputStream()) {
            abyte = inputstream.readNBytes(262144);
         }

         JsonObject jsonobject = JsonParser.parseString(new String(abyte, StandardCharsets.UTF_8)).getAsJsonObject();
         UUID uuid = UndashedUuid.fromStringLenient(jsonobject.get("id").getAsString());
         String s = jsonobject.get("name").getAsString();
         if (!s.matches("[A-Za-z0-9_]{1,16}")) {
            throw new AccountVault.Failure("Minecraft returned an unexpected account name for this token.");
         }

         tokenlogin$profile = new TokenLogin.Profile(uuid, s);
      } catch (AccountVault.Failure accountvault$failure) {
         throw accountvault$failure;
      } catch (RuntimeException | IOException ioexception) {
         throw new AccountVault.Failure("Could not reach Minecraft to check the token. Check your connection and retry.");
      } finally {
         httpurlconnection.disconnect();
      }

      return tokenlogin$profile;
   }

   public record Profile(UUID id, String name) {
   }
}

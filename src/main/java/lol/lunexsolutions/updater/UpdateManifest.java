package lol.lunexsolutions.updater;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.VersionParsingException;

public final class UpdateManifest {
   public static final int MAX_DOCUMENT_BYTES = 131072;
   public static final long MAX_ARTIFACT_BYTES = 134217728L;
   private static final long MAX_INTEGER = 9007199254740991L;
   private static final String AUTHORITY_DOMAIN = "lunex update keys v1\n";
   private static final String RELEASE_DOMAIN = "lunex release v1\n";

   private UpdateManifest() {
   }

   public static UpdateManifest.Verified verify(byte[] arg0, byte[] arg1, Identity arg2, Host arg3, Instant arg4, long arg5, long arg7) throws IOException {
      Objects.requireNonNull(arg2);
      Objects.requireNonNull(arg3);
      Objects.requireNonNull(arg4);
      if (arg5 >= 0L && arg7 >= 0L) {
         JsonObject jsonobject = StrictJson.object(arg1);
         StrictJson.fields(jsonobject, "schema", "keys");
         schema(jsonobject);
         Map map = keys(StrictJson.child(jsonobject, "keys"));
         JsonObject jsonobject1 = StrictJson.object(arg0);
         StrictJson.fields(jsonobject1, "authority", "release");
         JsonObject jsonobject2 = signed(StrictJson.child(jsonobject1, "authority"), map, "lunex update keys v1\n");
         StrictJson.fields(jsonobject2, "schema", "type", "version", "issuedAt", "expiresAt", "keys");
         schema(jsonobject2);
         if (!StrictJson.string(jsonobject2, "type", 32).equals("release-keys")) {
            throw StrictJson.fail("Wrong authority type");
         } else {
            long i = StrictJson.number(jsonobject2, "version", 1L, 9007199254740991L);
            if (i < arg5) {
               throw StrictJson.fail("Release authority rollback");
            } else {
               long j = StrictJson.number(jsonobject2, "issuedAt", 1L, 9007199254740991L);
               long k = StrictJson.number(jsonobject2, "expiresAt", 1L, 9007199254740991L);
               time(j, k, arg4.getEpochSecond(), 31622400L);
               Map map1 = keys(StrictJson.child(jsonobject2, "keys"));
               JsonObject jsonobject3 = signed(StrictJson.child(jsonobject1, "release"), map1, "lunex release v1\n");
               UpdateManifest.Release updatemanifest$release = release(jsonobject3);
               time(updatemanifest$release.issuedAt(), updatemanifest$release.expiresAt(), arg4.getEpochSecond(), 2678400L);
               if (updatemanifest$release.issuedAt() < j || updatemanifest$release.expiresAt() > k) {
                  throw StrictJson.fail("Release outside authority validity");
               } else if (!arg2.sameStream(updatemanifest$release.identity())) {
                  throw StrictJson.fail("Update stream mismatch");
               } else if (!updatemanifest$release.supports(arg3)) {
                  throw StrictJson.fail("Unsupported update host");
               } else if (updatemanifest$release.sequence() < arg7) {
                  throw StrictJson.fail("Release sequence rollback");
               } else {
                  return new UpdateManifest.Verified(updatemanifest$release, i);
               }
            }
         }
      } else {
         throw StrictJson.fail("Invalid rollback floor");
      }
   }

   private static UpdateManifest.Release release(JsonObject arg0) throws IOException {
      StrictJson.fields(
         arg0,
         "schema",
         "releaseId",
         "buildId",
         "sequence",
         "product",
         "edition",
         "minecraft",
         "loader",
         "channel",
         "flavor",
         "version",
         "minimumLoader",
         "minimumJava",
         "platforms",
         "artifactId",
         "sha256",
         "size",
         "issuedAt",
         "expiresAt",
         "sourceRevision",
         "title",
         "summary",
         "notes"
      );
      schema(arg0);
      Identity identity = Identity.checked(
         StrictJson.identifier(arg0, "product"),
         StrictJson.identifier(arg0, "edition"),
         StrictJson.identifier(arg0, "minecraft"),
         StrictJson.identifier(arg0, "loader"),
         StrictJson.identifier(arg0, "channel"),
         StrictJson.identifier(arg0, "flavor"),
         StrictJson.string(arg0, "version", 128),
         StrictJson.identifier(arg0, "buildId")
      );
      String s = StrictJson.string(arg0, "minimumLoader", 128);

      try {
         Version.parse(s);
      } catch (VersionParsingException versionparsingexception) {
         throw StrictJson.fail("Invalid minimum loader");
      }

      if (!s.matches("[0-9]+(?:\\.[0-9]+){1,3}(?:[-+][A-Za-z0-9.-]+)?")) {
         throw StrictJson.fail("Invalid minimum loader");
      } else {
         List list = strings(arg0, "platforms", 2, 32, true);
         if (!list.isEmpty()
            && new HashSet(list).size() == list.size()
            && Set.of("any", "linux-x64", "windows-x64").containsAll(list)
            && (!list.contains("any") || list.size() == 1)
            && (!identity.flavor().equals("protected") || !list.contains("any"))) {
            String s1 = StrictJson.string(arg0, "sha256", 64);
            if (!s1.matches("[0-9a-f]{64}")) {
               throw StrictJson.fail("Invalid artifact digest");
            } else {
               return new UpdateManifest.Release(
                  StrictJson.identifier(arg0, "releaseId"),
                  identity.buildId(),
                  StrictJson.number(arg0, "sequence", 1L, 9007199254740991L),
                  identity.product(),
                  identity.edition(),
                  identity.minecraft(),
                  identity.loader(),
                  identity.channel(),
                  identity.flavor(),
                  identity.version(),
                  s,
                  (int)StrictJson.number(arg0, "minimumJava", 21L, 99L),
                  list,
                  StrictJson.identifier(arg0, "artifactId"),
                  s1,
                  StrictJson.number(arg0, "size", 1L, 134217728L),
                  StrictJson.number(arg0, "issuedAt", 1L, 9007199254740991L),
                  StrictJson.number(arg0, "expiresAt", 1L, 9007199254740991L),
                  StrictJson.identifier(arg0, "sourceRevision"),
                  text(arg0, "title", 120, true),
                  text(arg0, "summary", 1000, false),
                  strings(arg0, "notes", 32, 2000, false)
               );
            }
         } else {
            throw StrictJson.fail("Invalid release platforms");
         }
      }
   }

   private static List<String> strings(JsonObject arg0, String arg1, int arg2, int arg3, boolean arg4) throws IOException {
      JsonElement jsonelement = arg0.get(arg1);
      if (jsonelement != null && jsonelement.isJsonArray() && jsonelement.getAsJsonArray().size() <= arg2) {
         ArrayList arraylist = new ArrayList();

         for (JsonElement jsonelement1 : jsonelement.getAsJsonArray()) {
            JsonObject jsonobject = new JsonObject();
            jsonobject.add(arg1, jsonelement1);
            arraylist.add(text(jsonobject, arg1, arg3, arg4));
         }

         return List.copyOf(arraylist);
      } else {
         throw StrictJson.fail("Invalid list: " + arg1);
      }
   }

   private static String text(JsonObject arg0, String arg1, int arg2, boolean arg3) throws IOException {
      String s = StrictJson.string(arg0, arg1, arg2);

      for (int i = 0; i < s.length(); i++) {
         char c0 = s.charAt(i);
         if (c0 < ' ' && (arg3 || c0 != '\n' && c0 != '\t') || c0 == 127 || c0 >= 8234 && c0 <= 8238 || c0 >= 8294 && c0 <= 8297) {
            throw StrictJson.fail("Unsafe display text");
         }
      }

      if (arg3 && s.isBlank()) {
         throw StrictJson.fail("Empty display text");
      } else {
         return s;
      }
   }

   private static void schema(JsonObject arg0) throws IOException {
      StrictJson.number(arg0, "schema", 1L, 1L);
   }

   private static void time(long arg0, long arg2, long arg4, long arg6) throws IOException {
      if (arg0 > arg4 + 300L || arg2 <= arg4 || arg2 <= arg0 || arg2 - arg0 > arg6) {
         throw StrictJson.fail("Invalid metadata validity period");
      }
   }

   private static JsonObject signed(JsonObject arg0, Map<String, PublicKey> arg1, String arg2) throws IOException {
      StrictJson.fields(arg0, "payload", "keyId", "signature");
      String s = StrictJson.identifier(arg0, "keyId");
      PublicKey publickey = arg1.get(s);
      if (publickey == null) {
         throw StrictJson.fail("Untrusted signing key");
      } else {
         byte[] abyte = decode(StrictJson.string(arg0, "payload", 131072), 131072);
         byte[] abyte1 = decode(StrictJson.string(arg0, "signature", 86), 64);
         if (abyte1.length != 64) {
            throw StrictJson.fail("Invalid signature length");
         } else {
            try {
               Signature signature = Signature.getInstance("Ed25519");
               signature.initVerify(publickey);
               signature.update(arg2.getBytes(StandardCharsets.UTF_8));
               signature.update(abyte);
               if (!signature.verify(abyte1)) {
                  throw StrictJson.fail("Invalid update signature");
               }
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new IOException("Unable to verify update signature", generalsecurityexception);
            }

            return StrictJson.object(abyte);
         }
      }
   }

   private static Map<String, PublicKey> keys(JsonObject arg0) throws IOException {
      if (arg0.size() >= 1 && arg0.size() <= 8) {
         LinkedHashMap linkedhashmap = new LinkedHashMap();
         HashSet hashset = new HashSet();

         for (String s : arg0.keySet()) {
            if (!StrictJson.IDENTIFIER.matcher(s).matches()) {
               throw StrictJson.fail("Invalid signing key identifier");
            }

            String s1 = StrictJson.string(arg0, s, 128);
            if (!hashset.add(s1)) {
               throw StrictJson.fail("Repeated signing key");
            }

            byte[] abyte = decode(s1, 64);
            if (abyte.length != 44 || !HexFormat.of().formatHex(Arrays.copyOf(abyte, 12)).equals("302a300506032b6570032100")) {
               throw StrictJson.fail("Invalid Ed25519 key encoding");
            }

            try {
               PublicKey publickey = KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(abyte));
               if (!Arrays.equals(publickey.getEncoded(), abyte)) {
                  throw StrictJson.fail("Noncanonical public key");
               }

               linkedhashmap.put(s, publickey);
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new IOException("Invalid signing key", generalsecurityexception);
            }
         }

         return Map.copyOf(linkedhashmap);
      } else {
         throw StrictJson.fail("Invalid key count");
      }
   }

   private static byte[] decode(String arg0, int arg1) throws IOException {
      if (!arg0.isEmpty() && arg0.matches("[A-Za-z0-9_-]+")) {
         try {
            byte[] abyte = Base64.getUrlDecoder().decode(arg0);
            if (abyte.length <= arg1 && Base64.getUrlEncoder().withoutPadding().encodeToString(abyte).equals(arg0)) {
               return abyte;
            } else {
               throw StrictJson.fail("Noncanonical base64url encoding");
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw StrictJson.fail("Invalid base64url encoding");
         }
      } else {
         throw StrictJson.fail("Invalid base64url encoding");
      }
   }

   public record Release(
      String releaseId,
      String buildId,
      long sequence,
      String product,
      String edition,
      String minecraft,
      String loader,
      String channel,
      String flavor,
      String version,
      String minimumLoader,
      int minimumJava,
      List<String> platforms,
      String artifactId,
      String sha256,
      long size,
      long issuedAt,
      long expiresAt,
      String sourceRevision,
      String title,
      String summary,
      List<String> notes
   ) {
      public Release(
         String releaseId,
         String buildId,
         long sequence,
         String product,
         String edition,
         String minecraft,
         String loader,
         String channel,
         String flavor,
         String version,
         String minimumLoader,
         int minimumJava,
         List<String> platforms,
         String artifactId,
         String sha256,
         long size,
         long issuedAt,
         long expiresAt,
         String sourceRevision,
         String title,
         String summary,
         List<String> notes
      ) {
         platforms = List.copyOf(platforms);
         notes = List.copyOf(notes);
         this.releaseId = releaseId;
         this.buildId = buildId;
         this.sequence = sequence;
         this.product = product;
         this.edition = edition;
         this.minecraft = minecraft;
         this.loader = loader;
         this.channel = channel;
         this.flavor = flavor;
         this.version = version;
         this.minimumLoader = minimumLoader;
         this.minimumJava = minimumJava;
         this.platforms = platforms;
         this.artifactId = artifactId;
         this.sha256 = sha256;
         this.size = size;
         this.issuedAt = issuedAt;
         this.expiresAt = expiresAt;
         this.sourceRevision = sourceRevision;
         this.title = title;
         this.summary = summary;
         this.notes = notes;
      }

      public Identity identity() {
         return new Identity(this.product, this.edition, this.minecraft, this.loader, this.channel, this.flavor, this.version, this.buildId);
      }

      public boolean supports(Host arg1) {
         if (arg1.javaVersion() >= this.minimumJava && (this.platforms.contains("any") || this.platforms.contains(arg1.platform()))) {
            try {
               return Version.parse(arg1.loaderVersion()).compareTo(Version.parse(this.minimumLoader)) >= 0;
            } catch (VersionParsingException versionparsingexception) {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   public record Verified(UpdateManifest.Release release, long authorityVersion) {
   }
}

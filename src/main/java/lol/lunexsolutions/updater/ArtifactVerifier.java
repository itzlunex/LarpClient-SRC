package lol.lunexsolutions.updater;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.Set;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.VersionParsingException;
import net.fabricmc.loader.api.metadata.version.VersionPredicate;

public final class ArtifactVerifier {
   public static final int MAX_ENTRIES = 65535;
   public static final long MAX_EXPANDED_BYTES = 536870912L;
   private static final int MAX_PROPERTIES_BYTES = 16384;
   private static final Set<String> IDENTITY_FIELDS = Set.of("larpVersion", "minecraftVersion", "product", "edition", "loader", "channel", "flavor", "buildId");

   private ArtifactVerifier() {
   }

   public static Identity verify(Path arg0, UpdateManifest.Release arg1, Host arg2) throws IOException {
      Objects.requireNonNull(arg1);
      Objects.requireNonNull(arg2);
      if (!arg1.supports(arg2)) {
         throw StrictJson.fail("Unsupported artifact host");
      } else {
         ArtifactVerifier.Archive artifactverifier$archive = inspect(arg0, arg1);
         if (!artifactverifier$archive.identity.equals(arg1.identity())) {
            throw StrictJson.fail("Embedded release identity mismatch");
         } else {
            dependencies(artifactverifier$archive.metadata, artifactverifier$archive.identity, arg2);
            if (!arg1.flavor().equals("protected")) {
               if (!artifactverifier$archive.nativeHeaders.isEmpty()) {
                  throw StrictJson.fail("Native libraries in plain artifact");
               }
            } else {
               for (String s : arg1.platforms()) {
                  String s1 = nativePath(s);
                  byte[] abyte = artifactverifier$archive.nativeHeaders.get(s1);
                  if (abyte == null || !nativeHeader(s, abyte)) {
                     throw StrictJson.fail("Missing or invalid protected native platform: " + s);
                  }
               }

               if (!artifactverifier$archive.nativeHeaders.containsKey(nativePath(arg2.platform()))) {
                  throw StrictJson.fail("Missing host native library");
               }
            }

            return artifactverifier$archive.identity;
         }
      }
   }

   public static Identity readIdentity(Path arg0) throws IOException {
      return inspect(arg0, null).identity;
   }

   public static boolean containsOwnedMod(Path arg0) throws IOException {
      BasicFileAttributes basicfileattributes = attributes(arg0);
      if (basicfileattributes.size() > 0L && basicfileattributes.size() <= 134217728L) {
         byte[] abyte = new byte[(int)basicfileattributes.size()];

         try (FileChannel filechannel = FileChannel.open(arg0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS)) {
            ByteBuffer bytebuffer = ByteBuffer.wrap(abyte);

            while (bytebuffer.hasRemaining()) {
               if (filechannel.read(bytebuffer) < 0) {
                  throw StrictJson.fail("Mod inventory truncated during read");
               }
            }

            if (filechannel.read(ByteBuffer.allocate(1)) >= 0) {
               throw StrictJson.fail("Mod inventory grew during read");
            }
         }

         BasicFileAttributes basicfileattributes1 = attributes(arg0);
         if (basicfileattributes.size() == basicfileattributes1.size()
            && basicfileattributes.lastModifiedTime().equals(basicfileattributes1.lastModifiedTime())
            && Objects.equals(basicfileattributes.fileKey(), basicfileattributes1.fileKey())) {
            return ModInventory.raw(abyte, 0, new ModInventory.Budget());
         } else {
            throw StrictJson.fail("Mod inventory changed during read");
         }
      } else {
         throw StrictJson.fail("Mod inventory file size limit");
      }
   }

   private static ArtifactVerifier.Archive inspect(Path arg0, UpdateManifest.Release arg1) throws IOException {
      BasicFileAttributes basicfileattributes = attributes(arg0);
      if (basicfileattributes.size() > 0L && basicfileattributes.size() <= 134217728L && (arg1 == null || basicfileattributes.size() == arg1.size())) {
         LinkedHashMap linkedhashmap = new LinkedHashMap();
         long i = 0L;

         try (ZipFile zipfile = new ZipFile(arg0.toFile(), StandardCharsets.UTF_8)) {
            Enumeration enumeration = zipfile.entries();

            while (enumeration.hasMoreElements()) {
               ZipEntry zipentry = (ZipEntry)enumeration.nextElement();
               validName(zipentry.getName());
               if (linkedhashmap.size() < 65535
                  && zipentry.getSize() >= 0L
                  && zipentry.getSize() <= 134217728L
                  && zipentry.getCompressedSize() >= 0L
                  && zipentry.getCompressedSize() <= basicfileattributes.size()
                  && zipentry.getCrc() >= 0L
                  && (zipentry.getMethod() == 0 || zipentry.getMethod() == 8)) {
                  i += zipentry.getSize();
                  if (i <= 536870912L && (!zipentry.isDirectory() || zipentry.getSize() == 0L)) {
                     if (linkedhashmap.putIfAbsent(
                           zipentry.getName(), new ArtifactVerifier.Central(zipentry.getSize(), zipentry.getCrc(), zipentry.getMethod())
                        )
                        != null) {
                        throw StrictJson.fail("Duplicate archive entry");
                     }
                     continue;
                  }

                  throw StrictJson.fail("Declared expanded archive limit");
               }

               throw StrictJson.fail("Archive entry limit or unsupported method");
            }
         }

         byte[] abyte1 = null;
         byte[] abyte2 = null;
         HashMap hashmap = new HashMap();
         LinkedHashMap arg9 = new LinkedHashMap();
         ModInventory.Budget modinventory$budget = new ModInventory.Budget();
         modinventory$budget.entries = linkedhashmap.size();
         modinventory$budget.archives = 1;

         try (FileChannel filechannel = FileChannel.open(arg0, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS)) {
            MessageDigest messagedigest;
            try {
               messagedigest = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
               throw new IOException(nosuchalgorithmexception);
            }

            final long[] along = new long[]{0L};
            FilterInputStream filterinputstream = new FilterInputStream(Channels.newInputStream(filechannel)) {
               @Override
               public int read() throws IOException {
                  int j1 = this.in.read();
                  if (j1 >= 0) {
                     this.add(1);
                  }

                  return j1;
               }

               @Override
               public int read(byte[] arg1, int var2x, int var3x) throws IOException {
                  int j1 = this.in.read(arg1, var2x, var3x);
                  if (j1 > 0) {
                     this.add(j1);
                  }

                  return j1;
               }

               private void add(int arg1) throws IOException {
                  along[0] = along[0] + arg1;
                  if (along[0] > 134217728L) {
                     throw StrictJson.fail("Artifact grew during verification");
                  }
               }
            };
            DigestInputStream digestinputstream = new DigestInputStream(filterinputstream, messagedigest);
            HashSet hashset = new HashSet();
            long j = 0L;
            byte[] abyte = new byte[65536];
            ZipInputStream zipinputstream = new ZipInputStream(digestinputstream, StandardCharsets.UTF_8);

            try {
               ZipEntry zipentry1;
               while ((zipentry1 = zipinputstream.getNextEntry()) != null) {
                  String s = zipentry1.getName();
                  validName(s);
                  ArtifactVerifier.Central artifactverifier$central = (ArtifactVerifier.Central)linkedhashmap.get(s);
                  if (artifactverifier$central != null && hashset.add(s) && hashset.size() <= 65535 && zipentry1.getMethod() == artifactverifier$central.method
                     )
                   {
                     boolean flag = s.endsWith(".jar") && !zipentry1.isDirectory();
                     int k = s.equals("larp-version.properties")
                        ? 16384
                        : (s.equals("fabric.mod.json") ? 131072 : (s.startsWith("larp/native/") ? 4096 : (flag ? 33554432 : 0)));
                     ByteArrayOutputStream bytearrayoutputstream = k > 0 ? new ByteArrayOutputStream() : null;
                     CRC32 crc32 = new CRC32();
                     long l = 0L;

                     int i1;
                     while ((i1 = zipinputstream.read(abyte)) != -1) {
                        l += i1;
                        j += i1;
                        if (l > 134217728L || l > artifactverifier$central.size || j > 536870912L) {
                           throw StrictJson.fail("Expanded archive limit");
                        }

                        crc32.update(abyte, 0, i1);
                        if (flag) {
                           if (l > k) {
                              throw StrictJson.fail("Nested resource byte limit");
                           }

                           modinventory$budget.capture(i1);
                        }

                        if (bytearrayoutputstream != null && bytearrayoutputstream.size() < k) {
                           bytearrayoutputstream.write(abyte, 0, Math.min(i1, k - bytearrayoutputstream.size()));
                        }
                     }

                     zipinputstream.closeEntry();
                     if (l == artifactverifier$central.size
                        && crc32.getValue() == artifactverifier$central.crc
                        && zipentry1.getCrc() == artifactverifier$central.crc
                        && zipentry1.getSize() == artifactverifier$central.size) {
                        if (s.equals("larp-version.properties")) {
                           if (l > 16384L) {
                              throw StrictJson.fail("Identity properties size limit");
                           }

                           abyte1 = bytearrayoutputstream.toByteArray();
                        } else if (s.equals("fabric.mod.json")) {
                           if (l > 131072L) {
                              throw StrictJson.fail("Fabric metadata size limit");
                           }

                           abyte2 = bytearrayoutputstream.toByteArray();
                        } else if (s.startsWith("larp/native/")) {
                           if (!s.equals("larp/native/linux-x64.so") && !s.equals("larp/native/windows-x64.dll") && !zipentry1.isDirectory()) {
                              throw StrictJson.fail("Unknown protected native resource");
                           }

                           if (!zipentry1.isDirectory()) {
                              hashmap.put(s, bytearrayoutputstream.toByteArray());
                           }
                        } else if (flag) {
                           arg9.put(s, bytearrayoutputstream.toByteArray());
                        }
                        continue;
                     }

                     throw StrictJson.fail("Archive CRC or length mismatch");
                  }

                  throw StrictJson.fail("Local/central archive entry mismatch");
               }

               modinventory$budget.expanded = j;
               digestinputstream.transferTo(OutputStream.nullOutputStream());
               if (along[0] != basicfileattributes.size()
                  || arg1 != null && !MessageDigest.isEqual(messagedigest.digest(), HexFormat.of().parseHex(arg1.sha256()))) {
                  throw StrictJson.fail("Artifact digest mismatch");
               }
            } catch (Throwable throwable1) {
               try {
                  zipinputstream.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }

               throw throwable1;
            }

            zipinputstream.close();
            if (!hashset.equals(linkedhashmap.keySet())) {
               throw StrictJson.fail("Missing local archive entries");
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new IOException("Malformed artifact archive", illegalargumentexception);
         }

         BasicFileAttributes basicfileattributes1 = attributes(arg0);
         if (basicfileattributes.size() != basicfileattributes1.size()
            || !basicfileattributes.lastModifiedTime().equals(basicfileattributes1.lastModifiedTime())
            || !Objects.equals(basicfileattributes.fileKey(), basicfileattributes1.fileKey())) {
            throw StrictJson.fail("Artifact changed during verification");
         } else if (abyte1 != null && abyte2 != null) {
            Identity identity = properties(abyte1);
            JsonObject jsonobject = StrictJson.metadataObject(abyte2);
            if (!StrictJson.string(jsonobject, "id", 128).equals("lunexsolutions") || !StrictJson.string(jsonobject, "version", 128).equals(identity.version())) {
               throw StrictJson.fail("Fabric mod identity mismatch");
            } else if (ModInventory.declared(jsonobject, arg9, 0, modinventory$budget, false)) {
               throw StrictJson.fail("Artifact declares a duplicate owned nested mod");
            } else {
               return new ArtifactVerifier.Archive(identity, jsonobject, Map.copyOf(hashmap));
            }
         } else {
            throw StrictJson.fail("Missing embedded release metadata");
         }
      } else {
         throw StrictJson.fail("Artifact size mismatch or limit");
      }
   }

   private static BasicFileAttributes attributes(Path arg0) throws IOException {
      BasicFileAttributes basicfileattributes = Files.readAttributes(arg0, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
      if (basicfileattributes.isRegularFile() && !basicfileattributes.isSymbolicLink()) {
         return basicfileattributes;
      } else {
         throw StrictJson.fail("Artifact must be a regular file without a symbolic link");
      }
   }

   static void validName(String arg0) throws IOException {
      if (!arg0.isEmpty()
         && arg0.length() <= 1024
         && !arg0.startsWith("/")
         && arg0.indexOf(92) < 0
         && arg0.indexOf(58) < 0
         && !arg0.chars().anyMatch(var0x -> var0x < 32 || var0x == 127)) {
         String s = arg0.endsWith("/") ? arg0.substring(0, arg0.length() - 1) : arg0;

         for (String s1 : s.split("/", -1)) {
            if (s1.isEmpty() || s1.equals(".") || s1.equals("..")) {
               throw StrictJson.fail("Unsafe archive component");
            }
         }
      } else {
         throw StrictJson.fail("Unsafe archive path");
      }
   }

   private static Identity properties(byte[] arg0) throws IOException {
      Properties properties = new Properties() {
         @Override
         public synchronized Object put(Object arg1, Object arg2) {
            if (this.containsKey(arg1)) {
               throw new IllegalArgumentException("Duplicate identity property");
            } else {
               return super.put(arg1, arg2);
            }
         }
      };

      try {
         properties.load(new ByteArrayInputStream(arg0));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new IOException("Malformed identity properties", illegalargumentexception);
      }

      if (!properties.stringPropertyNames().equals(IDENTITY_FIELDS)) {
         throw StrictJson.fail("Incomplete or unknown build identity fields");
      } else {
         return Identity.checked(
            properties.getProperty("product"),
            properties.getProperty("edition"),
            properties.getProperty("minecraftVersion"),
            properties.getProperty("loader"),
            properties.getProperty("channel"),
            properties.getProperty("flavor"),
            properties.getProperty("larpVersion"),
            properties.getProperty("buildId")
         );
      }
   }

   private static void dependencies(JsonObject arg0, Identity arg1, Host arg2) throws IOException {
      StrictJson.number(arg0, "schemaVersion", 1L, 1L);
      String s = StrictJson.string(arg0, "environment", 16);
      if (!s.equals("client")) {
         throw StrictJson.fail("Update is not a client mod");
      } else {
         JsonObject jsonobject = StrictJson.child(arg0, "depends");
         if (!jsonobject.keySet().containsAll(Set.of("minecraft", "java", "fabricloader"))) {
            throw StrictJson.fail("Missing required Fabric dependencies");
         } else {
            for (String s1 : jsonobject.keySet()) {
               String s2 = switch (s1) {
                  case "minecraft" -> arg1.minecraft();
                  case "java" -> Integer.toString(arg2.javaVersion());
                  case "fabricloader" -> arg2.loaderVersion();
                  default -> null;
               };
               ArrayList arraylist = new ArrayList();
               JsonElement jsonelement1 = jsonobject.get(s1);
               if (jsonelement1.isJsonPrimitive() && jsonelement1.getAsJsonPrimitive().isString()) {
                  arraylist.add(jsonelement1.getAsString());
               } else {
                  if (!jsonelement1.isJsonArray() || jsonelement1.getAsJsonArray().size() <= 0 || jsonelement1.getAsJsonArray().size() > 16) {
                     throw StrictJson.fail("Invalid Fabric dependency predicate");
                  }

                  for (JsonElement jsonelement : jsonelement1.getAsJsonArray()) {
                     if (!jsonelement.isJsonPrimitive() || !jsonelement.getAsJsonPrimitive().isString()) {
                        throw StrictJson.fail("Invalid Fabric dependency predicate");
                     }

                     arraylist.add(jsonelement.getAsString());
                  }
               }

               boolean flag = false;

               for (Object _o : arraylist) {
                  String s3 = (String)_o;
                  if (s3.length() > 256) {
                     throw StrictJson.fail("Fabric dependency predicate limit");
                  }

                  if (s2 == null) {
                     if (!s3.equals("*")) {
                        throw StrictJson.fail("Cannot verify required dependency: " + s1);
                     }

                     flag = true;
                  } else {
                     try {
                        flag |= VersionPredicate.parse(s3).test(Version.parse(s2));
                     } catch (VersionParsingException versionparsingexception) {
                        throw new IOException("Malformed Fabric dependency: " + s1, versionparsingexception);
                     }
                  }
               }

               if (!flag) {
                  throw StrictJson.fail("Incompatible Fabric dependency: " + s1);
               }
            }

            if (arg0.has("breaks") && !StrictJson.child(arg0, "breaks").isEmpty()) {
               throw StrictJson.fail("Artifact has unverified mod conflicts");
            }
         }
      }
   }

   private static String nativePath(String arg0) throws IOException {
      return switch (arg0) {
         case "linux-x64" -> "larp/native/linux-x64.so";
         case "windows-x64" -> "larp/native/windows-x64.dll";
         default -> throw StrictJson.fail("Unsupported native platform");
      };
   }

   private static boolean nativeHeader(String arg0, byte[] arg1) {
      if (arg1.length < 64) {
         return false;
      } else if (arg0.equals("linux-x64")) {
         return arg1[0] == 127
            && arg1[1] == 69
            && arg1[2] == 76
            && arg1[3] == 70
            && arg1[4] == 2
            && arg1[5] == 1
            && arg1[6] == 1
            && arg1[16] == 3
            && arg1[17] == 0
            && arg1[18] == 62
            && arg1[19] == 0
            && arg1[20] == 1
            && arg1[21] == 0
            && arg1[22] == 0
            && arg1[23] == 0;
      } else if (arg0.equals("windows-x64") && arg1[0] == 77 && arg1[1] == 90) {
         long i = Integer.toUnsignedLong(ByteBuffer.wrap(arg1, 60, 4).order(ByteOrder.LITTLE_ENDIAN).getInt());
         if (i >= 64L && i <= arg1.length - 26) {
            int j = (int)i;
            return arg1[j] == 80
               && arg1[j + 1] == 69
               && arg1[j + 2] == 0
               && arg1[j + 3] == 0
               && (arg1[j + 4] & 255) == 100
               && (arg1[j + 5] & 255) == 134
               && (arg1[j + 24] & 255) == 11
               && arg1[j + 25] == 2;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private record Archive(Identity identity, JsonObject metadata, Map<String, byte[]> nativeHeaders) {
   }

   private record Central(long size, long crc, int method) {
   }
}

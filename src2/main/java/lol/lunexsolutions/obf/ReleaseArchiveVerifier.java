package lol.lunexsolutions.obf;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.CodeSource;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public final class ReleaseArchiveVerifier {
   public static final String f0 = "larp/integrity.bin";
   private static final int f1 = 2097152;
   private static final long f2 = 268435456L;
   private static Path f3;
   private static String f4;
   private static Map<String, ArchiveEntryDigest> f5;

   private ReleaseArchiveVerifier() {
   }

   static Path m0(Class<?> arg0) throws IOException {
      try {
         CodeSource codesource = arg0.getProtectionDomain().getCodeSource();
         if (codesource != null && codesource.getLocation() != null) {
            URI uri = codesource.getLocation().toURI();
            if ("jar".equals(uri.getScheme())) {
               String s = uri.getRawSchemeSpecificPart();
               int i = s.indexOf("!/");
               if (i < 0 || !(arg0.getName().replace('.', '/') + ".class").equals(URI.create(s.substring(i + 2)).getPath())) {
                  throw new IOException("Release archive origin names a different entry");
               }

               uri = URI.create(s.substring(0, i));
            }

            if (!"file".equals(uri.getScheme())) {
               throw new IOException("Release archive origin is unavailable");
            } else {
               Path path = Path.of(uri).toRealPath();
               if (!Files.isRegularFile(path)) {
                  throw new IOException("Protected release requires its packaged archive");
               } else {
                  return path;
               }
            }
         } else {
            throw new IOException("Release archive origin is unavailable");
         }
      } catch (IllegalArgumentException | SecurityException | URISyntaxException urisyntaxexception) {
         throw new IOException("Release archive origin is invalid", urisyntaxexception);
      }
   }

   public static synchronized void m1(Class<?> arg0, String arg1) throws IOException {
      if (arg0.getClassLoader() == ReleaseArchiveVerifier.class.getClassLoader()
         && Set.of("lol.lunexsolutions.obf.ConstantBootstrap", "lol.lunexsolutions.obf.ReleaseMixinPlugin").contains(arg0.getName())) {
         Path path = m0(arg0);
         if (f3 == null) {
            try (JarFile jarfile = new JarFile(path.toFile())) {
               JarEntry jarentry = jarfile.getJarEntry("larp/integrity.bin");
               if (jarentry == null || jarentry.getSize() < 72L || jarentry.getSize() > 2097152L) {
                  throw new IOException("Release inventory is missing or oversized");
               }

               byte[] abyte;
               try (InputStream inputstream = jarfile.getInputStream(jarentry)) {
                  abyte = inputstream.readNBytes(2097153);
               }

               if (abyte.length < 72 || abyte.length > 2097152) {
                  throw new IOException("Release inventory has invalid bounds");
               }

               Signature signature = Signature.getInstance("Ed25519");
               signature.initVerify(KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(arg1))));
               signature.update(abyte, 0, abyte.length - 64);
               if (!signature.verify(Arrays.copyOfRange(abyte, abyte.length - 64, abyte.length))) {
                  throw new IOException("Release inventory signature mismatch");
               }

               HashMap hashmap = new HashMap();

               try (DataInputStream datainputstream = new DataInputStream(new ByteArrayInputStream(abyte, 0, abyte.length - 64))) {
                  label227: {
                     if (datainputstream.readInt() != 1280461105) {
                        throw new IOException("Release inventory format mismatch");
                     }

                     int i = datainputstream.readInt();
                     if (i >= 1 && i <= 16384) {
                        long j = 0L;

                        for (int k = 0; k < i; k++) {
                           String s = datainputstream.readUTF();
                           long l = datainputstream.readLong();
                           byte[] abyte1 = datainputstream.readNBytes(32);
                           if (s.isEmpty()
                              || s.length() > 4096
                              || s.startsWith("/")
                              || s.contains("\\")
                              || s.contains(":")
                              || s.indexOf(0) >= 0
                              || s.endsWith("/")
                              || s.equals("larp/integrity.bin")
                              || Arrays.stream(s.split("/", -1)).anyMatch(var0x -> var0x.isEmpty() || var0x.equals(".") || var0x.equals(".."))
                              || l < 0L
                              || l > 268435456L
                              || abyte1.length != 32
                              || hashmap.put(s, new ArchiveEntryDigest(l, abyte1)) != null) {
                              throw new IOException("Release inventory entry is invalid: " + s);
                           }

                           j += l;
                           if (j > 268435456L) {
                              throw new IOException("Release contents exceed startup bounds");
                           }
                        }

                        if (datainputstream.read() == -1) {
                           break label227;
                        }

                        throw new IOException("Release inventory has trailing data");
                     }

                     throw new IOException("Release inventory count is invalid");
                  }
               }

               HashSet hashset = new HashSet();
               int i1 = 0;
               byte[] abyte2 = new byte[65536];
               MessageDigest arg11 = MessageDigest.getInstance("SHA-256");
               Enumeration enumeration = jarfile.entries();

               while (enumeration.hasMoreElements()) {
                  JarEntry jarentry1 = (JarEntry)enumeration.nextElement();
                  String s1 = jarentry1.getName();
                  if (!hashset.add(s1)) {
                     throw new IOException("Duplicate release entry: " + s1);
                  }

                  if (!jarentry1.isDirectory() && !s1.equals("larp/integrity.bin")) {
                     ArchiveEntryDigest archiveentrydigest = (ArchiveEntryDigest)hashmap.get(s1);
                     if (archiveentrydigest == null) {
                        throw new IOException("Unexpected release entry: " + s1);
                     }

                     if (jarentry1.getSize() != archiveentrydigest.size()) {
                        throw new IOException("Release entry size mismatch: " + s1);
                     }

                     arg11.reset();

                     try (InputStream inputstream1 = jarfile.getInputStream(jarentry1)) {
                        m4(inputstream1, null, archiveentrydigest.size(), arg11, abyte2);
                     }

                     if (!MessageDigest.isEqual(arg11.digest(), archiveentrydigest.digest())) {
                        throw new IOException("Release entry digest mismatch: " + s1);
                     }

                     i1++;
                  }
               }

               if (i1 != hashmap.size()) {
                  throw new IOException("Release entries are missing");
               }

               f3 = path;
               f4 = arg1;
               f5 = Map.copyOf(hashmap);
            } catch (IllegalArgumentException | GeneralSecurityException generalsecurityexception) {
               throw new IOException("Release inventory verification failed", generalsecurityexception);
            }
         } else if (!path.equals(f3) || !arg1.equals(f4)) {
            throw new IOException("Release bootstrap origin or key changed");
         }
      } else {
         throw new IOException("Release verification anchor mismatch");
      }
   }

   public static synchronized void m2(Set<String> arg0) {
      if (f5 == null) {
         throw new IllegalStateException("Release inventory was not verified");
      } else {
         for (String s : arg0) {
            if (f5.containsKey(s.replace('.', '/') + ".class")) {
               throw new IllegalStateException(
                  "External Mixin targets protected Larp class: " + s + "; remove the modifying mod and restart with an intact release"
               );
            }
         }
      }
   }

   public static synchronized void m3(Class<?> arg0, String arg1, String arg2, Path arg3) throws IOException {
      m1(arg0, arg1);
      boolean flag = arg2.equals("larp/native/macos-arm64.dylib") || arg2.equals("larp/native/macos-x64.dylib");
      if (!flag && !arg2.equals("larp/native/windows-x64.dll") && !arg2.equals("larp/native/linux-x64.so")) {
         throw new IOException("Invalid release native path");
      } else {
         ArchiveEntryDigest archiveentrydigest = f5.get(arg2);
         if (archiveentrydigest == null) {
            throw new IOException(
               flag
                  ? "This Larp JAR is for Windows and Linux; install the macOS release JAR"
                  : "This Larp JAR is the macOS release; install the Windows and Linux release JAR"
            );
         } else {
            try {
               try (JarFile jarfile = new JarFile(f3.toFile())) {
                  JarEntry jarentry = jarfile.getJarEntry(arg2);
                  if (jarentry == null || jarentry.getSize() != archiveentrydigest.size()) {
                     throw new IOException("Native library size changed after verification");
                  }

                  MessageDigest messagedigest = MessageDigest.getInstance("SHA-256");

                  try (
                     InputStream inputstream = jarfile.getInputStream(jarentry);
                     OutputStream outputstream = Files.newOutputStream(arg3, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
                  ) {
                     m4(inputstream, outputstream, archiveentrydigest.size(), messagedigest, new byte[65536]);
                  }

                  if (!MessageDigest.isEqual(messagedigest.digest(), archiveentrydigest.digest())) {
                     throw new IOException("Native library digest changed after verification");
                  }
               }
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new IOException("Native library verification failed", generalsecurityexception);
            }
         }
      }
   }

   private static void m4(InputStream arg0, OutputStream arg1, long arg2, MessageDigest arg4, byte[] arg5) throws IOException {
      long i = 0L;

      int j;
      while ((j = arg0.read(arg5)) != -1) {
         i += j;
         if (i > arg2) {
            throw new IOException("Release entry exceeds its signed size");
         }

         arg4.update(arg5, 0, j);
         if (arg1 != null) {
            arg1.write(arg5, 0, j);
         }
      }

      if (i != arg2) {
         throw new IOException("Release entry is truncated");
      }
   }
}

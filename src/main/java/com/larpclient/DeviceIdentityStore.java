package com.larpclient;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.HexFormat;

public final class DeviceIdentityStore {
   private final KeyPair H;
   private static DeviceIdentityStore K;

   DeviceIdentityStore(KeyPair arg1) {
      this.H = arg1;
   }

   public static synchronized DeviceIdentityStore FAsW1() throws IOException {
      if (K == null) {
         K = cAsW1(AuthSessionPaths.d);
      }

      return K;
   }

   static DeviceIdentityStore cAsW1(Path arg0) throws IOException {
      try {
         Path path = arg0.resolve("identity.json");

         try {
            return VAsW1(path);
         } catch (NoSuchFileException nosuchfileexception1) {
            Files.createDirectories(arg0);
            uAsVoid(arg0, true);

            DeviceIdentityStore arg20;
            try (
               FileChannel filechannel = FileChannel.open(arg0.resolve("identity.lock"), StandardOpenOption.CREATE, StandardOpenOption.WRITE);
               FileLock filelock = filechannel.lock();
            ) {
               try {
                  return VAsW1(path);
               } catch (NoSuchFileException nosuchfileexception) {
                  DeviceIdentityStore deviceidentitystore = new DeviceIdentityStore(KeyPairGenerator.getInstance("Ed25519").generateKeyPair());
                  JsonObject jsonobject = new JsonObject();
                  jsonobject.addProperty("publicKey", deviceidentitystore.WAsString());
                  jsonobject.addProperty("privateKey", bAsString(deviceidentitystore.H.getPrivate().getEncoded()));
                  Path path1 = Files.createTempFile(arg0, "identity-", ".tmp");

                  try {
                     uAsVoid(path1, false);
                     Files.writeString(path1, jsonobject.toString());

                     try {
                        Files.move(path1, path, StandardCopyOption.ATOMIC_MOVE);
                     } catch (AtomicMoveNotSupportedException atomicmovenotsupportedexception) {
                        Files.move(path1, path);
                     }
                  } finally {
                     Files.deleteIfExists(path1);
                  }

                  arg20 = deviceidentitystore;
               }
            }

            return arg20;
         }
      } catch (RuntimeException | GeneralSecurityException generalsecurityexception) {
         throw new IOException("Unable to read install identity; restore identity.json or reset the license", generalsecurityexception);
      }
   }

   private static DeviceIdentityStore VAsW1(Path arg0) throws IOException, GeneralSecurityException {
      if (Files.size(arg0) > 4096L) {
         throw new IOException("Invalid install identity size");
      } else {
         uAsVoid(arg0, false);
         JsonObject jsonobject = JsonParser.parseString(Files.readString(arg0)).getAsJsonObject();
         KeyFactory keyfactory = KeyFactory.getInstance("Ed25519");
         PrivateKey privatekey = keyfactory.generatePrivate(new PKCS8EncodedKeySpec(BAsByteArray(jsonobject.get("privateKey").getAsString())));
         PublicKey publickey = keyfactory.generatePublic(new X509EncodedKeySpec(BAsByteArray(jsonobject.get("publicKey").getAsString())));
         DeviceIdentityStore deviceidentitystore = new DeviceIdentityStore(new KeyPair(publickey, privatekey));
         Signature signature = Signature.getInstance("Ed25519");
         signature.initVerify(publickey);
         signature.update("install-key-check".getBytes(StandardCharsets.UTF_8));
         if (!signature.verify(BAsByteArray(deviceidentitystore.zAsString("install-key-check")))) {
            throw new IOException("Install identity keys do not match");
         } else {
            return deviceidentitystore;
         }
      }
   }

   static void uAsVoid(Path arg0, boolean arg1) throws IOException {
      try {
         Files.setPosixFilePermissions(arg0, PosixFilePermissions.fromString(arg1 ? "rwx------" : "rw-------"));
      } catch (UnsupportedOperationException unsupportedoperationexception) {
      }
   }

   public String WAsString() {
      return bAsString(this.H.getPublic().getEncoded());
   }

   public String ZAsString() {
      return pAsString(this.H.getPublic().getEncoded());
   }

   public String zAsString(String arg1) throws IOException {
      try {
         Signature signature = Signature.getInstance("Ed25519");
         signature.initSign(this.H.getPrivate());
         signature.update(arg1.getBytes(StandardCharsets.UTF_8));
         return bAsString(signature.sign());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new IOException("Install signature failed", generalsecurityexception);
      }
   }

   public static String yAsString(String arg0) {
      return pAsString(arg0.getBytes(StandardCharsets.UTF_8));
   }

   static String pAsString(byte[] arg0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(arg0));
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new IllegalStateException(nosuchalgorithmexception);
      }
   }

   public static String fAsString() {
      byte[] abyte = new byte[32];
      new SecureRandom().nextBytes(abyte);
      return HexFormat.of().formatHex(abyte);
   }

   static String bAsString(byte[] arg0) {
      return Base64.getUrlEncoder().withoutPadding().encodeToString(arg0);
   }

   static byte[] BAsByteArray(String arg0) {
      return Base64.getUrlDecoder().decode(arg0);
   }
}

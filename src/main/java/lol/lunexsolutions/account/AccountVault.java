package lol.lunexsolutions.account;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lol.lunexsolutions.ProxyValidation;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class AccountVault implements AutoCloseable {
   private static final byte[] MAGIC = "LUNXAC02".getBytes(StandardCharsets.US_ASCII);
   private static final int NONCE = 12;
   private static final int MAX_WRAPPED = 4096;
   public static final int MAX_ACCOUNTS = 32;
   public static final int MAX_PROXIES = 32;
   public static final int MAX_BYTES = 2097152;
   private final Path file;
   private final AccountVault.Protection protection;
   private byte[] key;
   private byte[] wrappedKey;
   private byte[] savedDigest;
   private final LinkedHashMap<UUID, AccountVault.Entry> entries = new LinkedHashMap<>();
   private final LinkedHashMap<UUID, ProxyValidation> proxies = new LinkedHashMap<>();
   private UUID activeProxy;

   public AccountVault(Path arg1) {
      this(arg1, new SystemAccountProtection());
   }

   public AccountVault(Path arg1, AccountVault.Protection arg2) {
      this.file = arg1.toAbsolutePath().normalize().resolve("microsoft-accounts.v2.vault");
      this.protection = Objects.requireNonNull(arg2);
   }

   public boolean exists() {
      return Files.exists(this.file, LinkOption.NOFOLLOW_LINKS);
   }

   public boolean legacyExists() {
      return Files.exists(this.file.resolveSibling("microsoft-accounts.vault"), LinkOption.NOFOLLOW_LINKS);
   }

   public synchronized boolean unlocked() {
      return this.key != null;
   }

   public synchronized List<AccountVault.Entry> entries() {
      return List.copyOf(this.entries.values());
   }

   public synchronized AccountVault.Entry entry(UUID arg1) {
      return this.entries.get(arg1);
   }

   public synchronized List<ProxyValidation> proxies() {
      return List.copyOf(this.proxies.values());
   }

   public synchronized ProxyValidation activeProxy() {
      return this.activeProxy == null ? null : this.proxies.get(this.activeProxy);
   }

   public synchronized void open() throws IOException {
      this.close();
      byte[] abyte = null;
      byte[] abyte1 = null;

      try {
         this.directory();
         if (!this.exists()) {
            abyte = random(32);
            this.wrappedKey = this.protection.protect(abyte);
            if (this.wrappedKey.length < 2 || this.wrappedKey.length > 4096) {
               throw new AccountVault.Failure("System account encryption returned an invalid key.");
            }

            this.write(abyte, this.wrappedKey, new LinkedHashMap<>(), new LinkedHashMap<>(), null);
         } else {
            label186: {
               byte[] abyte2 = this.read();
               if (abyte2.length >= MAGIC.length + 4 + 12 + 18 && Arrays.equals(MAGIC, Arrays.copyOf(abyte2, MAGIC.length))) {
                  int i = ByteBuffer.wrap(abyte2, MAGIC.length, 4).getInt();
                  int j = MAGIC.length + 4 + i + 12;
                  if (i >= 2 && i <= 4096 && j <= abyte2.length - 16) {
                     this.wrappedKey = Arrays.copyOfRange(abyte2, MAGIC.length + 4, MAGIC.length + 4 + i);
                     abyte = this.protection.unprotect(this.wrappedKey);
                     if (abyte.length != 32) {
                        throw new AccountVault.Failure("System account key is unavailable. Original file retained.");
                     }

                     Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                     cipher.init(2, new SecretKeySpec(abyte, "AES"), new GCMParameterSpec(128, abyte2, j - 12, 12));
                     cipher.updateAAD(abyte2, 0, j);
                     abyte1 = cipher.doFinal(abyte2, j, abyte2.length - j);
                     JsonObject jsonobject = JsonParser.parseString(new String(abyte1, StandardCharsets.UTF_8)).getAsJsonObject();
                     if (jsonobject.get("schema").getAsInt() != 1) {
                        throw new AccountVault.Failure("Unsupported account vault. Original file retained.");
                     }

                     JsonArray jsonarray = jsonobject.getAsJsonArray("accounts");
                     if (jsonarray.size() > 32) {
                        throw new AccountVault.Failure("Too many saved accounts.");
                     }

                     for (JsonElement jsonelement : jsonarray) {
                        JsonObject jsonobject1 = jsonelement.getAsJsonObject();
                        AccountVault.Entry accountvault$entry = new AccountVault.Entry(
                           UUID.fromString(jsonobject1.get("id").getAsString()),
                           jsonobject1.get("name").getAsString(),
                           jsonobject1.getAsJsonObject("authentication")
                        );
                        if (this.entries.putIfAbsent(accountvault$entry.id(), accountvault$entry) != null) {
                           throw new AccountVault.Failure("Duplicate saved account. Original file retained.");
                        }
                     }

                     if (jsonobject.has("proxies")) {
                        JsonArray jsonarray1 = jsonobject.getAsJsonArray("proxies");
                        if (jsonarray1.size() > 32) {
                           throw new AccountVault.Failure("Too many saved proxies.");
                        }

                        for (JsonElement jsonelement1 : jsonarray1) {
                           ProxyValidation proxyvalidation = ProxyValidation.fromJson(jsonelement1.getAsJsonObject());
                           if (this.proxies.putIfAbsent(proxyvalidation.id(), proxyvalidation) != null) {
                              throw new AccountVault.Failure("Duplicate saved proxy. Original file retained.");
                           }
                        }
                     }

                     if (jsonobject.has("activeProxy")) {
                        UUID uuid = UUID.fromString(jsonobject.get("activeProxy").getAsString());
                        this.activeProxy = this.proxies.containsKey(uuid) ? uuid : null;
                     }

                     this.savedDigest = digest(abyte2);
                     break label186;
                  }

                  throw new AccountVault.Failure("Damaged account vault. Original file retained.");
               }

               throw new AccountVault.Failure("Unrecognized account vault. Original file retained.");
            }
         }

         this.key = abyte;
         abyte = null;
      } catch (AEADBadTagException aeadbadtagexception) {
         this.close();
         throw new AccountVault.Failure("Saved accounts could not be verified. Original file retained.");
      } catch (RuntimeException | GeneralSecurityException generalsecurityexception) {
         this.close();
         throw new AccountVault.Failure("Could not open the account vault. Original file retained.");
      } catch (IOException ioexception) {
         this.close();
         throw ioexception;
      } finally {
         if (abyte != null) {
            Arrays.fill(abyte, (byte)0);
         }

         if (abyte1 != null) {
            Arrays.fill(abyte1, (byte)0);
         }
      }
   }

   public synchronized void put(AccountVault.Entry arg1) throws IOException {
      this.requireUnlocked();
      LinkedHashMap linkedhashmap = new LinkedHashMap<>(this.entries);
      linkedhashmap.put(arg1.id(), arg1);
      if (linkedhashmap.size() > 32) {
         throw new AccountVault.Failure("The account list is full (32 accounts).");
      } else {
         this.write(this.key, this.wrappedKey, linkedhashmap, this.proxies, this.activeProxy);
         this.entries.clear();
         this.entries.putAll(linkedhashmap);
      }
   }

   public synchronized void remove(UUID arg1) throws IOException {
      this.requireUnlocked();
      LinkedHashMap linkedhashmap = new LinkedHashMap<>(this.entries);
      linkedhashmap.remove(arg1);
      this.write(this.key, this.wrappedKey, linkedhashmap, this.proxies, this.activeProxy);
      this.entries.clear();
      this.entries.putAll(linkedhashmap);
   }

   public synchronized void putProxy(ProxyValidation arg1, boolean arg2) throws IOException {
      this.requireUnlocked();
      LinkedHashMap linkedhashmap = new LinkedHashMap<>(this.proxies);
      linkedhashmap.put(arg1.id(), arg1);
      if (linkedhashmap.size() > 32) {
         throw new AccountVault.Failure("The proxy list is full (32 proxies).");
      } else {
         UUID uuid = arg2 ? arg1.id() : this.activeProxy;
         this.write(this.key, this.wrappedKey, this.entries, linkedhashmap, uuid);
         this.proxies.clear();
         this.proxies.putAll(linkedhashmap);
         this.activeProxy = uuid;
      }
   }

   public synchronized void removeProxy(UUID arg1) throws IOException {
      this.requireUnlocked();
      LinkedHashMap linkedhashmap = new LinkedHashMap<>(this.proxies);
      linkedhashmap.remove(arg1);
      UUID uuid = arg1.equals(this.activeProxy) ? null : this.activeProxy;
      this.write(this.key, this.wrappedKey, this.entries, linkedhashmap, uuid);
      this.proxies.clear();
      this.proxies.putAll(linkedhashmap);
      this.activeProxy = uuid;
   }

   public synchronized void selectProxy(UUID arg1) throws IOException {
      this.requireUnlocked();
      if (arg1 != null && !this.proxies.containsKey(arg1)) {
         throw new AccountVault.Failure("That proxy is no longer saved. Reopen the list.");
      } else {
         this.write(this.key, this.wrappedKey, this.entries, this.proxies, arg1);
         this.activeProxy = arg1;
      }
   }

   public synchronized void archive() throws IOException {
      this.directory();
      if (!Files.isRegularFile(this.file, LinkOption.NOFOLLOW_LINKS)) {
         throw new AccountVault.Failure("No regular account vault is available to archive.");
      } else {
         Path path = this.file.resolveSibling(this.file.getFileName() + ".lock");

         try {
            try (
               FileChannel filechannel = FileChannel.open(path, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);
               FileLock filelock = filechannel.tryLock();
            ) {
               if (filelock == null) {
                  throw new AccountVault.Failure("Another Minecraft instance is saving accounts. Retry later.");
               }

               privatePermissions(path, false);
               Path path1 = this.file.resolveSibling("microsoft-accounts.recovery-" + UUID.randomUUID() + ".vault");
               Files.move(this.file, path1, StandardCopyOption.ATOMIC_MOVE);
               this.close();
            }
         } catch (OverlappingFileLockException overlappingfilelockexception) {
            throw new AccountVault.Failure("Another account save is active. Retry later.");
         }
      }
   }

   private void requireUnlocked() throws IOException {
      if (this.key == null) {
         throw new AccountVault.Failure("Saved accounts are unavailable. Choose Retry.");
      }
   }

   private void directory() throws IOException {
      for (Path path = this.file.getParent(); path != null; path = path.getParent()) {
         if (Files.isSymbolicLink(path)) {
            throw new AccountVault.Failure("Account storage cannot use symbolic links.");
         }
      }

      Files.createDirectories(this.file.getParent());
      privatePermissions(this.file.getParent(), true);
   }

   private byte[] read() throws IOException {
      if (Files.isRegularFile(this.file, LinkOption.NOFOLLOW_LINKS) && Files.size(this.file) <= 2097152L) {
         byte[] abyte1;
         try (InputStream inputstream = Files.newInputStream(this.file, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS)) {
            byte[] abyte = inputstream.readNBytes(2097153);
            if (abyte.length > 2097152) {
               throw new AccountVault.Failure("Account vault is too large.");
            }

            abyte1 = abyte;
         }

         return abyte1;
      } else {
         throw new AccountVault.Failure("Account vault is not a bounded regular file. Original file retained.");
      }
   }

   private void write(byte[] arg1, byte[] arg2, Map<UUID, AccountVault.Entry> arg3, Map<UUID, ProxyValidation> arg4, UUID arg5) throws IOException {
      this.directory();
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("schema", 1);
      JsonArray jsonarray = new JsonArray();

      for (AccountVault.Entry accountvault$entry : arg3.values()) {
         JsonObject jsonobject1 = new JsonObject();
         jsonobject1.addProperty("id", accountvault$entry.id().toString());
         jsonobject1.addProperty("name", accountvault$entry.name());
         jsonobject1.add("authentication", accountvault$entry.authentication());
         jsonarray.add(jsonobject1);
      }

      jsonobject.add("accounts", jsonarray);
      if (!arg4.isEmpty()) {
         JsonArray jsonarray1 = new JsonArray();

         for (ProxyValidation proxyvalidation : arg4.values()) {
            jsonarray1.add(proxyvalidation.json());
         }

         jsonobject.add("proxies", jsonarray1);
      }

      if (arg5 != null) {
         jsonobject.addProperty("activeProxy", arg5.toString());
      }

      byte[] abyte1 = jsonobject.toString().getBytes(StandardCharsets.UTF_8);

      byte[] abyte2;
      try {
         byte[] abyte3 = ByteBuffer.allocate(MAGIC.length + 4 + arg2.length + 12).put(MAGIC).putInt(arg2.length).put(arg2).put(random(12)).array();
         Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
         cipher.init(1, new SecretKeySpec(arg1, "AES"), new GCMParameterSpec(128, abyte3, abyte3.length - 12, 12));
         cipher.updateAAD(abyte3);
         byte[] abyte = cipher.doFinal(abyte1);
         abyte2 = ByteBuffer.allocate(abyte3.length + abyte.length).put(abyte3).put(abyte).array();
         if (abyte2.length > 2097152) {
            throw new AccountVault.Failure("Account vault is too large.");
         }
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new AccountVault.Failure("Account encryption failed.");
      } finally {
         Arrays.fill(abyte1, (byte)0);
      }

      Path path1 = this.file.resolveSibling(this.file.getFileName() + ".lock");
      if (Files.isSymbolicLink(path1)) {
         throw new AccountVault.Failure("Unsafe account lock file.");
      } else {
         try {
            try (
               FileChannel filechannel1 = FileChannel.open(path1, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);
               FileLock filelock = filechannel1.tryLock();
            ) {
               if (filelock == null) {
                  throw new AccountVault.Failure("Another Minecraft instance is saving accounts. Retry later.");
               }

               privatePermissions(path1, false);
               if (this.savedDigest == null ? this.exists() : !this.exists() || !MessageDigest.isEqual(this.savedDigest, digest(this.read()))) {
                  throw new AccountVault.Failure("Saved accounts changed in another instance. Close this list and retry.");
               }

               Path path = Files.createTempFile(this.file.getParent(), "accounts-", ".tmp");

               try {
                  privatePermissions(path, false);

                  try (FileChannel filechannel = FileChannel.open(path, StandardOpenOption.WRITE)) {
                     ByteBuffer bytebuffer = ByteBuffer.wrap(abyte2);

                     while (bytebuffer.hasRemaining()) {
                        filechannel.write(bytebuffer);
                     }

                     filechannel.force(true);
                  }

                  if (this.savedDigest == null) {
                     Files.createLink(this.file, path);
                  } else {
                     Files.move(path, this.file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                  }

                  this.savedDigest = digest(abyte2);
               } finally {
                  Files.deleteIfExists(path);
               }
            }
         } catch (OverlappingFileLockException overlappingfilelockexception) {
            throw new AccountVault.Failure("Another account save is active. Retry later.");
         }
      }
   }

   private static byte[] random(int arg0) {
      byte[] abyte = new byte[arg0];
      new SecureRandom().nextBytes(abyte);
      return abyte;
   }

   private static byte[] digest(byte[] arg0) {
      try {
         return MessageDigest.getInstance("SHA-256").digest(arg0);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new IllegalStateException(nosuchalgorithmexception);
      }
   }

   private static void privatePermissions(Path arg0, boolean arg1) throws IOException {
      try {
         Files.setPosixFilePermissions(arg0, PosixFilePermissions.fromString(arg1 ? "rwx------" : "rw-------"));
      } catch (UnsupportedOperationException unsupportedoperationexception) {
      }
   }

   @Override
   public synchronized void close() {
      if (this.key != null) {
         Arrays.fill(this.key, (byte)0);
      }

      this.key = this.wrappedKey = this.savedDigest = null;
      this.entries.clear();
      this.proxies.clear();
      this.activeProxy = null;
   }

   public record Entry(UUID id, String name, JsonObject authentication) {
      public Entry(UUID id, String name, JsonObject authentication) {
         Objects.requireNonNull(id);
         if (name != null && name.matches("[A-Za-z0-9_]{1,16}")) {
            authentication = Objects.requireNonNull(authentication).deepCopy();
            if (authentication.toString().length() > 65536) {
               throw new IllegalArgumentException("Account state too large");
            } else {
               this.id = id;
               this.name = name;
               this.authentication = authentication;
            }
         } else {
            throw new IllegalArgumentException("Invalid Minecraft name");
         }
      }

      public JsonObject authentication() {
         return this.authentication.deepCopy();
      }

      public boolean token() {
         return TokenLogin.saved(this.authentication);
      }

      public Instant tokenExpiry() {
         return TokenLogin.expiresAt(this.authentication);
      }

      @Override
      public String toString() {
         return "Saved Minecraft account";
      }
   }

   public static final class Failure extends IOException {
      public Failure(String arg1) {
         super(arg1);
      }
   }

   public interface Protection {
      byte[] protect(byte[] arg1) throws IOException;

      byte[] unprotect(byte[] arg1) throws IOException;
   }
}

package lol.lunexsolutions.update;

import com.google.gson.JsonObject;
import lol.lunexsolutions.updater.Host;
import lol.lunexsolutions.updater.Identity;
import lol.lunexsolutions.updater.StrictJson;
import lol.lunexsolutions.updater.UpdateManifest;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

final class UpdateStore {
   static final String TARGET = "mods/LunexSolutions.jar";
   private final Path game;
   private final Path directory;
   private final Identity installed;
   private final Path origin;
   static final List<UpdateStore.RuntimeLease> LEASES = new ArrayList<>();

   UpdateStore(Path arg1, Path arg2, Identity arg3) throws IOException {
      this.game = arg1.toAbsolutePath().normalize();
      safeAncestors(this.game);
      if (!Files.isDirectory(this.game, LinkOption.NOFOLLOW_LINKS)) {
         throw new IOException("Game directory is unavailable");
      } else {
         this.directory = this.game.resolve("config/lunexsolutions/updates");
         this.origin = arg2 == null ? null : arg2.toAbsolutePath().normalize();
         this.installed = arg3;
         this.ensureDirectory();
      }
   }

   Path file(String arg1) throws IOException {
      if (!arg1.matches("[A-Za-z0-9._-]+")) {
         throw new IOException("Unsafe update filename");
      } else {
         safeAncestors(this.directory);
         Path path = this.directory.resolve(arg1);
         if (Files.exists(path, LinkOption.NOFOLLOW_LINKS) && !attributes(path).isRegularFile()) {
            throw new IOException("Update state is not a regular file");
         } else {
            return path;
         }
      }
   }

   static void safeAncestors(Path arg0) throws IOException {
      Path path = arg0.toAbsolutePath().normalize();
      Path path1 = path.getRoot();

      for (Path path2 : path) {
         path1 = path1.resolve(path2);
         if (Files.isSymbolicLink(path1)) {
            throw new IOException("Symbolic links are not permitted in update paths");
         }

         if (Files.exists(path1, LinkOption.NOFOLLOW_LINKS) && !path1.equals(path) && !Files.isDirectory(path1, LinkOption.NOFOLLOW_LINKS)) {
            throw new IOException("Invalid update directory ancestor");
         }
      }
   }

   private void ensureDirectory() throws IOException {
      safeAncestors(this.directory);
      Files.createDirectories(this.directory);
      safeAncestors(this.directory);
   }

   private static BasicFileAttributes attributes(Path arg0) throws IOException {
      BasicFileAttributes basicfileattributes = Files.readAttributes(arg0, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
      if (basicfileattributes.isSymbolicLink()) {
         throw new IOException("Symbolic update state");
      } else {
         return basicfileattributes;
      }
   }

   <T> T locked(UpdateStore.Work<T> arg1) throws IOException {
      Path path = this.file("update.lock");

      Object object;
      try (FileChannel filechannel = FileChannel.open(path, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS)) {
         FileLock filelock;
         try {
            filelock = filechannel.tryLock();
         } catch (OverlappingFileLockException overlappingfilelockexception) {
            throw new IOException("Another update operation is active");
         }

         if (filelock == null) {
            throw new IOException("Another update operation is active");
         }

         FileLock arg10 = filelock;

         try {
            safeAncestors(this.directory);
            object = arg1.run();
         } catch (Throwable throwable1) {
            if (filelock != null) {
               try {
                  arg10.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }
            }

            throw throwable1;
         }

         if (filelock != null) {
            filelock.close();
         }
      }

      return (T)object;
   }

   byte[] read(String arg1) throws IOException {
      Path path = this.file(arg1);
      if (!Files.exists(path, LinkOption.NOFOLLOW_LINKS)) {
         return null;
      } else {
         BasicFileAttributes basicfileattributes = attributes(path);
         if (basicfileattributes.isRegularFile() && basicfileattributes.size() <= 131072L) {
            byte[] abyte1;
            try (
               FileChannel filechannel = FileChannel.open(path, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);
               InputStream inputstream = Channels.newInputStream(filechannel);
            ) {
               byte[] abyte = inputstream.readNBytes(131073);
               if (abyte.length > 131072 || abyte.length != basicfileattributes.size()) {
                  throw new IOException("Update state changed while reading");
               }

               abyte1 = abyte;
            }

            return abyte1;
         } else {
            throw new IOException("Update state size limit");
         }
      }
   }

   JsonObject json(String arg1) throws IOException {
      byte[] abyte = this.read(arg1);
      return abyte == null ? null : StrictJson.object(abyte);
   }

   void write(String arg1, JsonObject arg2) throws IOException {
      this.write(arg1, arg2.toString().getBytes(StandardCharsets.UTF_8));
   }

   void write(String arg1, byte[] arg2) throws IOException {
      if (arg2.length > 131072) {
         throw new IOException("Update state size limit");
      } else {
         Path path = this.file(arg1);
         Path path1 = Files.createTempFile(this.directory, "state-", ".tmp");

         try {
            try (FileChannel filechannel = FileChannel.open(path1, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS)) {
               ByteBuffer bytebuffer = ByteBuffer.wrap(arg2);

               while (bytebuffer.hasRemaining()) {
                  filechannel.write(bytebuffer);
               }

               filechannel.force(true);
            }

            this.file(arg1);
            Files.move(path1, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            this.syncDirectory();
         } finally {
            Files.deleteIfExists(path1);
         }
      }
   }

   void syncDirectory() {
      try (FileChannel filechannel = FileChannel.open(this.directory, StandardOpenOption.READ)) {
         filechannel.force(true);
      } catch (UnsupportedOperationException | IOException ioexception) {
      }
   }

   void delete(String arg1) throws IOException {
      Files.deleteIfExists(this.file(arg1));
   }

   void cancelStaged() throws IOException {
      this.delete("pending.json");
      this.syncDirectory();
      this.delete("artifact.bin");
      this.delete("manifest.json");
      this.delete("download.part");
   }

   UpdateStore.Floor floor() throws IOException {
      JsonObject jsonobject = this.json("trust-state.json");
      if (jsonobject == null) {
         if (this.read("registration.json") == null
            && this.read("cached-manifest.json") == null
            && this.read("manifest.json") == null
            && this.read("pending.json") == null
            && this.read("receipt.json") == null) {
            return new UpdateStore.Floor(0L, 0L, "", "");
         } else {
            throw new IOException("Previously initialized update trust state is missing");
         }
      } else {
         StrictJson.fields(jsonobject, "schema", "authorityVersion", "sequence", "releaseId", "sha256");
         schema(jsonobject);
         long i = StrictJson.number(jsonobject, "authorityVersion", 0L, 9223372036854775807L);
         long j = StrictJson.number(jsonobject, "sequence", 0L, 9223372036854775807L);
         String s = StrictJson.string(jsonobject, "releaseId", 128);
         String s1 = StrictJson.string(jsonobject, "sha256", 64);
         if (j == 0L ? s.isEmpty() && s1.isEmpty() : s.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,127}") && s1.matches("[0-9a-f]{64}")) {
            if (j > 0L && i == 0L) {
               throw new IOException("Release sequence has no retained signing authority");
            } else {
               return new UpdateStore.Floor(i, j, s, s1);
            }
         } else {
            throw new IOException("Invalid update trust binding");
         }
      }
   }

   UpdateManifest.Verified verify(byte[] arg1, byte[] arg2, Host arg3, Instant arg4) throws IOException {
      UpdateStore.Floor updatestore$floor = this.floor();
      UpdateManifest.Verified updatemanifest$verified = UpdateManifest.verify(
         arg1, arg2, this.installed, arg3, arg4, updatestore$floor.authority(), updatestore$floor.sequence()
      );
      UpdateManifest.Release updatemanifest$release = updatemanifest$verified.release();
      if (updatemanifest$release.sequence() == updatestore$floor.sequence()
         && (!updatemanifest$release.releaseId().equals(updatestore$floor.releaseId()) || !updatemanifest$release.sha256().equals(updatestore$floor.sha256()))) {
         throw new IOException("Conflicting release AtEStateHelper retained sequence");
      } else {
         return updatemanifest$verified;
      }
   }

   void retain(UpdateManifest.Verified arg1) throws IOException {
      UpdateManifest.Release updatemanifest$release = arg1.release();
      JsonObject jsonobject = object();
      jsonobject.addProperty("authorityVersion", arg1.authorityVersion());
      jsonobject.addProperty("sequence", updatemanifest$release.sequence());
      jsonobject.addProperty("releaseId", updatemanifest$release.releaseId());
      jsonobject.addProperty("sha256", updatemanifest$release.sha256());
      this.write("trust-state.json", jsonobject);
   }

   boolean registered() throws IOException {
      JsonObject jsonobject = this.json("registration.json");
      if (jsonobject != null && this.origin != null) {
         StrictJson.fields(jsonobject, "schema", "gameDir", "target", "identity", "host");
         schema(jsonobject);
         if (StrictJson.string(jsonobject, "gameDir", 4096).equals(this.game.toString())
            && StrictJson.string(jsonobject, "target", 128).equals("mods/LunexSolutions.jar")) {
            JsonObject jsonobject1 = StrictJson.child(jsonobject, "identity");
            StrictJson.fields(jsonobject1, "product", "edition", "minecraft", "loader", "channel", "flavor", "version", "buildId");

            Identity identity;
            try {
               identity = new Identity(
                  StrictJson.string(jsonobject1, "product", 128),
                  StrictJson.string(jsonobject1, "edition", 128),
                  StrictJson.string(jsonobject1, "minecraft", 128),
                  StrictJson.string(jsonobject1, "loader", 128),
                  StrictJson.string(jsonobject1, "channel", 128),
                  StrictJson.string(jsonobject1, "flavor", 128),
                  StrictJson.string(jsonobject1, "version", 128),
                  StrictJson.string(jsonobject1, "buildId", 128)
               );
            } catch (IllegalArgumentException illegalargumentexception1) {
               throw new IOException("Invalid helper build identity", illegalargumentexception1);
            }

            JsonObject jsonobject2 = StrictJson.child(jsonobject, "host");
            StrictJson.fields(jsonobject2, "platform", "javaVersion", "loaderVersion");

            try {
               new Host(
                  StrictJson.string(jsonobject2, "platform", 32),
                  (int)StrictJson.number(jsonobject2, "javaVersion", 21L, 99L),
                  StrictJson.string(jsonobject2, "loaderVersion", 128)
               );
            } catch (IllegalArgumentException illegalargumentexception) {
               throw new IOException("Invalid helper host", illegalargumentexception);
            }

            Path path = this.game.resolve("mods/LunexSolutions.jar");
            safeAncestors(path);
            return this.installed.sameStream(identity)
               && this.installed.buildId().equals(identity.buildId())
               && this.installed.version().equals(identity.version())
               && this.origin.equals(path)
               && Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS);
         } else {
            throw new IOException("Update helper registration belongs to another instance");
         }
      } else {
         return false;
      }
   }

   boolean installable() throws IOException {
      if (this.origin == null) {
         return false;
      } else {
         try {
            if (this.registered()) {
               return true;
            }
         } catch (IOException ioexception) {
         }

         return this.game.resolve("mods").equals(this.origin.getParent())
            && this.origin.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar")
            && Files.isRegularFile(this.origin, LinkOption.NOFOLLOW_LINKS)
            && Files.isWritable(this.origin);
      }
   }

   List<String> installerCommand(Path arg1, Path arg2, String arg3) throws IOException {
      if (this.origin == null) {
         throw new IOException("Loaded client JAR is unavailable");
      } else {
         ProcessHandle processhandle = ProcessHandle.current();
         long i = processhandle.info().startInstant().orElseThrow(() -> new IOException("Cannot establish current process start time")).toEpochMilli();
         return List.of(
            arg1.toString(),
            "-jar",
            arg2.toString(),
            "apply-after-exit",
            "--game-dir",
            this.game.toString(),
            "--jar",
            this.origin.toString(),
            "--loader-version",
            arg3,
            "--pid",
            Long.toString(processhandle.pid()),
            "--started-AtEStateHelper",
            Long.toString(i)
         );
      }
   }

   void launchInstaller(byte[] arg1, Path arg2, String arg3) throws IOException {
      Path path = this.file("LunexUpdater.jar");
      Path path1 = Files.createTempFile(this.directory, "installer-", ".tmp");

      try {
         Files.write(path1, arg1);
         Files.move(path1, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
      } finally {
         Files.deleteIfExists(path1);
      }

      new ProcessBuilder(this.installerCommand(arg2, path, arg3))
         .directory(this.directory.toFile())
         .redirectErrorStream(true)
         .redirectOutput(this.file("installer.log").toFile())
         .start();
   }

   void retainCheckedAt(UpdateManifest.Release arg1, Instant arg2) throws IOException {
      JsonObject jsonobject = object();
      jsonobject.addProperty("checkedAt", arg2.getEpochSecond());
      jsonobject.addProperty("releaseId", arg1.releaseId());
      jsonobject.addProperty("sha256", arg1.sha256());
      this.write("cached-status.json", jsonobject);
   }

   long cacheCheckedAt(UpdateManifest.Release arg1, Instant arg2) throws IOException {
      JsonObject jsonobject = this.json("cached-status.json");
      if (jsonobject == null) {
         return 0L;
      } else {
         StrictJson.fields(jsonobject, "schema", "checkedAt", "releaseId", "sha256");
         schema(jsonobject);
         long i = StrictJson.number(jsonobject, "checkedAt", 1L, 9223372036854775807L);
         if (i <= arg2.getEpochSecond() + 300L
            && StrictJson.identifier(jsonobject, "releaseId").equals(arg1.releaseId())
            && StrictJson.string(jsonobject, "sha256", 64).equals(arg1.sha256())) {
            return i;
         } else {
            throw new IOException("Cached check timestamp binding mismatch");
         }
      }
   }

   UpdateStore.Receipt receipt() throws IOException {
      JsonObject jsonobject = this.json("receipt.json");
      if (jsonobject == null) {
         return null;
      } else {
         StrictJson.fields(jsonobject, "schema", "releaseId", "buildId", "version", "sha256", "installedAt", "previousBuildId");
         schema(jsonobject);
         String s = StrictJson.identifier(jsonobject, "releaseId");
         String s1 = StrictJson.identifier(jsonobject, "buildId");
         String s2 = StrictJson.string(jsonobject, "version", 128);
         String s3 = StrictJson.string(jsonobject, "sha256", 64);
         StrictJson.identifier(jsonobject, "previousBuildId");
         StrictJson.number(jsonobject, "installedAt", 1L, 9223372036854775807L);
         if (!s3.matches("[0-9a-f]{64}")) {
            throw new IOException("Invalid installation receipt");
         } else {
            return s1.equals(this.installed.buildId()) && s2.equals(this.installed.version()) ? new UpdateStore.Receipt(s, s1, s2, s3) : null;
         }
      }
   }

   void queue(UpdateManifest.Release arg1, Instant arg2) throws IOException {
      if (!this.installable()) {
         throw new IOException("This client cannot install updates in place; use the official download page");
      } else {
         JsonObject jsonobject = object();
         jsonobject.addProperty("releaseId", arg1.releaseId());
         jsonobject.addProperty("buildId", arg1.buildId());
         jsonobject.addProperty("sha256", arg1.sha256());
         jsonobject.addProperty("artifactId", arg1.artifactId());
         jsonobject.addProperty("target", "mods/LunexSolutions.jar");
         jsonobject.addProperty("approvedAt", arg2.getEpochSecond());
         this.write("pending.json", jsonobject);
      }
   }

   boolean pending(UpdateManifest.Release arg1, Instant arg2) throws IOException {
      JsonObject jsonobject = this.json("pending.json");
      if (jsonobject == null) {
         return false;
      } else {
         StrictJson.fields(jsonobject, "schema", "releaseId", "buildId", "sha256", "artifactId", "target", "approvedAt");
         schema(jsonobject);
         long i = StrictJson.number(jsonobject, "approvedAt", 1L, 9223372036854775807L);
         if (StrictJson.identifier(jsonobject, "releaseId").equals(arg1.releaseId())
            && StrictJson.identifier(jsonobject, "buildId").equals(arg1.buildId())
            && StrictJson.string(jsonobject, "sha256", 64).equals(arg1.sha256())
            && StrictJson.identifier(jsonobject, "artifactId").equals(arg1.artifactId())
            && StrictJson.string(jsonobject, "target", 128).equals("mods/LunexSolutions.jar")) {
            return this.installable() && i <= arg2.getEpochSecond() && arg2.getEpochSecond() - i < 86400L && arg2.getEpochSecond() < arg1.expiresAt();
         } else {
            throw new IOException("Queued approval does not match verified update");
         }
      }
   }

   synchronized void runtimeLease() throws IOException {
      ProcessHandle processhandle = ProcessHandle.current();
      long i = processhandle.pid();
      long j = processhandle.info().startInstant().orElseThrow(() -> new IOException("Cannot establish current process start time")).toEpochMilli();
      String s = "runtime-" + i + "-" + j;
      FileChannel filechannel = FileChannel.open(this.file(s + ".lock"), StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

      FileLock filelock;
      try {
         filelock = filechannel.tryLock();
      } catch (OverlappingFileLockException overlappingfilelockexception) {
         filechannel.close();
         throw new IOException("A runtime lease is already owned by this JVM", overlappingfilelockexception);
      }

      if (filelock == null) {
         filechannel.close();
         throw new IOException("Cannot hold runtime lease");
      } else {
         try {
            this.locked(() -> {
               JsonObject jsonobject = object();
               jsonobject.addProperty("pid", i);
               jsonobject.addProperty("startedAt", j);
               jsonobject.addProperty("buildId", this.installed.buildId());
               this.write(s + ".json", jsonobject);
               return null;
            });
            synchronized (LEASES) {
               LEASES.add(new UpdateStore.RuntimeLease(filechannel, filelock));
            }
         } catch (IOException ioexception) {
            filelock.release();
            filechannel.close();
            throw ioexception;
         }
      }
   }

   static JsonObject object() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("schema", 1);
      return jsonobject;
   }

   static void schema(JsonObject arg0) throws IOException {
      StrictJson.number(arg0, "schema", 1L, 1L);
   }

   record Floor(long authority, long sequence, String releaseId, String sha256) {
   }

   record Receipt(String releaseId, String buildId, String version, String sha256) {
   }

   private record RuntimeLease(FileChannel channel, FileLock lock) {
   }

   interface Work<T> {
      T run() throws IOException;
   }
}

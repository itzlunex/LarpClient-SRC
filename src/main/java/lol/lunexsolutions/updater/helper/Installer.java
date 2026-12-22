package lol.lunexsolutions.updater.helper;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lol.lunexsolutions.updater.ArtifactVerifier;
import lol.lunexsolutions.updater.Host;
import lol.lunexsolutions.updater.Identity;
import lol.lunexsolutions.updater.StrictJson;
import lol.lunexsolutions.updater.UpdateManifest;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AccessDeniedException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.VersionParsingException;

public final class Installer {
   private static final String TARGET = "mods/LunexSolutions.jar";
   private static final Gson JSON = new Gson();
   private static final Pattern HASH = Pattern.compile("[0-9a-f]{64}");
   private static final Pattern UUID_NAME = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}");
   private static final Pattern MARKER = Pattern.compile("runtime-([1-9][0-9]{0,18})-([1-9][0-9]{0,15})\\.(json|lock)");
   private final byte[] roots;
   private final Clock clock;
   private final Function<String, Host> hosts;
   private final Installer.ProcessProbe processes;
   private final Installer.Faults faults;

   public Installer(byte[] rootTrust) {
      this(rootTrust, Clock.systemUTC(), Host::current, Installer::processStatus, boundary -> {});
   }

   Installer(byte[] rootTrust, Clock clock, Function<String, Host> hosts, Installer.ProcessProbe processes, Installer.Faults faults) {
      this.roots = (byte[])rootTrust.clone();
      this.clock = Objects.requireNonNull(clock);
      this.hosts = Objects.requireNonNull(hosts);
      this.processes = Objects.requireNonNull(processes);
      this.faults = Objects.requireNonNull(faults);
   }

   public Installer.Result setup(Path gameDir, Path jar, String loaderVersion) throws IOException {
      return this.register(gameDir, jar, loaderVersion, false);
   }

   public Installer.Result installAfterExit(Path gameDir, Path jar, String loaderVersion, long pid, long startedAt, Duration timeout) throws IOException {
      this.waitForExit(pid, startedAt, timeout);
      Installer.Result installer$result = this.register(gameDir, jar, loaderVersion, true);
      if (installer$result == Installer.Result.RECOVERED) {
         this.register(gameDir, jar, loaderVersion, true);
      }

      Installer.Result installer$result1 = this.apply(gameDir);
      return installer$result1 == Installer.Result.RECOVERED ? this.apply(gameDir) : installer$result1;
   }

   private void waitForExit(long pid, long startedAt, Duration timeout) throws IOException {
      long i = System.nanoTime() + timeout.toNanos();

      while (true) {
         Installer.Liveness installer$liveness;
         try {
            installer$liveness = this.processes.status(pid, startedAt);
         } catch (RuntimeException runtimeexception) {
            installer$liveness = Installer.Liveness.UNKNOWN;
         }

         if (installer$liveness == Installer.Liveness.DEAD) {
            return;
         }

         if (System.nanoTime() - i >= 0L) {
            throw fail("liveness", "Minecraft did not exit in time; the update stays queued");
         }

         try {
            Thread.sleep(250L);
         } catch (InterruptedException interruptedexception) {
            Thread.currentThread().interrupt();
            throw fail("liveness", "Interrupted while waiting for Minecraft to exit");
         }
      }
   }

   private Installer.Result register(Path gameDir, Path jar, String loaderVersion, boolean adopt) throws IOException {
      Installer.Result installer$result;
      try (Installer.Context installer$context = open(gameDir, true)) {
         if (this.recover(installer$context)) {
            return Installer.Result.RECOVERED;
         }

         this.stopped(installer$context);
         Path path = jar.toAbsolutePath().normalize();
         noSymlinks(path);
         Path path1 = path.toRealPath(LinkOption.NOFOLLOW_LINKS);
         if (!path1.getParent().equals(installer$context.mods) || !path1.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar")) {
            throw fail("setup", "Select one standalone JAR directly inside this instance mods directory");
         }

         regular(installer$context, path1);
         if (!Files.isWritable(path1)) {
            throw fail("setup", "Selected JAR is read-only");
         }

         Identity identity = ArtifactVerifier.readIdentity(path1);
         Host host = this.host(loaderVersion);
         scanMods(installer$context, path1);
         if (!adopt && exists(installer$context.registration)) {
            Installer.Registration installer$registration = this.registration(installer$context);
            if (!path1.equals(installer$context.target) || !installer$registration.identity.equals(identity)) {
               throw fail("setup", "Instance is already registered to another build");
            }

            this.state(installer$context);
            pruneBackups(installer$context);
            pruneStages(installer$context);
            write(installer$context, installer$context.registration, registration(identity, host, installer$context));
            return Installer.Result.CONFIGURED;
         }

         if (!adopt && (exists(installer$context.pending) || exists(installer$context.receipt) || exists(installer$context.previous))) {
            throw fail("setup", "Existing update state needs recovery before registration");
         }

         if (exists(installer$context.state)) {
            this.state(installer$context);
         } else {
            write(installer$context, installer$context.state, zeroState());
         }

         pruneBackups(installer$context);
         pruneStages(installer$context);
         if (path1.equals(installer$context.target)) {
            this.stopped(installer$context);
            checkIdentityAndHash(installer$context, path1, identity, digest(installer$context, path1));
            write(installer$context, installer$context.registration, registration(identity, host, installer$context));
            return Installer.Result.CONFIGURED;
         }

         if (exists(installer$context.target)) {
            throw fail("setup", "Stable target name is already occupied");
         }

         Installer.Transaction installer$transaction = this.prepare(
            installer$context, "setup", path1, path1, identity, identity, host, "local-setup", digest(installer$context, path1)
         );
         this.journal(installer$context, installer$transaction, "prepared");
         this.stopped(installer$context);
         paths(installer$context);
         scanMods(installer$context, path1);
         checkIdentityAndHash(installer$context, path1, identity, installer$transaction.beforeHash);
         this.faults.hit("beforeSwap");
         atomicMove(installer$context, path1, installer$context.target);
         this.faults.hit("swapMoved");
         this.journal(installer$context, installer$transaction, "swapped");
         checkIdentityAndHash(installer$context, installer$context.target, identity, installer$transaction.afterHash);
         this.faults.hit("verified");
         this.journal(installer$context, installer$transaction, "committed");
         this.finish(installer$context, installer$transaction);
         installer$result = Installer.Result.CONFIGURED;
      }

      return installer$result;
   }

   public Installer.Result apply(Path gameDir) throws IOException {
      Installer.Result installer$result;
      try (Installer.Context installer$context = open(gameDir, false)) {
         if (this.recover(installer$context)) {
            return Installer.Result.RECOVERED;
         }

         Installer.Registration installer$registration = this.registration(installer$context);
         Installer.State installer$state = this.state(installer$context);
         this.stopped(installer$context);
         paths(installer$context);
         pruneStages(installer$context);
         scanMods(installer$context, installer$context.target);
         checkIdentityAndHash(installer$context, installer$context.target, installer$registration.identity, digest(installer$context, installer$context.target));
         if (!exists(installer$context.pending)) {
            return Installer.Result.NOTHING_QUEUED;
         }

         JsonObject jsonobject = object(installer$context, installer$context.pending);
         fields(jsonobject, "schema", "releaseId", "buildId", "sha256", "artifactId", "target", "approvedAt");
         schema(jsonobject);
         if (!string(jsonobject, "target", 64).equals("mods/LunexSolutions.jar")) {
            throw fail("approval", "Registered target mismatch");
         }

         long i = number(jsonobject, "approvedAt", 1L, 9007199254740991L);
         long j = this.clock.instant().getEpochSecond();
         if (i > j || j - i >= 86400L) {
            throw fail("approval", "Approval expired or clock moved backwards; approve this release again");
         }

         Host host = this.host(installer$registration.host.loaderVersion());
         UpdateManifest.Verified updatemanifest$verified = UpdateManifest.verify(
            read(installer$context, installer$context.manifest, 131072),
            this.roots,
            installer$registration.identity,
            host,
            this.clock.instant(),
            installer$state.authorityVersion,
            installer$state.sequence
         );
         UpdateManifest.Release updatemanifest$release = updatemanifest$verified.release();
         if (!identifier(jsonobject, "releaseId").equals(updatemanifest$release.releaseId())
            || !identifier(jsonobject, "buildId").equals(updatemanifest$release.buildId())
            || !hash(jsonobject, "sha256").equals(updatemanifest$release.sha256())
            || !identifier(jsonobject, "artifactId").equals(updatemanifest$release.artifactId())) {
            throw fail("approval", "Approval does not match the signed release");
         }

         if (i < updatemanifest$release.issuedAt() || i >= updatemanifest$release.expiresAt()) {
            throw fail("approval", "Approval is outside the release validity period");
         }

         if (installer$state.sequence == updatemanifest$release.sequence()
            && (!installer$state.releaseId.equals(updatemanifest$release.releaseId()) || !installer$state.sha256.equals(updatemanifest$release.sha256()))) {
            throw fail("trust", "Conflicting release AtEStateHelper the retained sequence");
         }

         if (installer$registration.identity.buildId().equals(updatemanifest$release.buildId())) {
            throw fail("approval", "This build is already installed");
         }

         try {
            if (Version.parse(updatemanifest$release.version()).compareTo(Version.parse(installer$registration.identity.version())) <= 0) {
               throw fail("approval", "Automatic installation requires a newer release version; use explicit local restore for recovery");
            }
         } catch (VersionParsingException versionparsingexception) {
            throw fail("approval", "Cannot establish release version ordering");
         }

         ArtifactVerifier.verify(regular(installer$context, installer$context.artifact), updatemanifest$release, host);
         write(installer$context, installer$context.state, trustState(updatemanifest$verified.authorityVersion(), updatemanifest$release));
         Installer.Transaction installer$transaction = this.prepare(
            installer$context,
            "apply",
            installer$context.target,
            installer$context.artifact,
            installer$registration.identity,
            updatemanifest$release.identity(),
            host,
            updatemanifest$release.releaseId(),
            updatemanifest$release.sha256()
         );
         this.journal(installer$context, installer$transaction, "prepared");
         this.stopped(installer$context);
         paths(installer$context);
         scanMods(installer$context, installer$context.target);
         checkIdentityAndHash(installer$context, installer$context.target, installer$registration.identity, installer$transaction.beforeHash);
         ArtifactVerifier.verify(regular(installer$context, stage(installer$context, installer$transaction)), updatemanifest$release, host);
         j = this.clock.instant().getEpochSecond();
         if (j < i || j - i >= 86400L || j >= updatemanifest$release.expiresAt()) {
            throw fail("approval", "Approval expired before commit");
         }

         this.faults.hit("beforeSwap");
         atomicMove(installer$context, stage(installer$context, installer$transaction), installer$context.target);
         this.faults.hit("swapMoved");
         this.journal(installer$context, installer$transaction, "swapped");
         ArtifactVerifier.verify(regular(installer$context, installer$context.target), updatemanifest$release, host);
         this.faults.hit("verified");
         this.journal(installer$context, installer$transaction, "committed");
         this.finish(installer$context, installer$transaction);
         installer$result = Installer.Result.INSTALLED;
      }

      return installer$result;
   }

   public Installer.Result restore(Path gameDir) throws IOException {
      Installer.Result installer$result;
      try (Installer.Context installer$context = open(gameDir, false)) {
         if (this.recover(installer$context)) {
            return Installer.Result.RECOVERED;
         }

         Installer.Registration installer$registration = this.registration(installer$context);
         this.state(installer$context);
         this.stopped(installer$context);
         paths(installer$context);
         pruneStages(installer$context);
         scanMods(installer$context, installer$context.target);
         JsonObject jsonobject = object(installer$context, installer$context.previous);
         fields(jsonobject, "schema", "backup", "sha256", "identity");
         schema(jsonobject);
         String s = backupName(jsonobject, "backup");
         Identity identity = identity(StrictJson.child(jsonobject, "identity"));
         if (!identity.sameStream(installer$registration.identity)) {
            throw fail("restore", "Local backup stream mismatch");
         }

         Path path = installer$context.backups.resolve(s);
         checkIdentityAndHash(installer$context, path, identity, hash(jsonobject, "sha256"));
         Host host = this.host(installer$registration.host.loaderVersion());
         Installer.Transaction installer$transaction = this.prepare(
            installer$context,
            "restore",
            installer$context.target,
            path,
            installer$registration.identity,
            identity,
            host,
            "local-restore",
            hash(jsonobject, "sha256")
         );
         this.journal(installer$context, installer$transaction, "prepared");
         this.stopped(installer$context);
         paths(installer$context);
         scanMods(installer$context, installer$context.target);
         checkIdentityAndHash(installer$context, installer$context.target, installer$registration.identity, installer$transaction.beforeHash);
         checkIdentityAndHash(installer$context, stage(installer$context, installer$transaction), identity, installer$transaction.afterHash);
         this.faults.hit("beforeSwap");
         atomicMove(installer$context, stage(installer$context, installer$transaction), installer$context.target);
         this.faults.hit("swapMoved");
         this.journal(installer$context, installer$transaction, "swapped");
         checkIdentityAndHash(installer$context, installer$context.target, identity, installer$transaction.afterHash);
         this.faults.hit("verified");
         this.journal(installer$context, installer$transaction, "committed");
         this.finish(installer$context, installer$transaction);
         installer$result = Installer.Result.RESTORED;
      }

      return installer$result;
   }

   private Installer.Transaction prepare(
      Installer.Context c, String kind, Path source, Path candidate, Identity before, Identity after, Host host, String releaseId, String afterHash
   ) throws IOException {
      String s = UUID.randomUUID().toString();
      String s1 = s + ".jar";
      String s2 = ".LunexSolutions." + s + ".stage";
      String s3 = digest(c, source);
      checkIdentityAndHash(c, source, before, s3);
      this.copy(c, source, c.backups.resolve(s1));
      checkIdentityAndHash(c, c.backups.resolve(s1), before, s3);
      this.faults.hit("backup");
      if (!kind.equals("setup")) {
         this.copy(c, candidate, c.mods.resolve(s2));
         checkIdentityAndHash(c, c.mods.resolve(s2), after, afterHash);
         this.faults.hit("stage");
      }

      return new Installer.Transaction(
         kind, "prepared", source.getFileName().toString(), s1, s2, s3, afterHash, before, after, host, releaseId, this.clock.instant().getEpochSecond()
      );
   }

   private void journal(Installer.Context c, Installer.Transaction t, String phase) throws IOException {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("schema", 1);
      jsonobject.addProperty("kind", t.kind);
      jsonobject.addProperty("phase", phase);
      jsonobject.addProperty("source", t.source);
      jsonobject.addProperty("backup", t.backup);
      jsonobject.addProperty("stage", t.stage);
      jsonobject.addProperty("beforeHash", t.beforeHash);
      jsonobject.addProperty("afterHash", t.afterHash);
      jsonobject.add("before", identity(t.before));
      jsonobject.add("after", identity(t.after));
      jsonobject.add("host", host(t.host));
      jsonobject.addProperty("releaseId", t.releaseId);
      jsonobject.addProperty("installedAt", t.installedAt);
      write(c, c.journal, jsonobject);
      report(c, t, phase);
      this.faults.hit(phase);
   }

   private Installer.Transaction transaction(Installer.Context c) throws IOException {
      JsonObject jsonobject = object(c, c.journal);
      fields(
         jsonobject, "schema", "kind", "phase", "source", "backup", "stage", "beforeHash", "afterHash", "before", "after", "host", "releaseId", "installedAt"
      );
      schema(jsonobject);
      String s = string(jsonobject, "kind", 16);
      String s1 = string(jsonobject, "phase", 16);
      String s2 = string(jsonobject, "source", 255);
      String s3 = string(jsonobject, "stage", 128);
      if (Set.of("setup", "apply", "restore").contains(s)
         && Set.of("prepared", "swapped", "committed").contains(s1)
         && !s2.contains("/")
         && !s2.contains("\\")
         && !s2.equals(".")
         && !s2.equals("..")
         && s2.indexOf(58) < 0
         && s2.toLowerCase(Locale.ROOT).endsWith(".jar")
         && (s.equals("setup") || s2.equals("LunexSolutions.jar"))
         && s3.length() == 54
         && s3.startsWith(".LunexSolutions.")
         && s3.endsWith(".stage")
         && UUID_NAME.matcher(s3.substring(12, s3.length() - 6)).matches()) {
         Identity identity = identity(StrictJson.child(jsonobject, "before"));
         Identity identity1 = identity(StrictJson.child(jsonobject, "after"));
         if (!identity.sameStream(identity1) || s.equals("setup") && !identity.equals(identity1)) {
            throw fail("recovery", "Transaction stream mismatch");
         } else {
            return new Installer.Transaction(
               s,
               s1,
               s2,
               backupName(jsonobject, "backup"),
               s3,
               hash(jsonobject, "beforeHash"),
               hash(jsonobject, "afterHash"),
               identity,
               identity1,
               host(StrictJson.child(jsonobject, "host")),
               identifier(jsonobject, "releaseId"),
               number(jsonobject, "installedAt", 1L, 9007199254740991L)
            );
         }
      } else {
         throw fail("recovery", "Invalid transaction paths or stage");
      }
   }

   private boolean recover(Installer.Context c) throws IOException {
      if (!exists(c.journal)) {
         return false;
      } else {
         Installer.Transaction installer$transaction = this.transaction(c);
         this.state(c);
         this.stopped(c);
         paths(c);
         Path path = c.backups.resolve(installer$transaction.backup);
         checkIdentityAndHash(c, path, installer$transaction.before, installer$transaction.beforeHash);
         if (installer$transaction.phase.equals("committed")) {
            scanMods(c, c.target);
            checkIdentityAndHash(c, c.target, installer$transaction.after, installer$transaction.afterHash);
            this.finish(c, installer$transaction);
            return true;
         } else {
            if (installer$transaction.kind.equals("setup")) {
               Path path1 = c.mods.resolve(installer$transaction.source);
               if (exists(path1)) {
                  checkIdentityAndHash(c, path1, installer$transaction.before, installer$transaction.beforeHash);
                  if (exists(c.target)) {
                     throw fail("recovery", "Both migration names exist; resolve the collision manually");
                  }
               } else {
                  checkIdentityAndHash(c, c.target, installer$transaction.after, installer$transaction.afterHash);
                  this.stopped(c);
                  atomicMove(c, c.target, path1);
               }
            } else {
               scanMods(c, c.target);
               if (exists(c.target)) {
                  String s = digest(c, c.target);
                  if (!s.equals(installer$transaction.beforeHash) && !s.equals(installer$transaction.afterHash)) {
                     throw fail("recovery", "Installed bytes changed outside the interrupted transaction");
                  }
               }

               Path path2 = stage(c, installer$transaction);
               remove(c, path2);
               this.copy(c, path, path2);
               checkIdentityAndHash(c, path2, installer$transaction.before, installer$transaction.beforeHash);
               this.stopped(c);
               atomicMove(c, path2, c.target);
               write(c, c.registration, registration(installer$transaction.before, installer$transaction.host, c));
            }

            remove(c, stage(c, installer$transaction));
            report(c, installer$transaction, "recovered-previous");
            remove(c, c.journal);
            forceDirectory(c.data);
            pruneBackups(c);
            pruneStages(c);
            return true;
         }
      }
   }

   private void finish(Installer.Context c, Installer.Transaction t) throws IOException {
      checkIdentityAndHash(c, c.target, t.after, t.afterHash);
      write(c, c.registration, registration(t.after, t.host, c));
      this.faults.hit("registration");
      if (!t.kind.equals("setup")) {
         JsonObject jsonobject = new JsonObject();
         jsonobject.addProperty("schema", 1);
         jsonobject.addProperty("backup", t.backup);
         jsonobject.addProperty("sha256", t.beforeHash);
         jsonobject.add("identity", identity(t.before));
         write(c, c.previous, jsonobject);
         this.faults.hit("previous");
         JsonObject jsonobject1 = new JsonObject();
         jsonobject1.addProperty("schema", 1);
         jsonobject1.addProperty("releaseId", t.releaseId);
         jsonobject1.addProperty("buildId", t.after.buildId());
         jsonobject1.addProperty("version", t.after.version());
         jsonobject1.addProperty("sha256", t.afterHash);
         jsonobject1.addProperty("installedAt", t.installedAt);
         jsonobject1.addProperty("previousBuildId", t.before.buildId());
         write(c, c.receipt, jsonobject1);
         this.faults.hit("receipt");
         remove(c, c.pending);
         this.faults.hit("cleanupPending");
         remove(c, c.artifact);
         remove(c, c.manifest);
         this.faults.hit("cleanupDownloads");
      }

      remove(c, stage(c, t));
      this.faults.hit("cleanupStage");
      report(c, t, "complete");
      remove(c, c.journal);
      this.faults.hit("journalRemoved");
      pruneBackups(c);
      pruneStages(c);
   }

   private static Path stage(Installer.Context c, Installer.Transaction t) {
      return c.mods.resolve(t.stage);
   }

   private static void report(Installer.Context c, Installer.Transaction t, String stage) throws IOException {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("schema", 1);
      jsonobject.addProperty("stage", stage);
      jsonobject.addProperty("operation", t.kind);
      jsonobject.addProperty("buildId", t.after.buildId());
      jsonobject.addProperty("version", t.after.version());
      jsonobject.addProperty("sha256", t.afterHash);
      write(c, c.data.resolve("helper-report.json"), jsonobject);
   }

   private static void pruneStages(Installer.Context c) throws IOException {
      int i = 0;

      try (DirectoryStream<Path> directorystream = Files.newDirectoryStream(c.mods, ".LunexSolutions.*.stage")) {
         for (Path path : directorystream) {
            if (++i > 4096) {
               throw fail("stage", "Stage directory inspection limit");
            }

            String s = path.getFileName().toString();
            if (s.length() == 54 && UUID_NAME.matcher(s.substring(12, s.length() - 6)).matches()) {
               remove(c, path);
            }
         }
      }
   }

   private static void pruneBackups(Installer.Context c) throws IOException {
      String s = "";
      if (exists(c.previous)) {
         JsonObject jsonobject = object(c, c.previous);
         fields(jsonobject, "schema", "backup", "sha256", "identity");
         schema(jsonobject);
         s = backupName(jsonobject, "backup");
      }

      int i = 0;

      try (DirectoryStream<Path> directorystream = Files.newDirectoryStream(c.backups)) {
         for (Path path : directorystream) {
            if (++i > 4096) {
               throw fail("backup", "Backup directory inspection limit");
            }

            String s1 = path.getFileName().toString();
            if (s1.endsWith(".jar") && UUID_NAME.matcher(s1.substring(0, s1.length() - 4)).matches() && !s1.equals(s)) {
               remove(c, path);
            }
         }
      }
   }

   private Installer.Registration registration(Installer.Context c) throws IOException {
      JsonObject jsonobject = object(c, c.registration);
      fields(jsonobject, "schema", "gameDir", "target", "identity", "host");
      schema(jsonobject);
      if (string(jsonobject, "gameDir", 16384).equals(c.game.toString()) && string(jsonobject, "target", 64).equals("mods/LunexSolutions.jar")) {
         return new Installer.Registration(identity(StrictJson.child(jsonobject, "identity")), host(StrictJson.child(jsonobject, "host")));
      } else {
         throw fail("registration", "Registration belongs to another instance or target");
      }
   }

   private Installer.State state(Installer.Context c) throws IOException {
      JsonObject jsonobject = object(c, c.state);
      fields(jsonobject, "schema", "authorityVersion", "sequence", "releaseId", "sha256");
      schema(jsonobject);
      long i = number(jsonobject, "authorityVersion", 0L, 9007199254740991L);
      long j = number(jsonobject, "sequence", 0L, 9007199254740991L);
      String s = string(jsonobject, "releaseId", 128);
      String s1 = string(jsonobject, "sha256", 64);
      if (j == 0L ? i != 0L || !s.isEmpty() || !s1.isEmpty() : i == 0L || !s.matches("[A-Za-z0-9][A-Za-z0-9._-]{0,127}") || !HASH.matcher(s1).matches()) {
         throw fail("trust", "Corrupt retained release floor; do not reset update state");
      } else {
         return new Installer.State(i, j, s, s1);
      }
   }

   private static JsonObject zeroState() {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("schema", 1);
      jsonobject.addProperty("authorityVersion", 0);
      jsonobject.addProperty("sequence", 0);
      jsonobject.addProperty("releaseId", "");
      jsonobject.addProperty("sha256", "");
      return jsonobject;
   }

   private static JsonObject trustState(long authority, UpdateManifest.Release release) {
      JsonObject jsonobject = zeroState();
      jsonobject.addProperty("authorityVersion", authority);
      jsonobject.addProperty("sequence", release.sequence());
      jsonobject.addProperty("releaseId", release.releaseId());
      jsonobject.addProperty("sha256", release.sha256());
      return jsonobject;
   }

   private static JsonObject registration(Identity identity, Host host, Installer.Context c) {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("schema", 1);
      jsonobject.addProperty("gameDir", c.game.toString());
      jsonobject.addProperty("target", "mods/LunexSolutions.jar");
      jsonobject.add("identity", identity(identity));
      jsonobject.add("host", host(host));
      return jsonobject;
   }

   private Host host(String loader) throws IOException {
      try {
         Host host = this.hosts.apply(loader);
         if (host.platform().equals("other")) {
            throw fail("host", "Helper supports only Linux x64 and Windows x64");
         } else {
            return host;
         }
      } catch (IllegalArgumentException illegalargumentexception) {
         throw fail("host", "Invalid loader or Java version");
      }
   }

   private static JsonObject identity(Identity i) {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("product", i.product());
      jsonobject.addProperty("edition", i.edition());
      jsonobject.addProperty("minecraft", i.minecraft());
      jsonobject.addProperty("loader", i.loader());
      jsonobject.addProperty("channel", i.channel());
      jsonobject.addProperty("flavor", i.flavor());
      jsonobject.addProperty("version", i.version());
      jsonobject.addProperty("buildId", i.buildId());
      return jsonobject;
   }

   private static Identity identity(JsonObject j) throws IOException {
      fields(j, "product", "edition", "minecraft", "loader", "channel", "flavor", "version", "buildId");

      try {
         return new Identity(
            identifier(j, "product"),
            identifier(j, "edition"),
            identifier(j, "minecraft"),
            identifier(j, "loader"),
            identifier(j, "channel"),
            identifier(j, "flavor"),
            string(j, "version", 128),
            identifier(j, "buildId")
         );
      } catch (IllegalArgumentException illegalargumentexception) {
         throw fail("identity", "Invalid stored build identity");
      }
   }

   private static JsonObject host(Host host) {
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("platform", host.platform());
      jsonobject.addProperty("javaVersion", host.javaVersion());
      jsonobject.addProperty("loaderVersion", host.loaderVersion());
      return jsonobject;
   }

   private static Host host(JsonObject j) throws IOException {
      fields(j, "platform", "javaVersion", "loaderVersion");

      try {
         return new Host(string(j, "platform", 32), (int)number(j, "javaVersion", 21L, 99L), string(j, "loaderVersion", 128));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw fail("host", "Invalid registered host");
      }
   }

   private static String backupName(JsonObject object, String field) throws IOException {
      String s = string(object, field, 64);
      if (s.endsWith(".jar") && UUID_NAME.matcher(s.substring(0, s.length() - 4)).matches()) {
         return s;
      } else {
         throw fail("backup", "Invalid backup name");
      }
   }

   private static JsonObject object(Installer.Context c, Path path) throws IOException {
      return StrictJson.object(read(c, path, 131072));
   }

   private static void fields(JsonObject j, String... fields) throws IOException {
      StrictJson.fields(j, fields);
   }

   private static String string(JsonObject j, String field, int max) throws IOException {
      return StrictJson.string(j, field, max);
   }

   private static long number(JsonObject j, String field, long min, long max) throws IOException {
      return StrictJson.number(j, field, min, max);
   }

   private static String identifier(JsonObject j, String field) throws IOException {
      return StrictJson.identifier(j, field);
   }

   private static void schema(JsonObject j) throws IOException {
      number(j, "schema", 1L, 1L);
   }

   private static String hash(JsonObject j, String field) throws IOException {
      String s = string(j, field, 64);
      if (!HASH.matcher(s).matches()) {
         throw fail("hash", "Invalid stored digest");
      } else {
         return s;
      }
   }

   private static Installer.Liveness processStatus(long pid, long startedAt) {
      try {
         Optional<ProcessHandle> optional = ProcessHandle.of(pid);
         if (!optional.isEmpty() && optional.get().isAlive()) {
            Optional<Instant> optional1 = optional.get().info().startInstant();
            if (optional1.isEmpty()) {
               return Installer.Liveness.UNKNOWN;
            } else {
               return optional1.get().toEpochMilli() == startedAt ? Installer.Liveness.ALIVE : Installer.Liveness.DEAD;
            }
         } else {
            return Installer.Liveness.DEAD;
         }
      } catch (RuntimeException runtimeexception) {
         return Installer.Liveness.UNKNOWN;
      }
   }

   private void stopped(Installer.Context c) throws IOException {
      Set<String> set = new HashSet<>();
      int i = 0;

      try (DirectoryStream<Path> directorystream = Files.newDirectoryStream(c.data)) {
         for (Path path : directorystream) {
            if (++i > 4096) {
               throw fail("liveness", "Too many update state files");
            }

            String s = path.getFileName().toString();
            if (s.startsWith("runtime-")) {
               Matcher matcher = MARKER.matcher(s);
               if (!matcher.matches()) {
                  throw fail("liveness", "Unrecognized runtime lease file");
               }

               set.add(s.substring(0, s.lastIndexOf(46)));
            }
         }
      }

      for (String s1 : set) {
         Matcher matcher1 = MARKER.matcher(s1 + ".json");
         if (!matcher1.matches()) {
            throw fail("liveness", "Invalid runtime lease");
         }

         long j;
         long k;
         try {
            j = Long.parseLong(matcher1.group(1));
            k = Long.parseLong(matcher1.group(2));
         } catch (NumberFormatException numberformatexception) {
            throw fail("liveness", "Invalid runtime process identity");
         }

         Path path1 = c.data.resolve(s1 + ".json");
         Path path2 = c.data.resolve(s1 + ".lock");
         if (exists(path1)) {
            JsonObject jsonobject = object(c, path1);
            fields(jsonobject, "schema", "pid", "startedAt", "buildId");
            schema(jsonobject);
            if (number(jsonobject, "pid", 1L, 9007199254740991L) != j || number(jsonobject, "startedAt", 1L, 9007199254740991L) != k) {
               throw fail("liveness", "Runtime lease filename does not match process identity");
            }

            identifier(jsonobject, "buildId");
         }

         Installer.Liveness installer$liveness;
         try {
            installer$liveness = this.processes.status(j, k);
         } catch (RuntimeException runtimeexception) {
            installer$liveness = Installer.Liveness.UNKNOWN;
         }

         if (installer$liveness != Installer.Liveness.DEAD) {
            throw fail(
               "liveness", installer$liveness == Installer.Liveness.ALIVE ? "Minecraft process is still running" : "Cannot establish runtime process liveness"
            );
         }

         if (exists(path2)) {
            regular(c, path2);

            try (
               FileChannel filechannel = FileChannel.open(path2, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);
               FileLock filelock = tryLock(filechannel);
            ) {
               if (filelock == null) {
                  throw fail("liveness", "Runtime lease is still held");
               }

               remove(c, path1);
            }

            remove(c, path2);
         } else {
            remove(c, path1);
         }
      }
   }

   private static FileLock tryLock(FileChannel channel) throws IOException {
      try {
         return channel.tryLock();
      } catch (OverlappingFileLockException overlappingfilelockexception) {
         return null;
      }
   }

   private static Installer.Context open(Path directory, boolean setup) throws IOException {
      Path path = directory.toAbsolutePath().normalize();
      noSymlinks(path);
      directory(path);
      path = path.toRealPath();
      noSymlinks(path);
      UserPrincipal userprincipal = Files.getOwner(path, LinkOption.NOFOLLOW_LINKS);
      Path path1 = path.resolve("mods");
      directory(path1);
      owned(path1, userprincipal);
      if (Files.isWritable(path) && Files.isWritable(path1)) {
         Path path2 = path.resolve("config/lunexsolutions/updates");
         if (setup) {
            for (Path path3 : List.of(path.resolve("config"), path.resolve("config/lunexsolutions"), path2)) {
               if (!exists(path3)) {
                  Files.createDirectory(path3);
               }

               directory(path3);
               owned(path3, userprincipal);
            }
         } else {
            noSymlinks(path2);
            directory(path2);
            owned(path2, userprincipal);
         }

         Path path4 = path2.resolve("update.lock");
         if (exists(path4)) {
            regular(path4);
            owned(path4, userprincipal);
         }

         FileChannel filechannel = FileChannel.open(path4, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);
         FileLock filelock = null;

         try {
            regular(path4);
            owned(path4, userprincipal);
            filelock = tryLock(filechannel);
            if (filelock == null) {
               throw fail("lock", "Another update operation is active");
            } else {
               Installer.Context installer$context = new Installer.Context(path, userprincipal, filechannel, filelock);
               paths(installer$context);
               if (!exists(installer$context.backups)) {
                  Files.createDirectory(installer$context.backups);
               }

               directory(installer$context.backups);
               owned(installer$context.backups, userprincipal);
               if (!Files.getFileStore(path1).equals(Files.getFileStore(installer$context.data))) {
                  throw fail("paths", "Instance update storage must share the mods filesystem");
               } else {
                  return installer$context;
               }
            }
         } catch (RuntimeException | IOException ioexception) {
            if (filelock != null) {
               filelock.close();
            }

            filechannel.close();
            throw ioexception;
         }
      } else {
         throw fail("paths", "Instance or mods directory is not writable");
      }
   }

   private static void paths(Installer.Context c) throws IOException {
      for (Path path : List.of(c.game, c.mods, c.game.resolve("config"), c.game.resolve("config/lunexsolutions"), c.data)) {
         directory(path);
         owned(path, c.owner);
      }

      if (exists(c.backups)) {
         directory(c.backups);
         owned(c.backups, c.owner);
      }

      if (!c.game.toRealPath(LinkOption.NOFOLLOW_LINKS).equals(c.game)) {
         throw fail("paths", "Instance canonical path changed");
      }
   }

   private static boolean exists(Path path) throws IOException {
      try {
         Files.readAttributes(path, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
         return true;
      } catch (NoSuchFileException nosuchfileexception) {
         return false;
      }
   }

   private static void noSymlinks(Path path) throws IOException {
      Path pathx = path.toAbsolutePath().normalize();
      Path path1 = pathx.getRoot();

      for (Path path2 : pathx) {
         path1 = path1.resolve(path2);
         BasicFileAttributes basicfileattributes = Files.readAttributes(path1, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
         if (basicfileattributes.isSymbolicLink() || basicfileattributes.isOther()) {
            throw fail("paths", "Symlink or special filesystem path refused");
         }
      }
   }

   private static void directory(Path path) throws IOException {
      noSymlinks(path);
      if (!Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)) {
         throw fail("paths", "Expected an instance directory");
      }
   }

   private static void owned(Path path, UserPrincipal expected) throws IOException {
      if (!Files.getOwner(path, LinkOption.NOFOLLOW_LINKS).equals(expected)) {
         throw fail("paths", "Instance files have inconsistent ownership");
      } else {
         try {
            Set<PosixFilePermission> set = Files.getPosixFilePermissions(path, LinkOption.NOFOLLOW_LINKS);
            if (set.contains(PosixFilePermission.GROUP_WRITE) || set.contains(PosixFilePermission.OTHERS_WRITE)) {
               throw fail("paths", "Instance update paths must not be writable by other users");
            }
         } catch (UnsupportedOperationException unsupportedoperationexception) {
         }
      }
   }

   private static Path regular(Installer.Context c, Path path) throws IOException {
      regular(path);
      owned(path, c.owner);
      return path;
   }

   private static void regular(Path path) throws IOException {
      noSymlinks(path);
      if (!Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS)) {
         throw fail("paths", "Expected a regular owned file");
      } else {
         try {
            if (Files.getAttribute(path, "unix:nlink", LinkOption.NOFOLLOW_LINKS) instanceof Number number && number.longValue() != 1L) {
               throw fail("paths", "Hard-linked instance files refused");
            }
         } catch (UnsupportedOperationException unsupportedoperationexception) {
         }
      }
   }

   private static byte[] read(Installer.Context c, Path path, int limit) throws IOException {
      regular(c, path);

      byte[] abyte;
      try (FileChannel filechannel = FileChannel.open(path, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS)) {
         if (filechannel.size() > limit) {
            throw fail("state", "Update state file exceeds its size limit");
         }

         ByteBuffer bytebuffer = ByteBuffer.allocate(limit + 1);

         while (filechannel.read(bytebuffer) != -1 && bytebuffer.hasRemaining()) {
         }

         if (bytebuffer.position() > limit) {
            throw fail("state", "Update state file grew past its size limit");
         }

         abyte = Arrays.copyOf(bytebuffer.array(), bytebuffer.position());
      }

      return abyte;
   }

   private static void write(Installer.Context c, Path path, JsonObject value) throws IOException {
      directory(path.getParent());
      owned(path.getParent(), c.owner);
      if (exists(path)) {
         regular(c, path);
      }

      byte[] abyte = JSON.toJson(value).getBytes(StandardCharsets.UTF_8);
      if (abyte.length > 131072) {
         throw fail("state", "Update state file exceeds its size limit");
      } else {
         Path pathx = Files.createTempFile(path.getParent(), ".lunex-state-", ".tmp");

         try {
            regular(c, pathx);

            try (FileChannel filechannel = FileChannel.open(pathx, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS)) {
               ByteBuffer bytebuffer = ByteBuffer.wrap(abyte);

               while (bytebuffer.hasRemaining()) {
                  filechannel.write(bytebuffer);
               }

               filechannel.force(true);
            }

            atomicMove(c, pathx, path);
         } finally {
            Files.deleteIfExists(pathx);
         }
      }
   }

   private void copy(Installer.Context c, Path source, Path target) throws IOException {
      regular(c, source);
      directory(target.getParent());
      owned(target.getParent(), c.owner);
      if (exists(target)) {
         throw fail("stage", "Transaction file name collision");
      } else {
         try (
            FileChannel filechannel = FileChannel.open(source, StandardOpenOption.READ, LinkOption.NOFOLLOW_LINKS);
            FileChannel filechannel1 = FileChannel.open(target, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);
         ) {
            long i = filechannel.size();
            if (i < 1L || i > 134217728L) {
               throw fail("stage", "Artifact size limit");
            }

            ByteBuffer bytebuffer = ByteBuffer.allocate(65536);
            long j = 0L;

            while (filechannel.read(bytebuffer) != -1) {
               bytebuffer.flip();
               j += bytebuffer.remaining();
               if (j > i) {
                  throw fail("stage", "Artifact changed while staging");
               }

               while (bytebuffer.hasRemaining()) {
                  filechannel1.write(bytebuffer);
               }

               this.faults.hit("copyChunk");
               bytebuffer.clear();
            }

            if (j != i) {
               throw fail("stage", "Artifact changed while staging");
            }

            filechannel1.force(true);
         }

         regular(c, target);
         forceDirectory(target.getParent());
      }
   }

   private static void atomicMove(Installer.Context c, Path source, Path target) throws IOException {
      regular(c, source);
      directory(target.getParent());
      owned(target.getParent(), c.owner);
      if (exists(target)) {
         regular(c, target);
         if (!Files.isWritable(target)) {
            throw fail("swap", "Existing target is read-only");
         }
      }

      try {
         Files.move(source, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
      } catch (AtomicMoveNotSupportedException atomicmovenotsupportedexception) {
         throw fail("swap", "Atomic replacement unsupported; existing installation retained");
      }

      forceDirectory(target.getParent());
      if (!source.getParent().equals(target.getParent())) {
         forceDirectory(source.getParent());
      }
   }

   private static void remove(Installer.Context c, Path path) throws IOException {
      if (exists(path)) {
         regular(c, path);
         Files.delete(path);
         forceDirectory(path.getParent());
      }
   }

   private static void forceDirectory(Path path) throws IOException {
      try (FileChannel filechannel = FileChannel.open(path, StandardOpenOption.READ)) {
         filechannel.force(true);
      } catch (UnsupportedOperationException unsupportedoperationexception) {
      } catch (FileSystemException filesystemexception) {
         if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows")) {
            throw filesystemexception;
         }
      }
   }

   private static String digest(Installer.Context c, Path file) throws IOException {
      regular(c, file);

      try {
         MessageDigest messagedigest = MessageDigest.getInstance("SHA-256");

         try (InputStream inputstream = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
            byte[] abyte = new byte[65536];
            long i = 0L;

            int j;
            while ((j = inputstream.read(abyte)) != -1) {
               i += j;
               if (i > 134217728L) {
                  throw fail("hash", "Artifact exceeds size limit");
               }

               messagedigest.update(abyte, 0, j);
            }
         }

         return HexFormat.of().formatHex(messagedigest.digest());
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new IOException("SHA-256 unavailable", nosuchalgorithmexception);
      }
   }

   private static void checkIdentityAndHash(Installer.Context c, Path path, Identity identity, String expectedHash) throws IOException {
      regular(c, path);
      if (!digest(c, path).equals(expectedHash) || !ArtifactVerifier.readIdentity(path).equals(identity)) {
         throw fail("verification", "Owned JAR identity or hash mismatch");
      }
   }

   private static void scanMods(Installer.Context c, Path allowed) throws IOException {
      int i = 0;
      int j = 0;
      long k = 0L;

      try {
         try (Stream<Path> stream = Files.walk(c.mods, 8)) {
            Iterator<Path> iterator = stream.iterator();

            while (iterator.hasNext()) {
               Path path = iterator.next();
               if (++i > 8192) {
                  throw fail("duplicates", "Mods directory inspection limit");
               }

               if (!path.equals(c.mods)) {
                  if (Files.isSymbolicLink(path)) {
                     throw fail("duplicates", "Symlink in mods directory refused");
                  }

                  if (Files.isDirectory(path, LinkOption.NOFOLLOW_LINKS)) {
                     if (c.mods.relativize(path).getNameCount() == 8) {
                        throw fail("duplicates", "Mods directory depth limit");
                     }
                  } else if (path.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".jar") && !path.equals(allowed)) {
                     regular(c, path);
                     long l = Files.size(path);
                     k += l;
                     if (++j > 512 || k > 2147483648L) {
                        throw fail("duplicates", "Neighboring archive inventory limit; use manual installation");
                     }

                     if (l > 134217728L) {
                        throw fail("duplicates", "Cannot inspect oversized neighboring JAR");
                     }

                     if (ArtifactVerifier.containsOwnedMod(path)) {
                        throw fail("duplicates", "Duplicate or nested lunex mod; remove the ambiguity manually");
                     }
                  }
               }
            }
         }
      } catch (UncheckedIOException uncheckedioexception) {
         throw fail("duplicates", "Cannot establish complete mods inventory");
      }
   }

   private static IOException fail(String stage, String message) {
      return new Installer.HelperFailure(stage + ": " + message);
   }

   static String safeMessage(Exception failure) {
      if (failure instanceof Installer.HelperFailure) {
         return failure.getMessage();
      } else if (failure instanceof NoSuchFileException) {
         return "state: Required instance or update file missing. Run setup for this instance or download and approve again.";
      } else if (failure instanceof AccessDeniedException) {
         return "filesystem: Permission or sharing lock refused the operation. Existing backups retained.";
      } else if (failure instanceof FileAlreadyExistsException) {
         return "filesystem: A transaction name is already occupied. Existing files retained.";
      } else if (failure instanceof FileSystemException) {
         return "filesystem: Atomic filesystem operation failed. Existing backups retained.";
      } else if (failure instanceof InvalidPathException) {
         return "paths: Invalid instance or JAR path.";
      } else {
         return failure instanceof IOException
            ? "validation: Invalid or unreadable update metadata, artifact or state. Recheck approval and signed files."
            : "validation: Unsupported or invalid helper input.";
      }
   }

   private static final class Context implements AutoCloseable {
      final Path game;
      final Path mods;
      final Path data;
      final Path backups;
      final Path target;
      final Path registration;
      final Path state;
      final Path pending;
      final Path artifact;
      final Path manifest;
      final Path journal;
      final Path previous;
      final Path receipt;
      final UserPrincipal owner;
      final FileChannel channel;
      final FileLock lock;

      Context(Path game, UserPrincipal owner, FileChannel channel, FileLock lock) {
         this.game = game;
         this.mods = game.resolve("mods");
         this.data = game.resolve("config/lunexsolutions/updates");
         this.backups = this.data.resolve("backups");
         this.target = game.resolve("mods/LunexSolutions.jar");
         this.registration = this.data.resolve("registration.json");
         this.state = this.data.resolve("trust-state.json");
         this.pending = this.data.resolve("pending.json");
         this.artifact = this.data.resolve("artifact.bin");
         this.manifest = this.data.resolve("manifest.json");
         this.journal = this.data.resolve("transaction.json");
         this.previous = this.data.resolve("previous.json");
         this.receipt = this.data.resolve("receipt.json");
         this.owner = owner;
         this.channel = channel;
         this.lock = lock;
      }

      @Override
      public void close() throws IOException {
         try {
            this.lock.close();
         } finally {
            this.channel.close();
         }
      }
   }

   @FunctionalInterface
   interface Faults {
      void hit(String arg1) throws IOException;
   }

   private static final class HelperFailure extends IOException {
      private static final long serialVersionUID = 1L;

      HelperFailure(String message) {
         super(message);
      }
   }

   static enum Liveness {
      ALIVE,
      DEAD,
      UNKNOWN;
   }

   @FunctionalInterface
   interface ProcessProbe {
      Installer.Liveness status(long arg1, long arg3);
   }

   private record Registration(Identity identity, Host host) {
   }

   public static enum Result {
      CONFIGURED("Helper configured for this instance."),
      INSTALLED("Approved update installed."),
      RESTORED("Verified previous local build restored."),
      NOTHING_QUEUED("No approved update queued."),
      RECOVERED("Interrupted transaction recovered safely. Retry the requested operation.");

      private final String message;

      private Result(String message) {
         this.message = message;
      }

      public String message() {
         return this.message;
      }
   }

   private record State(long authorityVersion, long sequence, String releaseId, String sha256) {
   }

   private record Transaction(
      String kind,
      String phase,
      String source,
      String backup,
      String stage,
      String beforeHash,
      String afterHash,
      Identity before,
      Identity after,
      Host host,
      String releaseId,
      long installedAt
   ) {
   }
}

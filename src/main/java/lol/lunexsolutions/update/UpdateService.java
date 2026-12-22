package lol.lunexsolutions.update;

import com.google.gson.JsonObject;
import lol.lunexsolutions.updater.ArtifactVerifier;
import lol.lunexsolutions.updater.Host;
import lol.lunexsolutions.updater.Identity;
import lol.lunexsolutions.updater.UpdateManifest;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Clock;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import net.fabricmc.loader.api.Version;
import net.fabricmc.loader.api.VersionParsingException;

public final class UpdateService implements AutoCloseable {
   private final Identity identity;
   private final Host host;
   private final byte[] trust;
   private final UpdateStore store;
   private final UpdateTransport transport;
   private final Executor callbacks;
   private final Clock clock;
   private final BiConsumer<String, Throwable> log;
   private final ExecutorService worker = Executors.newSingleThreadExecutor(threads("lunex-update-worker"));
   private final AtomicLong generation = new AtomicLong();
   static final String QUEUED_MESSAGE = "Update ready. It installs when you close Minecraft, and the next launch uses it.";
   private volatile UpdateService.Snapshot snapshot = new UpdateService.Snapshot(
      UpdateService.State.STARTING, null, 0L, "Preparing updates", false, false, 0L, ""
   );
   private volatile UpdateTransport.Cancellation token = new UpdateTransport.Cancellation();
   private volatile boolean closed;
   private volatile boolean leaseReady;
   private byte[] offeredWire;
   private long lastCheckNanos;
   private int failures;
   private boolean initialized;

   UpdateService(Identity arg1, Host arg2, byte[] arg3, UpdateStore arg4, UpdateTransport arg5, Executor arg6, Clock arg7, BiConsumer<String, Throwable> arg8) {
      this.identity = arg1;
      this.host = arg2;
      this.trust = (byte[])arg3.clone();
      this.store = arg4;
      this.transport = arg5;
      this.callbacks = arg6;
      this.clock = arg7;
      this.log = arg8;
   }

   public UpdateService.Snapshot snapshot() {
      return this.snapshot;
   }

   public Identity identity() {
      return this.identity;
   }

   public synchronized void initialize(boolean arg1) {
      if (!this.initialized && !this.closed) {
         this.initialized = true;
         long i = this.generation.incrementAndGet();
         this.worker
            .execute(
               () -> {
                  try {
                     this.store.runtimeLease();
                     this.leaseReady = true;
                     UpdateService.Snapshot updateservice$snapshot = this.store
                        .locked(
                           () -> {
                              this.store.floor();
                              if (this.store.read("trust-state.json") == null) {
                                 JsonObject jsonobject = UpdateStore.object();
                                 jsonobject.addProperty("authorityVersion", 0);
                                 jsonobject.addProperty("sequence", 0);
                                 jsonobject.addProperty("releaseId", "");
                                 jsonobject.addProperty("sha256", "");
                                 this.store.write("trust-state.json", jsonobject);
                              }

                              boolean flag1 = this.installable();

                              UpdateStore.Receipt updatestore$receipt;
                              try {
                                 updatestore$receipt = this.store.receipt();
                              } catch (IOException ioexception) {
                                 this.log.accept("Installation receipt is invalid; suppressing success notice", ioexception);
                                 updatestore$receipt = null;
                              }

                              String s = updatestore$receipt == null ? "" : updatestore$receipt.releaseId() + ":" + updatestore$receipt.buildId();
                              byte[] abyte = this.store.read("manifest.json");
                              if (abyte != null) {
                                 UpdateManifest.Verified updatemanifest$verified;
                                 try {
                                    updatemanifest$verified = this.store.verify(abyte, this.trust, this.host, this.clock.instant());
                                 } catch (IOException ioexception1) {
                                    if (ioexception1.getMessage() != null && ioexception1.getMessage().contains("validity period")) {
                                       this.store.cancelStaged();
                                       this.log
                                          .accept(
                                             "Staged metadata expired or is outside its validity period; discarded approval and retained rollback protection",
                                             ioexception1
                                          );
                                       return new UpdateService.Snapshot(
                                          UpdateService.State.CURRENT,
                                          null,
                                          0L,
                                          "The staged update authorization expired. A fresh check and approval are required.",
                                          false,
                                          flag1,
                                          0L,
                                          s
                                       );
                                    }

                                    throw ioexception1;
                                 }

                                 UpdateManifest.Release updatemanifest$release = updatemanifest$verified.release();
                                 if (!newer(this.identity, updatemanifest$release)) {
                                    this.store.cancelStaged();
                                    this.log.accept("Discarded staged release that is already installed or older than the loaded build", null);
                                    return new UpdateService.Snapshot(
                                       UpdateService.State.CURRENT,
                                       null,
                                       0L,
                                       "The staged release is already installed or older than this build.",
                                       false,
                                       flag1,
                                       0L,
                                       s
                                    );
                                 } else {
                                    ArtifactVerifier.verify(this.store.file("artifact.bin"), updatemanifest$release, this.host);
                                    boolean flag = this.store.pending(updatemanifest$release, this.clock.instant());
                                    if (!flag && this.store.read("pending.json") != null) {
                                       this.store.delete("pending.json");
                                       this.log.accept("Queued update expired; fresh approval is required", null);
                                    }

                                    this.offeredWire = abyte;
                                    return new UpdateService.Snapshot(
                                       flag ? UpdateService.State.QUEUED : UpdateService.State.READY,
                                       updatemanifest$release,
                                       updatemanifest$release.size(),
                                       flag
                                          ? "Update ready. It installs when you close Minecraft, and the next launch uses it."
                                          : "The downloaded update is verified. Press Update to install it when you close Minecraft.",
                                       true,
                                       flag1,
                                       0L,
                                       s
                                    );
                                 }
                              } else if (this.store.read("pending.json") != null) {
                                 throw new IOException("Queued approval is missing its staged manifest");
                              } else {
                                 return new UpdateService.Snapshot(UpdateService.State.CURRENT, null, 0L, "Check for a newer version", false, flag1, 0L, s);
                              }
                           }
                        );
                     this.deliver(i, () -> {
                        this.snapshot = updateservice$snapshot;
                        if (arg1 && updateservice$snapshot.state() == UpdateService.State.CURRENT) {
                           this.check();
                        }
                     });
                  } catch (Exception exception) {
                     this.log.accept("Update initialization failed; installation disabled", exception);
                     this.deliver(
                        i,
                        () -> this.snapshot = new UpdateService.Snapshot(
                           UpdateService.State.ERROR,
                           null,
                           0L,
                           "Update storage or staged verification failed. Clear the staged update to recover, or use the official downloads page. The client log identifies the failing stage.",
                           false,
                           false,
                           0L,
                           ""
                        )
                     );
                  }
               }
            );
      }
   }

   public synchronized void check() {
      if (!this.closed && !this.snapshot.busy() && this.snapshot.state() != UpdateService.State.READY && this.snapshot.state() != UpdateService.State.QUEUED) {
         long i = System.nanoTime();
         long j = TimeUnit.SECONDS.toNanos(Math.min(300L, 15L << Math.min(this.failures, 4)));
         if (this.lastCheckNanos == 0L || i - this.lastCheckNanos >= j) {
            this.lastCheckNanos = i;
            long k = this.generation.incrementAndGet();
            UpdateTransport.Cancellation updatetransport$cancellation = new UpdateTransport.Cancellation();
            this.token = updatetransport$cancellation;
            UpdateService.Snapshot updateservice$snapshot = this.snapshot;
            this.snapshot = new UpdateService.Snapshot(
               UpdateService.State.CHECKING,
               updateservice$snapshot.release(),
               0L,
               "Checking for updates",
               updateservice$snapshot.cached(),
               updateservice$snapshot.installable(),
               updateservice$snapshot.checkedAt(),
               updateservice$snapshot.installedNotice()
            );
            this.worker
               .execute(
                  () -> {
                     try {
                        byte[] abyte = this.transport.metadata(this.identity, updatetransport$cancellation);
                        updatetransport$cancellation.check();
                        UpdateService.Snapshot updateservice$snapshot3 = this.store
                           .locked(
                              () -> {
                                 updatetransport$cancellation.check();
                                 UpdateManifest.Verified updatemanifest$verified = this.store.verify(abyte, this.trust, this.host, this.clock.instant());
                                 this.store.retain(updatemanifest$verified);
                                 this.store.write("cached-manifest.json", abyte);
                                 this.store.retainCheckedAt(updatemanifest$verified.release(), this.clock.instant());
                                 this.offeredWire = abyte;
                                 UpdateManifest.Release updatemanifest$release = updatemanifest$verified.release();
                                 return this.result(
                                    updatemanifest$release,
                                    false,
                                    this.installable(),
                                    updateservice$snapshot.installedNotice(),
                                    this.clock.instant().getEpochSecond()
                                 );
                              }
                           );
                        this.deliver(k, () -> {
                           this.failures = 0;
                           this.snapshot = updateservice$snapshot3;
                        });
                        this.log.accept("Signed public update check completed", null);
                     } catch (Exception exception1) {
                        this.log.accept("Update check failed; attempting verified offline cache", exception1);

                        UpdateService.Snapshot updateservice$snapshot1;
                        try {
                           updateservice$snapshot1 = this.store
                              .locked(
                                 () -> {
                                    byte[] abyte1 = this.store.read("cached-manifest.json");
                                    if (abyte1 == null) {
                                       throw new IOException("No verified cache");
                                    } else {
                                       UpdateManifest.Verified updatemanifest$verified = this.store.verify(abyte1, this.trust, this.host, this.clock.instant());
                                       this.offeredWire = abyte1;
                                       long l = this.store.cacheCheckedAt(updatemanifest$verified.release(), this.clock.instant());
                                       UpdateService.Snapshot updateservice$snapshot4 = this.result(
                                          updatemanifest$verified.release(), true, this.installable(), updateservice$snapshot.installedNotice(), l
                                       );
                                       return new UpdateService.Snapshot(
                                          updateservice$snapshot4.state(),
                                          updateservice$snapshot4.release(),
                                          0L,
                                          "Offline. Showing a previously verified release; installation still revalidates expiry.",
                                          true,
                                          updateservice$snapshot4.installable(),
                                          updateservice$snapshot4.checkedAt(),
                                          updateservice$snapshot4.installedNotice()
                                       );
                                    }
                                 }
                              );
                        } catch (Exception exception) {
                           updateservice$snapshot1 = new UpdateService.Snapshot(
                              UpdateService.State.ERROR,
                              null,
                              0L,
                              "Updates could not be checked. Try again later or use the official downloads page.",
                              false,
                              updateservice$snapshot.installable(),
                              0L,
                              updateservice$snapshot.installedNotice()
                           );
                        }

                        UpdateService.Snapshot updateservice$snapshot2 = updateservice$snapshot1;
                        this.deliver(k, () -> {
                           this.failures++;
                           this.snapshot = updateservice$snapshot2;
                        });
                     }
                  }
               );
         }
      }
   }

   private UpdateService.Snapshot result(UpdateManifest.Release arg1, boolean arg2, boolean arg3, String arg4, long arg5) throws IOException {
      boolean flag = newer(this.identity, arg1);
      return new UpdateService.Snapshot(
         flag ? UpdateService.State.AVAILABLE : UpdateService.State.CURRENT,
         arg1,
         0L,
         flag ? "A signed update is available" : "You are using the current version",
         arg2,
         arg3,
         arg5,
         arg4
      );
   }

   static boolean newer(Identity arg0, UpdateManifest.Release arg1) throws IOException {
      if (arg0.buildId().equals(arg1.buildId())) {
         return false;
      } else {
         try {
            return Version.parse(arg1.version()).compareTo(Version.parse(arg0.version())) > 0;
         } catch (VersionParsingException versionparsingexception) {
            throw new IOException("Cannot compare installed and proposed version", versionparsingexception);
         }
      }
   }

   public synchronized void download() {
      UpdateService.Snapshot updateservice$snapshot = this.snapshot;
      if (!this.closed
         && this.leaseReady
         && updateservice$snapshot.state() == UpdateService.State.AVAILABLE
         && updateservice$snapshot.installable()
         && updateservice$snapshot.release() != null) {
         long i = this.generation.incrementAndGet();
         UpdateTransport.Cancellation updatetransport$cancellation = new UpdateTransport.Cancellation();
         this.token = updatetransport$cancellation;
         byte[] abyte = (byte[])this.offeredWire.clone();
         UpdateManifest.Release updatemanifest$release = updateservice$snapshot.release();
         this.snapshot = new UpdateService.Snapshot(
            UpdateService.State.DOWNLOADING,
            updatemanifest$release,
            0L,
            "Downloading approved release",
            updateservice$snapshot.cached(),
            true,
            updateservice$snapshot.checkedAt(),
            updateservice$snapshot.installedNotice()
         );
         this.worker
            .execute(
               () -> {
                  try {
                     this.store
                        .locked(
                           () -> {
                              updatetransport$cancellation.check();
                              UpdateManifest.Verified updatemanifest$verified = this.store.verify(abyte, this.trust, this.host, this.clock.instant());
                              if (updatemanifest$verified.release().equals(updatemanifest$release) && this.installable()) {
                                 this.store.delete("download.part");
                                 Path path = this.store.file("download.part");
                                 this.transport
                                    .download(
                                       updatemanifest$release,
                                       path,
                                       updatetransport$cancellation,
                                       var4xxx -> this.deliver(
                                          i,
                                          () -> {
                                             UpdateService.Snapshot updateservice$snapshot1 = this.snapshot;
                                             this.snapshot = new UpdateService.Snapshot(
                                                UpdateService.State.DOWNLOADING,
                                                updatemanifest$release,
                                                var4xxx,
                                                updateservice$snapshot1.message(),
                                                updateservice$snapshot1.cached(),
                                                updateservice$snapshot1.installable(),
                                                updateservice$snapshot1.checkedAt(),
                                                updateservice$snapshot1.installedNotice()
                                             );
                                          }
                                       )
                                    );
                                 updatetransport$cancellation.check();
                                 ArtifactVerifier.verify(path, updatemanifest$release, this.host);
                                 updatetransport$cancellation.check();
                                 this.store.verify(abyte, this.trust, this.host, this.clock.instant());
                                 if (!this.installable()) {
                                    throw new IOException("This client can no longer install updates in place");
                                 } else {
                                    this.store.delete("pending.json");
                                    Files.move(path, this.store.file("artifact.bin"), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                                    this.store.write("manifest.json", abyte);
                                    this.store.syncDirectory();
                                    this.store.queue(updatemanifest$release, this.clock.instant());
                                    return null;
                                 }
                              } else {
                                 throw new IOException("Update approval is no longer valid");
                              }
                           }
                        );
                     this.deliver(
                        i,
                        () -> this.snapshot = new UpdateService.Snapshot(
                           UpdateService.State.QUEUED,
                           updatemanifest$release,
                           updatemanifest$release.size(),
                           "Update ready. It installs when you close Minecraft, and the next launch uses it.",
                           updateservice$snapshot.cached(),
                           true,
                           updateservice$snapshot.checkedAt(),
                           updateservice$snapshot.installedNotice()
                        )
                     );
                     this.log
                        .accept("Update download passed signature, digest, archive and compatibility verification; it installs after Minecraft closes", null);
                  } catch (Exception exception) {
                     try {
                        this.store.locked(() -> {
                           this.store.delete("download.part");
                           return null;
                        });
                     } catch (IOException ioexception) {
                        exception.addSuppressed(ioexception);
                     }

                     this.log.accept("Update download failed; the installed mod is unchanged", exception);
                     this.deliver(
                        i,
                        () -> this.snapshot = new UpdateService.Snapshot(
                           UpdateService.State.AVAILABLE,
                           updatemanifest$release,
                           0L,
                           "Download failed. Sign in with an active license and try again, or use the official download page.",
                           updateservice$snapshot.cached(),
                           updateservice$snapshot.installable(),
                           updateservice$snapshot.checkedAt(),
                           updateservice$snapshot.installedNotice()
                        )
                     );
                  }
               }
            );
      }
   }

   public synchronized void queue() {
      UpdateService.Snapshot updateservice$snapshot = this.snapshot;
      if (!this.closed && this.leaseReady && updateservice$snapshot.state() == UpdateService.State.READY && updateservice$snapshot.installable()) {
         long i = this.generation.incrementAndGet();
         byte[] abyte = (byte[])this.offeredWire.clone();
         UpdateManifest.Release updatemanifest$release = updateservice$snapshot.release();
         this.snapshot = new UpdateService.Snapshot(
            UpdateService.State.CHECKING,
            updatemanifest$release,
            updatemanifest$release.size(),
            "Revalidating installation approval",
            updateservice$snapshot.cached(),
            true,
            updateservice$snapshot.checkedAt(),
            updateservice$snapshot.installedNotice()
         );
         this.worker
            .execute(
               () -> {
                  try {
                     this.store.locked(() -> {
                        UpdateManifest.Verified updatemanifest$verified = this.store.verify(abyte, this.trust, this.host, this.clock.instant());
                        if (updatemanifest$verified.release().equals(updatemanifest$release) && newer(this.identity, updatemanifest$release)) {
                           ArtifactVerifier.verify(this.store.file("artifact.bin"), updatemanifest$release, this.host);
                           this.store.queue(updatemanifest$release, this.clock.instant());
                           return null;
                        } else {
                           throw new IOException("Release approval mismatch or version downgrade");
                        }
                     });
                     this.deliver(
                        i,
                        () -> this.snapshot = new UpdateService.Snapshot(
                           UpdateService.State.QUEUED,
                           updatemanifest$release,
                           updatemanifest$release.size(),
                           "Update ready. It installs when you close Minecraft, and the next launch uses it.",
                           updateservice$snapshot.cached(),
                           true,
                           updateservice$snapshot.checkedAt(),
                           updateservice$snapshot.installedNotice()
                        )
                     );
                     this.log.accept("Exact verified release approved; it installs after Minecraft closes", null);
                  } catch (Exception exception) {
                     this.log.accept("Installation approval failed", exception);
                     this.deliver(
                        i,
                        () -> this.snapshot = new UpdateService.Snapshot(
                           UpdateService.State.READY,
                           updatemanifest$release,
                           updatemanifest$release.size(),
                           "Approval failed. Cancel this download and check again.",
                           updateservice$snapshot.cached(),
                           true,
                           updateservice$snapshot.checkedAt(),
                           updateservice$snapshot.installedNotice()
                        )
                     );
                  }
               }
            );
      }
   }

   public synchronized void cancel() {
      if (!this.closed && this.snapshot.state() != UpdateService.State.STARTING && this.snapshot.state() != UpdateService.State.CANCELLING) {
         UpdateService.Snapshot updateservice$snapshot = this.snapshot;
         long i = this.generation.incrementAndGet();
         this.token.cancel();
         this.snapshot = new UpdateService.Snapshot(
            UpdateService.State.CANCELLING,
            updateservice$snapshot.release(),
            updateservice$snapshot.downloaded(),
            "Cancelling update",
            updateservice$snapshot.cached(),
            updateservice$snapshot.installable(),
            updateservice$snapshot.checkedAt(),
            updateservice$snapshot.installedNotice()
         );
         this.worker
            .execute(
               () -> {
                  try {
                     this.store.locked(() -> {
                        this.store.cancelStaged();
                        return null;
                     });
                     boolean flag = this.installable();
                     this.deliver(
                        i,
                        () -> this.snapshot = new UpdateService.Snapshot(
                           updateservice$snapshot.release() != null && this.safeNewer(updateservice$snapshot.release())
                              ? UpdateService.State.AVAILABLE
                              : UpdateService.State.CURRENT,
                           updateservice$snapshot.release(),
                           0L,
                           "Update cancelled. The installed mod is unchanged.",
                           updateservice$snapshot.cached(),
                           flag,
                           updateservice$snapshot.checkedAt(),
                           updateservice$snapshot.installedNotice()
                        )
                     );
                  } catch (Exception exception) {
                     this.log.accept("Update cancellation failed; queued approval could not be removed", exception);
                     this.deliver(
                        i,
                        () -> this.snapshot = new UpdateService.Snapshot(
                           UpdateService.State.ERROR,
                           updateservice$snapshot.release(),
                           0L,
                           "Could not remove queued approval. Inspect the update folder before the next configured launch.",
                           updateservice$snapshot.cached(),
                           false,
                           updateservice$snapshot.checkedAt(),
                           updateservice$snapshot.installedNotice()
                        )
                     );
                  }
               }
            );
      }
   }

   private boolean installable() {
      try {
         return this.leaseReady && !this.host.platform().equals("other") && this.store.installable();
      } catch (IOException ioexception) {
         return false;
      }
   }

   public void launchInstaller(byte[] arg1, Path arg2) throws IOException {
      this.store.launchInstaller(arg1, arg2, this.host.loaderVersion());
   }

   private boolean safeNewer(UpdateManifest.Release arg1) {
      try {
         return newer(this.identity, arg1);
      } catch (IOException ioexception) {
         return false;
      }
   }

   private void deliver(long arg1, Runnable arg3) {
      this.callbacks.execute(() -> {
         if (!this.closed && this.generation.get() == arg1) {
            arg3.run();
         }
      });
   }

   static ThreadFactory threads(String arg0) {
      AtomicLong atomiclong = new AtomicLong();
      return arg2 -> {
         Thread thread = new Thread(arg2, arg0 + "-" + atomiclong.incrementAndGet());
         thread.setDaemon(true);
         return thread;
      };
   }

   @Override
   public synchronized void close() {
      this.closed = true;
      this.generation.incrementAndGet();
      this.token.cancel();
      this.worker.shutdownNow();
      this.transport.close();
   }

   public record Snapshot(
      UpdateService.State state,
      UpdateManifest.Release release,
      long downloaded,
      String message,
      boolean cached,
      boolean installable,
      long checkedAt,
      String installedNotice
   ) {
      public boolean busy() {
         return this.state == UpdateService.State.STARTING
            || this.state == UpdateService.State.CHECKING
            || this.state == UpdateService.State.DOWNLOADING
            || this.state == UpdateService.State.CANCELLING;
      }
   }

   public static enum State {
      STARTING,
      CHECKING,
      CURRENT,
      AVAILABLE,
      DOWNLOADING,
      READY,
      QUEUED,
      CANCELLING,
      ERROR;
   }
}

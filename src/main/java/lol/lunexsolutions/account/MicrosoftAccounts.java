package lol.lunexsolutions.account;

import lol.lunexsolutions.ClientLog;
import lol.lunexsolutions.LunexSolutions;
import lol.lunexsolutions.ProxyChannelHandler;
import lol.lunexsolutions.ProxyRoute;
import lol.lunexsolutions.ProxyValidation;
import java.io.IOException;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import net.fabricmc.loader.api.FabricLoader;
import net.lenni0451.commons.httpclient.HttpClient;
import net.minecraft.class_156;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_437;
import net.raphimc.minecraftauth.MinecraftAuth;
import net.raphimc.minecraftauth.java.JavaAuthManager;
import net.raphimc.minecraftauth.java.model.MinecraftProfile;
import net.raphimc.minecraftauth.java.model.MinecraftToken;
import net.raphimc.minecraftauth.msa.model.MsaDeviceCode;
import net.raphimc.minecraftauth.msa.service.impl.DeviceCodeMsaAuthService;

public final class MicrosoftAccounts {
   public static final MicrosoftAccounts INSTANCE = new MicrosoftAccounts();
   private AccountVault vault;
   private final ThreadPoolExecutor worker = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(4), arg0 -> {
      Thread thread = new Thread(arg0, "lunex Microsoft accounts");
      thread.setDaemon(true);
      return thread;
   });
   private final AtomicLong generation = new AtomicLong();
   private class_320 launcherUser;
   private Path proxyMarker;
   private Future<?> pending;
   private class_437 owner;
   private volatile boolean stopped;
   private boolean busy;
   private boolean error;
   private boolean ready;
   private boolean legacy;
   private boolean stored;
   private List<AccountVault.Entry> snapshot = List.of();
   private List<ProxyValidation> proxySnapshot = List.of();
   private UUID activeProxyId;
   private String status = "";
   private String code = "";
   private URI verification;
   private int revision;

   private MicrosoftAccounts() {
   }

   public void start(class_310 arg1) {
      if (this.launcherUser == null) {
         this.launcherUser = arg1.method_1548();
      }

      if (this.vault == null) {
         Path path = FabricLoader.getInstance().getConfigDir().resolve("lunexsolutions/accounts");
         this.vault = new AccountVault(path);
         this.proxyMarker = path.resolve("proxy-enabled");
         if (Files.exists(this.proxyMarker, LinkOption.NOFOLLOW_LINKS)) {
            ProxyRoute.iAsVoid("The saved proxy is still loading. Try again in a moment.");

            try {
               this.worker.execute(this::restoreProxy);
            } catch (RejectedExecutionException rejectedexecutionexception) {
               ProxyRoute.iAsVoid("The saved proxy could not be loaded. Open the account list to retry or turn the proxy off.");
            }
         }
      }
   }

   public boolean unlocked() {
      return this.ready;
   }

   public boolean exists() {
      return this.stored;
   }

   public boolean busy() {
      return this.busy;
   }

   public boolean error() {
      return this.error;
   }

   public String status() {
      return this.status;
   }

   public String code() {
      return this.code;
   }

   public int revision() {
      return this.revision;
   }

   public List<AccountVault.Entry> entries() {
      return this.snapshot;
   }

   public List<ProxyValidation> proxies() {
      return this.proxySnapshot;
   }

   public UUID activeProxyId() {
      return this.activeProxyId;
   }

   public boolean canReturn(class_310 arg1) {
      return this.launcherUser != null && arg1.method_1548() != this.launcherUser && !this.launcherUser.method_1674().equals("0");
   }

   public class_320 launcher() {
      return this.launcherUser;
   }

   public boolean legacy() {
      return this.legacy;
   }

   public void open(class_437 arg1) {
      this.start(class_310.method_1551());
      this.run(arg1, "Loading saved accounts...", () -> {
         this.vault.open();
         this.syncProxy();
         return this.vault.legacyExists();
      }, var1x -> {
         this.legacy = var1x;
         this.message(var1x && this.snapshot.isEmpty() ? "Previous list kept. Add your accounts again." : "", false);
      });
   }

   public void add(class_437 arg1) {
      if (this.unlocked()) {
         long i = this.generation.get() + 1L;
         this.run(arg1, "Requesting Microsoft sign-in...", () -> {
            if (this.generation.get() != i) {
               throw new InterruptedException();
            } else {
               HttpClient httpclient = MinecraftAuth.createHttpClient("LunexSolutions/" + LunexSolutions.C + " MinecraftAuth/5.0.2");
               JavaAuthManager javaauthmanager = JavaAuthManager.create(httpclient).login(DeviceCodeMsaAuthService::new, (Consumer<MsaDeviceCode>)var4x -> {
                  URI uri = verificationLink(var4x.getDirectVerificationUri());
                  if (!var4x.getUserCode().matches("[A-Za-z0-9-]{4,16}")) {
                     throw new IllegalArgumentException("Unexpected Microsoft verification code");
                  } else {
                     class_310.method_1551().execute(() -> {
                        if (this.current(i, arg1)) {
                           this.code = var4x.getUserCode();
                           this.verification = uri;
                           this.message("Approve this code on Microsoft's website.", false);
                           this.openBrowser();
                        }
                     });
                  }
               });
               interrupted();
               MinecraftProfile minecraftprofile = (MinecraftProfile)javaauthmanager.getMinecraftProfile().getUpToDate();
               javaauthmanager.getMinecraftToken().getUpToDate();
               interrupted();
               if (this.generation.get() != i) {
                  throw new InterruptedException();
               } else {
                  this.vault.put(new AccountVault.Entry(minecraftprofile.getId(), minecraftprofile.getName(), JavaAuthManager.toJson(javaauthmanager)));
                  return minecraftprofile.getId();
               }
            }
         }, var1x -> this.message("Microsoft account saved. Select it and choose AuraEffectDispatcher.", false));
      }
   }

   public void addToken(class_437 arg1, String arg2, Runnable arg3) {
      if (this.unlocked() && !this.busy) {
         String s;
         try {
            s = TokenLogin.normalize(arg2);
         } catch (IllegalArgumentException illegalargumentexception) {
            this.message(illegalargumentexception.getMessage(), true);
            return;
         }

         class_310 class_310 = net.minecraft.class_310.method_1551();
         class_320 class_320 = class_310.method_1548();
         this.run(
            arg1,
            "Checking the access token...",
            () -> {
               TokenLogin.Profile tokenlogin$profile = TokenLogin.profile(s, class_310.method_1487());
               interrupted();
               AccountVault.Entry accountvault$entry = this.vault.entry(tokenlogin$profile.id());
               if (accountvault$entry != null && !TokenLogin.saved(accountvault$entry.authentication())) {
                  throw new AccountVault.Failure(tokenlogin$profile.name() + " is already saved with Microsoft sign-in. Choose AuraEffectDispatcher on that row.");
               } else {
                  this.vault.put(new AccountVault.Entry(tokenlogin$profile.id(), tokenlogin$profile.name(), TokenLogin.state(s, TokenLogin.expiry(s))));
                  interrupted();
                  return ClientAccountState.prepare(
                     class_310, new class_320(tokenlogin$profile.name(), tokenlogin$profile.id(), s, Optional.empty(), Optional.empty())
                  );
               }
            },
            var4x -> {
               arg3.run();
               this.apply(arg1, class_320, var4x);
            }
         );
      }
   }

   public void switchTo(class_437 arg1, UUID arg2) {
      if (this.ready && !this.busy) {
         AccountVault.Entry accountvault$entry = this.snapshot.stream().filter(var1x -> var1x.id().equals(arg2)).findFirst().orElse(null);
         if (accountvault$entry != null) {
            class_320 class_320 = class_310.method_1551().method_1548();
            if (TokenLogin.saved(accountvault$entry.authentication())) {
               this.run(arg1, "Checking the saved token...", () -> {
                  class_310 class_310 = net.minecraft.class_310.method_1551();
                  String s = TokenLogin.token(accountvault$entry.authentication());
                  TokenLogin.Profile tokenlogin$profile = TokenLogin.profile(s, class_310.method_1487());
                  if (!arg2.equals(tokenlogin$profile.id())) {
                     throw new AccountVault.Failure("This token now belongs to another account. Remove it and add it again.");
                  } else {
                     if (!tokenlogin$profile.name().equals(accountvault$entry.name())) {
                        this.vault.put(new AccountVault.Entry(arg2, tokenlogin$profile.name(), accountvault$entry.authentication()));
                     }

                     interrupted();
                     return ClientAccountState.prepare(class_310, new class_320(tokenlogin$profile.name(), arg2, s, Optional.empty(), Optional.empty()));
                  }
               }, var3x -> this.apply(arg1, class_320, var3x));
            } else {
               this.run(
                  arg1,
                  "Refreshing Microsoft account...",
                  () -> {
                     HttpClient httpclient = MinecraftAuth.createHttpClient("LunexSolutions/" + LunexSolutions.C + " MinecraftAuth/5.0.2");
                     JavaAuthManager javaauthmanager = JavaAuthManager.fromJson(httpclient, accountvault$entry.authentication());

                     try {
                        javaauthmanager.getMinecraftToken().refresh();
                        MinecraftProfile minecraftprofile = (MinecraftProfile)javaauthmanager.getMinecraftProfile().refresh();
                        if (!arg2.equals(minecraftprofile.getId())) {
                           throw new IOException("The saved account identity changed. Add it again.");
                        } else {
                           this.vault.put(new AccountVault.Entry(arg2, minecraftprofile.getName(), JavaAuthManager.toJson(javaauthmanager)));
                           interrupted();
                           return ClientAccountState.prepare(
                              class_310.method_1551(),
                              new class_320(
                                 minecraftprofile.getName(),
                                 minecraftprofile.getId(),
                                 ((MinecraftToken)javaauthmanager.getMinecraftToken().getUpToDate()).getToken(),
                                 Optional.empty(),
                                 Optional.empty()
                              )
                           );
                        }
                     } catch (Exception exception1) {
                        try {
                           MinecraftProfile minecraftprofile1 = (MinecraftProfile)javaauthmanager.getMinecraftProfile().getCached();
                           if (minecraftprofile1 != null && arg2.equals(minecraftprofile1.getId())) {
                              this.vault.put(new AccountVault.Entry(arg2, minecraftprofile1.getName(), JavaAuthManager.toJson(javaauthmanager)));
                           }
                        } catch (Exception exception) {
                           ClientLog.oAsVoid("Accounts", "Could not retain refreshed account state; sign in again if refresh fails");
                        }

                        throw exception1;
                     }
                  },
                  var3x -> this.apply(arg1, class_320, var3x)
               );
            }
         }
      }
   }

   public void returnToLauncher(class_437 arg1) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (this.canReturn(class_310)) {
         class_320 class_320 = class_310.method_1548();
         this.run(
            arg1,
            "Preparing the launcher account...",
            () -> ClientAccountState.prepare(class_310, this.launcherUser),
            var3xx -> this.apply(arg1, class_320, var3xx)
         );
      }
   }

   private void apply(class_437 arg1, class_320 arg2, ClientAccountState arg3) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      ClientAccountState clientaccountstate = arg3;

      label47: {
         try {
            if (class_310.field_1755 == arg1 && class_310.method_1548() == arg2 && ClientAccountState.outsideWorld(class_310)) {
               arg3.install(class_310);
               this.message("Account switched.", false);
               break label47;
            }

            this.message("Minecraft changed while signing in. Your current account was retained.", true);
         } catch (Throwable throwable1) {
            if (arg3 != null) {
               try {
                  clientaccountstate.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }
            }

            throw throwable1;
         }

         if (arg3 != null) {
            arg3.close();
         }

         return;
      }

      if (arg3 != null) {
         arg3.close();
      }
   }

   public void remove(class_437 arg1, UUID arg2) {
      this.run(arg1, "Removing saved account...", () -> {
         this.vault.remove(arg2);
         return null;
      }, var1x -> this.message("Saved account removed. Its current Minecraft login, if active, stays signed in.", false));
   }

   public void archive(class_437 arg1) {
      boolean flag = ProxyRoute.fAsPy_Type_y() != null || ProxyRoute.jAsString() != null;
      this.run(arg1, "Starting a new saved list...", () -> {
         this.vault.archive();
         this.vault.open();
         this.syncProxy();
         return null;
      }, var2xx -> this.message("Previous list kept for recovery. Add your accounts again." + (flag ? " The proxy is off." : ""), false));
   }

   public void saveProxy(class_437 arg1, ProxyValidation arg2, Runnable arg3) {
      if (this.unlocked() && !this.busy) {
         this.run(arg1, "Testing the proxy...", () -> {
            MicrosoftAccounts.Tested microsoftaccounts$tested = this.test(arg2);
            this.vault.putProxy(arg2, true);
            this.marker(true);
            return microsoftaccounts$tested;
         }, var2x -> {
            arg3.run();
            this.activate(var2x);
         });
      }
   }

   public void useProxy(class_437 arg1, UUID arg2) {
      if (this.unlocked() && !this.busy) {
         ProxyValidation proxyvalidation = this.proxySnapshot.stream().filter(var1x -> var1x.id().equals(arg2)).findFirst().orElse(null);
         if (proxyvalidation != null) {
            this.run(arg1, "Testing the proxy...", () -> {
               MicrosoftAccounts.Tested microsoftaccounts$tested = this.test(proxyvalidation);
               this.vault.selectProxy(arg2);
               this.marker(true);
               return microsoftaccounts$tested;
            }, this::activate);
         }
      }
   }

   public void proxyOff(class_437 arg1) {
      if (!this.busy) {
         if (!this.ready) {
            ProxyRoute.IAsVoid();

            try {
               this.marker(false);
            } catch (IOException ioexception) {
               ClientLog.oAsVoid("Proxy", "Could not clear the proxy marker ({})", ioexception.getClass().getSimpleName());
            }

            this.message("Proxy off for this session. The saved choice returns once the account list opens.", false);
         } else {
            this.run(arg1, "Turning the proxy off...", () -> {
               this.vault.selectProxy(null);
               this.marker(false);
               return null;
            }, var1x -> {
               ProxyRoute.IAsVoid();
               this.message("Proxy off. Server traffic connects directly.", false);
            });
         }
      }
   }

   public void removeProxy(class_437 arg1, UUID arg2) {
      if (this.unlocked() && !this.busy) {
         boolean flag = arg2.equals(this.activeProxyId);
         this.run(arg1, "Removing the saved proxy...", () -> {
            this.vault.removeProxy(arg2);
            if (flag) {
               this.marker(false);
            }

            return null;
         }, var2x -> {
            if (flag) {
               ProxyRoute.IAsVoid();
            }

            this.message(flag ? "Proxy removed and turned off. Server traffic connects directly." : "Saved proxy removed.", false);
         });
      }
   }

   private MicrosoftAccounts.Tested test(ProxyValidation arg1) throws Exception {
      ProxyValidation.Type_y proxyvalidation$type_y;
      try {
         proxyvalidation$type_y = arg1.resolve();
      } catch (UnknownHostException unknownhostexception) {
         throw new ProxyChannelHandler.Type_r("Proxy " + arg1.label() + ": the proxy host could not be found");
      }

      long i = ProxyRoute.jAsLong(proxyvalidation$type_y);
      interrupted();
      return new MicrosoftAccounts.Tested(proxyvalidation$type_y, i);
   }

   private void activate(MicrosoftAccounts.Tested arg1) {
      ProxyRoute.EAsVoid(arg1.proxy());
      this.message("Proxy on: " + arg1.proxy().settings().label() + " (" + arg1.millis() + " Ms). Server traffic now uses it.", false);
   }

   private void syncProxy() throws IOException {
      ProxyValidation proxyvalidation = this.vault.activeProxy();
      if (proxyvalidation == null) {
         ProxyRoute.IAsVoid();
         this.marker(false);
      } else {
         ProxyValidation.Type_y proxyvalidation$type_y = ProxyRoute.fAsPy_Type_y();
         if (proxyvalidation$type_y != null && proxyvalidation$type_y.settings().equals(proxyvalidation)) {
            this.marker(true);
         } else {
            try {
               ProxyRoute.EAsVoid(proxyvalidation.resolve());
               this.marker(true);
            } catch (UnknownHostException unknownhostexception) {
               ProxyRoute.iAsVoid("Proxy " + proxyvalidation.label() + " could not be found. Choose another proxy or turn it off in the account list.");
            }
         }
      }
   }

   private void restoreProxy() {
      try {
         this.vault.open();
         this.syncProxy();
      } catch (Exception exception) {
         ClientLog.oAsVoid("Proxy", "Saved proxy could not be loaded ({}); server connections stay paused", exception.getClass().getSimpleName());
         ProxyRoute.iAsVoid("The saved proxy could not be loaded. Open the account list to retry or turn the proxy off.");
      }
   }

   private void marker(boolean arg1) throws IOException {
      if (this.proxyMarker != null) {
         if (!arg1) {
            Files.deleteIfExists(this.proxyMarker);
         } else {
            if (Files.isSymbolicLink(this.proxyMarker)) {
               throw new AccountVault.Failure("Unsafe proxy marker file.");
            }

            if (!Files.exists(this.proxyMarker, LinkOption.NOFOLLOW_LINKS)) {
               Files.createFile(this.proxyMarker);
            }
         }
      }
   }

   public void openBrowser() {
      if (this.verification != null && this.busy) {
         try {
            class_156.method_668().method_673(this.verification);
         } catch (RuntimeException runtimeexception) {
            this.message("Open microsoft.com/link in your browser and enter the code shown here.", true);
         }
      }
   }

   public void copyCode() {
      if (this.busy && !this.code.isBlank()) {
         class_310.method_1551().field_1774.method_1455(this.code);
      }
   }

   public void clearMessage() {
      if (!this.busy && !this.status.isEmpty()) {
         this.message("", false);
      }
   }

   static URI verificationLink(String arg0) {
      URI uri = URI.create(arg0);
      String s = uri.getHost();
      String s1 = uri.getPath();
      boolean flag = ("microsoft.com".equals(s) || "www.microsoft.com".equals(s)) && "/link".equals(s1);
      boolean flag1 = "login.live.com".equals(s) && "/oauth20_remoteconnect.srf".equals(s1);
      if (!"https".equals(uri.getScheme()) || uri.getUserInfo() != null || uri.getPort() != -1 || uri.getFragment() != null || !flag && !flag1) {
         throw new IllegalArgumentException("Unexpected Microsoft verification address");
      } else {
         return uri;
      }
   }

   private boolean current(long arg1, class_437 arg3) {
      return validRequest(!this.stopped, this.generation.get(), arg1, this.owner, arg3, class_310.method_1551().field_1755);
   }

   static boolean validRequest(boolean arg0, long arg1, long arg3, Object arg5, Object arg6, Object arg7) {
      return arg0 && arg1 == arg3 && arg5 == arg6 && arg7 == arg6;
   }

   private static void interrupted() throws InterruptedException {
      if (Thread.currentThread().isInterrupted()) {
         throw new InterruptedException();
      }
   }

   private <T> void run(class_437 arg1, String arg2, Callable<T> arg3, Consumer<T> arg4) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (!this.stopped && !this.busy && class_310.field_1755 == arg1 && ClientAccountState.outsideWorld(class_310)) {
         long i = this.generation.incrementAndGet();
         this.owner = arg1;
         this.busy = true;
         this.code = "";
         this.verification = null;
         this.message(arg2, false);
         ClientLog.GenericVoidOps("Accounts", "Starting {}; explicit user request, local encrypted storage", arg2);

         try {
            this.pending = this.worker.submit(() -> {
               Object object = null;

               try {
                  object = arg3.call();
                  if (this.stopped || this.generation.get() != i) {
                     discard(object);
                     return;
                  }

                  final Object result = object;
                  class_310.execute(() -> {
                     if (!this.current(i, arg1)) {
                        discard(result);
                     } else {
                        this.busy = false;
                        this.code = "";
                        this.verification = null;
                        this.refreshSnapshot();

                        try {
                           arg4.accept((T)result);
                        } catch (RuntimeException runtimeexception) {
                           discard(result);
                           this.failed(arg2, runtimeexception);
                        }

                        this.revision++;
                     }
                  });
               } catch (Exception exception) {
                  discard(object);
                  class_310.execute(() -> {
                     if (this.current(i, arg1)) {
                        this.busy = false;
                        this.code = "";
                        this.verification = null;
                        this.failed(arg2, exception);
                     }
                  });
               }
            });
         } catch (RejectedExecutionException rejectedexecutionexception) {
            this.busy = false;
            this.message("A cancelled request is finishing. Retry in a moment.", true);
         }
      }
   }

   private void failed(String arg1, Exception arg2) {
      this.refreshSnapshot();
      ClientLog.oAsVoid("Accounts", "stage={} failed ({}); current Minecraft account retained", arg1, arg2.getClass().getSimpleName());
      String s = arg2 instanceof TimeoutException
         ? "Microsoft sign-in expired. Choose Add to try again."
         : (
            arg2 instanceof FileAlreadyExistsException
               ? "Another instance created the saved list. Choose Retry."
               : (
                  !(arg2 instanceof AccountVault.Failure) && !(arg2 instanceof ProxyChannelHandler.Type_r)
                     ? (
                        arg1.contains("token")
                           ? "Token sign-in could not finish. Check your connection and that the token still works, then retry."
                           : (
                              arg1.contains("proxy")
                                 ? "The proxy could not be used. Check its address and login, then retry."
                                 : "Microsoft sign-in could not finish. Check your connection, Xbox account and Minecraft ownership, then retry."
                           )
                     )
                     : arg2.getMessage()
               )
         );
      this.message(s == null ? "Account operation failed. Retry or sign in again." : s, true);
   }

   private static void discard(Object arg0) {
      if (arg0 instanceof ClientAccountState clientaccountstate) {
         clientaccountstate.close();
      }
   }

   private void message(String arg1, boolean arg2) {
      this.status = arg1;
      this.error = arg2;
      this.revision++;
   }

   private void refreshSnapshot() {
      this.ready = this.vault != null && this.vault.unlocked();
      this.stored = this.vault != null && this.vault.exists();
      this.snapshot = this.ready ? this.vault.entries() : List.of();
      this.proxySnapshot = this.ready ? this.vault.proxies() : List.of();
      ProxyValidation proxyvalidation = this.ready ? this.vault.activeProxy() : null;
      this.activeProxyId = proxyvalidation == null ? null : proxyvalidation.id();
   }

   public void cancel(class_437 arg1) {
      if (this.owner == arg1 && this.busy) {
         this.generation.incrementAndGet();
         if (this.pending != null) {
            this.pending.cancel(true);
         }

         this.worker.purge();
         this.busy = false;
         this.code = "";
         this.verification = null;
         this.message("Cancelled. Your current Minecraft account was retained.", false);
         ClientLog.GenericVoidOps("Accounts", "Pending account operation cancelled; late results will be discarded");
      }
   }

   public void stop() {
      this.stopped = true;
      this.generation.incrementAndGet();
      if (this.pending != null) {
         this.pending.cancel(true);
      }

      this.worker.shutdownNow();
      Thread thread = new Thread(() -> {
         try {
            this.worker.awaitTermination(35L, TimeUnit.SECONDS);
         } catch (InterruptedException interruptedexception) {
            Thread.currentThread().interrupt();
         }

         if (this.vault != null) {
            this.vault.close();
         }
      }, "lunex account cleanup");
      thread.setDaemon(true);
      thread.start();
   }

   private record Tested(ProxyValidation.Type_y proxy, long millis) {
   }
}

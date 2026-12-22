package lol.lunexsolutions;

import com.google.gson.JsonObject;
import java.net.URI;
import java.net.http.HttpRequest.Builder;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;

public final class PlatformService {
   public static final PlatformService x = new PlatformService();
   public final PlatformOrigin o;
   private volatile boolean Q;
   private volatile boolean z;
   private volatile boolean n;
   private volatile ProfileShareCodec.Type_m V;
   private volatile long L;
   private CompletableFuture<JsonObject> h;

   public PlatformService() {
      this(new PlatformOrigin(PlatformOrigin.wAsURI(), SessionManager::sAsXe));
   }

   public PlatformService(PlatformOrigin arg1) {
      this.o = arg1;
   }

   public static void wAsVoid(Builder arg0, URI arg1) {
      if ("https".equals(arg1.getScheme())
         && "lunexsolutions.com".equals(arg1.getHost())
         && (arg1.getPort() == -1 || arg1.getPort() == 443)
         && arg1.getUserInfo() == null
         && arg1.getRawQuery() == null
         && arg1.getRawFragment() == null
         && arg1.getRawPath().matches("/api/updates/artifacts/[A-Za-z0-9][A-Za-z0-9._-]{0,127}")) {
         arg0.uri(arg1).GET();
         SessionManager.sAsXe().yAsVoid(arg0, "GET", arg1, new byte[0]);
      } else {
         throw new IllegalArgumentException("Update credentials require the official artifact endpoint");
      }
   }

   public ProfileShareCodec.Type_m GAsWv_Type_m() {
      return System.currentTimeMillis() - this.L < 300000L ? this.V : null;
   }

   public boolean SAsBoolean() {
      return this.n && !this.z;
   }

   public synchronized void WAsVoid() {
      if (!this.Q) {
         this.Q = true;
         this.YAsCompletableFuture();
         this.JAsCompletableFuture().exceptionally(arg0 -> null);
      }
   }

   public synchronized CompletableFuture<JsonObject> YAsCompletableFuture() {
      if (this.h != null && (!this.h.isDone() || System.currentTimeMillis() - this.L < 60000L)) {
         return this.h;
      } else {
         this.L = System.currentTimeMillis();
         CompletableFuture completablefuture = this.o.cAsCompletableFuture("/api/status", false);
         this.h = completablefuture.thenApply(var1x -> {
            this.V = ProfileShareCodec.AAsWv_Type_m((JsonObject)var1x);
            ClientLog.XVoidOps("Status", "Service status received");
            return (JsonObject)var1x;
         });
         this.h.whenComplete((arg2, arg3) -> {
            if (arg3 != null) {
               this.V = null;
            }

            if (this.h.isCancelled()) {
               completablefuture.cancel(true);
            }
         });
         return this.h;
      }
   }

   public CompletableFuture<JsonObject> JAsCompletableFuture() {
      return this.oAsCompletableFuture("GET", "/api/profiles", null, null);
   }

   public CompletableFuture<JsonObject> oAsCompletableFuture(String arg1, String arg2, JsonObject arg3, String arg4) {
      if (this.z) {
         return CompletableFuture.failedFuture(new AuthException(403, "FORBIDDEN"));
      } else {
         CompletableFuture completablefuture = this.o.FAsCompletableFuture(arg1, arg2, arg3, true, arg4);
         CompletableFuture completablefuture1 = completablefuture.whenComplete((var3x, var4x) -> {
            if (var4x == null) {
               if (arg2.equals("/api/profiles") && arg1.equals("GET")) {
                  try {
                     ProfileShareCodec.dAsList((JsonObject)var3x, true);
                     this.n = true;
                  } catch (RuntimeException runtimeexception) {
                     this.n = false;
                  }
               }
            } else if (BAsAh((Throwable)var4x).vAsInt() == 403) {
               this.z = true;
               this.n = false;
            }
         });
         completablefuture1.whenComplete((var2x, var3x) -> {
            if (completablefuture1.isCancelled()) {
               completablefuture.cancel(true);
            }
         });
         return completablefuture1;
      }
   }

   public static AuthException BAsAh(Throwable arg0) {
      while ((arg0 instanceof CompletionException || arg0 instanceof ExecutionException) && arg0.getCause() != null) {
         arg0 = arg0.getCause();
      }

      return arg0 instanceof AuthException authexception ? authexception : PlatformOrigin.ZAsAh(arg0);
   }

   public String SAsString(Throwable arg1) {
      AuthException authexception = BAsAh(arg1);
      ProfileShareCodec.Type_m profilesharecodec$type_m = this.GAsWv_Type_m();
      return profilesharecodec$type_m != null
            && profilesharecodec$type_m.authIssue()
            && (authexception.vAsInt() == 401 || authexception.vAsInt() == 503 || authexception.GAsString().equals("NETWORK"))
         ? authexception.getMessage() + " lunex authentication is currently reporting a service issue."
         : authexception.getMessage();
   }
}

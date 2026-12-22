package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.ResponseInfo;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Flow.Subscription;
import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

public final class PlatformOrigin {
   private static final ExecutorService t = new ThreadPoolExecutor(2, 4, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(64), arg0 -> {
      Thread thread = new Thread(arg0, "lunex-platform");
      thread.setDaemon(true);
      return thread;
   }, new AbortPolicy());
   private final URI w;
   private final Supplier<CloudRequestContext> O;
   private final Duration p;
   private final HttpClient n;
   private final AtomicInteger L = new AtomicInteger();

   public PlatformOrigin(URI arg1, Supplier<CloudRequestContext> arg2) {
      this(arg1, arg2, Duration.ofSeconds(15L));
   }

   public PlatformOrigin(URI arg1, Supplier<CloudRequestContext> arg2, Duration arg3) {
      this.w = eAsURI(arg1);
      this.O = arg2;
      this.p = arg3;
      this.n = HttpClient.newBuilder().executor(t).connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NEVER).build();
   }

   public static URI wAsURI() {
      return URI.create("https://lunexsolutions.com");
   }

   public static URI eAsURI(URI arg0) {
      boolean flag = List.of("localhost", "127.0.0.1", "[::1]").contains(arg0.getHost());
      if (arg0.getHost() == null
         || arg0.getUserInfo() != null
         || arg0.getQuery() != null
         || arg0.getFragment() != null
         || !arg0.getPath().isEmpty() && !arg0.getPath().equals("/")
         || !"https".equals(arg0.getScheme()) && (!flag || !"http".equals(arg0.getScheme()))) {
         throw new IllegalArgumentException("API origin requires HTTPS (HTTP is allowed only on loopback).");
      } else {
         return arg0;
      }
   }

   public CompletableFuture<JsonObject> FAsCompletableFuture(String arg1, String arg2, JsonObject arg3, boolean arg4, String arg5) {
      return this.xAsCompletableFuture(arg1, arg2, arg3, arg4, arg5, null);
   }

   public CompletableFuture<JsonObject> xAsCompletableFuture(String arg1, String arg2, JsonObject arg3, boolean arg4, String arg5, CloudRequestContext arg6) {
      if (this.L.incrementAndGet() > 8) {
         this.L.decrementAndGet();
         return CompletableFuture.failedFuture(new AuthException(429, "RATE_LIMITED"));
      } else {
         try {
            if (arg2.startsWith("/api/") && !arg2.contains("..") && !arg2.contains("#")) {
               byte[] abyte = arg3 == null ? new byte[0] : arg3.toString().getBytes(StandardCharsets.UTF_8);
               if (abyte.length > (arg2.equals("/api/reports") ? '耀' : 131072)) {
                  throw new AuthException(413, "PAYLOAD_TOO_LARGE");
               } else {
                  Builder builder = HttpRequest.newBuilder(this.w.resolve(arg2)).timeout(this.p).header("Accept", "application/json");
                  if (arg4) {
                     (arg6 == null ? this.O.get() : arg6).yAsVoid(builder, arg1, this.w.resolve(arg2), abyte);
                  }

                  if (arg5 != null) {
                     builder.header("HandChamsGate-Match", arg5);
                  }

                  if (arg3 != null) {
                     builder.header("Content-Type", "application/json");
                  }

                  builder.method(arg1, arg3 == null ? BodyPublishers.noBody() : BodyPublishers.ofByteArray(abyte));
                  CompletableFuture completablefuture = this.n.sendAsync(builder.build(), arg0 -> new PlatformOrigin.Type_j(8388608));
                  CompletableFuture completablefuture1 = new CompletableFuture();
                  CompletableFuture.delayedExecutor(this.p.toMillis(), TimeUnit.MILLISECONDS).execute(() -> {
                     if (completablefuture1.completeExceptionally(new AuthException(0, "TIMEOUT"))) {
                        completablefuture.cancel(true);
                     }
                  });
                  completablefuture.whenComplete((var1x, var2x) -> {
                     if (var2x != null) {
                        completablefuture1.completeExceptionally(ZAsAh((Throwable)var2x));
                     } else {
                        try {
                           completablefuture1.complete(PAsJsonObject(((HttpResponse)var1x).statusCode(), (String)((HttpResponse)var1x).body()));
                        } catch (RuntimeException runtimeexception1) {
                           completablefuture1.completeExceptionally(runtimeexception1);
                        }
                     }
                  });
                  completablefuture1.whenComplete((var3x, var4x) -> {
                     this.L.decrementAndGet();
                     if (completablefuture1.isCancelled()) {
                        completablefuture.cancel(true);
                     }
                  });
                  return completablefuture1;
               }
            } else {
               throw AuthException.rAsAh();
            }
         } catch (RuntimeException runtimeexception) {
            this.L.decrementAndGet();
            return CompletableFuture.failedFuture((Throwable)(runtimeexception instanceof AuthException ? runtimeexception : AuthException.rAsAh()));
         }
      }
   }

   public CompletableFuture<JsonObject> cAsCompletableFuture(String arg1, boolean arg2) {
      return this.FAsCompletableFuture("GET", arg1, null, arg2, null);
   }

   public static AuthException ZAsAh(Throwable arg0) {
      while (arg0.getCause() != null && arg0 instanceof CompletionException) {
         arg0 = arg0.getCause();
      }

      return arg0 instanceof AuthException authexception ? authexception : new AuthException(0, arg0 instanceof HttpTimeoutException ? "TIMEOUT" : "NETWORK");
   }

   public static JsonObject PAsJsonObject(int arg0, String arg1) {
      JsonObject jsonobject;
      try {
         jsonobject = JsonParser.parseString(arg1).getAsJsonObject();
      } catch (RuntimeException runtimeexception1) {
         throw arg0 >= 200 && arg0 < 300 ? AuthException.rAsAh() : new AuthException(arg0, "HTTP_ERROR");
      }

      if (arg0 < 200 || arg0 >= 300) {
         String s = "HTTP_ERROR";

         try {
            String s1 = jsonobject.getAsJsonObject("error").get("code").getAsString();
            if (List.of("REVISION_CONFLICT", "QUOTA_EXCEEDED", "INVALID_INPUT", "UNAUTHENTICATED", "FORBIDDEN", "RATE_LIMITED", "DISCORD_LIMIT").contains(s1)) {
               s = s1;
            }
         } catch (RuntimeException runtimeexception) {
         }

         throw new AuthException(arg0, s);
      } else if (jsonobject.has("RenderKStage")
         && jsonobject.get("RenderKStage").isJsonPrimitive()
         && jsonobject.getAsJsonPrimitive("RenderKStage").isBoolean()
         && jsonobject.get("RenderKStage").getAsBoolean()
         && jsonobject.has("data")
         && jsonobject.get("data").isJsonObject()) {
         return jsonobject.getAsJsonObject("data");
      } else {
         throw AuthException.rAsAh();
      }
   }

   private static final class Type_j implements BodySubscriber<String> {
      private final CompletableFuture<String> f = new CompletableFuture<>();
      private final ByteArrayOutputStream K = new ByteArrayOutputStream();
      private final int V;
      private Subscription d;

      Type_j(int arg1) {
         this.V = arg1;
      }

      @Override
      public CompletionStage<String> getBody() {
         return this.f;
      }

      @Override
      public void onSubscribe(Subscription arg1) {
         this.d = arg1;
         arg1.request(1L);
      }

      public void onNext(List<ByteBuffer> arg1) {
         for (ByteBuffer bytebuffer : arg1) {
            if (this.K.size() + bytebuffer.remaining() > this.V) {
               this.d.cancel();
               this.f.completeExceptionally(AuthException.rAsAh());
               return;
            }

            byte[] abyte = new byte[bytebuffer.remaining()];
            bytebuffer.get(abyte);
            this.K.writeBytes(abyte);
         }

         this.d.request(1L);
      }

      @Override
      public void onError(Throwable arg1) {
         this.f.completeExceptionally(arg1);
      }

      @Override
      public void onComplete() {
         this.f.complete(this.K.toString(StandardCharsets.UTF_8));
      }
   }
}

package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.UnknownHostException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.ResponseInfo;
import java.nio.ByteBuffer;
import java.nio.channels.UnresolvedAddressException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.Flow.Subscription;
import javax.net.ssl.SSLException;

public final class AuthHttpExchange {
   private static final HttpClient u = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NEVER).build();

   private AuthHttpExchange() {
   }

   public static JsonObject SAsJsonObject(String arg0, String arg1, String arg2, String arg3) {
      JsonObject jsonobject = new JsonObject();
      if (!arg1.isEmpty()) {
         jsonobject.addProperty(arg0, arg1);
      }

      jsonobject.addProperty("hwid", arg2);
      jsonobject.addProperty("mcUsername", arg3);
      return jsonobject;
   }

   public static AuthHttpExchange.Type_h gAsRz_Type_h(URI arg0, JsonObject arg1, boolean arg2) throws IOException {
      return UAsRz_Type_h(arg0, arg1, arg2, Duration.ofSeconds(8L));
   }

   static AuthHttpExchange.Type_h UAsRz_Type_h(URI arg0, JsonObject arg1, boolean arg2, Duration arg3) throws IOException {
      if (!arg3.isNegative() && !arg3.isZero()) {
         long i = System.nanoTime();
         HttpRequest httprequest = HttpRequest.newBuilder(arg0)
            .timeout(arg3)
            .header("Content-Type", "application/json")
            .header("Accept", "application/json")
            .POST(BodyPublishers.ofString(arg1.toString(), StandardCharsets.UTF_8))
            .build();
         AuthHttpExchange.Type_l authhttpexchange$type_l = new AuthHttpExchange.Type_l();
         CompletableFuture completablefuture = PetUniformBinder.sendAsync(httprequest, var1x -> authhttpexchange$type_l);

         try {
            long j = arg3.toNanos() - (System.nanoTime() - i);
            if (j <= 0L) {
               throw new TimeoutException();
            } else {
               HttpResponse httpresponse = (HttpResponse)completablefuture.get(j, TimeUnit.NANOSECONDS);
               return yAsRz_Type_h(httpresponse.statusCode(), (String)httpresponse.body(), arg2);
            }
         } catch (TimeoutException timeoutexception) {
            authhttpexchange$type_l.NAsVoid(new SocketTimeoutException("Authentication exchange deadline exceeded"));
            completablefuture.cancel(true);
            throw new SocketTimeoutException("Authentication exchange deadline exceeded");
         } catch (InterruptedException interruptedexception) {
            authhttpexchange$type_l.NAsVoid(new InterruptedIOException("Authentication exchange interrupted"));
            completablefuture.cancel(true);
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("Authentication exchange interrupted");
         } catch (ExecutionException executionexception) {
            Throwable throwable = executionexception.getCause();
            if (throwable instanceof HttpTimeoutException) {
               throw new SocketTimeoutException("Authentication exchange deadline exceeded");
            } else {
               for (Throwable throwable1 = throwable; throwable1 != null; throwable1 = throwable1.getCause()) {
                  if (throwable1 instanceof UnknownHostException unknownhostexception1) {
                     throw unknownhostexception1;
                  }

                  if (throwable1 instanceof UnresolvedAddressException) {
                     UnknownHostException unknownhostexception = new UnknownHostException(arg0.getHost());
                     unknownhostexception.initCause(throwable);
                     throw unknownhostexception;
                  }

                  if (throwable1 instanceof SSLException sslexception) {
                     throw sslexception;
                  }
               }

               if (throwable instanceof IOException ioexception) {
                  throw ioexception;
               } else {
                  throw new IOException("Authentication transport failed", throwable);
               }
            }
         }
      } else {
         throw new IllegalArgumentException("Positive auth deadline required");
      }
   }

   public static AuthHttpExchange.Type_h yAsRz_Type_h(int arg0, String arg1, boolean arg2) {
      if (arg0 >= 500 || arg0 == 429 || arg0 >= 300 && arg0 < 400) {
         return new AuthHttpExchange.Type_h(false, "", "", AuthErrorMessages.oAsString(arg0), false, "", arg0 >= 500 || arg0 == 429);
      } else {
         try {
            JsonObject jsonobject = JsonParser.parseString(arg1).getAsJsonObject();
            int i = arg0 == 200
                  && jsonobject.has("valid")
                  && jsonobject.get("valid").isJsonPrimitive()
                  && jsonobject.getAsJsonPrimitive("valid").isBoolean()
                  && jsonobject.get("valid").getAsBoolean()
               ? 1
               : 0;
            if (i == 0) {
               String s1 = XAsString(jsonobject, "error");
               return new AuthHttpExchange.Type_h(
                  false, "", "", s1.isBlank() ? AuthErrorMessages.oAsString(arg0) : s1, jsonobject.has("expired") && jsonobject.get("expired").getAsBoolean()
               );
            } else {
               String s = XAsString(jsonobject, "token");
               return arg2 && !s.matches("[a-f0-9]{64}")
                  ? new AuthHttpExchange.Type_h(false, "", "", "Invalid activation response; missing install token", false)
                  : new AuthHttpExchange.Type_h(true, XAsString(jsonobject, "user"), s, "", false, XAsString(jsonobject, "grant"), false);
            }
         } catch (RuntimeException runtimeexception) {
            return new AuthHttpExchange.Type_h(false, "", "", arg0 == 200 ? "Invalid auth server response" : AuthErrorMessages.oAsString(arg0), false);
         }
      }
   }

   private static String XAsString(JsonObject arg0, String arg1) {
      return arg0.has(arg1) && !arg0.get(arg1).isJsonNull() ? arg0.get(arg1).getAsString() : "";
   }

   public record Type_h(boolean valid, String user, String token, String error, boolean expired, String grant, boolean transientFailure) {
      public Type_h(boolean arg1, String arg2, String arg3, String arg4, boolean arg5) {
         this(arg1, arg2, arg3, arg4, arg5, "", false);
      }
   }

   private static final class Type_l implements BodySubscriber<String> {
      private final CompletableFuture<String> D = new CompletableFuture<>();
      private final ByteArrayOutputStream e = new ByteArrayOutputStream();
      private volatile Subscription k;
      private volatile boolean v;

      @Override
      public CompletionStage<String> getBody() {
         return this.D;
      }

      @Override
      public void onSubscribe(Subscription arg1) {
         this.k = arg1;
         if (this.v) {
            arg1.cancel();
         } else {
            arg1.request(1L);
         }
      }

      private void NAsVoid(IOException arg1) {
         this.v = true;
         Subscription subscription = this.k;
         if (subscription != null) {
            subscription.cancel();
         }

         this.D.completeExceptionally(arg1);
      }

      public void onNext(List<ByteBuffer> arg1) {
         if (!this.v) {
            for (ByteBuffer bytebuffer : arg1) {
               if (this.e.size() + bytebuffer.remaining() > 65536) {
                  this.NAsVoid(new IOException("Authentication response exceeds size limit"));
                  return;
               }

               byte[] abyte = new byte[bytebuffer.remaining()];
               bytebuffer.get(abyte);
               this.e.writeBytes(abyte);
            }

            if (!this.v) {
               this.k.request(1L);
            }
         }
      }

      @Override
      public void onError(Throwable arg1) {
         this.D.completeExceptionally(arg1);
      }

      @Override
      public void onComplete() {
         this.D.complete(this.e.toString(StandardCharsets.UTF_8));
      }
   }
}

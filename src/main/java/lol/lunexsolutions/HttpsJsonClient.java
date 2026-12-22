package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.ResponseInfo;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Flow.Subscription;

public final class HttpsJsonClient {
   private static final HttpClient y = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).followRedirects(Redirect.NEVER).build();

   public static byte[] LAsByteArray(String arg0, int arg1) throws Exception {
      return gAsByteArray(arg0, arg1, "application/json");
   }

   public static byte[] gAsByteArray(String arg0, int arg1, String arg2) throws Exception {
      URI uri = URI.create(arg0);
      if (!uri.getScheme().equals("https")) {
         throw new IllegalArgumentException("HTTPS required");
      } else {
         HttpRequest httprequest = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(8L)).header("Accept", arg2).GET().build();
         HttpResponse httpresponse = y.send(httprequest, var1xx -> new HttpsJsonClient.Type_x(arg1));
         if (httpresponse.statusCode() != 200 && httpresponse.statusCode() != 204) {
            throw new IOException("HTTP " + httpresponse.statusCode());
         } else {
            return (byte[])httpresponse.body();
         }
      }
   }

   public static JsonObject rAsJsonObject(String arg0, int arg1) throws Exception {
      return JsonParser.parseString(new String(LAsByteArray(arg0, arg1), StandardCharsets.UTF_8)).getAsJsonObject();
   }

   private HttpsJsonClient() {
   }

   private static final class Type_x implements BodySubscriber<byte[]> {
      private final int H;
      private final ByteArrayOutputStream c = new ByteArrayOutputStream();
      private final CompletableFuture<byte[]> X = new CompletableFuture<>();
      private Subscription P;

      Type_x(int arg1) {
         this.H = arg1;
      }

      @Override
      public CompletionStage<byte[]> getBody() {
         return this.X;
      }

      @Override
      public void onSubscribe(Subscription arg1) {
         this.P = arg1;
         arg1.request(1L);
      }

      public void onNext(List<ByteBuffer> arg1) {
         for (ByteBuffer bytebuffer : arg1) {
            if (bytebuffer.remaining() > this.H - this.c.size()) {
               this.P.cancel();
               this.X.completeExceptionally(new IOException("Response exceeds limit"));
               return;
            }

            byte[] abyte = new byte[bytebuffer.remaining()];
            bytebuffer.get(abyte);
            this.c.writeBytes(abyte);
         }

         this.P.request(1L);
      }

      @Override
      public void onError(Throwable arg1) {
         this.X.completeExceptionally(arg1);
      }

      @Override
      public void onComplete() {
         this.X.complete(this.c.toByteArray());
      }
   }
}

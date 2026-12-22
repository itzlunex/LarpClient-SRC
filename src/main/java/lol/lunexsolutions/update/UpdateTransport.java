package lol.lunexsolutions.update;

import lol.lunexsolutions.updater.Identity;
import lol.lunexsolutions.updater.UpdateManifest;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.LongConsumer;

final class UpdateTransport implements AutoCloseable {
   static final URI ORIGIN = URI.create("https://lunexsolutions.com");
   private final URI origin;
   private final UpdateTransport.Signer signer;
   private final ExecutorService network = Executors.newFixedThreadPool(2, UpdateService.threads("lunex-update-http"));
   private final ScheduledExecutorService deadlines = Executors.newSingleThreadScheduledExecutor(UpdateService.threads("lunex-update-deadline"));
   private final HttpClient http;

   UpdateTransport(UpdateTransport.Signer arg1) {
      this(ORIGIN, arg1, false);
   }

   UpdateTransport(URI arg1, UpdateTransport.Signer arg2, boolean arg3) {
      if (!arg1.equals(ORIGIN)
         && (
            !arg3
               || !"http".equals(arg1.getScheme())
               || !"127.0.0.1".equals(arg1.getHost())
               || arg1.getPort() <= 0
               || !arg1.getPath().isEmpty()
               || arg1.getRawQuery() != null
               || arg1.getUserInfo() != null
               || arg1.getFragment() != null
         )) {
         throw new IllegalArgumentException("Update origin is fixed");
      } else {
         this.origin = arg1;
         this.signer = arg2;
         this.http = HttpClient.newBuilder().executor(this.network).connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NEVER).build();
      }
   }

   byte[] metadata(Identity arg1, UpdateTransport.Cancellation arg2) throws IOException {
      String s = "/api/updates/latest?edition="
         + encode(arg1.edition())
         + "&minecraftVersion="
         + encode(arg1.minecraft())
         + "&channel="
         + encode(arg1.channel())
         + "&flavor="
         + encode(arg1.flavor())
         + "&loader="
         + encode(arg1.loader());
      HttpRequest httprequest = HttpRequest.newBuilder(this.origin.resolve(s))
         .GET()
         .header("Accept", "application/json")
         .timeout(Duration.ofSeconds(20L))
         .build();
      return this.exchange(httprequest, 131072L, 20, arg2, (arg0, var1x) -> {
         if (var1x > 131072L) {
            throw new IOException("Update metadata exceeds limit");
         } else {
            byte[] abyte = arg0.readNBytes(131073);
            if (abyte.length == 0 || abyte.length > 131072 || var1x >= 0L && abyte.length != var1x) {
               throw new IOException("Invalid update metadata length");
            } else {
               return abyte;
            }
         }
      });
   }

   void download(UpdateManifest.Release arg1, Path arg2, UpdateTransport.Cancellation arg3, LongConsumer arg4) throws IOException {
      URI uri = this.origin.resolve("/api/updates/artifacts/" + arg1.artifactId());
      Builder builder = HttpRequest.newBuilder(uri).GET().header("Accept", "application/java-archive").timeout(Duration.ofSeconds(180L));
      this.signer.sign(builder, uri);
      this.exchange(builder.build(), arg1.size(), 180, arg3, (var4xx, var5x) -> {
         if (var5x >= 0L && var5x != arg1.size()) {
            throw new IOException("Artifact content length does not match signed length");
         } else {
            try (FileChannel filechannel = FileChannel.open(arg2, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS)) {
               byte[] abyte = new byte[65536];
               long i = 0L;
               long j = 0L;

               int k;
               while ((k = var4xx.read(abyte)) != -1) {
                  arg3.check();
                  i += k;
                  if (i > arg1.size()) {
                     throw new IOException("Artifact exceeds signed size");
                  }

                  ByteBuffer bytebuffer = ByteBuffer.wrap(abyte, 0, k);

                  while (bytebuffer.hasRemaining()) {
                     filechannel.write(bytebuffer);
                  }

                  long l = System.nanoTime();
                  if (l - j > 100000000L || i == arg1.size()) {
                     arg4.accept(i);
                     j = l;
                  }
               }

               arg3.check();
               if (i != arg1.size()) {
                  throw new IOException("Artifact is incomplete");
               }

               filechannel.force(true);
            }

            return null;
         }
      });
   }

   private <T> T exchange(HttpRequest arg1, long arg2, int arg4, UpdateTransport.Cancellation arg5, UpdateTransport.Body<T> arg6) throws IOException {
      arg5.check();
      CompletableFuture completablefuture = this.http.sendAsync(arg1, BodyHandlers.ofInputStream());
      arg5.request(completablefuture);
      ScheduledFuture scheduledfuture = this.deadlines.schedule(arg5::cancel, (long)arg4, TimeUnit.SECONDS);

      Object object;
      try {
         HttpResponse httpresponse = (HttpResponse)completablefuture.get(arg4, TimeUnit.SECONDS);

         try (InputStream inputstream = (InputStream)httpresponse.body()) {
            arg5.stream(inputstream);
            arg5.check();
            int i = httpresponse.statusCode();
            if (i != 200) {
               throw new IOException(
                  i != 401 && i != 403
                     ? (i == 429 ? "Update service is busy. Try again later" : "Update server returned HTTP " + i)
                     : "Sign in with an active lunex license to download this update"
               );
            }

            if (!httpresponse.uri().equals(arg1.uri())) {
               throw new IOException("Unexpected update redirect");
            }

            String s = httpresponse.headers().firstValue("Content-Encoding").orElse("identity");
            if (!s.equalsIgnoreCase("identity")) {
               throw new IOException("Encoded update responses are not supported");
            }

            long j = httpresponse.headers().firstValueAsLong("Content-Length").orElse(-1L);
            if (j > arg2 || j == 0L) {
               throw new IOException("Update response exceeds size limit");
            }

            object = arg6.read(inputstream, j);
         }
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
         arg5.cancel();
         throw new IOException("Update interrupted", interruptedexception);
      } catch (TimeoutException | CancellationException | IllegalArgumentException | ExecutionException executionexception) {
         arg5.cancel();
         throw new IOException("Update connection failed or timed out", executionexception);
      } finally {
         scheduledfuture.cancel(false);
      }

      return (T)object;
   }

   private static String encode(String arg0) {
      return URLEncoder.encode(arg0, StandardCharsets.UTF_8);
   }

   @Override
   public void close() {
      this.http.close();
      this.network.shutdownNow();
      this.deadlines.shutdownNow();
   }

   @FunctionalInterface
   private interface Body<T> {
      T read(InputStream arg1, long arg2) throws IOException;
   }

   static final class Cancellation {
      private volatile boolean cancelled;
      private volatile CompletableFuture<?> request;
      private volatile InputStream stream;

      void check() throws IOException {
         if (this.cancelled || Thread.currentThread().isInterrupted()) {
            throw new IOException("Update operation cancelled");
         }
      }

      synchronized void request(CompletableFuture<?> arg1) throws IOException {
         this.request = arg1;
         if (this.cancelled) {
            arg1.cancel(true);
            this.check();
         }
      }

      synchronized void stream(InputStream arg1) throws IOException {
         this.stream = arg1;
         if (this.cancelled) {
            arg1.close();
            this.check();
         }
      }

      synchronized void cancel() {
         this.cancelled = true;
         if (this.request != null) {
            this.request.cancel(true);
         }

         if (this.stream != null) {
            try {
               this.stream.close();
            } catch (IOException ioexception) {
            }
         }
      }
   }

   @FunctionalInterface
   interface Signer {
      void sign(Builder arg1, URI arg2) throws IOException;
   }
}

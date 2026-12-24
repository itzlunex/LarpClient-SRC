package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodySubscriber;
import java.net.http.HttpResponse.BodySubscribers;
import java.net.http.HttpResponse.ResponseInfo;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Flow.Subscription;

public final class LyricsLookupClient implements AutoCloseable {
   private static final int t = 524288;
   private final HttpClient m = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(4L)).build();
   private final URI N;

   public LyricsLookupClient() {
      this(URI.create("https://lrclib.net/api/get"));
   }

   LyricsLookupClient(URI arg1) {
      this.N = arg1;
   }

   public static URI jAsURI(MediaSessionMetadata arg0) {
      String s = "track_name=" + AAsString(arg0.title()) + "&artist_name=" + AAsString(arg0.artist());
      if (!arg0.album().isBlank()) {
         s = s + "&album_name=" + AAsString(arg0.album());
      }

      if (arg0.duration() > 0.0) {
         s = s + "&duration=" + Math.round(arg0.duration());
      }

      return URI.create("https://lrclib.net/api/get?" + s);
   }

   private static String AAsString(String arg0) {
      return URLEncoder.encode(arg0, StandardCharsets.UTF_8);
   }

   public CompletableFuture<ParticleColorHelper> qAsCompletableFuture(MediaSessionMetadata arg1) {
      return this.CAsCompletableFuture(URI.create(this.N.toString() + "?" + jAsURI(arg1).getRawQuery()))
         .thenCompose(
            arg2 -> {
               ParticleColorHelper mr = WAsMr((HttpResponse<byte[]>)arg2);
               if (arg2.statusCode() != 404 && (arg2.statusCode() != 200 || mr.timed() != null || mr.status().equals("Instrumental track"))) {
                  return CompletableFuture.completedFuture(mr);
               } else {
                  URI uri = this.N.resolve("search?track_name=" + AAsString(arg1.title()) + "&artist_name=" + AAsString(arg1.artist()));
                  return CompletableFuture.<URI>supplyAsync(() -> uri, CompletableFuture.delayedExecutor(300L, TimeUnit.MILLISECONDS))
                     .thenCompose(this::CAsCompletableFuture)
                     .thenApply(var1xxx -> var1xxx.statusCode() == 200 ? YAsMr(var1xxx.body(), arg1) : WAsMr((HttpResponse<byte[]>)var1xxx))
                     .exceptionally(arg0 -> ParticleColorHelper.unavailable("Lyrics lookup failed; retrying shortly", 30L))
                     .thenApply(var1xx -> {
                        if (var1xx.timed() == null && !mr.plain().isEmpty()) {
                           int i = !var1xx.status().equals("Lyrics lookup rate limited") && !var1xx.status().equals("Lyrics provider busy; retrying shortly")
                              ? 0
                              : 1;
                           return new ParticleColorHelper(null, mr.plain(), i != 0 ? var1xx.status() + "; showing untimed lyrics" : mr.status(), var1xx.retryAfterSeconds());
                        } else {
                           return (ParticleColorHelper)var1xx;
                        }
                     });
               }
            }
         )
         .exceptionally(arg0 -> ParticleColorHelper.unavailable("Lyrics lookup failed; retrying shortly", 30L));
   }

   private CompletableFuture<HttpResponse<byte[]>> CAsCompletableFuture(URI arg1) {
      HttpRequest httprequest = HttpRequest.newBuilder(arg1)
         .timeout(Duration.ofSeconds(10L))
         .header("User-Agent", "LarpClient/" + BuildMetadata.I + " (https://lunexsolutions.com; WorldLyrics)")
         .GET()
         .build();
      return this.m.<byte[]>sendAsync(httprequest, arg0 -> new LyricsLookupClient.Type_b()).orTimeout(12L, TimeUnit.SECONDS);
   }

   private static ParticleColorHelper WAsMr(HttpResponse<byte[]> arg0) {
      if (arg0.statusCode() == 429) {
         return ParticleColorHelper.unavailable("Lyrics lookup rate limited", sAsLong(arg0.headers().firstValue("Retry-After").orElse("60")));
      } else if (arg0.statusCode() == 404) {
         return ParticleColorHelper.unavailable("No lyrics found for this song", 600L);
      } else if (arg0.statusCode() == 503) {
         return ParticleColorHelper.unavailable("Lyrics provider busy; retrying shortly", sAsLong(arg0.headers().firstValue("Retry-After").orElse("2")));
      } else {
         return arg0.statusCode() != 200
            ? ParticleColorHelper.unavailable("Lyrics provider unavailable (HTTP " + arg0.statusCode() + ")", 30L)
            : yAsMr(new String(arg0.body(), StandardCharsets.UTF_8));
      }
   }

   public static ParticleColorHelper YAsMr(byte[] arg0, MediaSessionMetadata arg1) {
      JsonArray jsonarray = JsonParser.parseString(new String(arg0, StandardCharsets.UTF_8)).getAsJsonArray();
      if (jsonarray.size() > 100) {
         return ParticleColorHelper.unavailable("Lyrics provider returned too many matches", 30L);
      } else {
         ParticleColorHelper mr = null;
         double d0 = 1.7976931348623157E308;

         for (JsonElement jsonelement : jsonarray) {
            if (jsonelement.isJsonObject()) {
               JsonObject jsonobject = jsonelement.getAsJsonObject();

               try {
                  if (NAsBoolean(jsonobject, "trackName", arg1.title()) && NAsBoolean(jsonobject, "artistName", arg1.artist())) {
                     double d1 = jsonobject.has("duration") && !jsonobject.get("duration").isJsonNull() ? jsonobject.get("duration").getAsDouble() : 0.0;
                     if (Double.isFinite(d1) && !(d1 <= 0.0)) {
                        int i = !arg1.album().isBlank() && NAsBoolean(jsonobject, "albumName", arg1.album()) ? 1 : 0;
                        double d2 = arg1.duration() > 0.0 ? Math.abs(d1 - arg1.duration()) : 0.0;
                        if (arg1.duration() > 0.0 ? !(d2 > 2.0) : i != 0) {
                           ParticleColorHelper mrx = yAsMr(jsonobject.toString());
                           if (mrx.timed() != null || !mrx.plain().isEmpty()) {
                              double d3 = d2 + (i != 0 ? 0 : 10) + (mrx.timed() == null ? 100 : 0);
                              if (d3 < d0) {
                                 d0 = d3;
                                 mr = mrx;
                              }
                           }
                        }
                     }
                  }
               } catch (RuntimeException runtimeexception) {
               }
            }
         }

         return mr == null ? ParticleColorHelper.unavailable("No lyrics found for this song", 600L) : mr;
      }
   }

   private static boolean NAsBoolean(JsonObject arg0, String arg1, String arg2) {
      return arg0.has(arg1) && !arg0.get(arg1).isJsonNull() && OAsString(arg0.get(arg1).getAsString()).equals(OAsString(arg2));
   }

   private static String OAsString(String arg0) {
      return Normalizer.normalize(arg0, Form.NFKC)
         .toLowerCase(Locale.ROOT)
         .replace('’', '\'')
         .replace('‘', '\'')
         .replace('–', '-')
         .replace('—', '-')
         .replaceAll("(?U)\\s+", " ")
         .strip();
   }

   public static ParticleColorHelper yAsMr(String arg0) {
      JsonObject jsonobject = JsonParser.parseString(arg0).getAsJsonObject();
      if (jsonobject.has("instrumental") && jsonobject.get("instrumental").getAsBoolean()) {
         return ParticleColorHelper.unavailable("Instrumental track", 600L);
      } else {
         if (jsonobject.has("syncedLyrics") && !jsonobject.get("syncedLyrics").isJsonNull()) {
            TimedLyricsParser timedlyricsparser = TimedLyricsParser.pAsX2(jsonobject.get("syncedLyrics").getAsString());
            if (!timedlyricsparser.wAsList().isEmpty()) {
               return new ParticleColorHelper(timedlyricsparser, List.of(), "Synced lyrics", 0L);
            }
         }

         if (jsonobject.has("plainLyrics") && !jsonobject.get("plainLyrics").isJsonNull()) {
            List list = jsonobject.get("plainLyrics")
               .getAsString()
               .lines()
               .map(String::strip)
               .filter(var0x -> !var0x.isBlank())
               .limit(512L)
               .map(var0x -> var0x.replaceAll("[\\p{Cntrl}§]", ""))
               .map(var0x -> var0x.codePointCount(0, var0x.length()) > 96 ? var0x.substring(0, var0x.offsetByCodePoints(0, 96)) : var0x)
               .toList();
            if (!list.isEmpty()) {
               return new ParticleColorHelper(null, list, "Lyrics available without timing", 0L);
            }
         }

         return ParticleColorHelper.unavailable("No lyrics found for this song", 600L);
      }
   }

   public static long sAsLong(String arg0) {
      try {
         return Math.max(1L, Long.parseLong(arg0));
      } catch (NumberFormatException numberformatexception) {
         try {
            return Math.max(1L, Duration.between(Instant.now(), ZonedDateTime.parse(arg0, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant()).getSeconds());
         } catch (RuntimeException runtimeexception) {
            return 60L;
         }
      }
   }

   @Override
   public void close() {
      this.m.shutdownNow();
   }

   private static final class Type_b implements BodySubscriber<byte[]> {
      private final BodySubscriber<byte[]> C = BodySubscribers.ofByteArray();
      private Subscription q;
      private int f;

      @Override
      public CompletionStage<byte[]> getBody() {
         return this.C.getBody();
      }

      @Override
      public void onSubscribe(Subscription arg1) {
         this.q = arg1;
         this.C.onSubscribe(arg1);
      }

      public void onNext(List<ByteBuffer> arg1) {
         for (ByteBuffer bytebuffer : arg1) {
            this.f = this.f + bytebuffer.remaining();
         }

         if (this.f > 524288) {
            this.q.cancel();
            this.C.onError(new IOException("Lyrics response too large"));
         } else {
            this.C.onNext(arg1);
         }
      }

      @Override
      public void onError(Throwable arg1) {
         this.C.onError(arg1);
      }

      @Override
      public void onComplete() {
         this.C.onComplete();
      }
   }
}

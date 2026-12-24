package com.larpclient;

import java.io.IOException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public final class LyricsController implements AutoCloseable {
   private final DesktopMediaPlatform u;
   private final LyricsLookupClient A;
   private final ScheduledExecutorService S;
   private final LinkedHashMap<String, LyricsController.Type_j> v = new LinkedHashMap<>(16, 0.75F, true);
   private volatile LyricsController.Type_r p = new LyricsController.Type_r(null, null, "Looking for Spotify desktop…");
   private volatile boolean a;
   private volatile CompletableFuture<ParticleColorHelper> T;
   private String f;
   private long c;
   private static LyricsController w;
   private static final Set<Object> L = Collections.newSetFromMap(new IdentityHashMap<>());

   public LyricsController() {
      this(DesktopMediaPlatform.QAsWb(), new LyricsLookupClient(), 750L);
   }

   LyricsController(DesktopMediaPlatform arg1, LyricsLookupClient arg2, long arg3) {
      this.u = arg1;
      this.A = arg2;
      this.S = Executors.newSingleThreadScheduledExecutor(arg0 -> {
         Thread thread = new Thread(arg0, "Larp Spotify lyrics");
         thread.setDaemon(true);
         return thread;
      });
      this.S.scheduleWithFixedDelay(this::YAsVoid, 0L, arg3, TimeUnit.MILLISECONDS);
   }

   public LyricsController.Type_r kAsWk_Type_r() {
      return this.p;
   }

   public static synchronized LyricsController oAsWk(Object arg0) {
      if (w == null) {
         w = new LyricsController();
      }

      L.add(arg0);
      return w;
   }

   public static synchronized void eAsVoid(Object arg0) {
      if (L.remove(arg0) && L.isEmpty() && w != null) {
         w.close();
         w = null;
      }
   }

   private void YAsVoid() {
      if (!this.a) {
         try {
            long i = System.nanoTime();
            if (this.T != null && this.T.isDone()) {
               ParticleColorHelper mr = this.T.join();
               long j = Math.min(mr.retryAfterSeconds(), 31536000L);
               long k = TimeUnit.SECONDS.toNanos(j);
               long l = j > 0L ? ThreadLocalRandom.current().nextLong(k / 4L + 1L) : 0L;
               long i1 = j > 0L ? i + k + l : 9223372036854775807L;
               this.v.put(this.f, new LyricsController.Type_j(mr, i1));
               if (this.v.size() > 16) {
                  this.v.remove(this.v.keySet().iterator().next());
               }

               if (mr.status().startsWith("Lyrics lookup rate limited") || mr.status().startsWith("Lyrics provider busy; retrying shortly")) {
                  this.c = i1;
               }

               this.T = null;
            }

            MediaSessionMetadata mediasessionmetadata = this.u.read();
            if (this.a) {
               return;
            }

            if (mediasessionmetadata == null) {
               this.tAsVoid(new LyricsController.Type_r(null, null, "Open Spotify desktop and play a song"));
               return;
            }

            String s1 = mediasessionmetadata.key();
            LyricsController.Type_j lyricscontroller$type_j = this.v.get(s1);
            if (lyricscontroller$type_j != null && lyricscontroller$type_j.expires != 9223372036854775807L && i >= lyricscontroller$type_j.expires) {
               this.v.remove(s1);
               lyricscontroller$type_j = null;
            }

            if (lyricscontroller$type_j == null && this.T == null && i >= this.c) {
               this.f = s1;
               this.T = this.A.qAsCompletableFuture(mediasessionmetadata);
               this.c = i + TimeUnit.SECONDS.toNanos(1L);
            }

            ParticleColorHelper mrx = lyricscontroller$type_j == null ? null : lyricscontroller$type_j.value;
            String s = lyricscontroller$type_j == null ? "Looking up lyrics…" : mrx.status();
            if (!mediasessionmetadata.playing()) {
               s = "Spotify paused: " + s;
            }

            this.tAsVoid(new LyricsController.Type_r(mediasessionmetadata, mrx, s));
         } catch (InterruptedException interruptedexception) {
            Thread.currentThread().interrupt();
         } catch (Exception exception) {
            if (!this.a) {
               this.tAsVoid(new LyricsController.Type_r(null, null, exception instanceof IOException ? exception.getMessage() : "Spotify lyrics unavailable"));
            }
         }
      }
   }

   private void tAsVoid(LyricsController.Type_r arg1) {
      if (!this.a) {
         if (!this.p.status.equals(arg1.status)) {
            ClientLog.GAsVoid("WorldLyrics", "{}", arg1.status);
         }

         this.p = arg1;
      }
   }

   @Override
   public void close() {
      this.a = true;
      this.S.shutdownNow();
      CompletableFuture completablefuture = this.T;
      if (completablefuture != null) {
         completablefuture.cancel(true);
      }

      this.u.close();
      this.A.close();
      this.p = new LyricsController.Type_r(null, null, "Spotify lyrics stopped");
   }

   private record Type_j(ParticleColorHelper value, long expires) {
   }

   public record Type_r(MediaSessionMetadata playback, ParticleColorHelper lyrics, String status) {
   }
}

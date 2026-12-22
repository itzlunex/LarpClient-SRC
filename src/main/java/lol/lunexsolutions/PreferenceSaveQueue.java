package lol.lunexsolutions;

import java.io.IOException;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

final class PreferenceSaveQueue implements AutoCloseable {
   private final PreferenceSaveQueue.Type_l Y;
   private final Map<Path, String> d = new LinkedHashMap<>();
   private final ScheduledThreadPoolExecutor M;
   private ScheduledFuture<?> Z;
   private volatile String r = "";
   private boolean U;

   PreferenceSaveQueue(PreferenceSaveQueue.Type_l arg1) {
      this.Y = arg1;
      this.M = new ScheduledThreadPoolExecutor(1, arg0 -> {
         Thread thread = new Thread(arg0, "lunex preferences");
         thread.setDaemon(true);
         return thread;
      });
      this.M.setRemoveOnCancelPolicy(true);
      this.M.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
   }

   synchronized void PAsVoid(Path arg1, String arg2) {
      if (this.U) {
         try {
            this.Y.TextStyleHelper(arg1, arg2);
            ClientLog.GenericVoidOps("Config", "Save requested after shutdown began; wrote {} directly", arg1.getFileName());
         } catch (RuntimeException | IOException ioexception) {
            this.r = "Save failed while closing; see the Config log.";
            ClientLog.lAsVoid("Config", "Save after shutdown failed for " + arg1.getFileName(), ioexception);
         }
      } else {
         this.d.put(arg1, arg2);
         if (this.Z != null) {
            this.Z.cancel(false);
         }

         this.Z = this.M.schedule((Runnable)this::kAsVoid, 250L, TimeUnit.MILLISECONDS);
      }
   }

   String iAsString() {
      return this.r;
   }

   private void kAsVoid() {
      LinkedHashMap<Path, String> linkedhashmap;
      synchronized (this) {
         linkedhashmap = new LinkedHashMap<>(this.d);
         this.d.clear();
      }

      for (Entry<Path, String> entry : linkedhashmap.entrySet()) {
         try {
            this.Y.TextStyleHelper(entry.getKey(), entry.getValue());
         } catch (RuntimeException | IOException ioexception) {
            synchronized (this) {
               this.d.putIfAbsent(entry.getKey(), entry.getValue());
            }

            if (this.r.isEmpty()) {
               ClientLog.lAsVoid("Config", "Deferred save failed; snapshot retained for retry", ioexception);
            }

            this.r = "Save failed. Changes are retained for retry; see the Config log.";
         }
      }

      synchronized (this) {
         if (this.d.isEmpty()) {
            this.r = "";
         }
      }
   }

   void lAsVoid(Path arg1, String arg2) throws IOException {
      synchronized (this) {
         if (this.U) {
            this.d.remove(arg1);
            this.Y.TextStyleHelper(arg1, arg2);
            return;
         }
      }

      kAsVoid(this.M.submit(() -> {
         synchronized (this) {
            this.d.remove(arg1);
         }

         this.Y.TextStyleHelper(arg1, arg2);
         return null;
      }));
      synchronized (this) {
         if (this.d.isEmpty()) {
            this.r = "";
         }
      }
   }

   void tAsVoid() throws IOException {
      boolean flag;
      synchronized (this) {
         flag = this.U;
      }

      if (flag) {
         this.kAsVoid();
      } else {
         kAsVoid(this.M.submit((Runnable)this::kAsVoid));
      }

      synchronized (this) {
         if (!this.d.isEmpty()) {
            throw new IOException(this.r);
         }
      }
   }

   private static void kAsVoid(Future<?> arg0) throws IOException {
      try {
         arg0.get();
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
         throw new IOException("Save interrupted", interruptedexception);
      } catch (ExecutionException executionexception) {
         throw new IOException("Save failed", executionexception.getCause());
      }
   }

   @Override
   public void close() throws IOException {
      try {
         this.tAsVoid();
      } finally {
         synchronized (this) {
            this.U = true;
         }

         this.M.shutdown();
      }
   }

   @FunctionalInterface
   interface Type_l {
      void TextStyleHelper(Path arg1, String arg2) throws IOException;
   }
}

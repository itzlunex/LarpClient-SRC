package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class ActivityQueueStore implements AutoCloseable {
   private final Path l;
   private final Consumer<String> d;
   private final ExecutorService G = Executors.newSingleThreadExecutor(arg0 -> new Thread(arg0, "lunex-activity-IO"));
   private final AtomicReference<JsonObject> F = new AtomicReference<>();
   private boolean a;
   private boolean H;

   public ActivityQueueStore(Path arg1, Consumer<String> arg2) {
      this.l = arg1;
      this.d = arg2;
   }

   public CompletableFuture<JsonObject> gAsCompletableFuture() {
      return CompletableFuture.supplyAsync(() -> {
         try {
            if (!Files.exists(this.l)) {
               return null;
            } else if (Files.size(this.l) > 65536L) {
               throw new IllegalArgumentException();
            } else {
               JsonObject jsonobject = JsonParser.parseString(Files.readString(this.l)).getAsJsonObject();
               if (jsonobject.get("format").getAsInt() != 1) {
                  throw new IllegalArgumentException();
               } else {
                  return jsonobject;
               }
            }
         } catch (Exception exception1) {
            this.d.accept("Activity queue unreadable; starting empty without replacing the damaged file");

            try {
               Files.move(this.l, this.l.resolveSibling(this.l.getFileName() + ".invalid-" + System.currentTimeMillis()));
            } catch (Exception exception) {
            }

            return null;
         }
      }, this.G);
   }

   public <T> CompletableFuture<T> PAsCompletableFuture(Supplier<T> arg1) {
      return CompletableFuture.supplyAsync(arg1, this.G);
   }

   public synchronized void oAsVoid(JsonObject arg1) {
      if (!this.H) {
         this.F.set(arg1.deepCopy());
         if (!this.a) {
            this.a = true;
            this.G.execute(this::ItemStackHelper);
         }
      }
   }

   private void ItemStackHelper() {
      while (true) {
         JsonObject jsonobject;
         synchronized (this) {
            jsonobject = this.F.getAndSet(null);
            if (jsonobject == null) {
               this.a = false;
               return;
            }
         }

         try {
            LAsVoid(this.l, jsonobject);
         } catch (Exception exception) {
            this.d.accept("Activity checkpoint failed; retaining in-memory queue until the next checkpoint");
         }
      }
   }

   public static void LAsVoid(Path arg0, JsonObject arg1) throws IOException {
      byte[] abyte = arg1.toString().getBytes(StandardCharsets.UTF_8);
      if (abyte.length > 65536) {
         throw new IOException("Activity queue too large");
      } else {
         Files.createDirectories(arg0.getParent());
         Path path = Files.createTempFile(arg0.getParent(), ".activity-", ".tmp");

         try {
            try {
               Files.setPosixFilePermissions(path, PosixFilePermissions.fromString("rw-------"));
            } catch (UnsupportedOperationException unsupportedoperationexception) {
            }

            try (FileChannel filechannel = FileChannel.open(path, StandardOpenOption.WRITE)) {
               ByteBuffer bytebuffer = ByteBuffer.wrap(abyte);

               while (bytebuffer.hasRemaining()) {
                  filechannel.write(bytebuffer);
               }

               filechannel.force(true);
            }

            Files.move(path, arg0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } finally {
            Files.deleteIfExists(path);
         }
      }
   }

   @Override
   public synchronized void close() {
      this.H = true;
      this.G.shutdown();
   }
}

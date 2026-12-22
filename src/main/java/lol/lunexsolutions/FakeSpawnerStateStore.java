package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class FakeSpawnerStateStore {
   private FakeSpawnerStateStore() {
   }

   public static JsonObject MAsJsonObject(Path arg0) throws IOException {
      if (!Files.exists(arg0)) {
         return new JsonObject();
      } else {
         try {
            return JsonParser.parseString(Files.readString(arg0)).getAsJsonObject();
         } catch (RuntimeException runtimeexception) {
            Path path = arg0.resolveSibling(arg0.getFileName() + ".invalid-" + System.currentTimeMillis());
            Files.copy(arg0, path);
            ClientLog.lAsVoid("FakeSpawner", "Malformed JSON preserved AtEStateHelper " + path + "; recovering empty state", runtimeexception);
            return new JsonObject();
         }
      }
   }

   public static void VAsVoid(Path arg0, String arg1) throws IOException {
      Files.createDirectories(arg0.getParent());
      Path path = Files.createTempFile(arg0.getParent(), "spawner-", ".tmp");

      try {
         Files.writeString(path, arg1);

         try {
            Files.move(path, arg0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException atomicmovenotsupportedexception) {
            Files.move(path, arg0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(path);
      }
   }
}

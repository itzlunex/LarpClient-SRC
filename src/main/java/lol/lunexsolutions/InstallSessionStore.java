package lol.lunexsolutions;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

final class InstallSessionStore {
   private final Path C;
   private final Path e;

   InstallSessionStore(Path arg1, Path arg2) {
      this.C = arg1;
      this.e = arg2;
   }

   String RAsString() {
      String s = xAsString(this.C);
      return s.isEmpty() ? xAsString(this.e) : s;
   }

   String pAsString(String arg1) {
      String s = xAsString(this.e);
      return s.equals(arg1) ? "" : s;
   }

   InstallSessionStore.Type_r QAsNi_Type_r(String arg1, boolean arg2) {
      IOException ioexception = null;
      IOException ioexception1 = null;

      try {
         zAsVoid(this.C, arg1);
      } catch (IOException ioexception3) {
         ioexception = ioexception3;
      }

      if (!arg1.isBlank() && (arg2 || !Files.exists(this.e))) {
         try {
            zAsVoid(this.e, arg1);
         } catch (IOException ioexception2) {
            ioexception1 = ioexception2;
         }
      }

      return new InstallSessionStore.Type_r(ioexception, ioexception1);
   }

   private static String xAsString(Path arg0) {
      try {
         if (Files.size(arg0) > 4096L) {
            return "";
         } else {
            JsonObject jsonobject = JsonParser.parseString(Files.readString(arg0)).getAsJsonObject();
            String s = jsonobject.get("installToken").getAsString();
            return s.matches("[a-f0-9]{64}") ? s : "";
         }
      } catch (RuntimeException | IOException ioexception) {
         return "";
      }
   }

   private static void zAsVoid(Path arg0, String arg1) throws IOException {
      Files.createDirectories(arg0.getParent());
      DeviceIdentityStore.uAsVoid(arg0.getParent(), true);
      JsonObject jsonobject = new JsonObject();
      jsonobject.addProperty("installToken", arg1);
      Path path = Files.createTempFile(arg0.getParent(), "auth-", ".tmp");

      try {
         DeviceIdentityStore.uAsVoid(path, false);
         Files.writeString(path, jsonobject.toString());

         try {
            Files.move(path, arg0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException atomicmovenotsupportedexception) {
            Files.move(path, arg0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(path);
      }
   }

   record Type_r(IOException localFailure, IOException sharedFailure) {
   }
}

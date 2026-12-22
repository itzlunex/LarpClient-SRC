package lol.lunexsolutions;

import java.io.IOException;
import java.util.Locale;

public interface DesktopMediaPlatform extends AutoCloseable {
   MediaSessionMetadata read() throws IOException, InterruptedException;

   @Override
   default void close() {
   }

   static DesktopMediaPlatform QAsWb() {
      String s = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
      if (s.contains("linux")) {
         return new LinuxMediaSessions();
      } else if (s.contains("windows")) {
         return new WindowsMediaSessions();
      } else {
         return () -> {
            throw new IOException("Spotify lyrics support Windows and Linux desktop apps");
         };
      }
   }
}

package lol.lunexsolutions;

import java.io.IOException;
import java.io.StringReader;
import java.lang.ProcessBuilder.Redirect;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringJoiner;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

public final class LinuxMediaSessions implements DesktopMediaPlatform {
   private static final String y = "org.mpris.MediaPlayer2.";
   private static final String D = "org.freedesktop.DBus";
   private static final long k = 2000000000L;
   private static final String x = "<track><id>{{markup_escape(mpris:trackid)}}</id><title>{{markup_escape(title)}}</title><artist>{{markup_escape(artist)}}</artist><album>{{markup_escape(album)}}</album><duration>{{mpris:length}}</duration><position>{{position}}</position><status>{{status}}</status></track>";
   private volatile DbusSession c;
   private volatile Process G;
   private boolean P;
   private boolean A;
   private boolean t;
   private boolean j;

   @Override
   public MediaSessionMetadata read() throws IOException, InterruptedException {
      if (this.PAsBoolean()) {
         return null;
      } else {
         long i = System.nanoTime() + 2000000000L;
         DbusSession dbussession = this.c;
         if (dbussession == null) {
            try {
               dbussession = DbusSession.iAsRk(i);
            } catch (IOException ioexception1) {
               if (!this.t) {
                  ClientLog.oAsVoid("WorldLyrics", "Linux session bus unavailable ({}); trying playerctl", ioexception1.getMessage());
                  this.t = true;
               }

               return this.SAsX8(ioexception1);
            }

            synchronized (this) {
               if (this.P) {
                  dbussession.close();
                  return null;
               }

               this.c = dbussession;
            }

            if (!this.A) {
               ClientLog.GenericVoidOps("WorldLyrics", "Direct Linux MPRIS reader ready on the D-Bus session bus");
               this.A = true;
            }

            this.t = false;
         }

         try {
            MediaSessionMetadata mediasessionmetadata = jAsX8(dbussession, i);
            if (mediasessionmetadata == null && !this.j && Files.exists(Path.of("/.flatpak-info"))) {
               ClientLog.GenericVoidOps(
                  "WorldLyrics", "Flatpak launcher detected; if Spotify is playing, allow org.mpris.MediaPlayer2.spotify with flatpak override --talk-name"
               );
               this.j = true;
            }

            return mediasessionmetadata;
         } catch (InterruptedException | IOException ioexception) {
            this.mAsVoid(dbussession);
            if (!(ioexception instanceof InterruptedException) && !this.PAsBoolean()) {
               throw new IOException("Spotify media session query failed; retrying", ioexception);
            } else {
               throw ioexception;
            }
         } catch (RuntimeException runtimeexception) {
            this.mAsVoid(dbussession);
            if (this.PAsBoolean()) {
               return null;
            } else {
               throw new IOException("Spotify returned invalid media metadata", runtimeexception);
            }
         }
      }
   }

   static MediaSessionMetadata jAsX8(DbusSession arg0, long arg1) throws IOException, InterruptedException {
      List list = arg0.JAsList("org.freedesktop.DBus", "/org/freedesktop/DBus", "org.freedesktop.DBus", "ListNames", arg1);
      if (list != null && list.size() == 1 && list.getFirst() instanceof List list1) {
         MediaSessionMetadata mediasessionmetadata = null;

         for (Object object : list1.stream().filter(var0x -> var0x instanceof String s && RAsBoolean(s)).sorted().toList()) {
            List list2 = arg0.JAsList(
               (String)object, "/org/mpris/MediaPlayer2", "org.freedesktop.DBus.Properties", "GetAll", arg1, "org.mpris.MediaPlayer2.Player"
            );
            if (list2 != null && list2.size() == 1 && list2.getFirst() instanceof Map map) {
               MediaSessionMetadata mediasessionmetadata1 = cAsX8(map, System.nanoTime());
               if (mediasessionmetadata1 != null && (mediasessionmetadata == null || mediasessionmetadata1.playing() && !mediasessionmetadata.playing())) {
                  mediasessionmetadata = mediasessionmetadata1;
               }

               if (mediasessionmetadata != null && mediasessionmetadata.playing()) {
                  break;
               }
            }
         }

         return mediasessionmetadata;
      } else {
         throw new IOException("D-Bus session returned invalid player names");
      }
   }

   static boolean RAsBoolean(String arg0) {
      return arg0.startsWith("org.mpris.MediaPlayer2.") && arg0.substring("org.mpris.MediaPlayer2.".length()).toLowerCase(Locale.ROOT).contains("spotify");
   }

   static MediaSessionMetadata cAsX8(Map<?, ?> arg0, long arg1) throws IOException {
      if (arg0.get("Metadata") instanceof Map map) {
         String s3 = yAsString(map.get("xesam:title"));
         String s = yAsString(map.get("xesam:artist"));
         if (!s3.isBlank() && !s.isBlank()) {
            String s1 = yAsString(map.get("xesam:album"));
            String s2 = yAsString(map.get("mpris:trackid"));
            if (s3.length() <= 512 && s.length() <= 512 && s1.length() <= 512 && s2.length() <= 1024) {
               double d0 = Math.max(0.0, FAsDouble(map.get("mpris:length")));
               double PDoubleOps = Math.max(0.0, FAsDouble(arg0.get("Position")));
               if (d0 > 0.0) {
                  PDoubleOps = Math.min(d0, PDoubleOps);
               }

               return new MediaSessionMetadata(s2, s3, s, s1, d0, PDoubleOps, "Playing".equals(arg0.get("PlaybackStatus")), arg1);
            } else {
               throw new IOException("Oversized Spotify media metadata");
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static String yAsString(Object arg0) {
      if (arg0 instanceof String s) {
         return s.strip();
      } else if (arg0 instanceof List list) {
         StringJoiner stringjoiner = new StringJoiner(", ");

         for (Object object : list) {
            if (object instanceof String s1 && !s1.isBlank()) {
               stringjoiner.add(s1.strip());
            }
         }

         return stringjoiner.toString();
      } else {
         return "";
      }
   }

   private static double FAsDouble(Object arg0) {
      if (arg0 instanceof Double d0) {
         return Double.isFinite(d0) ? d0 / 1000000.0 : 0.0;
      } else {
         return arg0 instanceof Long olong ? olong.longValue() / 1000000.0 : 0.0;
      }
   }

   private MediaSessionMetadata SAsX8(IOException arg1) throws IOException, InterruptedException {
      Process process;
      try {
         synchronized (this) {
            if (this.P) {
               return null;
            }

            process = new ProcessBuilder(
                  "playerctl",
                  "--player=spotify",
                  "metadata",
                  "--format",
                  "<track><id>{{markup_escape(mpris:trackid)}}</id><title>{{markup_escape(title)}}</title><artist>{{markup_escape(artist)}}</artist><album>{{markup_escape(album)}}</album><duration>{{mpris:length}}</duration><position>{{position}}</position><status>{{status}}</status></track>"
               )
               .redirectError(Redirect.DISCARD)
               .start();
            this.G = process;
         }
      } catch (IOException ioexception1) {
         IOException ioexception = new IOException("Spotify needs the desktop D-Bus session or playerctl (" + arg1.getMessage() + ")", ioexception1);
         ioexception.addSuppressed(arg1);
         throw ioexception;
      }

      Object object;
      try {
         CompletableFuture completablefuture = CompletableFuture.supplyAsync(() -> {
            try {
               return process.getInputStream().readNBytes(16385);
            } catch (IOException ioexception2) {
               return new byte[0];
            }
         });
         if (!process.waitFor(2L, TimeUnit.SECONDS)) {
            throw new IOException("Spotify media query timed out");
         }

         if (process.exitValue() == 0) {
            byte[] abyte = (byte[])completablefuture.get(1L, TimeUnit.SECONDS);
            if (abyte.length > 16384) {
               throw new IOException("Spotify metadata is too large");
            }

            return sAsX8(new String(abyte, StandardCharsets.UTF_8), System.nanoTime());
         }

         object = null;
      } catch (TimeoutException | ExecutionException executionexception) {
         throw new IOException("Spotify media query failed", executionexception);
      } finally {
         process.destroyForcibly();
         this.G = null;
      }

      return (MediaSessionMetadata)object;
   }

   public static MediaSessionMetadata sAsX8(String arg0, long arg1) throws IOException {
      try {
         DocumentBuilderFactory documentbuilderfactory = DocumentBuilderFactory.newInstance();
         documentbuilderfactory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
         documentbuilderfactory.setFeature("http://xml.org/sax/features/external-general-entities", false);
         documentbuilderfactory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
         Element element = documentbuilderfactory.newDocumentBuilder().parse(new InputSource(new StringReader(arg0))).getDocumentElement();
         String s = PAsString(element, "title");
         String s1 = PAsString(element, "artist");
         return !s.isBlank() && !s1.isBlank()
            ? new MediaSessionMetadata(
               PAsString(element, "id"),
               s,
               s1,
               PAsString(element, "album"),
               AAsDouble(element, "duration") / 1000000.0,
               AAsDouble(element, "position") / 1000000.0,
               PAsString(element, "status").equals("Playing"),
               arg1
            )
            : null;
      } catch (Exception exception) {
         throw new IOException("Spotify returned invalid media metadata", exception);
      }
   }

   private static String PAsString(Element arg0, String arg1) {
      NodeList nodelist = arg0.getElementsByTagName(arg1);
      return nodelist.getLength() == 0 ? "" : nodelist.item(0).getTextContent().strip();
   }

   private static double AAsDouble(Element arg0, String arg1) {
      String s = PAsString(arg0, arg1);
      return s.isEmpty() ? 0.0 : Double.parseDouble(s);
   }

   private synchronized boolean PAsBoolean() {
      return this.P;
   }

   private synchronized void mAsVoid(DbusSession arg1) {
      if (this.c == arg1) {
         this.c = null;
      }

      arg1.close();
   }

   @Override
   public void close() {
      DbusSession dbussession;
      Process process;
      synchronized (this) {
         this.P = true;
         dbussession = this.c;
         this.c = null;
         process = this.G;
      }

      if (dbussession != null) {
         dbussession.close();
      }

      if (process != null) {
         process.destroyForcibly();
      }
   }
}

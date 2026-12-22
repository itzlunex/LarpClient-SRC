package lol.lunexsolutions;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ByteChannel;
import java.nio.channels.SocketChannel;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

final class DiscordPipeLocator {
   static final int q = 65536;

   static List<String> XAsList(String arg0, Map<String, String> arg1) {
      ArrayList arraylist = new ArrayList();
      if (arg0.toLowerCase(Locale.ROOT).startsWith("windows")) {
         for (int i = 0; i < 10; i++) {
            arraylist.add("\\\\?\\pipe\\discord-ipc-" + i);
         }
      } else {
         LinkedHashSet linkedhashset = new LinkedHashSet();

         for (String s : List.of("XDG_RUNTIME_DIR", "TMPDIR", "TMP", "TEMP")) {
            String s1 = arg1.get(s);
            if (s1 != null && !s1.isBlank()) {
               linkedhashset.add(s1);
            }
         }

         linkedhashset.add("/tmp");

         for (Object _o : linkedhashset) {
            String s3 = (String)_o;
            for (String s2 : List.of("", "app/com.discordapp.Discord", "snap.discord")) {
               for (int j = 0; j < 10; j++) {
                  arraylist.add(Path.of(s3).resolve(s2).resolve("discord-ipc-" + j).toString());
               }
            }
         }
      }

      return List.copyOf(arraylist);
   }

   static ByteChannel iAsByteChannel(String arg0) throws IOException {
      if (arg0.startsWith("\\\\?\\pipe\\")) {
         return new DiscordPipeChannel(arg0);
      } else {
         SocketChannel socketchannel = SocketChannel.open(StandardProtocolFamily.UNIX);

         try {
            socketchannel.configureBlocking(false);
            socketchannel.connect(UnixDomainSocketAddress.of(arg0));
            long i = System.nanoTime() + TimeUnit.SECONDS.toNanos(1L);

            while (!socketchannel.finishConnect()) {
               if (System.nanoTime() >= i) {
                  throw new IOException("Discord socket connect timed out");
               }

               AAsVoid();
            }

            socketchannel.configureBlocking(true);
            return socketchannel;
         } catch (RuntimeException | IOException ioexception) {
            socketchannel.close();
            throw ioexception;
         }
      }
   }

   static void NAsVoid(ByteChannel arg0, int arg1, byte[] arg2) throws IOException {
      if (arg2.length > 65536) {
         throw new IOException("Oversized Discord IPC frame");
      } else {
         ByteBuffer bytebuffer = ByteBuffer.allocate(8 + arg2.length).order(ByteOrder.LITTLE_ENDIAN);
         bytebuffer.putInt(arg1).putInt(arg2.length).put(arg2).flip();

         while (bytebuffer.hasRemaining()) {
            if (arg0.write(bytebuffer) == 0) {
               AAsVoid();
            }
         }
      }
   }

   static DiscordPipeLocator.Type_i cAsXg_Type_i(ByteChannel arg0) throws IOException {
      ByteBuffer bytebuffer = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
      RAsVoid(arg0, bytebuffer);
      bytebuffer.flip();
      int i = bytebuffer.getInt();
      int j = bytebuffer.getInt();
      if (i >= 0 && i <= 4 && j >= 0 && j <= 65536) {
         ByteBuffer bytebuffer1 = ByteBuffer.allocate(j);
         RAsVoid(arg0, bytebuffer1);
         return new DiscordPipeLocator.Type_i(i, bytebuffer1.array());
      } else {
         throw new IOException("Invalid Discord IPC frame header");
      }
   }

   private static void RAsVoid(ByteChannel arg0, ByteBuffer arg1) throws IOException {
      while (arg1.hasRemaining()) {
         int i = arg0.read(arg1);
         if (i < 0) {
            throw new EOFException("Discord IPC closed");
         }

         if (i == 0) {
            AAsVoid();
         }
      }
   }

   private static void AAsVoid() throws InterruptedIOException {
      try {
         Thread.sleep(25L);
      } catch (InterruptedException interruptedexception) {
         Thread.currentThread().interrupt();
         throw new InterruptedIOException("Discord IPC interrupted");
      }
   }

   private DiscordPipeLocator() {
   }

   record Type_i(int opcode, byte[] data) {
   }
}

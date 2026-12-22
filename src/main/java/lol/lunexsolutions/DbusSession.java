package lol.lunexsolutions;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

final class DbusSession implements AutoCloseable {
   static final int l = 1048576;
   private static final int b = 32;
   private static final int i = 65536;
   private final SocketChannel g;
   private final Selector C;
   private int q;
   private volatile boolean h;

   DbusSession(SocketChannel arg1, String arg2, long arg3) throws IOException, InterruptedException {
      this.g = arg1;
      arg1.configureBlocking(false);
      this.C = Selector.open();

      try {
         arg1.register(this.C, 0);
         this.GenericVoidOps(arg2, arg3);
         if (this.JAsList("org.freedesktop.DBus", "/org/freedesktop/DBus", "org.freedesktop.DBus", "Hello", arg3) == null) {
            throw new IOException("D-Bus session refused Hello");
         }
      } catch (InterruptedException | RuntimeException | IOException ioexception) {
         this.C.close();
         throw ioexception;
      }
   }

   static DbusSession iAsRk(long arg0) throws IOException, InterruptedException {
      String s = EAsString();
      IOException ioexception = null;

      for (String s1 : wAsList(System.getenv("DBUS_SESSION_BUS_ADDRESS"), System.getenv("XDG_RUNTIME_DIR"), s)) {
         if (Files.exists(Path.of(s1))) {
            SocketChannel socketchannel = null;

            try {
               socketchannel = SocketChannel.open(UnixDomainSocketAddress.of(s1));
               DbusSession dbussession = new DbusSession(socketchannel, s, arg0);
               socketchannel = null;
               return dbussession;
            } catch (IOException ioexception1) {
               ioexception = ioexception1;
            } finally {
               if (socketchannel != null) {
                  socketchannel.close();
               }
            }
         }
      }

      throw ioexception != null ? ioexception : new IOException("No D-Bus session socket found");
   }

   static List<String> wAsList(String arg0, String arg1, String arg2) {
      LinkedHashSet linkedhashset = new LinkedHashSet();
      if (arg0 != null) {
         for (String s : arg0.split(";")) {
            int i = s.indexOf(58);
            if (i >= 0 && s.substring(0, i).equals("unix")) {
               for (String s1 : s.substring(i + 1).split(",")) {
                  if (s1.startsWith("path=")) {
                     String s2 = pAsString(s1.substring(5));
                     if (s2 != null && !s2.isEmpty()) {
                        linkedhashset.add(s2);
                     }
                  }
               }
            }
         }
      }

      if (arg1 != null && arg1.startsWith("/")) {
         linkedhashset.add(arg1.replaceAll("/+$", "") + "/bus");
      }

      if (arg2 != null && arg2.matches("\\d{1,10}")) {
         linkedhashset.add("/run/user/" + arg2 + "/bus");
      }

      return List.copyOf(linkedhashset);
   }

   private static String pAsString(String arg0) {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      for (int i = 0; i < arg0.length(); i++) {
         char c0 = arg0.charAt(i);
         if (c0 != '%') {
            bytearrayoutputstream.write(c0);
         } else {
            if (i + 2 >= arg0.length()) {
               return null;
            }

            int j = Character.digit(arg0.charAt(i + 1), 16);
            int k = Character.digit(arg0.charAt(i + 2), 16);
            if (j < 0 || k < 0) {
               return null;
            }

            bytearrayoutputstream.write(j << 4 | k);
            i += 2;
         }
      }

      return bytearrayoutputstream.toString(StandardCharsets.UTF_8);
   }

   private static String EAsString() throws IOException {
      try {
         return String.valueOf(Files.getAttribute(Path.of("/proc/self"), "unix:uid"));
      } catch (IllegalArgumentException | UnsupportedOperationException unsupportedoperationexception) {
         throw new IOException("Cannot determine the Linux user for D-Bus", unsupportedoperationexception);
      }
   }

   private void GenericVoidOps(String arg1, long arg2) throws IOException, InterruptedException {
      StringBuilder stringbuilder = new StringBuilder();

      for (byte AuraEffectDispatcher : arg1.getBytes(StandardCharsets.US_ASCII)) {
         stringbuilder.append(String.format(Locale.ROOT, "%02x", AuraEffectDispatcher));
      }

      this.xAsVoid(ByteBuffer.wrap(("\u0000AUTH EXTERNAL " + stringbuilder + "\r\n").getBytes(StandardCharsets.US_ASCII)), arg2);
      if (!this.WAsString(arg2).startsWith("OK ")) {
         throw new IOException("D-Bus session rejected authentication");
      } else {
         this.xAsVoid(ByteBuffer.wrap("BEGIN\r\n".getBytes(StandardCharsets.US_ASCII)), arg2);
      }
   }

   private String WAsString(long arg1) throws IOException, InterruptedException {
      StringBuilder stringbuilder = new StringBuilder();
      ByteBuffer bytebuffer = ByteBuffer.allocate(1);

      while (stringbuilder.length() < 512) {
         this.nAsVoid(bytebuffer.clear(), arg1);
         char c0 = (char)(bytebuffer.get(0) & 255);
         if (c0 == '\n') {
            return stringbuilder.toString().strip();
         }

         stringbuilder.append(c0);
      }

      throw new IOException("Oversized D-Bus authentication reply");
   }

   List<Object> JAsList(String arg1, String arg2, String arg3, String arg4, long arg5, String... arg7) throws IOException, InterruptedException {
      this.q = this.q == 2147483647 ? 1 : this.q + 1;
      int i = this.q;
      this.xAsVoid(XAsByteBuffer(i, arg1, arg2, arg3, arg4, arg7), arg5);

      while (System.nanoTime() - arg5 < 0L) {
         DbusSession.Type_k dbussession$type_k = new DbusSession.Type_k(this.BAsByteBuffer(arg5));
         if (dbussession$type_k.b == i && (dbussession$type_k.q == 2 || dbussession$type_k.q == 3)) {
            return dbussession$type_k.q == 3 ? null : dbussession$type_k.xAsList();
         }
      }

      throw new IOException("D-Bus request timed out");
   }

   static ByteBuffer XAsByteBuffer(int arg0, String arg1, String arg2, String arg3, String arg4, String... arg5) {
      ByteBuffer bytebuffer = ByteBuffer.allocate(4096).order(ByteOrder.LITTLE_ENDIAN);
      bytebuffer.put((byte)108).put((byte)1).put((byte)0).put((byte)1).putInt(0).putInt(arg0).putInt(0);
      xAsVoid(bytebuffer, 1, "o", arg2);
      xAsVoid(bytebuffer, 6, "s", arg1);
      xAsVoid(bytebuffer, 2, "s", arg3);
      xAsVoid(bytebuffer, 3, "s", arg4);
      if (arg5.length > 0) {
         xAsVoid(bytebuffer, 8, "g", "s".repeat(arg5.length));
      }

      bytebuffer.putInt(12, bytebuffer.position() - 16);
      TextStyleHelper(bytebuffer, 8);
      int i = bytebuffer.position();

      for (String s : arg5) {
         ChunkRegionHelper(bytebuffer, s);
      }

      bytebuffer.putInt(4, bytebuffer.position() - i);
      return bytebuffer.flip();
   }

   private static void xAsVoid(ByteBuffer arg0, int arg1, String arg2, String arg3) {
      TextStyleHelper(arg0, 8);
      arg0.put((byte)arg1);
      EAsVoid(arg0, arg2);
      if (arg2.equals("g")) {
         EAsVoid(arg0, arg3);
      } else {
         ChunkRegionHelper(arg0, arg3);
      }
   }

   private static void TextStyleHelper(ByteBuffer arg0, int arg1) {
      while (arg0.position() % arg1 != 0) {
         arg0.put((byte)0);
      }
   }

   private static void ChunkRegionHelper(ByteBuffer arg0, String arg1) {
      byte[] abyte = arg1.getBytes(StandardCharsets.UTF_8);
      TextStyleHelper(arg0, 4);
      arg0.putInt(abyte.length).put(abyte).put((byte)0);
   }

   private static void EAsVoid(ByteBuffer arg0, String arg1) {
      byte[] abyte = arg1.getBytes(StandardCharsets.US_ASCII);
      arg0.put((byte)abyte.length).put(abyte).put((byte)0);
   }

   private ByteBuffer BAsByteBuffer(long arg1) throws IOException, InterruptedException {
      ByteBuffer bytebuffer = ByteBuffer.allocate(16);
      this.nAsVoid(bytebuffer, arg1);
      byte AuraEffectDispatcher = bytebuffer.get(0);
      if (AuraEffectDispatcher != 108 && AuraEffectDispatcher != 66) {
         throw new IOException("Invalid D-Bus message");
      } else {
         bytebuffer.order(AuraEffectDispatcher == 108 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
         long i = bytebuffer.getInt(12) & 4294967295L;
         long j = bytebuffer.getInt(4) & 4294967295L;
         long k = (16L + i + 7L & -8L) + j;
         if (bytebuffer.get(3) == 1 && k <= 1048576L) {
            ByteBuffer bytebuffer1 = ByteBuffer.allocate((int)k).order(bytebuffer.order());
            bytebuffer1.put(bytebuffer.flip());
            this.nAsVoid(bytebuffer1, arg1);
            return bytebuffer1.flip();
         } else {
            throw new IOException("Unsupported or oversized D-Bus message");
         }
      }
   }

   private void nAsVoid(ByteBuffer arg1, long arg2) throws IOException, InterruptedException {
      while (arg1.hasRemaining()) {
         int i = this.g.read(arg1);
         if (i < 0) {
            throw new EOFException("D-Bus session closed the connection");
         }

         if (i == 0) {
            this.yAsVoid(1, arg2);
         }
      }
   }

   private void xAsVoid(ByteBuffer arg1, long arg2) throws IOException, InterruptedException {
      while (arg1.hasRemaining()) {
         if (this.g.write(arg1) == 0) {
            this.yAsVoid(4, arg2);
         }
      }
   }

   private void yAsVoid(int arg1, long arg2) throws IOException, InterruptedException {
      if (this.h) {
         throw new IOException("D-Bus session closed");
      } else {
         long i = arg2 - System.nanoTime();
         if (i <= 0L) {
            throw new IOException("D-Bus request timed out");
         } else {
            try {
               SelectionKey selectionkey = this.g.keyFor(this.C);
               if (selectionkey == null) {
                  throw new IOException("D-Bus session closed");
               }

               selectionkey.interestOps(arg1);
               this.C.select(Math.max(1L, TimeUnit.NANOSECONDS.toMillis(i)));
               this.C.selectedKeys().clear();
            } catch (CancelledKeyException | ClosedSelectorException closedselectorexception) {
               throw new IOException("D-Bus session closed", closedselectorexception);
            }

            if (Thread.interrupted()) {
               throw new InterruptedException("D-Bus request interrupted");
            } else if (this.h) {
               throw new IOException("D-Bus session closed");
            }
         }
      }
   }

   @Override
   public void close() {
      this.h = true;

      try {
         this.g.close();
      } catch (IOException ioexception1) {
      }

      try {
         this.C.close();
      } catch (IOException ioexception) {
      }
   }

   static final class Type_k {
      private final ByteBuffer w;
      private final int Y;
      private int c;
      private int I;
      final int q;
      long b;
      private String m = "";

      Type_k(ByteBuffer arg1) throws IOException {
         this.w = arg1;
         if (arg1.limit() < 16) {
            throw MAsIOException();
         } else {
            this.q = arg1.get(1);
            this.Y = (int)(16L + (arg1.getInt(12) & 4294967295L) + 7L & -8L);
            this.c = 12;
            Object object = this.WAsObject("a(yv)", new int[1], 0);
            if (object instanceof List) {
               for (Object object1 : (List)object) {
                  List list = (List)object1;
                  long i = (Long)list.get(0);
                  if (i == 5L && list.get(1) instanceof Long olong) {
                     this.b = olong;
                  }

                  if (i == 8L && list.get(1) instanceof String s) {
                     this.m = s;
                  }

                  if (i == 9L && !Long.valueOf(0L).equals(list.get(1))) {
                     throw new IOException("Unexpected D-Bus file descriptors");
                  }
               }

               if (this.c > this.Y || this.Y > arg1.limit()) {
                  throw MAsIOException();
               }
            } else {
               throw MAsIOException();
            }
         }
      }

      List<Object> xAsList() throws IOException {
         this.c = this.Y;
         ArrayList arraylist = new ArrayList();
         int[] aint = new int[]{0};

         while (aint[0] < this.m.length()) {
            arraylist.add(this.WAsObject(this.m, aint, 0));
         }

         if (this.c != this.w.limit()) {
            throw MAsIOException();
         } else {
            return arraylist;
         }
      }

      private Object WAsObject(String arg1, int[] arg2, int arg3) throws IOException {
         if (arg3 <= 32 && arg2[0] < arg1.length() && ++this.I <= 65536) {
            char c0 = arg1.charAt((int)(arg2[0]++));
            switch (c0) {
               case '(':
                  this.LAsInt(8, 0);
                  ArrayList arraylist = new ArrayList();

                  while (arg2[0] < arg1.length() && arg1.charAt(arg2[0]) != ')') {
                     arraylist.add(this.WAsObject(arg1, arg2, arg3 + 1));
                  }

                  if (arg2[0]++ < arg1.length() && !arraylist.isEmpty()) {
                     return arraylist;
                  } else {
                     throw MAsIOException();
                  }
               case 'a':
                  long i = this.w.getInt(this.LAsInt(4, 4)) & 4294967295L;
                  int j = jAsInt(arg1, arg2[0], arg3 + 1);
                  String s = arg1.substring(arg2[0], j);
                  arg2[0] = j;
                  this.LAsInt(hAsInt(s.charAt(0)), 0);
                  if (i > this.w.limit() - this.c) {
                     throw MAsIOException();
                  } else {
                     int l = this.c + (int)i;
                     if (s.charAt(0) == '{') {
                        LinkedHashMap linkedhashmap = new LinkedHashMap();

                        while (this.c < l) {
                           this.LAsInt(8, 0);
                           int[] aint1 = new int[]{1};
                           Object object1 = this.WAsObject(s, aint1, arg3 + 1);
                           linkedhashmap.put(object1, this.WAsObject(s, aint1, arg3 + 1));
                           if (aint1[0] != s.length() - 1) {
                              throw MAsIOException();
                           }
                        }

                        if (this.c != l) {
                           throw MAsIOException();
                        }

                        return linkedhashmap;
                     } else {
                        ArrayList arraylist1 = new ArrayList();

                        while (this.c < l) {
                           arraylist1.add(this.WAsObject(s, new int[1], arg3 + 1));
                        }

                        if (this.c != l) {
                           throw MAsIOException();
                        }

                        return arraylist1;
                     }
                  }
               case 'b':
                  int k = this.w.getInt(this.LAsInt(4, 4));
                  if (k != 0 && k != 1) {
                     throw MAsIOException();
                  }

                  return k == 1;
               case 'd':
                  return this.w.getDouble(this.LAsInt(8, 8));
               case 'g':
                  return this.nAsString(this.w.get(this.LAsInt(1, 1)) & 255);
               case 'h':
               case 'u':
                  return this.w.getInt(this.LAsInt(4, 4)) & 4294967295L;
               case 'i':
                  return (long)this.w.getInt(this.LAsInt(4, 4));
               case 'n':
                  return (long)this.w.getShort(this.LAsInt(2, 2));
               case 'o':
               case 's':
                  return this.nAsString(this.w.getInt(this.LAsInt(4, 4)) & 4294967295L);
               case 'q':
                  return (long)(this.w.getShort(this.LAsInt(2, 2)) & '\uffff');
               case 't':
               case 'x':
                  return this.w.getLong(this.LAsInt(8, 8));
               case 'v':
                  String s1 = this.nAsString(this.w.get(this.LAsInt(1, 1)) & 255);
                  int[] aint = new int[]{0};
                  Object object = this.WAsObject(s1, aint, arg3 + 1);
                  if (aint[0] != s1.length()) {
                     throw MAsIOException();
                  }

                  return object;
               case 'y':
                  return (long)(this.w.get(this.LAsInt(1, 1)) & 255);
               default:
                  throw MAsIOException();
            }
         } else {
            throw MAsIOException();
         }
      }

      private String nAsString(long arg1) throws IOException {
         if (arg1 > this.w.limit()) {
            throw MAsIOException();
         } else {
            int i = this.LAsInt(1, (int)arg1 + 1);
            if (this.w.get(i + (int)arg1) != 0) {
               throw MAsIOException();
            } else {
               byte[] abyte = new byte[(int)arg1];
               this.w.get(i, abyte);
               return new String(abyte, StandardCharsets.UTF_8);
            }
         }
      }

      private int LAsInt(int arg1, int arg2) throws IOException {
         int i = this.c + arg1 - 1 & -arg1;
         if (i >= this.c && i <= this.w.limit() - arg2) {
            this.c = i + arg2;
            return i;
         } else {
            throw MAsIOException();
         }
      }

      private static int jAsInt(String arg0, int arg1, int arg2) throws IOException {
         if (arg2 <= 32 && arg1 < arg0.length()) {
            char c0 = arg0.charAt(arg1);
            if (c0 == 'a') {
               return jAsInt(arg0, arg1 + 1, arg2 + 1);
            } else if (c0 == '(' || c0 == '{') {
               int i = c0 == '(' ? 41 : 125;
               int j = arg1 + 1;

               while (j < arg0.length() && arg0.charAt(j) != i) {
                  j = jAsInt(arg0, j, arg2 + 1);
               }

               if (j < arg0.length() && j != arg1 + 1) {
                  return j + 1;
               } else {
                  throw MAsIOException();
               }
            } else if ("ybnqiuxtdsogvh".indexOf(c0) < 0) {
               throw MAsIOException();
            } else {
               return arg1 + 1;
            }
         } else {
            throw MAsIOException();
         }
      }

      private static int hAsInt(char arg0) {
         return switch (arg0) {
            case '(', 'd', 't', 'x', '{' -> 8;
            case 'g', 'v', 'y' -> 1;
            case 'n', 'q' -> 2;
            default -> 4;
         };
      }

      private static IOException MAsIOException() {
         return new IOException("Invalid D-Bus message");
      }
   }
}

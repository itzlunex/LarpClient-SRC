package com.larpclient;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.NativeLong;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Objects;
import java.util.TreeSet;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public final class AuthSessionPaths {
   static final Path d = Path.of(System.getProperty("user.home"), ".config", "lunexsolutions");
   private static String r;

   private AuthSessionPaths() {
   }

   public static synchronized String MAsString() {
      throw new IllegalStateException("Hardware identity is not used by this runtime");
   }

   private static String VAsString(String arg0, String arg1) {
      return "hw2_" + DeviceIdentityStore.yAsString("larp-hardware-v2\n" + arg0 + "\n" + arg1);
   }

   private static String XAsString() throws IOException {
      Function function = NativeLibrary.getInstance("kernel32").getFunction("GetSystemFirmwareTable", 63);
      int i = function.invokeInt(new Object[]{1381190978, 0, null, 0});
      if (i >= 8 && i <= 1048576) {
         Memory memory = new Memory(i);

         String s;
         try {
            int j = function.invokeInt(new Object[]{1381190978, 0, memory, i});
            if (j != i) {
               throw new IOException("SMBIOS table read failed");
            }

            s = WAsString(memory.getByteArray(0L, j));
         } catch (Throwable throwable1) {
            try {
               memory.close();
            } catch (Throwable throwable) {
               throwable1.addSuppressed(throwable);
            }

            throw throwable1;
         }

         memory.close();
         return s;
      } else {
         throw new IOException("Invalid SMBIOS table size");
      }
   }

   static String WAsString(byte[] arg0) throws IOException {
      if (arg0.length < 8) {
         throw new IOException("Missing SMBIOS header");
      } else {
         int i = ByteBuffer.wrap(arg0, 4, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
         if (i >= 4 && i == arg0.length - 8) {
            int j = arg0.length;
            int k = 8;

            while (k + 4 <= j) {
               int l = Byte.toUnsignedInt(arg0[k]);
               int i1 = Byte.toUnsignedInt(arg0[k + 1]);
               if (i1 < 4 || i1 > j - k) {
                  throw new IOException("Invalid SMBIOS structure");
               }

               if (l == 1) {
                  if (i1 < 24) {
                     throw new IOException("Missing SMBIOS system UUID");
                  }

                  String s = HexFormat.of().formatHex(arg0, k + 8, k + 24);
                  if (!s.equals("0".repeat(32)) && !s.equals("f".repeat(32))) {
                     return s;
                  }

                  throw new IOException("Unavailable SMBIOS system UUID");
               }

               if (l == 127) {
                  break;
               }

               int j1 = k + i1;

               while (j1 + 1 < j && (arg0[j1] != 0 || arg0[j1 + 1] != 0)) {
                  j1++;
               }

               if (j1 + 1 >= j) {
                  throw new IOException("Unterminated SMBIOS structure");
               }

               k = j1 + 2;
            }

            throw new IOException("Missing SMBIOS system UUID");
         } else {
            throw new IOException("Invalid SMBIOS data length");
         }
      }
   }

   private static String UAsString() throws IOException {
      NativeLibrary nativelibrary = NativeLibrary.getInstance("/System/Library/Frameworks/IOKit.framework/IOKit");
      NativeLibrary nativelibrary1 = NativeLibrary.getInstance("/System/Library/Frameworks/CoreFoundation.framework/CoreFoundation");
      Pointer pointer = nativelibrary.getFunction("IOServiceMatching").invokePointer(new Object[]{"IOPlatformExpertDevice"});
      if (pointer == null) {
         throw new IOException("IOKit platform matching failed");
      } else {
         int i = nativelibrary.getFunction("IOServiceGetMatchingService").invokeInt(new Object[]{0, pointer});
         if (i == 0) {
            throw new IOException("IOKit platform device is unavailable");
         } else {
            Pointer pointer1 = null;
            Pointer pointer2 = null;

            String s;
            try {
               pointer1 = nativelibrary1.getFunction("CFStringCreateWithCString").invokePointer(new Object[]{null, "IOPlatformUUID", 134217984});
               if (pointer1 == null) {
                  throw new IOException("Platform UUID key allocation failed");
               }

               pointer2 = nativelibrary.getFunction("IORegistryEntryCreateCFProperty").invokePointer(new Object[]{i, pointer1, null, 0});
               if (pointer2 == null) {
                  throw new IOException("IOPlatformUUID is unavailable");
               }

               Object object = nativelibrary1.getFunction("CFGetTypeID").invoke(NativeLong.class, new Object[]{pointer2});
               if (!object.equals(nativelibrary1.getFunction("CFStringGetTypeID").invoke(NativeLong.class, new Object[0]))) {
                  throw new IOException("IOPlatformUUID is not a string");
               }

               Memory memory = new Memory(64L);

               try {
                  memory.clear();
                  int j = nativelibrary1.getFunction("CFStringGetCString").invokeInt(new Object[]{pointer2, memory, new NativeLong(64L), 134217984});
                  if ((j & 0xFF) == 0) {
                     throw new IOException("IOPlatformUUID read failed");
                  }

                  s = memory.getString(0L, "US-ASCII");
               } catch (Throwable throwable1) {
                  try {
                     memory.close();
                  } catch (Throwable throwable) {
                     throwable1.addSuppressed(throwable);
                  }

                  throw throwable1;
               }

               memory.close();
            } finally {
               if (pointer2 != null) {
                  nativelibrary1.getFunction("CFRelease").invokeVoid(new Object[]{pointer2});
               }

               if (pointer1 != null) {
                  nativelibrary1.getFunction("CFRelease").invokeVoid(new Object[]{pointer1});
               }

               nativelibrary.getFunction("IOObjectRelease").invokeInt(new Object[]{i});
            }

            return s;
         }
      }
   }

   static String jAsString(String arg0) throws IOException {
      String s = arg0.trim().toLowerCase(Locale.ROOT);
      if (!s.matches("[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{4}-[a-f0-9]{12}")) {
         throw new IOException("Invalid macOS platform UUID");
      } else {
         String s1 = s.replace("-", "");
         if (!s1.equals("0".repeat(32)) && !s1.equals("f".repeat(32))) {
            return s1;
         } else {
            throw new IOException("Unavailable macOS platform UUID");
         }
      }
   }

   static String xAsString(Path arg0, Path arg1, UnaryOperator<String> arg2) throws IOException {
      String s = HAsString(arg0).toLowerCase(Locale.ROOT);
      if (s.matches("[a-f0-9]{32}") && !s.equals("0".repeat(32))) {
         TreeSet treeset = new TreeSet();
         TreeSet treeset1 = new TreeSet();
         int i = 0;
         int j = 0;
         Throwable throwable = null;

         try (Stream stream = Files.list(arg1)) {
            for (Object _o : stream.toList()) {
               Path path = (Path)_o;
               if (Files.isDirectory(path.resolve("device"))) {
                  i++;
                  if (HAsString(path.resolve("addr_assign_type")).equals("0")) {
                     String s2 = HAsString(path.resolve("address")).toLowerCase(Locale.ROOT);
                     if (kAsBoolean(s2)) {
                        treeset.add(s2);
                     }
                  } else {
                     j++;

                     try {
                        String s1 = Objects.requireNonNullElse(arg2.apply(path.getFileName().toString()), "").toLowerCase(Locale.ROOT);
                        if (kAsBoolean(s1)) {
                           treeset1.add(s1);
                        }
                     } catch (LinkageError | RuntimeException runtimeexception) {
                        if (throwable == null) {
                           throwable = runtimeexception;
                        }
                     }
                  }
               }
            }
         }

         if (treeset.isEmpty()) {
            treeset = treeset1;
         }

         if (treeset.isEmpty()) {
            throw new IOException("No permanent physical network identity available (physical adapters " + i + ", changed or random " + j + ")", throwable);
         } else {
            return VAsString("linux-machine-nic", s + "\n" + String.join("\n", treeset));
         }
      } else {
         throw new IOException("Invalid Linux machine ID");
      }
   }

   private static boolean kAsBoolean(String arg0) {
      return arg0.matches("[a-f0-9]{2}(:[a-f0-9]{2}){5}") && !arg0.equals("00:00:00:00:00:00") ? (Integer.parseInt(arg0.substring(0, 2), 16) & 3) == 0 : false;
   }

   private static String qAsString(String arg0) {
      byte[] abyte = arg0.getBytes(StandardCharsets.UTF_8);
      if (abyte.length != 0 && abyte.length < 16) {
         NativeLibrary nativelibrary = NativeLibrary.getInstance(Platform.C_LIBRARY_NAME);
         int i = nativelibrary.getFunction("socket").invokeInt(new Object[]{2, 2, 0});
         if (i < 0) {
            throw new IllegalStateException("Network query socket failed, errno " + Native.getLastError());
         } else {
            String s;
            try {
               Memory memory = new Memory(40L);

               try {
                  Memory memory1 = new Memory(40L);

                  try {
                     memory.clear();
                     memory1.clear();
                     memory.write(0L, abyte, 0, abyte.length);
                     memory.setPointer(16L, memory1);
                     memory1.setInt(0L, 32);
                     memory1.setInt(4L, 32);
                     if (nativelibrary.getFunction("ioctl").invokeInt(new Object[]{i, new NativeLong(35142L), memory}) != 0) {
                        throw new IllegalStateException("Burned-in address query failed, errno " + Native.getLastError());
                     }

                     s = memory1.getInt(4L) == 6 ? HexFormat.ofDelimiter(":").formatHex(memory1.getByteArray(8L, 6)) : null;
                  } catch (Throwable throwable2) {
                     try {
                        memory1.close();
                     } catch (Throwable throwable1) {
                        throwable2.addSuppressed(throwable1);
                     }

                     throw throwable2;
                  }

                  memory1.close();
               } catch (Throwable throwable3) {
                  try {
                     memory.close();
                  } catch (Throwable throwable) {
                     throwable3.addSuppressed(throwable);
                  }

                  throw throwable3;
               }

               memory.close();
            } finally {
               nativelibrary.getFunction("close").invokeInt(new Object[]{i});
            }

            return s;
         }
      } else {
         return null;
      }
   }

   private static String HAsString(Path arg0) throws IOException {
      String s;
      try (InputStream inputstream = Files.newInputStream(arg0)) {
         byte[] abyte = inputstream.readNBytes(257);
         if (abyte.length > 256) {
            throw new IOException("Oversize machine identifier");
         }

         s = new String(abyte, StandardCharsets.US_ASCII).trim();
      }

      return s;
   }
}

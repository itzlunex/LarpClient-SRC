package lol.lunexsolutions.updater;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

final class ModInventory {
   static final int MAX_DEPTH = 4;
   static final int MAX_NESTED_ARCHIVE_BYTES = 33554432;
   static final long MAX_CAPTURED_BYTES = 67108864L;
   static final int MAX_ARCHIVES = 256;
   private static final String OWNED_ID = "lunexsolutions";

   private ModInventory() {
   }

   static boolean raw(byte[] arg0, int arg1, ModInventory.Budget arg2) throws IOException {
      if (arg1 > 4 || ++arg2.archives > 256) {
         throw StrictJson.fail("Nested archive depth or count limit");
      } else if (arg0.length != 0 && arg0.length <= (arg1 == 0 ? 134217728L : 33554432L)) {
         ModInventory.Directory modinventory$directory = central(arg0);
         Map map = modinventory$directory.entries;
         int i = 0;
         HashSet hashset = new HashSet();
         byte[] abyte = null;
         LinkedHashMap linkedhashmap = new LinkedHashMap();

         try (ZipInputStream zipinputstream = new ZipInputStream(new ByteArrayInputStream(arg0), StandardCharsets.UTF_8)) {
            byte[] abyte1 = new byte[65536];

            ZipEntry zipentry;
            while ((zipentry = zipinputstream.getNextEntry()) != null) {
               arg2.entry();
               String s = zipentry.getName();
               ArtifactVerifier.validName(s);
               ModInventory.Central modinventory$central = (ModInventory.Central)map.get(s);
               if (modinventory$central != null
                  && hashset.add(s)
                  && modinventory$central.method == zipentry.getMethod()
                  && modinventory$central.localOffset == i) {
                  i = modinventory$central.nextLocalOffset;
                  boolean flag = s.endsWith(".jar") && !zipentry.isDirectory();
                  int j = s.equals("fabric.mod.json") ? 131072 : (flag ? 33554432 : 0);
                  ByteArrayOutputStream bytearrayoutputstream = j > 0 ? new ByteArrayOutputStream() : null;
                  CRC32 crc32 = new CRC32();
                  long k = 0L;

                  int l;
                  while ((l = zipinputstream.read(abyte1)) != -1) {
                     k += l;
                     arg2.expanded(l);
                     if (k > modinventory$central.size || k > 134217728L) {
                        throw StrictJson.fail("Nested expanded entry limit");
                     }

                     crc32.update(abyte1, 0, l);
                     if (bytearrayoutputstream != null) {
                        if (k > j) {
                           throw StrictJson.fail("Nested resource byte limit");
                        }

                        if (flag) {
                           arg2.capture(l);
                        }

                        bytearrayoutputstream.write(abyte1, 0, l);
                     }
                  }

                  zipinputstream.closeEntry();
                  if (k == modinventory$central.size
                     && crc32.getValue() == modinventory$central.crc
                     && zipentry.getCrc() == modinventory$central.crc
                     && zipentry.getSize() == modinventory$central.size) {
                     if (s.equals("fabric.mod.json")) {
                        abyte = bytearrayoutputstream.toByteArray();
                     } else if (flag) {
                        linkedhashmap.put(s, bytearrayoutputstream.toByteArray());
                     }
                     continue;
                  }

                  throw StrictJson.fail("Nested archive CRC or size mismatch");
               }

               throw StrictJson.fail("Nested local/central mismatch");
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new IOException("Malformed nested archive", illegalargumentexception);
         }

         if (i == modinventory$directory.offset && hashset.equals(map.keySet())) {
            return abyte == null ? false : declared(StrictJson.metadataObject(abyte), linkedhashmap, arg1, arg2, true);
         } else {
            throw StrictJson.fail("Missing nested archive local entries");
         }
      } else {
         throw StrictJson.fail("Nested archive byte limit");
      }
   }

   static boolean declared(JsonObject arg0, Map<String, byte[]> arg1, int arg2, ModInventory.Budget arg3, boolean arg4) throws IOException {
      long i = arg0.has("schemaVersion") ? StrictJson.number(arg0, "schemaVersion", 0L, 1L) : 0L;
      String s = StrictJson.string(arg0, "id", 64);
      validId(s);
      String s1 = StrictJson.string(arg0, "version", 128);
      if (s1.isEmpty()) {
         throw StrictJson.fail("Missing mod inventory version");
      } else {
         boolean flag = arg4 && "lunexsolutions".equals(s);
         if (i != 0L || !arg0.has("jars") && !arg0.has("provides")) {
            if (arg0.has("provides")) {
               JsonElement jsonelement = arg0.get("provides");
               if (!jsonelement.isJsonArray() || jsonelement.getAsJsonArray().size() > 128) {
                  throw StrictJson.fail("Invalid provided mod identifiers");
               }

               HashSet hashset = new HashSet();

               for (JsonElement jsonelement1 : jsonelement.getAsJsonArray()) {
                  if (!jsonelement1.isJsonPrimitive() || !jsonelement1.getAsJsonPrimitive().isString()) {
                     throw StrictJson.fail("Invalid provided mod identifier");
                  }

                  String s2 = jsonelement1.getAsString();
                  validId(s2);
                  if (!hashset.add(s2)) {
                     throw StrictJson.fail("Duplicate provided mod identifier");
                  }

                  flag |= arg4 && "lunexsolutions".equals(s2);
               }
            }

            if (!arg0.has("jars")) {
               return flag;
            } else {
               JsonElement jsonelement2 = arg0.get("jars");
               if (jsonelement2.isJsonArray() && jsonelement2.getAsJsonArray().size() <= 256) {
                  HashSet hashset1 = new HashSet();

                  for (JsonElement jsonelement3 : jsonelement2.getAsJsonArray()) {
                     if (!jsonelement3.isJsonObject()) {
                        throw StrictJson.fail("Invalid nested jar declaration");
                     }

                     JsonObject jsonobject = jsonelement3.getAsJsonObject();
                     String s3 = StrictJson.string(jsonobject, "file", 1024);
                     ArtifactVerifier.validName(s3);
                     if (!s3.endsWith(".jar") || !hashset1.add(s3)) {
                        throw StrictJson.fail("Invalid or duplicate nested jar path");
                     }

                     byte[] abyte = arg1.get(s3);
                     if (abyte == null) {
                        throw StrictJson.fail("Missing declared nested jar");
                     }

                     flag |= raw(abyte, arg2 + 1, arg3);
                  }

                  return flag;
               } else {
                  throw StrictJson.fail("Invalid nested jar declarations");
               }
            }
         } else {
            throw StrictJson.fail("Ambiguous legacy nested mod declarations");
         }
      }
   }

   private static void validId(String arg0) throws IOException {
      if (!arg0.matches("[a-z][a-z0-9_-]{1,63}")) {
         throw StrictJson.fail("Invalid Fabric mod identifier");
      }
   }

   private static ModInventory.Directory central(byte[] arg0) throws IOException {
      int i = -1;

      for (int j = arg0.length - 22; j >= Math.max(0, arg0.length - 65557); j--) {
         if (u32(arg0, j) == 101010256L && j + 22L + u16(arg0, j + 20) == arg0.length) {
            i = j;
            break;
         }
      }

      if (i >= 0 && u16(arg0, i + 4) == 0 && u16(arg0, i + 6) == 0 && u16(arg0, i + 8) == u16(arg0, i + 10)) {
         int i5 = u16(arg0, i + 10);
         long k = u32(arg0, i + 12);
         long l = u32(arg0, i + 16);
         if (i5 != 65535 && l + k == i && l <= arg0.length && k <= arg0.length) {
            int i1 = (int)l;
            LinkedHashMap linkedhashmap = new LinkedHashMap();
            HashSet hashset = new HashSet();
            long j1 = 0L;
            int k1 = 0;

            while (k1 < i5) {
               if (i1 <= i - 46 && u32(arg0, i1) == 33639248L) {
                  int l1 = u16(arg0, i1 + 8);
                  int i2 = u16(arg0, i1 + 10);
                  int j2 = u16(arg0, i1 + 28);
                  long k2 = u32(arg0, i1 + 16);
                  long l2 = u32(arg0, i1 + 20);
                  long i3 = u32(arg0, i1 + 24);
                  long j3 = u32(arg0, i1 + 42);
                  int k3 = i1 + 46 + j2 + u16(arg0, i1 + 30) + u16(arg0, i1 + 32);
                  if (k3 <= i
                     && j2 != 0
                     && j3 < l
                     && hashset.add(j3)
                     && (l1 & 1) == 0
                     && (i2 == 0 || i2 == 8)
                     && l2 <= arg0.length
                     && i3 <= 134217728L
                     && u16(arg0, i1 + 34) == 0) {
                     String s;
                     try {
                        s = StandardCharsets.UTF_8
                           .newDecoder()
                           .onMalformedInput(CodingErrorAction.REPORT)
                           .decode(ByteBuffer.wrap(arg0, i1 + 46, j2))
                           .toString();
                     } catch (CharacterCodingException charactercodingexception) {
                        throw StrictJson.fail("Invalid nested ZIP name encoding");
                     }

                     ArtifactVerifier.validName(s);
                     if (j3 <= l - 30L && u32(arg0, (int)j3) == 67324752L) {
                        int l3 = (int)j3;
                        int i4 = u16(arg0, l3 + 26);
                        int j4 = u16(arg0, l3 + 28);
                        long k4 = j3 + 30L + i4 + j4;
                        long l4 = k4 + l2;
                        if (i4 == j2
                           && k4 <= l
                           && l4 <= l
                           && u16(arg0, l3 + 6) == l1
                           && u16(arg0, l3 + 8) == i2
                           && Arrays.equals(arg0, i1 + 46, i1 + 46 + j2, arg0, l3 + 30, l3 + 30 + i4)) {
                           if ((l1 & 8) != 0) {
                              if (l4 > l - 12L) {
                                 throw StrictJson.fail("Truncated nested data descriptor");
                              }

                              l4 += u32(arg0, (int)l4) == 134695760L ? 16L : 12L;
                              if (l4 > l) {
                                 throw StrictJson.fail("Truncated nested data descriptor");
                              }
                           }

                           j1 += i3;
                           if (j1 <= 536870912L && (!s.endsWith("/") || i3 == 0L)) {
                              if (linkedhashmap.putIfAbsent(s, new ModInventory.Central(i3, k2, i2, l3, (int)l4)) != null) {
                                 throw StrictJson.fail("Duplicate nested ZIP entry");
                              }

                              i1 = k3;
                              k1++;
                              continue;
                           }

                           throw StrictJson.fail("Nested declared expanded limit");
                        }

                        throw StrictJson.fail("Ambiguous nested local header");
                     }

                     throw StrictJson.fail("Invalid nested local header offset");
                  }

                  throw StrictJson.fail("Unsafe nested ZIP directory entry");
               }

               throw StrictJson.fail("Malformed nested ZIP directory entry");
            }

            if (i1 != i) {
               throw StrictJson.fail("Nested ZIP directory size mismatch");
            } else {
               return new ModInventory.Directory(linkedhashmap, (int)l);
            }
         } else {
            throw StrictJson.fail("Unsupported nested ZIP directory bounds");
         }
      } else {
         throw StrictJson.fail("Missing or ambiguous nested ZIP directory");
      }
   }

   private static int u16(byte[] arg0, int arg1) {
      return Short.toUnsignedInt(ByteBuffer.wrap(arg0, arg1, 2).order(ByteOrder.LITTLE_ENDIAN).getShort());
   }

   private static long u32(byte[] arg0, int arg1) {
      return Integer.toUnsignedLong(ByteBuffer.wrap(arg0, arg1, 4).order(ByteOrder.LITTLE_ENDIAN).getInt());
   }

   static final class Budget {
      long expanded;
      long captured;
      int entries;
      int archives;

      void expanded(long arg1) throws IOException {
         this.expanded += arg1;
         if (this.expanded > 536870912L) {
            throw StrictJson.fail("Nested aggregate expanded limit");
         }
      }

      void capture(long arg1) throws IOException {
         this.captured += arg1;
         if (this.captured > 67108864L) {
            throw StrictJson.fail("Nested aggregate capture limit");
         }
      }

      void entry() throws IOException {
         if (++this.entries > 65535) {
            throw StrictJson.fail("Nested aggregate entry limit");
         }
      }
   }

   private record Central(long size, long crc, int method, int localOffset, int nextLocalOffset) {
   }

   private record Directory(Map<String, ModInventory.Central> entries, int offset) {
   }
}

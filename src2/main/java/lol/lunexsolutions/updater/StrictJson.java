package lol.lunexsolutions.updater;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.regex.Pattern;

public final class StrictJson {
   public static final int MAX_DOCUMENT = 131072;
   static final Pattern IDENTIFIER = Pattern.compile("[A-Za-z0-9][A-Za-z0-9._-]{0,127}");
   private static final Pattern INTEGER = Pattern.compile("0|[1-9][0-9]*");

   private StrictJson() {
   }

   public static JsonObject object(byte[] arg0) throws IOException {
      return object(arg0, true);
   }

   static JsonObject metadataObject(byte[] arg0) throws IOException {
      return object(arg0, false);
   }

   private static JsonObject object(byte[] arg0, boolean arg1) throws IOException {
      if (arg0.length != 0 && arg0.length <= 131072) {
         String s;
         try {
            s = StandardCharsets.UTF_8
               .newDecoder()
               .onMalformedInput(CodingErrorAction.REPORT)
               .onUnmappableCharacter(CodingErrorAction.REPORT)
               .decode(ByteBuffer.wrap(arg0))
               .toString();
         } catch (CharacterCodingException charactercodingexception) {
            throw fail("Invalid UTF-8");
         }

         lexicalStrings(s);

         try {
            JsonReader jsonreader = new JsonReader(new StringReader(s));

            JsonObject jsonobject;
            try {
               jsonreader.setLenient(false);
               int[] aint = new int[]{0};
               JsonElement jsonelement = read(jsonreader, 0, aint, arg1);
               if (jsonreader.peek() != JsonToken.END_DOCUMENT || !jsonelement.isJsonObject()) {
                  throw fail("Expected one JSON object");
               }

               jsonobject = jsonelement.getAsJsonObject();
            } catch (Throwable throwable1) {
               try {
                  jsonreader.close();
               } catch (Throwable throwable) {
                  throwable1.addSuppressed(throwable);
               }

               throw throwable1;
            }

            jsonreader.close();
            return jsonobject;
         } catch (NumberFormatException | IllegalStateException illegalstateexception) {
            throw fail("Malformed JSON");
         }
      } else {
         throw fail("JSON document size");
      }
   }

   private static void lexicalStrings(String arg0) throws IOException {
      boolean flag = false;
      boolean flag1 = false;

      for (int i = 0; i < arg0.length(); i++) {
         char c0 = arg0.charAt(i);
         if (flag) {
            if (c0 < ' ') {
               throw fail("Unescaped JSON control character");
            }

            if (flag1) {
               flag1 = false;
            } else if (c0 == '\\') {
               flag1 = true;
            } else if (c0 == '"') {
               flag = false;
            }
         } else if (c0 == '"') {
            flag = true;
         } else if (c0 == '\ufeff') {
            throw fail("Unexpected JSON byte order mark");
         }
      }
   }

   private static JsonElement read(JsonReader arg0, int arg1, int[] arg2, boolean arg3) throws IOException {
      if (arg1 <= 24 && ++arg2[0] <= 20000) {
         return (JsonElement)(switch (arg0.peek()) {
            case BEGIN_OBJECT -> {
               arg0.beginObject();
               JsonObject jsonobject = new JsonObject();

               while (arg0.hasNext()) {
                  String s2 = arg0.nextName();
                  validateString(s2, 256);
                  if (jsonobject.has(s2)) {
                     throw fail("Duplicate JSON key");
                  }

                  jsonobject.add(s2, read(arg0, arg1 + 1, arg2, arg3));
               }

               arg0.endObject();
               yield jsonobject;
            }
            case BEGIN_ARRAY -> {
               arg0.beginArray();
               JsonArray jsonarray = new JsonArray();

               while (arg0.hasNext()) {
                  jsonarray.add(read(arg0, arg1 + 1, arg2, arg3));
               }

               arg0.endArray();
               yield jsonarray;
            }
            case STRING -> {
               String s1 = arg0.nextString();
               validateString(s1, 131072);
               JsonPrimitive jsonprimitive3 = new JsonPrimitive(s1);
               yield jsonprimitive3;
            }
            case NUMBER -> {
               String s = arg0.nextString();
               if (!arg3) {
                  if (s.length() > 128 || !s.matches("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][+-]?[0-9]+)?")) {
                     throw fail("Invalid metadata JSON number");
                  }

                  JsonPrimitive jsonprimitive;
                  try {
                     jsonprimitive = new JsonPrimitive(new BigDecimal(s));
                  } catch (NumberFormatException numberformatexception1) {
                     throw fail("Invalid metadata JSON number");
                  }

                  yield jsonprimitive;
               } else {
                  if (!INTEGER.matcher(s).matches() || s.length() > 16) {
                     throw fail("Expected unsigned integer");
                  }

                  long i;
                  try {
                     i = Long.parseLong(s);
                  } catch (NumberFormatException numberformatexception) {
                     throw fail("Integer overflow");
                  }

                  if (i > 9007199254740991L) {
                     throw fail("Integer outside interoperable range");
                  }

                  JsonPrimitive jsonprimitive1 = new JsonPrimitive(i);
                  yield jsonprimitive1;
               }
            }
            case BOOLEAN -> {
               JsonPrimitive jsonprimitive2 = new JsonPrimitive(arg0.nextBoolean());
               yield jsonprimitive2;
            }
            case NULL -> {
               arg0.nextNull();
               JsonNull jsonnull = JsonNull.INSTANCE;
               yield jsonnull;
            }
            default -> throw fail("Unexpected JSON token");
         });
      } else {
         throw fail("JSON structure limit");
      }
   }

   public static void fields(JsonObject arg0, String... arg1) throws IOException {
      if (!arg0.keySet().equals(Set.of(arg1))) {
         throw fail("Unexpected or missing JSON fields");
      }
   }

   public static JsonObject child(JsonObject arg0, String arg1) throws IOException {
      JsonElement jsonelement = arg0.get(arg1);
      if (jsonelement != null && jsonelement.isJsonObject()) {
         return jsonelement.getAsJsonObject();
      } else {
         throw fail("Expected object: " + arg1);
      }
   }

   public static String string(JsonObject arg0, String arg1, int arg2) throws IOException {
      JsonElement jsonelement = arg0.get(arg1);
      if (jsonelement != null && jsonelement.isJsonPrimitive() && jsonelement.getAsJsonPrimitive().isString()) {
         String s = jsonelement.getAsString();
         validateString(s, arg2);
         return s;
      } else {
         throw fail("Expected string: " + arg1);
      }
   }

   public static String identifier(JsonObject arg0, String arg1) throws IOException {
      String s = string(arg0, arg1, 128);
      if (!IDENTIFIER.matcher(s).matches()) {
         throw fail("Invalid identifier: " + arg1);
      } else {
         return s;
      }
   }

   public static long number(JsonObject arg0, String arg1, long arg2, long arg4) throws IOException {
      JsonElement jsonelement = arg0.get(arg1);
      if (jsonelement != null && jsonelement.isJsonPrimitive() && jsonelement.getAsJsonPrimitive().isNumber()) {
         long i;
         try {
            i = jsonelement.getAsBigDecimal().longValueExact();
         } catch (NumberFormatException | ArithmeticException arithmeticexception) {
            throw fail("Expected exact integer: " + arg1);
         }

         if (i >= arg2 && i <= arg4) {
            return i;
         } else {
            throw fail("Integer out of range: " + arg1);
         }
      } else {
         throw fail("Expected integer: " + arg1);
      }
   }

   static void validateString(String arg0, int arg1) throws IOException {
      if (arg0.length() > arg1) {
         throw fail("String limit");
      } else {
         for (int i = 0; i < arg0.length(); i++) {
            char c0 = arg0.charAt(i);
            if (Character.isHighSurrogate(c0)) {
               i++;
               if (i >= arg0.length() || !Character.isLowSurrogate(arg0.charAt(i))) {
                  throw fail("Unpaired surrogate");
               }
            } else if (Character.isLowSurrogate(c0) || c0 == 0) {
               throw fail("Invalid string character");
            }
         }
      }
   }

   static IOException fail(String arg0) {
      return new IOException(arg0);
   }
}

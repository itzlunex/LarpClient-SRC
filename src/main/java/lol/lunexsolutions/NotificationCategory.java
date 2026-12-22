package lol.lunexsolutions;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public final class NotificationCategory {
   private static final ArrayDeque<String> A = new ArrayDeque<>();
   private static String o = "";
   private static final Set<String> N = Set.of("Auth", "Config", "Render", "API", "Module", "Error", "Releases", "Reports", "Status");
   private static final Pattern k = Pattern.compile(
      "(?i)AppearanceSync-[A-F0-9]{4}(?:-[A-F0-9]{4}){3}|AppearanceSync-[A-F0-9]{16}|\\b[a-f0-9]{64}\\b|\\bBearer\\s+\\S+|\\bmfa\\.[\\w-]+|\\b[\\w-]{20,}\\.[\\w-]{6}\\.[\\w-]{20,}\\b|(?:license[_ -]?key|access[_ -]?token|refresh[_ -]?token|install[_ -]?token|session[_ -]?token|token|password|client[_ -]?secret|authorization|auth\\.json|hwid)\\s*[\"']?\\s*[:=][^\\r\\n]*|-----BEGIN .*PRIVATE KEY-----[\\s\\S]*?-----END .*PRIVATE KEY-----"
   );

   public static String BAsString(String arg0) {
      return arg0 == null ? "" : k.matcher(arg0).replaceAll("[redacted]").replaceAll("(?:[A-Za-z]:\\\\|/home/|/Users/)[^\\s\"']+", "[path]").replace('§', ' ');
   }

   public static synchronized void EmptyActionMarker(String arg0, NotificationCategory.Type_o arg1) {
      mAsVoid(arg0, arg1.name());
   }

   public static synchronized void RenderKStage(String arg0, String arg1, Throwable arg2) {
      if (Aura.contains(arg0)) {
         mAsVoid(arg0, arg1 + " event");
         if (arg2 != null) {
            o = "[lunex/" + arg0 + "] " + arg2.getClass().getSimpleName();
         }
      }
   }

   private static void mAsVoid(String arg0, String arg1) {
      if (Aura.contains(arg0)) {
         if (ModuleArmorHud.size() == 80) {
            ModuleArmorHud.removeFirst();
         }

         ModuleArmorHud.addLast("[lunex/" + arg0 + "] " + arg1);
      }
   }

   public static synchronized String NAsString() {
      return String.join("\n", A);
   }

   public static synchronized String WAsString() {
      return o;
   }

   public static JsonObject JAsJsonObject(String arg0, String arg1, String arg2, String arg3, List<String> arg4) {
      arg0 = BAsString(arg0).trim();
      arg1 = BAsString(arg1).trim();
      if (!arg0.isEmpty() && arg0.length() <= 120 && arg1.length() >= 10 && arg1.length() <= 4000) {
         JsonObject jsonobject = new JsonObject();
         jsonobject.addProperty("title", arg0);
         jsonobject.addProperty("description", arg1);
         jsonobject.addProperty("minecraftVersion", BuildMetadata.e);
         jsonobject.addProperty("version", BuildMetadata.I);
         jsonobject.addProperty("fabricVersion", BAsString(arg2));
         jsonobject.addProperty(
            "operatingSystem", arg3.contains("Windows") ? "Windows" : (arg3.contains("Mac") ? "macOS" : (arg3.contains("Linux") ? "Linux" : "Other"))
         );
         JsonArray jsonarray = new JsonArray();
         arg4.stream().sorted().limit(200L).filter(var0x -> var0x.matches("[A-Za-z0-9][A-Za-z0-9 _.-]{0,63}")).forEach(jsonarray::add);
         jsonobject.add("enabledModules", jsonarray);
         jsonobject.addProperty("logs", NAsString());
         jsonobject.addProperty("exception", WAsString());
         if (jsonobject.toString().getBytes(StandardCharsets.UTF_8).length > 32768) {
            throw new AuthException(413, "PAYLOAD_TOO_LARGE");
         } else {
            return jsonobject;
         }
      } else {
         throw new IllegalArgumentException("Enter a title (1–120 characters) and description (10–4000 characters).");
      }
   }

   public static enum Type_o {
      REQUEST_STARTED,
      REQUEST_SUCCEEDED,
      REQUEST_FAILED,
      IMPORT_VALIDATED,
      IMPORT_REJECTED,
      REPORT_ACCEPTED;
   }
}

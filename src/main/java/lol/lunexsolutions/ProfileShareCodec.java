package lol.lunexsolutions;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class ProfileShareCodec {
   public static String uAsString(JsonObject arg0, String arg1) {
      String s = ProfileCodec.MAsString(arg0, arg1, 128);
      if (!s.matches("[A-Za-z0-9_-]{1,128}")) {
         throw AuthException.rAsAh();
      } else {
         return s;
      }
   }

   public static String lAsString(String arg0) {
      arg0 = arg0.trim().toUpperCase(Locale.ROOT);
      if (!arg0.matches("(?:AppearanceSync-)?[A-F0-9]{16}")) {
         throw new IllegalArgumentException("Enter a AppearanceSync share code with 16 hexadecimal characters.");
      } else {
         return arg0.startsWith("AppearanceSync-") ? arg0 : "AppearanceSync-" + arg0;
      }
   }

   public static String nAsString(JsonObject arg0) {
      String s = ProfileCodec.MAsString(arg0, "shareCode", 21);
      if (!s.matches("AppearanceSync-[A-F0-9]{16}")) {
         throw AuthException.rAsAh();
      } else {
         return s;
      }
   }

   public static String wAsString(JsonObject arg0) {
      String s = ProfileCodec.MAsString(arg0, "id", 16);
      if (!s.matches("LRP-[A-F0-9]{12}")) {
         throw AuthException.rAsAh();
      } else {
         return s;
      }
   }

   public static String KAsString(JsonObject arg0) {
      String s = ProfileCodec.VAsString(arg0.get("marketplaceState"), "private", "submitted", "approved", "rejected", "removed");

      return switch (s) {
         case "private" -> "Private (unlisted)";
         case "submitted" -> "Pending review";
         case "approved" -> "Approved";
         case "rejected" -> "Rejected";
         default -> "Removed";
      };
   }

   public static boolean XAsBoolean(JsonObject arg0) {
      return arg0.has("discordSharing") && ProfileCodec.SAsBoolean(arg0.get("discordSharing"));
   }

   public static String VAsString(JsonObject arg0) {
      if (!XAsBoolean(arg0)) {
         return "";
      } else {
         String s = ProfileCodec.VAsString(arg0.get("marketplaceState"), "private", "submitted", "approved", "rejected", "removed");
         return s.equals("removed") ? "Taken off Discord by staff" : "Posted in Discord";
      }
   }

   public static List<JsonObject> dAsList(JsonObject arg0, boolean arg1) {
      if (arg0.has("items") && arg0.get("items").isJsonArray() && arg0.getAsJsonArray("items").size() <= 100) {
         ArrayList arraylist = new ArrayList();

         for (JsonElement jsonelement : arg0.getAsJsonArray("items")) {
            JsonObject jsonobject = ProfileCodec.DAsJsonObject(jsonelement);
            uAsString(jsonobject, "id");
            uAsString(jsonobject, "revision");
            ProfileCodec.IAsString(ProfileCodec.MAsString(jsonobject, "name", 32));
            ProfileCodec.MAsString(jsonobject, "updatedAt", 40);
            if (!arg1) {
               nAsString(jsonobject);
               KAsString(jsonobject);
               ProfileCodec.MAsString(jsonobject, "rejectionReason", 500);
               VAsString(jsonobject);
            }

            arraylist.add(jsonobject.deepCopy());
         }

         return List.copyOf(arraylist);
      } else {
         throw AuthException.rAsAh();
      }
   }

   public static ProfileShareCodec.Type_g ZAsWv_Type_g(JsonObject arg0) {
      try {
         String s = ProfileCodec.MAsString(arg0, "version", 40);
         if (!s.matches("[A-Za-z0-9][A-Za-z0-9.+_-]*")) {
            throw AuthException.rAsAh();
         } else if (!arg0.has("updateAvailable")) {
            throw AuthException.rAsAh();
         } else {
            Boolean obool = arg0.get("updateAvailable").isJsonNull() ? null : ProfileCodec.SAsBoolean(arg0.get("updateAvailable"));
            if (Boolean.TRUE.equals(obool) && s.matches("\\d+(?:\\.\\d+){0,3}") && BuildMetadata.I.matches("\\d+(?:\\.\\d+){0,3}")) {
               String[] astring = s.split("\\.");
               String[] astring1 = BuildMetadata.I.split("\\.");
               int i = 0;

               for (int j = 0; j < Math.max(astring.length, astring1.length) && i == 0; j++) {
                  i = new BigInteger(j < astring.length ? astring[j] : "0").compareTo(new BigInteger(j < astring1.length ? astring1[j] : "0"));
               }

               if (i <= 0) {
                  obool = false;
               }
            }

            ArrayList arraylist = new ArrayList();
            arraylist.add("lunex " + s + " — " + ProfileCodec.MAsString(arg0, "title", 120));
            arraylist.add(
               ProfileCodec.MAsString(arg0, "releaseDate", 10)
                  + " / Minecraft "
                  + ProfileCodec.MAsString(arg0, "minecraftVersion", 40)
                  + " / "
                  + ProfileCodec.VAsString(arg0.get("status"), "stable", "beta", "experimental")
            );
            arraylist.add(ProfileCodec.MAsString(arg0, "summary", 500));
            if (arg0.has("notice") && !arg0.get("notice").isJsonNull()) {
               arraylist.add(ProfileCodec.MAsString(arg0, "notice", 1000));
            }

            if (arg0.has("notes") && arg0.get("notes").isJsonArray() && arg0.getAsJsonArray("notes").size() <= 100) {
               for (JsonElement jsonelement : arg0.getAsJsonArray("notes")) {
                  JsonObject jsonobject = ProfileCodec.DAsJsonObject(jsonelement);
                  arraylist.add(
                     ProfileCodec.VAsString(jsonobject.get("category"), "Added", "Changed", "Fixed", "Visuals", "Performance", "Notes")
                        + ": "
                        + ProfileCodec.MAsString(jsonobject, "text", 2000)
                  );
               }

               return new ProfileShareCodec.Type_g(s, obool, List.copyOf(arraylist));
            } else {
               throw AuthException.rAsAh();
            }
         }
      } catch (RuntimeException runtimeexception) {
         throw AuthException.rAsAh();
      }
   }

   public static ProfileShareCodec.Type_m AAsWv_Type_m(JsonObject arg0) {
      try {
         String s = ProfileCodec.VAsString(arg0.get("state"), "Operational", "Degraded", "Unavailable");
         if (arg0.has("services") && arg0.get("services").isJsonArray() && arg0.getAsJsonArray("services").size() <= 20) {
            byte AuraEffectDispatcher = 0;
            ArrayList arraylist = new ArrayList();

            for (JsonElement jsonelement : arg0.getAsJsonArray("services")) {
               JsonObject jsonobject = ProfileCodec.DAsJsonObject(jsonelement);
               String s1 = uAsString(jsonobject, "id");
               String s2 = ProfileCodec.VAsString(jsonobject.get("state"), "Operational", "Degraded", "Unavailable");
               if (Set.of("authentication", "client-session").contains(s1) && !s2.equals("Operational")) {
                  AuraEffectDispatcher = 1;
               }

               arraylist.add(ProfileCodec.MAsString(jsonobject, "name", 120) + ": " + s2);
            }

            return new ProfileShareCodec.Type_m(s, AuraEffectDispatcher != 0, List.copyOf(arraylist));
         } else {
            throw AuthException.rAsAh();
         }
      } catch (RuntimeException runtimeexception) {
         throw AuthException.rAsAh();
      }
   }

   public record Type_g(String version, Boolean updateAvailable, List<String> lines) {
   }

   public record Type_m(String state, boolean authIssue, List<String> lines) {
   }
}

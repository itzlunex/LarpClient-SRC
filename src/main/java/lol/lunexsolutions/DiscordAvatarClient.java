package lol.lunexsolutions;

import com.google.gson.JsonObject;

public record DiscordAvatarClient(String id, String name, String avatar, int fallbackAvatar) {
   private static final int FALLBACKS = 6;
   private static final int LEGACY_FALLBACKS = 5;
   private static final int MAX_NAME = 40;
   private static final int MAX_ID = 24;
   private static final int MAX_HASH = 40;

   public String avatarUrl(int arg1) {
      return this.avatar.isEmpty()
         ? "https://cdn.discordapp.com/embed/avatars/" + this.fallbackAvatar + ".png"
         : "https://cdn.discordapp.com/avatars/" + this.id + "/" + this.avatar + ".png?size=" + arg1;
   }

   static DiscordAvatarClient read(JsonObject arg0) {
      if (arg0 == null) {
         return null;
      } else {
         String s = DiscordRpcManager.pAsString(arg0, "id");
         if (!s.isEmpty() && s.length() <= 24 && s.chars().allMatch(Character::isDigit)) {
            String s1 = clean(DiscordRpcManager.pAsString(arg0, "global_name"));
            if (s1.isEmpty()) {
               s1 = clean(DiscordRpcManager.pAsString(arg0, "username"));
            }

            if (s1.isEmpty()) {
               return null;
            } else {
               String s2 = DiscordRpcManager.pAsString(arg0, "avatar");
               if (s2.length() > 40 || !s2.chars().allMatch(var0x -> var0x == 95 || var0x >= 48 && var0x <= 57 || var0x >= 97 && var0x <= 102)) {
                  s2 = "";
               }

               return new DiscordAvatarClient(s, s1, s2, fallbackAvatar(s, DiscordRpcManager.pAsString(arg0, "discriminator")));
            }
         } else {
            return null;
         }
      }
   }

   private static String clean(String arg0) {
      StringBuilder stringbuilder = new StringBuilder(Math.min(arg0.length(), 40));
      arg0.codePoints().filter(var0x -> var0x == 32 || Character.getType(var0x) != 15).limit(40L).forEach(stringbuilder::appendCodePoint);
      return stringbuilder.toString().strip();
   }

   private static int fallbackAvatar(String arg0, String arg1) {
      try {
         return !arg1.isEmpty() && !arg1.equals("0") ? Integer.parseInt(arg1) % 5 : (int)((Long.parseUnsignedLong(arg0) >>> 22) % 6L);
      } catch (NumberFormatException numberformatexception) {
         return 0;
      }
   }
}

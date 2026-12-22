package lol.lunexsolutions;

public record DiscordPresenceStatus(DiscordPresenceStatus.Type_d state, DiscordAvatarClient account) {
   private static volatile DiscordPresenceStatus current = new DiscordPresenceStatus(DiscordPresenceStatus.Type_d.OFF, null);

   public static DiscordPresenceStatus current() {
      return current;
   }

   static void publish(DiscordPresenceStatus.Type_d arg0, DiscordAvatarClient arg1) {
      current = new DiscordPresenceStatus(arg0, arg0 == DiscordPresenceStatus.Type_d.ONLINE ? arg1 : null);
   }

   public static enum Type_d {
      OFF("Discord activity off", -8354674),
      WAITING("Discord offline", -8354674),
      ONLINE("Online", -14441126);

      private final String G;
      private final int Q;

      private Type_d(String arg3, int arg4) {
         this.G = arg3;
         this.Q = arg4;
      }

      public String TAsString() {
         return this.G;
      }

      public int WAsInt() {
         return this.Q;
      }
   }
}

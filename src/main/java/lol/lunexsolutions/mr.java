package lol.lunexsolutions;

import java.util.List;

public record mr(TimedLyricsParser timed, List<String> plain, String status, long retryAfterSeconds) {
   public mr(TimedLyricsParser timed, List<String> plain, String status, long retryAfterSeconds) {
      plain = List.copyOf(plain);
      this.timed = timed;
      this.plain = plain;
      this.status = status;
      this.retryAfterSeconds = retryAfterSeconds;
   }

   public static mr unavailable(String arg0, long arg1) {
      return new mr(null, List.of(), arg0, arg1);
   }
}

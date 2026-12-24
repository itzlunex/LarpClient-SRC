package com.larpclient;

import java.util.List;

public record ParticleColorHelper(TimedLyricsParser timed, List<String> plain, String status, long retryAfterSeconds) {
   public ParticleColorHelper(TimedLyricsParser timed, List<String> plain, String status, long retryAfterSeconds) {
      plain = List.copyOf(plain);
      this.timed = timed;
      this.plain = plain;
      this.status = status;
      this.retryAfterSeconds = retryAfterSeconds;
   }

   public static ParticleColorHelper unavailable(String arg0, long arg1) {
      return new ParticleColorHelper(null, List.of(), arg0, arg1);
   }
}

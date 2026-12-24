package com.larpclient;

import java.util.List;
import java.util.random.RandomGenerator;

public final class EntityPoseHelper implements ScreenScaleHelper {
   private List<String> k = List.of();
   private String b = "";
   private String i = "";
   private ParticleColorHelper p;
   private MediaSessionMetadata Q;
   private String A = "";
   private int j = -1;
   private double t;
   private double s;
   private double v = 4.0;
   private boolean g;

   public boolean CAsBoolean(LyricsController.Type_r arg1, long arg2) {
      MediaSessionMetadata mediasessionmetadata = arg1.playback();
      ParticleColorHelper mr = arg1.lyrics();
      int i = mediasessionmetadata != null && arg2 - mediasessionmetadata.observedAt() > 4000000000L ? 1 : 0;
      if (mediasessionmetadata != this.Q) {
         this.Q = mediasessionmetadata;
         this.A = mediasessionmetadata == null ? "" : mediasessionmetadata.key();
      }

      String s = mediasessionmetadata != null && i == 0 ? this.A : "";
      int j = -1;
      String s1 = "";
      double d0 = mediasessionmetadata == null ? 0.0 : mediasessionmetadata.positionAt(arg2);
      this.s = 0.0;
      this.v = 4.0;
      if (!s.isEmpty() && mr != null && mr.timed() != null) {
         TimedLyricsParser timedlyricsparser = mr.timed();
         j = timedlyricsparser.hAsInt(d0);
         s1 = timedlyricsparser.yAsString(j, d0);
         if (j >= 0) {
            double d1 = timedlyricsparser.wAsList().get(j).seconds();
            this.s = Math.max(0.0, d0 - d1);
            double d2 = j + 1 < timedlyricsparser.wAsList().size() ? timedlyricsparser.wAsList().get(j + 1).seconds() : mediasessionmetadata.duration();
            this.v = Math.clamp(d2 - d1, 0.2, 18.0);
         }
      }

      this.g = !this.b.equals(s) || this.p != mr || j < this.j || j > this.j + 1 || Math.abs(d0 - this.t) > 1.25;
      this.t = d0;
      if (this.b.equals(s) && this.p == mr && this.j == j && this.i.equals(s1)) {
         return false;
      } else {
         this.b = s;
         this.p = mr;
         this.j = j;
         this.i = s1;
         if (s.isEmpty() || mr == null) {
            this.k = List.of();
         } else if (mr.timed() == null) {
            this.k = mr.plain().stream().filter(arg0 -> !arg0.isBlank()).limit(1L).toList();
         } else {
            this.k = s1.isBlank() ? List.of() : List.of(s1);
         }

         return true;
      }
   }

   public double aAsDouble() {
      return this.s;
   }

   public int AAsInt() {
      return this.j;
   }

   public double xAsDouble() {
      return this.v;
   }

   public boolean fAsBoolean() {
      return this.g;
   }

   public boolean SAsBoolean() {
      return this.p != null && this.p.timed() != null && !this.i.isBlank();
   }

   @Override
   public String next(double arg1, RandomGenerator arg3) {
      return this.k.isEmpty() ? null : this.k.get(arg3.nextInt(this.k.size()));
   }

   public List<String> GAsList() {
      return this.k;
   }

   public void iAsVoid() {
      this.k = List.of();
      this.b = this.i = "";
      this.p = null;
      this.j = -1;
      this.Q = null;
      this.A = "";
      this.t = this.s = 0.0;
      this.v = 4.0;
      this.g = false;
   }
}

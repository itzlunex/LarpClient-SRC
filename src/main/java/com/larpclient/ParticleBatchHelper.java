package com.larpclient;

public final class ParticleBatchHelper {
   private Object X;
   private long t;
   private long J;
   private long T = -9223372036854775808L;

   public boolean bAsBoolean(Object arg1, long arg2, int arg4) {
      if (arg1 == null) {
         this.KAsVoid();
         return false;
      } else {
         if (arg1 != this.X || arg2 < this.J) {
            this.X = arg1;
            this.t = arg2;
            this.T = -9223372036854775808L;
         }

         this.J = arg2;
         return arg2 != this.T && arg2 - this.t >= Math.max(0, arg4);
      }
   }

   public void JAsVoid(Object arg1, long arg2) {
      if (arg1 == this.X) {
         this.t = this.J = this.T = arg2;
      }
   }

   public void KAsVoid() {
      this.X = null;
      this.t = this.J = 0L;
      this.T = -9223372036854775808L;
   }
}

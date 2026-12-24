package com.larpclient;

public final class ShaderStateHelper {
   private Object N;
   private Object q;
   private boolean A;

   public boolean qAsBoolean(Object arg1, Object arg2, boolean arg3) {
      int i = this.N == arg1 && this.q == arg2 && this.A == arg3 ? 0 : 1;
      this.N = arg1;
      this.q = arg2;
      this.A = arg3;
      return i != 0;
   }
}

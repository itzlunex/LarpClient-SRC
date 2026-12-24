package com.larpclient;

public final class WorldTextMotion {
   public static double OAsDouble(double arg0) {
      arg0 = Math.clamp(arg0, 0.0, 1.0);
      return arg0 * arg0 * (3.0 - 2.0 * arg0);
   }

   public static void rAsVoid(WorldTextParticle arg0, WorldTextStyle arg1, double arg2) {
      arg0.D += arg2;
      arg0.l += arg2;
      switch (arg0.i) {
         case SPAWNING:
            arg0.m = OAsDouble(arg0.l / arg1.l);
            if (arg0.l >= arg1.l) {
               arg0.i = WorldTextParticle.Type_l.ACTIVE;
               arg0.l = 0.0;
            }
            break;
         case ACTIVE:
            arg0.m = 1.0;
            if (arg0.D >= arg0.q) {
               arg0.CAsVoid();
            }
            break;
         case DESPAWNING:
            arg0.m = arg0.e * (1.0 - OAsDouble(arg0.l / arg1.J));
            if (arg0.l >= arg1.J) {
               arg0.m = 0.0;
               arg0.i = WorldTextParticle.Type_l.RECYCLE;
               arg0.T = false;
            }
            break;
         case RECYCLE:
            arg0.m = 0.0;
      }
      double d0 = switch (arg1.p) {
         case STATIC -> 0.0;
         case CALM -> 0.45;
         case FLOATING -> 1.0;
         case DREAMY -> 0.8;
         case CHAOTIC -> 2.0;
      };
      double d1 = arg0.D * arg0.Q * arg1.B * (arg1.p == com.larpclient.WorldTextStyle.Type_q.DREAMY ? 0.5 : 1.0) + arg0.j;
      arg0.f = Math.sin(d1) * arg1.u * d0;
      arg0.B = Math.sin(d1 * 0.63) * arg1.u * d0 * 0.35;
      arg0.U = Math.cos(d1 * 0.77) * arg1.u * d0 * 0.25;
      arg0.x = Math.sin(d1 * 0.7) * Math.toRadians(arg1.j) * d0;
      double d2 = arg1.p == com.larpclient.WorldTextStyle.Type_q.DREAMY ? 0.045 : 0.012;
      arg0.F = (0.7 + 0.3 * arg0.m) * (1.0 + Math.sin(d1 * 0.65) * d2 * d0);
      if (arg1.p != com.larpclient.WorldTextStyle.Type_q.STATIC) {
         arg0.f = arg0.f - (1.0 - arg0.m) * 0.12;
      }
   }

   private WorldTextMotion() {
   }
}

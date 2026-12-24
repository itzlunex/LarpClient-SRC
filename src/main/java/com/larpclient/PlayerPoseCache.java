package com.larpclient;

import java.util.random.RandomGenerator;

public final class PlayerPoseCache {
   private final double w;

   public PlayerPoseCache(RandomGenerator arg1) {
      this.w = arg1.nextDouble() * 3.141592653589793 * 2.0;
   }

   public boolean QAsBoolean(WorldTextParticle arg1, WorldTextParticle[] arg2, WorldTextStyle arg3, RandomGenerator arg4, double arg5, boolean arg7) {
      double d0 = arg3.D * (arg3.p == WorldTextStyle.Type_q.DREAMY ? 1.2 : 1.0);

      for (int i = 0; i < 96; i++) {
         double d1;
         if (arg7 && arg4.nextDouble() < 0.38) {
            d1 = arg5 + arg4.nextGaussian() * 0.9;
         } else if (arg4.nextDouble() < 0.45) {
            d1 = this.w + arg4.nextInt(3) * 2.1 + arg4.nextGaussian() * 0.48;
         } else {
            d1 = arg4.nextDouble() * 3.141592653589793 * 2.0;
         }

         double d2 = arg3.PAsDouble();
         double d3 = arg3.aAsDouble();
         double d4 = Math.sqrt(d2 * d2 + arg4.nextDouble() * (d3 * d3 - d2 * d2));
         double d5 = Math.sin(d1) * d4;
         double d6 = Math.cos(d1) * d4;
         double d7 = arg3.CAsDouble() + arg4.nextDouble() * (arg3.IAsDouble() - arg3.CAsDouble());
         byte b0 = 1;

         for (WorldTextParticle dv : arg2) {
            if (dv != arg1 && dv.T) {
               double d8 = d5 - dv.M;
               double d9 = d7 - dv.A;
               double d10 = d6 - dv.N;
               if (d8 * d8 + d9 * d9 + d10 * d10 < d0 * d0) {
                  b0 = 0;
                  break;
               }
            }
         }

         if (b0 != 0) {
            arg1.M = d5;
            arg1.A = d7;
            arg1.N = d6;
            return true;
         }
      }

      return false;
   }
}

package com.larpclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.random.RandomGenerator;

public final class DamageTracker {
   public static final int v = 118;
   private final List<DamageTracker.Type_v> G = new ArrayList<>();

   public List<DamageTracker.Type_v> tAsList() {
      return Collections.unmodifiableList(this.G);
   }

   public void eAsVoid() {
      this.G.clear();
   }

   public void TAsVoid(double arg1, RandomGenerator arg3) {
      double d0 = Math.clamp(arg1 / 6.0, 0.0, 1.0);
      if (!(arg1 <= 0.05)) {
         while (this.G.size() > 80) {
            this.G.removeFirst();
         }

         int i = 24 + (int)Math.round(d0 * 14.0);

         for (int j = 0; j < i; j++) {
            double d1 = arg3.nextDouble(6.283185307179586);
            double d2 = 2.0 * (arg3.nextDouble(62.0, 118.0) + d0 * 48.0);
            double d3 = arg3.nextDouble(0.0, 8.0);
            this.G
               .add(
                  new DamageTracker.Type_v(
                     Math.cos(d1) * d3,
                     Math.sin(d1) * d3,
                     Math.cos(d1) * d2,
                     Math.sin(d1) * d2,
                     arg3.nextDouble(8.4, 14.8),
                     arg3.nextDouble(0.62, 0.92),
                     arg3.nextBoolean()
                  )
               );
         }
      }
   }

   public void sAsVoid(double arg1) {
      double d0 = Math.clamp(arg1, 0.0, 0.25);

      while (d0 > 0.0) {
         double d1 = Math.min(0.008333333333333333, d0);

         for (DamageTracker.Type_v n1$type_v : this.G) {
            n1$type_v.T += d1;
            n1$type_v.U = n1$type_v.U + n1$type_v.t * d1;
            n1$type_v.R = n1$type_v.R + n1$type_v.v * d1;
            n1$type_v.t = n1$type_v.t * Math.max(0.0, 1.0 - 3.2 * d1);
            n1$type_v.v = n1$type_v.v * Math.max(0.0, 1.0 - 3.2 * d1) + 16.0 * d1;
         }

         d0 -= d1;
      }

      this.G.removeIf(arg0 -> arg0.T >= arg0.a);
   }

   public static final class Type_v {
      public double U;
      public double R;
      public double t;
      public double v;
      public double T;
      public final double z;
      public final double a;
      public final boolean p;

      private Type_v(double arg1, double arg3, double arg5, double arg7, double arg9, double arg11, boolean arg13) {
         this.U = arg1;
         this.R = arg3;
         this.t = arg5;
         this.v = arg7;
         this.z = arg9;
         this.a = arg11;
         this.p = arg13;
      }
   }
}

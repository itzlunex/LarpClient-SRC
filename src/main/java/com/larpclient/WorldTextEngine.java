package com.larpclient;

import java.util.Random;

public final class WorldTextEngine {
   public static final int M = 96;
   private static final double W = 48.0;
   private final WorldTextParticle[] K = new WorldTextParticle[96];
   private final Random b;
   private final PlayerPoseCache r;
   private ScreenScaleHelper H;
   private boolean Y;
   private double d;
   private double p;
   private double T;
   private double y;
   private int k;
   public double P;
   public double g;
   public double V;
   public double O;

   public WorldTextEngine(long arg1, ScreenScaleHelper arg3) {
      this.b = new Random(arg1);
      this.r = new PlayerPoseCache(this.b);
      this.H = arg3;

      for (int i = 0; i < 96; i++) {
         this.K[i] = new WorldTextParticle();
      }
   }

   public WorldTextParticle[] cAsDvArray() {
      return this.K;
   }

   public double HAsDouble() {
      return this.y;
   }

   public void nAsVoid(ScreenScaleHelper arg1) {
      this.H = arg1;
      this.iAsVoid();
   }

   public void iAsVoid() {
      this.k++;
   }

   public void qAsVoid() {
      this.Y = false;
      this.y = 0.0;
      this.O = 0.0;

      for (WorldTextParticle dvItem : this.K) {
         dvItem.T = false;
         dvItem.i = WorldTextParticle.Type_l.RECYCLE;
         dvItem.m = dvItem.I = 0.0;
         dvItem.V = "";
      }
   }

   public static double NAsDouble(double arg0, double arg2) {
      return -Math.expm1(-arg0 * Math.max(0.0, arg2));
   }

   public static double aAsDouble(double arg0) {
      return Math.atan2(Math.sin(arg0), Math.cos(arg0));
   }

   public boolean VAsBoolean(WorldTextStyle arg1, double arg2, double arg4, double arg6, double arg8, double arg10, double arg12, double arg14, double arg16) {
      arg16 = Math.clamp(arg16, 0.0, 0.1);
      double d0 = arg2 - this.d;
      double d_1 = arg4 - this.p;
      double d2 = arg6 - this.T;
      int i = this.Y && d0 * d0 + d_1 * d_1 + d2 * d2 > 2304.0 ? 1 : 0;
      if (!this.Y || i != 0) {
         this.qAsVoid();
         this.P = arg2;
         this.g = arg4;
         this.V = arg6;
         this.Y = true;
         this.O = arg1.z == WorldTextStyle.Type_n.PLAYER ? arg8 : 0.0;
      }

      this.d = arg2;
      this.p = arg4;
      this.T = arg6;
      double d3 = NAsDouble(arg1.G, arg16);
      this.P = this.P + (arg2 - this.P) * d3;
      this.g = this.g + (arg4 - this.g) * d3;
      this.V = this.V + (arg6 - this.V) * d3;
      double d4 = arg1.z == WorldTextStyle.Type_n.WORLD ? 0.0 : arg8;
      this.O = aAsDouble(this.O + aAsDouble(d4 - this.O) * NAsDouble(2.5, arg16));
      this.y += arg16;
      int j = arg12 * arg12 + arg14 * arg14 > 1.0E-4 ? 1 : 0;
      int k = arg1.c == WorldTextStyle.Type_k.LOOK_DIRECTION || arg1.c == WorldTextStyle.Type_k.MOVEMENT_DIRECTION && j != 0 ? 1 : 0;
      double d5 = (arg1.c == WorldTextStyle.Type_k.MOVEMENT_DIRECTION ? Math.atan2(arg12, arg14) : arg10) - this.O;
      int l = Math.clamp((long)arg1.X, 0, 96);

      for (int i1 = 0; i1 < 96; i1++) {
         WorldTextParticle dvItem = this.K[i1];
         if (i1 >= l || dvItem.o != this.k) {
            dvItem.CAsVoid();
         }

         if (dvItem.i != WorldTextParticle.Type_l.RECYCLE) {
            WorldTextMotion.rAsVoid(dvItem, arg1, arg16);
         }

         if (dvItem.i == WorldTextParticle.Type_l.RECYCLE && i1 < l) {
            dvItem.I -= arg16;
            if (!(dvItem.I > 0.0)) {
               String s = this.H.next(this.y, this.b);
               if (s == null || s.isBlank()) {
                  dvItem.I = 0.1;
               } else if (!this.r.QAsBoolean(dvItem, this.K, arg1, this.b, d5, k != 0)) {
                  dvItem.I = 0.75 + this.b.nextDouble() * 0.5;
               } else {
                  dvItem.V = s;
                  dvItem.E = this.b.nextDouble() * 2.0 - 1.0;
                  dvItem.j = this.b.nextDouble() * 3.141592653589793 * 2.0;
                  dvItem.Q = 0.5 + this.b.nextDouble() * 0.7;
                  dvItem.h = this.b.nextDouble() * 3.141592653589793 * 2.0;
                  dvItem.Y = (this.b.nextDouble() - 0.5) * 0.3;
                  dvItem.L = (this.b.nextDouble() - 0.5) * 0.16;
                  dvItem.D = dvItem.l = dvItem.m = 0.0;
                  dvItem.q = arg1.k * (0.65 + this.b.nextDouble() * 0.7);
                  dvItem.o = this.k;
                  dvItem.T = true;
                  dvItem.i = WorldTextParticle.Type_l.SPAWNING;
                  WorldTextMotion.rAsVoid(dvItem, arg1, 0.0);
               }
            }
         }
      }

      return i != 0;
   }
}

package com.larpclient;

public final class WalkAnimationState {
   public static final double a = 0.12;
   public static final double d = 0.48;
   private static final double f = 3.8;
   private static final double s = 0.14;
   private static final double S = 0.22;
   private final WalkAnimationState.Type_f w;
   private long T = -1L;
   private boolean P;
   private boolean Y;
   private double i;
   private double J;
   private double C;
   private double q;
   private double N;
   static final double G = 2.101;
   static final double o = 0.15963829787234074;

   public WalkAnimationState() {
      this(new WalkAnimationState.Type_f());
   }

   private WalkAnimationState(WalkAnimationState.Type_f arg1) {
      this.w = arg1;
   }

   public static WalkAnimationState.Type_i UAsW9_Type_i(RootMenuLayout arg0) {
      return WAsW9_Type_i(arg0, 0.0);
   }

   public static WalkAnimationState.Type_i WAsW9_Type_i(RootMenuLayout arg0, double arg1) {
      int i = arg0.width();
      int j = arg0.height();
      int k = arg0.navigation(0).x() + arg0.menuWidth() + 18;
      int l = Math.max(0, i - 16 - k);
      if (l >= 64 && j >= 180) {
         int i1 = Math.min(240, l);
         int j1 = (int)Math.min(360.0, Math.min(j * 0.59, i1 * 1.5));
         int k1 = Math.clamp((long)((int)(i * 0.738 - i1 / 2.0)), k, i - 16 - i1);
         int l1 = Math.min(j - 18, (j + j1) / 2);
         int i2 = Math.max(58, l1 - j1);
         j1 = l1 - i2;
         float f = arg1 > 0.15963829787234074 ? (float)(j1 / (2.101 + arg1)) : 0.94F * j1 / 2.125F;
         int j2 = Math.round(l1 - 0.101F * f);
         return new WalkAnimationState.Type_i(new MenuLayout.Type_c(k1, i2, i1, j1), new MenuLayout.Type_c(k1, i2 - 24, i1, 18), f, j2, true);
      } else {
         return new WalkAnimationState.Type_i(new MenuLayout.Type_c(i, 0, 0, 0), new MenuLayout.Type_c(i, 0, 0, 0), 0.0F, 0, false);
      }
   }

   public static double uAsDouble(WalkAnimationState.Type_i arg0, int arg1) {
      return arg1 + arg0.scale() + 8.0F - arg0.centerX();
   }

   public static double hAsDouble(double arg0) {
      return arg0 / 3.8 + 0.18;
   }

   public WalkAnimationState.Type_m pAsW9_Type_m(long arg1, boolean arg3, boolean arg4, boolean arg5, boolean arg6, WalkAnimationState.Type_i arg7, int arg8, int arg9, int arg10) {
      double d0 = this.T >= 0L && arg1 >= this.T && arg1 - this.T <= 500000000L ? (arg1 - this.T) / 1.0E9 : 0.0;
      this.T = arg1;
      if (!arg3 || !this.P || !arg6) {
         d0 = 0.0;
      }

      this.P = arg3 && arg6;
      if (arg6 && arg7.visible()) {
         if (!arg4 || !arg5) {
            this.w.w = true;
         }

         if (!this.Y && arg3) {
            this.Y = true;
            this.C = uAsDouble(arg7, arg8) / arg7.scale();
            d0 = 0.0;
         }

         if (arg4) {
            this.J += d0;
            int i = arg9 >= 0 && arg10 >= 0 ? 1 : 0;
            double d1 = i != 0 ? Math.clamp((arg9 - arg7.centerX()) / Math.max(80.0, arg7.model().height() * 0.8), -1.0, 1.0) : 0.0;
            double d2 = i != 0
               ? Math.clamp((arg10 - arg7.model().y() - arg7.model().height() * 0.15) / Math.max(60.0, arg7.model().height() * 0.7), -1.0, 1.0)
               : 0.0;
            double d3 = -Math.expm1(-d0 * 9.0);
            this.q = this.q + (d1 - this.q) * d3;
            this.N = this.N + (d2 - this.N) * d3;
         } else {
            this.J = this.q = this.N = 0.0;
         }

         float f4 = (float)(-16.0 + this.q * 4.0);
         float f5 = arg4 ? (float)(-this.q * 0.3) : 0.0F;
         float f = (float)(this.N * 0.2);
         if (this.w.w) {
            return new WalkAnimationState.Type_m(WalkAnimationState.Type_c.IDLE, 0.0, 1.0, new WalkAnimationState.Type_w(f4, f5, f, 0.0F, 0.0F, (float)(this.J * 20.0)));
         } else if (!this.Y) {
            return new WalkAnimationState.Type_m(WalkAnimationState.Type_c.HIDDEN, 0.0, 0.0, new WalkAnimationState.Type_w(-90.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
         } else {
            double d7 = 0.12 + hAsDouble(this.C) + 0.48;
            this.i = Math.min(this.i + d0, d7);
            double d8 = this.i - 0.12;
            if (d8 < 0.0) {
               return new WalkAnimationState.Type_m(WalkAnimationState.Type_c.HIDDEN, 0.0, 0.0, new WalkAnimationState.Type_w(-90.0F, 0.0F, 0.0F, 0.0F, 0.0F, (float)(this.J * 20.0)));
            } else {
               WalkAnimationState.Type_q w9$type_q = jAsW9_Type_q(d8, this.C);
               float f1 = (float)(w9$type_q.distance * 4.0);
               if (d8 < hAsDouble(this.C)) {
                  return new WalkAnimationState.Type_m(
                     WalkAnimationState.Type_c.WALKING,
                     uAsDouble(arg7, arg8) * (1.0 - w9$type_q.distance / this.C),
                     0.0,
                     new WalkAnimationState.Type_w(-90.0F, 0.0F, 0.0F, f1, (float)(w9$type_q.speed / 5.0), (float)(this.J * 20.0))
                  );
               } else if (this.i >= d7) {
                  this.w.w = true;
                  return new WalkAnimationState.Type_m(WalkAnimationState.Type_c.IDLE, 0.0, 1.0, new WalkAnimationState.Type_w(f4, f5, f, 0.0F, 0.0F, (float)(this.J * 20.0)));
               } else {
                  double d4 = d8 - hAsDouble(this.C);
                  double d5 = VAsDouble(d4 / 0.48);
                  double d6 = VAsDouble(d4 / 0.33599999999999997);
                  float f2 = (float)(-90.0 + (f4 + 90.0F) * d5);
                  float f3 = (float)(Math.clamp(Math.toRadians(f2 - f4) + f5, -0.75, 0.75) * d6);
                  return new WalkAnimationState.Type_m(WalkAnimationState.Type_c.TURNING, 0.0, 0.0, new WalkAnimationState.Type_w(f2, f3, (float)(f * d6), f1, 0.0F, (float)(this.J * 20.0)));
               }
            }
         }
      } else {
         return new WalkAnimationState.Type_m(WalkAnimationState.Type_c.HIDDEN, 0.0, 0.0, new WalkAnimationState.Type_w(-90.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F));
      }
   }

   private static WalkAnimationState.Type_q jAsW9_Type_q(double arg0, double arg2) {
      double d0 = Math.max(0.0, arg2 / 3.8 - 0.18);
      if (arg0 >= hAsDouble(arg2)) {
         return new WalkAnimationState.Type_q(arg2, 0.0);
      } else if (arg0 < 0.14) {
         double d2 = Math.max(0.0, arg0);
         return new WalkAnimationState.Type_q(
            3.8 * (d2 / 2.0 - 0.02228169203286535 * Math.sin(3.141592653589793 * d2 / 0.14)), 3.8 * (0.5 - 0.5 * Math.cos(3.141592653589793 * d2 / 0.14))
         );
      } else if (arg0 < 0.14 + d0) {
         return new WalkAnimationState.Type_q(3.8 * (0.07 + arg0 - 0.14), 3.8);
      } else {
         double d1 = arg0 - 0.14 - d0;
         return new WalkAnimationState.Type_q(
            3.8 * (0.07 + d0 + d1 / 2.0 + 0.03501408748021698 * Math.sin(3.141592653589793 * d1 / 0.22)),
            3.8 * (0.5 + 0.5 * Math.cos(3.141592653589793 * d1 / 0.22))
         );
      }
   }

   private static double VAsDouble(double arg0) {
      arg0 = Math.clamp(arg0, 0.0, 1.0);
      return arg0 * arg0 * arg0 * (arg0 * (arg0 * 6.0 - 15.0) + 10.0);
   }

   public void NAsVoid(boolean arg1) {
      if (arg1) {
         this.w.w = true;
      }

      this.rAsVoid();
   }

   public void lAsVoid() {
      this.w.w = this.Y = false;
      this.i = 0.0;
      this.rAsVoid();
   }

   public void rAsVoid() {
      this.T = -1L;
      this.P = false;
   }

   public static enum Type_c {
      HIDDEN,
      WALKING,
      TURNING,
      IDLE;
   }

   public static final class Type_f {
      private boolean w;

      public WalkAnimationState GAsW9() {
         return new WalkAnimationState(this);
      }
   }

   public record Type_i(MenuLayout.Type_c model, MenuLayout.Type_c name, float scale, int floorY, boolean visible) {
      public float centerX() {
         return this.model.x() + this.model.width() / 2.0F;
      }

      public int renderWidth() {
         return Math.max(this.model.width(), (int)Math.ceil(this.scale * 2.3));
      }
   }

   public record Type_m(WalkAnimationState.Type_c stage, double xOffset, double nameOpacity, WalkAnimationState.Type_w pose) {
   }

   private record Type_q(double distance, double speed) {
   }

   public record Type_w(float bodyYaw, float headYaw, float headPitch, float walkPosition, float walkSpeed, float ageInTicks) {
   }
}

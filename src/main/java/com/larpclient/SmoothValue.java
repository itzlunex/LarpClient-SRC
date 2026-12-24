package com.larpclient;

import java.util.Objects;
import java.util.function.LongSupplier;

public final class SmoothValue {
   private final LongSupplier y;
   private double Y;
   private double Z;
   private long a;
   private double i = 1.0;
   private SmoothValue.Type_e H = SmoothValue.Type_e.CUBIC_OUT;

   public SmoothValue(double arg1) {
      this(arg1, System::nanoTime);
   }

   public SmoothValue(double arg1, LongSupplier arg3) {
      this.y = Objects.requireNonNull(arg3);
      this.Y = this.Z = arg1;
      this.a = arg3.getAsLong();
   }

   public void aAsVoid(double arg1) {
      this.Y = this.Z = arg1;
      this.a = this.y.getAsLong();
   }

   public double yAsDouble() {
      return this.Y + (this.Z - this.Y) * this.H.zAsDouble((this.y.getAsLong() - this.a) / this.i);
   }

   public void PAsVoid(int arg1) {
      if (this.yAsDouble() >= 1.0) {
         this.aAsVoid(0.0);
      }

      this.YAsDouble(1.0, arg1, SmoothValue.Type_e.CUBIC_OUT);
   }

   public double bAsDouble(double arg1, int arg3) {
      return this.YAsDouble(arg1, arg3, SmoothValue.Type_e.CUBIC_OUT);
   }

   public double YAsDouble(double arg1, int arg3, SmoothValue.Type_e arg4) {
      if (this.Z != arg1) {
         this.Y = this.yAsDouble();
         this.Z = arg1;
         this.a = this.y.getAsLong();
         this.i = Math.max(1, arg3) * 1000000.0;
         this.H = arg4;
      }

      return this.yAsDouble();
   }

   public static enum Type_e {
      LINEAR,
      QUAD_IN,
      QUAD_OUT,
      QUAD_IN_OUT,
      CUBIC_IN,
      CUBIC_OUT,
      CUBIC_IN_OUT,
      EXPO_OUT,
      SINE_OUT,
      BACK_OUT;

      public double zAsDouble(double arg1) {
         double d0 = Math.clamp(arg1, 0.0, 1.0);

         return switch (this) {
            case LINEAR -> d0;
            case QUAD_IN -> d0 * d0;
            case QUAD_OUT -> 1.0 - (1.0 - d0) * (1.0 - d0);
            case QUAD_IN_OUT -> d0 < 0.5 ? 2.0 * d0 * d0 : 1.0 - Math.pow(-2.0 * d0 + 2.0, 2.0) / 2.0;
            case CUBIC_IN -> d0 * d0 * d0;
            case CUBIC_OUT -> 1.0 - Math.pow(1.0 - d0, 3.0);
            case CUBIC_IN_OUT -> d0 < 0.5 ? 4.0 * d0 * d0 * d0 : 1.0 - Math.pow(-2.0 * d0 + 2.0, 3.0) / 2.0;
            case EXPO_OUT -> d0 == 1.0 ? 1.0 : 1.0 - Math.pow(2.0, -10.0 * d0);
            case SINE_OUT -> Math.sin(d0 * 3.141592653589793 / 2.0);
            case BACK_OUT -> 1.0 + 2.70158 * Math.pow(d0 - 1.0, 3.0) + 1.70158 * Math.pow(d0 - 1.0, 2.0);
         };
      }
   }
}

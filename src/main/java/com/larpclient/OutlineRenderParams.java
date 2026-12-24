package com.larpclient;

import com.larpclient.module.ColorSetting;
import com.larpclient.module.NumberSetting;
import com.larpclient.module.Setting;
import java.util.List;
import java.util.function.Consumer;

public final class OutlineRenderParams {
   public final ColorSetting z = new ColorSetting("Color 1", "First gradient color", -16738561);
   public final ColorSetting t = new ColorSetting("Color 2", "Second gradient color", -16111496);
   public final NumberSetting Z = bAsNumberSetting("Line Width", "Outline radius in screen pixels", 2.0, 1.0, 8.0, 0.5);
   public final NumberSetting J = bAsNumberSetting("Outline Opacity", "Silhouette border opacity", 1.0, 0.0, 1.0, 0.05);
   public final NumberSetting P = bAsNumberSetting("Fill Opacity", "Gradient inside the silhouette", 0.25, 0.0, 1.0, 0.05);
   public final NumberSetting d = bAsNumberSetting("Glow Radius", "Gaussian halo radius in pixels", 12.0, 0.0, 32.0, 1.0);
   public final NumberSetting y = bAsNumberSetting("Glow Intensity", "Soft halo strength", 0.75, 0.0, 1.0, 0.05);
   public final NumberSetting h = bAsNumberSetting("Speed", "Gradient cycles per second", 0.5, 0.0, 3.0, 0.1);
   public final NumberSetting D = bAsNumberSetting("Gradient Scale", "Gradient repetitions across the screen", 1.0, 0.25, 4.0, 0.25);
   private final OutlineRenderParams.Type_f g = new OutlineRenderParams.Type_f();

   public OutlineRenderParams(Consumer<Setting<?>> arg1) {
      for (Setting setting : List.of(this.z, this.t, this.Z, this.J, this.P, this.d, this.y, this.h, this.D)) {
         arg1.accept(setting);
      }

      this.d.visibleWhen(() -> this.y.getValue() > 0.0);
   }

   private static NumberSetting bAsNumberSetting(String arg0, String arg1, double arg2, double arg4, double arg6, double arg8) {
      return new NumberSetting(arg0, arg1, arg2, arg4, arg6, arg8);
   }

   public List<Setting<?>> PAsList() {
      return List.of(this.z, this.t);
   }

   public List<Setting<?>> xAsList() {
      return List.of(this.Z, this.J, this.P);
   }

   public List<Setting<?>> sAsList() {
      return List.of(this.d, this.y);
   }

   public List<Setting<?>> bAsList() {
      return List.of(this.h, this.D);
   }

   public OutlineRenderParams.Type_e NAsBp_Type_e(boolean arg1) {
      return new OutlineRenderParams.Type_e(
         this.z.getValue(),
         this.t.getValue(),
         this.Z.getValue().floatValue(),
         this.D.getValue().floatValue(),
         this.P.getValue().floatValue(),
         this.J.getValue().floatValue(),
         this.d.getValue().floatValue(),
         this.y.getValue().floatValue(),
         this.g.UAsFloat(HighResClock.RAsDouble(), this.h.getValue()),
         arg1
      );
   }

   public void EAsVoid() {
      this.g.zAsVoid();
   }

   public record Type_e(
      int color1, int color2, float lineWidth, float scale, float fill, float outline, float radius, float intensity, float phase, boolean entityColor
   ) {
      public boolean glowing() {
         return this.radius > 0.0F && this.intensity > 0.0F;
      }
   }

   public static final class Type_f {
      private double M = 0.0 / 0.0;
      private double l;

      public float UAsFloat(double arg1, double arg3) {
         if (Double.isFinite(arg1) && Double.isFinite(arg3)) {
            if (Double.isFinite(this.M) && arg1 >= this.M) {
               this.l = (this.l + (arg1 - this.M) * Math.max(0.0, arg3)) % 1.0;
            }

            this.M = arg1;
            return (float)this.l;
         } else {
            return (float)this.l;
         }
      }

      public void zAsVoid() {
         this.M = 0.0 / 0.0;
         this.l = 0.0;
      }
   }
}

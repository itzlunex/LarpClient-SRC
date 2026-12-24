package com.larpclient;

import java.util.List;
import org.joml.Matrix3x2f;

public final class BoxOutlineHelper {
   public static final List<String> L = List.of("Fade", "Tilt", "Slide", "Pop", "Zoom", "CRT");

   private BoxOutlineHelper() {
   }

   public static Matrix3x2f mAsMatrix3x2f(String arg0, double arg1, double arg3, double arg5) {
      float f = (float)Math.clamp(arg1, 0.0, 1.0);
      Matrix3x2f matrix3x2f = new Matrix3x2f();
      if (arg0.equals("Slide")) {
         return matrix3x2f;
      } else {
         matrix3x2f.translate((float)arg3, (float)arg5);
         switch (arg0) {
            case "Pop":
               matrix3x2f.translate(0.0F, (1.0F - f) * 13.0F).scale(0.9F + 0.1F * (float)SmoothValue.Type_e.BACK_OUT.zAsDouble(f));
               break;
            case "Zoom":
               matrix3x2f.scale(0.55F + 0.45F * f);
               break;
            case "CRT":
               matrix3x2f.scale(Math.max(0.003F, iAsFloat(f)), 0.01F + 0.99F * yAsFloat(f));
               break;
            case "Tilt":
               matrix3x2f.rotate((float)Math.toRadians((1.0F - f) * -22.0F));
               matrix3x2f.scale(1.0F, (float)Math.cos(Math.toRadians((1.0F - f) * 12.0F)));
               matrix3x2f.scale(0.5F + f * 0.5F);
               break;
            default:
               matrix3x2f.scale(0.5F + f * 0.5F);
         }

         return matrix3x2f.translate((float)(-arg3), (float)(-arg5));
      }
   }

   public static double NAsDouble(String arg0, double arg1) {
      double d0 = Math.clamp(arg1, 0.0, 1.0);
      return arg0.equals("CRT") ? Math.min(1.0, d0 * 4.0) : d0;
   }

   public static double cAsDouble(String arg0, double arg1) {
      return arg0.equals("CRT") ? (1.0F - yAsFloat((float)Math.clamp(arg1, 0.0, 1.0))) * 0.85 : 0.0;
   }

   private static float iAsFloat(float arg0) {
      return (float)SmoothValue.Type_e.CUBIC_OUT.zAsDouble(Math.min(1.0F, arg0 / 0.4F));
   }

   private static float yAsFloat(float arg0) {
      return (float)SmoothValue.Type_e.CUBIC_OUT.zAsDouble(Math.max(0.0F, (arg0 - 0.35F) / 0.65F));
   }
}

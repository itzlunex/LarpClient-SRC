package com.larpclient;

import net.minecraft.class_4587;
import net.minecraft.class_7833;

public final class HitboxHelper {
   public static final String[] N = new String[]{
      "Mode 1",
      "Mode 2",
      "Mode 3",
      "Mode 4",
      "Mode 5",
      "Module 1",
      "Module 2",
      "Module 3",
      "Module 4",
      "Module 5",
      "Module 6",
      "Module 7",
      "Module 8",
      "360",
      "Slant",
      "Triangle",
      "Shift",
      "Break",
      "Lunge",
      "Spear",
      "Down",
      "Jelly",
      "Shake"
   };

   private HitboxHelper() {
   }

   public static float oAsFloat(float arg0) {
      return Float.isFinite(arg0) ? Math.clamp(arg0, 0.0F, 1.0F) : 0.0F;
   }

   public static int yAsInt(int arg0, double arg1) {
      double d0 = Double.isFinite(arg1) ? Math.clamp(arg1, 0.25, 3.0) : 1.0;
      return Math.max(1, (int)Math.round(arg0 * d0));
   }

   public static float RAsFloat(float arg0, boolean arg1, float arg2, float arg3) {
      float f = oAsFloat(arg0);
      if (Math.abs(arg3 - 1.0F) > 0.001F) {
         f = (float)Math.pow(f, arg3);
      }

      if (!arg1) {
         return f;
      } else {
         float f1 = f < 0.5F ? 4.0F * f * f * f : 1.0F - (float)Math.pow(-2.0F * f + 2.0F, 3.0) / 2.0F;
         return f + (f1 - f) * Math.clamp(arg2, 0.0F, 1.0F);
      }
   }

   private static void gAsVoid(class_4587 arg0, float arg1) {
      arg0.method_22907(class_7833.field_40714.rotationDegrees(arg1));
   }

   private static void CAsVoid(class_4587 arg0, float arg1) {
      arg0.method_22907(class_7833.field_40716.rotationDegrees(arg1));
   }

   private static void kAsVoid(class_4587 arg0, float arg1) {
      arg0.method_22907(class_7833.field_40718.rotationDegrees(arg1));
   }

   private static void wAsVoid(class_4587 arg0, float arg1) {
      arg0.method_46416(arg1 * 0.56F, -0.52F, -0.72F);
   }

   private static void vAsVoid(class_4587 arg0, float arg1, float arg2) {
      arg0.method_46416(
         arg1 * -0.4F * (float)Math.sin(Math.sqrt(arg2) * 3.141592653589793),
         0.2F * (float)Math.sin(Math.sqrt(arg2) * 2.0 * 3.141592653589793),
         -0.2F * (float)Math.sin(arg2 * 3.141592653589793)
      );
   }

   private static void qAsVoid(class_4587 arg0, float arg1, float arg2) {
      float f = (float)Math.sin(Math.sqrt(arg2) * 3.141592653589793);
      CAsVoid(arg0, arg1 * (45.0F - 20.0F * (float)Math.sin(arg2 * arg2 * 3.141592653589793)));
      kAsVoid(arg0, arg1 * -20.0F * f);
      gAsVoid(arg0, -80.0F * f);
      CAsVoid(arg0, arg1 * -45.0F);
   }

   public static void kAsVoid(class_4587 arg0, String arg1, boolean arg2, float arg3, HitboxHelper.Type_j arg4, HitboxHelper.Type_r arg5) {
      float f = RAsFloat(arg3, arg4.smooth, arg4.smoothAmount, arg4.curve);
      float f1 = (float)Math.sin(Math.sqrt(f) * 3.141592653589793);
      float f2 = (float)Math.sin(f * 3.141592653589793);
      float f3 = arg2 ? -1.0F : 1.0F;
      float f4 = arg4.strength * 10.0F;
      if (arg1.equals("Module 8")) {
         vAsVoid(arg0, f3, f);
      }

      wAsVoid(arg0, f3);
      if (!arg1.equals("Mode 1") && !arg1.equals("Module 8")) {
         switch (arg1) {
            case "Mode 2":
               gAsVoid(arg0, 50.0F);
               CAsVoid(arg0, f3 * -60.0F);
               kAsVoid(arg0, f3 * (110.0F + arg4.legacyStrength * f1));
               return;
            case "Mode 3":
               gAsVoid(arg0, 50.0F);
               CAsVoid(arg0, f3 * (-30.0F * (1.0F - f1) - 30.0F + (arg4.legacyStrength - 20.0F) * f1));
               kAsVoid(arg0, f3 * 110.0F);
               return;
            case "Mode 4":
               CAsVoid(arg0, f3 * 90.0F);
               kAsVoid(arg0, f3 * -30.0F);
               gAsVoid(arg0, -80.0F - arg4.legacyStrength * f2);
               return;
            case "Mode 5":
               gAsVoid(arg0, -360.0F * f);
               return;
            default:
               if (arg4.down > 0.0F) {
                  arg0.method_46416(0.0F, -arg4.down * 0.18F * f2, 0.0F);
               }

               switch (arg1) {
                  case "Module 1":
                     CAsVoid(arg0, f3 * (-45.0F - 20.0F * f1));
                     kAsVoid(arg0, f3 * -20.0F * f1);
                     gAsVoid(arg0, -80.0F * f1);
                     CAsVoid(arg0, f3 * 45.0F);
                     gAsVoid(arg0, -f4 * f2);
                     break;
                  case "Module 2":
                     arg0.method_46416(0.0F, 0.15F, -0.3F - arg4.distance);
                     CAsVoid(arg0, f3 * 90.0F);
                     kAsVoid(arg0, f3 * -60.0F);
                     gAsVoid(arg0, -arg4.angle - f4 * f2);
                     break;
                  case "Module 3":
                     gAsVoid(arg0, f * 3.1415927F - f4 * f2);
                     break;
                  case "Module 4":
                     arg0.method_46416(0.0F, 0.15F, -0.3F - arg4.distance);
                     CAsVoid(arg0, f3 * 70.0F);
                     kAsVoid(arg0, f3 * -30.0F);
                     arg0.method_22905(0.9F, 0.9F, 0.9F);
                     gAsVoid(arg0, -arg4.angle - f4 * f2);
                     break;
                  case "Module 5":
                     CAsVoid(arg0, f3 * 45.0F);
                     gAsVoid(arg0, -20.0F * f2);
                     kAsVoid(arg0, f3 * -20.0F * f2);
                     gAsVoid(arg0, -80.0F * f2);
                     CAsVoid(arg0, f3 * -45.0F);
                     break;
                  case "Module 6":
                     CAsVoid(arg0, f3 * (45.0F - 20.0F * f2));
                     kAsVoid(arg0, f3 * -20.0F * f2);
                     gAsVoid(arg0, -80.0F * f2);
                     CAsVoid(arg0, f3 * -45.0F);
                     gAsVoid(arg0, -f4 * f2);
                     break;
                  case "Module 7":
                     arg0.method_46416(0.0F, 0.0F, -0.1F * arg4.strength * f2);
                     CAsVoid(arg0, f3 * 75.0F);
                     kAsVoid(arg0, f3 * (-37.5F * f2 - 60.0F));
                     gAsVoid(arg0, -75.0F);
                     break;
                  case "360":
                     gAsVoid(arg0, -360.0F * f);
                     break;
                  case "Slant":
                     arg0.method_46416(0.0F, 0.0F, -(0.3F + arg4.distance) * f2);
                     gAsVoid(arg0, -35.0F * f2);
                     kAsVoid(arg0, f3 * 35.0F * f2);
                     break;
                  case "Triangle":
                     float f5 = arg5.aAsFloat(oAsFloat(arg3), f);
                     arg0.method_46416(0.0F, 0.02F * f2, -arg4.distance * 0.35F * f2);
                     CAsVoid(arg0, f3 * 45.0F);
                     gAsVoid(arg0, -f5);
                     kAsVoid(arg0, f3 * 10.0F * f2);
                     CAsVoid(arg0, f3 * -45.0F);
                     break;
                  case "Shift":
                  case "Break":
                     arg0.method_46416(f3 * 0.18F, 0.17F, -0.35F - arg4.distance);
                     CAsVoid(arg0, f3 * 90.0F);
                     kAsVoid(arg0, f3 * (arg1.equals("Shift") ? -60 : -30));
                     gAsVoid(arg0, -90.0F - f4 * f2 + arg4.turn);
                     break;
                  case "Lunge":
                     arg0.method_46416(f3 * (0.22F + 0.2F * f2), -0.04F + 0.1F * f2, -0.35F - arg4.distance - 0.28F * f2);
                     CAsVoid(arg0, f3 * (45.0F - f2 * f4 * 0.35F));
                     kAsVoid(arg0, f3 * f2 * -f4 * 0.3F);
                     gAsVoid(arg0, -f2 * f4);
                     CAsVoid(arg0, f3 * 30.0F);
                     break;
                  case "Spear":
                     arg0.method_46416(0.0F, 0.07F, -0.18F - arg4.distance - 0.22F * f2);
                     arg0.method_22905(1.0F, 1.0F, 1.0F + f2 * arg4.strength * 0.03F);
                     gAsVoid(arg0, -90.0F);
                     CAsVoid(arg0, f3 * 20.0F);
                     break;
                  case "Down":
                     arg0.method_46416(f3 * -0.18F * f2, 0.05F + 0.18F * f2, -0.22F - arg4.distance);
                     CAsVoid(arg0, f3 * 65.0F);
                     kAsVoid(arg0, f3 * 5.0F);
                     gAsVoid(arg0, -110.0F - 80.0F * f2);
                     break;
                  case "Jelly":
                     arg0.method_46416(0.0F, 0.04F, -0.2F - arg4.distance - 0.2F * f2);
                     CAsVoid(arg0, f3 * 35.0F);
                     arg0.method_22905(1.0F, 1.0F, 1.0F + f2 * f * arg4.strength * 0.06F);
                     gAsVoid(arg0, -90.0F);
                     break;
                  case "Shake":
                     float f6 = (float)Math.sin(f * 3.141592653589793 * 8.0) * arg4.strength;
                     arg0.method_46416(0.0F, 0.04F * f2, -0.2F - arg4.distance * 0.5F);
                     CAsVoid(arg0, f3 * (110.0F + f6));
                     gAsVoid(arg0, -110.0F);
                     CAsVoid(arg0, f3 * 75.0F);
                     gAsVoid(arg0, 35.0F + f6);
                     break;
                  default:
                     throw new IllegalArgumentException("Unknown swing mode: " + arg1);
               }
         }
      } else {
         qAsVoid(arg0, f3, f);
      }
   }

   public record Type_j(
      float legacyStrength, float strength, float angle, float turn, float down, float distance, boolean smooth, float smoothAmount, float curve
   ) {
   }

   public static final class Type_r {
      private boolean t = true;
      private int h;
      private int F;

      public float aAsFloat(float arg1, float arg2) {
         if (arg1 < 0.03F) {
            this.t = true;
            return this.h * 120.0F;
         } else {
            if (this.t && arg1 > 0.08F) {
               this.F = this.h;
               this.h = (this.h + 1) % 3;
               this.t = false;
            }

            return this.F * 120.0F + arg2 * 120.0F;
         }
      }

      public void EAsVoid() {
         this.t = true;
         this.h = this.F = 0;
      }
   }
}

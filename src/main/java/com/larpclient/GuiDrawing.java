package com.larpclient;

import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.joml.Vector2f;

public final class GuiDrawing {
   private static final class_2960 Q = class_2960.method_60655("lunexsolutions", "textures/gui/glass/fill.png");
   private static final class_2960 Y = class_2960.method_60655("lunexsolutions", "textures/gui/glass/rim.png");
   private static final int[] p = new int[]{0, 48, 80};
   private static final int[] q = new int[]{48, 32, 48};
   static final double f = 6.0;

   private GuiDrawing() {
   }

   private static void AAsVoid(class_332 arg0, class_2960 arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
      arg7 = AlphaScope.iAsInt(arg7);
      if (arg4 > 0 && arg5 > 0 && arg7 >>> 24 != 0) {
         int i = Math.min(arg6, Math.min(arg4, arg5) / 2);

         for (int j = 0; j < 3; j++) {
            int k = j == 0 ? arg3 : (j == 1 ? arg3 + i : arg3 + arg5 - i);
            int l = j == 1 ? arg5 - 2 * i : i;
            if (l > 0) {
               for (int i1 = 0; i1 < 3; i1++) {
                  int j1 = i1 == 0 ? arg2 : (i1 == 1 ? arg2 + i : arg2 + arg4 - i);
                  int k1 = i1 == 1 ? arg4 - 2 * i : i;
                  if (k1 > 0) {
                     arg0.method_25293(
                        class_10799.field_56883,
                        arg1,
                        j1,
                        k,
                        p[i1],
                        p[j],
                        k1,
                        l,
                        q[i1],
                        q[j],
                        128,
                        128,
                        arg1.equals(Y) ? ColorMath.pAsInt(arg7, j == 0 ? 1.0 : (j == 1 ? 0.55 : 0.28)) : arg7
                     );
                  }
               }
            }
         }
      }
   }

   public static void CAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      RoundedShapePipeline.nAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg6);
   }

   static void KAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      AAsVoid(arg0, Q, arg1, arg2, arg3, arg4, arg5, arg6);
   }

   static void WAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      AAsVoid(arg0, Y, arg1, arg2, arg3, arg4, arg5, arg6);
   }

   public static void OAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, double arg8) {
      CAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, ColorMath.xAsInt(arg6, arg7, 0.6));
      RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, ColorMath.pAsInt(ShaderOverlayStyle.I, arg8), ColorMath.pAsInt(ShaderOverlayStyle.a, arg8));
   }

   public static void OAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, double arg7) {
      OAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg6, arg7);
   }

   public static void gAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      JAsVoid(arg0, arg1, arg2, arg3, arg4);
      OAsVoid(arg0, arg1, arg2, arg3, arg4);
   }

   public static void JAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      int i = class_310.method_1551().field_1687 != null ? 1 : 0;
      int j = i != 0 && !TextureBindHelper.zAsBoolean() && BloomQuality.cAsBoolean() ? 1 : 0;
      if (j != 0) {
         Vector2f vector2f = arg0.method_51448().transformPosition(arg1, arg2, new Vector2f());
         float f = arg3 * arg0.method_51448().m00();
         float f1 = arg3 * arg0.method_51448().m01();
         float f2 = arg4 * arg0.method_51448().m10();
         float f3 = arg4 * arg0.method_51448().m11();
         BloomQuality.XAsVoid(
            Math.round(vector2f.x + Math.min(0.0F, f) + Math.min(0.0F, f2)),
            Math.round(vector2f.y + Math.min(0.0F, f1) + Math.min(0.0F, f3)),
            Math.round(Math.abs(f) + Math.abs(f2)),
            Math.round(Math.abs(f1) + Math.abs(f3))
         );
      }

      bAsVoid(arg0, arg1, arg2, arg3, arg4);
      CAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.q, i != 0 && j == 0 ? ShaderOverlayStyle.MAsInt() : ShaderOverlayStyle.d);
      if (ShaderOverlayStyle.hAsBoolean()) {
         RoundedShapePipeline.tAsVoid(arg0, arg1, arg2, arg3, arg4 * 0.5F, ShaderOverlayStyle.q, ColorMath.XAsInt(ShaderOverlayStyle.w, 0.07 * ShaderOverlayStyle.ZAsDouble()), ColorMath.XAsInt(ShaderOverlayStyle.w, 0.0));
      }
   }

   public static void fAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      LarpClient lunexsolutions = LarpClient.CAsLarpClient();
      int i = lunexsolutions != null && !lunexsolutions.fAsBo().yAsN7().Z ? 0 : 1;
      double d0 = i != 0 ? 0.5 + 0.5 * Math.sin(System.nanoTime() / 1.0E9 * 1.6) : 0.5;
      HAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.q, 14.0F, ColorMath.XAsInt(ShaderOverlayStyle.w, (0.12 + 0.05 * d0) * ShaderOverlayStyle.ZAsDouble()));
   }

   public static void OAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      if (ShaderOverlayStyle.hAsBoolean()) {
         RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.q, ColorMath.xAsInt(ShaderOverlayStyle.I, ColorMath.XAsInt(ShaderOverlayStyle.w, 0.5), 0.65 * ShaderOverlayStyle.ZAsDouble()), ShaderOverlayStyle.a);
      } else {
         RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.q, ShaderOverlayStyle.I, ShaderOverlayStyle.a);
      }
   }

   public static void DAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      CAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.J, ShaderOverlayStyle.j);
      RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.J, ColorMath.pAsInt(ShaderOverlayStyle.I, 0.8), ColorMath.pAsInt(ShaderOverlayStyle.I, 0.8));
   }

   public static void PAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, double arg7) {
      if (ShaderOverlayStyle.hAsBoolean() && arg7 > 0.0) {
         RoundedShapePipeline.CAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, 10.0F + 6.0F * (float)arg7, ColorMath.pAsInt(ShaderOverlayStyle.k, 0.35 * arg7), ColorMath.pAsInt(ShaderOverlayStyle.k, 0.7 * arg7));
      }

      CAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg6);
      RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, ShaderOverlayStyle.I, ShaderOverlayStyle.I);
   }

   public static void HAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, int arg7) {
      if (ShaderOverlayStyle.hAsBoolean() && BloomQuality.U != BloomQuality.Type_w.Off) {
         RoundedShapePipeline.CAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg7);
      }
   }

   public static void aAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      if (ShaderOverlayStyle.hAsBoolean()) {
         LarpClient lunexsolutions = LarpClient.CAsLarpClient();
         double d0 = lunexsolutions != null && !lunexsolutions.fAsBo().yAsN7().Z ? 0.0 : System.nanoTime() / 1.0E9 / 6.0;
         RoundedShapePipeline.tAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, BloomQuality.U == BloomQuality.Type_w.Off ? 0.0F : 6.0F, d0, arg6);
      }
   }

   public static void TAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, double arg5) {
      BAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.hAsBoolean() ? Math.min(8, arg4 / 2) : ShaderOverlayStyle.T, arg5);
   }

   public static void BAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, double arg6) {
      if (!ShaderOverlayStyle.hAsBoolean()) {
         OAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, ShaderOverlayStyle._Z, 0.5 + 0.6 * arg6);
         if (arg6 > 0.001) {
            RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, ColorMath.XAsInt(ShaderOverlayStyle.u, 0.45 * arg6), ColorMath.XAsInt(ShaderOverlayStyle.u, 0.25 * arg6));
         }
      } else {
         int i = ShaderOverlayStyle.WAsInt(arg1, ShaderOverlayStyle._Z);
         if (arg6 > 0.001) {
            RoundedShapePipeline.CAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, 7.0F, ColorMath.XAsInt(i, 0.24 * arg6), ColorMath.XAsInt(i, 0.24 * arg6));
         }

         CAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, ColorMath.xAsInt(ShaderOverlayStyle._Z, ShaderOverlayStyle.h, 0.5 * arg6));
         RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, ColorMath.xAsInt(ShaderOverlayStyle.I, ColorMath.XAsInt(i, 0.9), arg6), ColorMath.xAsInt(ShaderOverlayStyle.a, ColorMath.XAsInt(i, 0.9), arg6));
      }
   }

   public static void iAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      if (ShaderOverlayStyle.hAsBoolean()) {
         PAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.E, ColorMath.xAsInt(ShaderOverlayStyle.M, ShaderOverlayStyle.j | 0xFF000000, 0.35), 1.0);
      } else {
         CAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.l, ShaderOverlayStyle._C);
         GuiTextureDrawing.oAsVoid(arg0, arg1, arg2 + 4, Math.max(0, arg4 - 8), true, ShaderOverlayStyle.I);
      }
   }

   public static void dAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      if (ShaderOverlayStyle.hAsBoolean()) {
         RoundedShapePipeline.cAsVoid(arg0, arg1 - 1, arg2 - 1, arg3 + 2, arg4 + 2, arg5 + 1, ColorMath.XAsInt(ShaderOverlayStyle.WAsInt(arg1, ShaderOverlayStyle.M), 0.85));
      } else {
         RoundedShapePipeline.SAsVoid(arg0, arg1 - 1, arg2 - 1, arg3 + 2, arg4 + 2, arg5 + 1, ColorMath.pAsInt(ShaderOverlayStyle.u, 0.55), ColorMath.pAsInt(ShaderOverlayStyle.u, 0.3));
      }
   }

   public static void TAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, double arg5, boolean arg7) {
      OAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.T, ColorMath.xAsInt(ShaderOverlayStyle.M, ShaderOverlayStyle.h, arg7 ? 1.0 : arg5), 0.6 + arg5 * 0.4);
   }

   public static void qAsVoid(class_332 arg0, int arg1, int arg2, boolean arg3) {
      uAsVoid(arg0, arg1, arg2, arg3 ? 1.0 : 0.0);
   }

   public static void uAsVoid(class_332 arg0, int arg1, int arg2, double arg3) {
      FAsVoid(arg0, arg1, arg2, arg3, ShaderOverlayStyle.tAsInt(arg1), TickSchedulerHelper.controlInk(ShaderOverlayStyle.m) == -15132391);
   }

   public static void FAsVoid(class_332 arg0, int arg1, int arg2, double arg3, int arg5, boolean arg6) {
      double d0 = Math.clamp(arg3, 0.0, 1.0);
      int i = TickSchedulerHelper.readableAccent(arg5, ShaderOverlayStyle.M | 0xFF000000);
      int j = TickSchedulerHelper.controlInk(i);
      if (ShaderOverlayStyle.hAsBoolean()) {
         j = TickSchedulerHelper.contrast(-1, i) >= 2.2 ? -1 : -15132388;
         int k = arg6 ? -2894888 : ColorMath.xAsInt(ShaderOverlayStyle.X | 0xFF000000, ShaderOverlayStyle.u, 0.12);
         int l = arg6 ? -1 : -3552816;
         String s = ShaderOverlayStyle.yAsBd_Type_p().switches();
         switch (s) {
            case "Square":
               NAsVoid(arg0, arg1, arg2, d0, i, k, ColorMath.xAsInt(l, j, d0), arg6);
               return;
            case "Minimal":
               cAsVoid(arg0, arg1, arg2, d0, i, k, arg6);
               return;
            default:
               if (d0 > 0.01) {
                  HAsVoid(arg0, arg1, arg2, 24.0F, 13.0F, 6.5F, 5.0F, ColorMath.XAsInt(i, 0.35 * d0));
               }

               RoundedShapePipeline.nAsVoid(arg0, arg1, arg2, 24.0F, 13.0F, 6.5F, ColorMath.xAsInt(k, i, d0));
               if (d0 > 0.01) {
                  RoundedShapePipeline.gAsVoid(arg0, arg1, arg2, 24.0F, 13.0F, 6.5F, ColorMath.XAsInt(ShaderOverlayStyle.Q, 0.0), ColorMath.XAsInt(ShaderOverlayStyle.Q, 0.55 * d0));
               }

               if (d0 < 0.999) {
                  RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, 24.0F, 13.0F, 6.5F, ColorMath.pAsInt(ShaderOverlayStyle.I, 1.0 - d0), ColorMath.pAsInt(ShaderOverlayStyle.a, 1.0 - d0));
               }

               float f = (float)(3.15 * (1.0 - Math.abs(d0 * 2.0 - 1.0)));
               float f1 = 9.0F + f;
               float f2 = arg1 + 2 + (float)(11.0 * d0) - f * (float)d0;
               RoundedShapePipeline.CAsVoid(arg0, f2, arg2 + 2, f1, 9.0F, 4.5F, 3.0F, 1207959552, 1509949440);
               RoundedShapePipeline.nAsVoid(arg0, f2, arg2 + 2, f1, 9.0F, 4.5F, ColorMath.xAsInt(l, j, d0));
               if (arg6) {
                  RoundedShapePipeline.SAsVoid(arg0, f2, arg2 + 2, f1, 9.0F, 4.5F, 469762048, 704643072);
               }
         }
      } else {
         int i1 = ColorMath.xAsInt(arg6 ? -9143678 : -12961217, i, d0);
         OAsVoid(arg0, arg1 + 1, arg2 + 1, 22, 12, 6, i1, 0.35);
         int j1 = arg1 + 3 + (int)Math.round(d0 * 10.0);
         CAsVoid(arg0, j1, arg2 + 3, 8, 8, 4, 939524096);
         CAsVoid(arg0, j1, arg2 + 3, 8, 8, 4, ColorMath.xAsInt(-1776408, j, d0));
      }
   }

   private static void NAsVoid(class_332 arg0, int arg1, int arg2, double arg3, int arg5, int arg6, int arg7, boolean arg8) {
      if (arg3 > 0.01) {
         HAsVoid(arg0, arg1, arg2, 24.0F, 13.0F, 2.5F, 5.0F, ColorMath.XAsInt(arg5, 0.3 * arg3));
      }

      RoundedShapePipeline.nAsVoid(arg0, arg1, arg2, 24.0F, 13.0F, 2.5F, ColorMath.xAsInt(arg6, arg5, arg3));
      if (arg3 < 0.999) {
         RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, 24.0F, 13.0F, 2.5F, ColorMath.pAsInt(ShaderOverlayStyle.I, 1.0 - arg3), ColorMath.pAsInt(ShaderOverlayStyle.a, 1.0 - arg3));
      }

      float f = arg1 + 2 + (float)(11.0 * arg3);
      RoundedShapePipeline.CAsVoid(arg0, f, arg2 + 2, 9.0F, 9.0F, 1.5F, 2.5F, 1073741824, 1342177280);
      RoundedShapePipeline.nAsVoid(arg0, f, arg2 + 2, 9.0F, 9.0F, 1.5F, arg7);
      if (arg8) {
         RoundedShapePipeline.SAsVoid(arg0, f, arg2 + 2, 9.0F, 9.0F, 1.5F, 469762048, 704643072);
      }
   }

   private static void cAsVoid(class_332 arg0, int arg1, int arg2, double arg3, int arg5, int arg6, boolean arg7) {
      RoundedShapePipeline.nAsVoid(arg0, arg1 + 1, arg2 + 4, 22.0F, 5.0F, 2.5F, ColorMath.xAsInt(arg6, ColorMath.XAsInt(arg5, 0.55), arg3));
      float f = 5.5F;
      float f1 = arg1 + 1 + f + (float)((22.0F - 2.0F * f) * arg3);
      RoundedShapePipeline.CAsVoid(arg0, f1 - f, arg2 + 1, 2.0F * f, 2.0F * f, f, 2.5F, 1073741824, 1342177280);
      int i = ColorMath.xAsInt(arg7 ? -1 : -1776408, arg5 | 0xFF000000, arg3);
      RoundedShapePipeline.nAsVoid(arg0, f1 - f, arg2 + 1, 2.0F * f, 2.0F * f, f, i);
      float f2 = f * 0.42F;
      RoundedShapePipeline.nAsVoid(arg0, f1 - f2, arg2 + 1 + f - f2, 2.0F * f2, 2.0F * f2, f2, ColorMath.xAsInt(ColorMath.XAsInt(ShaderOverlayStyle.m, 0.6), -1, arg3));
   }

   public static void aAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      if (arg4 > arg3) {
         int i = Math.min(arg3, Math.max(18, arg3 * arg3 / arg4));
         int j = (int)((double)(arg3 - i) * arg5 / (arg4 - arg3));
         CAsVoid(arg0, arg1, arg2 + j, 2, i, 1, ShaderOverlayStyle.hAsBoolean() ? ColorMath.XAsInt(ShaderOverlayStyle.e, 0.4) : -2139654281);
      }
   }

   public static void vAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, double arg5) {
      OAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.p, ColorMath.pAsInt(ShaderOverlayStyle.d, arg5), arg5 * 0.7);
   }

   public static void vAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      wAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.l, arg5);
   }

   public static void wAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      RoundedShapePipeline.SAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg6, ColorMath.pAsInt(arg6, 0.28));
   }

   public static void bAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      uAsVoid(arg0, arg1, arg2, arg3, arg4, ShaderOverlayStyle.q);
   }

   public static void uAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      if (ShaderOverlayStyle.hAsBoolean()) {
         RoundedShapePipeline.CAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, 30.0F, ColorMath.pAsInt(ShaderOverlayStyle.k, 0.25), ShaderOverlayStyle.k);
         RoundedShapePipeline.CAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, 6.0F, ColorMath.pAsInt(ShaderOverlayStyle.k, 0.45), ColorMath.pAsInt(ShaderOverlayStyle.k, 0.7));
      } else {
         for (int i = 8; i >= 2; i -= 2) {
            CAsVoid(arg0, arg1 - i, arg2 - i + 5, arg3 + i * 2, arg4 + i * 2, ShaderOverlayStyle.q + i, 150994944);
         }
      }
   }
}

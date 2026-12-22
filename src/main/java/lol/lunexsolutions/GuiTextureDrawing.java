package lol.lunexsolutions;

import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;

public final class GuiTextureDrawing {
   public static void EmptyActionMarker(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      if (arg3 > 0 && arg4 > 0) {
         arg0.method_25294(arg1, arg2, arg1 + arg3, arg2 + arg4, AutoCloseableQg.iAsInt(arg5));
      }
   }

   public static void dAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6) {
      float f = arg3 - arg1;
      float f1 = arg4 - arg2;
      float f2 = (float)Math.hypot(f, f1);
      if (!(arg5 <= 0.0F) && arg6 >>> 24 != 0 && Float.isFinite(f2)) {
         arg0.method_51448().pushMatrix();

         try {
            arg0.method_51448().translate(arg1, arg2);
            arg0.method_51448().rotate((float)Math.atan2(f1, f));
            arg0.method_51448().translate(-arg5 / 2.0F, -arg5 / 2.0F);
            arg0.method_51448().scale(f2 + arg5, arg5);
            arg0.method_25294(0, 0, 1, 1, AutoCloseableQg.iAsInt(arg6));
         } finally {
            arg0.method_51448().popMatrix();
         }
      }
   }

   public static void oAsVoid(class_332 arg0, int arg1, int arg2, int arg3, boolean arg4, int arg5) {
      if (arg3 > 0 && arg5 >>> 24 != 0) {
         Matrix3x2fStack matrix3x2fstack = arg0.method_51448();
         float f = arg4 ? matrix3x2fstack.m00() : matrix3x2fstack.m11();
         float f1 = f * class_310.method_1551().method_22683().method_4495();
         if (!(f1 <= 1.001F) && matrix3x2fstack.m01() == 0.0F && matrix3x2fstack.m10() == 0.0F) {
            float f2 = arg4 ? matrix3x2fstack.m20() : matrix3x2fstack.m21();
            float f3 = (float)Math.floor((f * (arg4 ? arg1 : arg2) + f2) * f1 / f + 0.001F);
            float f4 = (f3 * f / f1 - f2) / f;
            matrix3x2fstack.pushMatrix();

            try {
               if (arg4) {
                  matrix3x2fstack.translate(f4, arg2).scale(1.0F / f1, arg3);
               } else {
                  matrix3x2fstack.translate(arg1, f4).scale(arg3, 1.0F / f1);
               }

               arg0.method_25294(0, 0, 1, 1, AutoCloseableQg.iAsInt(arg5));
            } finally {
               matrix3x2fstack.popMatrix();
            }
         } else {
            EmptyActionMarker(arg0, arg1, arg2, arg4 ? 1 : arg3, arg4 ? arg3 : 1, arg5);
         }
      }
   }

   public static void AAsVoid(class_332 arg0, float arg1, float arg2, float arg3, float arg4, float arg5, int arg6) {
      RoundedShapePipeline.nAsVoid(arg0, arg1, arg2, arg3, arg4, arg5, arg6);
   }

   public static void pAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      EmptyActionMarker(arg0, arg1, arg2, arg3, 1, arg5);
      EmptyActionMarker(arg0, arg1, arg2 + arg4 - 1, arg3, 1, arg5);
      EmptyActionMarker(arg0, arg1, arg2, 1, arg4, arg5);
      EmptyActionMarker(arg0, arg1 + arg3 - 1, arg2, 1, arg4, arg5);
   }

   public static void mAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      arg0.method_25296(arg1, arg2, arg1 + arg3, arg2 + arg4, AutoCloseableQg.iAsInt(arg5), AutoCloseableQg.iAsInt(arg6));
   }

   public static void RAsVoid(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      if (arg3 >= 0) {
         RoundedShapePipeline.nAsVoid(arg0, arg1 - arg3, arg2 - arg3, arg3 * 2 + 1, arg3 * 2 + 1, arg3 + 0.5F, arg4);
      }
   }

   public static void yAsVoid(class_332 arg0, int arg1, int arg2, int arg3, double arg4, double arg6, int arg8) {
      int i = Math.max(4, Math.min(96, arg3 * 4));

      for (int j = 0; j <= i; j++) {
         double d0 = arg4 + (arg6 - arg4) * j / i;
         EmptyActionMarker(arg0, arg1 + (int)(Math.cos(d0) * arg3), arg2 + (int)(Math.sin(d0) * arg3), 1, 1, arg8);
      }
   }

   public static void AAsVoid(class_332 arg0, class_2960 arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
      arg0.method_25302(class_10799.field_56883, arg1, arg2, arg3, 0.0F, 0.0F, arg4, arg5, arg6, arg7, arg6, arg7);
   }

   public static void PlayerActionHandler(class_332 arg0, int arg1, int arg2, int arg3, int arg4) {
      GuiDrawing.bAsVoid(arg0, arg1, arg2, arg3, arg4);
      GuiDrawing.PlayerActionHandler(arg0, arg1, arg2, arg3, arg4, AutoCloseableResource.l, AutoCloseableResource.M, 0.8);
   }

   public static boolean ZAsBoolean(double arg0, double arg2, int arg4, int arg5, int arg6, int arg7) {
      return arg0 >= arg4 && arg0 < arg4 + arg6 && arg2 >= arg5 && arg2 < arg5 + arg7;
   }
}

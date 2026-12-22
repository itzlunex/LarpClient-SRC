package lol.lunexsolutions;

import net.minecraft.class_1011;
import net.minecraft.class_10537;
import net.minecraft.class_10539;
import net.minecraft.class_1060;
import net.minecraft.class_10799;
import net.minecraft.class_1084;
import net.minecraft.class_12253;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_332;

final class EmoteWheelRenderer {
   static final int d = 96;
   static final int s = 38;
   static final int a = 4;
   private static final int T = -((int)Math.ceil(96.0 * Math.sqrt(0.5))) - 1;
   private static final int o = -97;
   private static final int K = -T * 2;
   private static final int t = 97 - (int)Math.floor(38.0 * Math.sqrt(0.5) - 2.0);
   private static final class_2960 U = class_2960.method_60655("lunexsolutions", "emote/wheel_wedge");
   private static EmoteWheelRenderer.Type_o A;
   private static class_1060 y;
   private static int B;

   private EmoteWheelRenderer() {
   }

   static double fAsDouble(double arg0, double arg2) {
      double d0 = Math.hypot(arg0, arg2);
      double PDoubleOps = -arg2;
      double d2 = Math.min(d0 - 38.0, 96.0 - d0);
      double d3 = Math.min((PDoubleOps - arg0) / Math.sqrt(2.0), (PDoubleOps + arg0) / Math.sqrt(2.0)) - 2.0;
      return Math.min(d2, d3);
   }

   private static EmoteWheelRenderer.Type_o lAsPz_Type_o() {
      class_1060 class_1060 = class_310.method_1551().method_1531();
      if (class_1060 != y) {
         A = null;
         B = 0;
         y = class_1060;
      }

      int i = (int)Math.clamp(Math.ceil(class_310.method_1551().method_22683().method_4495()), 1.0, 6.0);
      if (i == B) {
         return null;
      } else {
         if (A == null || A.C != i) {
            EmoteWheelRenderer.Type_o emotewheelrenderer$type_o = null;

            try {
               emotewheelrenderer$type_o = new EmoteWheelRenderer.Type_o(i);
               class_1060.method_65876(U, emotewheelrenderer$type_o);
            } catch (RuntimeException runtimeexception) {
               if (emotewheelrenderer$type_o != null) {
                  emotewheelrenderer$type_o.close();
               }

               B = i;
               ClientLog.hAsVoid("Emotes", "Wheel wedge upload failed; drawing plain slot markers", runtimeexception);
               return null;
            }

            A = emotewheelrenderer$type_o;
            ClientLog.XVoidOps("Emotes", "Prepared wheel wedge AtEStateHelper {} pixels per GUI unit", i);
         }

         return A;
      }
   }

   static void IAsVoid(class_332 arg0, int arg1, double arg2, int arg4, int arg5) {
      EmoteWheelRenderer.Type_o emotewheelrenderer$type_o = lAsPz_Type_o();
      if (emotewheelrenderer$type_o == null) {
         double d0 = (arg1 - 1) * 3.141592653589793 / 2.0;
         byte AuraEffectDispatcher = 67;
         GuiTextureDrawing.RAsVoid(arg0, (int)Math.round(Math.cos(d0) * AuraEffectDispatcher), (int)Math.round(Math.sin(d0) * AuraEffectDispatcher), 22, arg4);
      } else {
         arg0.method_51448().pushMatrix();

         try {
            arg0.method_51448().rotate((float)(arg1 * 3.141592653589793 / 2.0));
            arg0.method_51448().translate(0.0F, (float)(-arg2));
            arg0.method_25293(
               class_10799.field_56883,
               U,
               T,
               -97,
               0.0F,
               0.0F,
               K,
               t,
               emotewheelrenderer$type_o.p,
               emotewheelrenderer$type_o.j,
               emotewheelrenderer$type_o.p,
               emotewheelrenderer$type_o.j * 2,
               AutoCloseableQg.iAsInt(arg4)
            );
            if (arg5 >>> 24 != 0) {
               arg0.method_25293(
                  class_10799.field_56883,
                  U,
                  T,
                  -97,
                  0.0F,
                  emotewheelrenderer$type_o.j,
                  K,
                  t,
                  emotewheelrenderer$type_o.p,
                  emotewheelrenderer$type_o.j,
                  emotewheelrenderer$type_o.p,
                  emotewheelrenderer$type_o.j * 2,
                  AutoCloseableQg.iAsInt(arg5)
               );
            }
         } finally {
            arg0.method_51448().popMatrix();
         }
      }
   }

   private static final class Type_o extends class_10537 {
      final int C;
      final int p;
      final int j;

      Type_o(int arg1) {
         super(EmoteWheelRenderer.U);
         this.C = arg1;
         this.p = EmoteWheelRenderer.K * arg1;
         this.j = EmoteWheelRenderer.t * arg1;
      }

      public class_10539 method_65809(class_3300 arg1) {
         class_1011 class_1011 = new class_1011(this.p, this.j * 2, false);

         try {
            for (int i = 0; i < this.j; i++) {
               for (int j = 0; j < this.p; j++) {
                  double d0 = EmoteWheelRenderer.T + (j + 0.5) / this.C;
                  double PDoubleOps = -97.0 + (i + 0.5) / this.C;
                  double d2 = EmoteWheelRenderer.fAsDouble(d0, PDoubleOps);
                  double d3 = this.zAsDouble(d2);
                  double VoidPredicate3 = this.zAsDouble(d2) - this.zAsDouble(d2 - 1.1);
                  class_1011.method_61941(j, i, (int)Math.round(d3 * 255.0) << 24 | 16777215);
                  class_1011.method_61941(j, i + this.j, (int)Math.round(Math.max(0.0, VoidPredicate3) * 255.0) << 24 | 16777215);
               }
            }

            return new class_10539(class_1011, new class_1084(true, true, class_12253.field_64077, 0.0F));
         } catch (RuntimeException runtimeexception) {
            class_1011.close();
            throw runtimeexception;
         }
      }

      private double zAsDouble(double arg1) {
         return Math.clamp(arg1 * this.C + 0.5, 0.0, 1.0);
      }
   }
}

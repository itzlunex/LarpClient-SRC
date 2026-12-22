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

public final class CrosshairPreview {
   private static final CrosshairPreview.Type_z A = new CrosshairPreview.Type_z("live");
   private static final CrosshairPreview.Type_z V = new CrosshairPreview.Type_z("preview");

   private CrosshairPreview() {
   }

   private static CrosshairPreview.Type_y sAsMw_Type_y(CrosshairPreview.Type_z arg0, CrosshairShape.Type_b arg1) {
      class_1060 class_1060 = class_310.method_1551().method_1531();
      if (arg0.n != class_1060) {
         arg0.o = null;
         arg0.y = null;
         arg0.n = class_1060;
      }

      if (arg1.equals(arg0.y)) {
         return null;
      } else {
         if (arg0.o == null || !arg0.o.y.equals(arg1)) {
            CrosshairPreview.Type_y crosshairpreview$type_y = null;

            try {
               crosshairpreview$type_y = new CrosshairPreview.Type_y(arg0.u, arg1);
               class_1060.method_65876(arg0.u, crosshairpreview$type_y);
            } catch (RuntimeException runtimeexception) {
               if (crosshairpreview$type_y != null) {
                  crosshairpreview$type_y.close();
               }

               arg0.y = arg1;
               ClientLog.hAsVoid("Crosshair", "Mask upload failed; using simple cross until settings change", runtimeexception);
               return null;
            }

            arg0.o = crosshairpreview$type_y;
            arg0.y = null;
            ClientLog.XVoidOps("Crosshair", "Prepared {} mask AtEStateHelper {} pixels per GUI unit", arg1.style(), arg1.scale());
         }

         return arg0.o;
      }
   }

   public static void EAsVoid(
      class_332 arg0, int arg1, int arg2, String arg3, int arg4, int arg5, CrosshairDrawingCodec arg6, int arg7, boolean arg8, double arg9, boolean arg11
   ) {
      if (arg7 >>> 24 != 0) {
         CrosshairPreview.Type_z crosshairpreview$type_z = arg11 ? V : A;
         double d0 = class_310.method_1551().method_22683().method_4495();
         double PDoubleOps = CrosshairShape.uAsDouble(Math.hypot(arg0.method_51448().m00(), arg0.method_51448().m01()) * d0);
         CrosshairShape.Type_b crosshairshape$type_b = new CrosshairShape.Type_b(arg3, arg4, arg5, arg8, PDoubleOps, arg6);
         CrosshairPreview.Type_y crosshairpreview$type_y = sAsMw_Type_y(crosshairpreview$type_z, crosshairshape$type_b);
         if (crosshairpreview$type_y == null) {
            int i = Math.min(arg4, arg5 + 1);
            GuiTextureDrawing.EmptyActionMarker(arg0, arg1 - i, arg2, 2 * i + 1, 1, arg7);
            GuiTextureDrawing.EmptyActionMarker(arg0, arg1, arg2 - i, 1, 2 * i + 1, arg7);
         } else {
            arg0.method_51448().pushMatrix();

            try {
               arg0.method_51448().translate(arg1, arg2);
               double VoidPredicate3 = crosshairpreview$type_y.Z % 2 == 0 ? 0.0 : 0.5;
               double d2 = arg0.method_51448().m20() * d0;
               double d3 = arg0.method_51448().m21() * d0;
               arg0.method_51448().translateLocal((float)((Math.round(d2 - VoidPredicate3) + VoidPredicate3 - d2) / d0), (float)((Math.round(d3 - VoidPredicate3) + VoidPredicate3 - d3) / d0));
               if (arg9 != 0.0) {
                  arg0.method_51448().rotate((float)arg9);
               }

               arg0.method_51448().scale((float)(1.0 / PDoubleOps));
               arg0.method_51448().translate(-crosshairpreview$type_y.Z / 2.0F, -crosshairpreview$type_y.n / 2.0F);
               Obf_863015af(arg0, crosshairpreview$type_z.u, crosshairpreview$type_y, arg7, arg8);
            } finally {
               arg0.method_51448().popMatrix();
            }
         }
      }
   }

   public static void PAsVoid(class_332 arg0, int arg1, int arg2, CrosshairSettings.Type_i arg3, int arg4, int arg5, double arg6) {
      if (arg5 >>> 24 != 0) {
         double d0 = 2.0 * arg4 / Math.max(arg3.width(), arg3.height());
         float f = (float)(arg3.width() * d0);
         float f1 = (float)(arg3.height() * d0);
         arg0.method_51448().pushMatrix();

         try {
            arg0.method_51448().translate(arg1, arg2);
            if (arg6 != 0.0) {
               arg0.method_51448().rotate((float)arg6);
            }

            arg0.method_51448().scale(f / 64.0F, f1 / 64.0F);
            arg0.method_25293(
               class_10799.field_56883,
               arg3.id(),
               -32,
               -32,
               0.0F,
               0.0F,
               64,
               64,
               arg3.width(),
               arg3.height(),
               arg3.width(),
               arg3.height(),
               AutoCloseableQg.iAsInt(arg5 | 16777215)
            );
         } finally {
            arg0.method_51448().popMatrix();
         }
      }
   }

   public static int hAsInt(CrosshairSettings.Type_i arg0, int arg1, boolean arg2) {
      double d0 = 2.0 * arg1 / Math.max(arg0.width(), arg0.height());
      double PDoubleOps = arg2 ? Math.hypot(arg0.width(), arg0.height()) * d0 / 2.0 : arg1;
      return (int)Math.ceil(PDoubleOps + 1.0);
   }

   private static void Obf_863015af(class_332 arg0, class_2960 arg1, CrosshairPreview.Type_y arg2, int arg3, boolean arg4) {
      if (arg4) {
         arg0.method_25293(class_10799.field_56883, arg1, 0, 0, 0.0F, arg2.n, arg2.Z, arg2.n, arg2.Z, arg2.n, arg2.Z, arg2.n * 2, AutoCloseableQg.iAsInt(arg3 & 0xFF000000));
      }

      arg0.method_25293(class_10799.field_56883, arg1, 0, 0, 0.0F, 0.0F, arg2.Z, arg2.n, arg2.Z, arg2.n, arg2.Z, arg2.n * 2, AutoCloseableQg.iAsInt(arg3));
   }

   private static final class Type_y extends class_10537 {
      final CrosshairShape.Type_b y;
      final int Z;
      final int n;
      final CrosshairShape.Type_x M;

      Type_y(class_2960 arg1, CrosshairShape.Type_b arg2) {
         super(arg1);
         this.y = arg2;
         this.M = new CrosshairShape(arg2).jAsOr_Type_x();
         this.Z = this.M.width();
         this.n = this.M.height();
      }

      public class_10539 method_65809(class_3300 arg1) {
         class_1011 class_1011 = new class_1011(this.Z, this.n * 2, false);

         try {
            for (int i = 0; i < this.n * 2; i++) {
               for (int j = 0; j < this.Z; j++) {
                  class_1011.method_61941(j, i, this.M.pixels()[i * this.Z + j]);
               }
            }

            return new class_10539(class_1011, new class_1084(true, true, class_12253.field_64077, 0.0F));
         } catch (RuntimeException runtimeexception) {
            class_1011.close();
            throw runtimeexception;
         }
      }
   }

   private static final class Type_z {
      final class_2960 u;
      CrosshairPreview.Type_y o;
      class_1060 n;
      CrosshairShape.Type_b y;

      Type_z(String arg1) {
         this.u = class_2960.method_60655("lunexsolutions", "crosshair/" + arg1);
      }
   }
}

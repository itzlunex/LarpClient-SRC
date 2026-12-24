package com.larpclient;

import net.minecraft.class_10799;
import net.minecraft.class_332;

public final class StaffHudHelper {
   private StaffHudHelper() {
   }

   public static void AAsVoid(class_332 arg0, long arg1, boolean arg3) {
      StartupOverlay o2 = com.larpclient.StartupOverlay.W;
      int i = arg0.method_51421();
      int j = arg0.method_51443();
      arg0.method_25294(0, 0, i, j, ColorMath.XAsInt(-16777216, 1.0 - o2.nAsDouble(arg1, arg3)));
      double d0 = o2.jAsDouble(arg1, arg3);
      if (!(d0 <= 0.0)) {
         TitleBrandRenderer.Type_t b3$type_t = TitleBrandRenderer.TAsB3_Type_t(i, j);
         MenuLayout.Type_c menulayout$type_c = b3$type_t.glow();
         double d1 = d0 * o2.ZAsDouble(arg1, arg3);
         arg0.method_71048();
         arg0.method_25293(
            class_10799.field_56883,
            StartupPresentation.m,
            menulayout$type_c.x(),
            menulayout$type_c.y(),
            0.0F,
            TitleBrandRenderer.a,
            menulayout$type_c.width(),
            menulayout$type_c.height(),
            256,
            256,
            512,
            TitleBrandRenderer.m,
            ColorMath.XAsInt(-1379585, d1 * 0.2)
         );
         MenuLayout.Type_c menulayout$type_c1 = b3$type_t.logo();
         arg0.method_71048();
         arg0.method_51448().pushMatrix();

         try {
            arg0.method_51448()
               .translate(menulayout$type_c1.x() + menulayout$type_c1.width() / 2.0F, menulayout$type_c1.y() + menulayout$type_c1.height() / 2.0F);
            arg0.method_51448().rotate((float)o2.PAsDouble(arg1, arg3));
            float f = (float)o2.NAsDouble(arg1, arg3);
            arg0.method_51448().scale(f, f);
            arg0.method_25293(
               class_10799.field_56883,
               StartupPresentation.t,
               -menulayout$type_c1.width() / 2,
               -menulayout$type_c1.height() / 2,
               0.0F,
               0.0F,
               menulayout$type_c1.width(),
               menulayout$type_c1.height(),
               64,
               64,
               64,
               64,
               ColorMath.XAsInt(-1, d1)
            );
         } finally {
            arg0.method_51448().popMatrix();
         }

         MenuLayout.Type_c menulayout$type_c2 = b3$type_t.title();
         int k = o2.DAsInt(arg1, arg3);
         if (k > 0) {
            arg0.method_71048();
            arg0.method_25293(
               class_10799.field_56883,
               StartupPresentation.m,
               menulayout$type_c2.x(),
               menulayout$type_c2.y(),
               0.0F,
               k * 96,
               menulayout$type_c2.width(),
               menulayout$type_c2.height(),
               512,
               96,
               512,
               TitleBrandRenderer.m,
               ColorMath.XAsInt(-723722, d0)
            );
         }
      }
   }
}

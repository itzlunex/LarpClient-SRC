package lol.lunexsolutions;

import lol.lunexsolutions.module.Halloween;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_332;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class MenuLogoAssets {
   private static final class_2960 r = class_2960.method_60655("lunexsolutions", "textures/gui/logo.png");
   private static final class_2960 Y = class_2960.method_60655("lunexsolutions", "textures/gui/logo-halloween.png");
   private static final b k = new PetGeometryBuilder();
   private static int O = -1;
   private static boolean V;
   private static boolean N;
   private static boolean S;
   private static class_2960 u;

   private MenuLogoAssets() {
   }

   public static class_2960 oAsIdentifier() {
      if (O != BloomQuality.J) {
         O = BloomQuality.J;
         class_3300 class_3300 = class_310.method_1551().method_1478();
         V = class_3300.method_14486(r).isPresent();
         N = class_3300.method_14486(Y).isPresent();
         if (!V) {
            ClientLog.oAsVoid("Menu", "Logo texture missing; monochrome waves remain available, retry after resource reload");
         }

         if (!N) {
            ClientLog.oAsVoid("Menu", "Halloween logo missing; using the regular logo, retry after resource reload");
         }

         u = null;
         S = false;
      }

      class_2960 class_2960 = Halloween.vAsBoolean() && N ? Y : r;
      if (!class_2960.equals(u)) {
         u = class_2960;
         ClientLog.GenericVoidOps("Menu", "Menu logo: {}; standard backdrop and navigation retained", class_2960);
      }

      return class_2960;
   }

   public static void gAsVoid(class_332 arg0, int arg1, int arg2) {
      if (arg1 > 0 && arg2 > 0) {
         class_310 class_310 = net.minecraft.class_310.method_1551();
         ClientPreferences clientpreferences = LunexSolutions.CAsLunexSolutions().fAsBo().yAsN7();
         int i = clientpreferences.Z && clientpreferences.L != WorldTimePreset.Type_b.STATIC ? 1 : 0;
         class_2960 class_2960 = oAsIdentifier();
         double d0 = class_310.field_1755 instanceof ClientTitleScreen clienttitlescreen ? clienttitlescreen.ZAsNc().BowChargeMath() : 1.0;
         k.nAsVoid(System.nanoTime(), i != 0, (Double)class_310.field_1690.method_45581().method_41753());
         arg0.method_25294(0, 0, arg1, arg2, Obf_fb0f88b2.xAsInt(-16777216, -16185079, d0));
         arg0.method_71048();
         float f1 = 1 / Math.max(1, class_310.method_22683().method_4495());

         for (int l = 0; l < 2; l++) {
            int j = l == 1 ? 1 : 0;
            float f = (float)((1.0 - d0) * PetGeometryBuilder.VAsDouble(arg1, arg2) * (j != 0 ? 1 : -1));
            Matrix3x2f matrix3x2f = new Matrix3x2f(arg0.method_51448()).translate(f, 0.0F);
            int k = (int)Math.ceil(PetGeometryBuilder.VAsDouble(arg1, arg2) + f1);
            class_8030 class_8030 = new class_8030(j != 0 ? arg1 - k : 0, 0, k, arg2).method_71523(matrix3x2f);
            if (arg0.field_44659.method_70863() != null) {
               class_8030 = arg0.field_44659.method_70863().method_49701(class_8030);
            }

            arg0.field_59826
               .method_70919(new MenuLogoAssets.Type_v(matrix3x2f, arg1, arg2, j != 0, MenuLogoAssets.k.DAsDouble(), f1, arg0.field_44659.method_70863(), class_8030));
         }

         if ((class_2960.equals(Y) || V) && clientpreferences.O) {
            arg0.method_71048();

            for (int i1 = 0; i1 < 18; i1++) {
               PetGeometryBuilder.Type_h b$type_h = k.zAsB_Type_h(i1, arg1, arg2);
               if (!(b$type_h.alpha() < 0.001)) {
                  int j1 = (int)Math.round(b$type_h.size());
                  arg0.method_51448().pushMatrix();

                  try {
                     double PDoubleOps = (1.0 - d0) * PetGeometryBuilder.VAsDouble(arg1, arg2) * (i1 % 2 == 0 ? -1 : 1);
                     arg0.method_51448().translate((float)(b$type_h.x() + PDoubleOps), (float)b$type_h.y());
                     arg0.method_51448().rotate((float)b$type_h.rotation());
                     arg0.method_25293(
                        class_10799.field_56883, class_2960, -j1 / 2, -j1 / 2, 0.0F, 0.0F, j1, j1, 64, 64, 64, 64, Obf_fb0f88b2.Obf_fb0f88b2(-1, b$type_h.alpha() * d0)
                     );
                  } finally {
                     arg0.method_51448().popMatrix();
                  }
               }
            }
         }

         if (!S) {
            S = true;
            ClientLog.GenericVoidOps("Menu", "Lit monochrome side waves ready; {} logo slots, shaded folds, Minecraft panorama speed controls motion", 18);
         }
      }
   }

   public static void ZAsVoid() {
      O = -1;
      u = null;
      S = false;
   }

   record Type_v(Matrix3x2fc pose, int width, int height, boolean right, double time, float feather, class_8030 scissorArea, class_8030 bounds)
      implements class_11244 {
      public RenderPipeline comp_4055() {
         return class_10799.field_56879;
      }

      public class_11231 comp_4056() {
         return class_11231.method_70899();
      }

      public void method_70917(class_4588 arg1) {
         float f = (float)PetGeometryBuilder.VAsDouble(this.width, this.height);
         float f1 = this.right ? this.width : 0.0F;

         for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 96; j++) {
               double d0 = j / 96.0;
               double PDoubleOps = (j + 1.0) / 96.0;
               float f2 = (float)(d0 * this.height);
               float f3 = (float)(PDoubleOps * this.height);
               float f4 = (float)(f * PetGeometryBuilder.sAsDouble(d0, this.time, i, this.right));
               float f5 = (float)(f * PetGeometryBuilder.sAsDouble(PDoubleOps, this.time, i, this.right));
               if (this.right) {
                  f4 = this.width - f4;
                  f5 = this.width - f5;
               }

               int k = PetGeometryBuilder.hAsInt(d0, i, this.right);
               int l = PetGeometryBuilder.hAsInt(PDoubleOps, i, this.right);

               for (int i1 = 0; i1 < 4; i1++) {
                  double d2 = PetGeometryBuilder.xAsDouble(i1);
                  double d3 = PetGeometryBuilder.xAsDouble(i1 + 1);
                  this.quad(
                     arg1,
                     (float)(f1 + (f4 - f1) * d2),
                     f2,
                     (float)(f1 + (f5 - f1) * d2),
                     f3,
                     (float)(f1 + (f5 - f1) * d3),
                     f3,
                     (float)(f1 + (f4 - f1) * d3),
                     f2,
                     PetGeometryBuilder.eAsInt(d0, i, this.right, d2),
                     PetGeometryBuilder.eAsInt(PDoubleOps, i, this.right, d2),
                     PetGeometryBuilder.eAsInt(PDoubleOps, i, this.right, d3),
                     PetGeometryBuilder.eAsInt(d0, i, this.right, d3)
                  );
               }

               float f6 = this.right ? -this.feather : this.feather;
               this.quad(arg1, f4, f2, f5, f3, f5 + f6, f3, f4 + f6, f2, k, l, l & 16777215, k & 16777215);
            }
         }
      }

      private void quad(
         class_4588 arg1,
         float arg2,
         float arg3,
         float arg4,
         float arg5,
         float arg6,
         float arg7,
         float arg8,
         float arg9,
         int arg10,
         int arg11,
         int arg12,
         int arg13
      ) {
         if (this.right) {
            arg1.method_70815(this.pose, arg8, arg9).method_39415(arg13);
            arg1.method_70815(this.pose, arg6, arg7).method_39415(arg12);
            arg1.method_70815(this.pose, arg4, arg5).method_39415(arg11);
            arg1.method_70815(this.pose, arg2, arg3).method_39415(arg10);
         } else {
            arg1.method_70815(this.pose, arg2, arg3).method_39415(arg10);
            arg1.method_70815(this.pose, arg4, arg5).method_39415(arg11);
            arg1.method_70815(this.pose, arg6, arg7).method_39415(arg12);
            arg1.method_70815(this.pose, arg8, arg9).method_39415(arg13);
         }
      }

      public class_8030 comp_4069() {
         return this.scissorArea;
      }

      public class_8030 comp_4274() {
         return this.bounds;
      }
   }
}

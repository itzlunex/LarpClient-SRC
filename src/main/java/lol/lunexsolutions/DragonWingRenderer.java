package lol.lunexsolutions;

import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_625;
import net.minecraft.class_630;

public final class DragonWingRenderer {
   public static final class_2960 C = class_2960.method_60656("textures/entity/enderdragon/dragon.png");
   public static final float j = 0.15F;
   public static final float c = 2.25F;
   public static final float S = 3.4F;
   public static final float P = 4.2F;
   public static final int K = 48;
   public static final float a = 50.0F;
   public static final float Y = 64.0F;

   public static float oAsFloat(boolean arg0) {
      return arg0 ? 4.2F : 3.4F;
   }

   public static float YAsFloat(float arg0) {
      return 2.1F + 4.0F * (float)Math.sqrt(2.0) * 0.15F * arg0;
   }

   public static float MAsFloat(float arg0, float arg1, float arg2, float arg3) {
      float f = pAsFloat(arg0);
      float f1 = pAsFloat(arg1);
      float f2 = pAsFloat(arg2);
      float f3 = pAsFloat(arg3);
      float f4 = 0.12566371F * (1.0F + 0.45F * f + 1.1F * f2) * (1.0F - 0.25F * f1);
      return aAsFloat(f4, 0.09817477F, f3);
   }

   public static DragonWingRenderer.Type_n NAsMe_Type_n(float arg0, float arg1, float arg2, float arg3, float arg4) {
      float f = pAsFloat(arg1);
      float f1 = pAsFloat(arg2);
      float f2 = pAsFloat(arg3);
      float f3 = pAsFloat(arg4);
      float f4 = aAsFloat(-85.0F, -78.0F, f);
      float f5 = -12.0F - 6.0F * f - 10.0F * f1 - 4.0F * f2 * (1.0F - f);
      float f6 = -28.0F + 16.0F * f1;
      float f7 = -6.0F + 6.0F * f + 2.0F * f1;
      float f8 = (0.16F + 0.06F * f + 0.3F * f2 * (1.0F - 0.35F * f)) * (1.0F - 0.6F * f1);
      f4 = aAsFloat(f4, -85.0F, f3);
      f5 = aAsFloat(f5, -8.0F, f3);
      f6 = aAsFloat(f6, -4.0F, f3);
      f7 = aAsFloat(f7, -5.0F, f3);
      f8 = aAsFloat(f8, 0.1F, f3);
      return new DragonWingRenderer.Type_n(
         EntityDistanceCalc(f4) - (float)Math.cos(arg0) * 0.2F * f8,
         EntityDistanceCalc(f5) + (float)Math.sin(arg0 - 0.6F) * 0.24F * f8,
         EntityDistanceCalc(f6) - (float)(Math.sin(arg0) + 0.125) * 0.8F * f8,
         EntityDistanceCalc(f7) - (float)(Math.sin(arg0 + 2.0F) + 0.5) * 0.75F * 0.6F * f8
      );
   }

   public static float IAsFloat(float arg0, boolean arg1, float arg2) {
      return arg1 ? arg0 * Math.clamp(arg2 * arg2 / 100.0F, 0.0F, 1.0F) : arg0;
   }

   public static float XAsFloat(int arg0) {
      double d0 = arg0 * 0.6180339887498949 % 1.0;
      return (float)((d0 < 0.0 ? d0 + 1.0 : d0) * 2.0 * 3.141592653589793);
   }

   public static class_1921 mAsRenderLayer(int arg0) {
      return arg0 >>> 24 == 255 ? class_12249.method_75994(C) : class_12249.method_76000(C);
   }

   private static float pAsFloat(float arg0) {
      return Math.clamp(arg0, 0.0F, 1.0F);
   }

   private static float aAsFloat(float arg0, float arg1, float arg2) {
      return arg0 + (arg1 - arg0) * arg2;
   }

   private static float EntityDistanceCalc(float arg0) {
      return arg0 * 0.017453292F;
   }

   private DragonWingRenderer() {
   }

   public record Type_n(float wingX, float wingY, float wingZ, float tipZ) {
   }

   public static final class Type_q {
      private final class_630 j;
      private final class_630 R;
      private final class_630 G;
      private final class_630 o;

      public Type_q(class_630 arg1) {
         class_630 class_630 = arg1.method_32086("body");
         this.j = class_630.method_32086("left_wing");
         this.R = this.j.method_32086("left_wing_tip");
         this.G = class_630.method_32086("right_wing");
         this.o = this.G.method_32086("right_wing_tip");
      }

      public static DragonWingRenderer.Type_q XAsMe_Type_q() {
         return new DragonWingRenderer.Type_q(class_625.method_62128().method_32109());
      }

      public class_630 zAsModelPart(int arg1) {
         return arg1 > 0 ? this.j : this.G;
      }

      public void eAsVoid(DragonWingRenderer.Type_n arg1) {
         this.j.method_2851(0.0F, 0.0F, 0.0F);
         this.G.method_2851(0.0F, 0.0F, 0.0F);
         this.j.method_33425(arg1.wingX(), arg1.wingY(), arg1.wingZ());
         this.G.method_33425(arg1.wingX(), -arg1.wingY(), -arg1.wingZ());
         this.R.method_33425(0.0F, 0.0F, arg1.tipZ());
         this.o.method_33425(0.0F, 0.0F, -arg1.tipZ());
      }

      public static void TextStyleHelper(class_4587 arg0, int arg1, float arg2, boolean arg3) {
         arg0.method_46416(arg1 * 2.25F / 16.0F, DragonWingRenderer.oAsFloat(arg3) / 16.0F, DragonWingRenderer.YAsFloat(arg2) / 16.0F);
         float f = 0.15F * arg2;
         arg0.method_22905(f, f, f);
      }

      public void mAsVoid(class_4587 arg1, class_4588 arg2, float arg3, boolean arg4, int arg5, int arg6) {
         for (int i = -1; i <= 1; i += 2) {
            arg1.method_22903();

            try {
               TextStyleHelper(arg1, i, arg3, arg4);
               this.zAsModelPart(i).method_22699(arg1, arg2, arg5, class_4608.field_21444, arg6);
            } finally {
               arg1.method_22909();
            }
         }
      }
   }
}

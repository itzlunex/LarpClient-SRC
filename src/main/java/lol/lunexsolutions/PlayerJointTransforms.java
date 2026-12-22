package lol.lunexsolutions;

import lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qf250714c26c9596d.ModelPartAccessor;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_10055;
import net.minecraft.class_1306;
import net.minecraft.class_2350;
import net.minecraft.class_4587;
import net.minecraft.class_5603;
import net.minecraft.class_5605;
import net.minecraft.class_5606;
import net.minecraft.class_5607;
import net.minecraft.class_5609;
import net.minecraft.class_5610;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_7833;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;

public final class PlayerJointTransforms {
   private static final float n = 4.0F;
   private static final float v = 6.0F;
   private final class_630[] b;
   private final class_630[] M;
   private final class_630[] H;
   private final class_630[] f;
   private final boolean[] d = new boolean[8];
   private final boolean[] j = new boolean[8];
   private boolean Y;

   public PlayerJointTransforms(class_591 arg1) {
      this.b = new class_630[]{
         arg1.field_3401, arg1.field_27433, arg1.field_3392, arg1.field_3397, arg1.field_3486, arg1.field_3484, arg1.field_3479, arg1.field_3482
      };
      this.M = new class_630[4];
      this.H = new class_630[4];
      this.f = new class_630[8];

      for (int i = 0; i < 4; i++) {
         float f = i < 2 ? 4.0F : 6.0F;
         PlayerJointTransforms.Type_u playerjointtransforms$type_u = PlayerJointTransforms.Type_u.ofAsNz_Type_u(this.b[i]);
         if (playerjointtransforms$type_u != null) {
            class_630 class_630 = this.b[i + 4];
            PlayerJointTransforms.Type_u playerjointtransforms$type_u1 = class_630.method_41921().equals(class_5603.field_27701)
               ? PlayerJointTransforms.Type_u.ofAsNz_Type_u(class_630)
               : null;
            LinkedHashMap linkedhashmap = new LinkedHashMap();
            LinkedHashMap linkedhashmap1 = new LinkedHashMap();
            if (playerjointtransforms$type_u1 != null) {
               this.f[i] = new class_630(List.of(playerjointtransforms$type_u1.upper(f)), Map.of());
               this.f[i + 4] = new class_630(List.of(playerjointtransforms$type_u1.lower(f)), Map.of());
               linkedhashmap1.put("layer", this.f[i + 4]);
               this.j[i + 4] = true;
            }

            this.H[i] = new class_630(List.of(playerjointtransforms$type_u.lower(f)), linkedhashmap1);
            this.H[i].method_41918(class_5603.method_32090(0.0F, f, 0.0F));
            this.H[i].method_41923();
            linkedhashmap.put("joint", this.H[i]);
            if (this.f[i] != null) {
               linkedhashmap.put("layer", this.f[i]);
            }

            class_630 class_630x = new class_630(List.of(playerjointtransforms$type_u.upper(f)), linkedhashmap);
            class_630x.field_3665 = false;
            this.M[i] = class_630x;
            this.j[i] = true;
            ((ModelPartAccessor)(Object)this.b[i]).walkChildren().put("lunex_walk_joint", class_630x);
         }
      }
   }

   public static class_630 UAsModelPart(int arg0, boolean arg1) {
      int i = arg0 < 2 ? 1 : 0;
      int j = (arg0 & 1) == 1 ? 1 : 0;
      int k = i != 0 && arg1 ? 3 : 4;
      float f = i != 0 ? (j != 0 ? -1.0F : (arg1 ? -2.0F : -3.0F)) : -2.0F;
      float f1 = i != 0 ? -2.0F : 0.0F;
      float f2 = i != 0 ? 4.0F : 6.0F;
      int l = i != 0 ? (j != 0 ? 32 : 40) : (j != 0 ? 16 : 0);
      int i1 = j != 0 ? 48 : 16;
      int j1 = i != 0 ? (j != 0 ? 48 : 40) : (j != 0 ? 0 : 0);
      int k1 = j != 0 ? 48 : 32;
      class_5609 class_5609 = new class_5609();
      class_5610 class_5610 = class_5609.method_32111()
         .method_32117("upper", class_5606.method_32108().method_32101(l, i1).method_32097(f, f1, -2.0F, k, 6.0F, 4.0F), class_5603.field_27701);
      class_5610.method_32117(
         "layer", class_5606.method_32108().method_32101(j1, k1).method_32098(f, f1, -2.0F, k, 6.0F, 4.0F, new class_5605(0.25F)), class_5603.field_27701
      );
      class_5610 class_5610x = class_5610.method_32117(
         "joint", class_5606.method_32108().method_32101(l, i1 + 5).method_32097(f, -1.0F, -2.0F, k, 7.0F, 4.0F), class_5603.method_32090(0.0F, f2, 0.0F)
      );
      class_5610x.method_32117(
         "layer",
         class_5606.method_32108().method_32101(j1, k1 + 5).method_32098(f, -1.0F, -2.0F, k, 7.0F, 4.0F, new class_5605(0.25F)),
         class_5603.field_27701
      );
      return class_5607.method_32110(class_5609, 64, 64).method_32109().method_32086("upper");
   }

   public static class_628 UAsModelPart_Cuboid(List<class_628> arg0) {
      PlayerJointTransforms.Type_u playerjointtransforms$type_u = PlayerJointTransforms.Type_u.ofAsNz_Type_u(arg0);
      return playerjointtransforms$type_u == null ? null : playerjointtransforms$type_u.whole();
   }

   public void TextStyleHelper() {
      if (this.Y) {
         for (int i = 0; i < 8; i++) {
            if (this.j[i]) {
               this.b[i].field_38456 = this.d[i];
            }
         }
      }

      for (class_630 class_630 : this.M) {
         if (class_630 != null) {
            class_630.field_3665 = false;
         }
      }

      this.Y = false;
   }

   public void dAsVoid(class_1306 arg1, class_4587 arg2) {
      class_630 class_630 = this.H[arg1 == class_1306.field_6183 ? 0 : 1];
      if (this.Y && class_630 != null) {
         arg2.method_22904(0.0, 0.25, 0.0);
         arg2.method_22907(class_7833.field_40714.rotation(class_630.field_3654));
         arg2.method_22904(0.0, -0.25, 0.0);
      }
   }

   public void fAsVoid(float[] arg1, class_10055 arg2) {
      if (arg1 != null) {
         for (int i = 0; i < 8; i++) {
            if (this.j[i]) {
               this.d[i] = this.b[i].field_38456;
               this.b[i].field_38456 = true;
            }
         }

         for (int j = 0; j < 4; j++) {
            if (this.M[j] != null) {
               this.M[j].field_3665 = true;
               this.H[j].field_3654 = arg1[j];
               if (this.f[j] != null) {
                  this.f[j].field_3665 = this.f[j + 4].field_3665 = this.b[j + 4].field_3665;
               }
            }
         }

         this.Y = true;
      }
   }

   private record Type_u(
      int u, int v, float x, float y, float z, float w, float h, float d, float growX, float growY, float growZ, boolean mirror, float texW, float texH
   ) {
      static PlayerJointTransforms.Type_u ofAsNz_Type_u(class_630 arg0) {
         return ofAsNz_Type_u(((ModelPartAccessor)(Object)arg0).walkCubes());
      }

      static PlayerJointTransforms.Type_u ofAsNz_Type_u(List<class_628> arg0) {
         if (arg0.size() != 1) {
            return null;
         } else {
            class_628 class_628 = arg0.getFirst();
            float f = class_628.field_3648 - class_628.field_3645;
            float f1 = class_628.field_3647 - class_628.field_3644;
            float f2 = class_628.field_3646 - class_628.field_3643;
            if (!(f <= 0.0F) && !(f1 <= 0.0F) && !(f2 <= 0.0F)) {
               float f3 = 3.4028235E38F;
               float f4 = -3.4028235E38F;
               float f5 = 3.4028235E38F;
               float f6 = -3.4028235E38F;
               float f7 = 3.4028235E38F;
               float f8 = -3.4028235E38F;
               float f9 = 3.4028235E38F;
               float f10 = 3.4028235E38F;

               for (class_593 class_593 : class_628.field_3649) {
                  for (class_618 class_618 : class_593.comp_3184()) {
                     f3 = Math.min(f3, class_618.comp_4804());
                     f4 = Math.max(f4, class_618.comp_4804());
                     f5 = Math.min(f5, class_618.comp_4805());
                     f6 = Math.max(f6, class_618.comp_4805());
                     f7 = Math.min(f7, class_618.comp_4806());
                     f8 = Math.max(f8, class_618.comp_4806());
                     f9 = Math.min(f9, class_618.comp_3187());
                     f10 = Math.min(f10, class_618.comp_3188());
                  }
               }

               float f15 = 0.0F;
               float f16 = 0.0F;
               Boolean obool = null;

               for (class_593 class_593 : class_628.field_3649) {
                  class_618[] aclass_618 = class_593.comp_3184();
                  float f11 = 3.4028235E38F;
                  float f12 = -3.4028235E38F;
                  float f13 = 3.4028235E38F;
                  float f14 = -3.4028235E38F;
                  byte AuraEffectDispatcher = 1;
                  byte b1 = 1;

                  for (class_618 class_618 : aclass_618) {
                     f11 = Math.min(f11, class_618.comp_3187());
                     f12 = Math.max(f12, class_618.comp_3187());
                     f13 = Math.min(f13, class_618.comp_3188());
                     f14 = Math.max(f14, class_618.comp_3188());
                     AuraEffectDispatcher = (byte)(AuraEffectDispatcher & (Math.abs(class_618.comp_4805() - f5) < 1.0E-4 ? 1 : 0));
                     b1 = (byte)(b1 & (Math.abs(class_618.comp_4804() - aclass_618[0].comp_4804()) < 1.0E-4 ? 1 : 0));
                  }

                  if (AuraEffectDispatcher != 0 && f12 > f11 && f14 > f13) {
                     f15 = f / (f12 - f11);
                     f16 = f2 / (f14 - f13);
                  }

                  if (b1 != 0 && Math.abs(f11 - f9) < 1.0E-5) {
                     obool = Math.abs(aclass_618[0].comp_4804() - f4) < 1.0E-4;
                  }
               }

               return !(f15 <= 0.0F) && !(f16 <= 0.0F) && obool != null
                  ? new PlayerJointTransforms.Type_u(
                     Math.round(f9 * f15),
                     Math.round(f10 * f16),
                     class_628.field_3645,
                     class_628.field_3644,
                     class_628.field_3643,
                     f,
                     f1,
                     f2,
                     (f4 - f3 - f) / 2.0F,
                     (f6 - f5 - f1) / 2.0F,
                     (f8 - f7 - f2) / 2.0F,
                     obool,
                     Math.round(f15),
                     Math.round(f16)
                  )
                  : null;
            } else {
               return null;
            }
         }
      }

      class_628 whole() {
         return this.cube(this.y, this.h, 0);
      }

      class_628 upper(float arg1) {
         return this.cube(this.y, arg1 - this.y, 0);
      }

      class_628 lower(float arg1) {
         float f = arg1 - 1.0F;
         return this.cube(f - arg1, this.y + this.h - f, Math.round(f - this.y));
      }

      private class_628 cube(float arg1, float arg2, int arg3) {
         return new class_628(
            this.u,
            this.v + arg3,
            this.x,
            arg1,
            this.z,
            this.w,
            arg2,
            this.d,
            this.growX,
            this.growY,
            this.growZ,
            this.mirror,
            this.texW,
            this.texH,
            EnumSet.allOf(class_2350.class)
         );
      }
   }
}

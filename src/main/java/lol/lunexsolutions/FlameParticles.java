package lol.lunexsolutions;

import lol.lunexsolutions.module.FlameHands;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Random;
import java.util.random.RandomGenerator;
import net.minecraft.class_10799;
import net.minecraft.class_11659;
import net.minecraft.class_12247;
import net.minecraft.class_1306;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class FlameParticles {
   public static final int e = 768;
   private static final class_2960 f = class_2960.method_60655("lunexsolutions", "textures/particles/flame.png");
   private static final class_2960 P = class_2960.method_60655("lunexsolutions", "textures/particles/flame_glow.png");
   private static final FlameParticles.Type_k[] t = new FlameParticles.Type_k[]{
      new FlameParticles.Type_k(new Random()), new FlameParticles.Type_k(new Random())
   };
   private static Object F;
   private static Object s;
   private static int h = -1;
   private static boolean v;
   private static class_243 w;

   public static void UAsVoid() {
      for (FlameParticles.Type_k flameparticles$type_k : t) {
         flameparticles$type_k.QAsVoid();
      }

      s = null;
      F = null;
      w = null;
      v = false;
   }

   public static void bAsVoid() {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (F != class_310.field_1687 || s != class_310.field_1724 || h != BloomQuality.J) {
         UAsVoid();
         F = class_310.field_1687;
         s = class_310.field_1724;
         h = BloomQuality.J;
      }

      if (class_310.field_1724 != null) {
         class_243 class_243 = class_310.field_1724.method_73189();
         if (w != null && StartupPresentation.method_1025(class_243) > 64.0) {
            for (FlameParticles.Type_k flameparticles$type_k : t) {
               flameparticles$type_k.QAsVoid();
            }

            ClientLog.XVoidOps("FlameHands", "Cleared histories after player relocation");
         }

         w = class_243;
      }

      if (class_310.field_1724 == null || class_310.field_1687 == null || !class_310.field_1690.method_31044().method_31034()) {
         for (FlameParticles.Type_k flameparticles$type_k1 : t) {
            flameparticles$type_k1.QAsVoid();
         }
      }
   }

   public static void PAsVoid(class_1306 arg0, class_4587 arg1, class_11659 arg2, boolean arg3) {
      FlameHands flamehands = FlameHands.pAsFlameHands();
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (flamehands != null
         && flamehands.isRuntimeActive()
         && class_310.field_1724 != null
         && class_310.field_1687 != null
         && class_310.field_1690.method_31044().method_31034()) {
         bAsVoid();
         FlameParticles.Type_k flameparticles$type_k = t[arg0 == class_1306.field_6183 ? 0 : 1];
         if (!flamehands.hAsBoolean(arg0 == class_310.field_1724.method_6068(), arg3)) {
            flameparticles$type_k.QAsVoid();
         } else if (!v) {
            try {
               FlameParticles.Type_t.uAsVoid();
               class_4184 class_4184 = class_310.field_1773.method_19418();
               class_243 class_243 = class_310.field_1724.method_18798();
               Vector3f vector3f = new Vector3f((float)class_243.field_1352, (float)class_243.field_1351, (float)class_243.field_1350)
                  .rotate(new Quaternionf(class_4184.method_23767()).conjugate());
               FlameParticles.Type_z flameparticles$type_z = flamehands.nAsLh_Type_z();
               flameparticles$type_k.TextStyleHelper(
                  JDoubleOps.RDoubleOps(), class_4184.method_19330(), class_4184.method_19329(), vector3f.x, vector3f.y, vector3f.z, arg3, flameparticles$type_z
               );
               double[] adouble = flameparticles$type_k.RAsDoubleArray2(arg1.method_23760().method_23761(), flameparticles$type_z);
               if (adouble.length == 0) {
                  return;
               }

               arg2.method_73529(2)
                  .method_73483(
                     new class_4587(), FlameParticles.Type_t.qAsRenderLayer(flamehands.t.pAsBoolean("Glow")), (var1x, var2x) -> nAsVoid(adouble, var1x, var2x)
                  );
               Obf_258fd3b6.Obf_5819aee9("Flame hand particles", adouble.length / 6);
            } catch (RuntimeException runtimeexception) {
               for (FlameParticles.Type_k flameparticles$type_k1 : t) {
                  flameparticles$type_k1.QAsVoid();
               }

               v = true;
               ClientLog.lAsVoid("FlameHands", "Hand particle submission failed; suspended until disable or resource reload", runtimeexception);
            }
         }
      }
   }

   private static void nAsVoid(double[] arg0, class_4665 arg1, class_4588 arg2) {
      for (int i = 0; i < arg0.length; i += 6) {
         float f = (float)arg0[i];
         float f1 = (float)arg0[i + 1];
         float f2 = (float)arg0[i + 2];
         float f3 = (float)arg0[i + 3] * 0.5F;
         float f4 = (float)arg0[i + 4];
         float f5 = (float)Math.cos(f4) * f3;
         float f6 = (float)Math.sin(f4) * f3;
         int j = (int)((long)arg0[i + 5]);
         DAsVoid(arg2, arg1, f - f5 - f6, f1 + f5 - f6, f2, j, 0.0F, 1.0F);
         DAsVoid(arg2, arg1, f + f5 - f6, f1 + f5 + f6, f2, j, 1.0F, 1.0F);
         DAsVoid(arg2, arg1, f + f5 + f6, f1 - f5 + f6, f2, j, 1.0F, 0.0F);
         DAsVoid(arg2, arg1, f - f5 + f6, f1 - f5 - f6, f2, j, 0.0F, 0.0F);
      }
   }

   private static void DAsVoid(class_4588 arg0, class_4665 arg1, float arg2, float arg3, float arg4, int arg5, float arg6, float arg7) {
      arg0.method_56824(arg1, arg2, arg3, arg4).method_39415(arg5).method_22913(arg6, arg7);
   }

   public static float LAsFloat(float arg0) {
      float f = arg0 % 360.0F;
      return f >= 180.0F ? f - 360.0F : (f < -180.0F ? f + 360.0F : f);
   }

   public static int EAsInt(double arg0, FlameParticles.Type_z arg2) {
      String sx = arg2.colorMode;

      return switch (sx) {
         case "Gradient" -> AAsInt(arg2.primary, arg2.secondary, (float)(Math.sin(arg0 * 3.0) * 0.5 + 0.5));
         case "Rainbow" -> Color.HSBtoRGB((float)(arg0 % 4.0 / 4.0), 1.0F, 1.0F);
         default -> arg2.primary;
      };
   }

   public static int AAsInt(int arg0, int arg1, float arg2) {
      float f = Math.clamp(arg2, 0.0F, 1.0F);
      int i = 0;

      for (int j = 0; j <= 24; j += 8) {
         i |= Math.round((arg0 >>> j & 0xFF) * (1.0F - f) + (arg1 >>> j & 0xFF) * f) << j;
      }

      return i;
   }

   private FlameParticles() {
   }

   public static final class Type_k {
      private final RandomGenerator v;
      private final ArrayList<FlameParticles.Type_n> u = new ArrayList<>();
      private double Q = 0.0 / 0.0;
      private double T;
      private float f;
      private float L;

      public Type_k(RandomGenerator arg1) {
         this.v = arg1;
      }

      public int fAsInt() {
         return this.u.size();
      }

      public void QAsVoid() {
         this.u.clear();
         this.Q = 0.0 / 0.0;
         this.T = 0.0;
      }

      public void TextStyleHelper(double arg1, float arg3, float arg4, float arg5, float arg6, float arg7, boolean arg8, FlameParticles.Type_z arg9) {
         if (!Double.isFinite(arg1)) {
            this.QAsVoid();
         } else if (Double.isFinite(this.Q) && !(arg1 < this.Q) && !(arg1 - this.Q > 0.25)) {
            float f = (float)Math.clamp(arg1 - this.Q, 0.0, 0.05);
            if (!(f <= 0.0F)) {
               this.Q = arg1;
               float f1 = FlameParticles.LAsFloat(arg3 - this.f);
               float f2 = arg4 - this.L;
               this.f = arg3;
               this.L = arg4;
               float f3 = arg9.inertia;
               float f4 = -f1 * f3 * 0.008F - arg5 * f3 * 0.15F;
               float f5 = f2 * f3 * 0.008F - arg6 * f3 * 0.15F + arg9.buoyancy * 0.012F;
               float f6 = -arg7 * f3 * 0.15F;
               float f7 = f * 60.0F;
               float f8 = (float)Math.pow(0.86, f7);
               float f9 = arg9.turbulence * 0.008F;

               for (int i = 0; i < this.u.size(); i++) {
                  FlameParticles.Type_n flameparticles$type_n = this.u.get(i);
                  if (arg1 - flameparticles$type_n.i >= flameparticles$type_n.h) {
                     this.u.remove(i--);
                  } else {
                     flameparticles$type_n.O = flameparticles$type_n.O + flameparticles$type_n.v * f7;
                     flameparticles$type_n.c = flameparticles$type_n.c + flameparticles$type_n.r * f7;
                     flameparticles$type_n.T = flameparticles$type_n.T + flameparticles$type_n.f * f7;
                     flameparticles$type_n.v = (flameparticles$type_n.v + (f4 + this.FAsFloat(-f9, f9)) * f7) * f8;
                     flameparticles$type_n.r = (flameparticles$type_n.r + (f5 + this.FAsFloat(-f9, f9) * 0.5F) * f7) * f8;
                     flameparticles$type_n.f = (flameparticles$type_n.f + (f6 + this.FAsFloat(-f9, f9)) * f7) * f8;
                     flameparticles$type_n.d = flameparticles$type_n.d + flameparticles$type_n.t * f;
                  }
               }

               this.T += f;
               double d0 = 1.0 / arg9.density;

               while (this.T + 1.0E-8 >= d0) {
                  this.T = Math.max(0.0, this.T - d0);
                  float f10 = this.v.nextFloat();
                  float f11 = arg8 ? 0.45F : 0.15F;
                  float f12 = arg8 ? 0.06F : 0.04F;
                  FlameParticles.Type_n flameparticles$type_n1 = new FlameParticles.Type_n();
                  flameparticles$type_n1.O = this.FAsFloat(-f12, f12);
                  flameparticles$type_n1.c = f10 * f11 + this.FAsFloat(-0.015F, 0.015F);
                  flameparticles$type_n1.T = -f10 * f11 * 0.35F + this.FAsFloat(-0.015F, 0.015F);
                  flameparticles$type_n1.v = this.FAsFloat(-0.001F, 0.001F);
                  flameparticles$type_n1.r = this.FAsFloat(0.003F, 0.008F);
                  flameparticles$type_n1.f = this.FAsFloat(-0.001F, 0.001F);
                  flameparticles$type_n1.D = arg9.size * this.FAsFloat(0.7F, 1.3F) * (1.0F - f10 * 0.4F);
                  flameparticles$type_n1.h = Math.max(0.1F, arg9.lifetime * this.FAsFloat(0.8F, 1.2F));
                  flameparticles$type_n1.i = arg1;
                  flameparticles$type_n1.V = FlameParticles.EAsInt(arg1, arg9);
                  flameparticles$type_n1.d = this.FAsFloat(0.0F, 360.0F);
                  flameparticles$type_n1.t = this.FAsFloat(-90.0F, 90.0F);
                  if (this.u.size() >= 768) {
                     this.u.removeFirst();
                  }

                  this.u.add(flameparticles$type_n1);
               }
            }
         } else {
            this.QAsVoid();
            this.Q = arg1;
            this.f = arg3;
            this.L = arg4;
         }
      }

      private float FAsFloat(float arg1, float arg2) {
         return arg1 + (arg2 - arg1) * this.v.nextFloat();
      }

      public double[] RAsDoubleArray2(Matrix4f arg1, FlameParticles.Type_z arg2) {
         double[] adouble = new double[this.u.size() * 6];
         int i = 0;

         for (FlameParticles.Type_n flameparticles$type_n : this.u) {
            Vector3f vector3f = new Vector3f(flameparticles$type_n.O, flameparticles$type_n.c, flameparticles$type_n.T);
            arg1.transformPosition(vector3f);
            float f = (float)Math.clamp((this.Q - flameparticles$type_n.i) / flameparticles$type_n.h, 0.0, 1.0);
            int j = arg2.colorMode.equals("Gradient") ? FlameParticles.AAsInt(flameparticles$type_n.V, arg2.secondary, f) : flameparticles$type_n.V;
            int k = Math.round((j >>> 24) * (1.0F - f));
            adouble[i++] = vector3f.x;
            adouble[i++] = vector3f.y;
            adouble[i++] = vector3f.z;
            adouble[i++] = flameparticles$type_n.D;
            adouble[i++] = (float)Math.toRadians(flameparticles$type_n.d);
            adouble[i++] = j & 16777215 | k << 24;
         }

         return adouble;
      }
   }

   private static final class Type_n {
      float O;
      float c;
      float T;
      float v;
      float r;
      float f;
      float D;
      float h;
      float d;
      float t;
      double i;
      int V;
   }

   private static final class Type_t {
      private static final RenderPipeline h = RenderPipeline.builder(new Snippet[]{class_10799.field_56864})
         .withLocation(class_2960.method_60655("lunexsolutions", "flame_hands"))
         .withFragmentShader(class_2960.method_60655("lunexsolutions", "particle/sprite"))
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withCull(false)
         .build();
      private static int k = -1;
      private static final class_1921 H = GAsRenderLayer("bloom", FlameParticles.f);
      private static final class_1921 y = GAsRenderLayer("glow", FlameParticles.P);

      private static class_1921 GAsRenderLayer(String arg0, class_2960 arg1) {
         return class_1921.method_75940("lunex_flame_hand_" + arg0, class_12247.method_75927(h).method_75934("Sampler0", arg1).method_75938());
      }

      private static class_1921 qAsRenderLayer(boolean arg0) {
         return arg0 ? y : H;
      }

      private static void uAsVoid() {
         if (k != BloomQuality.J) {
            WorldLabelLayout.DAsVoid(h);
            k = BloomQuality.J;
            ClientLog.XVoidOps("FlameHands", "Reference additive sprite material validated for resource generation {}", k);
         }
      }
   }

   public record Type_z(
      float size, float density, float lifetime, float buoyancy, float turbulence, float inertia, int primary, int secondary, String colorMode
   ) {
   }
}

package lol.lunexsolutions;

import lol.lunexsolutions.module.Aura;
import lol.lunexsolutions.module.RotationAngles;
import lol.lunexsolutions.module.ModuleZoom;
import java.util.SplittableRandom;
import net.minecraft.class_10185;
import net.minecraft.class_2350;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_3532;

public final class PetMatrixStack {
   static final double r = 0.546;
   static final double J = 0.4;
   static final double j = 1.5;
   private static final float k = 6.0F;
   private static final int O = -2147483648;
   private final lol.lunexsolutions.module.ModuleArmorHud w = new lol.lunexsolutions.module.ModuleArmorHud(lol.lunexsolutions.module.ModuleArmorHud.A);
   private final z I = new z();
   private final SplittableRandom T = new SplittableRandom();
   private float K;
   private float a;
   private float n;
   private boolean F;
   private boolean z;
   private int t = -1;
   private int C = -2147483648;

   public PetMatrixStack() {
      this.eAsVoid();
   }

   public void eAsVoid() {
      this.K = this.a = 0.0F;
      this.F = this.z = false;
      this.t = -1;
      this.C = -2147483648;
      this.n = this.HAsFloat();
      this.w.VAsVoid();
      this.I.vAsVoid();
   }

   public float[] eAsFloatArray(float arg1, float arg2, float arg3, float arg4, boolean arg5) {
      float f = class_3532.method_15393(arg3 - arg1);
      float f1 = class_3532.method_15363(arg4, -90.0F, 90.0F) - arg2;
      float f2 = (float)Math.hypot(f, f1);
      if (!arg5 || !(f2 <= this.n) && (!this.F || !(f2 <= 3.5F))) {
         this.F = false;
         int i = f2 < 6.0F ? 1 : 0;
         this.w.qAsVoid();
         float f3 = this.w.AAsFloat(f2, i != 0);
         this.K = bAsFloat(
            f,
            this.K,
            12.0F * this.w.pAsFloat(lol.lunexsolutions.module.ModuleArmorHud.Type_b.YAW, i != 0) * f3,
            3.0F,
            this.w.OAsFloat(lol.lunexsolutions.module.ModuleArmorHud.Type_b.YAW) * 0.08F
         );
         this.a = bAsFloat(
            f1,
            this.a,
            9.0F * this.w.pAsFloat(lol.lunexsolutions.module.ModuleArmorHud.Type_b.PITCH, i != 0) * f3,
            2.25F,
            this.w.OAsFloat(lol.lunexsolutions.module.ModuleArmorHud.Type_b.PITCH) * 0.06F
         );
         this.a = eAsFloat(this.a + this.w.dAsFloat(this.K), f1);
         RotationAngles rotationangles = this.I.MAsL6(new RotationAngles(arg1, arg2), new RotationAngles(arg1 + this.K, arg2 + this.a));
         return new float[]{rotationangles.n, rotationangles.m};
      } else {
         if (!this.F) {
            this.n = this.HAsFloat();
         }

         this.F = true;
         this.K = this.a = 0.0F;
         return new float[]{arg1, arg2};
      }
   }

   private static float bAsFloat(float arg0, float arg1, float arg2, float arg3, float arg4) {
      float f = class_3532.method_15363(arg0 * 0.32F * (1.0F + arg4), -arg2, arg2);
      return eAsFloat(arg1 + class_3532.method_15363(f - arg1, -arg3, arg3), arg0);
   }

   private static float eAsFloat(float arg0, float arg1) {
      return Math.signum(arg0) != Math.signum(arg1) ? 0.0F : Math.copySign(Math.min(Math.abs(arg0), Math.abs(arg1)), arg1);
   }

   private float HAsFloat() {
      return 0.8F + (float)this.T.nextDouble() * 1.2F;
   }

   public boolean fAsBoolean(double arg1, double arg3, boolean arg5) {
      if (arg5 && !(arg1 <= 0.0)) {
         if (this.z) {
            if (arg1 <= jAsDouble(arg3) + 0.04) {
               this.z = false;
            }
         } else if (arg1 > 0.4) {
            if (this.t < 0) {
               this.t = this.T.nextInt(1, 5);
            } else if (--this.t <= 0) {
               this.z = true;
               this.t = -1;
            }
         } else {
            this.t = -1;
         }

         return this.z;
      } else {
         this.z = false;
         this.t = -1;
         return false;
      }
   }

   public boolean UAsBoolean() {
      return this.z;
   }

   public static double jAsDouble(double arg0) {
      return Math.max(0.0, arg0) * 0.546 / 0.45399999999999996;
   }

   public class_10185 jAsPlayerInput(float arg1, class_243 arg2) {
      double d0 = Math.toDegrees(Math.atan2(arg2.field_1350, arg2.field_1352)) - 90.0;
      double PDoubleOps = class_3532.method_15338(d0 - arg1);
      int i = (int)Math.round(PDoubleOps / 45.0);
      if (i == -4) {
         i = 4;
      }

      if (this.C != -2147483648 && Math.abs(class_3532.method_15338(PDoubleOps - this.C * 45.0)) < 28.5) {
         i = this.C;
      }

      this.C = i;
      float[] afloat = Aura.sAsFloatArray(arg1 + i * 45.0, arg1);
      return new class_10185(afloat[0] > 0.0F, afloat[0] < 0.0F, afloat[1] > 0.0F, afloat[1] < 0.0F, false, false, false);
   }

   public static class_241 sAsVec2f(class_10185 arg0) {
      float f = arg0.comp_3159() == arg0.comp_3160() ? 0.0F : (arg0.comp_3159() ? 1.0F : -1.0F);
      float f1 = arg0.comp_3161() == arg0.comp_3162() ? 0.0F : (arg0.comp_3161() ? 1.0F : -1.0F);
      return new class_241(f1, f).method_35581();
   }

   public static double vAsDouble(class_243 arg0, class_243 arg1, class_2350 arg2) {
      return (arg1.field_1352 - arg0.field_1352) * arg2.method_10148() + (arg1.field_1350 - arg0.field_1350) * arg2.method_10165();
   }

   public static double VAsDouble(class_243 arg0, class_243 arg1, class_2350 arg2) {
      class_2350 class_2350 = arg2.method_10170();
      return (arg1.field_1352 - arg0.field_1352) * class_2350.method_10148() + (arg1.field_1350 - arg0.field_1350) * class_2350.method_10165();
   }

   public static class_243 WAsVec3d(class_243 arg0, class_243 arg1, class_2350 arg2) {
      class_2350 class_2350 = arg2.method_10170();
      double d0 = VAsDouble(arg0, arg1, arg2);
      return new class_243(arg2.method_10148() * 1.5 + class_2350.method_10148() * d0, 0.0, arg2.method_10165() * 1.5 + class_2350.method_10165() * d0);
   }
}

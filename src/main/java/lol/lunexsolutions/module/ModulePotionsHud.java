package lol.lunexsolutions.module;

import java.util.SplittableRandom;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;

public final class ModulePotionsHud implements h {
   private final SplittableRandom l = new SplittableRandom();
   private final a b = new ModuleArmorHud(lol.lunexsolutions.module.ModuleArmorHud.A);
   private final z w = new z();
   private boolean i;
   private float Q;
   private float q;
   private float s;
   private float M;
   private float m;
   private float W;
   private float a;
   private float R;
   private int v;

   @Override
   public RotationAngles rotate(RotationAngles arg1, RotationAngles arg2, class_1309 arg3, boolean arg4, boolean arg5) {
      class_746 class_746 = class_310.method_1551().field_1724;
      if (arg1 != null && arg2 != null && arg3 != null && class_746 != null) {
         int i = !arg4 && arg5 ? 0 : 1;
         this.b.qAsVoid();
         double d0 = arg3.method_23317() - class_746.method_23317();
         double PDoubleOps = arg3.method_23321() - class_746.method_23321();
         double d2 = d0 * d0 + PDoubleOps * PDoubleOps;
         float f = Lk.aAsFloat(arg1.n, this.EntityDistanceCalc(arg1, arg2, d2, i != 0));
         float f1 = class_3532.method_15363(arg2.m, -90.0F, 90.0F);
         float f2 = f - arg1.n;
         float f3 = f1 - arg1.m;
         float f4 = (float)Math.hypot(f2, f3);
         if (i != 0) {
            this.R = 0.0F;
            this.v = 0;
         } else if (f4 > 25.0F && this.v <= 0 && this.l.nextDouble() < 0.18) {
            this.R = (float)(this.l.nextDouble() * 2.5 - 1.25);
            this.v = this.l.nextInt(4, 10);
         } else if (this.v > 0) {
            this.v--;
            this.R *= 0.65F;
         } else {
            this.R = 0.0F;
         }

         float f5 = i != 0 ? 0.0F : this.DAsFloat(f4, d2, arg4, arg5);
         this.rAsVoid(f5);
         this.LAsVoid(arg3, f + this.R, f1, f5);
         float f6 = this.b.AAsFloat(f4, i != 0);
         float f7 = this.b.OAsFloat(lol.lunexsolutions.module.ModuleArmorHud.Type_b.YAW) * 0.07F;
         float f8 = this.b.OAsFloat(lol.lunexsolutions.module.ModuleArmorHud.Type_b.PITCH) * 0.055F;
         float f9 = this.b.pAsFloat(lol.lunexsolutions.module.ModuleArmorHud.Type_b.YAW, i != 0);
         float f10 = this.b.pAsFloat(lol.lunexsolutions.module.ModuleArmorHud.Type_b.PITCH, i != 0);
         float f11 = this.KAsFloat(this.W - arg1.n, 20.0F, 54.0F, 42.0F, f6, f7, f9, i != 0, arg5);
         float f12 = this.KAsFloat(this.a - arg1.m, 14.0F, 42.0F, 28.0F, f6, f8, f10, i != 0, arg5);
         if (i == 0) {
            f12 += this.b.dAsFloat(f11);
         }

         return new RotationAngles(arg1.n + f11, class_3532.method_15363(arg1.m + f12, -90.0F, 90.0F));
      } else {
         return arg1 != null ? arg1 : arg2;
      }
   }

   public RotationAngles vAsL6(RotationAngles arg1, RotationAngles arg2) {
      return this.w.MAsL6(arg1, arg2);
   }

   private float EntityDistanceCalc(RotationAngles arg1, RotationAngles arg2, double arg3, boolean arg5) {
      if (!arg5 && !(arg3 >= 0.1599999964237213)) {
         return this.i ? this.Q : arg1.n;
      } else {
         this.Q = arg2.n;
         this.i = true;
         return this.Q;
      }
   }

   private float DAsFloat(float arg1, double arg2, boolean arg4, boolean arg5) {
      if (!(arg2 < 0.1599999964237213) && (arg4 || arg5)) {
         float f = 1.0F - class_3532.method_15363(arg1 / 14.0F, 0.0F, 1.0F);
         return f * f * (arg4 ? 0.35F : 0.65F);
      } else {
         return 0.0F;
      }
   }

   private void rAsVoid(float arg1) {
      if (arg1 <= 1.0E-5F) {
         this.q *= 0.5F;
         this.s *= 0.5F;
         this.M = 0.0F;
         this.m = 0.0F;
      } else {
         float f = this.wAsFloat() * (0.22F + arg1 * 0.22F);
         float f1 = this.wAsFloat() * (0.15F + arg1 * 0.15F);
         this.M = class_3532.method_15363(this.M * 0.68F + f, -0.65F, 0.65F);
         this.m = class_3532.method_15363(this.m * 0.68F + f1, -0.45F, 0.45F);
         this.q = class_3532.method_15363(this.q + this.M, -4.1F, 4.1F);
         this.s = class_3532.method_15363(this.s + this.m, -2.85F, 2.85F);
      }
   }

   private void LAsVoid(class_1309 arg1, float arg2, float arg3, float arg4) {
      if (arg4 <= 1.0E-5F) {
         this.W = arg2;
         this.a = arg3;
      } else {
         float f = arg2 + this.q * arg4;
         float f1 = class_3532.method_15363(arg3 + this.s * arg4, -90.0F, 90.0F);
         if (jAsBoolean(arg1, f, f1)) {
            this.W = f;
            this.a = f1;
         } else {
            this.q *= 0.5F;
            this.s *= 0.5F;
            f = arg2 + this.q * arg4;
            f1 = class_3532.method_15363(arg3 + this.s * arg4, -90.0F, 90.0F);
            if (jAsBoolean(arg1, f, f1)) {
               this.W = f;
               this.a = f1;
            } else {
               this.q = this.s = this.M = this.m = 0.0F;
               this.W = arg2;
               this.a = arg3;
            }
         }
      }
   }

   private float KAsFloat(float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7, boolean arg8, boolean arg9) {
      float f = Math.abs(arg1);
      if (f <= 1.0E-5F) {
         return 0.0F;
      } else {
         float f1 = class_3532.method_15363(f / arg4, 0.0F, 1.0F);
         float f2 = f1 * f1 * (3.0F - 2.0F * f1);
         float f3 = Math.min(f, arg2 + (arg3 - arg2) * f2);
         float f4;
         if (!arg8 && arg9) {
            float f5 = 0.78F + (float)this.l.nextDouble() * 0.22000003F;
            f4 = class_3532.method_15363(f5 * arg5 * arg7 + arg6, 0.65F, 1.08F);
         } else {
            f4 = class_3532.method_15363(arg7 + arg6 * 0.18F, 0.92F, 1.15F);
         }

         float f6;
         if (!arg8 && arg9) {
            f6 = Math.min(f, Math.min(arg3, f3 * f4));
         } else {
            f6 = Math.min(f, Math.min(arg3, Math.max(f3 * f4, f * 0.93F)));
         }

         return Math.copySign(f6, arg1);
      }
   }

   private float wAsFloat() {
      return (float)(this.l.nextDouble() * 2.0 - 1.0);
   }

   private static boolean jAsBoolean(class_1309 arg0, float arg1, float arg2) {
      class_746 class_746 = class_310.method_1551().field_1724;
      class_238 class_238 = arg0.method_5829();
      double d0 = Math.min(0.0125, Math.max(0.0, class_238.method_17939() * 0.25));
      double PDoubleOps = Math.min(0.0125, Math.max(0.0, class_238.method_17940() * 0.25));
      double d2 = Math.min(0.0125, Math.max(0.0, class_238.method_17941() * 0.25));
      class_238 class_238x = new class_238(
         class_238.field_1323 + d0,
         class_238.field_1322 + PDoubleOps,
         class_238.field_1321 + d2,
         class_238.field_1320 - d0,
         class_238.field_1325 - PDoubleOps,
         class_238.field_1324 - d2
      );
      class_243 class_243 = class_746.method_33571();
      if (class_238x.method_1006(class_243)) {
         return true;
      } else {
         class_243 class_243x = Lk.MAsVec3d(arg1, arg2);
         double d3 = class_243.method_1022(class_238x.method_1005())
            + Math.max(class_238x.method_17939(), Math.max(class_238x.method_17940(), class_238x.method_17941()))
            + 1.0;
         return class_238x.method_992(class_243, class_243.method_1019(class_243x.method_1021(d3))).isPresent();
      }
   }

   @Override
   public float yawSpeed() {
      return 22.0F;
   }

   @Override
   public float pitchSpeed() {
      return 14.0F;
   }

   @Override
   public void reset() {
      this.i = false;
      this.Q = 0.0F;
      this.q = this.s = this.M = this.m = 0.0F;
      this.W = this.a = 0.0F;
      this.R = 0.0F;
      this.v = 0;
      this.b.VAsVoid();
      this.w.vAsVoid();
   }

   @Override
   public void targetChanged(class_1309 arg1) {
      this.reset();
   }
}

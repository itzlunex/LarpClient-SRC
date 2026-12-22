package lol.lunexsolutions.module;

import java.util.SplittableRandom;
import net.minecraft.class_3532;

public final class ModuleArmorHud {
   public static final ModuleArmorHud.Type_l A = new ModuleArmorHud.Type_l(
      5, 0.68F, 1.1F, 2, 5, 0.09F, 0.56F, 0.04F, 18.0F, 0.34, 0.78F, 0.12F, 0.48F, 0.19F, 0.23F, 0.1, 0.07F, 0.042F, 0.32F, 0.062F
   );
   public static final ModuleArmorHud.Type_l m = new ModuleArmorHud.Type_l(
      9, 0.74F, 1.14F, 1, 4, 0.125F, 0.66F, 0.048F, 24.0F, 0.28, 0.72F, 0.15F, 0.54F, 0.24F, 0.27F, 0.28, 0.055F, 0.055F, 0.35F, 0.078F
   );
   private final SplittableRandom E = new SplittableRandom();
   private final ModuleArmorHud.Type_l P;
   private final ModuleArmorHud.Type_e C;
   private final ModuleArmorHud.Type_e c;
   private float b;
   private boolean j;
   private float k;
   private float g;

   public ModuleArmorHud(ModuleArmorHud.Type_l arg1) {
      this.P = arg1;
      this.C = new ModuleArmorHud.Type_e(arg1.noiseSources());
      this.c = new ModuleArmorHud.Type_e(arg1.noiseSources());
      this.VAsVoid();
   }

   public void VAsVoid() {
      this.nAsVoid(this.C, 1.0F);
      this.nAsVoid(this.c, 0.86F);
      this.b = this.cAsFloat(-this.P.wristLimit(), this.P.wristLimit());
      this.j = false;
      this.k = 0.0F;
      this.g = 1.0F;
   }

   public float OAsFloat(ModuleArmorHud.Type_b arg1) {
      ModuleArmorHud.Type_e ModuleArmorHud$type_e = this.tAsA_Type_e(arg1);
      this.IAsVoid(ModuleArmorHud$type_e);
      if (this.E.nextDouble() < this.P.additionalNoiseRefreshChance()) {
         this.IAsVoid(ModuleArmorHud$type_e);
      }

      float f = 0.0F;

      for (float f1 : ModuleArmorHud$type_e.U) {
         f += f1;
      }

      return class_3532.method_15363(f / ModuleArmorHud$type_e.U.length, -1.0F, 1.0F);
   }

   public float pAsFloat(ModuleArmorHud.Type_b arg1, boolean arg2) {
      ModuleArmorHud.Type_e ModuleArmorHud$type_e = this.tAsA_Type_e(arg1);
      if (ModuleArmorHud$type_e.M <= 0) {
         float f = arg1 == ModuleArmorHud.Type_b.PITCH ? 0.86F : 1.0F;
         ModuleArmorHud$type_e.Y = 1.0F + (this.cAsFloat(this.P.minimumGain(), this.P.maximumGain()) - 1.0F) * f;
         ModuleArmorHud$type_e.M = this.E.nextInt(this.P.minimumGainDuration(), this.P.maximumGainDuration() + 1);
      }

      ModuleArmorHud$type_e.M--;
      float f2 = this.P.gainAdjustmentPerTick();
      ModuleArmorHud$type_e.o = ModuleArmorHud$type_e.o + class_3532.method_15363(ModuleArmorHud$type_e.Y - ModuleArmorHud$type_e.o, -f2, f2);
      if (!arg2) {
         return ModuleArmorHud$type_e.o;
      } else {
         float f1 = (ModuleArmorHud$type_e.o - 1.0F) * this.P.precisionGainCompression();
         return 1.0F + class_3532.method_15363(f1, -this.P.maximumPrecisionGainDeviation(), this.P.maximumPrecisionGainDeviation());
      }
   }

   public float AAsFloat(float arg1, boolean arg2) {
      if (!arg2 && Float.isFinite(arg1)) {
         if (arg1 > this.P.subMovementThreshold() && !this.j && this.E.nextDouble() < this.P.subMovementProbability()) {
            this.j = true;
            this.k = 0.0F;
            this.g = this.P.ballisticMinimum() + (float)this.E.nextDouble() * this.P.ballisticRange();
         }

         if (!this.j) {
            return 1.0F;
         } else {
            this.k = this.k + this.P.subMovementProgressPerTick();
            if (this.k < 1.0F) {
               return this.g;
            } else if (this.k < 1.75F) {
               return this.P.correctionMinimum() + (float)this.E.nextDouble() * this.P.correctionRange();
            } else {
               this.RenderKStage();
               return 1.0F;
            }
         }
      } else {
         this.RenderKStage();
         return 1.0F;
      }
   }

   public float dAsFloat(float arg1) {
      return arg1 * this.P.wristPitchCoupling() * class_3532.method_15374(this.b);
   }

   public void qAsVoid() {
      if (this.E.nextDouble() < this.P.wristUpdateChance()) {
         this.b = class_3532.method_15363(
            this.b + this.cAsFloat(-this.P.wristAngleChange(), this.P.wristAngleChange()), -this.P.wristLimit(), this.P.wristLimit()
         );
      }
   }

   private void nAsVoid(ModuleArmorHud.Type_e arg1, float arg2) {
      for (int i = 0; i < arg1.U.length; i++) {
         arg1.U[i] = this.ZAsFloat();
      }

      arg1.o = 1.0F;
      arg1.Y = 1.0F + (this.cAsFloat(this.P.minimumGain(), this.P.maximumGain()) - 1.0F) * arg2;
      arg1.M = this.E.nextInt(this.P.minimumGainDuration(), this.P.maximumGainDuration() + 1);
   }

   private void IAsVoid(ModuleArmorHud.Type_e arg1) {
      arg1.U[this.E.nextInt(arg1.U.length)] = this.ZAsFloat();
   }

   private ModuleArmorHud.Type_e tAsA_Type_e(ModuleArmorHud.Type_b arg1) {
      return arg1 == ModuleArmorHud.Type_b.YAW ? this.C : this.c;
   }

   private void RenderKStage() {
      this.j = false;
      this.k = 0.0F;
      this.g = 1.0F;
   }

   private float ZAsFloat() {
      return (float)(this.E.nextDouble() * 2.0 - 1.0);
   }

   private float cAsFloat(float arg1, float arg2) {
      return arg1 + (float)this.E.nextDouble() * (arg2 - arg1);
   }

   public static enum Type_b {
      YAW,
      PITCH;
   }

   private static final class Type_e {
      final float[] U;
      float o;
      float Y;
      int M;

      Type_e(int arg1) {
         this.U = new float[arg1];
      }
   }

   public record Type_l(
      int noiseSources,
      float minimumGain,
      float maximumGain,
      int minimumGainDuration,
      int maximumGainDuration,
      float gainAdjustmentPerTick,
      float precisionGainCompression,
      float maximumPrecisionGainDeviation,
      float subMovementThreshold,
      double subMovementProbability,
      float ballisticMinimum,
      float ballisticRange,
      float correctionMinimum,
      float correctionRange,
      float subMovementProgressPerTick,
      double additionalNoiseRefreshChance,
      float wristUpdateChance,
      float wristAngleChange,
      float wristLimit,
      float wristPitchCoupling
   ) {
   }
}

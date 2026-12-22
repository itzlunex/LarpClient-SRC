package lol.lunexsolutions;

import lol.lunexsolutions.obf.AuthorizationChangedException;
import lol.lunexsolutions.obf.RecoveredRuntimeOperations;
import lol.lunexsolutions.module.Category;
import lol.lunexsolutions.module.Emotes;
import lol.lunexsolutions.module.ModeSetting;
import lol.lunexsolutions.module.Module;
import lol.lunexsolutions.module.NumberSetting;
import net.minecraft.class_10055;
import net.minecraft.class_591;

public final class WalkStyle extends Module {
   private static WalkStyle D;
   private final ModeSetting a = this.addSetting(
      new ModeSetting(
         "Style",
         "Local walking choreography",
         "Natural",
         "Natural",
         "Swagger",
         "Robot",
         "Sneaky",
         "Hands in pockets",
         "Ninja run",
         "Zombie",
         "Bouncy",
         "Runway"
      )
   );
   private final NumberSetting B = this.addSetting(new NumberSetting("Strength", "Animation strength in percent", 100.0, 30.0, 150.0, 5.0));
   private int N = -2147483648;
   private boolean h;

   public WalkStyle() {
      super("Walk Style", "Walking animations with articulated knees and elbows", Category.RENDER, -1);
      D = this;
   }

   public static WalkStyle xAsWalkStyle() {
      return D;
   }

   @Override
   public void onTick() {
      if (RecoveredRuntimeOperations.m2(509) == 1022149133) {
         this.N = this.isInGame() ? getMc().field_1724.method_5628() : -2147483648;
         this.h = this.isInGame() && RecoveredRuntimeOperations.m4(getMc().field_1690.method_31044().method_31034(), 0, 1263380229) == 0;
      }
   }

   @Override
   public void onEnable() {
      if (RecoveredRuntimeOperations.m2(510) != 33222671) {
         throw new AuthorizationChangedException();
      } else {
         this.onTick();
         ClientLog.XAsVoid("WalkStyle", "Local articulated walking activated");
      }
   }

   @Override
   public void onDisable() {
      this.N = -2147483648;
   }

   public float[] yAsFloatArray(class_591 arg1, class_10055 arg2) {
      return this.isRuntimeActive()
            && this.h
            && arg2.field_53528 == this.N
            && !arg2.field_53413
            && !arg2.field_53411
            && !arg2.field_53412
            && !Emotes.LAsBoolean(arg2)
         ? uAsFloatArray(this.a.getValue(), this.B.getValue().floatValue(), arg1, arg2)
         : null;
   }

   public static float[] uAsFloatArray(String arg0, float arg1, class_591 arg2, class_10055 arg3) {
      float f = Math.min(1.0F, arg3.field_53451) * arg1 / 100.0F;
      if (f < 0.02F) {
         return null;
      } else {
         float f1 = arg3.field_53450 * 0.6662F;
         float f2 = (float)Math.sin(f1);
         float f3 = (float)Math.cos(f1);
         float f4 = Math.max(0.0F, f2);
         float f5 = Math.max(0.0F, -f2);
         float f6 = 0.3F + Math.max(0.0F, -f3) * 0.4F;
         float f7 = 0.3F + Math.max(0.0F, f3) * 0.4F;
         float f8 = f4 * 1.1F;
         float f9 = f5 * 1.1F;
         switch (arg0) {
            case "Swagger":
               arg2.field_3391.field_3675 += f2 * 0.28F * f;
               arg2.field_3401.field_3654 = f3 * 1.25F * f;
               arg2.field_27433.field_3654 = -f3 * 1.25F * f;
               arg2.field_3401.field_3674 += 0.18F * f;
               arg2.field_27433.field_3674 -= 0.18F * f;
               arg2.field_3398.field_3674 += f2 * 0.08F * f;
               f6 = 0.45F + Math.max(0.0F, -f3) * 0.4F;
               f7 = 0.45F + Math.max(0.0F, f3) * 0.4F;
               f8 = f4 * 0.9F;
               f9 = f5 * 0.9F;
               break;
            case "Robot":
               float f10 = Math.round(f3 * 2.0F) / 2.0F;
               arg2.field_3401.field_3654 = f10 * 0.8F * f;
               arg2.field_27433.field_3654 = -f10 * 0.8F * f;
               arg2.field_3401.field_3674 = arg2.field_27433.field_3674 = 0.0F;
               arg2.field_3392.field_3654 = -f10 * 0.7F * f;
               arg2.field_3397.field_3654 = f10 * 0.7F * f;
               arg2.field_3398.field_3675 = arg2.field_3398.field_3654 = 0.0F;
               f7 = 1.57F;
               f6 = 1.57F;
               f8 = Math.max(0.0F, f10) * 0.6F;
               f9 = Math.max(0.0F, -f10) * 0.6F;
               break;
            case "Sneaky":
               arg2.field_3401.field_3654 = (-0.7F + f3 * 0.25F) * f;
               arg2.field_27433.field_3654 = (-0.7F - f3 * 0.25F) * f;
               arg2.field_3401.field_3674 -= 0.1F * f;
               arg2.field_27433.field_3674 += 0.1F * f;
               arg2.field_3391.field_3654 += 0.2F * f;
               arg2.field_3398.field_3654 += 0.15F * f;
               arg2.field_3392.field_3654 = f3 * 0.7F * f;
               arg2.field_3397.field_3654 = -f3 * 0.7F * f;
               f7 = 1.5F;
               f6 = 1.5F;
               f8 = 0.7F + f4 * 0.5F;
               f9 = 0.7F + f5 * 0.5F;
               break;
            case "Hands in pockets":
               arg2.field_3401.field_3654 = arg2.field_27433.field_3654 = 0.2F * f;
               arg2.field_3401.field_3674 = 0.05F;
               arg2.field_27433.field_3674 = -0.05F;
               arg2.field_3392.field_3654 *= 0.75F;
               arg2.field_3397.field_3654 *= 0.75F;
               arg2.field_3398.field_3674 += f2 * 0.05F * f;
               f7 = 0.9F;
               f6 = 0.9F;
               f8 = f4 * 0.6F;
               f9 = f5 * 0.6F;
               break;
            case "Ninja run":
               arg2.field_3401.field_3654 = arg2.field_27433.field_3654 = 1.25F * f;
               arg2.field_3401.field_3674 = 0.2F * f;
               arg2.field_27433.field_3674 = -0.2F * f;
               arg2.field_3391.field_3654 += 0.35F * f;
               arg2.field_3398.field_3654 -= 0.2F * f;
               arg2.field_3392.field_3654 = f3 * 1.6F * f;
               arg2.field_3397.field_3654 = -f3 * 1.6F * f;
               f7 = 0.1F;
               f6 = 0.1F;
               f8 = f4 * 1.5F;
               f9 = f5 * 1.5F;
               break;
            case "Zombie":
               arg2.field_3401.field_3654 = -1.45F + f2 * 0.06F;
               arg2.field_27433.field_3654 = -1.45F - f2 * 0.06F;
               arg2.field_3392.field_3654 *= 0.45F;
               arg2.field_3397.field_3654 *= 0.45F;
               arg2.field_3398.field_3674 += f2 * 0.12F * f;
               arg2.field_3391.field_3674 += f2 * 0.05F * f;
               f7 = 0.15F;
               f6 = 0.15F;
               f8 = f4 * 0.3F;
               f9 = f5 * 0.3F;
               break;
            case "Bouncy":
               arg2.field_3401.field_3654 = f3 * 1.3F * f;
               arg2.field_27433.field_3654 = -f3 * 1.3F * f;
               arg2.field_3392.field_3654 = f3 * 1.5F * f;
               arg2.field_3397.field_3654 = -f3 * 1.5F * f;
               arg2.field_3398.field_3654 = arg2.field_3398.field_3654 + Math.abs(f2) * 0.12F * f;
               f7 = 0.8F;
               f6 = 0.8F;
               f8 = f4 * 1.6F;
               f9 = f5 * 1.6F;
               break;
            case "Runway":
               arg2.field_3391.field_3674 += f2 * 0.1F * f;
               arg2.field_3391.field_3675 += f2 * 0.12F * f;
               arg2.field_3401.field_3654 = f3 * 0.45F * f;
               arg2.field_27433.field_3654 = -f3 * 0.45F * f;
               arg2.field_3392.field_3675 = -0.18F * f;
               arg2.field_3397.field_3675 = 0.18F * f;
               arg2.field_3398.field_3674 -= f2 * 0.04F * f;
               f7 = 0.25F;
               f6 = 0.25F;
               f8 = f4 * 0.7F;
               f9 = f5 * 0.7F;
         }

         return new float[]{-f6 * f, -f7 * f, f8 * f, f9 * f};
      }
   }
}

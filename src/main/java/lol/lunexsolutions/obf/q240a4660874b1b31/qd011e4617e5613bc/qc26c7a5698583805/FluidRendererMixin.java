package lol.lunexsolutions.obf.q240a4660874b1b31.qd011e4617e5613bc.qc26c7a5698583805;

import lol.lunexsolutions.TerrainMaterialClassifier;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_4588;
import net.minecraft.class_775;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_775.class})
public abstract class FluidRendererMixin {
   @WrapMethod(
      method = {"method_3347(Lnet/minecraft/class_1920;Lnet/minecraft/class_2338;Lnet/minecraft/class_4588;Lnet/minecraft/class_2680;Lnet/minecraft/class_3610;)V"}
   )
   private void i(class_1920 arg1, class_2338 arg2, class_4588 arg3, class_2680 arg4, class_3610 arg5, Operation<Void> arg6) {
      TerrainMaterialClassifier.QAsVoid(arg1, arg2, arg5);

      try {
         arg6.call(new Object[]{arg1, arg2, arg3, arg4, arg5});
      } finally {
         TerrainMaterialClassifier.gAsVoid();
      }
   }

   @ModifyArg(
      method = {"method_23072(Lnet/minecraft/class_4588;FFFFFFFFI)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4588;method_22915(FFFF)Lnet/minecraft/class_4588;"
      )},
      index = 3
   )
   private float v(float arg1) {
      return (TerrainMaterialClassifier.iAsInt(-16777216) >>> 24) / 255.0F;
   }
}

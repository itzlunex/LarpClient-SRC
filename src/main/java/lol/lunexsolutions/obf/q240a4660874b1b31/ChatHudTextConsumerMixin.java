package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.GUIAnimation;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.class_310;
import net.minecraft.class_408;
import net.minecraft.class_5481;
import net.minecraft.class_303.class_7590;
import net.minecraft.class_338.class_12233;
import org.joml.Matrix3x2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(
   targets = {"net/minecraft/class_338$1"}
)
public class ChatHudTextConsumerMixin {
   @WrapOperation(
      method = {"accept"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_338$class_12233;method_75807(IFLnet/minecraft/class_5481;)Z"
      )}
   )
   private boolean n(class_12233 arg1, int arg2, float arg3, class_5481 arg4, Operation<Boolean> arg5, @Local(argsOnly = true) class_7590 arg6) {
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      class_310 Lunexheadles = net.minecraft.class_310.method_1551();
      if (guianimation != null && guianimation.HAsBoolean() && !(Lunexheadles.field_1755 instanceof class_408)) {
         double d0 = Math.clamp((Lunexheadles.field_1705.method_1738() - arg6.comp_895() + Lunexheadles.method_61966().method_60637(false)) / 9.0, 0.0, 1.0);
         float f = (float)(1.0 - Math.pow(1.0 - d0, 3.0));
         float f1 = -8.0F * (1.0F - f);
         arg1.method_75811(var1x -> var1x.translate(f1, 0.0F));

         boolean flag;
         try {
            flag = (Boolean)arg5.call(new Object[]{arg1, arg2, arg3 * f, arg4});
         } finally {
            arg1.method_75811(var1x -> var1x.translate(-f1, 0.0F));
         }

         return flag;
      } else {
         return (Boolean)arg5.call(new Object[]{arg1, arg2, arg3, arg4});
      }
   }
}

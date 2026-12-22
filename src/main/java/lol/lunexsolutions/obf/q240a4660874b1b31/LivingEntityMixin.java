package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_2394;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_1309.class})
public class LivingEntityMixin {
   @Redirect(
      method = {"method_6050()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1937;method_8406(Lnet/minecraft/class_2394;DDDDDD)V"
      )},
      require = 1
   )
   private void P(class_1937 arg1, class_2394 arg2, double arg3, double arg5, double arg7, double arg9, double arg11, double arg13) {
      if (((Object)this) != class_310.method_1551().field_1724) {
         arg1.method_8406(arg2, arg3, arg5, arg7, arg9, arg11, arg13);
      }
   }
}

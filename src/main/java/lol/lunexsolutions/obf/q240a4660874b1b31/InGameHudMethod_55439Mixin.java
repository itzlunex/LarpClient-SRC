package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.FakePay;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_266;
import net.minecraft.class_268;
import net.minecraft.class_269;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_5250;
import net.minecraft.class_9011;
import net.minecraft.class_9022;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public class InGameHudMethod_55439Mixin {
   @ModifyExpressionValue(
      method = {"method_55439(Lnet/minecraft/class_269;Lnet/minecraft/class_9022;Lnet/minecraft/class_9011;)Lnet/minecraft/class_329$class_9016;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_268;method_1142(Lnet/minecraft/class_270;Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;"
      )}
   )
   private class_5250 s(class_5250 arg1, class_269 arg2, class_9022 arg3, class_9011 arg4) {
      class_268 class_268 = arg2.method_1164(arg4.comp_2127());
      return FakePay.VAsMutableText(arg1, null, arg4.comp_2127(), class_268 == null ? "" : class_268.method_1197());
   }

   @ModifyExpressionValue(
      method = {"method_55439(Lnet/minecraft/class_269;Lnet/minecraft/class_9022;Lnet/minecraft/class_9011;)Lnet/minecraft/class_329$class_9016;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_9011;method_55386(Lnet/minecraft/class_9022;)Lnet/minecraft/class_5250;"
      )}
   )
   private class_5250 N(class_5250 arg1, class_269 arg2, class_9022 arg3, class_9011 arg4) {
      class_268 class_268 = arg2.method_1164(arg4.comp_2127());
      return FakePay.VAsMutableText(
         arg1, class_268.method_1142(class_268, arg4.method_55387()), arg4.comp_2127(), class_268 == null ? "" : class_268.method_1197()
      );
   }

   @Inject(
      method = {"method_1757(Lnet/minecraft/class_332;Lnet/minecraft/class_266;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void z(class_332 arg1, class_266 arg2, CallbackInfo arg3) {
      FakePay.aAsVoid(arg2);
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Removals;
import net.minecraft.class_1058;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4603.class})
public class InGameOverlayRendererMixin {
   @Inject(
      method = {"method_23070(Lnet/minecraft/class_4587;Lnet/minecraft/class_4597;Lnet/minecraft/class_1058;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private static void R(class_4587 arg0, class_4597 arg1, class_1058 arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("fire")) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_23069(Lnet/minecraft/class_310;Lnet/minecraft/class_4587;Lnet/minecraft/class_4597;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private static void q(class_310 arg0, class_4587 arg1, class_4597 arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("water")) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_23068(Lnet/minecraft/class_1058;Lnet/minecraft/class_4587;Lnet/minecraft/class_4597;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private static void Q(class_1058 arg0, class_4587 arg1, class_4597 arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("clip")) {
         arg3.cancel();
      }
   }
}

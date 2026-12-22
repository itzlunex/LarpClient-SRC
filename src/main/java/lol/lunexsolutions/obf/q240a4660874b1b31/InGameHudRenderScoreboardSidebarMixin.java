package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Removals;
import net.minecraft.class_2960;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public class InGameHudRenderScoreboardSidebarMixin {
   @Inject(
      method = {"method_55803(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void N(class_332 arg1, class_9779 arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("scoreboard")) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_1746(Lnet/minecraft/class_332;F)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void c(class_332 arg1, float arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("portal")) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_61980(Lnet/minecraft/class_332;F)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void F(class_332 arg1, float arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("nausea")) {
         arg3.cancel();
      }
   }

   @Inject(
      method = {"method_31977(Lnet/minecraft/class_332;Lnet/minecraft/class_2960;F)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void c(class_332 arg1, class_2960 arg2, float arg3, CallbackInfo arg4) {
      if (Removals.xAsBoolean("pumpkin") && arg2.equals(class_2960.method_60656("textures/misc/pumpkinblur.png"))) {
         arg4.cancel();
      }
   }
}

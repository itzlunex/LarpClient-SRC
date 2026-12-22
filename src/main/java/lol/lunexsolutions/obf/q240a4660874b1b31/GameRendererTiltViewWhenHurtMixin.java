package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.GUIAnimation;
import lol.lunexsolutions.module.Removals;
import lol.lunexsolutions.module.Zoom;
import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_757.class})
public class GameRendererTiltViewWhenHurtMixin {
   @Inject(
      method = {"method_3198(Lnet/minecraft/class_4587;F)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void y(class_4587 arg1, float arg2, CallbackInfo arg3) {
      if (Removals.xAsBoolean("hurtCam")) {
         arg3.cancel();
      }
   }

   @Redirect(
      method = {"method_3188(Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3532;method_16439(FFF)F"
      )},
      require = 1,
      allow = 1
   )
   private float c(float arg1, float arg2, float arg3) {
      return Removals.KAsBoolean() ? 0.0F : class_3532.method_16439(arg1, arg2, arg3);
   }

   @Redirect(
      method = {"method_3188(Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_66279(Lnet/minecraft/class_6880;F)F"
      )},
      require = 1,
      allow = 1
   )
   private float q(class_746 arg1, class_6880<class_1291> arg2, float arg3) {
      return arg2.equals(class_1294.field_5916) && Removals.KAsBoolean() ? 0.0F : arg1.method_66279(arg2, arg3);
   }

   @Inject(
      method = {"method_3196(Lnet/minecraft/class_4184;FZ)F"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void l(class_4184 arg1, float arg2, boolean arg3, CallbackInfoReturnable<Float> arg4) {
      class_757 class_757 = (class_757)(Object)this;
      if (!class_757.method_35765()) {
         if (Removals.xAsBoolean("fov")) {
            arg4.setReturnValue(arg3 ? ((Integer)class_310.method_1551().field_1690.method_41808().method_41753()).floatValue() : 70.0F);
         } else {
            GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
            if (guianimation != null && arg3) {
               arg4.setReturnValue(guianimation.qAsFloat((Float)arg4.getReturnValue()));
            }

            arg4.setReturnValue(Zoom.lAsFloat((Float)arg4.getReturnValue(), class_757.method_35765()));
         }
      }
   }
}

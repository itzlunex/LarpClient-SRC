package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.GUIAnimation;
import net.minecraft.class_1735;
import net.minecraft.class_332;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_465.class})
public abstract class HandledScreenMixin {
   @Shadow
   protected class_1735 field_2787;
   @Unique
   private boolean I;

   @Inject(
      method = {"method_2385(Lnet/minecraft/class_332;Lnet/minecraft/class_1735;II)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void b(class_332 arg1, class_1735 arg2, int arg3, int arg4, CallbackInfo arg5) {
      GUIAnimation guianimation = GUIAnimation.kAsGUIAnimation();
      this.I = guianimation != null && guianimation.WAsBoolean();
      if (this.I) {
         float f = guianimation.MAsFloat(arg2, arg2 == this.field_2787 && arg2.method_7682());
         arg1.method_51448().pushMatrix();
         arg1.method_51448().translate(arg2.field_7873 + 8.0F, arg2.field_7872 + 8.0F);
         arg1.method_51448().scale(f, f);
         arg1.method_51448().translate(-arg2.field_7873 - 8.0F, -arg2.field_7872 - 8.0F);
      }
   }

   @Inject(
      method = {"method_2385(Lnet/minecraft/class_332;Lnet/minecraft/class_1735;II)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void T(class_332 arg1, class_1735 arg2, int arg3, int arg4, CallbackInfo arg5) {
      if (this.I) {
         arg1.method_51448().popMatrix();
         this.I = false;
      }
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.HitFX;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_2398;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_702.class})
public class ParticleManagerMixin {
   @Inject(
      method = {"method_3056(Lnet/minecraft/class_2394;DDDDDD)Lnet/minecraft/class_703;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void d(class_2394 arg1, double arg2, double arg4, double arg6, double arg8, double arg10, double arg12, CallbackInfoReturnable<class_703> arg14) {
      class_2396 class_2396 = arg1.method_10295();
      HitFX hitfx = HitFX.tAsHitFX();
      if (hitfx != null
         && hitfx.isRuntimeActive()
         && (
            class_2396 == class_2398.field_11251
               || class_2396 == class_2398.field_11237
               || class_2396 == class_2398.field_46911
               || class_2396 == class_2398.field_17430
               || class_2396 == class_2398.field_17431
               || class_2396 == class_2398.field_11205
               || class_2396 == class_2398.field_11208
               || class_2396 == class_2398.field_11209
               || class_2396 == class_2398.field_11227
         )) {
         arg14.setReturnValue(null);
      }
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.HitSounds;
import net.minecraft.class_1113;
import net.minecraft.class_1140;
import net.minecraft.class_1140.class_11518;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1140.class})
public class SoundSystemPlayMixin {
   @Inject(
      method = {"method_4854(Lnet/minecraft/class_1113;)Lnet/minecraft/class_1140$class_11518;"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void S(class_1113 arg1, CallbackInfoReturnable<class_11518> arg2) {
      HitSounds hitsounds = HitSounds.hAsHitSounds();
      if (hitsounds != null && hitsounds.bAsBoolean(arg1)) {
         arg2.setReturnValue(class_11518.field_60956);
      }
   }
}

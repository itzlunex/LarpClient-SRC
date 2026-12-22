package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.RestoreWalkRig;
import lol.lunexsolutions.LunexemoteSample;
import lol.lunexsolutions.Rg;
import net.minecraft.class_10034;
import net.minecraft.class_10055;
import net.minecraft.class_572;
import net.minecraft.class_591;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_572.class})
public abstract class BipedEntityModelMixin {
   @Inject(
      method = {"method_17087(Lnet/minecraft/class_10034;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void N(class_10034 arg1, CallbackInfo arg2) {
      if (arg1 instanceof LunexemoteSample LunexemoteSample) {
         float f = LunexemoteSample.lunex$emoteWeight();
         if (!(f <= 0.0F)) {
            Rg.iAsVoid((class_572<?>)(Object)this, LunexemoteSample.lunex$emoteSample(), f);
            if (((Object)this) instanceof class_591 && arg1 instanceof class_10055 class_10055) {
               float[] afloat = Rg.AAsFloatArray(LunexemoteSample.lunex$emoteSample(), f);
               if (afloat != null) {
                  ((RestoreWalkRig)this).applyJoints(afloat, class_10055);
               }
            }
         }
      }
   }
}

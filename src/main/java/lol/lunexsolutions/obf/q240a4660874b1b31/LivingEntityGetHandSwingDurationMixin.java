package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Animations;
import lol.lunexsolutions.module.SwordModels;
import net.minecraft.class_1268;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1309.class})
public class LivingEntityGetHandSwingDurationMixin {
   @Inject(
      method = {"method_6028()I"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void r(CallbackInfoReturnable<Integer> arg1) {
      if (((Object)this) instanceof class_746 class_746 && ((Object)this) == class_310.method_1551().field_1724) {
         SwordModels swordmodels = SwordModels.vAsSwordModels();
         class_1268 class_1268 = class_746.field_6266 == null ? net.minecraft.class_1268.field_5808 : class_746.field_6266;
         if (swordmodels == null || !swordmodels.rAsBoolean(class_746.method_5998(class_1268))) {
            Animations animations = Animations.oAsAnimations();
            if (animations != null && animations.isRuntimeActive() && animations.CAsBoolean()) {
               arg1.setReturnValue(animations.vAsInt((Integer)arg1.getReturnValue()));
            }
         }
      }
   }
}

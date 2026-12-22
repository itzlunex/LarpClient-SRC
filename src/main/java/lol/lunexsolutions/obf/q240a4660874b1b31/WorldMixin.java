package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.TimeChanger;
import net.minecraft.class_1937;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public class WorldMixin {
   @Inject(
      method = {"method_8532()J"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void g(CallbackInfoReturnable<Long> arg1) {
      TimeChanger timechanger = TimeChanger.QAsTimeChanger();
      if (((Object)this) instanceof class_638 && timechanger != null && timechanger.isRuntimeActive()) {
         arg1.setReturnValue(TimeChanger.xAsLong((Long)arg1.getReturnValue(), timechanger.rAsLong()));
      }
   }
}

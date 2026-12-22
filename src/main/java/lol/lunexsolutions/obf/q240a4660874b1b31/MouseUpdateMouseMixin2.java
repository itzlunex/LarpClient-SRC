package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.BoxIntersectResolve;
import lol.lunexsolutions.module.AimAssist;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_312.class})
public abstract class MouseUpdateMouseMixin2 {
   @ModifyArgs(
      method = {"method_1606(D)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )},
      order = 1100,
      require = 1,
      allow = 1
   )
   private void q(Args arg1, double arg2) {
      BoxIntersectResolve.Type_h BoxIntersectResolve$type_h = AimAssist.OAsW7_Type_h(class_310.method_1551().field_1724, (Double)arg1.get(0), (Double)arg1.get(1), arg2);
      arg1.set(0, (Double)arg1.get(0) + BoxIntersectResolve$type_h.yaw());
      arg1.set(1, (Double)arg1.get(1) + BoxIntersectResolve$type_h.pitch());
   }
}

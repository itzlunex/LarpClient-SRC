package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Freecam;
import lol.lunexsolutions.module.WorldMenu;
import lol.lunexsolutions.module.Zoom;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_312.class})
public abstract class MouseUpdateMouseMixin {
   @ModifyArgs(
      method = {"method_1606(D)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_746;method_5872(DD)V"
      )}
   )
   private void T(Args arg1) {
      double d0 = Zoom.EAsDouble();
      arg1.set(0, (Double)arg1.get(0) * d0);
      arg1.set(1, (Double)arg1.get(1) * d0);
   }

   @Inject(
      method = {"method_1598(JDD)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void W(long arg1, double arg3, double arg5, CallbackInfo arg7) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (arg1 == class_310.method_22683().method_4490() && arg5 != 0.0) {
         double d0 = (class_310.field_1690.method_42439().method_41753() ? Math.signum(arg5) : arg5)
            * (Double)class_310.field_1690.method_41806().method_41753();
         if (class_310.field_1755 == null && class_310.method_18506() == null && (WorldMenu.lAsBoolean(d0) || Zoom.hAsBoolean(d0) || Freecam.QAsBoolean(d0))) {
            arg7.cancel();
         }
      }
   }
}

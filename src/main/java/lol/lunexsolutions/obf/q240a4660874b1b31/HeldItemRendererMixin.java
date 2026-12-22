package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.FlameParticles;
import net.minecraft.class_11659;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_759;
import net.minecraft.class_811;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_759.class})
public final class HeldItemRendererMixin {
   @Inject(
      method = {"method_3233(Lnet/minecraft/class_1309;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void m(class_1309 arg1, class_1799 arg2, class_811 arg3, class_4587 arg4, class_11659 arg5, int arg6, CallbackInfo arg7) {
      if (arg1 == class_310.method_1551().field_1724 && arg3.method_29998() && !arg2.method_7960()) {
         FlameParticles.PAsVoid(arg3 == class_811.field_4321 ? class_1306.field_6182 : class_1306.field_6183, arg4, arg5, true);
      }
   }

   @Inject(
      method = {"method_3219(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;IFFLnet/minecraft/class_1306;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void T(class_4587 arg1, class_11659 arg2, int arg3, float arg4, float arg5, class_1306 arg6, CallbackInfo arg7) {
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (class_310.field_1724 != null) {
         class_1799 class_1799 = arg6 == class_310.field_1724.method_6068() ? class_310.field_1724.method_6047() : class_310.field_1724.method_6079();
         FlameParticles.PAsVoid(arg6, arg1, arg2, !class_1799.method_7960());
      }
   }

   @Inject(
      method = {"method_3216(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_1306;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_4587;method_22909()V",
         shift = Shift.BEFORE
      )},
      require = 1,
      allow = 1
   )
   private void V(class_4587 arg1, class_11659 arg2, int arg3, class_1306 arg4, CallbackInfo arg5) {
      FlameParticles.PAsVoid(arg4, arg1, arg2, true);
   }
}

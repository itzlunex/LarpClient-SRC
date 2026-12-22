package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Removals;
import net.minecraft.class_11400;
import net.minecraft.class_1297;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_7286;
import net.minecraft.class_758;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_758.class})
public class FogRendererMixin {
   @Inject(
      method = {"method_71652(Lnet/minecraft/class_4184;)Lnet/minecraft/class_5636;"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void m(class_4184 arg1, CallbackInfoReturnable<class_5636> arg2) {
      if (arg2.getReturnValue() == class_5636.field_27886 && Removals.xAsBoolean("water")
         || arg2.getReturnValue() == class_5636.field_27885 && Removals.xAsBoolean("lava")) {
         arg2.setReturnValue(class_5636.field_60563);
      }
   }

   @Redirect(
      method = {"method_62185(Lnet/minecraft/class_4184;FLnet/minecraft/class_638;IF)Lorg/joml/Vector4f;", "method_3211(Lnet/minecraft/class_4184;ILnet/minecraft/class_9779;FLnet/minecraft/class_638;)Lorg/joml/Vector4f;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11400;method_42593(Lnet/minecraft/class_5636;Lnet/minecraft/class_1297;)Z"
      )},
      require = 2,
      allow = 2
   )
   private boolean y(class_11400 arg1, class_5636 arg2, class_1297 arg3) {
      return (!(arg1 instanceof class_7286) || !Removals.fAsBoolean()) && arg1.method_42593(arg2, arg3);
   }
}

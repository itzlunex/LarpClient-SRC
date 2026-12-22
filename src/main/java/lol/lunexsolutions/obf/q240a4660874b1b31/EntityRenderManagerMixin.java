package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.KillFX;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_898.class})
public final class EntityRenderManagerMixin {
   @Inject(
      method = {"method_72977(Lnet/minecraft/class_1297;F)Lnet/minecraft/class_10017;"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void v(class_1297 arg1, float arg2, CallbackInfoReturnable<class_10017> arg3) {
      KillFX killfx = KillFX.aAsKillFX();
      if (killfx != null) {
         killfx.LAsVoid(arg1, (class_10017)arg3.getReturnValue());
      }
   }

   @Inject(
      method = {"method_72976(Lnet/minecraft/class_10017;Lnet/minecraft/class_12075;DDDLnet/minecraft/class_4587;Lnet/minecraft/class_11659;)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void L(class_10017 arg1, class_12075 arg2, double arg3, double arg5, double arg7, class_4587 arg9, class_11659 arg10, CallbackInfo arg11) {
      KillFX killfx = KillFX.aAsKillFX();
      if (killfx != null && killfx.uAsBoolean(arg1)) {
         arg11.cancel();
      }
   }
}

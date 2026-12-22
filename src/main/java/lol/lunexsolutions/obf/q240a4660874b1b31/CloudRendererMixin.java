package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.SkyEffectManager;
import lol.lunexsolutions.module.SkyShader;
import net.minecraft.class_243;
import net.minecraft.class_4063;
import net.minecraft.class_9955;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_9955.class})
public class CloudRendererMixin {
   @Inject(
      method = {"method_62168(ILnet/minecraft/class_4063;FLnet/minecraft/class_243;JF)V"},
      AtEStateHelper = {@At("HEAD")},
      cancellable = true
   )
   private void S(int arg1, class_4063 arg2, float arg3, class_243 arg4, long arg5, float arg7, CallbackInfo arg8) {
      SkyShader skyshader = SkyShader.EAsSkyShader();
      if (SkyEffectManager.AAsBoolean() || skyshader != null && skyshader.aAsBoolean()) {
         arg8.cancel();
      }
   }
}

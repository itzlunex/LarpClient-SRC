package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.BloomQuality;
import lol.lunexsolutions.MotionBlurEffect;
import lol.lunexsolutions.SkyEffectManager;
import lol.lunexsolutions.WorldColorPostEffect;
import lol.lunexsolutions.JDoubleOps;
import lol.lunexsolutions.Obf_258fd3b6;
import lol.lunexsolutions.XVoidOps;
import lol.lunexsolutions.module.SkyShader;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_757.class})
public class GameRendererRenderMixin {
   @Inject(
      method = {"method_3192(Lnet/minecraft/class_9779;Z)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void Q(class_9779 arg1, boolean arg2, CallbackInfo arg3) {
      JDoubleOps.qAsVoid(arg1.method_60637(false));
      BloomQuality.AAsVoid();
      Obf_258fd3b6.sAsVoid();
      BloomQuality.ItemStackHelper();
      SkyEffectManager.vAsVoid();
      SkyShader skyshader = SkyShader.EAsSkyShader();
      if (skyshader != null) {
         skyshader.tAsVoid();
      }
   }

   @Inject(
      method = {"method_3192(Lnet/minecraft/class_9779;Z)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_11228;method_70890(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V"
      )}
   )
   private void f(class_9779 arg1, boolean arg2, CallbackInfo arg3) {
      MotionBlurEffect.vAsVoid();
      WorldColorPostEffect.AAsVoid();
      BloomQuality.iAsVoid();
   }

   @ModifyExpressionValue(
      method = {"method_3188(Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_3196(Lnet/minecraft/class_4184;FZ)F",
         ordinal = 0
      )}
   )
   private float a(float arg1) {
      XVoidOps.XVoidOps(arg1);
      return arg1;
   }

   @ModifyExpressionValue(
      method = {"method_3188(Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_757;method_3196(Lnet/minecraft/class_4184;FZ)F",
         ordinal = 1
      )}
   )
   private float T(float arg1) {
      XVoidOps.HAsVoid(arg1);
      return arg1;
   }
}

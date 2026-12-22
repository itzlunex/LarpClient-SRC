package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.SkyShaderEfectDy;
import lol.lunexsolutions.module.CustomSky;
import lol.lunexsolutions.module.SkyShader;
import net.minecraft.class_11398;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_7285;
import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_11398.class})
public class AtmosphericFogModifierMixin {
   @Inject(
      method = {"method_42591(Lnet/minecraft/class_7285;Lnet/minecraft/class_4184;Lnet/minecraft/class_638;FLnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At("RETURN")}
   )
   private void u(class_7285 arg1, class_4184 arg2, class_638 arg3, float arg4, class_9779 arg5, CallbackInfo arg6) {
      CustomSky customsky = CustomSky.NAsCustomSky();
      if (CustomSky.yAsBoolean()) {
         float f = customsky.OAsFloat();
         arg1.field_60582 *= f;
         arg1.field_60584 *= f;
         arg1.field_60583 *= f;
         arg1.field_60585 *= f;
         arg1.field_60099 *= f;
         arg1.field_60100 *= f;
      }
   }

   @Inject(
      method = {"method_71654(Lnet/minecraft/class_638;Lnet/minecraft/class_4184;IF)I"},
      AtEStateHelper = {@At("RETURN")},
      cancellable = true
   )
   private void E(class_638 arg1, class_4184 arg2, int arg3, float arg4, CallbackInfoReturnable<Integer> arg5) {
      SkyShaderEfectDy.EAsVoid((Integer)arg5.getReturnValue());
      CustomSky customsky = CustomSky.NAsCustomSky();
      SkyShader skyshader = SkyShader.EAsSkyShader();
      if (CustomSky.yAsBoolean()) {
         if (!customsky.fAsBoolean()) {
            return;
         }

         arg5.setReturnValue(customsky.YAsNv().horizon());
      } else {
         if (skyshader == null || !skyshader.CAsBoolean()) {
            return;
         }

         arg5.setReturnValue(skyshader.FAsInt());
      }

      SkyShaderEfectDy.EAsVoid((Integer)arg5.getReturnValue());
   }
}

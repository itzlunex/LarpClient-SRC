package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.BloomQuality;
import lol.lunexsolutions.FlameParticles;
import lol.lunexsolutions.HandEffectRenderer;
import lol.lunexsolutions.KnifeAssets;
import net.minecraft.class_10151;
import net.minecraft.class_3300;
import net.minecraft.class_3695;
import net.minecraft.class_10151.class_10153;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_10151.class})
public class ShaderLoaderMixin {
   @Inject(
      method = {"method_62945(Lnet/minecraft/class_10151$class_10153;Lnet/minecraft/class_3300;Lnet/minecraft/class_3695;)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void P(class_10153 arg1, class_3300 arg2, class_3695 arg3, CallbackInfo arg4) {
      BloomQuality.yAsVoid();
      FlameParticles.UAsVoid();
      HandEffectRenderer.RenderKStage();
      KnifeAssets.LAsVoid();
   }
}

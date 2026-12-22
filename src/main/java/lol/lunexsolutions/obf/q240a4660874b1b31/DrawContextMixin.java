package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.DisplayAliasManager;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_332.class})
public class DrawContextMixin {
   @ModifyVariable(
      method = {"method_51439(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;IIIZ)V"},
      AtEStateHelper = {@At("HEAD")},
      argsOnly = true
   )
   private class_2561 h(class_2561 arg1) {
      return DisplayAliasManager.eAsText(arg1);
   }
}

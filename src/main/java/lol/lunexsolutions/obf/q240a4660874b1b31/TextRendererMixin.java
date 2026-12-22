package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.DisplayAliasManager;
import net.minecraft.class_327;
import net.minecraft.class_5348;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_327.class})
public class TextRendererMixin {
   @ModifyVariable(
      method = {"method_27525(Lnet/minecraft/class_5348;)I", "method_1728(Lnet/minecraft/class_5348;I)Ljava/util/List;"},
      AtEStateHelper = {@At("HEAD")},
      argsOnly = true
   )
   private class_5348 x(class_5348 arg1) {
      return DisplayAliasManager.BAsStringVisitable(arg1);
   }
}

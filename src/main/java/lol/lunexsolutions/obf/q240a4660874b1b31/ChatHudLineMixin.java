package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.DisplayAliasManager;
import net.minecraft.class_303;
import net.minecraft.class_5348;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_303.class})
public class ChatHudLineMixin {
   @ModifyArg(
      method = {"method_75757(Lnet/minecraft/class_327;I)Ljava/util/List;"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_341;method_1850(Lnet/minecraft/class_5348;ILnet/minecraft/class_327;)Ljava/util/List;"
      )},
      index = 0
   )
   private class_5348 J(class_5348 arg1) {
      return DisplayAliasManager.BAsStringVisitable(arg1);
   }
}

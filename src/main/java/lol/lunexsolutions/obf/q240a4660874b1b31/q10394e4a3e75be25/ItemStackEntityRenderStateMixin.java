package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import net.minecraft.class_10428;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({class_10428.class})
public abstract class ItemStackEntityRenderStateMixin {
   @ModifyVariable(
      method = {"method_65581(Lnet/minecraft/class_1297;Lnet/minecraft/class_1799;Lnet/minecraft/class_10442;)V"},
      AtEStateHelper = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private class_1799 R(class_1799 arg1) {
      return FakeSpawnerController.ZAsMa().XAsItemStack(arg1);
   }
}

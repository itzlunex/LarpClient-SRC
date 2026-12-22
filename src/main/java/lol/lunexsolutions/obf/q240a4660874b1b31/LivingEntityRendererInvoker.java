package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_3887;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_922.class})
public interface LivingEntityRendererInvoker {
   @Invoker("method_4046")
   boolean lunex$addLayer(class_3887 arg1);
}

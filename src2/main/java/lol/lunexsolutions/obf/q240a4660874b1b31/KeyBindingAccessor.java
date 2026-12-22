package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_304;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_304.class})
public interface KeyBindingAccessor {
   @Accessor("field_1661")
   int lunexClickCount();
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_634.class})
public interface ClientPlayNetworkHandlerAccessor {
   @Accessor("field_19144")
   int lunexServerChunkRadius();
}

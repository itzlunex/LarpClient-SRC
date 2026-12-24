package lol.lunexsolutions.obf.q240a4660874b1b31;

import io.netty.channel.Channel;
import net.minecraft.class_2535;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2535.class})
public interface ClientConnectionAccessor {
   @Accessor("field_11651")
   Channel lunexProxyChannel();
}

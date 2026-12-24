package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_310.class})
public interface MinecraftClientAccessor {
   @Accessor("field_1771")
   int lunexAttackDelay();

   @Accessor("field_1771")
   void lunexAttackDelay(int arg1);

   @Accessor("field_1752")
   int lunexUseDelay();

   @Accessor("field_1752")
   void lunexUseDelay(int arg1);
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_310.class})
public interface MinecraftClientAccessor {
   @Accessor("field_1771")
   int attackDelay();

   @Accessor("field_1771")
   void attackDelay(int arg1);

   @Accessor("field_1752")
   int useDelay();

   @Accessor("field_1752")
   void useDelay(int arg1);
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_465.class})
public interface HandledScreenHooksAccessor {
   @Accessor("field_2776")
   int leftPos();

   @Accessor("field_2800")
   int topPos();

   @Accessor("field_2792")
   int imageWidth();

   @Accessor("field_2779")
   int imageHeight();
}

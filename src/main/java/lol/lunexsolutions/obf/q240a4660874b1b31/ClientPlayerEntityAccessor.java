package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_10185;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_746.class})
public interface ClientPlayerEntityAccessor {
   @Accessor("field_54156")
   class_10185 lunexLastSentInput();

   @Accessor("field_3919")
   boolean lunexWasSprinting();

   @Accessor("field_3941")
   float lunexYRotLast();

   @Accessor("field_3925")
   float lunexXRotLast();
}

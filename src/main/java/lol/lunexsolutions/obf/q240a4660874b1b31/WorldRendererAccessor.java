package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_761;
import net.minecraft.class_8679;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_761.class})
public interface WorldRendererAccessor {
   @Accessor("field_45615")
   class_8679 lunexOcclusionGraph();
}

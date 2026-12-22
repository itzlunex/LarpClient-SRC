package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_2350;
import net.minecraft.class_846.class_851;
import net.minecraft.class_8679.class_762;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_762.class})
public interface ChunkInfoInvoker {
   @Invoker("<init>")
   static class_762 lunexCreateNode(class_851 arg0, class_2350 arg1, int arg2) {
      throw new AssertionError("Freecam graph constructor invoker was not applied");
   }
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_636.class})
public interface ClientPlayerInteractionManagerAccessor {
   @Invoker("method_2911")
   void lunexSyncCarriedItem();

   @Accessor("field_3716")
   int lunexDestroyDelay();

   @Accessor("field_3716")
   void lunexDestroyDelay(int arg1);
}

package lol.lunexsolutions.obf.q240a4660874b1b31;

import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1309.class})
public interface LivingEntityAccessor {
   @Accessor("field_6273")
   int lunexAttackStrengthTicker();

   @Accessor("field_6273")
   void lunexAttackStrengthTicker(int arg1);
}

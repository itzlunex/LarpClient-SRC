package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.Performance;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_310;
import net.minecraft.class_6597;
import net.minecraft.class_7172;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_761.class})
public abstract class WorldRendererUpdateChunksMixin {
   @WrapOperation(
      method = {"method_3269(Lnet/minecraft/class_4184;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_7172;method_41753()Ljava/lang/Object;"
      )}
   )
   private Object o(class_7172<?> arg1, Operation<Object> arg2) {
      Object object = arg2.call(new Object[]{arg1});
      return arg1 == class_310.method_1551().field_1690.method_41798() ? Performance.tAsChunkBuilderMode((class_6597)object) : object;
   }
}

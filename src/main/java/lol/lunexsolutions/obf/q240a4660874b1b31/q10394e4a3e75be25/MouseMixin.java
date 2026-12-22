package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.VisualInventory;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1661;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_312.class})
public abstract class MouseMixin {
   @WrapOperation(
      method = {"method_1598(JDD)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1661;method_61496(I)V"
      )}
   )
   private void V(class_1661 arg1, int arg2, Operation<Void> arg3) {
      if (VisualInventory.jAsBoolean()) {
         VisualInventory.aAsVoid(arg2);
      } else {
         arg3.call(new Object[]{arg1, arg2});
      }
   }

   @WrapOperation(
      method = {"method_1598(JDD)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1661;method_67532()I"
      )}
   )
   private int X(class_1661 arg1, Operation<Integer> arg2) {
      return VisualInventory.nAsInt((Integer)arg2.call(new Object[]{arg1}));
   }
}

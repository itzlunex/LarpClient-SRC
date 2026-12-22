package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.VisualInventory;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_329.class})
public abstract class InGameHudMixin {
   @WrapOperation(
      method = {"method_1759(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1661;method_5438(I)Lnet/minecraft/class_1799;"
      )}
   )
   private class_1799 C(class_1661 arg1, int arg2, Operation<class_1799> arg3) {
      int i = VisualInventory.jAsBoolean() ? VisualInventory.rAsInt(arg2) : arg2;
      return i < 0 ? class_1799.field_8037 : VisualInventory.pAsItemStack(i, (class_1799)arg3.call(new Object[]{arg1, i}));
   }

   @WrapOperation(
      method = {"method_1759(Lnet/minecraft/class_332;Lnet/minecraft/class_9779;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1661;method_67532()I"
      )}
   )
   private int v(class_1661 arg1, Operation<Integer> arg2) {
      return VisualInventory.nAsInt((Integer)arg2.call(new Object[]{arg1}));
   }
}

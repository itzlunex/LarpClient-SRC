package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.FakeSpawnerController;
import lol.lunexsolutions.FakeSpawnerTransaction;
import lol.lunexsolutions.VisualInventory;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_1661;
import net.minecraft.class_304;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({class_310.class})
public abstract class MinecraftClientMixin {
   @WrapOperation(
      method = {"method_1508()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_304;method_1436()Z"
      )}
   )
   private boolean a(class_304 arg1, Operation<Boolean> arg2) {
      boolean flag = (Boolean)arg2.call(new Object[]{arg1});
      class_310 class_310 = net.minecraft.class_310.method_1551();
      if (flag && VisualInventory.jAsBoolean()) {
         FakeSpawnerController fakespawnercontroller = FakeSpawnerController.ZAsMa();
         boolean flag1 = fakespawnercontroller.vAsBoolean(class_310.field_1724.method_31548().method_67532());
         if (arg1 == class_310.field_1690.field_1869 && flag1) {
            return false;
         } else {
            return arg1 == class_310.field_1690.field_1831 && (flag1 || fakespawnercontroller.vAsBoolean(40) || FakeSpawnerTransaction.aAsBoolean())
               ? false
               : flag;
         }
      } else {
         return flag;
      }
   }

   @WrapOperation(
      method = {"method_1508()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1661;method_61496(I)V"
      )}
   )
   private void h(class_1661 arg1, int arg2, Operation<Void> arg3) {
      if (VisualInventory.jAsBoolean()) {
         VisualInventory.aAsVoid(arg2);
      } else {
         arg3.call(new Object[]{arg1, arg2});
      }
   }
}

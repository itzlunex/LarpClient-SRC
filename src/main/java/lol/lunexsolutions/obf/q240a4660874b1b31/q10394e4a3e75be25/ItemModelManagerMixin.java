package lol.lunexsolutions.obf.q240a4660874b1b31.q10394e4a3e75be25;

import lol.lunexsolutions.AuctionMenuText;
import net.minecraft.class_10442;
import net.minecraft.class_1799;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_10442.class})
public abstract class ItemModelManagerMixin {
   @Redirect(
      method = {"method_65596(Lnet/minecraft/class_10444;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_1937;Lnet/minecraft/class_11566;I)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1799;method_58694(Lnet/minecraft/class_9331;)Ljava/lang/Object;"
      )}
   )
   private Object k(class_1799 arg1, class_9331<?> arg2) {
      return arg2 != class_9334.field_54199 ? arg1.method_58694(arg2) : AuctionMenuText.NAsItemStack(arg1).method_58694(class_9334.field_54199);
   }

   @ModifyVariable(
      method = {"method_65598(Lnet/minecraft/class_10444;Lnet/minecraft/class_1799;Lnet/minecraft/class_811;Lnet/minecraft/class_1937;Lnet/minecraft/class_11566;I)V"},
      AtEStateHelper = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private class_1799 R(class_1799 arg1) {
      return AuctionMenuText.NAsItemStack(arg1);
   }
}

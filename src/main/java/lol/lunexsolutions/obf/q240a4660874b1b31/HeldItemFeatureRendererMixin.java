package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.PlayerModel;
import net.minecraft.class_10017;
import net.minecraft.class_1306;
import net.minecraft.class_3881;
import net.minecraft.class_4587;
import net.minecraft.class_989;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_989.class})
public class HeldItemFeatureRendererMixin {
   @Redirect(
      method = {"method_4192(Lnet/minecraft/class_10426;Lnet/minecraft/class_10444;Lnet/minecraft/class_1799;Lnet/minecraft/class_1306;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;I)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_3881;method_2803(Lnet/minecraft/class_10017;Lnet/minecraft/class_1306;Lnet/minecraft/class_4587;)V"
      )}
   )
   private void O(class_3881<class_10017> arg1, class_10017 arg2, class_1306 arg3, class_4587 arg4) {
      PlayerModel playermodel = PlayerModel.hAsPlayerModel();
      if (playermodel == null || !playermodel.vAsBoolean(arg2, arg3, arg4)) {
         arg1.method_2803(arg2, arg3, arg4);
      }
   }
}

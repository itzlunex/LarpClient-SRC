package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.PlayerModel;
import net.minecraft.class_10055;
import net.minecraft.class_1007;
import net.minecraft.class_11890;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_9334;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1007.class})
public class PlayerEntityRendererUpdateRenderStateMixin {
   @Inject(
      method = {"method_62604(Lnet/minecraft/class_11890;Lnet/minecraft/class_10055;F)V"},
      AtEStateHelper = {@At("TAIL")}
   )
   private void S(class_11890 arg1, class_10055 arg2, float arg3, CallbackInfo arg4) {
      PlayerModel playermodel = PlayerModel.hAsPlayerModel();
      if (playermodel != null && arg1 == class_310.method_1551().field_1724) {
         playermodel.LAsVoid(null);
         if (playermodel.zAsBoolean()) {
            arg2.field_53333 = true;
            arg2.field_53461 = true;
            arg2.field_55309 = arg2.field_53419 = arg2.field_53420 = class_1799.field_8037;
            if (!arg2.field_53418.method_57826(class_9334.field_54197)) {
               arg2.field_53418 = class_1799.field_8037;
            }

            arg2.field_53526 = arg2.field_53527 = null;
            playermodel.LAsVoid(arg2);
         }
      }
   }
}

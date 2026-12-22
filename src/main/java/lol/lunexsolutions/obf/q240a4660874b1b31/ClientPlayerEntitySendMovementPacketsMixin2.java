package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.NoFall;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_746.class})
public class ClientPlayerEntitySendMovementPacketsMixin2 {
   @ModifyArg(
      method = {"method_3136()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2828$class_2830;<init>(Lnet/minecraft/class_243;FFZZ)V"
      )},
      index = 3,
      require = 1
   )
   private boolean Q(boolean arg1) {
      return NoFall.UAsBoolean(arg1);
   }

   @ModifyArg(
      method = {"method_3136()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2828$class_2829;<init>(Lnet/minecraft/class_243;ZZ)V"
      )},
      index = 1,
      require = 1
   )
   private boolean P(boolean arg1) {
      return NoFall.UAsBoolean(arg1);
   }

   @ModifyArg(
      method = {"method_3136()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2828$class_2831;<init>(FFZZ)V"
      )},
      index = 2,
      require = 1
   )
   private boolean S(boolean arg1) {
      return NoFall.UAsBoolean(arg1);
   }

   @ModifyArg(
      method = {"method_3136()V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2828$class_5911;<init>(ZZ)V"
      )},
      index = 0,
      require = 1
   )
   private boolean c(boolean arg1) {
      return NoFall.UAsBoolean(arg1);
   }
}

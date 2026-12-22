package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.module.FakeLag;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public class ClientPlayerEntitySendMovementPacketsMixin {
   @Shadow
   private int field_3923;
   @Shadow
   private float field_3925;
   @Shadow
   private float field_3941;

   @Inject(
      method = {"method_3136()V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private void U(CallbackInfo arg1) {
      if (FakeLag.KAsBoolean((class_746)(Object)this)) {
         this.field_3923 = 20;
         this.field_3925 = 0.0F / 0.0F;
         this.field_3941 = 0.0F / 0.0F;
      }
   }
}

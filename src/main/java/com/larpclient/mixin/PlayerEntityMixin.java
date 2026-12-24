package com.larpclient.mixin;

import com.larpclient.PacketQueueHelper;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1657.class})
public abstract class PlayerEntityMixin {
   @Inject(
      method = {"method_75124()V"},
      at = {@At("RETURN")}
   )
   private void R(CallbackInfo arg1) {
      PacketQueueHelper.OAsVoid((class_1657)(Object)this);
   }
}

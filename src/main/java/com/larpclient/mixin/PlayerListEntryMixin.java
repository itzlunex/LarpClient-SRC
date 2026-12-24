package com.larpclient.mixin;

import com.larpclient.NameTagCache;
import net.minecraft.class_640;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_640.class})
public class PlayerListEntryMixin {
   @Inject(
      method = {"method_52810()Lnet/minecraft/class_8685;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void a(CallbackInfoReturnable<class_8685> arg1) {
      arg1.setReturnValue(NameTagCache.HAsSkinTextures(((class_640)(Object)this).method_2966().id(), (class_8685)arg1.getReturnValue()));
   }
}

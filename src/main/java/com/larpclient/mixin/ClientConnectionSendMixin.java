package com.larpclient.mixin;

import com.larpclient.InventorySlotHelper;
import com.larpclient.module.Backtrack;
import com.larpclient.module.FakeLag;
import com.larpclient.module.FakePay;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_2535.class})
public class ClientConnectionSendMixin {
   @Inject(
      method = {"method_52906(Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void L(class_2596<?> arg1, ChannelFutureListener arg2, boolean arg3, CallbackInfo arg4) {
      if (!Backtrack.zAsBoolean()) {
         if (FakePay.tAsBoolean(arg1)) {
            arg4.cancel();
         } else if (Backtrack.pAsBoolean() && Backtrack.zAsBoolean((class_2535)(Object)this, arg1, arg2, arg3)) {
            arg4.cancel();
         } else if (FakeLag.JAsBoolean() && FakeLag.FAsBoolean((class_2535)(Object)this, arg1, arg2, arg3)) {
            arg4.cancel();
         } else {
            InventorySlotHelper.uAsVoid(arg1);
         }
      }
   }

   @Inject(
      method = {"method_10759(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;)V"},
      at = {@At("HEAD")}
   )
   private static void Q(class_2596<?> arg0, class_2547 arg1, CallbackInfo arg2) {
      Backtrack.KAsVoid(arg0, arg1);
   }
}

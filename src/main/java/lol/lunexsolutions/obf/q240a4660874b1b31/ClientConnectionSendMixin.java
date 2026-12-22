package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.EntityPacketProjection;
import lol.lunexsolutions.module.Backtrack;
import lol.lunexsolutions.module.FakeLag;
import lol.lunexsolutions.module.FakePay;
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
      AtEStateHelper = {@At("HEAD")},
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
            EntityPacketProjection.uAsVoid(arg1);
         }
      }
   }

   @Inject(
      method = {"method_10759(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;)V"},
      AtEStateHelper = {@At("HEAD")}
   )
   private static void Q(class_2596<?> arg0, class_2547 arg1, CallbackInfo arg2) {
      Backtrack.RenderKStage(arg0, arg1);
   }
}

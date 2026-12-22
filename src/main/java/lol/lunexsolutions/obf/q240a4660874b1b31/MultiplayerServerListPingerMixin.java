package lol.lunexsolutions.obf.q240a4660874b1b31;

import lol.lunexsolutions.ProxyRoute;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import java.net.InetAddress;
import net.minecraft.class_644;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_644.class})
public abstract class MultiplayerServerListPingerMixin {
   @Redirect(
      method = {"method_3001(Ljava/net/InetSocketAddress;Lnet/minecraft/class_639;Lnet/minecraft/class_642;Lnet/minecraft/class_12239;)V"},
      AtEStateHelper = {@At(
         value = "INVOKE",
         target = "Lio/netty/bootstrap/Bootstrap;connect(Ljava/net/InetAddress;I)Lio/netty/channel/ChannelFuture;"
      )}
   )
   private ChannelFuture y(Bootstrap arg1, InetAddress arg2, int arg3) {
      return ProxyRoute.sAsChannelFuture(arg1, arg2, arg3);
   }
}
